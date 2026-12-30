import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { PublicLayout } from '../components/PublicLayout';
import { useLanguage } from '../context/LanguageContext';
import type { EventItem } from '../types/cms';

export function EventsPage() {
  const { pick, t } = useLanguage();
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
    <PublicLayout pageTitle={t('CalendarEventTitle', pick('Calendar', '活動行事曆', '活动日历'))}>
      <div className="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2">
        <h2>
          {tab === 'upcoming'
            ? pick('Upcoming Events', '近期活動', '近期活动')
            : pick('Past Events', '過去活動', '过去活动')}
        </h2>
        <div className="d-flex gap-2">
          <button
            type="button"
            className={tab === 'upcoming' ? 'button style1' : 'button style2'}
            onClick={() => setTab('upcoming')}
          >
            {pick('Upcoming', '近期活動', '近期活动')}
          </button>
          <button
            type="button"
            className={tab === 'past' ? 'button style1' : 'button style2'}
            onClick={() => setTab('past')}
          >
            {pick('Past Events', '過去活動', '过去活动')}
          </button>
        </div>
      </div>

      {loading ? (
        <p>Loading...</p>
      ) : events.length === 0 ? (
        <p>{pick('No events found.', '目前沒有活動。', '目前没有活动。')}</p>
      ) : (
        <div className="row g-4">
          {events.map((ev) => (
            <div key={ev.eventId} className="col-md-6">
              <div className="p-4 border rounded bg-light h-100">
                <h3>
                  <Link to={`/events/${ev.eventId}`}>
                    {pick(ev.eventName, ev.eventNameZh, ev.eventNameZhHans)}
                  </Link>
                </h3>
                <p className="text-muted">{new Date(ev.eventDate).toLocaleString()}</p>
                <div
                  dangerouslySetInnerHTML={{
                    __html: pick(
                      ev.eventDescription,
                      ev.eventDescriptionZh,
                      ev.eventDescriptionZhHans
                    ),
                  }}
                />
                <div className="mt-3">
                  <Link to={`/events/${ev.eventId}`} className="button style1">
                    {t('LearnMoreText', 'Learn More')}
                  </Link>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </PublicLayout>
  );
}
