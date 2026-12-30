import { PublicLayout } from '../components/PublicLayout';
import { useLanguage } from '../context/LanguageContext';

export function DonatePage() {
  const { pick } = useLanguage();

  const pageTitle = pick(
    'Support the Buddhist Association of Colorado',
    '捐贈',
    '捐赠'
  );
  const pageDesc = pick(
    'Your donations help us maintain our temple, organize events, and spread the teachings of Buddhism. Thank you for your generosity!',
    '您的捐款將幫助我們維護寺廟，組織活動，傳播佛教教義。感謝您的慷慨！',
    '您的捐款将帮助我们维护寺庙，组织活动，传播佛教教义。感谢您的慷慨！'
  );

  return (
    <PublicLayout pageTitle={pick('Donate', '捐贈', '捐赠')}>
      <h2 style={{ marginTop: '50px' }}>{pageTitle}</h2>
      <p>{pageDesc}</p>

      <div className="parent-container">
        <div className="row mt-4">
          <div className="col-md-6">
            <div className="donation-method">
              <h3>Zeffy</h3>
              <p>
                {pick(
                  'Donate through our secure Zeffy portal.',
                  '通過我們安全的Zeffy門戶進行捐贈。',
                  '通过我们安全的Zeffy门户进行捐赠。'
                )}
              </p>
              <div className="mt-3">
                <a
                  href="https://www.zeffy.com/embed/donation-form/c208783b-a214-4d80-84ad-c01f8f2ca3ae?modal=true"
                  target="_blank"
                  rel="noreferrer"
                  className="button style1"
                >
                  {pick('Donate via Zeffy', '通過Zeffy捐贈', '通过Zeffy捐赠')}
                </a>
              </div>
            </div>
          </div>

          <div className="col-md-6">
            <div className="donation-method">
              <h3>Zelle</h3>
              <span>
                {pick(
                  'Send directly to our account using Zelle.',
                  '直接使用Zelle發送到我們的賬戶。',
                  '直接使用Zelle发送到我们的账户。'
                )}
              </span>
              <br />
              <br />
              <span>
                <strong>{pick('Email', '電子郵件', '电子邮件')}:</strong> baocden@yahoo.com
              </span>
              <br />
              <span>
                <strong>{pick('Name', '名稱', '名称')}:</strong> Buddhist Association of Colorado
              </span>
            </div>
          </div>
        </div>

        <div className="row mt-4">
          <div className="col-md-6">
            <div className="donation-method">
              <span>
                <strong>
                  {pick(
                    'Send your donation through Venmo.',
                    '通過Venmo發送您的捐款。',
                    '通过Venmo发送您的捐款。'
                  )}
                </strong>
              </span>
              <br />
              <span>
                <strong>Venmo:</strong> @BuddhistAssociationof-CO
              </span>
              <br />
              <br />
              <img
                className="centered-image"
                style={{ height: '250px' }}
                src="/images/VenmoQRCode.png"
                alt="Venmo QR Code"
              />
            </div>
          </div>

          <div className="col-md-6">
            <div className="donation-method">
              <h3>{pick('Mail a Check', '郵寄支票', '邮寄支票')}</h3>
              <p>
                {pick(
                  'You can also mail a check to our temple address:',
                  '您也可以將支票郵寄到我們的寺廟地址：',
                  '您也可以将支票邮寄到我们的寺庙地址：'
                )}
              </p>
              <address>
                Buddhist Association of Colorado
                <br />
                8965 W. Dartmouth Place
                <br />
                Lakewood, CO 80227
              </address>
            </div>
          </div>
        </div>
      </div>
    </PublicLayout>
  );
}
