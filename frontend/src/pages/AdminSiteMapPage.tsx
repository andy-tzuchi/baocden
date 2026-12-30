import { useEffect, useState } from 'react';
import { Link, Navigate } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { useAuth } from '../context/AuthContext';
import type { ContentPageDetail, ContentPageSummary } from '../types/cms';

export function AdminSiteMapPage() {
  const { admin, loading, logout } = useAuth();
  const [pages, setPages] = useState<ContentPageDetail[]>([]);
  const [menuTree, setMenuTree] = useState<ContentPageSummary[]>([]);
  const [drafts, setDrafts] = useState<
    Record<string, { parentId: string; sortOrder: number; excludeFromMenu: boolean }>
  >({});
  const [message, setMessage] = useState<string | null>(null);

  async function loadAll() {
    const [allPages, tree] = await Promise.all([
      apiRequest<ContentPageDetail[]>('/api/admin/pages'),
      apiRequest<ContentPageSummary[]>('/api/public/pages/menu'),
    ]);
    setPages(allPages);
    setMenuTree(tree);
    const nextDrafts: Record<string, { parentId: string; sortOrder: number; excludeFromMenu: boolean }> = {};
    for (const p of allPages) {
      nextDrafts[p.contentPageId] = {
        parentId: p.parentId ?? '',
        sortOrder: p.sortOrder,
        excludeFromMenu: p.excludeFromMenu,
      };
    }
    setDrafts(nextDrafts);
  }

  useEffect(() => {
    if (!admin) return;
    loadAll().catch(() => setPages([]));
  }, [admin]);

  if (loading) return <div className="admin-shell"><p>載入中...</p></div>;
  if (!admin) return <Navigate to="/admin/login" replace />;

  async function handleSave(page: ContentPageDetail) {
    const draft = drafts[page.contentPageId];
    if (!draft) return;
    setMessage(null);
    try {
      await apiRequest<ContentPageDetail>(`/api/admin/pages/${page.contentPageId}`, {
        method: 'PUT',
        body: JSON.stringify({
          name: page.name,
          nameZh: page.nameZh,
          nameZhHans: page.nameZhHans,
          contentEn: page.contentEn,
          contentZh: page.contentZh,
          contentZhHans: page.contentZhHans,
          excludeFromMenu: draft.excludeFromMenu,
          sortOrder: Number(draft.sortOrder),
          pageType: page.pageType,
          parentId: draft.parentId || null,
        }),
      });
      await loadAll();
      setMessage(`已更新「${page.nameZh || page.name}」的選單連結與排序`);
    } catch (err) {
      setMessage(err instanceof Error ? err.message : '更新失敗');
    }
  }

  function renderTree(items: ContentPageSummary[]) {
    return (
      <ul className="ps-4 mb-1">
        {items.map((item) => (
          <li key={item.contentPageId}>
            <strong>{item.nameZh || item.name}</strong>{' '}
            <small className="text-muted">({item.name} / order: {item.sortOrder})</small>
            {item.children && item.children.length > 0 && renderTree(item.children)}
          </li>
        ))}
      </ul>
    );
  }

  return (
    <div className="admin-shell">
      <div className="admin-card d-flex justify-content-between align-items-center flex-wrap gap-2">
        <div>
          <h2 className="mb-1">選單與網站地圖管理 (Menu &amp; Site Map Mapping)</h2>
          <p className="text-muted mb-0">
            設定各頁面的上層頁面（Parent）、排序（Order）與是否顯示於上方選單。
          </p>
        </div>
        <div className="d-flex gap-2">
          <Link to="/admin" className="btn btn-outline-primary">內容頁面管理</Link>
          <Link to="/sitemap" className="btn btn-outline-secondary">查看前台 Site Map</Link>
          <Link to="/" className="btn btn-outline-secondary">查看前台首頁</Link>
          <button type="button" className="btn btn-outline-danger" onClick={logout}>登出</button>
        </div>
      </div>

      {message && (
        <div className="alert alert-info" role="alert">
          {message}
        </div>
      )}

      <div className="admin-card">
        <h3>目前上方選單樹狀預覽 (Top Menu Preview)</h3>
        {menuTree.length === 0 ? (
          <p className="text-muted">目前上方選單尚無頁面（請將頁面的上層頁面設為 Home）。</p>
        ) : (
          renderTree(menuTree)
        )}
      </div>

      <div className="admin-card">
        <h3>頁面連結設定 ({pages.length})</h3>
        <div className="table-responsive">
          <table className="table table-bordered align-middle">
            <thead>
              <tr>
                <th>頁面名稱</th>
                <th>上層頁面 (Parent)</th>
                <th style={{ width: '100px' }}>排序</th>
                <th style={{ width: '110px' }}>隱藏於選單</th>
                <th style={{ width: '90px' }}>操作</th>
              </tr>
            </thead>
            <tbody>
              {pages.map((page) => {
                const draft = drafts[page.contentPageId] ?? {
                  parentId: page.parentId ?? '',
                  sortOrder: page.sortOrder,
                  excludeFromMenu: page.excludeFromMenu,
                };
                const isHome = page.name.trim().toLowerCase() === 'home';
                return (
                  <tr key={page.contentPageId}>
                    <td>
                      <strong>{page.nameZh || page.name}</strong>
                      <div className="small text-muted">{page.name}</div>
                    </td>
                    <td>
                      <select
                        className="form-select form-select-sm"
                        value={draft.parentId}
                        disabled={isHome}
                        onChange={(e) =>
                          setDrafts((prev) => ({
                            ...prev,
                            [page.contentPageId]: { ...draft, parentId: e.target.value },
                          }))
                        }
                      >
                        <option value="">無（最上層）</option>
                        {pages
                          .filter((candidate) => candidate.contentPageId !== page.contentPageId)
                          .map((candidate) => (
                            <option key={candidate.contentPageId} value={candidate.contentPageId}>
                              {candidate.nameZh || candidate.name} ({candidate.name})
                            </option>
                          ))}
                      </select>
                    </td>
                    <td>
                      <input
                        type="number"
                        className="form-control form-control-sm"
                        value={draft.sortOrder}
                        onChange={(e) =>
                          setDrafts((prev) => ({
                            ...prev,
                            [page.contentPageId]: { ...draft, sortOrder: Number(e.target.value) },
                          }))
                        }
                      />
                    </td>
                    <td className="text-center">
                      <input
                        type="checkbox"
                        className="form-check-input"
                        checked={draft.excludeFromMenu}
                        onChange={(e) =>
                          setDrafts((prev) => ({
                            ...prev,
                            [page.contentPageId]: { ...draft, excludeFromMenu: e.target.checked },
                          }))
                        }
                      />
                    </td>
                    <td>
                      <button
                        type="button"
                        className="btn btn-sm btn-dark"
                        onClick={() => handleSave(page)}
                      >
                        儲存
                      </button>
                    </td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}
