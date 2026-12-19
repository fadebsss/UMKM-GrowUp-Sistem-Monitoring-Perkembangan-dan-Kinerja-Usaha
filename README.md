# UMKM GrowUp
Sistem Monitoring Perkembangan dan Kinerja Usaha UMKM.

Stack: Java 17, Spring Boot 3.4, Thymeleaf, MySQL, Chart.js.

## Menjalankan aplikasi
1. Aktifkan MySQL.
2. Atur username melalui variabel `SPRING_DATASOURCE_USERNAME` jika bukan `root`. Atur password di terminal PowerShell:
   ```powershell
   $env:SPRING_DATASOURCE_PASSWORD = Read-Host "Password MySQL"
   ```
3. Di terminal yang sama, buka folder project dan jalankan `mvn spring-boot:run`.
4. Buka `http://localhost:8080`.

Database, tabel, akun demo, dua data UMKM, dan transaksi mockup dibuat otomatis saat aplikasi pertama dijalankan.

## Akun demo
Admin: admin@growup.test / admin123
Client: andi@growup.test / client123
Client: siti@growup.test / client123

## Halaman
Client: `/client/dashboard`, `/client/usaha`, `/client/transaksi`, `/client/laporan`.
Admin: `/admin/dashboard`, `/admin/umkm`, `/admin/users`.
Login: `/login`, registrasi: `/register`.

Catatan: starter project tugas kuliah. Untuk produksi, tambahkan CSRF protection, validasi input lebih ketat, audit log, pagination, dan backup database.
