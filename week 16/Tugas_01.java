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