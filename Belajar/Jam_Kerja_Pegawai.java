import java.util.Scanner;

public class Jam_Kerja_Pegawai {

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