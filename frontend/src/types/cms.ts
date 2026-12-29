export type LangCode = 'en' | 'zh-TW' | 'zh-CN';

export interface ContentPageSummary {
  contentPageId: string;
  name: string;
  nameZh: string;
  nameZhHans: string;
  sortOrder: number;
  pageType: number;
  excludeFromMenu: boolean;
  parentId: string | null;
  children: ContentPageSummary[];
}

export interface ContentPageDetail {
  contentPageId: string;
  name: string;
  nameZh: string;
  nameZhHans: string;
  contentEn: string;
  contentZh: string;
  contentZhHans: string;
  sortOrder: number;
  pageType: number;
  excludeFromMenu: boolean;
  parentId: string | null;
  createdAt: string;
  updatedAt: string;
}

export interface EventItem {
  eventId: string;
  eventName: string;
  eventNameZh: string;
  eventNameZhHans: string;
  eventDescription: string;
  eventDescriptionZh: string;
  eventDescriptionZhHans: string;
  eventDate: string;
  eventSignupEnabled: boolean;
  createdAt: string;
  updatedAt: string;
}

export interface PhotoCategory {
  photoCategoryId: string;
  name: string;
  nameZh: string;
  nameZhHans: string;
  descriptionEn: string;
  descriptionZh: string;
  descriptionZhHans: string;
  sortOrder: number;
}

export interface PhotoGalleryItem {
  id: string;
  title: string;
  description: string;
  imageFileName: string;
  excludeFromGallery: boolean;
  photoDate: string | null;
  photoCategoryId: string | null;
  createdAt: string;
}

export interface AdminProfile {
  adminId: string;
  username: string;
  permissions: string[];
}

export interface LoginResponse {
  token: string;
  admin: AdminProfile;
}
