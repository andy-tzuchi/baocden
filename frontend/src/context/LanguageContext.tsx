import { createContext, useContext, useEffect, useState, type ReactNode } from 'react';
import { apiRequest } from '../api/client';
import type { LangCode } from '../types/cms';

interface LanguageContextValue {
  lang: LangCode;
  setLang: (lang: LangCode) => void;
  pick: (en: string, zhTw: string, zhCn: string) => string;
  t: (key: string, fallback?: string) => string;
}

const LanguageContext = createContext<LanguageContextValue | null>(null);

export function LanguageProvider({ children }: { children: ReactNode }) {
  const [lang, setLang] = useState<LangCode>('en');
  const [translations, setTranslations] = useState<Record<string, string>>({});

  useEffect(() => {
    apiRequest<Record<string, string>>(`/api/public/translations?lang=${encodeURIComponent(lang)}`)
      .then(setTranslations)
      .catch(() => setTranslations({}));
  }, [lang]);

  function pick(en: string, zhTw: string, zhCn: string): string {
    if (lang === 'zh') return zhTw || en;
    if (lang === 'zh-Hans') return zhCn || zhTw || en;
    return en || zhTw;
  }

  function t(key: string, fallback = ''): string {
    return translations[key] || fallback;
  }

  return (
    <LanguageContext.Provider value={{ lang, setLang, pick, t }}>
      {children}
    </LanguageContext.Provider>
  );
}

export function useLanguage(): LanguageContextValue {
  const ctx = useContext(LanguageContext);
  if (!ctx) throw new Error('useLanguage must be used within LanguageProvider');
  return ctx;
}
