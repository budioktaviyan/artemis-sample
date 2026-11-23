# Panduan Lengkap Presenter (Speaker Notes & Script)
## Modernizing Core Banking UI at Scale: Jetpack Compose UI Modernization & Google Artemis Autonomous Visual Parity
**Acara:** DevFest Indonesia  
**Presenter:** Android Developer Expert (CIMB Niaga OCTO Mobile)  
**Target Durasi:** 30 - 35 Menit (18 Slide Compact Format: ~1.5 - 2 Menit per Slide + Q&A)

---

## 🧭 Ringkasan Alur Presentasi (6-Act Compact Narrative)
1. **Setting the Stage (Slide 1 - 2)**: Realita skala perbankan jutaan nasabah dan beban layout XML bertingkat yang lambat.
2. **Act 1: The UI North Star (Slide 3 - 4)**: Paradoks modernisasi UI, CIMB Niaga OctoInk Design System (Tokens, Atoms, Molecules), dan standar Stateless Compose dengan Multi-Preview Matrix.
3. **Act 2: Grounded AI & Executable Skills (Slide 5 - 6)**: Mengapa raw LLM gagal/berhalusinasi, kekuatan SOP machine-readable `SKILL.md`, dan pipeline 11-step XML-to-Compose.
4. **Act 3: Autonomous Testing Agent (Slide 7)**: Google Artemis Closed-Loop Agent (Perception to Action, Dynamic-First Coordinate-Fallback).
5. **Act 4: Hero Case Studies (Slide 8 - 11)**: Pembuktian nyata: OCTO Widget (90% AI-generated Glance AppWidget & Compose settings) dan Transfer Own Account (Form Compose, Blueprint 4-Part Rekomendasi A, dan Multi-State Previews).
6. **Act 5: Enterprise Tooling & Artemis Safety Pipeline (Slide 12 - 16)**: 4 instrumen pengaman: Compose Designer Web di browser, Remote Toggle, Artemis Multimodal Agent di HP fisik, A/B Visual Diff Heatmap, dan Inspeksi Paritas Otomatis.
7. **Act 6: Results, Takeaways & Discussion (Slide 17 - 18)**: Efisiensi (+70% velocity, zero incidents), saran praktis untuk tim, dan penutup Q&A.

---

### Slide 1: Title Slide (Cover)
* **Estimasi Waktu:** 1.5 Menit
* **Visual Cue:** Slide cover modern kanvas marun OctoInk (`#160404`), tag OCTO Mobile, Jetpack Compose, dan Google Artemis AI.
* **Stage Tone:** Percaya diri, hangat, antusias membuka sesi DevFest.

#### 🎙️ Naskah Presenter:
> "Halo semuanya, selamat pagi/siang rekan-rekan developer di DevFest Indonesia! Senang sekali bisa berdiri di panggung ini bersama teman-teman komunitas Android enthusiast hari ini.
>
> Hari ini kita akan membahas sebuah topik yang menjadi kegelisahan sekaligus impian banyak mobile engineer di industri: **Modernisasi UI Aplikasi Skala Besar**. Judul sesi kita adalah: *Modernizing Core Banking UI at Scale: Jetpack Compose UI Modernization & Google Artemis Autonomous Visual Parity*.
>
> Di panggung ini, saya ingin membagikan kisah nyata dan *engineering journey* kami di CIMB Niaga OCTO Mobile—bagaimana kami mentransformasi ratusan layar legacy XML menjadi modern Jetpack Compose dengan bantuan AI Executable Skills, dan bagaimana kami memvalidasi paritas visualnya secara otonom menggunakan Google Artemis di perangkat fisik Android nyata tanpa script testing yang rapuh."

---

### Slide 2: Setting the Stage: The Enterprise Scale & Legacy XML Bottlenecks
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Dua kartu komparasi: Karakteristik aplikasi Core Banking vs Bottleneck layout XML.
* **Stage Tone:** Menegaskan bobot perbankan dan rasa sakit legacy XML layout.

