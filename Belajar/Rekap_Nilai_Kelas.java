import java.util.Scanner;

public class Rekap_Nilai_Kelas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jmlSiswa;
        while (true) {
            System.out.print("Masukkan Jumlah Siswa: ");
            jmlSiswa = sc.nextInt();
            if (jmlSiswa > 0) {
                break;
            }
            System.out.println("Jumlah Siswa harus lebih dari nol. Ulangi");
        }
        sc.nextLine();

        String[] dataNama = inputNama(sc, jmlSiswa);
        int[] dataNilai = inputNilai(sc, jmlSiswa, dataNama);
        String[] status = statusLulus(dataNilai, jmlSiswa);
        String[] predikat = statusPredikat(dataNilai, jmlSiswa);
        double rata = rataNilai(dataNilai, jmlSiswa);
        int jmlLulus = jmlLulus(status, jmlSiswa);
        int jmlTidakLulus = jmlTidakLulus(status, jmlSiswa);
        int[] nilaiTertinggi = nilaiTertinggi(dataNilai, jmlSiswa);
        tabelRekap(dataNama, dataNilai, status, predikat, jmlSiswa, rata, jmlLulus, jmlTidakLulus, nilaiTertinggi);
        sc.close();
    }

    static String[] inputNama(Scanner sc, int jmlSiswa) {
        String[] nama = new String[jmlSiswa];
        System.out.println();
        System.out.println("--- SISTEM REKAP NILAI SISWA ---");
        for (int i = 0; i < jmlSiswa; i++) {
            System.out.print("Masukkan Nama Siswa Ke- " + (i + 1) + " : ");
            nama[i] = sc.nextLine();
        }
        return nama;
    }

    static int[] inputNilai(Scanner sc, int jmlSiswa, String[] nama) {
        System.out.println();
        int[] nilai = new int[jmlSiswa];
        for (int i = 0; i < jmlSiswa; i++) {
            while (true) {
            System.out.print("Masukkan Nilai Siswa Ke- " + (i + 1) + " ( " + nama[i] + " ) " + " : ");
            int input = sc.nextInt();
            if (input >= 0 && input <= 100) {
                nilai[i] = input;
                break;
            }
            System.out.println("Nilai Tidak Valid. Masukkan Nilai 0 - 100. Ulangi");
            }
        }
        return nilai;
    }

    static String[] statusPredikat(int[] dataNilai, int jmlSiswa) {
        String[] predikat = new String[jmlSiswa];
        for (int i = 0; i < jmlSiswa; i++) {
            if (dataNilai[i] >= 85 && dataNilai[i] <= 100) {
                predikat[i] = "A";
            } else if (dataNilai[i] >= 75 && dataNilai[i] <= 84) {
                predikat[i] = "B";
            } else if (dataNilai[i] >= 60 && dataNilai[i] <= 74) {
                predikat[i] = "C";
            } else {
                predikat[i] = "D";
            }
        }
        return predikat;
    }

    static String[] statusLulus(int[] dataNilai, int jmlSiswa) {
        String[] status = new String[jmlSiswa];
        for (int i = 0; i < jmlSiswa; i++) {
            if (dataNilai[i] >= 75) {
                status[i] = "LULUS";
            } else {
                status[i] = "TIDAK LULUS";
            }
        }
        return status;
    }

    static double rataNilai(int[] dataNilai, int jmlSiswa) {
        int total = 0;
        for (int i = 0; i < jmlSiswa; i++) {
            total += dataNilai[i];
        }
        double rata = (double) total / jmlSiswa;
        return rata;
    }

    static int jmlLulus(String[] status, int jmlSiswa) {
        int jmlLulus = 0;
        for (int i = 0; i < jmlSiswa; i++) {
            if (status[i].equalsIgnoreCase("LULUS")) {
                jmlLulus++;
            }
        }
        return jmlLulus;
    }

    static int jmlTidakLulus(String[] status, int jmlSiswa) {
        int jmlTidakLulus = 0;
        for (int i = 0; i < jmlSiswa; i++) {
            if (status[i].equalsIgnoreCase("TIDAK LULUS")) {
                jmlTidakLulus++;
            }
        }
        return jmlTidakLulus;
    }

    static int[] nilaiTertinggi(int[] dataNilai, int jmlSiswa) {
        int max = -1;
        int siswaTerbaik = 0;
        for (int i = 0; i < jmlSiswa; i++) {
            if (dataNilai[i] > max) {
                max = dataNilai[i];
                siswaTerbaik = i + 1; 
            }
        }
        return new int[] {max, siswaTerbaik};
    }

    static void tabelRekap(String[] dataNama, int[] dataNilai, String[] status, String[] predikat
        , int jmlSiswa, double rata, int jmlLulus, int jmlTidakLulus, int[]nilaiTertinggi) {
        System.out.println();
        System.out.println("--- REKAP DATA SISWA ---");
        for (int i = 0; i < jmlSiswa; i++) {
            System.out.println((i + 1) + ".  " + dataNama[i] + " | Nilai: " + dataNilai[i] + " | Predikat: " + predikat[i] 
            + " | Status: " + status[i]);
        }

        System.out.println();
        System.out.println("--- REKAP SATU KELAS ---");
        System.out.printf("Rata - Rata: %.2f\n", rata);
        System.out.println("Jumlah Lulus: " + jmlLulus);
        System.out.println("Jumlah Tidak Lulus: " + jmlTidakLulus);
        System.out.println("Siswa Terbaik Siswa Ke- " + nilaiTertinggi[1] + " ( " 
        + dataNama[nilaiTertinggi[1] - 1] + " )" + " | Dengan Nilai: " + nilaiTertinggi[0]);
        System.out.println();
    }
}