import { useEffect, useState, type FormEvent } from 'react';
import { Navigate } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { useAuth } from '../context/AuthContext';
import type { ContentPageDetail } from '../types/cms';

export function AdminDashboardPage() {
  const { admin, loading } = useAuth();
  const [pages, setPages] = useState<ContentPageDetail[]>([]);
  const [name, setName] = useState('');
  const [nameZh, setNameZh] = useState('');
  const [contentZh, setContentZh] = useState('');
  const [status, setStatus] = useState<string | null>(null);

  useEffect(() => {
    if (!admin) return;
    apiRequest<ContentPageDetail[]>('/api/admin/pages')
      .then(setPages)
      .catch(() => setPages([]));
  }, [admin]);

  if (loading) return <div className="page-container"><p>載入中...</p></div>;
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
          parentId: null,
        }),
      });
      setPages((prev) => [...prev, created]);
      setName('');
      setNameZh('');
      setContentZh('');
      setStatus('已新增頁面');
    } catch (err) {
      setStatus(err instanceof Error ? err.message : '新增失敗');
    }
  }

  return (
    <div className="page-container">
      <div className="card">
        <h1>管理後台</h1>
        <p className="muted">
          目前登入：{admin.username}（權限：{admin.permissions.join(', ')}）
        </p>
      </div>

      <div className="card">
        <h2>新增內容頁面</h2>
        <form onSubmit={handleCreatePage} className="form">
          <label>
            英文名稱（例如 home）
            <input value={name} onChange={(e) => setName(e.target.value)} required />
          </label>
          <label>
            繁體中文名稱
            <input value={nameZh} onChange={(e) => setNameZh(e.target.value)} required />
          </label>
          <label>
            頁面內容
            <textarea rows={4} value={contentZh} onChange={(e) => setContentZh(e.target.value)} />
          </label>
          {status && <p className="muted">{status}</p>}
          <button type="submit" className="btn-primary">建立頁面</button>
        </form>
      </div>

      <div className="card">
        <h2>現有頁面 ({pages.length})</h2>
        <ul className="list">
          {pages.map((p) => (
            <li key={p.contentPageId} className="list-item">
              <span>{p.nameZh || p.name}</span>
              <small className="muted">{p.name}</small>
            </li>
          ))}
        </ul>
      </div>
    </div>
  );
}