#### 🎙️ Naskah Presenter:
> "Mari kita kenali medan pertempuran enterprise kami. OCTO Mobile melayani jutaan nasabah aktif di aplikasi konvensional `[OMO]` dan syariah `[SYA]` dengan volume transaksi masif seperti QRIS Tap via NFC, BI-FAST, dan transfer.
>
> Di dunia core banking, **stability is feature number one**: nol toleransi terhadap downtime maupun regresi visual.
>
> Di sisi lain, kami menghadapi warisan layout XML bertingkat 5 hingga 8 level ViewGroup—LinearLayout di dalam RelativeLayout di dalam FrameLayout—yang memicu latency render tinggi, overdraw parah pada HP entry-level nasabah, dan mutasi imperatif yang membuat tampilan tidak sinkron. Manual QA tidak sanggup memverifikasi ratusan layar pada puluhan resolusi layar secara akurat."

---

### Slide 3: Act 1: The UI Migration Paradox & OctoInk North Star
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Dua kartu: Paradoks migrasi UI vs Fondasi CIMB Niaga OctoInk Design System.
* **Stage Tone:** Menawarkan solusi terstruktur atas dilema enterprise.

#### 🎙️ Naskah Presenter:
> "Inilah paradoks yang dihadapi tim mobile: Developer menginginkan kecepatan deklaratif Jetpack Compose dan preview instan, sementara bisnis menuntut 100% paritas visual dan nol glitch transaksi.
>
> Solusi kami adalah membangun fondasi Single Source of Truth: **CIMB Niaga OctoInk Design System**. Tersentralisasi dalam `core-ui-reference.json`, kami membakukan 31 komponen Atom (OctoButton, OctoText) dan 59 komponen Molecule (AccountSelector, AmountInput) dengan slot API murni. Ini memangkas hierarki XML menjadi 1 level render tree yang bebas overdraw."

---

### Slide 4: Act 1: UI Architecture Guardrails: Stateless & Multi-Preview
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Prinsip Stateless composable vs Snippet kode Multi-Preview Matrix.
* **Stage Tone:** Edukatif, menyoroti efisiensi preview instan tanpa emulator.

#### 🎙️ Naskah Presenter:
> "Standar arsitektur UI kami sangat tegas: Pemisahan total antara Stateful Wrapper dan Stateless Content. Composable rendering kami 100% stateless—hanya menerima data class murni dan callback user event, tanpa ketergantungan ViewModel apa pun.
>
> Ini memungkinkan Multi-Preview Matrix: kita bisa melihat tampilan Light Mode, Dark Mode, dan skala font lansia 1.5x langsung di Android Studio dalam <1 detik dengan mock data.
>
> Selain itu, setiap komponen wajib memiliki `automationTestTag` untuk penargetan elemen otomatis oleh Google Artemis."

---

### Slide 5: Act 2: Why Raw Prompts Fail & The Power of Executable Skills
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Komparasi halusinasi raw LLM vs SOP Executable Skills (`SKILL.md`).
* **Stage Tone:** Kritis, membedah realita AI generatif di industri perbankan.

#### 🎙️ Naskah Presenter:
> "Mengapa prompt biasa ke LLM gagal saat migrasi UI perbankan? Karena model generik tidak tahu konteks lokal kita—ia berhalusinasi memakai `androidx.compose.material3.Button`, mengarang warna sembarangan, dan lupa insets edge-to-edge.
>
> Solusi kami adalah **Executable Skills (`.agents/skills/`)**: runbook SOP berbasis Git yang membakukan aturan desain, checklist verifikasi deterministik, dan batasan anti-halusinasi ketat agar AI bekerja layaknya compiler berdisiplin tinggi."

---

### Slide 6: Act 2: The 11-Step XML-to-Compose Migration Flow
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** 4 kolom alur migrasi 11-step pipeline.
* **Stage Tone:** Taktikal, memberikan panduan implementasi langkah-demi-langkah.

