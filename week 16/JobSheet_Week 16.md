# JOBSHEET LATIHAN WEEK 15 - LATIHAN SOAL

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

import jaav.util.Scanner;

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

* **Pertanyaan 1:** ?
    * **Jawab:** .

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
        return (1.10 * hitungLaba(saldo, tahun - 1));
    }

    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2016/Foto/Rekursif_3.PNG)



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


