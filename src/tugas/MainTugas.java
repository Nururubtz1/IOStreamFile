// Nama : [PERYANUR]
// NPM  : [2410010282]

package tugas;

public class MainTugas {
    public static void main(String[] args) {
        
        // 1. Array String kategori dengan ukuran tetap (Minimal 3 Kategori)
        String[] kategori = new String[4];
        kategori[0] = "Elektronik";
        kategori[1] = "Pakaian";
        kategori[2] = "Makanan & Minuman";
        kategori[3] = "Alat Tulis";

        System.out.println("=== KATEGORI TOKO ===");
        for (String kat : kategori) {
            System.out.println("- " + kat);
        }
        System.out.println();

        // 2. Membuat objek Gudang pertama dan mengisi minimal 5 barang
        Gudang gudangUtama = new Gudang("barang.txt");
        gudangUtama.tambahBarang(new Barang("Laptop", 7500000, 5));
        gudangUtama.tambahBarang(new Barang("Mouse Wireless", 150000, 15));
        gudangUtama.tambahBarang(new Barang("Keyboard Mekanik", 450000, 8));
        gudangUtama.tambahBarang(new Barang("Monitor 24 Inch", 1800000, 4));
        gudangUtama.tambahBarang(new Barang("Headset Gaming", 350000, 10));

        // Menampilkan data dan menyimpan ke berkas teks
        gudangUtama.tampilkanSemua();
        gudangUtama.simpanKeBerkas();
        System.out.println("Total Nilai Persediaan Awal: Rp" + gudangUtama.totalNilai());
        
        System.out.println("\n--------------------------------------------------\n");

        // 3. Membuat objek Gudang baru untuk membuktikan data tersimpan di berkas
        System.out.println("Membuka objek gudang baru (kosong)...");
        Gudang gudangBaru = new Gudang("barang.txt");
        
        // Memuat kembali data dari file barang.txt
        gudangBaru.muatDariBerkas();
        gudangBaru.tampilkanSemua();
        
        // Menampilkan total nilai persediaan dari objek baru
        System.out.println("Total Nilai Persediaan Setelah Dimuat: Rp" + gudangBaru.totalNilai());
    }
}

// Nama : [PERYANUR]
// NPM  : [2410010282]
