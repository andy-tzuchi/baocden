import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useLanguage } from '../context/LanguageContext';
import type { LangCode } from '../types/cms';

export function Navbar() {
  const { lang, setLang } = useLanguage();
  const { admin, logout } = useAuth();

  return (
    <header className="navbar">
      <div className="navbar-inner">
        <Link to="/" className="brand">
          Baocden CMS
        </Link>
        <nav className="nav-links">
          <Link to="/">{lang === 'en' ? 'Home' : lang === 'zh-CN' ? '首页' : '首頁'}</Link>
          <Link to="/events">{lang === 'en' ? 'Events' : lang === 'zh-CN' ? '活动' : '活動'}</Link>
          <Link to="/gallery">{lang === 'en' ? 'Gallery' : lang === 'zh-CN' ? '相册' : '相簿'}</Link>
          {admin ? (
            <>
              <Link to="/admin">{lang === 'en' ? 'Admin' : '管理後台'}</Link>
              <button type="button" className="btn-link" onClick={logout}>
                {lang === 'en' ? 'Logout' : '登出'}
              </button>
            </>
          ) : (
            <Link to="/admin/login">{lang === 'en' ? 'Login' : '管理登入'}</Link>
          )}
          <select
            aria-label="Language"
            value={lang}
            onChange={(e) => setLang(e.target.value as LangCode)}
            className="lang-select"
          >
            <option value="zh-TW">繁體中文</option>
            <option value="zh-CN">简体中文</option>
            <option value="en">English</option>
          </select>
        </nav>
      </div>
    </header>
  );
}