#### 🎙️ Naskah Presenter:
> "Inilah alur 11 langkah migrasi XML-to-Compose yang dijalankan AI:
> 1. Audit pohon XML, 2. Mapping warna ke OctoColor, 3. Mapping dimensi ke OctoSize, 4. Mapping tipografi ke OctoTypography, 5. Ganti view dengan Octo Atoms, 6. Rakit menjadi Molecules, 7. Susun Scaffold & TopBar, 8. Terapkan edge-to-edge system bar insets, 9. Tambahkan QA automationTestTag, 10. Konfigurasi Multi-Preview matrix, dan 11. Hubungkan ke Remote Toggle fallback.
> Setiap layout mengikuti langkah pasti ini."

---

### Slide 7: Act 3: Artemis Closed-Loop Agent: Perception to Action
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** 4 pilar arsitektur Artemis: Multimodal Perception, Closed-Loop Planning, Resilient Locating, dan Verification.
* **Stage Tone:** Antusias, menyoroti inovasi autonomous testing di perangkat fisik.

#### 🎙️ Naskah Presenter:
> "Inilah rahasia utama pengujian otonom kami: Google Artemis Closed-Loop Agent. Berbeda dengan automation konvensional berbasis Appium yang rapuh jika ID tombol berubah, Artemis membaca UI hierarchy XML sekaligus melihat tangkapan layar live (multimodal perception).
>
> Filosofi kuncinya adalah **'Dynamic-First, Coordinate-Fallback'**: Artemis mencoba mencari elemen secara semantik (teks, OCR, accessibility label), dan jika ada pergeseran layout, ia fallback ke koordinat absolut yang terverifikasi. Fast-action burst miliknya mampu menangani dialog pop-up transien tanpa terputus."

---

### Slide 8: Act 4: Hero Case Study #1 — OCTO Widget (Built ~90% by AI)
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Screenshot nyata launcher widget: 5x2 bar dan 2x2 tile di HP Android.
* **Stage Tone:** Bangga, memperlihatkan hasil karya nyata yang dibangun AI.

#### 🎙️ Naskah Presenter:
> "Pada hero case study pertama kami, OCTO Widget, hampir 90% UI dibangun secara otonom oleh AI Agent.
>
> Fitur ini menyediakan pintasan 1-tap di home launcher Android menggunakan Jetpack Glance 1.1.1 untuk transaksi seperti QRIS Tap via NFC, transfer, dan bayar tagihan, serta layar Compose Settings 600+ baris.
>
> AI kami bahkan memecahkan bug platform Android 16 terkait remote views clip-path dengan melakukan in-memory bitmap prerendering. Waktu delivery dipangkas dari 2-3 minggu menjadi **hanya 2 hari**."

---

### Slide 9: Act 4: Hero Case Study #2 — Transfer Own Account UI
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Screenshot target layar Transfer Own Account di Pixel 8.
* **Stage Tone:** Serius, menekankan transaksi perbankan paling kritis.

#### 🎙️ Naskah Presenter:
> "Studi kasus kedua adalah jantung transaksi OCTO Mobile: Transfer Own Account. Layar aslinya merupakan XML 800 baris dengan 5 level ConstraintLayout dan LinearLayout yang rawan flickering saat visibility view berganti.
>
> Kami mentransformasikan form transaksi multi-langkah ini ke declarative Jetpack Compose menggunakan kartu Source of Fund dinamis dan AmountInputField berbasis token OctoInk, lalu diverifikasi paritas visualnya di HP fisik menggunakan Google Artemis."

---

### Slide 10: Act 4: Feature Modular UI Migration Blueprint
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Diagram alur 4-tahap Rekomendasi A dan status rebase branch linear.
* **Stage Tone:** Arsitektural, memberikan blueprint modularisasi yang telah tervalidasi di produksi.

#### 🎙️ Naskah Presenter:
> "Alur migrasi fitur kami mengadopsi Blueprint 4-Tahap Rekomendasi A yang telah sukses dieksekusi dan direbase bersih ke branch `development` (`d418d22`):
> * **Part 1 (`073ec97`):** Menyiapkan baseline safety net di modul `:app`, mengisolasi 24 berkas legacy `Old*`, dan membungkusnya di balik Remote Toggle.
> * **Part 2 (`318f627`):** Membuat modul baru `:feature:transfer:own-account` berisi form Compose murni dengan token OctoInk; 74 dari 74 unit tests lulus sempurna!
> * **Part 3 (`75a58f8`):** Melakukan integrasi router switch dan wiring Source of Fund di `:app`.
> * **Part 4 (`ab2d85d`):** Menyelesaikan layar Summary serta Receipt di modul baru.
> Seluruh alur ini memastikan isolasi total dari kode monolith legacy tanpa risiko regresi."

