#  Gallerist - Otomobil Galeri Yönetim Sistemi (Backend)

Bu proje, bir otomobil galerisinin envanter yönetimini, müşteri bakiye takibini ve araç satış süreçlerini yöneten kurumsal mimarili bir **Spring Boot** uygulamasıdır. 

Uygulama, sadece temel CRUD işlemlerini değil; dış servis entegrasyonu, güvenlik katmanı ve karmaşık iş mantıklarını (Business Logic) da barındırmaktadır.



---

##  Kullanılan Teknolojiler

* **Java 17 & Spring Boot 3**: Uygulama çekirdeği.
* **Spring Security & JWT**: Stateless kimlik doğrulama ve **Refresh Token** desteği.
* **Spring Data JPA**: Hibernate tabanlı ilişkisel veritabanı yönetimi.
* **TCMB API Integration**: Canlı döviz kuru üzerinden dinamik fiyatlandırma.
* **Global Exception Handling**: Merkezi hata yönetimi ve kurumsal hata raporlama.
* **Lombok & BeanUtils**: Temiz kod yapısı ve hızlı DTO-Entity dönüşümü.

---

##  Öne Çıkan Özellikler

###  Dinamik Kur Entegrasyonu
Proje, araç fiyatlarını TL bazında tutarken, satış anında **TCMB** servislerine bağlanarak o günün canlı USD kurunu çeker. Müşterinin bakiyesi bu kur üzerinden hesaplanarak satışın gerçekleşip gerçekleşemeyeceğine karar verilir.

###  Gelişmiş Satış Mantığı (buyCar)
* Aracın satış durumu kontrolü (`SALABLE` / `SALED`).
* Müşteri bakiyesinin anlık kur üzerinden yetersizlik denetimi.
* Satış sonrası araç statüsünün otomatik güncellenmesi ve müşteri bakiyesinden tutarın düşülmesi.



---

##  Postman Test Senaryoları (Örnek JSON)

Uygulamayı test etmek için aşağıdaki JSON gövdelerini kullanabilirsiniz. Tüm isteklerde `Content-Type: application/json` olmalıdır.

### 1. Kimlik Doğrulama (Auth)
**Kayıt Ol (`POST /register`):**

```json
{
  "username": "ozan_admin",
  "password": "password123"
}
```

**Giriş Yap (POST /authenticate):**

```json

{
  "username": "ozan_admin",
  "password": "password123"
}
```
Not: Gelen accessToken bilgisini kopyalayıp diğer isteklerde Authorization: Bearer <token> olarak kullanın.

### 2. Araç Tanımlama
** Yeni Araç Ekle (POST /rest/api/car/save):**

```json

{
  "plaka": "34GZR1905",
  "brand": "BMW",
  "model": "M4",
  "productionYear": 2024,
  "price": 5000000,
  "currencyType": "TL",
  "carStatusType": "FOR_SALE"
}
```

### 3. Satın Alma İşlemi 
** Aracı Satın Al (POST /rest/api/saled-car/save): **

```json

{
  "galleristId": 1,
  "carId": 1,
  "customerId": 1
}
```

** 📂 Paket Yapısı **

```Plaintext

com.ozandgtn.gallerist
 ├── config          # Güvenlik ve Bean tanımları
 ├── controller      # API Endpoints (RestControllers)
 ├── dto             # Data Transfer Objects (IU & Out)
 ├── entity          # Database Models
 ├── exception       # Custom Exceptions & MessageTypes
 ├── handler         # GlobalExceptionHandler
 ├── jwt             # JWTService & AuthFilter
 ├── repository      # Data Access Layer (JPA)
 ├── service         # Business Logic Layer
 └── utils           # Helper Classes (DateUtils)
 ```
 
###  Kurulum

```Plaintext
Projeyi klonlayın.

pom.xml dosyasını Maven ile güncelleyin.

Uygulamayı çalıştırın (Port: 8080).

Postman ile testlere başlayın.
```


> ⚠️ **Önemli Not:** Güvenlik nedeniyle `JWTService.java` içindeki `SECRET_KEY` ve `CurrencyRatesServiceImpl.java` içindeki TCMB API anahtarı `your_key` olarak bırakılmıştır. Projeyi çalıştırmadan önce bu alanlara kendi geçerli anahtarlarınızı girmeyi unutmayın.