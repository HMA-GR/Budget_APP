# Bütçem

Kişisel Android bütçe uygulaması. Bu depo, yedeği alınmış Bütçem 0.5.2 APK’sından başlayarak uygulamanın kurtarılabilir bir sürümünü muhafaza eder. `baseline/` içinde doğrulanabilir orijinal paket bulunur. Kişisel bütçe yedekleri ve imzalama anahtarları depoya eklenmez.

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

GitHub Actions temiz bir ortamda aynı komutu çalıştırır ve imzasız APK üretir. Yerel çıktı `build/Butcem-0.5.3-unsigned.apk` yolundadır. İmzalı dağıtım için kullanıcıya teslim edilmiş PKCS#12 anahtarı ve parola dosyasını özel bir yerde tut. Bunları, bütçe yedeğini veya kişisel ekran görüntülerini GitHub’a ekleme. Anahtar dosyasını ve parolasını şifreli bir parola yöneticisi veya özel bir kasada yedekle. Her sürümde aynı anahtarı ve artan sürüm kodunu kullan.

```sh
java -cp .tool-cache/apksig.jar scripts/SignApk.java \
  build/Butcem-0.5.3-unsigned.apk build/Butcem-0.5.3.apk \
  /private/Butcem-imzalama.p12 /private/Butcem-imzalama-parolasi.txt
```

Yeni paket kimliği `tr.hmagr.butcem`. Önceki `tr.hmagr.butcem.demo` kurulumu telefonda kalabilir. Yeni uygulamada **Ayarlar → Yedekten geri yükle** ile önceden aldığın JSON dosyasını seç. Kayıtları ve aylık ödeme listesini kontrol ettikten sonra hangi kurulumu saklayacağına karar ver. Yeni sürümün bildirim izni kendine aittir.
