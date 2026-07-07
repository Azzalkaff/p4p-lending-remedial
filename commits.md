# Git Workflow & Commit Strategy

## 1. Branching Strategy (Best Practices)
Untuk menjaga kode tetap rapi dan memisahkan pekerjaan, kita akan menggunakan pola **Feature Branching** (mirip dengan Git Flow ringan).

- `main` : Branch utama yang berisi kode yang sudah stabil, siap dinilai/dirilis. **Dilarang commit langsung ke `main`**.
- `develop` : Branch integrasi tempat menggabungkan semua fitur yang sudah selesai dikerjakan sebelum digabung ke `main`.
- `feature/<nama-fitur>` : Branch untuk mengembangkan satu fitur spesifik. (Contoh: `feature/user-management`, `feature/loan-core`). Dibuat dari `develop`.
- `fix/<nama-bug>` : Branch untuk memperbaiki bug jika ditemukan error (Contoh: `fix/calculation-error`).

**Alur Kerja (Workflow):**
1. Buat branch fitur dari `develop` (`git checkout -b feature/nama-fitur develop`).
2. Terapkan TDD, lakukan commit di branch fitur.
3. Setelah fitur selesai dan semua test hijau, gabungkan (merge) branch fitur kembali ke `develop`.
4. Jika seluruh fitur sudah lengkap, merge `develop` ke `main` untuk hasil akhir.

---

## 2. Implementasi TDD dalam Commit
Karena proyek ini menggunakan TDD, riwayat commit di branch fitur sebaiknya mencerminkan siklus **Red - Green - Refactor**:
- `test: bikin failing test untuk [fitur]` (Fase RED - test gagal karena kode belum ada)
- `feat: implementasi [fitur] biar test ijo` (Fase GREEN - nulis kode sekadar untuk bikin test lolos)
- `refactor: rapihin logika [fitur]` (Fase REFACTOR - merapikan kode atau memasukkan design pattern)

*Catatan:* Untuk kepraktisan, Anda juga bisa menggabungkan fase Red dan Green dalam satu commit jika unitnya sangat kecil, misal: `feat: bikin user creation dan passing test-nya`.

---

## 3. Rencana Commit (Commit History Plan)
Berikut adalah panduan isi commit (menggunakan format *Conventional Commits* dengan gaya bahasa campuran Indo-Inggris ala developer lokal) berdasarkan alur pengerjaan. 

### Tahap 1: Setup Project (Branch `develop`)
1. `chore: setup awal project dengan Maven dan struktur folder`
2. `chore: konfigurasi plugin JaCoCo dan SonarQube di pom.xml`

### Tahap 2: User Management (Branch `feature/user-management`)
3. `test: bikin failing test untuk entitas User, Borrower, Lender` (RED)
4. `feat: implementasi User base class dan subclass-nya` (GREEN)
5. `test: tambah test untuk UserFactory` (RED)
6. `feat: implementasi UserFactory pattern untuk handle pembuatan role` (GREEN)
7. `refactor: ekstrak logika validasi dari class user biar lebih clean` (REFACTOR)

### Tahap 3: Loan Core & State Pattern (Branch `feature/loan-core`)
8. `test: buat test untuk pembuatan Loan dan transisi state-nya` (RED)
9. `feat: bikin entitas Loan dan interface LoanState` (GREEN)
10. `feat: implementasi concrete state classes (Pending, Open, Funded)` (GREEN)
11. `test: tambah test untuk LoanFactory` (RED)
12. `feat: implementasi LoanFactory untuk bikin objek Loan` (GREEN)

### Tahap 4: Repository Layer (Branch `feature/repository`)
13. `test: buat tests untuk UserRepository dan LoanRepository` (RED)
14. `feat: implementasi in-memory Repository pattern pake HashMap/List` (GREEN)

### Tahap 5: Logika Bisnis / Service Layer (Branch `feature/loan-service`)
15. `test: tambah tests untuk perhitungan InterestStrategy` (RED)
16. `feat: implementasi Strategy Pattern buat kalkulasi bunga` (GREEN)
17. `test: bikin test untuk proses borrower submit pinjaman` (RED)
18. `feat: implementasi logika submit loan di LoanService` (GREEN)
19. `test: buat test untuk proses lender mendanai (fund) pinjaman` (RED)
20. `feat: implementasi logika funding dan entitas Transaction` (GREEN)
21. `test: tambah test untuk pembayaran cicilan (repayment)` (RED)
22. `feat: implementasi entitas Payment dan logika repayment` (GREEN)
23. `feat: implementasi Observer pattern buat notifikasi ke lender saat loan di-approve` (GREEN)
24. `refactor: optimasi dependency dan method-method di LoanService` (REFACTOR)

### Tahap 6: CLI / Presentation Layer (Branch `feature/cli-interface`)
*(TDD biasanya sulit diterapkan secara kaku pada UI/CLI, di tahap ini fokus pada integrasi)*
25. `feat: bikin main menu CLI dan navigasi dasar`
26. `feat: integrasi CLI dengan UserService untuk fitur login/register`
27. `feat: integrasi CLI dengan LoanService untuk menu borrower`
28. `feat: integrasi CLI dengan LoanService untuk menu lender`
29. `feat: integrasi CLI dengan LoanService untuk admin approval`
30. `fix: handle input error, validasi scanner, dan catch exception di CLI`

### Tahap 7: Finalisasi & Rilis (Branch `develop` -> `main`)
31. `docs: lengkapi README dengan cara build & run aplikasi + info design pattern`
32. `chore: final code cleanup, formatting, dan hapus import yang gak kepakai`

---

## 4. Ekspektasi Jumlah Commit
Berdasarkan rencana di atas, diperkirakan akan ada sekitar **30 hingga 40 commit** pada proyek ini. 

Jika Anda benar-benar disiplin memisahkan setiap test yang gagal (RED) dan kode yang berhasil (GREEN) ke dalam commit yang berbeda, jumlahnya bisa dengan mudah mencapai **40 - 50 commit**. Angka ini sangat ideal dan menunjukkan rekam jejak pengembangan yang sangat sehat untuk sebuah project berskala tugas akhir/remedial.
