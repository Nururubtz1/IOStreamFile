package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiri1 {
    public static void main(String[] args) {
        
        // SOAL 1: Mengecek laporan.txt dan ukurannya
        System.out.println("--- SOAL 1 ---");
        File laporan = new File("laporan.txt");
        
        // buat dulu filenya agar bisa terbaca ukurannya saat dicoba
        try {
            laporan.createNewFile(); 
        } catch (IOException e) {
            System.out.println("Gagal membuat file laporan: " + e.getMessage());
        }

        if (laporan.exists()) {
            System.out.println("Apakah berkas laporan.txt ada? : Ya");
            System.out.println("Ukuran berkas (byte)         : " + laporan.length() + " byte");
        } else {
            System.out.println("Berkas laporan.txt tidak ditemukan.");
        }
        
        System.out.println(); // Jeda baris

        // SOAL 2: Membuat folder baru 'arsip'
        System.out.println("--- SOAL 2 ---");
        File folderArsip = new File("arsip");
        
        if (folderArsip.mkdir()) {
            System.out.println("Status: Berhasil membuat folder 'arsip'.");
        } else {
            // mkdir() mengembalikan false jika folder sudah ada atau gagal dibuat
            System.out.println("Status: Gagal membuat folder 'arsip' (Mungkin folder sudah ada).");
        }
        
        System.out.println(); // Jeda baris

        // SOAL 3: Membuat dan menghapus sementara.txt
        System.out.println("--- SOAL 3 ---");
        File fileSementara = new File("sementara.txt");
        
        try {
            // 1. Buat berkasnya
            if (fileSementara.createNewFile()) {
                System.out.println("Berkas 'sementara.txt' berhasil dibuat.");
            }
            
            // 2. Cek status SEBELUM dihapus
            System.out.println("Status SEBELUM dihapus (exists?) : " + fileSementara.exists());
            
            // 3. Hapus berkas
            if (fileSementara.delete()) {
                System.out.println("Berkas 'sementara.txt' berhasil dihapus.");
            } else {
                System.out.println("Gagal menghapus berkas.");
            }
            
            // 4. Cek status SESUDAH dihapus
            System.out.println("Status SESUDAH dihapus (exists?) : " + fileSementara.exists());
            
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan pada Soal 3: " + e.getMessage());
        }
    }
}