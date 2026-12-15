/*
Nama Program : ArrayOfPegawai.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class penampung array objek Pegawai untuk menambah dan mencari pegawai berdasarkan NIP, menghitung rata-rata, gaji maksimum dan minimum, mengurutkan gaji (selection sort), dan membuat laporan gaji.
*/
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */
public class ArrayOfPegawai {

    private Pegawai[] daftarPegawai;
    private int jumlahPegawai;

    public ArrayOfPegawai(int kapasitas) {
        this.daftarPegawai = new Pegawai[kapasitas];
        this.jumlahPegawai = 0;
    }

    public void setDaftarPegawai(Pegawai[] daftarPegawai) {
        this.daftarPegawai = daftarPegawai;
    }

    public void setJumlahPegawai(int jumlahPegawai) {
        this.jumlahPegawai = jumlahPegawai;
    }

    public int getJumlahPegawai() {
        return this.jumlahPegawai;
    }

    public int getKapasitas() {
        return this.daftarPegawai.length;
    }

    public boolean tambahPegawai(Pegawai pegawai) {
        if (this.jumlahPegawai < this.daftarPegawai.length) {
            this.daftarPegawai[this.jumlahPegawai] = pegawai;
            this.jumlahPegawai++;
            return true;
        }
        return false;
    }

    public Pegawai cariPegawai(String nip) {
        for (int i = 0; i < this.jumlahPegawai; i++) {
            if (this.daftarPegawai[i].getNip().equals(nip)) {
                return this.daftarPegawai[i];
            }
        }
        return null;
    }

    public double getRataRataGaji() {
        if (this.jumlahPegawai == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < this.jumlahPegawai; i++) {
            total += this.daftarPegawai[i].getGatot();
        }
        return total / this.jumlahPegawai;
    }

    public Pegawai getPegawaiMaxGaji() {
        if (this.jumlahPegawai == 0) {
            return null;
        }
        Pegawai maxPegawai = this.daftarPegawai[0];
        for (int i = 1; i < this.jumlahPegawai; i++) {
            if (this.daftarPegawai[i].getGatot() > maxPegawai.getGatot()) {
                maxPegawai = this.daftarPegawai[i];
            }
        }
        return maxPegawai;
    }

    public Pegawai getPegawaiMinGaji() {
        if (this.jumlahPegawai == 0) {
            return null;
        }
        Pegawai minPegawai = this.daftarPegawai[0];
        for (int i = 1; i < this.jumlahPegawai; i++) {
            if (this.daftarPegawai[i].getGatot() < minPegawai.getGatot()) {
                minPegawai = this.daftarPegawai[i];
            }
        }
        return minPegawai;
    }

    public void urutkanGaji(boolean isAscending) {
        if (this.jumlahPegawai <= 1) {
            return;
        }

        for (int i = 0; i < this.jumlahPegawai - 1; i++) {
            int targetIdx = i;
            for (int j = i + 1; j < this.jumlahPegawai; j++) {
                if (isAscending) {
                    if (this.daftarPegawai[j].getGatot() < this.daftarPegawai[targetIdx].getGatot()) {
                        targetIdx = j;
                    }
                } else {
                    if (this.daftarPegawai[j].getGatot() > this.daftarPegawai[targetIdx].getGatot()) {
                        targetIdx = j;
                    }
                }
            }

            if (targetIdx != i) {
                Pegawai temp = this.daftarPegawai[i];
                this.daftarPegawai[i] = this.daftarPegawai[targetIdx];
                this.daftarPegawai[targetIdx] = temp;
            }
        }
    }

    public String getLaporanString() {
        if (this.jumlahPegawai == 0) {
            return "Belum ada data pegawai yang diinput.";
        }

        String garis = "-".repeat(165) + "\n";
        StringBuilder sb = new StringBuilder();
        sb.append("=== DAFTAR GAJI HARIAN PT INFORMATIKA ===\n");
        sb.append(garis);
        sb.append(String.format("| %-3s | %-6s | %-12s | %-15s | %-3s | %-8s | %-8s | %-8s | %-10s | %-14s | %-14s | %-14s | %-10s |\n",
                "No", "NIP", "Nama", "Alamat", "Gol", "Datang", "Pulang", "Lama", "Jam Lembur", "Gaji Harian", "Lembur", "Total", "Status"));
        sb.append(garis);

        for (int i = 0; i < this.jumlahPegawai; i++) {
            Pegawai p = this.daftarPegawai[i];
            Waktu wLembur = p.getWaktuLembur();
            String strLembur = (wLembur.totalDetik() == 0) ? "-" : wLembur.toString();

            sb.append(String.format("| %-3d | %-6s | %-12s | %-15s | %-3d | %-8s | %-8s | %-8s | %-10s | Rp%-12s | Rp%-12s | Rp%-12s | %-10s |\n",
                    i + 1, p.getNip(), p.getNama(), p.getAlamat(), p.getGol(),
                    p.getDtg().toString(), p.getPlg().toString(), p.getSelisih().toString(), strLembur,
                    FormatUtil.formatRibuan(p.getHarian()), FormatUtil.formatRibuan(p.getLembur()),
                    FormatUtil.formatRibuan(p.getGatot()), p.getStatusString()));
        }

        sb.append(garis);
        sb.append("Total pegawai: ").append(this.jumlahPegawai);
        return sb.toString();
    }
}