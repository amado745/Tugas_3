import java.io.*;
import java.util.*;

// --- 1. Abstract Class MenuItem ---
abstract class MenuItem {
    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Encapsulation (Getters)
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }

    // Metode abstrak
    public abstract void tampilMenu();
}

// --- 2. Subclasses: Makanan, Minuman, Diskon ---

class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String kategori, String jenisMakanan) {
        super(nama, harga, kategori);
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        System.out.println("Makanan: " + getNama() + " | Harga: " + getHarga() + 
                           " | Kategori: " + getKategori() + " | Jenis: " + jenisMakanan);
    }
    
    public String getJenisMakanan() { return jenisMakanan; }
}

class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String kategori, String jenisMinuman) {
        super(nama, harga, kategori);
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println("Minuman: " + getNama() + " | Harga: " + getHarga() + 
                           " | Kategori: " + getKategori() + " | Jenis: " + jenisMinuman);
    }
    
    public String getJenisMinuman() { return jenisMinuman; }
}

class Diskon extends MenuItem {
    private double besarDiskon;

    // Harga untuk objek Diskon diset 0 karena ini adalah pengurang harga
    public Diskon(String nama, String kategori, double besarDiskon) {
        super(nama, 0, kategori); 
        this.besarDiskon = besarDiskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("Promo : " + getNama() + " | Potongan: " + besarDiskon);
    }

    public double getBesarDiskon() {
        return besarDiskon;
    }
}

// --- 3. Class Menu (Pengelola Item) ---
class Menu {
    private ArrayList<MenuItem> daftarMenu;
    private final String fileName = "menu.txt";

    public Menu() {
        daftarMenu = new ArrayList<>();
        muatMenuDariFile(); // No. 9 Load dari file saat start
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
        simpanMenuKeFile(); // Auto save saat tambah item
    }

    public void tampilkanSemuaMenu() {
        System.out.println("\n--- DAFTAR MENU RESTORAN ---");
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu kosong.");
        } else {
            for (int i = 0; i < daftarMenu.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarMenu.get(i).tampilMenu();
            }
        }
    }

    public MenuItem getItem(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new IndexOutOfBoundsException("Item dengan nomor tersebut tidak ada!");
        }
        return daftarMenu.get(index);
    }

    // No. 9 Implementasi File I/O untuk Menu
    private void simpanMenuKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (MenuItem item : daftarMenu) {
                if (item instanceof Makanan) {
                    writer.write("Makanan;" + item.getNama() + ";" + item.getHarga() + ";" + item.getKategori() + ";" + ((Makanan) item).getJenisMakanan());
                } else if (item instanceof Minuman) {
                    writer.write("Minuman;" + item.getNama() + ";" + item.getHarga() + ";" + item.getKategori() + ";" + ((Minuman) item).getJenisMinuman());
                } else if (item instanceof Diskon) {
                    writer.write("Diskon;" + item.getNama() + ";0;" + item.getKategori() + ";" + ((Diskon) item).getBesarDiskon());
                }
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    private void muatMenuDariFile() {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts[0].equals("Makanan")) {
                    daftarMenu.add(new Makanan(parts[1], Double.parseDouble(parts[2]), parts[3], parts[4]));
                } else if (parts[0].equals("Minuman")) {
                    daftarMenu.add(new Minuman(parts[1], Double.parseDouble(parts[2]), parts[3], parts[4]));
                } else if (parts[0].equals("Diskon")) {
                    daftarMenu.add(new Diskon(parts[1], parts[3], Double.parseDouble(parts[4])));
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }
    }
}

// --- 4. Class Pesanan (Pencatat Pesanan) ---
class Pesanan {
    private ArrayList<MenuItem> listPesanan;

    public Pesanan() {
        listPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        listPesanan.add(item);
        System.out.println(item.getNama() + " berhasil ditambahkan ke pesanan.");
    }

    public double hitungTotal() {
        double total = 0;
        double totalDiskon = 0;

        // Hitung harga item
        for (MenuItem item : listPesanan) {
            if (!(item instanceof Diskon)) {
                total += item.getHarga();
            }
        }
        
        // Hitung diskon (jika ada item diskon dalam pesanan)
        for (MenuItem item : listPesanan) {
            if (item instanceof Diskon) {
                totalDiskon += ((Diskon) item).getBesarDiskon();
            }
        }

        return (total - totalDiskon) < 0 ? 0 : (total - totalDiskon);
    }

