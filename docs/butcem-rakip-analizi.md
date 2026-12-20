# Bütçem için bütçe planlama uygulamaları araştırması

**İnceleme tarihi** 20 Aralık 2026

**Karşılaştırılan Bütçem sürümü** 0.5.3, `c3d563a`

Bütçem aylık gelir ve giderleri planlıyor, kategori limitlerini ileri aylara uyguluyor ve kredi kartı ekstrelerini takip ediyor. 11 uygulamanın karşılaştırmasında ilk adım olarak mevcut limitleri daha kullanışlı hâle getiren üç özellik öne çıkıyor. **Kategori devri** kullanılmayan bütçeyi sonraki aya taşır, **limit uyarıları** aşım yaklaşırken haber verir, **plan–gerçekleşen raporu** ise limitin birkaç aydır yetersiz kalıp kalmadığını gösterir. **Tarihli birikim hedefleri** ve **gün bazlı nakit akışı tahmini** daha ileri planlamaya yardımcı olur.

## Kapsam ve doğrulama

Bütçem karşılaştırması README, süre ve limitlerin uygulama kodu ve 0.5.3 APK’sındaki ekranlar, kayıt modelleri ve manifest üzerinden yapıldı. Tam Kotlin çalışma ağacı elde olmadığı için “bulunamadı” ifadesi incelenen sürümde kullanıcıya sunulan bir iş akışının doğrulanamadığını belirtir. Uygulamalar kurularak veya banka hesapları bağlanarak test edilmedi. [Bütçem README](../README.md) · [Tekrar ve limit kuralları](../src/main/java/tr/hmagr/butcem/RepeatRules.java) · [APK entegrasyonu](../scripts/patch_apk.py)

