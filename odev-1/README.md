# Payment System Project
Kullanıcının ödeme yöntemi seçip işlem gerçekleştirdiği bir konsol uygulamasıdır.

### Mimari Yapı ve Tasarım

Strategy Pattern, Factory Pattern ve Reflection kullanılarak SOLID prensiplerine uygun bir mimari oluşturulmuştur.
* OCP: Yeni ödeme yöntemi eklemek için mevcut kodu değiştirmek gerekmez, sadece Payment interface'ini implement eden yeni bir sınıf yazmak yeterlidir.
* DIP: PaymentService somut sınıflara değil, Payment abstraction'ına bağımlıdır.

PaymentService (Context): Ödeme işlemlerini yöneten ana sınıftır. Somut sınıflarla değil, doğrudan interface üzerinden haberleşerek bağımlılığı minimize eder.

Payment (Interface): Tüm ödeme yöntemleri için standart bir arayüz sağlar.

Implementasyonlar: Çeşitli ödeme yöntemleri (Credit Card, PayPal vb.) bu interface'i implemente ederek ilgili metodları override eder.