import java.util.Scanner;

public class Rekap_Nilai_Mahasiswa {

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