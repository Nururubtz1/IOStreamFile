// Nama : [PERYANUR]
// NPM  : [2410010282]

package tugas;

public class Barang {
    private String nama;
    private double harga;
    private int stok;

    // Constructor untuk menginisialisasi data barang
    public Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter untuk mengakses atribut dari luar class
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    // Mengubah data barang menjadi format teks sebaris untuk berkas
    public String keBaris() {
        return nama + ";" + harga + ";" + stok;
    }

    // Format tampilan informasi barang saat dicetak di konsol
    public String info() {
        return nama + " | Harga: Rp" + harga + " | Stok: " + stok;
    }
}

// Nama : [PERYANUR]
// NPM  : [2410010282]