    public void cetakStruk() {
        System.out.println("\n--- STRUK PESANAN ---");
        for (MenuItem item : listPesanan) {
            if (item instanceof Diskon) {
                System.out.printf("%-20s : -Rp %.2f\n", item.getNama(), ((Diskon) item).getBesarDiskon());
            } else {
                System.out.printf("%-20s :  Rp %.2f\n", item.getNama(), item.getHarga());
            }
        }
        System.out.println("--------------------------------");
        System.out.printf("TOTAL BAYAR          :  Rp %.2f\n", hitungTotal());
        
        simpanStrukKeFile();
    }

    // No. 9 Simpan Struk
    private void simpanStrukKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("struk.txt"))) {
            writer.write("--- STRUK PESANAN ---");
            writer.newLine();
            for (MenuItem item : listPesanan) {
                if (item instanceof Diskon) {
                   writer.write(item.getNama() + " : -Rp " + ((Diskon) item).getBesarDiskon());
                } else {
                   writer.write(item.getNama() + " : Rp " + item.getHarga());
                }
                writer.newLine();
            }
            writer.write("--------------------------------");
            writer.newLine();
            writer.write("TOTAL: Rp " + hitungTotal());
            System.out.println("(Struk telah disimpan ke struk.txt)");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk.");
        }
    }
}

// --- MAIN CLASS (Program Utama) ---
public class RestoranApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menuRestoran = new Menu();
        Pesanan pesananSaatIni = new Pesanan();
        boolean running = true;

        while (running) {
            System.out.println("\n=== APLIKASI RESTORAN ===");
            System.out.println("1. Tambah Item Baru ke Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Pesan Item");
            System.out.println("4. Hitung Total & Cetak Struk");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilihan = 0;
            try {
                pilihan = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }

            // No. 10 Struktur Keputusan (Switch)
            switch (pilihan) {
                case 1:
                    tambahItemMenu(scanner, menuRestoran);
                    break;
                case 2:
                    menuRestoran.tampilkanSemuaMenu();
                    break;
                case 3:
                    terimaPesanan(scanner, menuRestoran, pesananSaatIni);
                    break;
                case 4:
                    pesananSaatIni.cetakStruk();
                    // Reset pesanan setelah bayar
                    pesananSaatIni = new Pesanan(); 
                    break;
                case 5:
                    System.out.println("Terima kasih!");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();
    }

    private static void tambahItemMenu(Scanner scanner, Menu menu) {
        System.out.println("\n-- Tambah Item Menu --");
        System.out.println("Jenis: 1. Makanan, 2. Minuman, 3. Diskon");
        System.out.print("Pilih: ");
        String jenis = scanner.nextLine();

        System.out.print("Nama Item: ");
        String nama = scanner.nextLine();
        System.out.print("Kategori: ");
        String kategori = scanner.nextLine();

        try {
            if (jenis.equals("1")) {
                System.out.print("Harga: ");
                double harga = Double.parseDouble(scanner.nextLine());
                System.out.print("Jenis Makanan (cth: Gorengan/Kuah): ");
                String jnsMkn = scanner.nextLine();
                menu.tambahItem(new Makanan(nama, harga, kategori, jnsMkn));
            } else if (jenis.equals("2")) {
                System.out.print("Harga: ");
                double harga = Double.parseDouble(scanner.nextLine());
                System.out.print("Jenis Minuman (cth: Panas/Dingin): ");
                String jnsMnm = scanner.nextLine();
                menu.tambahItem(new Minuman(nama, harga, kategori, jnsMnm));
            } else if (jenis.equals("3")) {
                System.out.print("Besar Potongan Harga: ");
                double diskon = Double.parseDouble(scanner.nextLine());
                menu.tambahItem(new Diskon(nama, kategori, diskon));
            } else {
                System.out.println("Jenis salah.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Input harga/angka tidak valid.");
        }
    }

    private static void terimaPesanan(Scanner scanner, Menu menu, Pesanan pesanan) {
        menu.tampilkanSemuaMenu();
        System.out.print("Masukkan nomor item yang ingin dipesan: ");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            // No. 7 Exception Handling (Mengakses item)
            MenuItem item = menu.getItem(index);
            pesanan.tambahPesanan(item);
        } catch (NumberFormatException e) {
            System.out.println("Input harus angka.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}