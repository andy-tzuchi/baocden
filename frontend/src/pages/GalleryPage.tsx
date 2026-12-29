import { useEffect, useState } from 'react';
import { apiRequest } from '../api/client';
import { useLanguage } from '../context/LanguageContext';
import type { PhotoCategory, PhotoGalleryItem } from '../types/cms';

export function GalleryPage() {
  const { pick } = useLanguage();
  const [categories, setCategories] = useState<PhotoCategory[]>([]);
  const [selectedCategory, setSelectedCategory] = useState<string>('');
  const [photos, setPhotos] = useState<PhotoGalleryItem[]>([]);

  useEffect(() => {
    apiRequest<PhotoCategory[]>('/api/public/photo-categories')
      .then(setCategories)
      .catch(() => setCategories([]));
  }, []);

  useEffect(() => {
    const query = selectedCategory ? `?categoryId=${selectedCategory}` : '';
    apiRequest<PhotoGalleryItem[]>(`/api/public/gallery${query}`)
      .then(setPhotos)
      .catch(() => setPhotos([]));
  }, [selectedCategory]);

  return (
    <div className="page-container">
      <div className="toolbar">
        <h1>{pick('Photo Gallery', '相簿', '相册')}</h1>
        <select
          value={selectedCategory}
          onChange={(e) => setSelectedCategory(e.target.value)}
          className="lang-select"
        >
          <option value="">{pick('All Categories', '所有分類', '所有分类')}</option>
          {categories.map((c) => (
            <option key={c.photoCategoryId} value={c.photoCategoryId}>
              {pick(c.name, c.nameZh, c.nameZhHans)}
            </option>
          ))}
        </select>
      </div>

      {photos.length === 0 ? (
        <div className="card">
          <p className="muted">{pick('No photos yet.', '尚無相片資料。', '尚无相片资料。')}</p>
        </div>
      ) : (
        <div className="grid">
          {photos.map((photo) => (
            <article key={photo.id} className="card">
              <h3>{photo.title}</h3>
              <p className="muted">{photo.description}</p>
              <small className="muted">{photo.imageFileName}</small>
            </article>
          ))}
        </div>
      )}
    </div>
  );
}
