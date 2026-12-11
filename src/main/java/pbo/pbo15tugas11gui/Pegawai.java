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
import javax.swing.JOptionPane;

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

    public boolean inputClassGUI(Component parent) {
        String inNip = FormatUtil.promptNonEmpty(parent, "Input Pegawai", "Masukkan NIP pegawai:");
        if (inNip == null) return false;

        if (!super.inputPersonGUI(parent)) return false;

        String[] pilihanGol = {"1", "2", "3", "4"};
        Object selected = JOptionPane.showInputDialog(
                parent,
                "Pilih Golongan Pegawai:\n"
                + "1: Gaji 150 rb | Lembur 50.000/jam\n"
                + "2: Gaji 200 rb | Lembur 75.000/jam\n"
                + "3: Gaji 400 rb | Lembur 150.000/jam\n"
                + "4: Gaji 500 rb | Lembur 200.000/jam",
                "Golongan Pegawai",
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihanGol,
                pilihanGol[0]
        );
        if (selected == null) return false;

        this.nip = inNip;
        this.gol = Integer.parseInt(selected.toString());
        return true;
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