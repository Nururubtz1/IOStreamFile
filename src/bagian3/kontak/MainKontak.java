package bagian3.kontak; 
  
public class MainKontak { 
    public static void main(String[] args) { 
        // Membuat objek pengelola dan mengisinya 
        BukuKontak buku = new BukuKontak("kontak.txt"); 
        
        // tambahan email
        buku.tambahKontak(new Kontak("Andi", "0811111", "andi@mail.com")); 
        buku.tambahKontak(new Kontak("Budi", "0822222", "budi@mail.com")); 
        buku.tambahKontak(new Kontak("Citra", "0833333", "citra@mail.com")); 
  
        buku.tampilkanSemua(); 
        buku.simpanKeBerkas(); 
  
        System.out.println(); 

        // tambahahan pengujian cari kontak
        System.out.println("== Uji Coba Pencarian ==");
        buku.cariKontak("Budi");
        buku.cariKontak("Dewi"); // Uji coba kontak yang tidak ada
        System.out.println();

        // tambahan pengujian hapus kontak
        System.out.println("== Uji Coba Hapus Kontak ==");
        buku.hapusKontak("Andi");
        System.out.println();
  
        // Objek baru yang kosong, lalu memuat dari berkas 
        BukuKontak bukuLain = new BukuKontak("kontak.txt"); 
        bukuLain.muatDariBerkas(); 
        bukuLain.tampilkanSemua(); 
        System.out.println("Jumlah kontak: " + bukuLain.jumlahKontak()); 
    } 
}