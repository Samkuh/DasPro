import java.util.Scanner;

public class Evaluasi_Kecepatan_Internet {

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
        System.out.println(" Pelanggan Ke- " + (i + 1));

        int ujiGagal = ujiGagal(data[i]);
        System.out.println("Jumlah Gagal: " + ujiGagal);

        double rataData = hitungRata(data[i]);
        System.out.println("Rata Data: " + rataData);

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
                System.out.print("Masukkan Hasil Uji Ke- " + (j + 1) + "( Gagal = 0 ) : ");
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