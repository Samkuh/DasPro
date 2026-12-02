# JOBSHEET LATIHAN WEEK 15 - LATIHAN SOAL

**Identitas Mahasiswa:**
* **Nama:** [ Achmad Labib Zainullah ]
* **NIM:** [ 264107020149 ]
* **Kelas / No. Presensi:** [ TI - 1D / 02 ]

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

 * Mahasiswa mampu mereview konsep array 1 dimensi, array 2 dimensi, dan function dalam bahasa java.
 * Mahasiswa mampu memilih struktur array yang tepat (1 demensi atau 2 dimensi) sesuai kebutuhan studi kasus.
 * Mahasiswa mampu memisahkan logika program ke dalam function yang dipanggil dari main.


---

## 2: Tugas
### Tugas 1: Evaluasi Kecepatan Internet Satu Pelanggan
#### Kode Program Java
```java

import java.util.Scanner;

public class Internet_02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- JUMLAH PELANGGAN ---");
        System.out.print("Masukkan Jumlah Pelanggan: ");
        int jmlPelanggan = sc.nextInt();
        System.out.println();
        System.out.println("--- JUMLAH UJI COBA ---");
        System.out.print("Masukkan Jumlah Uji Coba: ");
        int jmlUji = sc.nextInt();

        System.out.println();
        int[][] data = inputData(sc, jmlPelanggan, jmlUji);

        System.out.println();
        System.out.println("--- HASIL EVALUASI ---");
        for (int i = 0; i < jmlPelanggan; i++) {
        System.out.println("Pelanggan Ke- " + (i + 1));

        int ujiGagal = ujiGagal(data[i]);
        System.out.println("Jumlah Gagal: " + ujiGagal);

        double rataData = hitungRata(data[i]);
        System.out.println("Rata Data: " + rataData + " Mbps");

        status(rataData);
        System.out.println();
        }
        
    }

    static int[][] inputData (Scanner sc, int jmlPelanggan, int jmlUji  ) {
        int dataWifi[][] = new int[jmlPelanggan][jmlUji]; 
        System.out.println("--- INPUT DATA ---");
        for (int i = 0; i < jmlPelanggan; i++) {
            System.out.println("Pelanggan Ke- " + (i + 1));
            for (int j = 0; j < jmlUji; j++) {
                System.out.print("Masukkan Hasil Uji Ke- " + (j + 1) + " ( Gagal = 0 ) : ");
                dataWifi[i][j] = sc.nextInt();
            }
        }

        return dataWifi;

    }

    static int ujiGagal (int[] data) {
        int dataGagal = 0;
            for (int j = 0; j < data.length; j++) {
                if (data[j] == 0) {
                    dataGagal++;
                }
            }
        
        return dataGagal;
    }

    static double hitungRata (int[] data) {
        int dataBerhasil = 0;
        int totalData = 0;
            for (int j = 0; j < data.length; j++) {
                if (data[j] > 0) {
                    dataBerhasil++;
                    totalData += data[j];
                }
            }
        
        if (dataBerhasil == 0) {
            return 0;
        }

        return (double) totalData / dataBerhasil;
    }

    static void status (double data) {
        String layak = "LAYAK";
        String noLayak = "TIDAK LAYAK";
        if (data > 20) {
            System.out.println("Status: " + layak);
        } else {
            System.out.println("Status: " + noLayak);
        }
    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2015/Foto/Internet.PNG)

### Tugas 2: Rekap Jam Kerja Beberapa Pegawai
#### Kode Program Java
```java

import java.util.Scanner;

