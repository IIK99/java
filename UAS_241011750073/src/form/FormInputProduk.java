package form;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import koneksi.Koneksi;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author IIK
 */
public class FormInputProduk extends javax.swing.JFrame {

    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * Creates new form FormInputProduk
     */
    public FormInputProduk() {
        initComponents();
        setLocationRelativeTo(null);
        dcTglMasuk.setDate(new Date());
        loadData("");
    }

    private void loadData(String keyword) {
        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Kode Produk", "Nama Produk", "Kondisi", "Harga", "Tgl. Masuk", "Kategori", "Status", "Deskripsi"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            tblProduk.setModel(model);
            return;
        }

        String sql;
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        if (hasKeyword) {
            sql = "SELECT kode_produk, nama_produk, kondisi, harga, tgl_masuk, kategori, status, deskripsi "
                    + "FROM tb_produk WHERE kode_produk LIKE ? OR nama_produk LIKE ? OR kategori LIKE ? OR status LIKE ? "
                    + "ORDER BY kode_produk ASC";
        } else {
            sql = "SELECT kode_produk, nama_produk, kondisi, harga, tgl_masuk, kategori, status, deskripsi "
                    + "FROM tb_produk ORDER BY kode_produk ASC";
        }

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            if (hasKeyword) {
                String pattern = "%" + keyword.trim() + "%";
                pst.setString(1, pattern);
                pst.setString(2, pattern);
                pst.setString(3, pattern);
                pst.setString(4, pattern);
            }
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("kode_produk"),
                        rs.getString("nama_produk"),
                        rs.getString("kondisi"),
                        rs.getInt("harga"),
                        rs.getString("tgl_masuk"),
                        rs.getString("kategori"),
                        rs.getString("status"),
                        rs.getString("deskripsi")
                    });
                }
            }
            tblProduk.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat data produk: " + e.getMessage(),
                    "Error Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtKodeProduk.setText("");
        txtKodeProduk.setEditable(true);
        txtNamaProduk.setText("");
        bgKondisi.clearSelection();
        txtHarga.setText("");
        dcTglMasuk.setDate(new Date());
        cmbKategori.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        txtDeskripsi.setText("");
        tblProduk.clearSelection();
        txtKodeProduk.requestFocus();
    }

    private String getSelectedKondisi() {
        if (rbBaru.isSelected()) {
            return "Baru";
        } else if (rbBekas.isSelected()) {
            return "Bekas";
        }
        return "";
    }

    private boolean validasiInput() {
        if (txtKodeProduk.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kode Produk wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            txtKodeProduk.requestFocus();
            return false;
        }
        if (txtNamaProduk.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Produk wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            txtNamaProduk.requestFocus();
            return false;
        }
        if (getSelectedKondisi().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kondisi produk wajib dipilih!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        String hargaText = txtHarga.getText().trim();
        if (hargaText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Harga wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            txtHarga.requestFocus();
            return false;
        }
        try {
            int harga = Integer.parseInt(hargaText);
            if (harga < 0) {
                JOptionPane.showMessageDialog(this, "Harga tidak boleh bernilai negatif!", "Validasi", JOptionPane.WARNING_MESSAGE);
                txtHarga.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka bulat!", "Validasi", JOptionPane.WARNING_MESSAGE);
            txtHarga.requestFocus();
            return false;
        }
        if (dcTglMasuk.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Tanggal Masuk wajib dipilih!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (txtDeskripsi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Deskripsi produk wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            txtDeskripsi.requestFocus();
            return false;
        }
        return true;
    }

    private void simpanData() {
        if (!txtKodeProduk.isEditable()) {
            JOptionPane.showMessageDialog(this,
                    "Sedang dalam mode edit data. Klik Reset terlebih dahulu untuk menambah produk baru.",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (!validasiInput()) {
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin menyimpan data produk ini?",
                "Konfirmasi Simpan",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }

        String sql = "INSERT INTO tb_produk (kode_produk, nama_produk, kondisi, harga, tgl_masuk, kategori, status, deskripsi) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, txtKodeProduk.getText().trim());
            pst.setString(2, txtNamaProduk.getText().trim());
            pst.setString(3, getSelectedKondisi());
            pst.setInt(4, Integer.parseInt(txtHarga.getText().trim()));
            pst.setString(5, sdf.format(dcTglMasuk.getDate()));
            pst.setString(6, cmbKategori.getSelectedItem().toString());
            pst.setString(7, cmbStatus.getSelectedItem().toString());
            pst.setString(8, txtDeskripsi.getText().trim());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data produk berhasil disimpan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadData(txtSearch.getText());
            resetForm();
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                JOptionPane.showMessageDialog(this,
                        "Kode Produk sudah terdaftar! Gunakan kode yang berbeda.",
                        "Duplikasi Kode",
                        JOptionPane.WARNING_MESSAGE);
                txtKodeProduk.requestFocus();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Gagal menyimpan data: " + e.getMessage(),
                        "Error Database",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void ubahData() {
        if (txtKodeProduk.isEditable() || txtKodeProduk.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Pilih baris produk pada tabel terlebih dahulu untuk diubah!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validasiInput()) {
            return;
        }

        String kode = txtKodeProduk.getText().trim();
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin mengubah data produk \"" + kode + "\"?",
                "Konfirmasi Ubah",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }

        String sql = "UPDATE tb_produk SET nama_produk = ?, kondisi = ?, harga = ?, tgl_masuk = ?, "
                + "kategori = ?, status = ?, deskripsi = ? WHERE kode_produk = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, txtNamaProduk.getText().trim());
            pst.setString(2, getSelectedKondisi());
            pst.setInt(3, Integer.parseInt(txtHarga.getText().trim()));
            pst.setString(4, sdf.format(dcTglMasuk.getDate()));
            pst.setString(5, cmbKategori.getSelectedItem().toString());
            pst.setString(6, cmbStatus.getSelectedItem().toString());
            pst.setString(7, txtDeskripsi.getText().trim());
            pst.setString(8, kode);
            int affected = pst.executeUpdate();
            if (affected > 0) {
                JOptionPane.showMessageDialog(this, "Data produk berhasil diubah!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                loadData(txtSearch.getText());
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Data produk tidak ditemukan.", "Informasi", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal mengubah data: " + e.getMessage(),
                    "Error Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusData() {
        if (txtKodeProduk.isEditable() || txtKodeProduk.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Pilih baris produk pada tabel terlebih dahulu untuk dihapus!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String kode = txtKodeProduk.getText().trim();
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin menghapus data produk \"" + kode + "\"?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }

        String sql = "DELETE FROM tb_produk WHERE kode_produk = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, kode);
            int affected = pst.executeUpdate();
            if (affected > 0) {
                JOptionPane.showMessageDialog(this, "Data produk berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                loadData(txtSearch.getText());
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Data produk tidak ditemukan.", "Informasi", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menghapus data: " + e.getMessage(),
                    "Error Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cetakLaporan() {
        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }
        try {
            InputStream reportStream = getClass().getResourceAsStream("/report/LaporanProduk.jrxml");
            if (reportStream == null) {
                JOptionPane.showMessageDialog(this,
                        "File template laporan (/report/LaporanProduk.jrxml) tidak ditemukan!",
                        "Error Report",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, conn);
            JasperViewer.viewReport(jasperPrint, false);
        } catch (JRException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menampilkan laporan JasperReports:\n" + e.getMessage()
                    + "\n\nPastikan seluruh library JasperReports beserta dependensinya sudah terpasang.",
                    "Error Report",
                    JOptionPane.ERROR_MESSAGE);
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

        bgKondisi = new javax.swing.ButtonGroup();
        panelUtama = new javax.swing.JPanel();
        panelInput = new javax.swing.JPanel();
        lblKode = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        lblKondisi = new javax.swing.JLabel();
        lblHarga = new javax.swing.JLabel();
        lblTglMasuk = new javax.swing.JLabel();
        lblKategori = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        lblDeskripsi = new javax.swing.JLabel();
        txtKodeProduk = new javax.swing.JTextField();
        txtNamaProduk = new javax.swing.JTextField();
        rbBaru = new javax.swing.JRadioButton();
        rbBekas = new javax.swing.JRadioButton();
        txtHarga = new javax.swing.JTextField();
        dcTglMasuk = new com.toedter.calendar.JDateChooser();
        cmbKategori = new javax.swing.JComboBox<>();
        cmbStatus = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDeskripsi = new javax.swing.JTextArea();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblProduk = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Form Input Data");

        panelUtama.setBackground(new java.awt.Color(245, 247, 250));

        panelInput.setBackground(new java.awt.Color(255, 255, 255));
        panelInput.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Form Input Data Produk & Katalog Toko", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(30, 58, 95))); // NOI18N

        lblKode.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblKode.setText("Kode Produk");

        lblNama.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblNama.setText("Nama Produk");

        lblKondisi.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblKondisi.setText("Kondisi");

        lblHarga.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblHarga.setText("Harga (Rp)");

        lblTglMasuk.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblTglMasuk.setText("Tgl. Masuk");

        lblKategori.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblKategori.setText("Kategori");

        lblStatus.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblStatus.setText("Status");

        lblDeskripsi.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblDeskripsi.setText("Deskripsi");

        txtKodeProduk.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N

        txtNamaProduk.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N

        rbBaru.setBackground(new java.awt.Color(255, 255, 255));
        bgKondisi.add(rbBaru);
        rbBaru.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        rbBaru.setText("Baru");

        rbBekas.setBackground(new java.awt.Color(255, 255, 255));
        bgKondisi.add(rbBekas);
        rbBekas.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        rbBekas.setText("Bekas");

        txtHarga.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N

        dcTglMasuk.setDateFormatString("yyyy-MM-dd");
        dcTglMasuk.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N

        cmbKategori.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Elektronik", "Pakaian", "ATK", "Makanan & Minuman", "Perlengkapan Rumah", "Lainnya" }));

        cmbStatus.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tersedia", "Stok Menipis", "Habis" }));

        txtDeskripsi.setColumns(20);
        txtDeskripsi.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setRows(4);
        txtDeskripsi.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtDeskripsi);

        javax.swing.GroupLayout panelInputLayout = new javax.swing.GroupLayout(panelInput);
        panelInput.setLayout(panelInputLayout);
        panelInputLayout.setHorizontalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInputLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblKode, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNama, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                    .addComponent(lblKondisi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblHarga, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTglMasuk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblKategori, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblDeskripsi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtKodeProduk)
                    .addComponent(txtNamaProduk)
                    .addComponent(txtHarga)
                    .addComponent(dcTglMasuk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbKategori, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelInputLayout.createSequentialGroup()
                        .addComponent(rbBaru)
                        .addGap(18, 18, 18)
                        .addComponent(rbBekas)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 226, Short.MAX_VALUE))
                .addGap(12, 12, 12))
        );
        panelInputLayout.setVerticalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInputLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKode)
                    .addComponent(txtKodeProduk, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNamaProduk, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKondisi)
                    .addComponent(rbBaru)
                    .addComponent(rbBekas))
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHarga)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(lblTglMasuk)
                    .addComponent(dcTglMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKategori)
                    .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStatus)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDeskripsi)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        btnSimpan.setBackground(new java.awt.Color(30, 58, 95));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        txtSearch.setToolTipText("Cari kode, nama, kategori, atau status produk...");
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        btnCari.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        btnCetak.setBackground(new java.awt.Color(46, 125, 50));
        btnCetak.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCetak.setForeground(new java.awt.Color(255, 255, 255));
        btnCetak.setText("Cetak");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        tblProduk.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        tblProduk.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode Produk", "Nama Produk", "Kondisi", "Harga", "Tgl. Masuk", "Kategori", "Status", "Deskripsi"
            }
        ));
        tblProduk.setRowHeight(24);
        tblProduk.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProdukMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblProduk);

        javax.swing.GroupLayout panelUtamaLayout = new javax.swing.GroupLayout(panelUtama);
        panelUtama.setLayout(panelUtamaLayout);
        panelUtamaLayout.setHorizontalGroup(
            panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelUtamaLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(panelInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelUtamaLayout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 195, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2))
                .addGap(14, 14, 14))
        );
        panelUtamaLayout.setVerticalGroup(
            panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelUtamaLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelUtamaLayout.createSequentialGroup()
                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        simpanData();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        ubahData();
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        hapusData();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        loadData(txtSearch.getText());
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        cetakLaporan();
    }//GEN-LAST:event_btnCetakActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        loadData(txtSearch.getText());
    }//GEN-LAST:event_txtSearchKeyReleased

    private void tblProdukMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProdukMouseClicked
        int row = tblProduk.getSelectedRow();
        if (row < 0) {
            return;
        }
        txtKodeProduk.setText(tblProduk.getValueAt(row, 0).toString());
        txtKodeProduk.setEditable(false);
        txtNamaProduk.setText(tblProduk.getValueAt(row, 1).toString());

        String kondisi = tblProduk.getValueAt(row, 2).toString();
        if ("Baru".equalsIgnoreCase(kondisi)) {
            rbBaru.setSelected(true);
        } else {
            rbBekas.setSelected(true);
        }

        txtHarga.setText(tblProduk.getValueAt(row, 3).toString());

        try {
            Date tgl = sdf.parse(tblProduk.getValueAt(row, 4).toString());
            dcTglMasuk.setDate(tgl);
        } catch (ParseException e) {
            dcTglMasuk.setDate(null);
        }

        cmbKategori.setSelectedItem(tblProduk.getValueAt(row, 5).toString());
        cmbStatus.setSelectedItem(tblProduk.getValueAt(row, 6).toString());
        txtDeskripsi.setText(tblProduk.getValueAt(row, 7).toString());
    }//GEN-LAST:event_tblProdukMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormInputProduk.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormInputProduk().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgKondisi;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JComboBox<String> cmbStatus;
    private com.toedter.calendar.JDateChooser dcTglMasuk;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblDeskripsi;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblKategori;
    private javax.swing.JLabel lblKode;
    private javax.swing.JLabel lblKondisi;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTglMasuk;
    private javax.swing.JPanel panelInput;
    private javax.swing.JPanel panelUtama;
    private javax.swing.JRadioButton rbBaru;
    private javax.swing.JRadioButton rbBekas;
    private javax.swing.JTable tblProduk;
    private javax.swing.JTextArea txtDeskripsi;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtKodeProduk;
    private javax.swing.JTextField txtNamaProduk;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
