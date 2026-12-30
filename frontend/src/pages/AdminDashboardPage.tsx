import { useEffect, useState, type FormEvent } from 'react';
import { Link, Navigate } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { useAuth } from '../context/AuthContext';
import type { ContentPageDetail } from '../types/cms';

export function AdminDashboardPage() {
  const { admin, loading, logout } = useAuth();
  const [pages, setPages] = useState<ContentPageDetail[]>([]);
  const [name, setName] = useState('');
  const [nameZh, setNameZh] = useState('');
  const [parentId, setParentId] = useState<string>('');
  const [contentZh, setContentZh] = useState('');
  const [status, setStatus] = useState<string | null>(null);

  useEffect(() => {
    if (!admin) return;
    apiRequest<ContentPageDetail[]>('/api/admin/pages')
      .then(setPages)
      .catch(() => setPages([]));
  }, [admin]);

  if (loading) return <div className="admin-shell"><p>載入中...</p></div>;
  if (!admin) return <Navigate to="/admin/login" replace />;

  async function handleCreatePage(e: FormEvent) {
    e.preventDefault();
    setStatus(null);
    try {
      const created = await apiRequest<ContentPageDetail>('/api/admin/pages', {
        method: 'POST',
        body: JSON.stringify({
          name,
          nameZh,
          nameZhHans: nameZh,
          contentEn: contentZh,
          contentZh,
          contentZhHans: contentZh,
          excludeFromMenu: false,
          sortOrder: pages.length,
          pageType: 0,
          parentId: parentId || null,
        }),
      });
      setPages((prev) => [...prev, created]);
      setName('');
      setNameZh('');
      setParentId('');
      setContentZh('');
      setStatus('已新增頁面');
    } catch (err) {
      setStatus(err instanceof Error ? err.message : '新增失敗');
    }
  }

  return (
    <div className="admin-shell">
      <div className="admin-card d-flex justify-content-between align-items-center flex-wrap gap-2">
        <div>
          <h2 className="mb-1">管理後台</h2>
          <p className="text-muted mb-0">
            目前登入：{admin.username}（權限：{admin.permissions.join(', ')}）
          </p>
        </div>
        <div className="d-flex gap-2 flex-wrap">
          <Link to="/admin/sitemap" className="btn btn-dark">選單與網站地圖管理</Link>
          <Link to="/sitemap" className="btn btn-outline-secondary">前台 Site Map</Link>
          <Link to="/" className="btn btn-outline-secondary">查看前台</Link>
          <button type="button" className="btn btn-outline-danger" onClick={logout}>登出</button>
        </div>
      </div>

      <div className="admin-card">
        <h3>新增內容頁面</h3>
        <form onSubmit={handleCreatePage}>
          <div className="mb-3">
            <label className="form-label">英文名稱</label>
            <input className="form-control" value={name} onChange={(e) => setName(e.target.value)} required />
          </div>
          <div className="mb-3">
            <label className="form-label">繁體中文名稱</label>
            <input className="form-control" value={nameZh} onChange={(e) => setNameZh(e.target.value)} required />
          </div>
          <div className="mb-3">
            <label className="form-label">上層頁面（選填）</label>
            <select className="form-select" value={parentId} onChange={(e) => setParentId(e.target.value)}>
              <option value="">無（最上層）</option>
              {pages.map((p) => (
                <option key={p.contentPageId} value={p.contentPageId}>
                  {p.nameZh || p.name} ({p.name})
                </option>
              ))}
            </select>
          </div>
          <div className="mb-3">
            <label className="form-label">頁面內容 (HTML)</label>
            <textarea className="form-control" rows={4} value={contentZh} onChange={(e) => setContentZh(e.target.value)} />
          </div>
          {status && <p className="text-success">{status}</p>}
          <button type="submit" className="btn btn-dark">建立頁面</button>
        </form>
      </div>

      <div className="admin-card">
        <h3>現有頁面 ({pages.length})</h3>
        <ul className="list-group">
          {pages.map((p) => (
            <li key={p.contentPageId} className="list-group-item d-flex justify-content-between">
              <span>{p.nameZh || p.name}</span>
              <small className="text-muted">{p.name}</small>
            </li>
          ))}
        </ul>
      </div>
    </div>
  );
}
