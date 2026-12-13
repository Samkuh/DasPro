# JOBSHEET LATIHAN WEEK 16 - FUNGSI REKURSIF

**Identitas Mahasiswa:**
* **Nama:** [ Achmad Labib Zainullah ]
* **NIM:** [ 264107020149 ]
* **Kelas / No. Presensi:** [ TI - 1D / 02 ]

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

 * Mahasiswa memahami konsep fungsi rekursif
 * Mahasiswa mampu mengimplementasikan fungsi rekursif dalam kode program.


---

## 2 Latihan Percobaan
###  Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif
#### Kode Program Java
```java

import java.util.Scanner;

public class Rekursif {

    public static void main(String[] args) {
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));
    }

    static int faktorialRekursif(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n - 1));
        } 
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2016/Foto/Rekursif_1.PNG)

#### Pertanyaan dan Jawaban

**Pertanyaan 1:** Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi `faktorialRekursif()` serta jelaskan kegunaan masing-masing.

**Jawab:**

Fungsi rekursif adalah fungsi yang **memanggil dirinya sendiri** untuk menyelesaikan suatu masalah dengan cara memecahnya menjadi masalah yang lebih kecil dan serupa, sampai mencapai kondisi yang dapat dijawab langsung.

Pada fungsi `faktorialRekursif()`:

| Bagian | Kode | Kegunaan |
|---|---|---|
| **Base Case** | `if (n == 0) { return (1); }` | Kondisi berhenti. Saat `n == 0` fungsi langsung mengembalikan nilai `1` (karena 0! = 1) tanpa memanggil dirinya lagi. Tanpa base case, rekursi tidak akan pernah berhenti dan program mengalami `StackOverflowError`. |
| **Recursion Call** | `return (n * faktorialRekursif(n - 1));` | Fungsi memanggil dirinya sendiri dengan nilai `n` yang lebih kecil (`n - 1`). Bagian ini memecah masalah `n!` menjadi `n * (n-1)!` dan membuat nilai `n` terus mendekati base case. |

---

**Pertanyaan 2:** Jalankan program dengan nilai n = 0, 1, dan 5. Bandingkan hasil dari fungsi `faktorialRekursif()` dan `faktorialIteratif()`. Jelaskan perbedaan alur eksekusi kedua fungsi tersebut.

**Jawab:**

Untuk menguji, `main` diubah menjadi:

```java
public static void main(String[] args) {
    int[] uji = {0, 1, 5};
    for (int n : uji) {
        System.out.println("n = " + n + " | Rekursif: " + faktorialRekursif(n) + " | Iteratif: " + faktorialIteratif(n));
    }
}
```

Hasil perbandingan:

| n | `faktorialRekursif(n)` | `faktorialIteratif(n)` | Keterangan |
|:-:|:-:|:-:|---|
| 0 | 1 | 1 | Rekursif langsung masuk base case. Iteratif tidak masuk perulangan karena `0 >= 1` salah, sehingga mengembalikan nilai awal `faktor = 1`. |
| 1 | 1 | 1 | Rekursif: `1 * faktorialRekursif(0)` = `1 * 1`. Iteratif: perulangan berjalan 1 kali. |
| 5 | 120 | 120 | Rekursif dan iteratif menghasilkan nilai yang sama. |

**Kesimpulan:** hasil kedua fungsi **selalu sama**, tetapi alur eksekusinya berbeda:

* **Rekursif:** fungsi memanggil dirinya sendiri berulang kali (`n` → `n-1` → ... → `0`). Setiap pemanggilan ditumpuk di *call stack* dan **menunggu** hasil pemanggilan di bawahnya. Perkalian baru dihitung saat proses kembali dari base case (fase substitusi).
* **Iteratif:** menggunakan perulangan `for` dalam **satu kali** pemanggilan fungsi. Variabel `faktor` langsung dikalikan `i` pada setiap putaran (`n` sampai `1`), tanpa tumpukan pemanggilan, sehingga lebih hemat memori.

---

**Pertanyaan 3:** Tanpa menjalankan program, jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan `faktorialRekursif(4)`. Kemudian jalankan program untuk memeriksa hasilnya.

**Jawab:**

**Fase ekspansi** (fungsi terus memanggil dirinya sampai base case):

```text
faktorialRekursif(4) = 4 * faktorialRekursif(3)
faktorialRekursif(3) = 3 * faktorialRekursif(2)
faktorialRekursif(2) = 2 * faktorialRekursif(1)
faktorialRekursif(1) = 1 * faktorialRekursif(0)
faktorialRekursif(0) = 1        <-- Base Case (n = 0)
```

**Fase substitusi** (nilai dikembalikan dari base case ke pemanggil sebelumnya):

```text
faktorialRekursif(1) = 1 * 1 = 1
faktorialRekursif(2) = 2 * 1 = 2
faktorialRekursif(3) = 3 * 2 = 6
faktorialRekursif(4) = 4 * 6 = 24
```

**Hasil pemeriksaan:** setelah program dijalankan dengan `faktorialRekursif(4)`, outputnya adalah **24**. Hasil ini sesuai dengan trace di atas.

---

**Pertanyaan 4:** Ubah *Recursion Call* dari `faktorialRekursif(n-1)` menjadi `faktorialRekursif(n+1)`, lalu jalankan program dengan n = 5. Jelaskan mengapa terjadi `StackOverflowError` dan perbaiki kode program tersebut.

**Jawab:**

Kode setelah diubah (salah):

```java
static int faktorialRekursif(int n) {
    if (n == 0) {
        return (1);
    } else {
        return (n * faktorialRekursif(n + 1));   // n bertambah, bukan berkurang
    }
}
```

Saat dijalankan dengan `n = 5`, program berhenti dengan error:

```text
Exception in thread "main" java.lang.StackOverflowError
```

**Penyebab:** nilai `n` pada setiap pemanggilan justru **bertambah** (5 → 6 → 7 → 8 → ...), sehingga menjauhi base case `n == 0` dan kondisi berhenti **tidak pernah tercapai**. Rekursi berjalan terus tanpa akhir, sementara setiap pemanggilan fungsi menambah satu *stack frame* ke memori *call stack*. Ketika memori *stack* penuh, Java melempar `StackOverflowError`.

**Perbaikan:** kembalikan *Recursion Call* menjadi `n - 1` agar nilai `n` selalu mengecil dan akhirnya mencapai base case.

```java
static int faktorialRekursif(int n) {
    if (n == 0) {
        return (1);
    } else {
        return (n * faktorialRekursif(n - 1));   // n berkurang, menuju base case
    }
}
```

Setelah diperbaiki, `faktorialRekursif(5)` kembali menghasilkan **120**.

###  Percobaan 2: Fungsi Perpangkatan secara Rekursif
#### Kode Program Java
```java

