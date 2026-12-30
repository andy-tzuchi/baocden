import { useEffect, useState, type FormEvent, type ReactNode } from 'react';
import { Link } from 'react-router-dom';
import { apiRequest } from '../api/client';
import { useLanguage } from '../context/LanguageContext';
import type { ContentPageSummary, EventItem, LangCode } from '../types/cms';

interface PublicLayoutProps {
  pageTitle: string;
  isHomePage?: boolean;
  upcomingEvents?: EventItem[];
  children: ReactNode;
}

function truncateText(text: string, maxLength = 30): string {
  if (!text) return '';
  return text.length <= maxLength ? text : `${text.slice(0, maxLength)}...`;
}

export function PublicLayout({
  pageTitle,
  isHomePage = false,
  upcomingEvents = [],
  children,
}: PublicLayoutProps) {
  const { lang, setLang, pick, t } = useLanguage();
  const [menuItems, setMenuItems] = useState<ContentPageSummary[]>([]);
  const [mobileOpen, setMobileOpen] = useState(false);

  const [firstName, setFirstName] = useState('');
  const [lastName, setLastName] = useState('');
  const [email, setEmail] = useState('');
  const [subscribeMsg, setSubscribeMsg] = useState<string | null>(null);

  useEffect(() => {
    apiRequest<ContentPageSummary[]>('/api/public/pages/menu')
      .then(setMenuItems)
      .catch(() => setMenuItems([]));
  }, []);

  function resolvePageLink(item: ContentPageSummary): string {
    const lower = item.name.trim().toLowerCase();
    if (lower === 'calendar' || lower === 'events') return '/events';
    if (lower === 'photos' || lower === 'photo gallery') return '/gallery';
    if (lower === 'home') return '/';
    return `/pages/${item.contentPageId}`;
  }

  function renderMenuTree(items: ContentPageSummary[]) {
    return (
      <ul>
        {items.map((item) => {
          const label = truncateText(pick(item.name, item.nameZh, item.nameZhHans));
          return (
            <li key={item.contentPageId}>
              <Link to={resolvePageLink(item)} onClick={() => setMobileOpen(false)}>
                {label}
              </Link>
              {item.children && item.children.length > 0 && renderMenuTree(item.children)}
            </li>
          );
        })}
      </ul>
    );
  }

  async function handleSubscribe(e: FormEvent) {
    e.preventDefault();
    setSubscribeMsg(null);
    try {
      const res = await apiRequest<{ subscribed: boolean; message: string }>(
        '/api/public/newsletter/subscribe',
        {
          method: 'POST',
          body: JSON.stringify({ firstName, lastName, email }),
        }
      );
      setSubscribeMsg(res.message);
      setFirstName('');
      setLastName('');
      setEmail('');
    } catch (err) {
      setSubscribeMsg(err instanceof Error ? err.message : 'Subscription failed.');
    }
  }

  const displayName = t('DisplayName', 'Buddhist Association of Colorado');
  const displayTitle = t('DisplayTitle', 'Baocden Dharma Center');
  const displayNameFontSize =
    lang === 'zh-Hans' ? '2.25em' : lang === 'zh' ? '2.05em' : '2.75em';

  return (
    <div id="page-wrapper">
      <button
        type="button"
        className="mobile-nav-toggle"
        aria-label="Toggle Menu"
        onClick={() => setMobileOpen((prev) => !prev)}
      >
        <span className="fas fa-bars" />
      </button>

      {/* Header */}
      <section id="header" className="wrapper">
        <div id="logo" style={{ marginTop: '50px' }}>
          <br className="hide-on-mobile" />
          <br className="hide-on-mobile" />
          <h1 style={{ fontSize: displayNameFontSize }}>
            <Link to="/">{displayName}</Link>
          </h1>
          <p style={{ fontSize: '0.75em' }}>{displayTitle}</p>
          <p>
            <img
              src="/images/Logo_color_3_small_no_bg.png"
              alt={displayName}
              style={{ width: '100%', maxWidth: '125px', height: 'auto' }}
              className="logo-image"
            />
          </p>
          <p>&nbsp;</p>
        </div>

        {/* Nav */}
        <nav id="nav" className={mobileOpen ? 'mobile-open' : undefined}>
          <ul>
            {menuItems.map((root) => {
              const label = truncateText(pick(root.name, root.nameZh, root.nameZhHans));
              const isHomeItem = root.name.trim().toLowerCase() === 'home';
              return (
                <li key={root.contentPageId}>
                  <Link to={resolvePageLink(root)} onClick={() => setMobileOpen(false)}>
                    {label}
                  </Link>
                  {!isHomeItem && root.children && root.children.length > 0 && renderMenuTree(root.children)}
                </li>
              );
            })}
            <li>
              <a href="#language" onClick={(e) => e.preventDefault()}>
                {t('LanguageSelect', 'Language')}
              </a>
              <ul>
                <li>
                  <button
                    type="button"
                    onClick={() => {
                      setLang('en' as LangCode);
                      setMobileOpen(false);
                    }}
                  >
                    English
                  </button>
                </li>
                <li>
                  <button
                    type="button"
                    onClick={() => {
                      setLang('zh' as LangCode);
                      setMobileOpen(false);
                    }}
                  >
                    繁體中文
                  </button>
                </li>
                <li>
                  <button
                    type="button"
                    onClick={() => {
                      setLang('zh-Hans' as LangCode);
                      setMobileOpen(false);
                    }}
                  >
                    简体中文
                  </button>
                </li>
              </ul>
            </li>
          </ul>
        </nav>
      </section>

      {/* Main */}
      <section id="main" className="wrapper style2">
        <div className="title">
          <span style={{ fontSize: '1.20em' }}>{pageTitle}</span>
        </div>
        <div className="container">
          <article className="box post">
            <div className="container" style={{ marginTop: '-35px' }}>
              <main role="main">{children}</main>
            </div>
          </article>
        </div>
      </section>

      {/* Upcoming Events Highlights on Home Page */}
      {isHomePage && upcomingEvents.length > 0 && (
        <section id="highlights" className="wrapper style3">
          <div className="title">{t('CalendarEventTitle', 'Upcoming Events')}</div>
          <div className="container">
            <div className="row aln-center">
              {upcomingEvents.map((evnt) => (
                <div key={evnt.eventId} className="col-4 col-12-medium">
                  <section className="highlight">
                    <h3>
                      <Link to={`/events/${evnt.eventId}`}>
                        {pick(evnt.eventName, evnt.eventNameZh, evnt.eventNameZhHans)}
                      </Link>
                    </h3>
                    <div
                      dangerouslySetInnerHTML={{
                        __html: pick(
                          evnt.eventDescription,
                          evnt.eventDescriptionZh,
                          evnt.eventDescriptionZhHans
                        ),
                      }}
                    />
                    <p>{new Date(evnt.eventDate).toLocaleString()}</p>
                    <ul className="actions">
                      <li>
                        <Link to={`/events/${evnt.eventId}`}>
                          {t('LearnMoreText', 'Learn More')}
                        </Link>
                      </li>
                    </ul>
                  </section>
                </div>
              ))}
            </div>
          </div>
        </section>
      )}

      {/* Footer */}
      <section id="footer" className="wrapper">
        <div className="title">{t('Restofit', 'Connect With Us')}</div>
        <div className="container">
          <header className="style1">
            <div style={{ margin: '10px 0px' }}>
              <Link to="/donate" style={{ width: '120px' }} className="button large style1">
                {t('DonateButtonText', 'Donate')}
              </Link>
              <br />
              <br />
            </div>
            <h2>{t('Mailinglist', 'Newsletter')}</h2>
            <p>{t('Stayuptodate', 'Stay up to date with our latest events and teachings.')}</p>
          </header>

          <div className="row">
            <div className="col-6 col-12-medium">
              <section>
                <form onSubmit={handleSubscribe}>
                  <div className="row gtr-50">
                    <div className="col-6 col-12-small">
                      <input
                        type="text"
                        value={firstName}
                        onChange={(e) => setFirstName(e.target.value)}
                        placeholder={t('FirstNamePlaceholder', 'First Name')}
                      />
                    </div>
                    <div className="col-6 col-12-small">
                      <input
                        type="text"
                        value={lastName}
                        onChange={(e) => setLastName(e.target.value)}
                        placeholder={t('LastNamePlaceholder', 'Last Name')}
                        required
                      />
                    </div>
                    <div className="col-12 col-12-small">
                      <input
                        type="email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        placeholder={t('EmailPlaceholder', 'Email')}
                        required
                      />
                    </div>
                    <div className="col-12">
                      <ul className="actions">
                        <li>
                          <input
                            type="submit"
                            className="style1"
                            value={t('SubscribeButtonText', 'Subscribe')}
                          />
                        </li>
                      </ul>
                    </div>
                  </div>
                </form>
                {subscribeMsg && (
                  <div className="success-message" style={{ display: 'block' }}>
                    {subscribeMsg}
                  </div>
                )}
              </section>
            </div>

            <div className="col-6 col-12-medium">
              <section className="feature-list small">
                <div className="row">
                  <div className="col-6 col-12-small">
                    <section>
                      <h3 className="icon solid fa-home">{t('Mailingaddress', 'Mailing Address')}</h3>
                      <p>
                        The Buddhist Association of Colorado
                        <br />
                        <a href="https://maps.apple.com/?address=8965%20W.%20Dartmouth%20Place,%20Lakewood,%20CO%2080227">
                          8965 W. Dartmouth Place,
                          <br />
                          Lakewood, CO 80227
                        </a>
                      </p>
                    </section>
                  </div>
                  <div className="col-6 col-12-small">
                    <section>
                      <h3 className="icon solid fa-comment">{t('Social', 'Social')}</h3>
                      <p>
                        <a href="http://www.facebook.com/DanFoSi" target="_blank" rel="noreferrer">
                          FaceBook
                        </a>
                        <br />
                        <a
                          href="https://www.youtube.com/@BuddhistAssociationofColorado"
                          target="_blank"
                          rel="noreferrer"
                        >
                          YouTube
                        </a>
                      </p>
                    </section>
                  </div>
                  <div className="col-6 col-12-small">
                    <section>
                      <h3 className="icon solid fa-envelope">{t('EmailPlaceholder', 'Email')}</h3>
                      <p>
                        <a href="mailto:baocden@yahoo.com">baocden@yahoo.com</a>
                      </p>
                    </section>
                  </div>
                  <div className="col-6 col-12-small">
                    <section>
                      <h3 className="icon solid fa-phone">{t('Phone', 'Phone')}</h3>
                      <p>+1-303-985-5506</p>
                    </section>
                  </div>
                </div>
              </section>
            </div>
          </div>

          <div id="copyright">
            <ul>
              <li>&copy; copyright Buddhist Association of Colorado {new Date().getFullYear()}</li>
              <li>
                <Link to="/sitemap">{pick('Site Map', '網站地圖', '网站地图')}</Link>
              </li>
              <li>
                <Link to="/admin/login">Admin</Link>
              </li>
            </ul>
          </div>
        </div>
      </section>
    </div>
  );
}
