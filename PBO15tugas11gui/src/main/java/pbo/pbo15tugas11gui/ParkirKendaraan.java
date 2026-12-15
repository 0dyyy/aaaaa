/*
Nama Program : ParkirKendaraan.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class yang merepresentasikan satu data parkir (waktu masuk, waktu keluar, kendaraan, pemilik), menghitung harga parkir untuk umum (per jam) dan pegawai (per hari), serta membentuk baris tabel laporan.
*/
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */
public class ParkirKendaraan {

    private Waktu dtg;
    private Waktu plg;
    private Kendaraan kendaraan;
    private Person person;

    public ParkirKendaraan() {
    }

    public ParkirKendaraan(Waktu dtg, Waktu plg, Kendaraan kendaraan, Person person) {
        this.dtg = dtg;
        this.plg = plg;
        this.kendaraan = kendaraan;
        this.person = person;
    }

    public void setParkirKendaraan(Waktu dtg, Waktu plg, Kendaraan kendaraan, Person person) {
        this.dtg = dtg;
        this.plg = plg;
        this.kendaraan = kendaraan;
        this.person = person;
    }

    public void setDtg(Waktu dtg) {
        this.dtg = dtg;
    }

    public void setPlg(Waktu plg) {
        this.plg = plg;
    }

    public void setKendaraan(Kendaraan kendaraan) {
        this.kendaraan = kendaraan;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Waktu getDtg() {
        return this.dtg;
    }

    public Waktu getPlg() {
        return this.plg;
    }

    public Kendaraan getKendaraan() {
        return this.kendaraan;
    }

    public Person getPerson() {
        return this.person;
    }

    public double HargaParkir() {
        if (person instanceof Pegawai) {
            double hari = Math.ceil(plg.selisihDtg(dtg).totalDetik() / 86400.0);
            if (hari < 1) {
                hari = 1.0;
            }
            if (this.kendaraan instanceof Mobil) {
                return hari * 6000.0;
            } else if (this.kendaraan instanceof Motor) {
                return hari * 3000.0;
            }
        }

        double jam = Math.ceil(plg.selisihDtg(dtg).totalDetik() / 3600.0);
        if (jam < 1) {
            jam = 1.0;
        }

        if (this.kendaraan instanceof Mobil) {
            return jam * 3000.0;
        } else if (this.kendaraan instanceof Motor) {
            return jam * 2000.0;
        } else if (this.kendaraan instanceof Truk) {
            return jam * 5000.0;
        }

        return 0;
    }

    public static String getGarisTabel() {
        return "-".repeat(139) + "\n";
    }

    public static String getHeaderTabel() {
        return getGarisTabel()
                + String.format("| %-3s | %-10s | %-15s | %-8s | %-10s | %-17s | %-17s | %-17s | %-14s |\n",
                        "No", "No Polisi", "Nama Pemilik", "Jenis", "Detail", "Waktu Masuk", "Waktu Keluar", "Durasi", "Harga Parkir")
                + getGarisTabel();
    }

    public String getRowString(int no) {
        return String.format("| %-3d | %-10s | %-15s | %-8s | %-10s | %-17s | %-17s | %-17s | Rp%-12s |\n",
                no, this.kendaraan.getNoPolisi(), this.person.getNama(), this.kendaraan.getJenisKendaraan(),
                this.kendaraan.getDetailKendaraan(), this.dtg.toString(), this.plg.toString(),
                this.plg.selisihDtg(dtg).toString(), FormatUtil.formatRibuan(HargaParkir()));
    }
}