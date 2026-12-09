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