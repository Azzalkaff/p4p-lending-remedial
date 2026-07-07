# Mini P2P Lending System

## Project Goal

Membangun sebuah aplikasi P2P Lending berbasis Command Line Interface (CLI) menggunakan Java murni (tanpa framework). Proyek ini ditujukan sebagai implementasi komprehensif dari konsep Object-Oriented Programming (OOP), SOLID Principles, dan Design Patterns. 

Project ini dibuat untuk menunjukkan pemahaman tingkat lanjut terhadap perancangan perangkat lunak yang *clean*, *modular*, dan *testable*, bukan untuk membangun sistem fintech yang siap digunakan di dunia nyata.

---

# Objectives

- Menerapkan pilar OOP (Encapsulation, Inheritance, Polymorphism, Abstraction) secara tepat.
- Memisahkan tanggung jawab setiap class secara tegas (Low Coupling, High Cohesion).
- Menerapkan kelima prinsip SOLID secara menyeluruh.
- Mengimplementasikan Design Pattern (Repository, Factory, Strategy, State) sesuai konteks permasalahan.
- Menulis kode yang *clean*, mudah dibaca, dan *maintainable*.
- Mengimplementasikan *Unit Testing* komprehensif dengan *code coverage* yang tinggi.
- Mendokumentasikan seluruh proses dan keputusan perancangan sistem.

---

# Scope

## Included Features

- **CLI (Command Line Interface)** untuk interaksi pengguna.
- **User Management:** Registration & Role Assignment (Borrower, Lender, Admin).
- **Borrower Features:** Pengajuan pinjaman, pengecekan status, dan pembayaran cicilan.
- **Lender Features:** Melihat daftar pinjaman *open funding*, mendanai pinjaman, melihat portofolio investasi.
- **Admin Features:** Memvalidasi dan menyetujui/menolak pengajuan pinjaman.
- **Transaction History:** Pencatatan setiap aliran dana (funding, repayment).
- **In-Memory Storage:** Semua data disimpan di memory menggunakan Java Collections Framework.

## Excluded Features

- Graphical User Interface (GUI)
- Database Management System (RDBMS/NoSQL)
- Framework backend (Spring Boot, dll)
- Authentication & Authorization Token (JWT, dll)
- Integrasi Payment Gateway
- Notifikasi Email/SMS
- Docker & Microservices architecture

---

# Functional Requirements

## Borrower (Peminjam)
- Register akun sebagai Borrower.
- Submit pengajuan pinjaman (Loan).
- Melihat status seluruh pengajuan pinjaman.
- Melakukan pembayaran cicilan (Repayment).

## Lender (Pendana)
- Register akun sebagai Lender.
- Melihat daftar pinjaman yang berstatus *Open For Funding*.
- Melakukan pendanaan (Fund) pada pinjaman tertentu.
- Melihat daftar investasi dan return yang dihasilkan.

## Admin (Sistem/Operator)
- Login secara *hardcoded* atau menggunakan akun khusus.
- Melihat seluruh pengajuan pinjaman yang *Pending*.
- Melakukan *Approval* (Setuju) atau *Rejection* (Tolak) pada pinjaman.

---

# Non Functional Requirements

- **Language:** Java 21
- **Build Tool:** Maven
- **Testing:** JUnit 5 & Mockito (jika diperlukan)
- **Coverage Tool:** JaCoCo
- **Code Quality:** SonarQube / SonarLint
- **Version Control:** Git

---

# Architecture (Layered)

```mermaid
graph TD
    A[Presentation Layer / CLI] --> B[Service Layer / Use Case]
    B --> C[Repository Layer / Data Access]
    C --> D[Domain Model / Entities]
```

---

# Main Domain Entities

- **User (Abstract/Base Class)**
  - **Borrower** (Extends User)
  - **Lender** (Extends User)
  - **Admin** (Extends User)
- **Loan** (Pinjaman)
- **Investment** (Pendanaan dari Lender ke Loan)
- **Payment** (Pembayaran cicilan dari Borrower)
- **Transaction** (Pencatatan riwayat keuangan)

---

# Loan Flow (State Transitions)

```mermaid
stateDiagram-v2
    [*] --> SUBMITTED: Borrower mengajukan
    SUBMITTED --> PENDING: Verifikasi awal
    PENDING --> REJECTED: Admin menolak
    PENDING --> OPEN_FOR_FUNDING: Admin menyetujui
    OPEN_FOR_FUNDING --> FUNDED: Lender mendanai penuh
    FUNDED --> ON_REPAYMENT: Dana cair & masuk masa cicilan
    ON_REPAYMENT --> COMPLETED: Lunas
    REJECTED --> [*]
    COMPLETED --> [*]
```

---

# Design Principles

## OOP (Object-Oriented Programming)
- **Encapsulation:** Menyembunyikan *state* internal objek (contoh: saldo, list pinjaman) dan hanya mengekspos metode yang aman.
- **Inheritance:** Hierarki pengguna (`Borrower`, `Lender`, `Admin` mewarisi `User`).
- **Polymorphism:** Penggunaan tipe data interface (contoh: implementasi beda-beda dari `InterestStrategy`).
- **Abstraction:** Menyembunyikan detail implementasi *repository* dari *service layer* menggunakan Interface.

---