import java.util.Scanner;

public class Rekursif_02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Bilangan Yang Dihitung: ");
        int bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        int pangkat = sc.nextInt();

        System.out.println(hitungPangkat(bilangan, pangkat));
    }

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2016/Foto/Rekursif_2.PNG)

#### Pertanyaan dan Jawaban

**Pertanyaan 1:** Pada Percobaan2, jelaskan kapan pemanggilan fungsi rekursif `hitungPangkat()` berhenti. Tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi tersebut.

**Jawab:**

Pemanggilan fungsi `hitungPangkat()` **berhenti ketika nilai `y` (pangkat) sama dengan 0**. Pada setiap pemanggilan, nilai `y` dikurangi 1, sehingga `y` terus mengecil hingga mencapai 0.

| Bagian | Kode | Penjelasan |
|---|---|---|
| **Base Case** | `if (y == 0) { return (1); }` | Saat pangkat 0, fungsi mengembalikan `1` (bilangan apa pun yang dipangkatkan 0 bernilai 1) dan rekursi berhenti. |
| **Recursion Call** | `return (x * hitungPangkat(x, y - 1));` | Fungsi memanggil dirinya sendiri dengan pangkat yang dikurangi 1, lalu hasilnya dikalikan dengan `x`. |

Contoh `hitungPangkat(2, 3)`: `2 * hitungPangkat(2, 2)` → `2 * 2 * hitungPangkat(2, 1)` → `2 * 2 * 2 * hitungPangkat(2, 0)` → base case mengembalikan `1`, sehingga hasilnya `2 * 2 * 2 * 1 = 8`.

