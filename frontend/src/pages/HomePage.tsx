import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { useLanguage } from '../context/LanguageContext';
import type { ContentPageDetail, EventItem } from '../types/cms';

export function HomePage() {
  const { id } = useParams<{ id: string }>();
  const { pick } = useLanguage();
  const [page, setPage] = useState<ContentPageDetail | null>(null);
  const [upcomingEvents, setUpcomingEvents] = useState<EventItem[]>([]);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const endpoint = id ? `/api/public/pages/${id}` : '/api/public/pages/home';
    apiRequest<ContentPageDetail>(endpoint)
      .then((data) => {
        setPage(data);
        setError(null);
      })
      .catch(() => {
        setPage(null);
        setError('尚無頁面資料，請先登入管理後台新增內容頁面。');
      });

    apiRequest<EventItem[]>('/api/public/events/upcoming')
      .then((events) => setUpcomingEvents(events.slice(0, 3)))
      .catch(() => setUpcomingEvents([]));
  }, [id]);

  return (
    <div className="page-container">
      <section className="card">
        {page ? (
          <>
            <h1>{pick(page.name, page.nameZh, page.nameZhHans)}</h1>
            <div className="content-body">
              {pick(page.contentEn, page.contentZh, page.contentZhHans)}
            </div>
          </>
        ) : (
          <p className="muted">{error ?? '載入中...'}</p>
        )}
      </section>

      <section className="card">
        <h2>{pick('Upcoming Events', '近期活動', '近期活动')}</h2>
        {upcomingEvents.length === 0 ? (
          <p className="muted">{pick('No upcoming events.', '目前尚無近期活動。', '目前尚无近期活动。')}</p>
        ) : (
          <ul className="list">
            {upcomingEvents.map((ev) => (
              <li key={ev.eventId} className="list-item">
                <strong>{pick(ev.eventName, ev.eventNameZh, ev.eventNameZhHans)}</strong>
                <span className="muted">{new Date(ev.eventDate).toLocaleString()}</span>
              </li>
            ))}
          </ul>
        )}
      </section>
    </div>
  );
}
