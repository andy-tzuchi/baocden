import { useEffect, useState } from 'react';
import { apiRequest } from '../api/client';
import { useLanguage } from '../context/LanguageContext';
import type { EventItem } from '../types/cms';

export function EventsPage() {
  const { pick } = useLanguage();
  const [tab, setTab] = useState<'upcoming' | 'past'>('upcoming');
  const [events, setEvents] = useState<EventItem[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    setLoading(true);
    apiRequest<EventItem[]>(`/api/public/events/${tab}`)
      .then(setEvents)
      .catch(() => setEvents([]))
      .finally(() => setLoading(false));
  }, [tab]);

  return (
    <div className="page-container">
      <div className="toolbar">
        <h1>{pick('Events', '活動列表', '活动列表')}</h1>
        <div className="tab-group">
          <button
            type="button"
            className={tab === 'upcoming' ? 'btn-primary' : 'btn-secondary'}
            onClick={() => setTab('upcoming')}
          >
            {pick('Upcoming', '近期活動', '近期活动')}
          </button>
          <button
            type="button"
            className={tab === 'past' ? 'btn-primary' : 'btn-secondary'}
            onClick={() => setTab('past')}
          >
            {pick('Past', '過去活動', '过去活动')}
          </button>
        </div>
      </div>

      {loading ? (
        <p className="muted">載入中...</p>
      ) : events.length === 0 ? (
        <div className="card">
          <p className="muted">{pick('No events found.', '目前沒有符合條件的活動。', '目前没有符合条件的活动。')}</p>
        </div>
      ) : (
        <div className="grid">
          {events.map((ev) => (
            <article key={ev.eventId} className="card">
              <h2>{pick(ev.eventName, ev.eventNameZh, ev.eventNameZhHans)}</h2>
              <p className="muted">{new Date(ev.eventDate).toLocaleString()}</p>
              <p>{pick(ev.eventDescription, ev.eventDescriptionZh, ev.eventDescriptionZhHans)}</p>
            </article>
          ))}
        </div>
      )}
    </div>
  );
}
