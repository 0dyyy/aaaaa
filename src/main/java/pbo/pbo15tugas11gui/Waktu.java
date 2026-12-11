/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */

import java.awt.Component;

public class Waktu {

    private int hari;
    private int jam;
    private int menit;
    private int detik;

    private Waktu toWaktu(int totalDetik) {
        int h = totalDetik / 86400;
        totalDetik %= 86400;

        int j = totalDetik / 3600;
        totalDetik %= 3600;

        int m = totalDetik / 60;
        totalDetik %= 60;

        int d = totalDetik;

        return new Waktu(h, j, m, d);
    }

    public Waktu() {
        this.hari = 0;
        this.jam = 0;
        this.menit = 0;
        this.detik = 0;
    }

    public Waktu(int jam, int menit, int detik) {
        this.hari = 0;
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public Waktu(int hari, int jam, int menit, int detik) {
        this.hari = hari;
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public void setHari(int hari) {
        this.hari = (hari >= 0) ? hari : 0;
    }

    public void setJam(int jam) {
        this.jam = (jam >= 0 && jam <= 23) ? jam : 0;
    }

    public void setMenit(int menit) {
        this.menit = (menit >= 0 && menit <= 59) ? menit : 0;
    }

    public void setDetik(int detik) {
        this.detik = (detik >= 0 && detik <= 59) ? detik : 0;
    }

    public void setWaktu(int jam, int menit, int detik) {
        this.hari = 0;
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public void setWaktu(int hari, int jam, int menit, int detik) {
        this.hari = hari;
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public int getHari() {
        return this.hari;
    }

    public int getJam() {
        return this.jam;
    }

    public int getMenit() {
        return this.menit;
    }

    public int getDetik() {
        return this.detik;
    }

    public boolean inputGUI(Component parent, String title) {
        Integer j = FormatUtil.promptRange(parent, title, "Masukkan Jam", 0, 23);
        if (j == null) return false;

        Integer m = FormatUtil.promptRange(parent, title, "Masukkan Menit", 0, 59);
        if (m == null) return false;

        Integer d = FormatUtil.promptRange(parent, title, "Masukkan Detik", 0, 59);
        if (d == null) return false;

        this.hari = 0;
        this.jam = j;
        this.menit = m;
        this.detik = d;
        return true;
    }

    public int totalDetik() {
        return this.hari * 86400 + this.jam * 3600 + this.menit * 60 + this.detik;
    }

    public void selisih(Waktu dtg, Waktu plg) {
        int detikDtg = dtg.totalDetik();
        int detikPlg = plg.totalDetik();

        if (detikDtg > detikPlg) {
            detikPlg += (3600 * 24);
        }

        int detikSelisih = Math.abs(detikPlg - detikDtg);
        Waktu temp = toWaktu(detikSelisih);
        this.hari = temp.hari;
        this.jam = temp.jam;
        this.menit = temp.menit;
        this.detik = temp.detik;
    }

    public Waktu selisihDtg(Waktu dtg) {
        int detikDtg = dtg.totalDetik();
        int detikPlg = this.totalDetik();

        if (detikDtg > detikPlg) {
            detikPlg += (3600 * 24);
        }

        int detikSelisih = Math.abs(detikPlg - detikDtg);
        return toWaktu(detikSelisih);
    }

    public Waktu selisihPlg(Waktu plg) {
        int detikDtg = this.totalDetik();
        int detikPlg = plg.totalDetik();

        if (detikDtg > detikPlg) {
            detikPlg += (3600 * 24);
        }

        int detikSelisih = Math.abs(detikPlg - detikDtg);
        return toWaktu(detikSelisih);
    }

    @Override
    public String toString() {
        if (this.hari > 0) {
            return String.format("%d hari %02d:%02d:%02d", this.hari, this.jam, this.menit, this.detik);
        }
        return String.format("%02d:%02d:%02d", this.jam, this.menit, this.detik);
    }
}