---

### Slide 11: Act 4: Transfer Own Account: Multi-State UI Previews
* **Estimasi Waktu:** 1.5 Menit
* **Visual Cue:** Dua kartu: Stateless UI rendering vs Preview matrix untuk berbagai status form.
* **Stage Tone:** Praktis, menunjukkan efisiensi verifikasi status visual.

#### 🎙️ Naskah Presenter:
> "Keunggulan terbesar pemisahan stateless UI adalah kemampuannya dirender dalam berbagai status UI secara instan di Android Studio.
>
> Kami memiliki preview untuk status form kosong, akun terpilih, input nominal aktif, hingga status error saldo tidak mencukupi dengan banner peringatan merah OctoInk. Semua variasi ini diverifikasi tanpa perlu mem-build APK atau menyalakan emulator."

---

### Slide 12: Act 5: Tool 1: Compose Designer Web
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Screenshot web living storybook di browser Firebase Hosting.
* **Stage Tone:** Bangga memperkenalkan internal tooling web.

#### 🎙️ Naskah Presenter:
> "Tool pertama adalah Compose Designer Web. Kami membangun platform living storybook ini di web menggunakan Compose Multiplatform (Kotlin/Wasm) yang di-deploy ke Firebase Hosting.
>
> Platform ini memangkas build monorepo Android Studio dari 20 menit menjadi <1 detik di browser, memungkinkan UI/UX Designer dan PM mereview 90+ komponen OctoInk langsung di web tanpa Android Studio, serta menjadi Single Source of Truth yang diekstrak menjadi `core-ui-reference.json` untuk grounding AI."

---

### Slide 13: Act 5: Tool 2: Remote Toggle (Zero-Risk UI Rollout)
* **Estimasi Waktu:** 1.5 Menit
* **Visual Cue:** Snippet routing runtime switch & Screenshot Debug Tools di HP.
* **Stage Tone:** Menegaskan mitigasi risiko perbankan.

#### 🎙️ Naskah Presenter:
> "Untuk menjamin nol risiko rilis, kami menggunakan Tool 2: Remote Toggle. Jalur navigasi utama dibungkus percabangan runtime sederhana: jika toggle aktif, aplikasi membuka layar Jetpack Compose baru; jika nonaktif, aplikasi me-render XML lama via `AndroidViewBinding`.
>
> Fitur ini memungkinkan instant cloud rollback dalam hitungan milidetik lewat Remote Config, serta memudahkan QA dan Artemis berganti mode di menu Debug Tools."

---

### Slide 14: Act 5: Tool 3: Google Artemis (Multimodal Android Agent)
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Arsitektur Artemis Dual Engine, 3-Tier Multi-Provider Fallback, & verifikasi HP fisik.
* **Stage Tone:** Impresif, menyoroti kecanggihan agentik AI di testing.

#### 🎙️ Naskah Presenter:
> "Tool ketiga adalah senjata andalan kami: Google Artemis. Artemis adalah autonomous multimodal agent yang menavigasi dan menguji aplikasi langsung di perangkat Android fisik via ADB.
>
> Artemis memiliki dua mode eksekusi: **Artemis Flash** untuk interaksi reaktif secepat kilat, dan **Artemis Pro** untuk verifikasi grafik multi-agent. Yang terpenting, kami membakukan arsitektur **3-Tier Multi-Provider Fallback**: dimulai dari Google Gemini 3.5 Flash, otomatis failover ke OpenAI GPT-4o jika limit kuota tercapai, dan fallback ke Antigravity in-context driver. Hasilnya: pengujian otomatis berjalan 24/7 tanpa risiko terhenti di tengah jalan!"

---

