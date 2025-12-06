/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo.tokopegawai;

/**
 *
 * @author Anug
 */
public abstract class Pegawai {
    protected String nama;
    protected String idPegawai;
    protected String posisi;

    public Pegawai(String nama, String idPegawai, String posisi) {
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.posisi = posisi;
    }

    public String getNama() {
        return nama;
    }

    public String getIdPegawai() {
        return idPegawai;
    }

    public String getPosisi() {
        return posisi;
    }

    public abstract String hitungGaji();
}
