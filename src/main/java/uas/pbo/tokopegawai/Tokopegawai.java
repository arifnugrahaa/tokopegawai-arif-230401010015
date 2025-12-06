/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package uas.pbo.tokopegawai;

/**
 *
 * @author Anug
 */
public class Tokopegawai {

    public static void main(String[] args) {
        Pegawai[] dataPegawai = new Pegawai[3];

        dataPegawai[0] = new PegawaiTetap("Arif", "P001", "Kasir", 4500000);
        dataPegawai[1] = new PegawaiHarian("Nugraha", "P002", "Pramuniaga", 120, 20000);
        dataPegawai[2] = new PegawaiHarian("Anug", "P003", "Gudang", 100, 18000);

        System.out.println("=== Data Pegawai Toko ===");
        for (Pegawai p : dataPegawai) {
            System.out.println("------------------------");
            System.out.println("Nama       : " + p.getNama());
            System.out.println("ID Pegawai : " + p.getIdPegawai());
            System.out.println("Posisi     : " + p.getPosisi());
            System.out.println("Total Gaji : " + p.hitungGaji());
        }
    }
}
