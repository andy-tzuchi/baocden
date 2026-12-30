import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { PublicLayout } from '../components/PublicLayout';
import { useLanguage } from '../context/LanguageContext';
import type { ContentPageSummary } from '../types/cms';

export function SiteMapPage() {
  const { pick } = useLanguage();
  const [menuItems, setMenuItems] = useState<ContentPageSummary[]>([]);

  useEffect(() => {
    apiRequest<ContentPageSummary[]>('/api/public/pages/menu')
      .then(setMenuItems)
      .catch(() => setMenuItems([]));
  }, []);

  function resolveLink(item: ContentPageSummary): string {
    const lower = item.name.trim().toLowerCase();
    if (lower === 'calendar' || lower === 'events') return '/events';
    if (lower === 'photos' || lower === 'photo gallery') return '/gallery';
    if (lower === 'home') return '/';
    return `/pages/${item.contentPageId}`;
  }

  function renderTree(items: ContentPageSummary[]) {
    return (
      <ul className="list-unstyled ps-4 mt-2">
        {items.map((item) => (
          <li key={item.contentPageId} className="mb-2">
            <span className="me-2">&bull;</span>
            <Link to={resolveLink(item)}>
              {pick(item.name, item.nameZh, item.nameZhHans)}
            </Link>
            {item.children && item.children.length > 0 && renderTree(item.children)}
          </li>
        ))}
      </ul>
    );
  }

  const title = pick('Site Map', '網站地圖', '网站地图');

  return (
    <PublicLayout pageTitle={title}>
      <div className="py-3">
        <h2>{title}</h2>
        <p className="text-muted">
          {pick(
            'Browse all pages and sections of the Buddhist Association of Colorado.',
            '瀏覽科羅拉多佛教會的所有頁面與分區。',
            '浏览科罗拉多佛教会的所有页面与分区。'
          )}
        </p>

        <div className="row g-4 mt-2">
          <div className="col-md-8">
            <div className="p-4 border rounded bg-light">
              <h3>{pick('Content Pages', '網站頁面', '网站页面')}</h3>
              <ul className="list-unstyled mt-3">
                <li className="mb-2">
                  <span className="me-2">&bull;</span>
                  <Link to="/">{pick('Home', '首頁', '首页')}</Link>
                </li>
              </ul>
              {renderTree(menuItems)}
            </div>
          </div>

          <div className="col-md-4">
            <div className="p-4 border rounded bg-light">
              <h3>{pick('Quick Links', '快速連結', '快速链接')}</h3>
              <ul className="list-unstyled mt-3">
                <li className="mb-2">
                  <Link to="/events">{pick('Upcoming & Past Events', '活動行事曆', '活动日历')}</Link>
                </li>
                <li className="mb-2">
                  <Link to="/gallery">{pick('Photo Gallery', '相簿', '相册')}</Link>
                </li>
                <li className="mb-2">
                  <Link to="/donate">{pick('Donate', '捐贈', '捐赠')}</Link>
                </li>
                <li className="mb-2">
                  <Link to="/admin/login">{pick('Admin Login', '管理員登入', '管理员登录')}</Link>
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>
    </PublicLayout>
  );
}
