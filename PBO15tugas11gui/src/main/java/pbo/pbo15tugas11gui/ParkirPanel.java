/*
Nama Program : ParkirPanel.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Panel GUI tab Parkir untuk input data kendaraan parkir (Mobil, Motor, Truk) dengan pemilik umum atau pegawai (dicari berdasarkan NIP), lalu menampilkan laporan dan harga parkir.
*/
package pbo.pbo15tugas11gui;

import javax.swing.JOptionPane;
import java.awt.Font;
/**
 *
 * @author radit
 */
public class ParkirPanel extends javax.swing.JPanel {

    /**
     * Creates new form ParkirPanel
     */
    private final ArrayOfParkirKendaraan dataParkir = new ArrayOfParkirKendaraan(100);
    private ArrayOfPegawai dataPegawai;
    
    public ParkirPanel() {
        initComponents();
        AreaOut.setFont(new Font(Font.MONOSPACED, Font.PLAIN, AreaOut.getFont().getSize()));
        updateFiturLabel();
    }

    public void setDataPegawai(ArrayOfPegawai dataPegawai) {
        this.dataPegawai = dataPegawai;
    }

    private void updateFiturLabel() {
        String jenis = String.valueOf(PilihJenis.getSelectedItem());
        switch (jenis) {
            case "Mobil":
                LblFitur.setText("Jumlah pintu:");
                break;
            case "Motor":
                LblFitur.setText("Kapasitas cc:");
                break;
            case "Truk":
                LblFitur.setText("Total beban (kg):");
                break;
        }
        if (jDialog1.isVisible()) {
            jDialog1.pack();
        }
        FldFitur.setText("");
    }

    private void openAddDialog() {
        if (dataParkir.getJumlahParkir() >= dataParkir.getKapasitas()) {
            JOptionPane.showMessageDialog(this, "Kapasitas penyimpanan parkir sudah penuh!", "Penuh", JOptionPane.WARNING_MESSAGE);
            return;
        }

        PilihJenis.setSelectedIndex(0);
        updateFiturLabel();
        FldNopol.setText("");
        FldFitur.setText("");
        buttonGroup1.clearSelection();
        FldNip.setText("");
        FldNip.setEditable(false);
        FldNama.setText("");
        FldNama.setEditable(false);
        FldAlamat.setText("");
        FldAlamat.setEditable(false);
        FldInHr.setText("");
        FldInMn.setText("");
        FldInSc.setText("");
        FldOutHr.setText("");
        FldOutMn.setText("");
        FldOutSc.setText("");
        jComboBox1.setSelectedIndex(0);

        jDialog1.pack();
        jDialog1.setLocationRelativeTo(this);
        jDialog1.setVisible(true);
    }

