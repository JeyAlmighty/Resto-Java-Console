import java.util.ArrayList;
import java.util.Scanner;

class ItemMenu {
    String nama;
    double harga;
    String kategori; // "makanan" atau "minuman"

    public ItemMenu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

class ItemPesanan {
    String nama;
    int jumlah;
    double hargaSatuan;

    public ItemPesanan(String nama, int jumlah, double hargaSatuan) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
    }

    public double getSubTotal() {
        return jumlah * hargaSatuan;
    }
}

public class Resto {
    static ArrayList<ItemMenu> daftarMenu = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Data awal menu
        daftarMenu.add(new ItemMenu("Rendang", 25000, "makanan"));
        daftarMenu.add(new ItemMenu("Sate Padang", 20000, "makanan"));
        daftarMenu.add(new ItemMenu("Gulai Ayam", 15000, "makanan"));
        daftarMenu.add(new ItemMenu("Dendeng Balado", 18000, "makanan"));
        daftarMenu.add(new ItemMenu("Es Teh Manis", 5000, "minuman"));
        daftarMenu.add(new ItemMenu("Es Jeruk", 7000, "minuman"));
        daftarMenu.add(new ItemMenu("Kopi Hitam", 8000, "minuman"));

        boolean jalan = true;
        while (jalan) {
            System.out.println("\n============================================");
            System.out.println("    Aplikasi Restoran Padang Uda Samsul");
            System.out.println("============================================");
            System.out.println("1. Menu Pemesanan (Pelanggan)");
            System.out.println("2. Manajemen Menu (Pemilik)");
            System.out.println("0. Keluar");
            System.out.print("Pilihan Anda: ");

            int pilihanUtama;
            while (true) {
                try {
                    pilihanUtama = Integer.parseInt(input.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.print("Input tidak valid! Masukkan angka: ");
                }
            }

            switch (pilihanUtama) {
                case 1:
                    menuPemesanan();
                    break;
                case 2:
                    menuManajemen();
                    break;
                case 0:
                    jalan = false;
                    System.out.println("Terima kasih! Aplikasi ditutup.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        }
        input.close();
    }

    // -------------------- BAGIAN PEMESANAN --------------------
    static void menuPemesanan() {
        ArrayList<ItemPesanan> keranjang = new ArrayList<>();
        boolean pesanLagi = true;

        while (pesanLagi) {
            tampilkanDaftarMenu();
            System.out.print("\nMasukkan nama menu yang ingin dipesan (atau ketik 'selesai' untuk selesai): ");
            String namaPilihan = input.nextLine().trim();

            if (namaPilihan.equalsIgnoreCase("selesai")) {
                pesanLagi = false;
                break;
            }

            // Cari menu
            ItemMenu menuDipilih = null;
            for (ItemMenu item : daftarMenu) {
                if (item.nama.equalsIgnoreCase(namaPilihan)) {
                    menuDipilih = item;
                    break;
                }
            }

            if (menuDipilih == null) {
                System.out.println("Menu tidak ditemukan! Silakan coba lagi.");
                continue;
            }

            // Masukkan jumlah
            int jumlah = 0;
            while (true) {
                System.out.print("Masukkan jumlah pesanan: ");
                try {
                    jumlah = Integer.parseInt(input.nextLine());
                    if (jumlah > 0) break;
                    else System.out.print("Jumlah harus lebih dari 0! Ulangi: ");
                } catch (NumberFormatException e) {
                    System.out.print("Input harus angka! Ulangi: ");
                }
            }

            keranjang.add(new ItemPesanan(menuDipilih.nama, jumlah, menuDipilih.harga));
            System.out.println("Pesanan ditambahkan ke keranjang.\n");
        }

        if (keranjang.isEmpty()) {
            System.out.println("Tidak ada pesanan yang dibuat.");
            return;
        }

        hitungDanCetakStruk(keranjang);
    }

    static void tampilkanDaftarMenu() {
        System.out.println("\n----------- DAFTAR MENU -----------");
        System.out.println("MAKANAN:");
        for (ItemMenu item : daftarMenu) {
            if (item.kategori.equalsIgnoreCase("makanan")) {
                System.out.printf("- %s : Rp %,d%n", item.nama, (int) item.harga);
            }
        }
        System.out.println("\nMINUMAN:");
        for (ItemMenu item : daftarMenu) {
            if (item.kategori.equalsIgnoreCase("minuman")) {
                System.out.printf("- %s : Rp %,d%n", item.nama, (int) item.harga);
            }
        }
        System.out.println("-----------------------------------");
    }

    static void hitungDanCetakStruk(ArrayList<ItemPesanan> keranjang) {
        double totalBiaya = 0;
        int totalItemMinuman = 0;

        // Hitung total awal
        for (ItemPesanan p : keranjang) {
            totalBiaya += p.getSubTotal();
            // Cek jumlah minuman untuk promo beli 1 gratis 1
            for (ItemMenu m : daftarMenu) {
                if (m.nama.equalsIgnoreCase(p.nama) && m.kategori.equals("minuman")) {
                    totalItemMinuman += p.jumlah;
                }
            }
        }

        // Komponen biaya
        final double BIAYA_LAYANAN = 20000;
        double pajak = totalBiaya * 0.10;
        double diskon = 0;
        String catatanDiskon = "";
        String catatanPromo = "";

        // Cek diskon 10%
        if (totalBiaya > 100000) {
            diskon = totalBiaya * 0.10;
            catatanDiskon = "Diskon 10% (Total > Rp 100.000) : - Rp " + (int) diskon;
        }

        // Cek promo beli 1 gratis 1 minuman
        if (totalBiaya > 50000 && totalItemMinuman > 0) {
            catatanPromo = "Promo: Beli 1 Gratis 1 Minuman telah diterapkan";
            // Contoh logika: potong harga setara jumlah gratis
            int gratis = totalItemMinuman / 2;
            if (gratis > 0) {
                // ambil harga minuman termurah untuk potongan
                double hargaMinTermurah = Double.MAX_VALUE;
                for (ItemMenu m : daftarMenu) {
                    if (m.kategori.equals("minuman") && m.harga < hargaMinTermurah) {
                        hargaMinTermurah = m.harga;
                    }
                }
                double potonganPromo = gratis * hargaMinTermurah;
                diskon += potonganPromo;
            }
        }

        double totalAkhir = totalBiaya + pajak + BIAYA_LAYANAN - diskon;

        // CETAK STRUK
        System.out.println("\n\n==================== STRUK PEMBAYARAN ====================");
        System.out.println("Daftar Pesanan:");
        for (ItemPesanan p : keranjang) {
            System.out.printf("- %s x%d @ Rp %,d = Rp %,d%n",
                    p.nama, p.jumlah, (int) p.hargaSatuan, (int) p.getSubTotal());
        }
        System.out.println("----------------------------------------------------------");
        System.out.printf("Total Biaya Pesanan   : Rp %,d%n", (int) totalBiaya);
        System.out.printf("Pajak 10%%             : Rp %,d%n", (int) pajak);
        System.out.printf("Biaya Pelayanan       : Rp %,d%n", (int) BIAYA_LAYANAN);

        if (!catatanDiskon.isEmpty()) System.out.println(catatanDiskon);
        if (!catatanPromo.isEmpty()) System.out.println(catatanPromo);

        System.out.printf("TOTAL YANG DIBAYAR    : Rp %,d%n", (int) totalAkhir);
        System.out.println("==========================================================");
        System.out.println("Terima kasih telah memesan di Restoran Padang Uda Samsul!");
    }

    // -------------------- BAGIAN MANAJEMEN MENU --------------------
    static void menuManajemen() {
        boolean kembali = false;
        String username = "admin";
        String password = "admin123";
        System.out.print("Masukkan username: ");
        String inputUsername = input.nextLine();   
        System.out.print("Masukkan password: ");
        String inputPassword = input.nextLine();
        
        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("Login berhasil! Selamat datang, admin.");
        } else {
            System.out.println("Login gagal! Kembali ke menu utama.");
            return;
        }
        while (!kembali) {
            System.out.println("\n========== MANAJEMEN MENU ==========");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Data Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilihan Anda: ");

            int pilih;
            while (true) {
                try {
                    pilih = Integer.parseInt(input.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.print("Input angka saja: ");
                }
            }

            switch (pilih) {
                case 1:
                    tambahMenu();
                    break;
                case 2:
                    ubahMenu();
                    break;
                case 3:
                    hapusMenu();
                    break;
                case 0:
                    kembali = true;
                    break;
                default:
                    System.out.println("Pilihan tidak ada!");
            }
        }
    }

    static void tambahMenu() {
        System.out.println("\n--- TAMBAH MENU BARU ---");
        System.out.print("Nama Menu: ");
        String nama = input.nextLine();
        System.out.print("Harga: ");
        double harga = 0;
        while (true) {
            try {
                harga = Double.parseDouble(input.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.print("Harga harus angka: ");
            }
        }
        System.out.print("Kategori (makanan/minuman): ");
        String kat = input.nextLine().toLowerCase();
        while (!kat.equals("makanan") && !kat.equals("minuman")) {
            System.out.print("Kategori hanya makanan/minuman: ");
            kat = input.nextLine().toLowerCase();
        }

        System.out.printf("Yakin ingin menambahkan %s? (Ya/Tidak): ", nama);
        String konfirmasi = input.nextLine();
        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu.add(new ItemMenu(nama, harga, kat));
            System.out.println("Menu berhasil ditambahkan.");
        } else {
            System.out.println("Dibatalkan.");
        }
    }

    static void ubahMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("Daftar menu kosong.");
            return;
        }
        tampilkanDaftarMenuDenganNomor();
        System.out.print("Masukkan nomor menu yang akan diubah: ");
        int no = 0;
        while (true) {
            try {
                no = Integer.parseInt(input.nextLine()) - 1;
                if (no >= 0 && no < daftarMenu.size()) break;
                else System.out.print("Nomor tidak valid, ulangi: ");
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka: ");
            }
        }

        ItemMenu m = daftarMenu.get(no);
        System.out.printf("Ubah nama (%s): ", m.nama);
        String namaBaru = input.nextLine();
        if (!namaBaru.isBlank()) m.nama = namaBaru;

        System.out.printf("Ubah harga (Rp %,d): ", (int) m.harga);
        String hrgStr = input.nextLine();
        if (!hrgStr.isBlank()) {
            try {
                m.harga = Double.parseDouble(hrgStr);
            } catch (NumberFormatException ignored) {}
        }

        System.out.printf("Ubah kategori (%s): ", m.kategori);
        String katBaru = input.nextLine().toLowerCase();
        if (katBaru.equals("makanan") || katBaru.equals("minuman")) {
            m.kategori = katBaru;
        }

        System.out.print("Simpan perubahan? (Ya/Tidak): ");
        if (input.nextLine().equalsIgnoreCase("Ya")) {
            daftarMenu.set(no, m);
            System.out.println("Data diperbarui.");
        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    }

    static void hapusMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("Daftar menu kosong.");
            return;
        }
        tampilkanDaftarMenuDenganNomor();
        System.out.print("Masukkan nomor menu yang akan dihapus: ");
        int no = 0;
        while (true) {
            try {
                no = Integer.parseInt(input.nextLine()) - 1;
                if (no >= 0 && no < daftarMenu.size()) break;
                else System.out.print("Nomor tidak valid, ulangi: ");
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka: ");
            }
        }

        System.out.printf("Yakin hapus '%s'? (Ya/Tidak): ", daftarMenu.get(no).nama);
        if (input.nextLine().equalsIgnoreCase("Ya")) {
            daftarMenu.remove(no);
            System.out.println("Menu telah dihapus.");
        } else {
            System.out.println("Dibatalkan.");
        }
    }

    static void tampilkanDaftarMenuDenganNomor() {
        System.out.println("\n--- DAFTAR MENU ---");
        for (int i = 0; i < daftarMenu.size(); i++) {
            ItemMenu m = daftarMenu.get(i);
            System.out.printf("%d. %s | Rp %,d | %s%n",
                    (i + 1), m.nama, (int) m.harga, m.kategori);
        }
    }
}