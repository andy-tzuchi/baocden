import { createContext, useContext, useState, type ReactNode } from 'react';
import type { LangCode } from '../types/cms';

interface LanguageContextValue {
  lang: LangCode;
  setLang: (lang: LangCode) => void;
  pick: (en: string, zhTw: string, zhCn: string) => string;
}

const LanguageContext = createContext<LanguageContextValue | null>(null);

export function LanguageProvider({ children }: { children: ReactNode }) {
  const [lang, setLang] = useState<LangCode>('zh-TW');

  function pick(en: string, zhTw: string, zhCn: string): string {
    if (lang === 'zh-TW') return zhTw || en;
    if (lang === 'zh-CN') return zhCn || zhTw || en;
    return en || zhTw;
  }

  return (
    <LanguageContext.Provider value={{ lang, setLang, pick }}>
      {children}
    </LanguageContext.Provider>
  );
}

export function useLanguage(): LanguageContextValue {
  const ctx = useContext(LanguageContext);
  if (!ctx) throw new Error('useLanguage must be used within LanguageProvider');
  return ctx;
}
