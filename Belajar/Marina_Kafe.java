import java.util.Scanner;

public class Marina_Kafe {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("---KAFE BU MARIANA ---\n");
        int jmlMenu;
        while (true) {
            System.out.print("Masukkan Jumlah Menu: ");
            jmlMenu = sc.nextInt();
            if (jmlMenu > 0) {
                break;
            }
            System.out.println("Jumlah Menu harus lebih dari nol. Ulangi");
        }

        int jmlHari;
        while (true) {
            System.out.print("Masukkan Jumlah Hari: ");
            jmlHari = sc.nextInt();
            if (jmlHari > 0) {
                break;
            }
            System.out.println("Jumlah Hari harus lebih dari nol. Ulangi");
        }
        sc.nextLine();

        String[] dataMenu = inputNama(sc, jmlMenu);
        int[][] dataPenjualan = inputPenjualan(sc, dataMenu, jmlHari, jmlMenu);
        dataKafe(dataMenu, dataPenjualan, jmlHari, jmlMenu);
        int[] totalPerMenu = totalPerMenu(dataMenu, dataPenjualan, jmlMenu, jmlHari);
        terlaris(dataMenu, totalPerMenu, jmlMenu);
        rataPerMenu(dataMenu, totalPerMenu, jmlMenu, jmlHari);
    }

    static String[] inputNama(Scanner sc, int jmlMenu) {
        System.out.println();
        System.out.println("--- INPUT NAMA ---\n");
        String[] nama = new String[jmlMenu];
        for (int i = 0; i < jmlMenu; i++) {
            System.out.print("Masukkan Nama Menu Ke- " + (i + 1) + " : ");
            nama[i] = sc.nextLine();
        }

        return nama;
    }

    static int[][] inputPenjualan(Scanner sc, String[] nama, int jmlHari, int jmlMenu) {
        System.out.println();
        System.out.println("--- INPUT DATA PENJUALAN ---\n");
        int[][] penjualan = new int[jmlMenu][jmlHari];

        for (int i = 0; i < jmlMenu; i++) {
            System.out.println();
            System.out.println("Menu Ke- " + (i + 1) + " ( " + nama[i] + " ) : ");
            for (int j = 0; j < jmlHari; j++) {
                while (true) {
                System.out.print("Masukkan Penjualan Hari Ke- " + (j + 1) + " : ");
                penjualan[i][j] = sc.nextInt();
                if (penjualan[i][j] >= 0) {
                    break;
                }
                System.out.println("Jumlah Menu harus lebih dari nol. Ulangi");
                }
            }
        }

        return penjualan;
    }

    static void dataKafe(String [] nama, int[][] penjualan, int hari, int jmlMenu) {
        System.out.println();
        System.out.println("--- REKAP PENDAPATAN ---\n");

        System.out.printf("%-15s", "Menu");
        for (int i = 0; i < hari; i++) {
            System.out.printf("%-15s","Hari Ke- " + (i + 1));
        }
        System.out.println();

        for (int j = 0; j < jmlMenu; j++) {
            System.out.printf("%-15s", nama[j]);
            for (int k = 0; k < hari; k++) {
                System.out.printf("%-15d", penjualan[j][k]);
            }
            System.out.println();
        }
    }

    static int[] totalPerMenu(String[] dataMenu, int[][] dataPenjualan, int jmlMenu, int jmlHari) {
        System.out.println();
        System.out.println("--- TOTAL PENJUALAN PER MENU ---");
        int[] total = new int[jmlMenu];

        for (int i = 0; i < jmlMenu; i++) {
            for (int j = 0; j < jmlHari; j++) {
                total[i] += dataPenjualan[i][j];
            }

            System.out.println(dataMenu[i] + " : " + total[i]);
        }
        return total;
    }

    static int terlaris(String[]dataMenu, int[] total, int jmlMenu) {
        System.out.println();
        System.out.println("--- MENU TERLARIS ---");
        int terlaris = -1;
        int indexMenu = 0;

        for (int i = 0; i < jmlMenu; i++) {
            if (total[i] > terlaris) {
                terlaris = total[i];
                indexMenu = i;
            }
        }

        System.out.println("Menu Terlaris : " + dataMenu[indexMenu] + " ( Total Penjualan : " + terlaris + " ) ");

        return terlaris;
    }

    static double[] rataPerMenu(String[] dataMenu, int[] total, int jmlMenu, int jmlHari) {
        System.out.println();
        System.out.println("--- RATA - RATA PENJUALAN PER MENU ---");
        double[] rata = new double[jmlMenu];

        for (int i = 0; i < jmlMenu; i++) {
            rata[i] = (double) total[i] / jmlHari;
            System.out.printf("%s : %.2f", dataMenu[i],rata[i]);
            System.out.println();
        }

        return rata;
    }
}