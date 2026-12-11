/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PBO.WEEK15.aaaaa.PBO15tugas11gui.src.main.java.pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */
public class ArrayOfParkirKendaraan {

    private ParkirKendaraan[] daftarParkir;
    private int jumlahParkir;

    public ArrayOfParkirKendaraan(int kapasitas) {
        this.daftarParkir = new ParkirKendaraan[kapasitas];
        this.jumlahParkir = 0;
    }

    public int getJumlahParkir() {
        return this.jumlahParkir;
    }

    public int getKapasitas() {
        return this.daftarParkir.length;
    }

    public boolean tambahParkir(ParkirKendaraan parkir) {
        if (this.jumlahParkir < this.daftarParkir.length) {
            this.daftarParkir[this.jumlahParkir] = parkir;
            this.jumlahParkir++;
            return true;
        }
        return false;
    }

    public String getLaporanString() {
        if (this.jumlahParkir == 0) {
            return "Belum ada data parkir yang diinput.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== DAFTAR PARKIR KENDARAAN ===\n");
        sb.append(ParkirKendaraan.getHeaderTabel());

        for (int i = 0; i < this.jumlahParkir; i++) {
            sb.append(this.daftarParkir[i].getRowString(i + 1));
        }

        sb.append(ParkirKendaraan.getGarisTabel());
        sb.append("Total kendaraan: ").append(this.jumlahParkir);
        return sb.toString();
    }
}