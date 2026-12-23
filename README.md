# Bütçem

Kişisel Android bütçe uygulaması. Bu depo, yedeği alınmış Bütçem 0.5.2 APK’sından başlayarak uygulamanın kurtarılabilir bir sürümünü muhafaza eder. `baseline/` içinde doğrulanabilir orijinal paket bulunur. Kişisel bütçe yedekleri ve imzalama anahtarları depoya eklenmez.

## İndir

**[Bütçem 0.5.4 · İmzalı APK’yı indir](https://github.com/HMA-GR/Budget_APP/actions/runs/51389109844/artifacts/17684784824)**

İndirmek için GitHub’a giriş yap. ZIP arşivinde şifreli `.apk.gpg` dosyası ve doğrulama için `.apk.sha256` dosyası bulunur. [APK’yı açma ve doğrulama adımları](#github-actions-ile-imzalı-apk)

GitHub Actions çıktıları 30 gün saklanır. Bağlantının süresi dolduysa veya daha yeni bir sürüm imzalandıysa, `main` dalındaki en son başarılı çalıştırmadan **Artifacts → Butcem-signed-encrypted** çıktısını indir. [İmzalama geçmişi](https://github.com/HMA-GR/Budget_APP/actions/workflows/sign-android.yml?query=branch%3Amain)

## Sürüm 0.5.4

- Uygulamanın başlatıcı simgesi cüzdan görseliyle güncellendi.

## Sürüm 0.5.3

- Tekrarlanan gelir ve gider planları için süre seçilebilir. İlk ay bu süreye dahildir. Eski süresiz planlar aynı biçimde devam eder. Planı düzenlerken kaydedilen süre tekrar gösterilir.
- Kategori limitlerini kaydederken 1–60 ay seçilebilir. Seçili aydaki tutarlar kaydedilir. Diğer aylara değiştirilen limitler uygulanır. Bir tutarı değiştirmeden kaydedersen mevcut limitlerin tamamı seçtiğin aylara aktarılır. Boş bırakarak silme işlemi seçili ayı etkiler. İlerideki aylar ayrı ayrı düzenlenebilir.
- Rutin ödemede hatırlatma açıkken `0` son ödeme günüdür. Eski yedekler mevcut biçiminde içe aktarılır. Yeni yedekleri 0.5.3 ve sonraki uyumlu sürümlerle kullan.

## Kurtarılan proje

Orijinal Kotlin çalışma ağacı mevcut değildi. Ekranları, ödeme hesaplarını ve diğer eski işlevleri korumak için `baseline/Butcem-0.5.2.apk` doğrulanarak yeniden derleme girdisi olarak kullanılıyor. Yeni kurallar ve süre seçimi `src/main/java` altında. `scripts/patch_apk.py` mevcut Android uygulamasının bu kaynakları çağırması için sınırlı entegrasyon değişiklikleri yapıyor. İndirilen araçlar ve temel paket SHA-256 ile sabitleniyor.

Eski planların kimlikleri ve gerçekleşme anahtarları korunuyor. Sınırlı süre için planın saklanan notuna sürüme özgü yapılandırılmış bir önek yazılır. Kullanıcıya gösterilen nottan önek ayrılır. Böylece mevcut Room şemasına, yedek alanlarına ve plan kimliğine dokunulmaz. Sonraki tam kaynak kurtarmasında bu önek ayrı bir süre alanına taşınabilir.

## Derleme, imzalama ve kayıt taşıma

Linux üzerinde Java 21, Python 3, curl ve unzip ile çalıştır:

```sh
scripts/build.sh
```

GitHub Actions temiz bir ortamda aynı komutu çalıştırır ve imzasız APK üretir. Yerel çıktı `build/Butcem-0.5.4-unsigned.apk` yolundadır. İmzalı dağıtım için kullanıcıya teslim edilmiş PKCS#12 anahtarı ve parola dosyasını özel bir yerde tut. Bunları, bütçe yedeğini veya kişisel ekran görüntülerini GitHub’a ekleme. Anahtar dosyasını ve parolasını şifreli bir parola yöneticisi veya özel bir kasada yedekle. Her sürümde aynı anahtarı ve artan sürüm kodunu kullan.

```sh
java -cp .tool-cache/apksig.jar scripts/SignApk.java \
  build/Butcem-0.5.4-unsigned.apk build/Butcem-0.5.4.apk \
  /private/Butcem-imzalama.p12 /private/Butcem-imzalama-parolasi.txt
```

Yeni paket kimliği `tr.hmagr.butcem`. Önceki `tr.hmagr.butcem.demo` kurulumu telefonda kalabilir. Yeni uygulamada **Ayarlar → Yedekten geri yükle** ile önceden aldığın JSON dosyasını seç. Kayıtları ve aylık ödeme listesini kontrol ettikten sonra hangi kurulumu saklayacağına karar ver. Yeni sürümün bildirim izni kendine aittir.

## GitHub Actions ile imzalı APK

`Sign Android APK` iş akışı elle ve yalnızca `main` dalında çalıştırılır. Uygulamayı derler, imzalama sertifikasını `scripts/android-signer.txt` dosyasındaki SHA-256 parmak iziyle karşılaştırır ve şifreli APK’yı bir Actions çıktısı olarak sunar. Çekme isteği kontrolleri imzalama sırlarına erişmez. GitHub deposu herkese açık olduğu için düz APK, anahtar ve parola bu akıştan yayımlanmaz.

Depoda Secrets yazma yetkisi olan bir GitHub CLI oturumundan bir kez çalıştır:

```sh
scripts/register-signing-secrets.sh /private/Butcem-imzalama.p12 /private/Butcem-imzalama-parolasi.txt
```

Betik sertifikayı karşılaştırır ve `BUTCEM_KEYSTORE_B64` ile `BUTCEM_KEYSTORE_PASSWORD` adlı depo sırlarını kaydeder. GitHub bunların değerlerini daha sonra API veya arayüzden geri vermez. Yetkili çalışma, sırları GitHub Actions içinde kullanır. Depo dışında güvenli bir anahtar ve parola yedeği de gerekir.

Actions çıktısından gelen `.apk.gpg` ve `.apk.sha256` dosyalarını aynı klasöre çıkar. Örneğin 0.5.4 için, GnuPG kurulu bir terminalde:

```sh
{ printf 'Butcem APK v1:'; cat /private/Butcem-imzalama-parolasi.txt; } |
  gpg --batch --pinentry-mode loopback --passphrase-fd 0 \
    --output Butcem-0.5.4.apk --decrypt Butcem-0.5.4.apk.gpg
sha256sum -c Butcem-0.5.4.apk.sha256
```

Android, mevcut Bütçem kurulumunun üzerine yükleme için aynı uygulama kimliğini ve uyumlu imzalama sertifikasını gerektirir. Yeni sertifikaya geçerken önce eski kurulumdaki JSON yedeğini dışa aktar. Aynı uygulama kimliğine sahip eski kurulumu kaldırman gerekiyorsa yeni kuruluma geçtikten sonra **Ayarlar → Yedekten geri yükle** ile kayıtlarını geri al. Yeni anahtarla yayımlanan sürümleri güncellemek için bu anahtarı kullanmaya devam et ve sürüm kodunu artır.

## Kaynakları kurtarma

Güncel derlenebilir proje `main` dalında. `v0.5.3` etiketi bu sürümün kaynak durumunu işaretler. Yeni özellikleri ayrı bir dalda geliştir, GitHub’a gönder ve derleme kontrolü geçtikten sonra PR ile `main` dalına al. Cloud’daki yerel dosyalar tek kopya olarak kalmasın. Sonraki güncellemede APK sürüm kodunu artır ve aynı uygulama kimliğiyle imzalama sertifikasını kullan.

Cloud çalışma alanı kaybolursa GitHub’dan temiz bir kopya al:

```sh
git clone https://github.com/HMA-GR/Budget_APP.git
cd Budget_APP
scripts/build.sh
```

Her `main` güncellemesinde GitHub Actions, **Budget_APP-source-backup** adlı bir Git yedeğini 30 gün saklar. Yedek, `main` geçmişini, sürüm etiketlerini ve derleme tabanını içerir. İş akışı yedekten temiz bir kopya oluşturup derleme tabanının SHA-256 özetini karşılaştırır. Yedeği indirip GitHub dışında da saklayabilirsin.

GitHub erişilemiyorsa **Budget_APP.bundle** dosyasını indirdiğin klasörden geri yükle:

```sh
git clone --branch main ./Budget_APP.bundle Budget_APP
cd Budget_APP
scripts/build.sh
```

İmzalama anahtarı ve kişisel JSON yedekleri Git yedeğinden ayrı tutulur. Derleme ve test için imzalama anahtarı gerekmez. Geçerli kurulumun üzerine yüklenebilen APK için mevcut imzalama anahtarı gerekir.
