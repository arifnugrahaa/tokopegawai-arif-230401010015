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
public class PegawaiHarian extends Pegawai {
    private int jamKerja;
    private double upahPerJam;

    public PegawaiHarian(String nama, String idPegawai, String posisi, int jamKerja, double upahPerJam) {
        super(nama, idPegawai, posisi);
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    @Override
    public String hitungGaji() {
        if (jamKerja < 0) {
            System.out.println("Jam kerja tidak valid! Diatur menjadi 0");
            jamKerja = 0;
        }
        if (upahPerJam < 0) {
            System.out.println("Upah per jam tidak valid! Diatur menjadi 0");
            upahPerJam = 0;
        }

        double total = jamKerja * upahPerJam;
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return rupiah.format(total);
    }
}
