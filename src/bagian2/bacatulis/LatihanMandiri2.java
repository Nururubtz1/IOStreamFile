package bagian2.bacatulis;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class LatihanMandiri2 {
    public static void main(String[] args) {
        
        // SOAL 1: Menulis 5 hari dan membacanya
        System.out.println("--- SOAL 1 ---");
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt"))) {
            penulis.println("Senin");
            penulis.println("Selasa");
            penulis.println("Rabu");
            penulis.println("Kamis");
            penulis.println("Jumat");
            System.out.println("Status: 5 nama hari berhasil ditulis ke hari.txt.");
        } catch (IOException e) {
            System.out.println("Gagal menulis: " + e.getMessage());
        }

        System.out.println("Isi berkas hari.txt saat ini:");
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) {
                System.out.println("- " + baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }

        System.out.println(); 

        // SOAL 2: Menambah (Append) 2 hari & membacanya
        System.out.println("--- SOAL 2 ---");
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt", true))) {
            penulis.println("Sabtu");
            penulis.println("Minggu");
            System.out.println("Status: 2 nama hari (Sabtu, Minggu) berhasil di-append.");
        } catch (IOException e) {
            System.out.println("Gagal menambah data: " + e.getMessage());
        }

        System.out.println("Isi berkas hari.txt setelah ditambah:");
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) {
                System.out.println("- " + baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }

        System.out.println();

        // SOAL 3: Menghitung jumlah baris dalam berkas
        System.out.println("--- SOAL 3 ---");
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            int jumlahBaris = 0;
            while (pembaca.readLine() != null) {
                jumlahBaris++;
            }
            System.out.println("Total jumlah baris dalam berkas hari.txt adalah: " + jumlahBaris + " baris.");
        } catch (IOException e) {
            System.out.println("Gagal menghitung baris: " + e.getMessage());
        }
    }
}