/*
Nama Program : Person.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class induk yang merepresentasikan seseorang dengan atribut nama dan alamat beserta constructor, getter, dan setter.
*/
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */

public class Person {

    protected String nama;
    protected String alamat;

    public Person() {
    }

    public Person(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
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