---

**Pertanyaan 2:** Prediksi hasil pemanggilan `hitungPangkat(5,0)` dan `hitungPangkat(0,5)`, kemudian jalankan program untuk memeriksa jawaban Anda. Jelaskan hasilnya.

**Jawab:**

| Pemanggilan | Prediksi | Hasil Program |
|---|:-:|:-:|
| `hitungPangkat(5, 0)` | 1 | **1** |
| `hitungPangkat(0, 5)` | 0 | **0** |

* `hitungPangkat(5, 0)`: karena `y == 0`, fungsi langsung masuk base case dan mengembalikan **1**. Tidak ada perkalian yang dilakukan (5⁰ = 1).
* `hitungPangkat(0, 5)`: fungsi diekspansi menjadi `0 * 0 * 0 * 0 * 0 * 1`. Karena ada faktor `0`, hasil akhirnya adalah **0** (0⁵ = 0).

Hasil program sesuai dengan prediksi.

---

**Pertanyaan 3:** Tambahkan kode program untuk mencetak deret perhitungan pangkatnya. Contoh: `hitungPangkat(2,5)` dicetak `2x2x2x2x2x1 = 32`.

**Jawab:**

Ditambahkan fungsi rekursif `deretPangkat()` yang menyusun deret perkalian dalam bentuk `String`, mengikuti pola yang sama dengan `hitungPangkat()`:

```java
static String deretPangkat(int x, int y) {
    if (y == 0) {
        return ("1");
    } else {
        return (x + "x" + deretPangkat(x, y - 1));
    }
}
```

Pemanggilan pada fungsi `main` (menggantikan baris `System.out.println(hitungPangkat(bilangan, pangkat));`):

```java
System.out.println(deretPangkat(bilangan, pangkat) + " = " + hitungPangkat(bilangan, pangkat));
```

Contoh output dengan input bilangan `2` dan pangkat `5`:

```text
Bilangan Yang Dihitung: 2
Pangkat: 5
2x2x2x2x2x1 = 32
```

---

**Pertanyaan 4:** Buatlah fungsi `hitungPangkatIteratif()` sebagai pembanding. Uji kedua fungsi menggunakan input yang sama dan bandingkan hasilnya.

**Jawab:**

```java
static int hitungPangkatIteratif(int x, int y) {
    int hasil = 1;
    for (int i = 1; i <= y; i++) {
        hasil = hasil * x;
    }
    return hasil;
}
```

Pemanggilan pada fungsi `main`:

```java
System.out.println("Rekursif : " + hitungPangkat(bilangan, pangkat));
System.out.println("Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));
```

Hasil pengujian dengan input yang sama:

| Bilangan | Pangkat | Rekursif | Iteratif | Sama? |
|:-:|:-:|:-:|:-:|:-:|
| 2 | 5 | 32 | 32 | Ya |
| 3 | 4 | 81 | 81 | Ya |
| 5 | 0 | 1 | 1 | Ya |

**Kesimpulan:** kedua fungsi menghasilkan nilai yang **sama**. Perbedaannya, fungsi rekursif menyelesaikan masalah dengan memanggil dirinya sendiri (menumpuk pemanggilan di *call stack*), sedangkan fungsi iteratif menggunakan perulangan `for` dengan satu variabel `hasil` sehingga lebih hemat memori.

