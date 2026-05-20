# GymManager

Spor salonu uyelik yonetim sistemi. Java, JDBC ve PostgreSQL ile gelistirilmistir.

## Ozellikler

- Paket, antrenor ve uye yonetimi (CRUD)
- Odeme takibi
- Isimle uye arama
- Detayli uye listesi (JOIN)
- Suresi dolmus uyelerin kontrolu
- Istatistikler (uye sayisi, toplam gelir)

## Gereksinimler

- Java 17+
- Maven
- PostgreSQL

## Veritabani Kurulumu

PostgreSQL'de `gymdb` veritabanini olusturun ve asagidaki SQL dosyasini calistirin:

```
sql/schema.sql
```

## Baglanti Ayarlari

`src/main/java/com/gym/config/DatabaseConfig.java` dosyasinda PostgreSQL kullanici adi ve sifrenizi guncelleyin.

## Calistirma

1. IntelliJ IDEA'da projeyi acin
2. Maven bagimliliklarini yukleyin
3. `Main.java` dosyasini calistirin

## Proje Yapisi

```
src/main/java/com/gym/
  config/       Veritabani baglantisi
  model/        Veri modelleri
  repository/   JDBC ve SQL islemleri
  service/      Is kurallari
  ui/           Konsol menusu
```

## Teknolojiler

- Java 17
- JDBC
- PostgreSQL
- Maven
