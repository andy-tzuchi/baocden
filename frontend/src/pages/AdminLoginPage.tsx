import { useState, type FormEvent } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export function AdminLoginPage() {
  const { login } = useAuth();
  const navigate = useNavigate();
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(e: FormEvent) {
    e.preventDefault();
    setError(null);
    setSubmitting(true);
    try {
      await login(username, password);
      navigate('/admin');
    } catch (err) {
      setError(err instanceof Error ? err.message : '登入失敗');
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <div className="admin-shell">
      <div className="admin-card" style={{ maxWidth: '420px', margin: '3rem auto' }}>
        <h2 className="mb-3">管理員登入</h2>
        <form onSubmit={handleSubmit}>
          <div className="mb-3">
            <label className="form-label">帳號</label>
            <input
              type="text"
              className="form-control"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              required
              autoComplete="username"
            />
          </div>
          <div className="mb-3">
            <label className="form-label">密碼</label>
            <input
              type="password"
              className="form-control"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
              autoComplete="current-password"
            />
          </div>
          {error && <p className="text-danger">{error}</p>}
          <div className="d-flex justify-content-between align-items-center">
            <button type="submit" className="btn btn-dark" disabled={submitting}>
              {submitting ? '登入中...' : '登入'}
            </button>
            <Link to="/">返回首頁</Link>
          </div>
        </form>
      </div>
    </div>
  );
}
