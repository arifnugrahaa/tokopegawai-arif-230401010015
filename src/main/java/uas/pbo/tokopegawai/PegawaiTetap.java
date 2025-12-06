/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo.tokopegawai;


import java.text.NumberFormat;
import java.util.Locale;
/**
 *
 * @author Anug
 */
public class PegawaiTetap extends Pegawai {
    private double gajiBulanan;

    public PegawaiTetap(String nama, String idPegawai, String posisi, double gajiBulanan) {
        super(nama, idPegawai, posisi);
        this.gajiBulanan = gajiBulanan;
    }

    @Override
    public String hitungGaji() {
        if (gajiBulanan < 0) {
            System.out.println("Gaji Bulanan tidak valid! Diatur menjadi 0");
            gajiBulanan = 0;
        }

        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return rupiah.format(gajiBulanan);
    }
}
