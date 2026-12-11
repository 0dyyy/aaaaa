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

public class Person {

    protected String nama;
    protected String alamat;

    public Person() {
    }

    public Person(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    public boolean inputPersonGUI(Component parent) {
        String n = FormatUtil.promptNonEmpty(parent, "Data Pemilik", "Masukkan nama:");
        if (n == null) return false;

        String a = FormatUtil.promptNonEmpty(parent, "Data Pemilik", "Masukkan alamat:");
        if (a == null) return false;

        this.nama = n;
        this.alamat = a;
        return true;
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return this.alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
}