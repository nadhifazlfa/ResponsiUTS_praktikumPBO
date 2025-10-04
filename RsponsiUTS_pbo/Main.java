/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ResponsiUTS;

/**
 *
 * @author ASUS
 */
public class Main {
     public static void main(String[] args) {
        // Polimorfisme pada Produk
        Produk produk1 = new Elektronik("Handphone", 9000000, 2);
        Produk produk2 = new Makanan("Floss Roll", 40000, "12-12-2025");

        // Polimorfisme pada Pegawai
        Pegawai pegawai1 = new PegawaiTetap("Sasa", 7000000, 1500000);
        Pegawai pegawai2 = new PegawaiKontrak("Fina", 5000000, 12);

        // Tampilkan informasi
        System.out.println("=== Data Produk ===");
        produk1.tampilkanInfo();
        System.out.println();
        produk2.tampilkanInfo();

        System.out.println("\n=== Data Pegawai ===");
        pegawai1.tampilkanInfo();
        System.out.println();
        pegawai2.tampilkanInfo();
     }
}
