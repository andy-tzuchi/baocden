import { useEffect, useState, type FormEvent } from 'react';
import { Link, useParams } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { PublicLayout } from '../components/PublicLayout';
import { useLanguage } from '../context/LanguageContext';
import type { EventItem } from '../types/cms';

export function EventDetailsPage() {
  const { id } = useParams<{ id: string }>();
  const { pick } = useLanguage();
  const [event, setEvent] = useState<EventItem | null>(null);
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [offering, setOffering] = useState('');
  const [message, setMessage] = useState<string | null>(null);

  useEffect(() => {
    if (!id) return;
    apiRequest<EventItem>(`/api/public/events/${id}`)
      .then(setEvent)
      .catch(() => setEvent(null));
  }, [id]);

  async function handleSignup(e: FormEvent) {
    e.preventDefault();
    if (!id) return;
    setMessage(null);
    try {
      await apiRequest(`/api/public/events/${id}/signup`, {
        method: 'POST',
        body: JSON.stringify({ name, email, offering }),
      });
      setMessage(pick('Signup successful!', '報名成功！', '报名成功！'));
      setName('');
      setEmail('');
      setOffering('');
    } catch (err) {
      setMessage(err instanceof Error ? err.message : 'Signup failed.');
    }
  }

  const title = event
    ? pick(event.eventName, event.eventNameZh, event.eventNameZhHans)
    : pick('Event Details', '活動詳情', '活动详情');

  const isUpcoming = event ? new Date(event.eventDate).getTime() >= Date.now() : false;

  return (
    <PublicLayout pageTitle={title}>
      {!event ? (
        <p>Loading...</p>
      ) : (
        <div>
          <h2>{title}</h2>
          <p className="text-muted">{new Date(event.eventDate).toLocaleString()}</p>
          <div
            className="mb-4"
            dangerouslySetInnerHTML={{
              __html: pick(
                event.eventDescription,
                event.eventDescriptionZh,
                event.eventDescriptionZhHans
              ),
            }}
          />

          {event.eventSignupEnabled && isUpcoming && (
            <div className="p-4 border rounded bg-light mt-4">
              <h3>{pick('Event Signup', '活動報名', '活动报名')}</h3>
              <form onSubmit={handleSignup}>
                <div className="mb-3">
                  <label className="form-label">{pick('Name', '姓名', '姓名')}</label>
                  <input
                    className="form-control"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    required
                  />
                </div>
                <div className="mb-3">
                  <label className="form-label">{pick('Email', '電子郵件', '电子邮件')}</label>
                  <input
                    type="email"
                    className="form-control"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    required
                  />
                </div>
                <div className="mb-3">
                  <label className="form-label">{pick('Offering / Note', '隨喜 / 備註', '随喜 / 备注')}</label>
                  <input
                    className="form-control"
                    value={offering}
                    onChange={(e) => setOffering(e.target.value)}
                  />
                </div>
                <button type="submit" className="button style1">
                  {pick('Submit Signup', '送出報名', '提交报名')}
                </button>
              </form>
              {message && <p className="mt-3 text-success">{message}</p>}
            </div>
          )}

          <div className="mt-4">
            <Link to="/events" className="button style2">
              {pick('Back to Events', '返回活動列表', '返回活动列表')}
            </Link>
          </div>
        </div>
      )}
    </PublicLayout>
  );
}
