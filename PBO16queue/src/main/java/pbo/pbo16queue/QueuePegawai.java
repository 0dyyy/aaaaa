/*
Nama Program : QueuePegawai.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class struktur data Queue (antrian FIFO) berbasis linked list untuk menyimpan objek Pegawai dengan operasi enqueue, dequeue, peek, pencarian NIP, rata-rata, gaji maksimum dan minimum, pengurutan gaji (selection sort), dan laporan gaji.
*/
package pbo.pbo16queue;

/**
 *
 * @author radit
 */
public class QueuePegawai {
    private static class Node {
        Pegawai data;
        Node next;

        Node(Pegawai data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int jumlahPegawai;

    public QueuePegawai() {
        this.front = null;
        this.rear = null;
        this.jumlahPegawai = 0;
    }

    public boolean isEmpty() {
        return this.front == null;
    }

    public int getJumlahPegawai() {
        return this.jumlahPegawai;
    }

    public void setJumlahPegawai(int jumlahPegawai) {
        this.jumlahPegawai = jumlahPegawai;
    }

    public Node getFront() {
        return front;
    }

    public void setFront(Node front) {
        this.front = front;
    }

    public Node getRear() {
        return rear;
    }

    public void setRear(Node rear) {
        this.rear = rear;
    }
    
    

    public void enqueue(Pegawai pegawai) {
        Node newNode = new Node(pegawai);
        if (isEmpty()) {
            this.front = newNode;
            this.rear = newNode;
        } else {
            this.rear.next = newNode;
            this.rear = newNode;
        }
        this.jumlahPegawai++;
    }

    public Pegawai dequeue() {
        if (isEmpty()) {
            return null;
        }
        Pegawai data = this.front.data;
        this.front = this.front.next;
        if (this.front == null) {
            this.rear = null;
        }
        this.jumlahPegawai--;
        return data;
    }

    public Pegawai peek() {
        return isEmpty() ? null : this.front.data;
    }

    public Pegawai cariPegawai(String nip) {
        Node curr = this.front;
        while (curr != null) {
            if (curr.data.getNip().equals(nip)) {
                return curr.data;
            }
            curr = curr.next;
        }
        return null;
    }

    public double getRataRataGaji() {
        if (isEmpty()) {
            return 0;
        }
        double total = 0;
        Node curr = this.front;
        while (curr != null) {
            total += curr.data.getGatot();
            curr = curr.next;
        }
        return total / this.jumlahPegawai;
    }

    public Pegawai getPegawaiMaxGaji() {
        if (isEmpty()) {
            return null;
        }
        Pegawai maxPegawai = this.front.data;
        Node curr = this.front.next;
        while (curr != null) {
            if (curr.data.getGatot() > maxPegawai.getGatot()) {
                maxPegawai = curr.data;
            }
            curr = curr.next;
        }
        return maxPegawai;
    }

    public Pegawai getPegawaiMinGaji() {
        if (isEmpty()) {
            return null;
        }
        Pegawai minPegawai = this.front.data;
        Node curr = this.front.next;
        while (curr != null) {
            if (curr.data.getGatot() < minPegawai.getGatot()) {
                minPegawai = curr.data;
            }
            curr = curr.next;
        }
        return minPegawai;
    }

    public void urutkanGaji(boolean isAscending) {
        if (this.jumlahPegawai <= 1) {
            return;
        }

        for (Node i = this.front; i != null; i = i.next) {
            Node target = i;
            for (Node j = i.next; j != null; j = j.next) {
                if (isAscending) {
                    if (j.data.getGatot() < target.data.getGatot()) {
                        target = j;
                    }
                } else {
                    if (j.data.getGatot() > target.data.getGatot()) {
                        target = j;
                    }
                }
            }

            if (target != i) {
                Pegawai temp = i.data;
                i.data = target.data;
                target.data = temp;
            }
        }
    }

    public String getLaporanString() {
        if (isEmpty()) {
            return "Belum ada data pegawai yang diinput.";
        }

        String garis = "-".repeat(165) + "\n";
        StringBuilder sb = new StringBuilder();
        sb.append("=== DAFTAR GAJI HARIAN PT INFORMATIKA ===\n");
        sb.append(garis);
        sb.append(String.format("| %-3s | %-6s | %-12s | %-15s | %-3s | %-8s | %-8s | %-8s | %-10s | %-14s | %-14s | %-14s | %-10s |\n",
                "No", "NIP", "Nama", "Alamat", "Gol", "Datang", "Pulang", "Lama", "Jam Lembur", "Gaji Harian", "Lembur", "Total", "Status"));
        sb.append(garis);

        int no = 1;
        Node curr = this.front;
        while (curr != null) {
            Pegawai p = curr.data;
            Waktu wLembur = p.getWaktuLembur();
            String strLembur = (wLembur.totalDetik() == 0) ? "-" : wLembur.toString();

            sb.append(String.format("| %-3d | %-6s | %-12s | %-15s | %-3d | %-8s | %-8s | %-8s | %-10s | Rp%-12s | Rp%-12s | Rp%-12s | %-10s |\n",
                    no++, p.getNip(), p.getNama(), p.getAlamat(), p.getGol(),
                    p.getDtg().toString(), p.getPlg().toString(), p.getSelisih().toString(), strLembur,
                    FormatUtil.formatRibuan(p.getHarian()), FormatUtil.formatRibuan(p.getLembur()),
                    FormatUtil.formatRibuan(p.getGatot()), p.getStatusString()));

            curr = curr.next;
        }

        sb.append(garis);
        sb.append("Total pegawai: ").append(this.jumlahPegawai);
        return sb.toString();
    }
}