### Slide 15: Act 5: Deep Dive #1: Artemis Autonomous A/B Visual Parity Diff
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Dua gambar: Komparasi HP fisik (XML vs Compose) & Heatmap visual diff dengan highlight merah.
* **Stage Tone:** Mengesankan, memperlihatkan bukti empiris paritas piksel.

#### 🎙️ Naskah Presenter:
> "Inilah visualisasi alur A/B Parity Diff kami bersama Artemis. Artemis secara otonom mematikan toggle untuk merekam tampilan layar XML legacy di HP fisik. Kemudian ia menyalakan toggle dan membuka layar Compose baru.
>
> Kedua viewport diselaraskan, dan algoritma computer vision Artemis menghasilkan heatmap visual diff pixel-by-pixel (`diff_visual_heatmap.png`). Setiap pergeseran 1px pada baseline font atau margin langsung terdeteksi warna merah transparan."

---

### Slide 16: Act 5: Deep Dive #2: Artemis E2E Flow Verification & Reporting
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Tangkapan layar runtime 3 layar transaksi (Form, Summary, Receipt) pada Pixel 10 Pro XL.
* **Stage Tone:** Kritis, bangga dengan pembuktian nyata di perangkat live.

#### 🎙️ Naskah Presenter:
> "Deep dive kedua memperlihatkan keunggulan pamungkas Artemis: verifikasi end-to-end menyeluruh pada alur transaksi perbankan riil di runtime emulator Pixel 10 Pro XL.
>
> Artemis menavigasi ketiga layar secara otonom:
> 1. Mengisi **Form Own Account** dengan nominal IDR 50.000, memilih rekening sumber dan tujuan, serta menekan Continue.
> 2. Memeriksa **Summary Screen** untuk memastikan kartu nominal IDR 50.000, nama penerima Alberto Gilberto, dan compact SummarySofCard 64dp tampil presisi.
> 3. Mengonfirmasi transaksi dan memvalidasi **Receipt Screen** berstatus 'Successful!' dengan kartu tiket bergerigi dan ID transaksi resmi.
>
> Hasilnya diterbitkan sebagai `e2e_verification_report_own_account.md` dengan status 100% Pass sebagai quality gate otomatis di Pull Request!"

---

### Slide 17: Act 6: The Results: Enterprise Engineering Impact
* **Estimasi Waktu:** 2 Menit
* **Visual Cue:** Metrik dampak (+70% velocity, 0 incident) & Screenshot receipt parity verification.
* **Stage Tone:** Penuh pencapaian, membagikan tips praktis.

#### 🎙️ Naskah Presenter:
> "Hasilnya sangat nyata: Turnaround time migrasi UI terpangkas hingga 70%, nol insiden produksi, 100% kepatuhan token desain, dan paritas visual 99.4%+ terverifikasi otomatis oleh Artemis.
>
> Saran kami bagi tim yang ingin memulai:
> 1. Mulai dari Token Desain dan bangun library Atom/Molecule terlebih dahulu.
> 2. Kodifikasi SOP ke Executable Skills di Git.
> 3. Bangun living storybook di Web untuk browser sign-off cepat.
> 4. Manfaatkan Google Artemis untuk verifikasi paritas visual di HP fisik."

---

### Slide 18: Q&A & Thank You
* **Estimasi Waktu:** 5 - 10 Menit (Sesi Tanya Jawab)
* **Visual Cue:** Layar terima kasih dengan ringkasan 3 pilar, kontak, GitHub link, dan logo CIMB Niaga OCTO Mobile.
* **Stage Tone:** Hangat, terbuka, menyambut pertanyaan audiens.

#### 🎙️ Naskah Presenter:
> "Tiga kesimpulan utama: Token Desain adalah fondasi pencegah halusinasi AI, Executable Skills membakukan alur migrasi menjadi proses deterministik, dan Google Artemis memberikan jaminan paritas visual objektif di perangkat nyata.
>
> Terima kasih banyak rekan-rekan developer DevFest Indonesia! Semoga studi kasus modernisasi UI ke Jetpack Compose dan pengujian otonom dengan Google Artemis ini bermanfaat bagi tim engineering Anda. Sekarang kami membuka sesi tanya jawab dan diskusi!"