### Percobaan 3: Perhitungan Saldo Investasi secara Rekursif
#### Kode Program Java
```java

import java.util.Scanner;

public class Rekursif_03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan saldo awal: ");
        int saldo = sc.nextInt();
        System.out.print("Lamanya Investasi ( Tahun ): ");
        int tahun = sc.nextInt();

        System.out.println("Jumlah Saldo Setelah " + tahun + " tahun: ");
        System.out.print(hitungLaba(saldo, tahun));
    }

    static double hitungLaba(double saldo, int tahun) {
    if (tahun == 0) {
        return (saldo);
    } else {
        return (1.11 * hitungLaba(saldo, tahun - 1));
    }

    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2016/Foto/Rekursif_3.PNG)

#### Pertanyaan dan Jawaban

**Pertanyaan 1:** Pada Percobaan3, tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi `hitungLaba()` serta jelaskan kegunaan masing-masing.

**Jawab:**

| Bagian | Kode | Kegunaan |
|---|---|---|
| **Base Case** | `if (tahun == 0) { return (saldo); }` | Kondisi berhenti. Jika lama investasi sudah 0 tahun, tidak ada laba tambahan, sehingga fungsi langsung mengembalikan saldo apa adanya dan rekursi berhenti. |
| **Recursion Call** | `return (1.11 * hitungLaba(saldo, tahun - 1));` | Fungsi memanggil dirinya sendiri dengan `tahun` dikurangi 1, lalu hasilnya dikalikan `1.11` (saldo + laba 11%) untuk satu tahun. Pengurangan `tahun` membuat pemanggilan semakin dekat ke base case. |

---

**Pertanyaan 2:** Jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan `hitungLaba(100000,3)`, kemudian jalankan program untuk memeriksa hasilnya.

**Jawab:**

**Fase ekspansi:**

```text
hitungLaba(100000, 3) = 1.11 * hitungLaba(100000, 2)
hitungLaba(100000, 2) = 1.11 * hitungLaba(100000, 1)
hitungLaba(100000, 1) = 1.11 * hitungLaba(100000, 0)
hitungLaba(100000, 0) = 100000        <-- Base Case (tahun = 0)
```

**Fase substitusi:**

```text
hitungLaba(100000, 1) = 1.11 * 100000 = 111000
hitungLaba(100000, 2) = 1.11 * 111000 = 123210
hitungLaba(100000, 3) = 1.11 * 123210 = 136763.1
```

**Hasil pemeriksaan:** program menampilkan `136763.10000000003`. Selisih `0.00000000003` terjadi karena tipe `double` menyimpan bilangan desimal secara pendekatan (*floating point*). Secara nilai, saldo setelah 3 tahun adalah **Rp136.763,10**, sesuai dengan trace di atas.

---

**Pertanyaan 3:** Prediksi hasil pemanggilan `hitungLaba(100000,0)` dan `hitungLaba(100000,1)`, kemudian buktikan dengan menjalankan program.

**Jawab:**

| Pemanggilan | Prediksi | Hasil Program | Penjelasan |
|---|:-:|:-:|---|
| `hitungLaba(100000, 0)` | 100000 | `100000.0` | `tahun == 0` sehingga masuk base case dan mengembalikan saldo awal tanpa laba. |
| `hitungLaba(100000, 1)` | 111000 | `111000.00000000001` | `1.11 * hitungLaba(100000, 0)` = `1.11 * 100000` = 111000 (laba 1 tahun sebesar 11%). |

Hasil program sesuai dengan prediksi (selisih sangat kecil pada angka desimal disebabkan oleh pembulatan tipe `double`).

---

**Pertanyaan 4:** Modifikasi fungsi `hitungLaba()` agar persentase laba menjadi parameter tambahan. Uji program dengan saldo awal Rp100.000, persentase laba 5% dan 10%, serta lama investasi 3 tahun. Bandingkan hasilnya.

**Jawab:**

Fungsi setelah dimodifikasi dengan tambahan parameter `persen`:

```java
static double hitungLaba(double saldo, int tahun, double persen) {
    if (tahun == 0) {
        return (saldo);
    } else {
        return ((1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen));
    }
}
```

Pengujian pada fungsi `main`:

```java
System.out.println("Laba 5%  : " + hitungLaba(100000, 3, 5));
System.out.println("Laba 10% : " + hitungLaba(100000, 3, 10));
```

Hasil pengujian (saldo awal Rp100.000, lama investasi 3 tahun):

| Persentase Laba | Faktor | Saldo Akhir | Total Laba |
|:-:|:-:|:-:|:-:|
| 5% | 1.05 | Rp115.762,50 | Rp15.762,50 |
| 10% | 1.10 | Rp133.100,00 | Rp33.100,00 |

**Perbandingan:** selisih saldo akhir kedua persentase adalah Rp17.337,50 (10% lebih besar). Persentase laba yang naik dua kali lipat (5% → 10%) menghasilkan laba lebih dari dua kali lipat (Rp15.762,50 → Rp33.100,00) karena laba pada tahun berikutnya dihitung dari saldo yang sudah ditambah laba tahun sebelumnya (bunga majemuk).

*Catatan: pada 10%, program menampilkan `133100.00000000003` akibat pembulatan `double`; nilai sebenarnya adalah 133100.*



## 3 Tugas
###  Tugas 1 : Program yang mengimplementasikan fungsi rekursif dan fungsi iteratif
#### Kode Program Java
```java

