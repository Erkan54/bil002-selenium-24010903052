# Kısım 2 — Selenium + Cucumber raporu

## K2.1 Seçilen uygulama

Uygulama https://www.saucedemo.com adresindeki Swag Labs demo mağazasıdır. PDF'in önerdiği siteler arasındadır. Demo kullanıcılarla, gerçek ödeme yapmadan giriş, katalog, sepet ve ödeme akışlarını test etmeye uygundur. Bu çalışmada yalnızca yayımlanmış `standard_user`, `locked_out_user` demo kullanıcıları ve demo parola kullanıldı. Geçersiz parola ve boş alanlar negatif test girdileridir. Senaryolar sıralı çalışır; siteye yük testi uygulanmaz.

## K2.2 Senaryo tablosu

| Feature | Senaryo tanımı | Çalışan test | Pozitif / negatif | Scenario Outline | Açıklama |
|---|---:|---:|---|---|---|
| giris.feature | 3 | 6 | 2 pozitif, 4 negatif | Evet, 4 Examples satırı | Başarılı giriş, kilitli kullanıcı, yanlış parola, boş kullanıcı/parola, çıkış |
| sepet.feature | 3 | 3 | 3 pozitif | Hayır | Fleece ürününü ekleme, Onesie çıkarma, tüm fiyatları sıralama |
| odeme.feature | 3 | 5 | 2 pozitif, 3 negatif | Evet, 3 Examples satırı | İki ürünün 39.98 USD ara toplamı, vergi-toplam tutarlılığı, sipariş onayı, zorunlu alanlar ve iptal |
| Toplam | 9 | 14 | 7 pozitif, 7 negatif | 2 Outline | Tüm testler geçti |

Her senaryoda en az bir assertion vardır. Sıralama testi bütün fiyat listesini sıralanmış kopyasıyla karşılaştırır. Sepet testleri tam ürün adını ve ürün sayısını doğrular. Ödeme testi iki ürünün ara toplamını, vergi ile toplamın tutarlılığını ve tamamlanma mesajını doğrular. Negatif testler beklenen hata mesajını denetler.

## K2.3 Page Object Model

| Sınıf | Sorumluluk |
|---|---|
| BasePage | WebDriverWait, tıklama ve form doldurma |
| LoginPage | Giriş, hata metni ve giriş sayfası görünürlüğü |
| InventoryPage | Ürünler, rozet, fiyat sıralama, sepet geçişi ve çıkış |
| CartPage | Sepet ürünleri, ürün kaldırma, ödeme başlangıcı |
| CheckoutPage | Teslimat bilgileri, eksik alan hataları, tutarlar, iptal, onay |

`ShoppingSteps` sadece page metotlarını çağırır; çıplak locator içermez. `BrowserSession` Cucumber `@Before/@After` kancalarıyla her senaryo için yeni bir tarayıcı oluşturur, ekran görüntüsünü ekler ve tarayıcıyı `finally` içinde kapatır. Senaryolar ortak sepet veya kullanıcı oturumu paylaşmaz.

## K2.4 Bekleme stratejisi

15 saniyeye kadar `WebDriverWait` kullanılır. Alanlarda görünürlük, butonlarda tıklanabilirlik, sepet geçişinde URL ve `Your Cart` metni, ürün çıkarılmasında ilgili öğe sayısının sıfır olması beklenir. Sayfa yükleme için 40 saniye üst sınır vardır. Sabit `Thread.sleep` yoktur. Headless mod `-Dheadless=false` ile kapatılabilir.

## K2.5 Sorunlar ve çözümleri

İlk tam çalışmada 14 testten biri `StaleElementReferenceException` verdi. `CartPage.products()` sayfa geçişi bitmeden eski katalog öğelerini okuyabiliyordu. `InventoryPage.cart()` içinde hem URL hem sepet başlığı, `CartPage.products()` ve ödeme iptalinde de sepet başlığı beklenecek biçimde düzeltildi. İkinci tam çalışmada 14 testin tamamı geçti. İlk ve son loglar kanıt klasöründedir; ilk başarısızlık ürün hatası olarak raporlanmaz.

Cucumber 7.34.9, yönergede istenen `@SelectClasspathResource("features")` seçimi için paket seçimini öneren bir uyarı üretir. Koşucu, PDF'in açık isteğiyle uyumlu bırakıldı. Uyarı test başarısını etkilemez.

## K2.6 Çalıştırma sonucu

Tarih: 13 Aralık 2026, Europe/Istanbul. Yerel ortam: Windows 11, Java 17.0.21.1, Maven 3.9.11, Chrome 158.0.8127.108, Selenium 4.54.0, Cucumber 7.34.9, JUnit 5.14.1.

```text
Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
Total time: 52.880 s
```

- [Cucumber HTML raporu](sonuclar/cucumber.html)
- [JUnit XML](sonuclar/cucumber.xml)
- [Başarılı çalışma günlüğü](sonuclar/mvn-test-basarili.log)
- [İlk çalışma günlüğü](sonuclar/mvn-test-ilk-deneme.log)
- [Rapor ekran görüntüsü](img/cucumber-rapor.png)

18 Aralık 2026 tarihinde temiz kopyada Chrome 159 ile tekrarlanan yerel çalışmada da 14 senaryo geçti.

Ahmet Nurullah Erkan · 24010903052 · [Kısım 2 deposu](https://github.com/Erkan54/bil002-selenium-24010903052) · [GitHub Actions](https://github.com/Erkan54/bil002-selenium-24010903052/actions/workflows/ci.yml)
