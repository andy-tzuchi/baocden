import { useEffect, useState, type FormEvent } from 'react';
import { Link, Navigate } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { useAuth } from '../context/AuthContext';
import type { ContentPageDetail } from '../types/cms';

interface PageFormState {
  name: string;
  nameZh: string;
  nameZhHans: string;
  contentEn: string;
  contentZh: string;
  contentZhHans: string;
  parentId: string;
  sortOrder: number;
  pageType: number;
  excludeFromMenu: boolean;
}

const emptyForm: PageFormState = {
  name: '',
  nameZh: '',
  nameZhHans: '',
  contentEn: '',
  contentZh: '',
  contentZhHans: '',
  parentId: '',
  sortOrder: 0,
  pageType: 0,
  excludeFromMenu: false,
};

export function AdminDashboardPage() {
  const { admin, loading, logout } = useAuth();
  const [pages, setPages] = useState<ContentPageDetail[]>([]);
  const [editingId, setEditingId] = useState<string | null>(null);
  const [showForm, setShowForm] = useState(false);
  const [form, setForm] = useState<PageFormState>(emptyForm);
  const [toast, setToast] = useState<string | null>(null);

  async function loadPages() {
    const data = await apiRequest<ContentPageDetail[]>('/api/admin/pages');
    setPages(data);
  }

  useEffect(() => {
    if (!admin) return;
    loadPages().catch(() => setPages([]));
  }, [admin]);

  if (loading) return <div className="admin-shell"><p>Loading...</p></div>;
  if (!admin) return <Navigate to="/admin/login" replace />;

  const pageMap = new Map(pages.map((p) => [p.contentPageId, p]));

  function showToast(msg: string) {
    setToast(msg);
    setTimeout(() => setToast(null), 2500);
  }

  function openCreate() {
    setEditingId(null);
    setForm({ ...emptyForm, sortOrder: pages.length });
    setShowForm(true);
  }

  function openEdit(page: ContentPageDetail) {
    setEditingId(page.contentPageId);
    setForm({
      name: page.name,
      nameZh: page.nameZh,
      nameZhHans: page.nameZhHans,
      contentEn: page.contentEn,
      contentZh: page.contentZh,
      contentZhHans: page.contentZhHans,
      parentId: page.parentId ?? '',
      sortOrder: page.sortOrder,
      pageType: page.pageType,
      excludeFromMenu: page.excludeFromMenu,
    });
    setShowForm(true);
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  async function handleSubmit(e: FormEvent) {
    e.preventDefault();
    try {
      const payload = {
        ...form,
        sortOrder: Number(form.sortOrder),
        pageType: Number(form.pageType),
        parentId: form.parentId || null,
      };
      if (editingId) {
        await apiRequest<ContentPageDetail>(`/api/admin/pages/${editingId}`, {
          method: 'PUT',
          body: JSON.stringify(payload),
        });
        showToast('Page updated.');
      } else {
        await apiRequest<ContentPageDetail>('/api/admin/pages', {
          method: 'POST',
          body: JSON.stringify(payload),
        });
        showToast('Page created.');
      }
      setShowForm(false);
      setEditingId(null);
      await loadPages();
    } catch (err) {
      showToast(err instanceof Error ? err.message : 'Save failed.');
    }
  }

  async function handleDelete(page: ContentPageDetail) {
    if (!window.confirm(`Delete "${page.name}"?`)) return;
    try {
      await apiRequest(`/api/admin/pages/${page.contentPageId}`, { method: 'DELETE' });
      showToast('Page deleted.');
      await loadPages();
    } catch (err) {
      showToast(err instanceof Error ? err.message : 'Delete failed.');
    }
  }

  function handleCopyPath(page: ContentPageDetail) {
    const url = `${window.location.origin}/pages/${page.contentPageId}`;
    navigator.clipboard?.writeText(url);
    showToast('Copied to clipboard!');
  }

  return (
    <div>
      {/* Original-style Top Admin Nav */}
      <nav className="navbar navbar-expand-lg navbar-light bg-white border-bottom px-4">
        <div className="container-fluid">
          <Link className="navbar-brand" to="/">BAOCDEN</Link>
          <div className="navbar-nav me-auto gap-2">
            <Link className="nav-link" to="/events">Calendar</Link>
            <Link className="nav-link fw-semibold" to="/admin">Pages</Link>
            <Link className="nav-link" to="/gallery">Photos</Link>
            <Link className="nav-link" to="/admin/sitemap">Site Map</Link>
            <button type="button" className="nav-link btn btn-link" onClick={logout}>
              Logout
            </button>
          </div>
          <span className="text-muted small">Signed in as {admin.username}</span>
        </div>
      </nav>

      <div className="container py-4">
        {toast && (
          <div className="alert alert-success py-2" role="alert">
            {toast}
          </div>
        )}

        <div className="d-flex justify-content-between align-items-center mb-3">
          <h4 className="m-0">Pages</h4>
          <button type="button" className="btn btn-primary btn-sm" onClick={openCreate}>
            Create New
          </button>
        </div>
        <hr />

        {showForm && (
          <div className="card mb-4 p-4">
            <div className="d-flex justify-content-between align-items-center mb-3">
              <h5 className="m-0">{editingId ? `Edit Page: ${form.name}` : 'Create New Page'}</h5>
              <button
                type="button"
                className="btn btn-sm btn-outline-secondary"
                onClick={() => setShowForm(false)}
              >
                Cancel
              </button>
            </div>
            <form onSubmit={handleSubmit}>
              <div className="row g-3">
                <div className="col-md-4">
                  <label className="form-label">English</label>
                  <input
                    className="form-control"
                    value={form.name}
                    onChange={(e) => setForm({ ...form, name: e.target.value })}
                    required
                  />
                </div>
                <div className="col-md-4">
                  <label className="form-label">Traditional Chinese</label>
                  <input
                    className="form-control"
                    value={form.nameZh}
                    onChange={(e) => setForm({ ...form, nameZh: e.target.value })}
                  />
                </div>
                <div className="col-md-4">
                  <label className="form-label">Simplified Chinese</label>
                  <input
                    className="form-control"
                    value={form.nameZhHans}
                    onChange={(e) => setForm({ ...form, nameZhHans: e.target.value })}
                  />
                </div>

                <div className="col-md-6">
                  <label className="form-label">Parent</label>
                  <select
                    className="form-select"
                    value={form.parentId}
                    onChange={(e) => setForm({ ...form, parentId: e.target.value })}
                  >
                    <option value="">None (Top Level)</option>
                    {pages
                      .filter((p) => p.contentPageId !== editingId)
                      .map((p) => (
                        <option key={p.contentPageId} value={p.contentPageId}>
                          {p.name}
                        </option>
                      ))}
                  </select>
                </div>
                <div className="col-md-3">
                  <label className="form-label">Order</label>
                  <input
                    type="number"
                    className="form-control"
                    value={form.sortOrder}
                    onChange={(e) => setForm({ ...form, sortOrder: Number(e.target.value) })}
                  />
                </div>
                <div className="col-md-3 d-flex align-items-end">
                  <div className="form-check mb-2">
                    <input
                      id="excludeMenu"
                      type="checkbox"
                      className="form-check-input"
                      checked={form.excludeFromMenu}
                      onChange={(e) => setForm({ ...form, excludeFromMenu: e.target.checked })}
                    />
                    <label className="form-check-label" htmlFor="excludeMenu">
                      Exclude From Menu
                    </label>
                  </div>
                </div>

                <div className="col-12">
                  <label className="form-label">Content (English HTML)</label>
                  <textarea
                    className="form-control"
                    rows={4}
                    value={form.contentEn}
                    onChange={(e) => setForm({ ...form, contentEn: e.target.value })}
                  />
                </div>
                <div className="col-12">
                  <label className="form-label">Content (Traditional Chinese HTML)</label>
                  <textarea
                    className="form-control"
                    rows={4}
                    value={form.contentZh}
                    onChange={(e) => setForm({ ...form, contentZh: e.target.value })}
                  />
                </div>
                <div className="col-12">
                  <label className="form-label">Content (Simplified Chinese HTML)</label>
                  <textarea
                    className="form-control"
                    rows={4}
                    value={form.contentZhHans}
                    onChange={(e) => setForm({ ...form, contentZhHans: e.target.value })}
                  />
                </div>
              </div>
              <div className="mt-3">
                <button type="submit" className="btn btn-primary">
                  {editingId ? 'Save Changes' : 'Create Page'}
                </button>
              </div>
            </form>
          </div>
        )}

        <table className="table">
          <thead>
            <tr>
              <th>English</th>
              <th>Parent</th>
              <th>Children</th>
              <th style={{ width: '140px' }} />
            </tr>
          </thead>
          <tbody>
            {pages.map((item) => {
              const parent = item.parentId ? pageMap.get(item.parentId) : undefined;
              const children = pages.filter((p) => p.parentId === item.contentPageId);
              const isHome = item.name.trim().toLowerCase() === 'home';

              return (
                <tr key={item.contentPageId}>
                  <td>{item.name}</td>
                  <td>{parent?.name ?? ''}</td>
                  <td>
                    {children.length > 0 && (
                      <ul className="list-unstyled mb-0">
                        {children.map((child) => (
                          <li key={child.contentPageId}>{child.name}</li>
                        ))}
                      </ul>
                    )}
                  </td>
                  <td>
                    <div className="d-flex flex-column gap-1 align-items-start">
                      <button
                        type="button"
                        className="btn btn-sm btn-primary"
                        onClick={() => openEdit(item)}
                      >
                        Edit
                      </button>
                      <button
                        type="button"
                        className="btn btn-sm btn-warning"
                        onClick={() => handleCopyPath(item)}
                      >
                        Copy Page Path
                      </button>
                      <button
                        type="button"
                        className={isHome ? 'btn btn-sm btn-secondary' : 'btn btn-sm btn-primary'}
                        disabled={isHome}
                        onClick={() => handleDelete(item)}
                      >
                        Delete
                      </button>
                    </div>
                  </td>
                </tr>
              );
            })}
          </tbody>
        </table>
      </div>
    </div>
  );
}
