/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PBO.WEEK15.aaaaa.PBO15tugas11gui.src.main.java.pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */
public class Motor extends Kendaraan {

    private int cc;

    public Motor() {
        super();
        this.cc = 0;
    }

    public Motor(String noPolisi, int cc) {
        super(noPolisi);
        this.cc = cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public int getCc() {
        return this.cc;
    }

    @Override
    public String getJenisKendaraan() {
        return "Motor";
    }

    @Override
    public String getDetailKendaraan() {
        return this.cc + " cc";
    }
}