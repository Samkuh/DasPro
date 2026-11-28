public class PengunjungKafe_02 {

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        System.out.println();

        System.out.println("Total 1 argumen : Rp. " + hitungTotalBelanja(15000));
        System.out.println("Total 3 argumen : Rp. " + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("Total 5 argumen : Rp. " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja Nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung: ");
        for (String nama : namaPengunjung) {
            System.out.println(". " + nama);
        }
        System.out.println();
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
}