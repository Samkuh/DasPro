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