Rakip özellikleri için Google Play’in Türkiye’ye yönelik açıklamaları, Türkiye App Store açıklamaları, üreticilerin kullanım kılavuzları ve F-Droid’in resmî katalog kayıtları incelendi. Doğrudan açılan **9 Google Play ve 8 App Store** sayfasında uygulama, yayıncı ve açıklama eşleştirildi. Özellikler yayıncının ilgili platform için bildirdiği kapsamda ele alındı. Mağaza doğrulamasının kapsamı herkese açık liste ve açıklamalarla sınırlı. Depodaki kaynak belgeleri incelenen commit’lere sabitlendi. [Mağaza kaynakları](#kaynak-dizini)

## İncelenen uygulamalar

| Uygulama | Nasıl bütçe planlatıyor? | Bütçem için incelenen yetenekler |
| --- | --- | --- |
| **Cashew** | Android, iOS ve web sürümleri bulunan harcama ve bütçe uygulaması. Kullanıcı ayrı bütçeler açabiliyor, işlemleri bu bütçelere dahil edebiliyor ve haftalık, aylık ya da özel bir tarih aralığı seçebiliyor. | Tarih aralıklı seyahat bütçesi, işlem bağlanabilen birikim hedefleri, farklı hesaplar ve para birimleri, biyometrik erişim, CSV girişi. [Ürün açıklaması][C1] · [Google Play][GP1] · [App Store][AS1] |
| **My Expenses (Harcamalarım)** | Android uygulaması bütçe, hesap ve ekstre takibine odaklanıyor. Google Play açıklaması işlemleri bölmeyi, makbuz taramayı ve geçmiş eğilim grafiklerini de listeliyor. | Hesaplar arası transfer ve mutabakat, CSV/QIF, OCR ile fişten kayıt. Mağazada OCR ve doğrudan banka bağlantısı profesyonel paket altında, banka bağlantısı ise Almanya için belirtiliyor. [Ürün açıklaması][M1] · [F-Droid katalog kaydı][F1] · [Google Play][GP2] |
| **Money Manager Ex (MMEX)** | Masaüstü kılavuzu dönemsel bütçeleri ve ileri tarihli nakit akışı raporlarını açıklıyor. Android mağaza açıklaması bütçelerin salt okunur olarak görüntülendiğini belirtiyor. iPhone açıklaması hesaplar, bütçeler, etiketler ve bölünmüş işlemleri listeliyor. | Hesap bazlı nakit tahmini için masaüstü kılavuzu, mobil bölünmüş işlem ve etiket için iPhone kaydı incelendi. [Masaüstü kılavuzu][X2] · [Android açıklaması][X3] · [F-Droid katalog kaydı][F2] · [Google Play][GP3] · [App Store][AS2] |
| **Actual Budget** | Yerel öncelikli kişisel finans aracı. Zarf bütçesinde mevcut para kategorilere tahsis ediliyor, kullanılmayan kategori bakiyesi sonraki aya geçiyor ve kategoriler arasında ödenek taşınabiliyor. | Kategori devri, kullanılabilir para tahsisi, işlem dosyası içe aktarma ve kategori kuralları. [Ürün açıklaması][A0] · [Bütçeleme kılavuzu][A1] · [İçe aktarma][A2] · [Kurallar][A3] |
| **Paisa** | Metin tabanlı Ledger kayıtlarını kullanan kişisel finans yöneticisi. Planlı kalemleri bütçe hesabına dahil ediyor, dönemler arası devir yapıyor ve birikim hedefleri için aylık katkı veya hedef tarih tahmini hesaplıyor. | Hedefe kalan katkıyı hesaplama, devreden bakiye ve aylık tekrarın ötesine geçen ödeme takvimleri. [Ürün tanıtımı][P0] · [Bütçe][P1] · [Birikim hedefleri][P2] · [Tekrarlanan işlemler][P3] |
| **YNAB** | Harcamadan önce esnek bir plan kurmaya, hedef ilerlemesini izlemeye ve borç ödemelerini planlamaya odaklanıyor. | Ortak bütçe planları ve ek ödemenin vade ile faiz üzerindeki etkisini hesaplayan Kredi Planlayıcısı. [Google Play][GP4] · [App Store][AS3] |
| **Goodbudget** | Sanal zarflarla harcanabilir parayı bölüştürüyor. Hedef ve yıllık zarflar, planlı zarf doldurma, kullanılmayan paranın devri ve ortak bütçe sunuyor. | Yıllık giderler için önceden para ayırma, paylaşılan hane bütçesi, zarf bazlı rapor ve borç ilerlemesi. CSV dışa aktarma ve OFX/QFX içe aktarma web işlevi olarak listeleniyor. [Google Play][GP5] · [App Store][AS4] |
| **Wallet by BudgetBakers** | Hesapları ve bütçeleri bir araya getiriyor. iOS sayfasında tek seferlik ve tekrar eden bütçeler, günlük izleme ve otomatik banka güncellemeleri premium başlığı altında yer alıyor. | Seçili hesabı paylaşma, kategori gruplarıyla bütçe oluşturma, otomatik sınıflandırma ve Türkiye’deki banka kapsamına ilişkin yayıncı beyanı. [Google Play][GP6] · [App Store][AS5] |
| **Spendee** | Harcama bütçelerini faturalar, abonelikler ve planlanan hareketlerle birlikte izliyor. Google Play açıklaması yaklaşan ödemeleri takvimde ve gerçekleşmemiş hareketleri tahmin grafiğinde gösterdiğini belirtiyor. | Ödeme takvimi, bütçe ilerleme bildirimi, ortak cüzdan, fiş tarama ve Android ana ekran araçları. [Google Play][GP7] · [App Store][AS6] |
| **Money Manager (Realbyte)** | Hesap, kart ve gider takibini haftalık, aylık ve yıllık planlamayla birleştiriyor. Ay başlangıcı değiştirilebiliyor. | Maaş dönemine göre bütçe, alt kategoriler, grafikle bütçe karşılaştırması, hesaplar arası düzenli transfer ve tekrar kullanılabilir ödeme profilleri. [Google Play][GP8] · [App Store][AS7] |
| **Monefy** | Az alan doldurarak hızlı kayıt girişi, seçilebilir rapor dönemi ve kategori dağılım grafiği sunuyor. | Hızlı kayıt, Android ana ekran araçları, hesaplar ve kullanıcının kendi Drive veya Dropbox hesabıyla eşitleme. [Google Play][GP9] · [App Store][AS8] |

## Bütçem’de bugün bulunan özellikler

| Alan | 0.5.3’te görülen davranış |
| --- | --- |
| Gelir, gider ve geçmiş | Kategori ve not ile kayıt, aylık gelir ve gider özeti, tarih aralığı, kategori, kart, işlem türü ve metin sorgusuyla geçmiş filtreleme. `BudgetEntry`, `BudgetMonth` ve `HistoryFilter`. |
| Dönem ve plan | Tek seferlik ve aylık tekrar eden gelir/gider planları. Tekrarlarda başlangıç ayı dahil süre seçilebiliyor. Aylık kategori limitleri 1–60 aya uygulanabiliyor. `Plan`, `BudgetProfile.limits` ve `RepeatRules`. |
| Kartlar ve ödemeler | Kredi kartı limiti, hesap kesim ve son ödeme tarihi, taksit, ekstre ödemesi, iade ve erken taksit kapama. Rutin ödemeler için kontrol ve hatırlatma. Gideri karta taşıma işlemi de mevcut. `CreditCard`, `Ledger`, `PaymentTrackingKt` ve `BudgetViewModel`. |
| Veri taşıma | Bütçem’in kendi JSON yedeğini dışa aktarma, geri yükleme önizlemesi ve geri yükleme. `BudgetBackup` ve `BudgetViewModel`. |

## Özellik farkları ve kullanım örnekleri

### 1. Kategori bakiyesini sonraki aya devretme

- **Rakiplerde** Actual Budget ve Paisa kullanılmayan kategori tutarını sonraki aya taşıyor. Goodbudget’ın Android açıklaması da sanal zarflardaki kullanılmayan paranın yeni aya aktarılmasını listeliyor. [Actual bütçeleme kılavuzu][A1] · [Paisa bütçe kılavuzu][P1] · [Goodbudget Google Play][GP5]
- **Bütçem’deki fark** 1–60 aya limit uygulamak, gelecek ayın başlangıç limitini ayarlıyor. Önceki ayın gerçekleşen harcamasından otomatik devir hesaplayan bir akış bulunamadı.
- **Ne işe yarar?** Bakım, giyim veya hediye gibi düzensiz giderler için ayrılan tutar birkaç ay birikebilir. 4.000 TL ayrılan kategoride 3.100 TL harcanırsa, devir açıkken sonraki ayın 4.000 TL tabanına 900 TL eklenir. İlk sürümde kategori bazında pozitif devir seçeneği ve devreden tutarın ayrıca gösterilmesi yeterli olur. Geçmiş harcama düzeltilirse sonraki ayların devirleri tutarlı biçimde yeniden hesaplanmalı.

### 2. Tarihli birikim ve harcama hedefleri

- **Rakiplerde** Cashew işlemlerin hedeflere bağlanmasını ve ilerlemenin izlenmesini sağlıyor. Paisa hedef tarihinden gerekli aylık katkıyı veya katkı tutarından tahmini bitiş tarihini hesaplıyor. Goodbudget hedef ve yıllık zarfları, YNAB ise hedef ilerlemesini görselleştirmeyi listeliyor. [Cashew özellikleri][C1] · [Paisa birikim hedefleri][P2] · [Goodbudget Google Play][GP5] · [YNAB App Store][AS3]
- **Bütçem’deki fark** Gelir ve gider için tekrar planı var. Hedef tutarı, tarih, ayrılan para ve kalan katkıyı birlikte izleyen bir model bulunamadı.
- **Ne işe yarar?** 12.000 TL’lik bir hedefe 3.000 TL ayrılmış ve üç katkı dönemi kalmışsa, getiri varsaymadan dönem başına 3.000 TL gerektiği görülebilir. Kullanıcı hedef tarihini veya katkısını erken ayarlayabilir. Hedef için para ayırma, bütçe özetinde ikinci kez gider oluşturmamalı.

### 3. Gün bazlı nakit akışı tahmini

- **Rakiplerde** MMEX hesaplara ait planlı işlemlerden gelecekte kullanılabilir fonu aylık olarak tahmin ediyor. Spendee Android grafiğinde henüz gerçekleşmemiş hareketleri taralı alan ve kesikli çizgiyle gösterdiğini belirtiyor. Bütçem için öneri gün bazında 30–90 günlük pencere ve gerçekleşen hareketlerle tahminin görsel olarak ayrılması. [MMEX nakit akışı kılavuzu][X2] · [Spendee Google Play][GP7]
- **Bütçem’deki fark** Aylık gelir/gider özeti, ödeme tarihleri ve planlı kayıtlar var. Açılış bakiyesinden başlayıp yaklaşan ödeme ve gelirleri gün sırasıyla işleyerek en düşük bakiyeyi hesaplayan görünüm bulunamadı.
- **Ne işe yarar?** Bugünkü bakiye 5.000 TL, yarınki ekstre ödemesi 6.000 TL ve üç gün sonraki gelir 2.000 TL ise dönem sonunda 1.000 TL kalmasına karşın ekstre gününde 1.000 TL açık oluşur. İlk sürüm elle girilen bir açılış bakiyesiyle çalışabilir. Kart alışverişi kategori harcaması olarak izlenirken karttan çıkan nakit ödeme tarihinde tahmine bir kez girmeli. Tutarı girilmemiş rutin ödemeler kullanıcıya belirtilmeli.

### 4. Maaş döngüsü, seyahat veya etkinlik için ayrı bütçeler

- **Rakiplerde** Cashew haftalık, aylık veya özel tarih aralıklı bütçeler oluşturuyor ve işlemleri seçilen bütçeye bağlayabiliyor. Realbyte ayın başlangıç gününü değiştirmeyi, Wallet ise kategori bileşimiyle tek seferlik veya tekrar eden bütçeler oluşturmayı listeliyor. [Cashew App Store][AS1] · [Realbyte App Store][AS7] · [Wallet App Store][AS5]
- **Bütçem’deki fark** Kategori limitleri takvim ayına bağlı. Başlangıç ve bitiş günü olan eşzamanlı bir alt bütçe bulunamadı.
- **Ne işe yarar?** 28 Temmuz–4 Ağustos tatilinin iki aya yayılan masrafı 15.000 TL’lik tek bir bütçede izlenebilir. Maaşını ayın 15’inde alan kullanıcı harcama aralığını maaşa göre belirleyebilir. Alt bütçe aynı işlemleri referans alırsa aylık toplamda ikinci bir kayıt oluşmaz.

### 5. Mevcut parayı kategorilere tahsis etme ve ödenek taşıma

- **Rakiplerde** Actual Budget mevcut fonların ne kadarının kategorilere ayrıldığını ve ne kadarının tahsis beklediğini gösteriyor. Goodbudget zarflar arası aktarım, planlı zarf doldurma ve zarf bakiyesini hesap bakiyesiyle birlikte izleme sunuyor. [Actual bütçeleme kılavuzu][A1] · [Goodbudget Google Play][GP5] · [Goodbudget App Store][AS4]
- **Bütçem’deki fark** Harcama limitleri girilebiliyor. Bütün limitlerin gerçek kullanılabilir paradan karşılanıp karşılanmadığını gösteren tahsis havuzu bulunamadı.
- **Ne işe yarar?** 20.000 TL kullanılabilir para karşısında 23.000 TL tahsis planı yapan kullanıcı, harcamadan önce 3.000 TL’lik açığı görebilir. Sosyal harcamadan markete 400 TL aktarmak toplam ayrılan parayı değiştirmez. Tam zarf bütçesi, elle girilen güvenilir açılış bakiyesi veya hesap bakiyeleri üzerine kurulabilir.

### 6. Birden çok hesap, transfer ve ekstre mutabakatı

- **Rakiplerde** My Expenses birden çok hesap, hesaplar arası transfer ve banka ekstresi mutabakatı sunuyor. MMEX’in masaüstü kılavuzu da hesap ve hareketlerin mutabakatını açıklıyor. [My Expenses özellikleri][M1] · [MMEX kullanım kılavuzu][X2]
- **Bütçem’deki fark** Kredi kartları ve ekstre durumları takip ediliyor. Nakit, vadesiz ve birikim hesapları için ayrı bakiyeler, bu hesaplar arası bağlı transfer ve banka ekstresi bakiyesiyle mutabakat doğrulanamadı.
- **Ne işe yarar?** Vadesiz hesaptan birikim hesabına 2.000 TL taşındığında kaynak bakiye 2.000 TL azalır, hedef bakiye artar ve gelir/gider toplamı değişmez. Ekstre farkı ayrıca gösterilirse unutulan bir işlem veya mükerrer kayıt daha kolay bulunur. Çoklu para birimi açılırsa özgün para birimi ve işlemde kullanılan kur saklanabilir. [Cashew hesap ve kur özellikleri][C1]

### 7. CSV hareket aktarımı ve mükerrer kayıt kontrolü

- **Rakiplerde** Cashew CSV, My Expenses CSV/QIF, Actual ise CSV dahil çeşitli hesap hareketi biçimlerini destekliyor. Actual sütun eşleştirme, önizleme ve mükerrer hareketleri eşleştirme davranışlarını belgeliyor. Goodbudget Android açıklaması OFX/QFX içe aktarma ve mevcut işlemlerle eşleştirmeyi web özelliği olarak listeliyor. [Cashew özellikleri][C1] · [My Expenses Google Play][GP2] · [Actual içe aktarma kılavuzu][A2] · [Goodbudget Google Play][GP5]
- **Bütçem’deki fark** JSON yedeği geri yüklenebiliyor. Banka veya tablo aracı tarafından üretilen CSV hareketlerini mevcut kayıtlara ekleyen bir akış bulunamadı.
- **Ne işe yarar?** Kullanıcı geçmiş kayıtları tek tek yazmadan bütçesini başlatabilir. İlk sürümde tarih, açıklama ve tutar için sütun eşleştirme, `1.250,50` gibi Türkçe sayı biçimleri ve kayıt önizlemesi öncelikli. Aynı dosyanın ikinci aktarımı yeni hareket doğurmamalı. Aynı tarih ve tutardaki iki gerçek alışveriş belirsizse ikisini otomatik birleştirmek yerine karar kullanıcıya bırakılmalı.

### 8. Kategori önerileri ve işlem kuralları

- **Rakiplerde** Actual içe aktarılan metni koşullarla eşleştirip kategori veya alıcı atayabiliyor. Cashew aynı işlem başlıklarına dayanarak kategori atamayı belgeliyor. [Actual kuralları][A3] · [Cashew özellikleri][C1]
- **Bütçem’deki fark** Gelir/gider kategorileri düzenlenebiliyor. Açıklama veya alıcıya göre gelecekteki kayda uygulanacak kullanıcı kuralı bulunamadı.
- **Ne işe yarar?** “İSKİ” içeren bir hareket için “Su” kategorisi önerilirse kayıt girişi hızlanır ve aylık karşılaştırmalar daha tutarlı olur. Aynı işyeri farklı amaçlarla kullanılabildiğinden ilk sürümde öneri ve düzeltme akışı uygun. Kurallar CSV önizlemesinde de kullanılabilir.

### 9. Bir işlemi birden fazla kategoriye bölme ve etiketleme

- **Rakiplerde** MMEX masaüstünde bölünmüş işlemlerde etiket kullanımını belgeliyor. MMEX’in iPhone açıklaması işlem bölmeyi ve etiketleri, Goodbudget ile My Expenses Android açıklamaları da işlem bölmeyi listeliyor. [MMEX kullanım kılavuzu][X2] · [MMEX App Store][AS2] · [Goodbudget Google Play][GP5] · [My Expenses Google Play][GP2]
- **Bütçem’deki fark** Taksit aynı satın almayı dönemlere dağıtıyor. Aynı tarihteki tek işlem için birden çok kategoriye tutar atama veya işlem etiketleri bulunamadı.
- **Ne işe yarar?** 1.500 TL’lik tek fişin 1.000 TL’si markete, 500 TL’si ev eşyasına yazılabilir. Kart hareketinde ve ekstre mutabakatında toplam 1.500 TL kalır. “Taşınma” etiketi, birden fazla ana kategorideki harcamaları aynı amaç altında görmeyi sağlar. Bölünen tutarların toplamı ana tutarla eşleşmeli.

### 10. Çok aylı plan–gerçekleşen raporu

- **Rakiplerde** Cashew geçmiş bütçeleri ve ayrıntılı grafikleri, My Expenses filtrelenebilir dağılım ve geçmiş eğilim grafiklerini, MMEX yapılandırılabilir raporları belgeliyor. [Cashew özellikleri][C1] · [My Expenses özellikleri][M1] · [MMEX kılavuzu][X2]
- **Bütçem’deki fark** Aylık özet ve geçmiş filtreleri var. Aynı kategori için birkaç ayın limitini, gerçekleşen harcamasını ve farkını yan yana gösteren rapor bulunamadı.
- **Ne işe yarar?** Market limitinin üç ay üst üste aşılmasıyla tek seferlik yüksek harcama ayı ayırt edilebilir. Bir kategori seçip son altı ayı karşılaştıran görünüm mevcut kayıtlarla çalışabilir. Kart ödemesi ile kart harcamasını iki kez toplamayacak biçimde mevcut muhasebe kuralları kullanılmalı.

### 11. Haftalık, yıllık ve iş gününe bağlı tekrarlar

- **Rakiplerde** Paisa düzenli kalemler için haftanın belli günü, ayın son günü ve belirli tarihe en yakın iş günü gibi kurallar belgeliyor. [Paisa tekrar kılavuzu][P3]
- **Bütçem’deki fark** Başlangıç ayı dahil süre verilen aylık planlar ve rutin ödeme hatırlatmaları var. Haftalık, yıllık veya iş gününe bağlı tekrarlama seçimi bulunamadı.
- **Ne işe yarar?** Haftalık gelir veya yıllık sigorta primi gerçek sıklığıyla takvime girer ve nakit tahmini daha az elle düzeltme gerektirir. İlk adım haftalık ve yıllık tekrar olabilir. Ay sonu, 29 Şubat ve geçmişte gerçekleşmiş kayıtlarla eşleşme için beklenen davranış tanımlanmalı.

### 12. Uygulama kilidi ve isteğe bağlı cihazlar arası eşitleme

- **Rakiplerde** Cashew biyometrik kilit, Google Drive yedeği ve cihazlar arası eşitleme sunuyor. My Expenses parola veya cihaz ekran kilidiyle erişim koruması belgeliyor. [Cashew özellikleri][C1] · [My Expenses özellikleri][M1]
- **Bütçem’deki fark** Elle JSON yedeği alınabiliyor. Uygulamaya özel kilit veya sürekli eşitleme doğrulanamadı. APK manifestinde internet izni görülmedi.
- **Ne işe yarar?** Uygulama kilidi, kilidi açık telefon başka birine verildiğinde bütçe görünümüne erişimi sınırlayabilir. Eşitleme ise telefon ve tablet arasında dosya taşıma işini azaltabilir. Eşitleme, cihazlar çevrimdışı düzenleme yaptığında silme ve değişiklik çakışmalarının çözülmesini gerektirir. Cihaz kilidi özelliği bağımsız olarak değerlendirilebilir.

### 13. Banka hareketlerini otomatik alma

- **Rakiplerde** Actual üçüncü taraf sağlayıcı üzerinden bankadan uygulamaya tek yönlü hareket almayı belgeliyor. Wallet Türkiye Google Play açıklamasında Garanti, İş Bankası, Ziraat ve Yapı Kredi dahil banka adları yayınlıyor. Bu liste yayıncı beyanı düzeyinde doğrulandı. My Expenses doğrudan banka eşitlemesini Almanya için listeliyor. [Actual banka bağlantısı kılavuzu][A4] · [Wallet Google Play][GP6] · [My Expenses Google Play][GP2]
- **Bütçem’deki fark** Bankaya hesap bağlama veya banka hareketlerini otomatik içe alma akışı bulunamadı.
- **Ne işe yarar?** Düzenli hareketler otomatik geldikçe kayıt yükü azalabilir. Bu değeri değerlendirmek için Türkiye’de hedef bankaların kapsamı, kullanıcının verdiği izinler, sağlayıcı maliyeti ve mükerrer hareketlerin nasıl yönetileceği doğrulanmalı. CSV aktarımı, banka bağlantısı olmadan benzer iş yükünün bir kısmını azaltabilir.

### 14. Kategori limiti yaklaşırken bildirim

- **Rakiplerde** Spendee kategori bütçelerinde kullanıcının ilerlemesini bildirimlerle takip ettiğini açıklıyor. [Spendee App Store][AS6]
- **Bütçem’deki fark** Rutin ödeme ve ekstre için tarihe bağlı hatırlatmalar var. Harcanan tutarın kategori limitine oranına göre çalışan bildirim bulunamadı.
- **Ne işe yarar?** 5.000 TL’lik market limitinde harcama 4.000 TL’ye ulaştığında kullanıcı 1.000 TL kaldığını alışverişten önce görebilir. Bütçem için örnek eşik yüzde 80. Bildirim kategori bazında açılabilmeli ve aynı eşik bir dönem içinde tekrarlanmamalı. Limit devri açıksa eşik, ekranda kullanılan etkin limite göre hesaplanmalı.

### 15. Planlanan ödemeleri takvimde görmek

- **Rakiplerde** Spendee yaklaşan faturaları ve planlanan gelirleri takvimde, kategori veya hafta bazında gösteriyor. Realbyte iOS’ta takvim görünümü listeliyor. [Spendee Google Play][GP7] · [Realbyte App Store][AS7]
- **Bütçem’deki fark** Tarihli planlar, ekstreler ve rutin ödemeler mevcut. Bunları aynı gün veya hafta üzerinde toplayan takvim görünümü doğrulanamadı.
- **Ne işe yarar?** Kira, ekstre ve telefon faturasının aynı haftaya toplandığı görülebilir. İlk sürüm mevcut kayıtları haftalık bir listede birleştirebilir. Ödeme görünümü tutarı bilinmeyen rutinleri de gösterebilir. Bakiye tahmini ise yalnızca belirli tutarları hesaba katar.

### 16. Ek ödemeli borç kapatma senaryoları

- **Rakiplerde** YNAB’ın Kredi Planlayıcısı faiz ve süre tasarrufunu hesaplıyor. Goodbudget iOS’ta borç ödemesindeki ilerleme raporunu listeliyor. [YNAB Google Play][GP4] · [YNAB App Store][AS3] · [Goodbudget App Store][AS4]
- **Bütçem’deki fark** Ekstre ödeme ve erken taksit kapama işlemleri var. Kalan anapara, faiz, düzenli taksit ve ek ödeme varsayımlarına dayanan bir kredi simülasyonu bulunamadı.
- **Ne işe yarar?** Kullanıcı planlı 1.500 TL kredi taksidine aylık 500 TL eklerse borcun ne zaman bitmesinin beklendiğini ve öngörülen toplam faiz farkını karşılaştırabilir. Sonuç kullanılan faiz, ücret ve erken ödeme varsayımlarını göstermeli. Hesaplama mevcut borç veya ekstre kaydını değiştirmeden çalışmalı.

### 17. Ortak bütçe ve seçili hesapları paylaşma

- **Rakiplerde** YNAB plan paylaşımını, Goodbudget farklı cihazlardan ortak zarf bütçesini, Wallet seçili hesapların paylaşımını, Spendee ortak cüzdanları listeliyor. [YNAB App Store][AS3] · [Goodbudget Google Play][GP5] · [Wallet Google Play][GP6] · [Spendee Google Play][GP7]
- **Bütçem’deki fark** Yerel kayıtlar ve JSON yedeği mevcut. İki kullanıcının aynı bütçeye katkı yapabildiği, kişisel hesap erişimini kapsam dışında tutan bir paylaşım akışı bulunamadı.
- **Ne işe yarar?** Ev arkadaşları kira, market ve faturaları ortak bir bütçede görürken kendi kart kayıtlarını özel tutabilir. Cihazlar arası eşitlemeyle birlikte izinler, davetin iptali ve iki kişinin aynı hareketi düzenlemesi gibi durumlar ele alınmalı. En küçük kapsam tek bir ortak bütçenin paylaşılması.

### 18. Fotoğraftan fiş ve makbuz girişi

- **Rakiplerde** Spendee fişten tutar, kategori ve açıklama doldurmayı listeliyor. My Expenses Android açıklamasında OCR ile makbuz bilgilerini çıkarma profesyonel özellikler arasında yer alıyor. [Spendee Google Play][GP7] · [Spendee App Store][AS6] · [My Expenses Google Play][GP2]
- **Bütçem’deki fark** Gelir ve gider düzenleyicileri elle girişe dayanıyor. Fiş fotoğrafından taslak hareket çıkarma akışı bulunamadı.
- **Ne işe yarar?** Bir market fişindeki tarih ve toplam okunup harcama taslağına konabilir. Kullanıcı 1.250,50 TL toplamı ve kategoriyi kaydetmeden önce düzeltip onaylayabilir. İlk sürüm tarih, satıcı ve genel toplamla sınırlı tutulabilir. Fişteki ara toplam, KDV ve genel toplam için hangi alanın seçildiği önizlemede gösterilmeli.

### 19. Ana kategoriler ve alt kategoriler

- **Rakiplerde** Realbyte ana ve alt kategori oluşturmayı, Wallet gelir ve gider alt kategorilerini listeliyor. [Realbyte Google Play][GP8] · [Wallet App Store][AS5]
- **Bütçem’deki fark** Gelir ve gider türlerine göre kategori listeleri ve kategori limitleri var. Kategorileri üst-alt ilişkisinde bağlayıp harcamayı üst grupta toplama modeli bulunamadı.
- **Ne işe yarar?** Kullanıcı “Ulaşım” bütçesini tek toplam olarak görürken “Yakıt”, “Toplu taşıma” ve “Otopark” ayrıntılarını izleyebilir. Üst kategori ve alt kategori limitleri birlikte kullanılırsa gerçekleşen tutar genel özette yalnızca bir kez sayılmalı. Mevcut düz kategoriler ilk açılışta kendi başlarına kullanılabilmeli.

### 20. Ana ekran araçları ve tekrar kullanılabilir kayıt şablonları

- **Rakiplerde** Spendee Android ana ekranından dönem ve bütçe özetini gösterip yeni harcama açmayı, Monefy hızlı kayıt ve ana ekran araçlarını, Realbyte sık giderler için ödeme profillerini listeliyor. [Spendee Google Play][GP7] · [Monefy Google Play][GP9] · [Realbyte App Store][AS7]
- **Bütçem’deki fark** Uygulama içinde kayıt girişi ve zamanlanmış planlar var. Android ana ekran aracı ve istenen anda çağrılabilen gider şablonu doğrulanamadı.
- **Ne işe yarar?** Kullanıcı ana ekrandan gider formunu açabilir, sık kullandığı “Otopark” şablonu kategori ve notu doldurur, değişen tutarı kullanıcı girer. Böylece takvimi olmayan sık harcamalar daha kolay kaydedilir. İlk adım mevcut formu açan bir kısayol olabilir. Özet göstermek isteğe bağlı tutulabilir.

### 21. Dönem ve kategori seçerek tabloya dışa aktarma

- **Rakiplerde** Wallet Android sayfası CSV/XLS/PDF çıktıları, My Expenses CSV/QIF dışa aktarma, Goodbudget ise web’de CSV indirme sunuyor. [Wallet Google Play][GP6] · [My Expenses Google Play][GP2] · [Goodbudget Google Play][GP5]
- **Bütçem’deki fark** JSON yedeği uygulama verisini geri yüklemeye yarıyor. Seçili dönemi hesap tablosuna uygun biçimde dışa aktaran iş akışı bulunamadı.
- **Ne işe yarar?** Kullanıcı son üç ayın ev giderlerini tabloya alabilir veya sadece iş giderlerini bir masraf beyanına ekleyebilir. İlk sürüm için tarih aralığı, kategori filtresi ve sütunları önceden gösterilen CSV yeterli. Dosyanın yazımında Türkçe karakterler ve Excel’de yorumlanabilecek serbest metin alanları dikkate alınmalı.

## Önerilen geliştirme sırası

| Sıra | Kapsam | Tamamlandığını nasıl anlarız? |
| --- | --- | --- |
| **1** | Kategori devri, limit bildirimi ve çok aylı plan–gerçekleşen görünümü | Kategoriye isteğe bağlı devir açılabiliyor. Geçmiş düzeltmesinden sonra yeni bakiye tutarlı hesaplanıyor. Bildirim doğru eşikte bir kez geliyor. Kullanıcı 3–6 aylık limit ve harcamayı birlikte inceleyebiliyor. |
| **2** | Ödeme takvimi, tarihli birikim hedefi ve 30 günlük nakit tahmini | Kullanıcı aynı haftadaki ödemeleri, hedefe kalan katkıyı ve ilk olası açık gününü görebiliyor. Gerçekleşen hareket, plan ve kart ödemesi aynı nakit çıkışını tekrarlamıyor. |
| **3** | CSV içe ve dışa aktarma, ardından kategori önerileri ve hızlı kayıt | Örnek banka dosyası Türkçe tarih ve tutarla doğru okunuyor. Dosya yeniden içe alındığında kayıtlar çoğalmıyor. Kullanıcı seçtiği dönemi dışa aktarabiliyor, kategori önerisini düzeltebiliyor ve sık kullandığı bir şablondan form açabiliyor. |
| **4** | Hesaplar, transfer, mutabakat ve özel dönem bütçeleri | Transferler bakiyeyi değiştiriyor ve gelir/gideri şişirmiyor. Ekstre farkı görülebiliyor. Ayı aşan özel bütçe aynı işlemi yeniden oluşturmadan doğru topluyor. |
| **Sonraki çalışmalar** | İşlem bölme, alt kategoriler, esnek tekrar, borç senaryosu, fiş tarama ve cihaz kilidi | Bölünmüş işlemlerin toplamı korunuyor. Borç tahmininde varsayımlar açık. Fişten okunan tutar kullanıcı onayıyla kaydediliyor. |
| **Entegrasyonlar** | Eşitleme, ortak bütçe ve banka bağlantısı | Cihazlar arası kayıt çakışmaları çözülebiliyor. Paylaşım seçilen bütçeyle sınırlı. Hedef Türk bankalarında desteklenen hesap türleri ve mükerrer hareket kontrolü doğrulanıyor. |

Bütçem bütçe verisini Room modelleri ve sürümlü JSON yedeğiyle taşıyor. Hesap, hedef veya devir ayarı gibi yeni kalıcı veriler eklenirse eski yedekle geri yükleme, yeni yedeği yeniden içe alma ve mevcut kart/taksit/iade hesaplarının sonucu geliştirme kabulüne dahil edilmeli. [Bütçem README](../README.md) · [APK entegrasyonu](../scripts/patch_apk.py)

## Kaynak dizini

- **Actual Budget** [Proje][A0] · [Bütçeleme ve devir][A1] · [İçe aktarma][A2] · [İşlem kuralları][A3] · [Banka bağlantısı][A4]
- **Cashew** [Yayıncı özellik listesi][C1] · [Google Play][GP1] · [App Store][AS1]
- **My Expenses** [Yayıncı açıklaması][M1] · [F-Droid’in sürüm ve paket kaydı][F1] · [Google Play][GP2]
- **Money Manager Ex** [Masaüstü tanıtımı][X1] · [Masaüstü kılavuzu][X2] · [Android açıklaması][X3] · [F-Droid’in sürüm ve paket kaydı][F2] · [Google Play][GP3] · [App Store][AS2]
- **Paisa** [Ürün tanıtımı][P0] · [Bütçe][P1] · [Birikim hedefleri][P2] · [Tekrarlanan işlemler][P3]
- **YNAB** [Google Play][GP4] · [App Store][AS3]
- **Goodbudget** [Google Play][GP5] · [App Store][AS4]
- **Wallet by BudgetBakers** [Google Play][GP6] · [App Store][AS5]
- **Spendee** [Google Play][GP7] · [App Store][AS6]
- **Money Manager (Realbyte)** [Google Play][GP8] · [App Store][AS7]
- **Monefy** [Google Play][GP9] · [App Store][AS8]

[A0]: https://github.com/actualbudget/actual/blob/6083f238f06191fb6592fd60d8e687ce635cb11b/README.md
[A1]: https://github.com/actualbudget/actual/blob/6083f238f06191fb6592fd60d8e687ce635cb11b/packages/docs/docs/budgeting/index.md
[A2]: https://github.com/actualbudget/actual/blob/6083f238f06191fb6592fd60d8e687ce635cb11b/packages/docs/docs/transactions/importing.md
[A3]: https://github.com/actualbudget/actual/blob/6083f238f06191fb6592fd60d8e687ce635cb11b/packages/docs/docs/budgeting/rules/index.md
[A4]: https://github.com/actualbudget/actual/blob/6083f238f06191fb6592fd60d8e687ce635cb11b/packages/docs/docs/advanced/bank-sync.md
[C1]: https://github.com/jameskokoska/Cashew/blob/9cfbe50c16d95429891d44faf5f2c77a3abdb93b/README.md#key-features
[M1]: https://github.com/mtotschnig/MyExpenses/blob/4d55512ba179bacb2bc7fa129fb6c1e9572fba6a/README.md
[X1]: https://github.com/moneymanagerex/moneymanagerex/blob/aaf3230ba3ddc6b61f60ea1d3a77982f5050be0e/README.md
[X2]: https://github.com/moneymanagerex/moneymanagerex/blob/aaf3230ba3ddc6b61f60ea1d3a77982f5050be0e/docs/en_US/index.html
[X3]: https://github.com/moneymanagerex/android-money-manager-ex/blob/65a389993ad881a6e61d91d9e8e42c9132bc7848/README.md
[P0]: https://github.com/ananthakumaran/paisa/blob/d56504ee00b08bb528d0225020b1b550a1cc0ea0/docs/index.md
[P1]: https://github.com/ananthakumaran/paisa/blob/d56504ee00b08bb528d0225020b1b550a1cc0ea0/docs/reference/budget.md
[P2]: https://github.com/ananthakumaran/paisa/blob/d56504ee00b08bb528d0225020b1b550a1cc0ea0/docs/reference/goals/savings.md
[P3]: https://github.com/ananthakumaran/paisa/blob/d56504ee00b08bb528d0225020b1b550a1cc0ea0/docs/reference/recurring.md
[F1]: https://gitlab.com/fdroid/fdroiddata/-/blob/e72fef6ca1b2aec3fe1c4bef580734a4e22a1bd7/metadata/org.totschnig.myexpenses.yml
[F2]: https://gitlab.com/fdroid/fdroiddata/-/blob/e72fef6ca1b2aec3fe1c4bef580734a4e22a1bd7/metadata/com.money.manager.ex.yml
[GP1]: https://play.google.com/store/apps/details?id=com.budget.tracker_app&hl=tr&gl=TR
[GP2]: https://play.google.com/store/apps/details?id=org.totschnig.myexpenses&hl=tr&gl=TR
[GP3]: https://play.google.com/store/apps/details?id=com.money.manager.ex.android&hl=tr&gl=TR
[GP4]: https://play.google.com/store/apps/details?id=com.youneedabudget.evergreen.app&hl=tr&gl=TR
[GP5]: https://play.google.com/store/apps/details?id=com.dayspringtech.envelopes&hl=tr&gl=TR
[GP6]: https://play.google.com/store/apps/details?id=com.droid4you.application.wallet&hl=tr&gl=TR
[GP7]: https://play.google.com/store/apps/details?id=com.cleevio.spendee&hl=tr&gl=TR
[GP8]: https://play.google.com/store/apps/details?id=com.realbyteapps.moneymanagerfree&hl=tr&gl=TR
[GP9]: https://play.google.com/store/apps/details?id=com.monefy.app.lite&hl=tr&gl=TR
[AS1]: https://apps.apple.com/tr/app/cashew-expense-budget-tracker/id6463662930
[AS2]: https://apps.apple.com/tr/app/money-manager-ex/id6683300571
[AS3]: https://apps.apple.com/tr/app/ynab-budget-money-planner/id1010865877
[AS4]: https://apps.apple.com/tr/app/goodbudget-budget-planner/id471112395
[AS5]: https://apps.apple.com/tr/app/wallet-budget-money-manager/id1032467659
[AS6]: https://apps.apple.com/tr/app/spendee-budget-bill-planner/id635861140
[AS7]: https://apps.apple.com/tr/app/money-manager-expense-budget/id560481810
[AS8]: https://apps.apple.com/tr/app/monefy-money-tracker/id1212024409
