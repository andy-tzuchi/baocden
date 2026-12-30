import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { PublicLayout } from '../components/PublicLayout';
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
        setError('Unable to load page content.');
      });

    if (!id) {
      apiRequest<EventItem[]>('/api/public/events/upcoming')
        .then((events) => setUpcomingEvents(events.slice(0, 3)))
        .catch(() => setUpcomingEvents([]));
    } else {
      setUpcomingEvents([]);
    }
  }, [id]);

  const pageTitle = page ? pick(page.name, page.nameZh, page.nameZhHans) : 'Home';
  const htmlContent = page ? pick(page.contentEn, page.contentZh, page.contentZhHans) : '';

  return (
    <PublicLayout
      pageTitle={pageTitle}
      isHomePage={!id}
      upcomingEvents={upcomingEvents}
    >
      <div className="text-center">
        {page ? (
          <div dangerouslySetInnerHTML={{ __html: htmlContent }} />
        ) : (
          <p>{error ?? 'Loading...'}</p>
        )}
      </div>
    </PublicLayout>
  );
}
