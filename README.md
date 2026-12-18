# Selenium + Cucumber — BIL 002 Kısım 2

Test edilen uygulama: https://www.saucedemo.com

SauceDemo, ödev yönergesinde önerilen, demo hesapları ve gerçek ödeme gerektirmeyen alışveriş akışı sunan bir uygulamadır. Bu projede giriş, çıkış, fiyat sıralama, sepet ve ödeme formu doğrulamaları test edilir. Gerçek kullanıcı hesabı kullanılmaz.

## Kurulum ve çalıştırma

Java 17, Maven 3.9 ve Chrome gereklidir. Selenium Manager uygun ChromeDriver sürümünü otomatik indirir. İlk çalıştırmada internet erişimi gerekir.

```powershell
mvn test
mvn test -Dheadless=false
```

Bu bilgisayarda Java 17 ve Maven'i doğru yoldan çağıran komut dosyası da hazırdır:

```powershell
.\testleri-calistir.cmd
.\testleri-calistir.cmd -Dheadless=false
```

Komut dosyası bu bilgisayarın kurulum yollarını içerir; farklı bilgisayarda standart `mvn test` kullanın. Varsayılan headless moddur. Rapor `target/cucumber.html`, makine tarafından okunabilir sonuçlar `target/cucumber.json` ve `target/cucumber.xml` konumundadır. Her senaryo sonunda ekran görüntüsü rapora eklenir ve `target/screenshots/` altında saklanır. Her senaryo yeni Chrome oturumu açar; çalıştırma sıralıdır.

## Kapsam

| Feature | Senaryo tanımı | Examples sonrası test sayısı | Akış |
|---|---:|---:|---|
| giris.feature | 3 | 6 | Başarılı giriş, dört geçersiz giriş durumu, çıkış |
| sepet.feature | 3 | 3 | Fleece ekleme, Onesie çıkarma, bütün fiyatların sıralanması |
| odeme.feature | 3 | 5 | İki ürünün toplamı ve tamamlanma, üç eksik alan, iptal |
| Toplam | 9 | 14 | Pozitif ve negatif senaryolar |

Gherkin İngilizcedir; yönerge İngilizce senaryolara izin verir. `Scenario Outline + Examples` giriş ve ödeme özelliklerinde kullanılır.

## Page Object Model

| Sınıf | Sorumluluk |
|---|---|
| BasePage | Ortak açık bekleme, alan doldurma ve tıklama |
| LoginPage | Giriş formu ve hata mesajları |
| InventoryPage | Ürün seçme, sıralama, sepet rozeti ve çıkış |
| CartPage | Sepet ürünleri, çıkarma ve ödeme başlangıcı |
| CheckoutPage | Teslimat formu, tutarlar, iptal ve onay |

Step sınıfında locator veya `findElement` yoktur. `WebDriverWait` görünürlük, tıklanabilirlik, URL ve sayfa başlığına göre bekler. `Thread.sleep` kullanılmaz. Tarayıcı `@After` içindeki `finally` bloğunda kapatılır.

## Doğrulanmış sonuç

13 Aralık 2026 tarihinde Windows 11, Temurin Java 17.0.21.1, Maven 3.9.11, Chrome 158.0.8127.108 ve Selenium 4.54.0 ile yerelde çalıştırıldı:

```text
Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

[Çalışma kanıtları](docs/sonuclar/) ve [Kısım 2 raporu](docs/KISIM2_RAPOR.md) repodadır. CI iş akışı `.github/workflows/ci.yml` içinde hazırlanmıştır. [GitHub Actions](https://github.com/Erkan54/bil002-selenium-24010903052/actions/workflows/ci.yml) ve [iki kısmı içeren rapor](https://github.com/Erkan54/bil002-bankaccount-24010903052/blob/main/docs/RAPOR.md).

İlk koşuda sepet geçişindeki eski DOM elemanına erişim `StaleElementReferenceException` verdi. Çözüm olarak sepet URL'si ve `Your Cart` başlığını bekleyen açık bekleme eklendi. Sonraki tam koşu başarılıdır. Cucumber'ın `@SelectClasspathResource("features")` için verdiği tavsiye niteliğindeki uyarı, yönergede istenen koşucu yapısıyla ilgilidir; testlerin çalışmasını engellemez.

18 Aralık 2026 günü temiz bir kopyada Chrome 159 ile yapılan tekrar çalışmasında da 14 senaryo geçti. Selenium, Chrome DevTools için en yakın sürümü (158) seçtiğini bildirdi. Bu senaryolar standart WebDriver işlemleriyle çalışıyor.

Kod ve rapor Codex yardımıyla hazırlandı. Yerel çalışmanın commit yazarı Codex olarak kaydedildi.
