/*
Nama Program : Pegawai.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class turunan Person yang menyimpan NIP, golongan, jam datang dan pulang, serta menghitung lama kerja, gaji harian, lembur, gaji total, dan status pegawai.
*/
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */

public class Pegawai extends Person {

    private String nip;
    private int gol;
    private Waktu dtg;
    private Waktu plg;

    public Pegawai() {
        super();
    }

    public Pegawai(String nama, String alamat, String nip, int gol, Waktu dtg, Waktu plg) {
        super(nama, alamat);
        this.nip = nip;
        this.gol = gol;
        this.dtg = dtg;
        this.plg = plg;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public void setGol(int gol) {
        this.gol = gol;
    }

    public void setDtg(Waktu dtg) {
        this.dtg = dtg;
    }

    public void setPlg(Waktu plg) {
        this.plg = plg;
    }

    public void setClass(String nama, String alamat, String nip, int gol, Waktu dtg, Waktu plg) {
        super.setNama(nama);
        super.setAlamat(alamat);
        this.nip = nip;
        this.gol = gol;
        this.dtg = dtg;
        this.plg = plg;
    }

    public String getNip() {
        return this.nip;
    }

    public int getGol() {
        return this.gol;
    }

    public Waktu getDtg() {
        return this.dtg;
    }

    public Waktu getPlg() {
        return this.plg;
    }

    public Waktu getSelisih() {
        return this.plg.selisihDtg(this.dtg);
    }

    public double getHarian() {
        switch (this.gol) {
            case 1: return 150000;
            case 2: return 200000;
            case 3: return 400000;
            case 4: return 500000;
            default: return 0;
        }
    }

    public double getLembur() {
        int totalDetikKerja = getSelisih().totalDetik();

        if (totalDetikKerja >= 8 * 3600) {
            int jamLembur = (totalDetikKerja / 3600) - 8;

            switch (this.gol) {
                case 1: return 50000 * jamLembur;
                case 2: return 75000 * jamLembur;
                case 3: return 150000 * jamLembur;
                case 4: return 200000 * jamLembur;
                default: return 0;
            }
        }
        return 0.0;
    }

    public double getGatot() {
        return getHarian() + getLembur();
    }

    public Waktu getWaktuLembur() {
        int detikLembur = getSelisih().totalDetik() - (8 * 3600);

        if (detikLembur > 0) {
            int j = detikLembur / 3600;
            int m = (detikLembur % 3600) / 60;
            int d = detikLembur % 60;
            return new Waktu(j, m, d);
        }
        return new Waktu(0, 0, 0);
    }

    public String getStatusString() {
        return (getSelisih().totalDetik() < 8 * 3600) ? "Peringatan" : "ok";
    }
}