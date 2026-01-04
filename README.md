# SmartLibrary – Akıllı Kütüphane Yönetim Sistemi

Bu proje, Java Nesne Yönelimli Programlama (OOP) prensipleri kullanılarak geliştirilmiş
basit bir masaüstü konsol tabanlı kütüphane yönetim sistemidir.

Proje kapsamında kitaplar, öğrenciler ve ödünç alma işlemleri SQLite veritabanı
üzerinden yönetilmektedir.

---

## 🔧 Kullanılan Teknolojiler
- Java (OOP)
- JDBC
- SQLite
- VS Code

---

## 📌 Proje Özellikleri
- Kitap ekleme ve listeleme
- Öğrenci ekleme ve listeleme
- Kitap ödünç verme
- Ödünç alınan kitapları görüntüleme
- Kitap iade alma
- SQLite veritabanı bağlantısı
- PreparedStatement kullanımı
- CRUD işlemleri (Create, Read, Update, Delete)

---

## 🗂️ Proje Yapısı
src/
├─ Main.java
├─ model/
│ ├─ Book.java
│ ├─ Student.java
│ └─ Loan.java
├─ repository/
│ ├─ BookRepository.java
│ ├─ StudentRepository.java
│ └─ LoanRepository.java
└─ db/
└─ Database.java
lib/

---

## 🗄️ Veritabanı Yapısı

**books**
- id
- title
- author
- year

**students**
- id
- name
- department

**loans**
- id
- bookId
- studentId
- dateBorrowed
- dateReturned

---

## ▶️ Uygulamanın Çalıştırılması
1. Projeyi VS Code ile açın
2. SQLite JDBC driver dosyasını `lib` klasörüne ekleyin
3. `Main.java` dosyasını çalıştırın
4. Konsol menüsü üzerinden işlemleri gerçekleştirin

---

## 👨‍🎓 Ders Bilgisi
- Ders: Nesneye Yönelik Programlama / Java
- Proje Türü: Konsol Uygulaması

Bu proje, Java OOP prensiplerine uygun olarak geliştirilmiş olup
veri kalıcılığı SQLite veritabanı ile sağlanmıştır.