    private void tambahKendaraan() {
        try {
            if (!BtnUmum.isSelected() && !BtnPegawai.isSelected()) {
                throw new IllegalArgumentException("Pilih status pemilik (Umum atau Pegawai) terlebih dahulu!");
            }

            String jenis = String.valueOf(PilihJenis.getSelectedItem());
            String method = String.valueOf(jComboBox1.getSelectedItem());
            String noPolisi = FldNopol.getText().trim();
            if (noPolisi.isEmpty()) {
                throw new IllegalArgumentException("Nomor polisi tidak boleh kosong!");
            }

            int detail;
            switch (jenis) {
                case "Mobil":
                    detail = FormatUtil.parseRange(FldFitur.getText(), "Jumlah Pintu", 2, 6);
                    break;
                case "Motor":
                    detail = FormatUtil.parseRange(FldFitur.getText(), "Kapasitas Mesin (cc)", 50, 2500);
                    break;
                case "Truk":
                    detail = FormatUtil.parseRange(FldFitur.getText(), "Total Beban (kg)", 1, 100000);
                    break;
                default:
                    throw new IllegalArgumentException("Jenis kendaraan tidak valid!");
            }

            int inHr = FormatUtil.parseRange(FldInHr.getText(), "Jam Masuk", 0, 23);
            int inMn = FormatUtil.parseRange(FldInMn.getText(), "Menit Masuk", 0, 59);
            int inSc = FormatUtil.parseRange(FldInSc.getText(), "Detik Masuk", 0, 59);

            int outHr = FormatUtil.parseRange(FldOutHr.getText(), "Jam Keluar", 0, 23);
            int outMn = FormatUtil.parseRange(FldOutMn.getText(), "Menit Keluar", 0, 59);
            int outSc = FormatUtil.parseRange(FldOutSc.getText(), "Detik Keluar", 0, 59);

            Person person = null;
            String namaUmum = null;
            String alamatUmum = null;

            if (BtnPegawai.isSelected()) {
                String nip = FldNip.getText().trim();
                if (nip.isEmpty()) {
                    throw new IllegalArgumentException("NIP pegawai tidak boleh kosong!");
                }
                if (dataPegawai != null) {
                    person = dataPegawai.cariPegawai(nip);
                }
                if (person != null) {
                    JOptionPane.showMessageDialog(jDialog1, "Pegawai ditemukan: " + person.getNama(), "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(jDialog1, "NIP tidak ditemukan! Silakan isi Nama & Alamat pemilik pada kolom Umum.", "Info", JOptionPane.WARNING_MESSAGE);
                    BtnUmum.setSelected(true);
                    FldNip.setText("");
                    FldNip.setEditable(false);
                    FldNama.setEditable(true);
                    FldAlamat.setEditable(true);
                    return;
                }
            } else {
                namaUmum = FldNama.getText().trim();
                alamatUmum = FldAlamat.getText().trim();
                if (namaUmum.isEmpty() || alamatUmum.isEmpty()) {
                    throw new IllegalArgumentException("Nama pemilik dan alamat pemilik tidak boleh kosong!");
                }
            }

            Kendaraan kendaraan = null;
            Waktu dtg;
            Waktu plg;
            ParkirKendaraan parkir = null;

            switch (method) {
                case "Constructor":
                    switch (jenis) {
                        case "Mobil":
                            kendaraan = new Mobil(noPolisi, detail);
                            break;
                        case "Motor":
                            kendaraan = new Motor(noPolisi, detail);
                            break;
                        case "Truk":
                            kendaraan = new Truk(noPolisi, detail);
                            break;
                    }
                    if (person == null) {
                        person = new Person(namaUmum, alamatUmum);
                    }
                    dtg = new Waktu(inHr, inMn, inSc);
                    plg = new Waktu(outHr, outMn, outSc);
                    parkir = new ParkirKendaraan(dtg, plg, kendaraan, person);
                    break;

                case "Set Attribute":
                    switch (jenis) {
                        case "Mobil":
                            Mobil m = new Mobil();
                            m.setNoPolisi(noPolisi);
                            m.setJumlahPintu(detail);
                            kendaraan = m;
                            break;
                        case "Motor":
                            Motor mt = new Motor();
                            mt.setNoPolisi(noPolisi);
                            mt.setCc(detail);
                            kendaraan = mt;
                            break;
                        case "Truk":
                            Truk t = new Truk();
                            t.setNoPolisi(noPolisi);
                            t.setTotalBeban(detail);
                            kendaraan = t;
                            break;
                    }
                    if (person == null) {
                        person = new Person();
                        person.setNama(namaUmum);
                        person.setAlamat(alamatUmum);
                    }
                    dtg = new Waktu();
                    dtg.setJam(inHr);
                    dtg.setMenit(inMn);
                    dtg.setDetik(inSc);

                    plg = new Waktu();
                    plg.setJam(outHr);
                    plg.setMenit(outMn);
                    plg.setDetik(outSc);

                    parkir = new ParkirKendaraan();
                    parkir.setKendaraan(kendaraan);
                    parkir.setPerson(person);
                    parkir.setDtg(dtg);
                    parkir.setPlg(plg);
                    break;

                case "Set Class":
                    switch (jenis) {
                        case "Mobil":
                            kendaraan = new Mobil(noPolisi, detail);
                            break;
                        case "Motor":
                            kendaraan = new Motor(noPolisi, detail);
                            break;
                        case "Truk":
                            kendaraan = new Truk(noPolisi, detail);
                            break;
                    }
                    if (person == null) {
                        person = new Person(namaUmum, alamatUmum);
                    }
                    dtg = new Waktu();
                    dtg.setWaktu(inHr, inMn, inSc);

                    plg = new Waktu();
                    plg.setWaktu(outHr, outMn, outSc);

                    parkir = new ParkirKendaraan();
                    parkir.setParkirKendaraan(dtg, plg, kendaraan, person);
                    break;
            }

            if (parkir != null && dataParkir.tambahParkir(parkir)) {
                AreaOut.setText(dataParkir.getLaporanString());
                jDialog1.dispose();
            } else {
                JOptionPane.showMessageDialog(jDialog1, "Kapasitas penyimpanan parkir sudah penuh!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(jDialog1, ex.getMessage(), "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDialog1 = new javax.swing.JDialog();
        LblJenis = new javax.swing.JLabel();
        PilihJenis = new javax.swing.JComboBox<>();
        LblNopol = new javax.swing.JLabel();
        FldNopol = new javax.swing.JTextField();
        LblFitur = new javax.swing.JLabel();
        BtnUmum = new javax.swing.JRadioButton();
        BtnPegawai = new javax.swing.JRadioButton();
        FldFitur = new javax.swing.JTextField();
        LblNip = new javax.swing.JLabel();
        FldNip = new javax.swing.JTextField();
        LblDtg = new javax.swing.JLabel();
        LblInHr = new javax.swing.JLabel();
        LblInMn = new javax.swing.JLabel();
        LblInSc = new javax.swing.JLabel();
        FldInHr = new javax.swing.JTextField();
        FldInMn = new javax.swing.JTextField();
        FldInSc = new javax.swing.JTextField();
        LblPlg = new javax.swing.JLabel();
        LblOutHr = new javax.swing.JLabel();
        LblOutMn = new javax.swing.JLabel();
        LblOutSc = new javax.swing.JLabel();
        FldOutHr = new javax.swing.JTextField();
        FldOutMn = new javax.swing.JTextField();
        FldOutSc = new javax.swing.JTextField();
        BtnAdd2 = new javax.swing.JButton();
        BtnCancel = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        LblNama = new javax.swing.JLabel();
        FldNama = new javax.swing.JTextField();
        FldAlamat = new javax.swing.JTextField();
        LblAlamat = new javax.swing.JLabel();
        buttonGroup1 = new javax.swing.ButtonGroup();
        jScrollPane1 = new javax.swing.JScrollPane();
        AreaOut = new javax.swing.JTextArea();
        BtnAdd1 = new javax.swing.JButton();

        jDialog1.setTitle("Add Kendaraan");
        jDialog1.setModal(true);

        LblJenis.setText("Jenis:");

        PilihJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mobil", "Motor", "Truk" }));
        PilihJenis.addActionListener(this::PilihJenisActionPerformed);

        LblNopol.setText("NoPol:");

        LblFitur.setText("Fitur:");

        buttonGroup1.add(BtnUmum);
        BtnUmum.setText("Umum");
        BtnUmum.addActionListener(this::BtnUmumActionPerformed);

        buttonGroup1.add(BtnPegawai);
        BtnPegawai.setText("Pegawai");
        BtnPegawai.addActionListener(this::BtnPegawaiActionPerformed);

        LblNip.setText("NIP:");

        FldNip.setEditable(false);

        LblDtg.setText("Waktu Datang");

        LblInHr.setText("Jam:");

        LblInMn.setText("Menit:");

        LblInSc.setText("Detik:");

        LblPlg.setText("Waktu Pulang");

        LblOutHr.setText("Jam:");

        LblOutMn.setText("Menit:");

        LblOutSc.setText("Detik:");

        BtnAdd2.setText("Add");
        BtnAdd2.addActionListener(this::BtnAdd2ActionPerformed);

        BtnCancel.setText("Cancel");
        BtnCancel.addActionListener(this::BtnCancelActionPerformed);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Constructor", "Set Attribute", "Set Class" }));

        LblNama.setText("Nama Pemilik:");

        FldNama.setEditable(false);

        FldAlamat.setEditable(false);

        LblAlamat.setText("Alamat Pemilik:");

        javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
        jDialog1.getContentPane().setLayout(jDialog1Layout);
        jDialog1Layout.setHorizontalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jDialog1Layout.createSequentialGroup()
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jDialog1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jDialog1Layout.createSequentialGroup()
                                    .addGap(24, 24, 24)
                                    .addComponent(LblDtg))
                                .addGroup(jDialog1Layout.createSequentialGroup()
                                    .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(LblInMn)
                                        .addComponent(LblInHr)
                                        .addComponent(LblInSc))
                                    .addGap(18, 18, 18)
                                    .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(FldInSc, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(FldInHr, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(FldInMn, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jDialog1Layout.createSequentialGroup()
                                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jDialog1Layout.createSequentialGroup()
                                        .addComponent(LblJenis)
                                        .addGap(18, 18, 18)
                                        .addComponent(PilihJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jDialog1Layout.createSequentialGroup()
                                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(LblNopol)
                                            .addComponent(LblFitur))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(FldFitur, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(FldNopol, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(26, 26, 26)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jDialog1Layout.createSequentialGroup()
                                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jDialog1Layout.createSequentialGroup()
                                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(LblOutHr)
                                            .addComponent(LblOutMn)
                                            .addComponent(LblOutSc))
                                        .addGap(18, 18, 18)
                                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(FldOutHr, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(FldOutMn, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(FldOutSc, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jDialog1Layout.createSequentialGroup()
                                        .addGap(12, 12, 12)
                                        .addComponent(LblPlg)))
                                .addGap(24, 24, 24))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jDialog1Layout.createSequentialGroup()
                                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BtnPegawai)
                                    .addComponent(BtnUmum))
                                .addGap(12, 12, 12)
                                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jDialog1Layout.createSequentialGroup()
                                        .addComponent(LblAlamat)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(FldAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(jDialog1Layout.createSequentialGroup()
                                            .addComponent(LblNip)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(FldNip, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jDialog1Layout.createSequentialGroup()
                                            .addComponent(LblNama)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(FldNama, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                    .addGroup(jDialog1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(BtnCancel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BtnAdd2)))
                .addGap(12, 12, 12))
        );

        jDialog1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {LblInHr, LblInMn, LblInSc});

        jDialog1Layout.setVerticalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialog1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jDialog1Layout.createSequentialGroup()
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblJenis)
                            .addComponent(PilihJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblNopol)
                            .addComponent(FldNopol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblFitur)
                            .addComponent(FldFitur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jDialog1Layout.createSequentialGroup()
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jDialog1Layout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(BtnUmum)
                                    .addComponent(LblNama)
                                    .addComponent(FldNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(LblNip)
                                .addComponent(FldNip, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(BtnPegawai)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblAlamat)
                            .addComponent(FldAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jDialog1Layout.createSequentialGroup()
                            .addComponent(LblDtg)
                            .addGap(122, 122, 122))
                        .addGroup(jDialog1Layout.createSequentialGroup()
                            .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(FldInHr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(LblInHr))
                            .addGap(18, 18, 18)
                            .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(LblInMn)
                                .addComponent(FldInMn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(18, 18, 18)
                            .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(LblInSc)
                                .addComponent(FldInSc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jDialog1Layout.createSequentialGroup()
                        .addComponent(LblPlg)
                        .addGap(20, 20, 20)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(FldOutHr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblOutHr))
                        .addGap(18, 18, 18)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblOutMn)
                            .addComponent(FldOutMn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblOutSc)
                            .addComponent(FldOutSc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnCancel)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnAdd2))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        AreaOut.setEditable(false);
        AreaOut.setColumns(20);
        AreaOut.setRows(5);
        jScrollPane1.setViewportView(AreaOut);

        BtnAdd1.setText("Add Kendaraan");
        BtnAdd1.addActionListener(this::BtnAdd1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BtnAdd1)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 255, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnAdd1)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BtnUmumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnUmumActionPerformed
        FldNip.setText("");
        FldNip.setEditable(false);
        FldNama.setEditable(true);
        FldAlamat.setEditable(true);
    }//GEN-LAST:event_BtnUmumActionPerformed

    private void BtnPegawaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPegawaiActionPerformed
        FldNip.setEditable(true);
        FldNama.setText("");
        FldNama.setEditable(false);
        FldAlamat.setText("");
        FldAlamat.setEditable(false);
    }//GEN-LAST:event_BtnPegawaiActionPerformed

    private void BtnAdd2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAdd2ActionPerformed
        try {
            if (!BtnUmum.isSelected() && !BtnPegawai.isSelected()) {
                throw new IllegalArgumentException("Pilih status pemilik (Umum atau Pegawai) terlebih dahulu!");
            }

            String jenis = String.valueOf(PilihJenis.getSelectedItem());
            String method = String.valueOf(jComboBox1.getSelectedItem());
            String noPolisi = FldNopol.getText().trim();
            if (noPolisi.isEmpty()) {
                throw new IllegalArgumentException("Nomor polisi tidak boleh kosong!");
            }

            int detail;
            switch (jenis) {
                case "Mobil":
                    detail = FormatUtil.parseRange(FldFitur.getText(), "Jumlah Pintu", 2, 6);
                    break;
                case "Motor":
                    detail = FormatUtil.parseRange(FldFitur.getText(), "Kapasitas Mesin (cc)", 50, 2500);
                    break;
                case "Truk":
                    detail = FormatUtil.parseRange(FldFitur.getText(), "Total Beban (kg)", 1, 100000);
                    break;
                default:
                    throw new IllegalArgumentException("Jenis kendaraan tidak valid!");
            }

            int inHr = FormatUtil.parseRange(FldInHr.getText(), "Jam Masuk", 0, 23);
            int inMn = FormatUtil.parseRange(FldInMn.getText(), "Menit Masuk", 0, 59);
            int inSc = FormatUtil.parseRange(FldInSc.getText(), "Detik Masuk", 0, 59);

            int outHr = FormatUtil.parseRange(FldOutHr.getText(), "Jam Keluar", 0, 23);
            int outMn = FormatUtil.parseRange(FldOutMn.getText(), "Menit Keluar", 0, 59);
            int outSc = FormatUtil.parseRange(FldOutSc.getText(), "Detik Keluar", 0, 59);

            Person person = null;
            String namaUmum = null;
            String alamatUmum = null;

            if (BtnPegawai.isSelected()) {
                String nip = FldNip.getText().trim();
                if (nip.isEmpty()) {
                    throw new IllegalArgumentException("NIP pegawai tidak boleh kosong!");
                }
                if (dataPegawai != null) {
                    person = dataPegawai.cariPegawai(nip);
                }
                if (person != null) {
                    JOptionPane.showMessageDialog(jDialog1, "Pegawai ditemukan: " + person.getNama(), "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(jDialog1, "NIP tidak ditemukan! Silakan isi Nama & Alamat pemilik pada kolom Umum.", "Info", JOptionPane.WARNING_MESSAGE);
                    BtnUmum.setSelected(true);
                    FldNip.setText("");
                    FldNip.setEditable(false);
                    FldNama.setEditable(true);
                    FldAlamat.setEditable(true);
                    return;
                }
            } else {
                namaUmum = FldNama.getText().trim();
                alamatUmum = FldAlamat.getText().trim();
                if (namaUmum.isEmpty() || alamatUmum.isEmpty()) {
                    throw new IllegalArgumentException("Nama pemilik dan alamat pemilik tidak boleh kosong!");
                }
            }

            Kendaraan kendaraan = null;
            Waktu dtg;
            Waktu plg;
            ParkirKendaraan parkir = null;

            switch (method) {
                case "Constructor":
                    switch (jenis) {
                        case "Mobil":
                            kendaraan = new Mobil(noPolisi, detail);
                            break;
                        case "Motor":
                            kendaraan = new Motor(noPolisi, detail);
                            break;
                        case "Truk":
                            kendaraan = new Truk(noPolisi, detail);
                            break;
                    }
                    if (person == null) {
                        person = new Person(namaUmum, alamatUmum);
                    }
                    dtg = new Waktu(inHr, inMn, inSc);
                    plg = new Waktu(outHr, outMn, outSc);
                    parkir = new ParkirKendaraan(dtg, plg, kendaraan, person);
                    break;

                case "Set Attribute":
                    switch (jenis) {
                        case "Mobil":
                            Mobil m = new Mobil();
                            m.setNoPolisi(noPolisi);
                            m.setJumlahPintu(detail);
                            kendaraan = m;
                            break;
                        case "Motor":
                            Motor mt = new Motor();
                            mt.setNoPolisi(noPolisi);
                            mt.setCc(detail);
                            kendaraan = mt;
                            break;
                        case "Truk":
                            Truk t = new Truk();
                            t.setNoPolisi(noPolisi);
                            t.setTotalBeban(detail);
                            kendaraan = t;
                            break;
                    }
                    if (person == null) {
                        person = new Person();
                        person.setNama(namaUmum);
                        person.setAlamat(alamatUmum);
                    }
                    dtg = new Waktu();
                    dtg.setJam(inHr);
                    dtg.setMenit(inMn);
                    dtg.setDetik(inSc);

                    plg = new Waktu();
                    plg.setJam(outHr);
                    plg.setMenit(outMn);
                    plg.setDetik(outSc);

                    parkir = new ParkirKendaraan();
                    parkir.setKendaraan(kendaraan);
                    parkir.setPerson(person);
                    parkir.setDtg(dtg);
                    parkir.setPlg(plg);
                    break;

                case "Set Class":
                    switch (jenis) {
                        case "Mobil":
                            kendaraan = new Mobil(noPolisi, detail);
                            break;
                        case "Motor":
                            kendaraan = new Motor(noPolisi, detail);
                            break;
                        case "Truk":
                            kendaraan = new Truk(noPolisi, detail);
                            break;
                    }
                    if (person == null) {
                        person = new Person(namaUmum, alamatUmum);
                    }
                    dtg = new Waktu();
                    dtg.setWaktu(inHr, inMn, inSc);

                    plg = new Waktu();
                    plg.setWaktu(outHr, outMn, outSc);

                    parkir = new ParkirKendaraan();
                    parkir.setParkirKendaraan(dtg, plg, kendaraan, person);
                    break;
            }

            if (parkir != null && dataParkir.tambahParkir(parkir)) {
                AreaOut.setText(dataParkir.getLaporanString());
                jDialog1.dispose();
            } else {
                JOptionPane.showMessageDialog(jDialog1, "Kapasitas penyimpanan parkir sudah penuh!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(jDialog1, ex.getMessage(), "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_BtnAdd2ActionPerformed

    private void BtnAdd1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAdd1ActionPerformed
        if (dataParkir.getJumlahParkir() >= dataParkir.getKapasitas()) {
            JOptionPane.showMessageDialog(this, "Kapasitas penyimpanan parkir sudah penuh!", "Penuh", JOptionPane.WARNING_MESSAGE);
            return;
        }

        PilihJenis.setSelectedIndex(0);
        updateFiturLabel();
        FldNopol.setText("");
        buttonGroup1.clearSelection();
        FldNip.setText("");
        FldNip.setEditable(false);
        FldNama.setText("");
        FldNama.setEditable(false);
        FldAlamat.setText("");
        FldAlamat.setEditable(false);
        FldInHr.setText("");
        FldInMn.setText("");
        FldInSc.setText("");
        FldOutHr.setText("");
        FldOutMn.setText("");
        FldOutSc.setText("");
        jComboBox1.setSelectedIndex(0);

        jDialog1.pack();
        jDialog1.setLocationRelativeTo(this);
        jDialog1.setVisible(true);
    }//GEN-LAST:event_BtnAdd1ActionPerformed

    private void BtnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCancelActionPerformed
        jDialog1.dispose();
    }//GEN-LAST:event_BtnCancelActionPerformed

    private void PilihJenisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PilihJenisActionPerformed
        updateFiturLabel();
    }//GEN-LAST:event_PilihJenisActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea AreaOut;
    private javax.swing.JButton BtnAdd1;
    private javax.swing.JButton BtnAdd2;
    private javax.swing.JButton BtnCancel;
    private javax.swing.JRadioButton BtnPegawai;
    private javax.swing.JRadioButton BtnUmum;
    private javax.swing.JTextField FldAlamat;
    private javax.swing.JTextField FldFitur;
    private javax.swing.JTextField FldInHr;
    private javax.swing.JTextField FldInMn;
    private javax.swing.JTextField FldInSc;
    private javax.swing.JTextField FldNama;
    private javax.swing.JTextField FldNip;
    private javax.swing.JTextField FldNopol;
    private javax.swing.JTextField FldOutHr;
    private javax.swing.JTextField FldOutMn;
    private javax.swing.JTextField FldOutSc;
    private javax.swing.JLabel LblAlamat;
    private javax.swing.JLabel LblDtg;
    private javax.swing.JLabel LblFitur;
    private javax.swing.JLabel LblInHr;
    private javax.swing.JLabel LblInMn;
    private javax.swing.JLabel LblInSc;
    private javax.swing.JLabel LblJenis;
    private javax.swing.JLabel LblNama;
    private javax.swing.JLabel LblNip;
    private javax.swing.JLabel LblNopol;
    private javax.swing.JLabel LblOutHr;
    private javax.swing.JLabel LblOutMn;
    private javax.swing.JLabel LblOutSc;
    private javax.swing.JLabel LblPlg;
    private javax.swing.JComboBox<String> PilihJenis;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JDialog jDialog1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
