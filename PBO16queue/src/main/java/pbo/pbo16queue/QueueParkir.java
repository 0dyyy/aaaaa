/*
Nama Program : QueueParkir.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class struktur data Queue (antrian FIFO) berbasis linked list untuk menyimpan objek ParkirKendaraan dengan operasi enqueue, dequeue, peek, dan pembuatan laporan daftar parkir.
*/
package pbo.pbo16queue;

/**
 *
 * @author radit
 */
public class QueueParkir {
    private static class Node {
        ParkirKendaraan data;
        Node next;

        Node(ParkirKendaraan data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int jumlahParkir;

    public QueueParkir() {
        this.front = null;
        this.rear = null;
        this.jumlahParkir = 0;
    }

    public boolean isEmpty() {
        return this.front == null;
    }

    public int getJumlahParkir() {
        return this.jumlahParkir;
    }

    public void setJumlahParkir(int jumlahParkir) {
        this.jumlahParkir = jumlahParkir;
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

    public void enqueue(ParkirKendaraan parkir) {
        Node newNode = new Node(parkir);
        if (isEmpty()) {
            this.front = newNode;
            this.rear = newNode;
        } else {
            this.rear.next = newNode;
            this.rear = newNode;
        }
        this.jumlahParkir++;
    }

    public ParkirKendaraan dequeue() {
        if (isEmpty()) {
            return null;
        }
        ParkirKendaraan data = this.front.data;
        this.front = this.front.next;
        if (this.front == null) {
            this.rear = null;
        }
        this.jumlahParkir--;
        return data;
    }

    public ParkirKendaraan peek() {
        return isEmpty() ? null : this.front.data;
    }

    public String getLaporanString() {
        if (isEmpty()) {
            return "Belum ada data parkir yang diinput.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== DAFTAR PARKIR KENDARAAN ===\n");
        sb.append(ParkirKendaraan.getHeaderTabel());

        int no = 1;
        Node curr = this.front;
        while (curr != null) {
            sb.append(curr.data.getRowString(no++));
            curr = curr.next;
        }

        sb.append(ParkirKendaraan.getGarisTabel());
        sb.append("Total kendaraan: ").append(this.jumlahParkir);
        return sb.toString();
    }
}
