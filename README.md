# Movie Ticket Reservation System

Spring Boot + JPA + Liquibase + PostgreSQL ilə bilet rezervasiya sistemi. Yalnız aktiv istifadəçilər rezervasiya edə bilər. Admin təsdiqi tələb olunur. Təsdiqlənməyən rezervasiyalar 1 saatdan sonra avtomatik silinir.

## Texnologiyalar
- Java 17
- Spring Boot (Web, Data JPA, Transactional)
- PostgreSQL
- Liquibase (database migration)
- Maven

## Endpointlər (base path: `/general`)

| Metod | Endpoint | İzah |
|-------|----------|------|
| POST | `/user/create` | İstifadəçi yarat |
| PATCH | `/user/change-status/{id}` | İstifadəçini aktiv/passiv et |
| POST | `/movie/create` | Film əlavə et (admin) |
| GET | `/movie/all` | Bütün filmləri göstər |
| POST | `/reservation/create` | Rezervasiya yarat |
| PATCH | `/reservation/approve?userId={id}&reservationId={id}` | Rezervasiyanı təsdiqlə (admin) |

## Qaydalar
- Yalnız **aktiv (ACTIVE)** istifadəçilər rezervasiya edə bilər
- Filmdə **availableSeats > 0** olmalıdır
- İstifadəçinin **5-dən çox təsdiqlənmiş (APPROVED)** rezervasiyası ola bilməz
- Rezervasiya **PENDING** statusunda yaranır
- Admin təsdiqlədikdə:
  - Status **APPROVED** olur
  - `approvedAt` vaxtı yazılır
  - `availableSeats` 1 azalır (`@Transactional`)
- **Scheduler** hər 10 dəqiqədən bir işləyir və **1 saatdan çox gözləyən PENDING** rezervasiyaları silir

## Database migrasiyası (Liquibase)
Bütün schema dəyişiklikləri Liquibase ilə idarə olunur. `db/changelog` altında changelog faylları var.

## Necə işə salmaq
1. PostgreSQL-də database yaradın
2. `application.properties` faylında `spring.datasource.url`, `username`, `password` qeyd edin
3. Liquibase avtomatik işləyəcək (schema yaradılacaq)
4. `mvn spring-boot:run`