public class Pegawai_02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- JUMLAH PEGAWAI ---");
        System.out.print("Masukkan Jumlah Pegawai: ");
        int jmlPegawai = sc.nextInt();

        System.out.println();
        System.out.println("--- JUMLAH HARI ---");
        System.out.print("Masukkan Jumlah Hari (1 - 5): ");
        int jmlHari = sc.nextInt();

        String[] namaPegawai = new String[jmlPegawai];
        int[][] jamKerja = new int[jmlPegawai][jmlHari];
        System.out.println();
        
        inputData(sc, namaPegawai, jamKerja);

        System.out.println();
        System.out.println("--- REKAP JAM KERJA PER PEGAWAI ---");
        for (int i = 0; i < jmlPegawai; i++) {
            int max = jamTerbanyak(jamKerja[i]);
            String status = statusLembur(jamKerja[i], jmlHari);
            int totalJamKerja = totalJamKerja(jamKerja[i]);

            System.out.println(namaPegawai[i] + " --> Total: " + totalJamKerja + " Jam | Terbanyak: " + max
                + " Jam | Status: " + status
            );
        }

        System.out.println();
        System.out.println("--- REKAP JAM KERJA PER HARI ---");
        int[] hasilPerHari = totalJamHari(jamKerja, jmlHari, jmlPegawai);
        int[] max = maxTotalHari(hasilPerHari, jmlHari);
        for (int i = 0; i < jmlHari; i++) {
            System.out.println("Hari Ke- " + (i + 1) + " --> Total: " + hasilPerHari[i] + " Jam");
        }

        System.out.println();
        System.out.println("--- HARI TERSIBUK ---");
        System.out.println("Hari Tersibuk: Hari Ke- " + max[1] + " ( " + max[0] + " Jam )");
    }

    public static void inputData (Scanner sc, String[] namaPegawai, int[][] jamKerja  ) {
        System.out.println("--- INPUT DATA ---");
        for (int i = 0; i < namaPegawai.length; i++) {
            sc.nextLine();
            System.out.println();
            System.out.print("Nama Pegawai: ");
            namaPegawai[i] = sc.nextLine();
            System.out.println();

            for (int j = 0; j < jamKerja[i].length; j++) {
                int jam;
                while (true) {
                    System.out.print("Jam Kerja Hari Ke- " + (j + 1) + " (1 - 12) : ");
                    jam = sc.nextInt();

                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid. ulangi");
                    }
                }
            }
        }
    }

    static int jamTerbanyak (int[] jamPegawai) {
        int max = jamPegawai[0];
        for (int i = 0; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > max) {
                max = jamPegawai[i];
            }
        }

        return max;
    }

    static int totalJamKerja (int[] jamKerja) {
        int totalJamPegawai = 0;
        for (int i = 0; i < jamKerja.length; i++) {
            totalJamPegawai += jamKerja[i];
        }

        return totalJamPegawai;
    }

    static String statusLembur (int[] jamKerja, int jmlHari) {
        int batasLembur = jmlHari * 8;
        int totalJamPegawai = totalJamKerja(jamKerja);
        if (totalJamPegawai > batasLembur) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    static int[] totalJamHari (int[][] jamKerja, int jmlHari, int jmlPegawai) {
        int[] totalJamHari = new int[jmlHari]; 

        for (int j = 0; j < jmlHari; j++) {
            int jmlHariIni = 0;
            for (int i = 0; i < jmlPegawai; i++) {
                jmlHariIni += jamKerja[i][j];
            }

            totalJamHari[j] = jmlHariIni;
        }

        return totalJamHari;
    }

    static int[] maxTotalHari (int[] hasilPerHari, int jmlHari) {
        int max = -1;
        int hariTertinggi = 1;
        for (int i = 0; i < jmlHari; i++) {
            if (hasilPerHari[i] > max) {
                max = hasilPerHari[i];
                hariTertinggi = i + 1;
            }
        }

        return new int[] {max, hariTertinggi};
    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2015/Foto/Pegawai.PNG)

### Tugas 3: Rekap Nilai Mahasiswa Menggunakan Function
#### Kode Program Java
```java

import java.util.Scanner;

public class NilaiMhs_02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jmlMahasiswa = 0;
        int jmlLulus = 0;
        int jmlTidakLulus = 0;
        String tambah;

        System.out.println("--- REKAP NILAI MAHASISWA ---");
        do {
            System.out.println();
            System.out.print("Masukkan Nama Mahasiswa: ");
            String nama = sc.nextLine();

            double kuiz = inputNilaiMahasiswa(sc, "NILAI KUIZ");
            double uts = inputNilaiMahasiswa(sc, "NILAI UTS");
            double uas = inputNilaiMahasiswa(sc, "NILAI UAS");

            System.out.println();
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                totalTugas += inputNilaiMahasiswa(sc, "NILAI TUGAS KE- " + (i + 1) + " : ");
            }
            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuiz, uts, uas, rataTugas);
            String status = tentukanStatus(na);
            
            jmlMahasiswa++;
            if (status.equalsIgnoreCase("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            System.out.println("HASIL: Nama: " + nama + " NA -> : " + na + " | Status: " + status);

            while (true) {
                System.out.print("Tambah Mahasiswa: ( Y / T ): ");
                tambah = sc.next();
                sc.nextLine();
                if (tambah.equalsIgnoreCase("Y") || tambah.equalsIgnoreCase("T")) {
                    break;
                }
                System.out.println("Input Tidak Valid. Masukkan Y Atau T");
            }
        } while (tambah.equalsIgnoreCase("Y"));

        System.out.println();
        System.out.println("--- REKAP AKHIR KELAS ---");
        System.out.println("Jumlah Mahasiswa: " + jmlMahasiswa);
        System.out.println("Jumlah Lulus: " + jmlLulus);
        System.out.println("Jumlah Tidak Lulus: " + jmlTidakLulus);

        sc.close();
    }

    static double hitungNilaiAkhir (double kuiz, double uts, double uas, double rataTugas) {
        return (0.35 * kuiz) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    static String tentukanStatus (double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    static double inputNilaiMahasiswa (Scanner sc, String label) {
        double nilai;
        while (true) {
            System.out.print(label + " ( 0 - 100 ): ");
            if (sc.hasNextDouble()) {
                nilai = sc.nextDouble();
                if (nilai >= 0 && nilai <= 100) {
                    return nilai;
                }
            } else {
                sc.next();
            }

            System.out.println("Nilai Tidak Valid. Masukkan Nilai 0 Sampai 100");
        }
    }
}

```

#### Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Gambar Output Percobaan 1](/week%2015/Foto/NilaiMhs.PNG)
