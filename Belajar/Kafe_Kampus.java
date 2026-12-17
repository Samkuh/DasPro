import java.util.Scanner;

public class Kafe_Kampus {
        static int jmlMenu = 0;
        static String[] nama;
        static int[] harga;
        static int[] stock;
        static int[] totalTerjual;
        static int totalPendapatan = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        pilihan(sc);

    }

    static int pilihan(Scanner sc) {
        int pilihan;
        do {
        System.out.println();
        System.out.println("--- KASIR KOPI KAMPUS ---");
        System.out.println("1. Input Daftar Menu");
        System.out.println("2. Lihat Daftar Menu");
        System.out.println("3. Transaksi Baru");
        System.out.println("4. Laporan Penjualan");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
        pilihan = sc.nextInt();

        prosesPilihan(sc, pilihan);
        } while (pilihan != 0);

        return pilihan;
    }

    static void prosesPilihan(Scanner sc, int pilihan) {
        if (pilihan == 1) {
            inputDataMenu(sc);
        } else if (pilihan == 2) {
            daftarMenu();
        } else if (pilihan == 3) {
            transaksiBaru(sc);
        } else if (pilihan == 4) {
            System.out.println("Masih Update");
        } else if (pilihan == 0) {
            System.out.println("Terima Kasih Sampai Jumpa");
        } else {
            System.out.println("Input Tidak Valid");
        }
    }

    // ------------------------------------ //

    static int jmlMenu(Scanner sc) {
        System.out.print(" Masukkan Jumlah Menu: ");
        int jmlMenu = sc.nextInt();
        sc.nextLine();

        return jmlMenu;
    }

    static String[] inputMenu(Scanner sc, int jmlMenu) {
        String[] nama = new String[jmlMenu];
        System.out.println();
        System.out.println("--- Masukkan Menu ---");
        for (int i = 0; i < jmlMenu; i++) {
            System.out.print("Masukkan Nama Menu Ke- " + (i + 1) + " : ");
            nama[i] = sc.nextLine();
        }

        return nama;
    }

    static int[] inputHarga(Scanner sc, int jmlMenu, String[] namaMenu) {
        int[] harga = new int[jmlMenu];
        System.out.println();
        System.out.println("--- Masukkan Harga ---");
        for (int i = 0; i < jmlMenu; i++) {
            System.out.print("Masukkan Harga " + namaMenu[i] + " : ");
            harga[i] = sc.nextInt();
        }

        return harga;
    }

    static int[] inputStock(Scanner sc, int jmlMenu, String[] namaMenu) {
        int[] stock = new int[jmlMenu];
        System.out.println();
        System.out.println("--- Masukkan Stock ---");
        for (int i = 0; i < jmlMenu; i++) {
            System.out.print("Masukkan Jumlah Stock " + namaMenu[i] + " : ");
            stock[i] = sc.nextInt();
        }

        return stock;
    }

    static void inputDataMenu(Scanner sc) {
        jmlMenu = jmlMenu(sc);
        nama = inputMenu(sc, jmlMenu);
        harga = inputHarga(sc, jmlMenu, nama);
        stock = inputStock(sc, jmlMenu, nama);
        totalTerjual = new int[jmlMenu];
        System.out.println("\n[Data menu, harga, dan stock berhasil disimpan!]");
    }

    // ---------------------------------- //

    static void daftarMenu() {
        if (jmlMenu == 0) {
            System.out.println("\nData menu masih kosong. Silakan pilih menu 1 terlebih dahulu.");
            return;
        }

        System.out.println();
        System.out.println("--- DAFTAR MENU ---");
        System.out.printf("%-5s %-15s %-15s %-5s", "No", "Menu", "Harga", "Stock");
        System.out.println();
        for (int i = 0; i < jmlMenu; i++) {
            System.out.printf("%-5d %-15s Rp.%-15d %-10d", (i + 1), nama[i], harga[i], stock[i]);
            System.out.println();
        }
    }

    static String formatRupiah(int nilai) {
        return String.format("Rp%,d", nilai).replace(',', '.');
    } 

    // --------------------------------------- //

    static void transaksiBaru(Scanner sc) {
        if (jmlMenu == 0) {
            System.out.println("\nData menu masih kosong. Silakan input menu terlebih dahulu.");
            return;
        }

        System.out.println("\n--- TRANSAKSI BARU ---");
        System.out.print("Nama Pelanggan ( Satu Kata ): ");
        String namaPelanggan = sc.next();

        System.out.print("Member? (y/n)              : ");
        String statusMember = sc.next();
        boolean isMember = statusMember.equalsIgnoreCase("y");

        daftarMenu();

        int[] keranjang = new int[jmlMenu];
        prosesKeranjang(sc, keranjang);

        int subtotal = hitungSubTotal(keranjang);
        if (subtotal == 0) {
            System.out.println("\nTransaksi dibatalkan (tidak ada item yang dipesan).");
            return;
        }

        int diskon = isMember ? (int) (subtotal * 0.10) : 0;
        int setelahDiskon = subtotal - diskon;
        int pajak = (int) (setelahDiskon * 0.10);
        int totalAkhir = setelahDiskon + pajak;

        int bayar = prosesPenjualan(sc, totalAkhir);

        for (int i = 0; i < jmlMenu; i++) {
            totalTerjual[i] +=  keranjang[i];
        }
        totalPendapatan += totalAkhir;

        cetakStruk(namaPelanggan, isMember, keranjang, subtotal, diskon, pajak, totalAkhir, bayar);

    }

    static void prosesKeranjang(Scanner sc, int[] keranjang) {
        int noMenu;
        do {
            System.out.print("\nNomor Menu ( 0 = Selesai ): ");
            noMenu = sc.nextInt();

            if (noMenu == 0) {
                break;
            }

            if (noMenu < 1 || noMenu > jmlMenu) {
                System.out.println("Nomor Menu Tidak Valid");
                continue;
            }

            int idx = noMenu - 1;
            System.out.print("Jumlah " + nama[idx] + " : ");
            int jumlah = sc.nextInt();

            if (jumlah <= 0) {
                System.out.println("Jumlah Pesanan Harus Lebih Dari Nol");
            } else if (jumlah > stock[idx]) {
                System.out.println("Stock Tidak Cukup. Sisa Stock " + nama[idx] + " : " + stock[idx]);
            } else {
                keranjang[idx] += jumlah;
                stock[idx] -= jumlah;
                System.out.println(jumlah + " " + nama[idx] + " Masuk keranjang ");
            }

        } while (noMenu != 0);
    }

    static int hitungSubTotal(int[] keranjang) {
        int subtotal = 0;
        for (int i = 0; i < jmlMenu; i++) {
            subtotal += keranjang[i] * harga[i];
        }

        return subtotal;
    }

    static int prosesPenjualan(Scanner sc, int total) {
        System.out.println("\nTotal Yang Harus dibayar: " + formatRupiah(total));
        int bayar;
        do {
            System.out.print("Uang bayar: Rp");
            bayar = sc.nextInt();
            if (bayar < total) {
                int kurang = total - bayar;
                System.out.println("Uang kurang " + formatRupiah(kurang) + ". Ulangi!");
            }
        } while (bayar < total);

        return bayar;
    }

    static void cetakStruk(String namaPelanggan, boolean isMember, int[] keranjang,
                           int subtotal, int diskon, int pajak, int total, int bayar) {
        int kembalian = bayar - total;
        String labelMember = isMember ? " (MEMBER)" : "";

        System.out.println("\n========== STRUK KOPI KAMPUS ==========");
        System.out.println("Pelanggan : " + namaPelanggan + labelMember);
        System.out.println("---------------------------------------");
        for (int i = 0; i < jmlMenu; i++) {
            if (keranjang[i] > 0) {
                int totalItem = keranjang[i] * harga[i];
                System.out.printf("%-16s x%-11d %9s\n", nama[i], keranjang[i], formatRupiah(totalItem));
            }
        }
        System.out.println("---------------------------------------");
        System.out.printf("%-28s %10s\n", "Subtotal", formatRupiah(subtotal));
        if (isMember) {
            System.out.printf("%-28s %10s\n", "Diskon (10%)", formatRupiah(diskon));
        }
        System.out.printf("%-28s %10s\n", "Pajak (10%)", formatRupiah(pajak));
        System.out.printf("%-28s %10s\n", "TOTAL", formatRupiah(total));
        System.out.printf("%-28s %10s\n", "Bayar", formatRupiah(bayar));
        System.out.printf("%-28s %10s\n", "Kembalian", formatRupiah(kembalian));
        System.out.println("=======================================");
    }
}