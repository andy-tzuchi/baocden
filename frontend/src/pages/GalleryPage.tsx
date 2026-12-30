import { useEffect, useState } from 'react';
import { apiRequest } from '../api/client';
import { PublicLayout } from '../components/PublicLayout';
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
    <PublicLayout pageTitle={pick('Photo Gallery', '相簿', '相册')}>
      <div className="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2">
        <h2>{pick('Photo Gallery', '相簿', '相册')}</h2>
        <select
          value={selectedCategory}
          onChange={(e) => setSelectedCategory(e.target.value)}
          className="form-select"
          style={{ maxWidth: '280px' }}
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
        <p>{pick('No photos yet.', '尚無相片資料。', '尚无相片资料。')}</p>
      ) : (
        <div className="row g-4">
          {photos.map((photo) => (
            <div key={photo.id} className="col-md-4">
              <div className="card h-100">
                <img
                  src={photo.imageFileName}
                  alt={photo.title}
                  className="card-img-top"
                  style={{ objectFit: 'cover', height: '220px' }}
                />
                <div className="card-body">
                  <h5 className="card-title">{photo.title}</h5>
                  <p className="card-text">{photo.description}</p>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </PublicLayout>
  );
}