## SOLID Principles
1. **Single Responsibility Principle (SRP):** Satu class hanya memiliki satu alasan untuk berubah (misal: `LoanRepository` hanya mengurus penyimpanan, `LoanService` mengurus logika bisnis).
2. **Open-Closed Principle (OCP):** Terbuka untuk ekstensi, tertutup untuk modifikasi (misal: mudah menambah strategi bunga baru tanpa mengubah kode lama).
3. **Liskov Substitution Principle (LSP):** Class turunan (seperti `Borrower`) harus bisa menggantikan `User` tanpa merusak logika program.
4. **Interface Segregation Principle (ISP):** Memisahkan interface yang besar menjadi interface yang spesifik (misal: `BorrowerOperations` vs `AdminOperations` dibanding satu `UserOperations` besar).
5. **Dependency Inversion Principle (DIP):** Modul tingkat tinggi (`Service`) bergantung pada abstraksi (`Repository Interface`), bukan pada implementasi konkrit (`InMemoryLoanRepository`).

---

# Design Patterns Terapan

## 1. Repository Pattern
- **Tujuan:** Mengabstraksi logika penyimpanan data *In-Memory* menggunakan `HashMap` atau `ArrayList`.
- **Implementasi:** `UserRepository`, `LoanRepository`.

## 2. Factory Pattern
- **Tujuan:** Menangani logika kompleks dalam instansiasi objek, menyembunyikan detail dari client.
- **Implementasi:** `UserFactory` (untuk membuat Borrower/Lender/Admin), `LoanFactory`.

## 3. Strategy Pattern
- **Tujuan:** Memisahkan algoritma perhitungan agar dapat diganti-ganti secara dinamis saat *runtime*.
- **Implementasi:** `InterestStrategy` (Bunga), dengan implementasi konkrit `FlatInterestStrategy`, `EffectiveInterestStrategy`.

## 4. State Pattern
- **Tujuan:** Menangani perilaku objek `Loan` yang berubah berdasarkan *state* atau statusnya saat ini, menghindari *If-Else* yang panjang.
- **Implementasi:** `LoanState` interface dengan konkrit `PendingState`, `OpenState`, `FundedState`.

## 5. Observer Pattern
- **Tujuan:** Membangun sistem *publish-subscribe* di mana komponen lain otomatis mendapatkan notifikasi ketika status `Loan` berubah (misal: notifikasi ke Lender saat Loan menjadi `OPEN_FOR_FUNDING`).
- **Implementasi:** `Subject` (Loan) dan `Observer` (misal: `LenderNotifier`).

---

# Folder Structure

```text
src/main/java/com/p2p/
├── presentation        # CLI menus, Scanner inputs
├── service             # Logika bisnis, Use Cases
├── repository          # In-memory data storage (Interface & Impl)
├── model               # Domain Entities
│   ├── user            # User, Borrower, Lender, Admin
│   ├── loan            # Loan, Investment, Payment
│   └── enum            # Role, LoanStatus
├── pattern             # Design Patterns implementations
│   ├── strategy        # Interest calculation strategies
│   ├── factory         # Object creation factories
│   └── state           # Loan state transitions
├── exception           # Custom runtime exceptions (e.g., InsufficientFundsException)
├── util                # Helper classes (e.g., IdGenerator, DateUtils)
└── Application.java    # Main class, Entry Point
```

---

# Main Classes Overview

- `User`, `Borrower`, `Lender`, `Admin`
- `Loan`, `Investment`, `Payment`, `Transaction`
- `LoanService`, `UserService`
- `LoanRepository`, `UserRepository`
- `InterestStrategy`, `FlatInterestStrategy`
- `LoanState`, `PendingState`, `FundedState`
- `UserFactory`, `LoanFactory`

---

# Coding Standard & Best Practices

1. **Clean Code & Meaningful Naming:** Nama variabel/method harus deskriptif (misal: `calculateTotalInterest()` bukan `calc()`).
2. **Small Methods & Classes:** Maksimal ~20 baris per method, satu class fokus pada satu hal.
3. **No Duplicate Code (DRY):** Ekstrak kode berulang menjadi *helper* atau *base class*.
4. **Use BigDecimal:** Gunakan `BigDecimal` untuk semua operasi dan representasi tipe uang (Currency) agar presisi desimal terjamin, JANGAN gunakan `double` atau `float`.
5. **Fail-Fast:** Lempar *Custom Exception* di awal fungsi jika parameter tidak valid.

---

# Testing Target

- **Methodology:** Test-Driven Development (TDD) (Red - Green - Refactor)
- **Framework:** JUnit 5 & Mockito
- **Target:** *Unit Test* pada *Service Layer* dan *Pattern Layer*.
- **Metrics:** Minimum **80% Code Coverage** (Branch & Line).

---

# Git Commit Convention (Conventional Commits)

- `feat:` Fitur baru
- `fix:` Bug fix
- `refactor:` Restrukturisasi kode tanpa mengubah fungsionalitas
- `test:` Menambah/memperbaiki test
- `docs:` Perubahan dokumentasi (README, Javadoc)
- `style:` Formatting kode (spasi, indentasi)
- `chore:` Update konfigurasi, dependencies, build task

---

# Success Criteria

Project dianggap **SELESAI** dengan nilai sempurna apabila:

- [ ] Seluruh fitur CLI berjalan lancar tanpa *crash*.
- [ ] Menerapkan ke-4 pilar OOP secara konsisten.
- [ ] Memenuhi 5 prinsip SOLID.
- [ ] Sukses mengimplementasikan minimal 5 Design Pattern (Repository, Factory, Strategy, State, Observer).
- [ ] Menggunakan `BigDecimal` untuk uang.
- [ ] Laporan JaCoCo menunjukkan coverage ≥ 80%.
- [ ] Tidak terdapat *Major/Critical Issue* pada laporan SonarQube.
- [ ] Melampirkan dokumen desain UML (minimal Class Diagram dan Sequence Diagram).
- [ ] Terdapat dokumentasi `README.md` yang jelas mengenai cara build & run aplikasi.