import java.util.Scanner;

public class Tugas_01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("--- GANJIL ---");
        System.out.println(penjumlahanRekursif(n) + " = " + penjumlahanJumlahRekursif(n));

        System.out.println();
        System.out.println("--- GENAP ---");
        System.out.println(penjumlahanRekursifGenap(n) + " = " + penjumlahanJumlahRekursifGenap(n));
    }

    static String penjumlahanRekursif(int n) {
        if (n == 1) {
            return ("1");
        } else {
            return (penjumlahanRekursif(n - 1) + " + " + (n * 2 - 1));
        }
    }

    static int penjumlahanJumlahRekursif(int n) {
        if (n == 1) {
            return (1);
        } else {
            return (penjumlahanJumlahRekursif(n - 1) + (n * 2 - 1));
        }
    }

    static String penjumlahanRekursifGenap(int n) {
        if (n == 1) {
            return ("2");
        } else {
            return (penjumlahanRekursifGenap(n - 1) + " + " + (n * 2));
        }
    }

    static int penjumlahanJumlahRekursifGenap(int n) {
        if (n == 1) {
            return (2);
        } else {
            return (penjumlahanJumlahRekursifGenap(n - 1) + (n * 2));
        }
    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2016/Foto/Rekursif_Tugas_1.PNG)

### Tugas 2: Toko Diskon
#### Kode Program Java
```java

import java.util.Scanner;

public class Tugas_02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Harga Awal: ");
        double harga = sc.nextDouble();
        System.out.print("Masukkan Jumlah Tahapan Diskon: ");
        int tahapDiskon = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskon(harga, 1, tahapDiskon);
        System.out.printf("Harga Akhir: Rp. %.2f%n", hargaAkhir);

        System.out.println();
    }

    static double hitungDiskon(double harga, int tahapSekarang, int tahapDiskon) {
        if (tahapSekarang > tahapDiskon) {
            return harga;
        } else {
            double hargaSetelahDiskon = harga - (harga * 0.10);
            System.out.printf("Harga Setelah Diskon Tahap %d: Rp. %.2f\n", tahapSekarang, hargaSetelahDiskon);

            return hitungDiskon(hargaSetelahDiskon, tahapSekarang + 1, tahapDiskon);
        }
    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2016/Foto/Rekursif_Tugas_2.PNG)


