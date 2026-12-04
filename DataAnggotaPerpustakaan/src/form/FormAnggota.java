package form;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import koneksi.Koneksi;

/**
 * Form Data Entry CRUD, Pencarian, dan Cetak Laporan Data Anggota Perpustakaan (dengan JDateChooser).
 */
public class FormAnggota extends javax.swing.JInternalFrame {

    private DefaultTableModel tableModel;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final SimpleDateFormat SQL_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public FormAnggota() {
        initComponents();
        setupTable();
        loadData("");
        resetForm();
    }

    private void setupTable() {
        String[] columns = {
            "ID Anggota", "Nama Anggota", "Jenis Kelamin", "Tempat Lahir",
            "Tgl Lahir", "No. Telepon", "Email", "Alamat", "Tgl Daftar", "Status"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
        tblAnggota.setModel(tableModel);
        tblAnggota.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        int[] colWidths = {85, 140, 95, 100, 90, 105, 140, 180, 90, 75};
        for (int i = 0; i < colWidths.length; i++) {
            tblAnggota.getColumnModel().getColumn(i).setPreferredWidth(colWidths[i]);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlForm = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtIdAnggota = new javax.swing.JTextField();
        btnAutoId = new javax.swing.JButton();
        lblNama = new javax.swing.JLabel();
        txtNamaAnggota = new javax.swing.JTextField();
        lblJK = new javax.swing.JLabel();
        cmbJenisKelamin = new javax.swing.JComboBox<>();
        lblTempatLahir = new javax.swing.JLabel();
        txtTempatLahir = new javax.swing.JTextField();
        lblTglLahir = new javax.swing.JLabel();
        dcTanggalLahir = new com.toedter.calendar.JDateChooser();
        lblTelp = new javax.swing.JLabel();
        txtNoTelepon = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblAlamat = new javax.swing.JLabel();
        spAlamat = new javax.swing.JScrollPane();
        txtAlamat = new javax.swing.JTextArea();
        lblTglDaftar = new javax.swing.JLabel();
        txtTanggalDaftar = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        pnlTable = new javax.swing.JPanel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        spTable = new javax.swing.JScrollPane();
        tblAnggota = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Data Anggota Perpustakaan");

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Form Data Anggota", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(25, 55, 109))); // NOI18N

        lblId.setText("ID Anggota *");

        txtIdAnggota.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        btnAutoId.setText("Auto");
        btnAutoId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAutoIdActionPerformed(evt);
            }
        });

        lblNama.setText("Nama Lengkap *");

        lblJK.setText("Jenis Kelamin *");

        cmbJenisKelamin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Pilih --", "Laki-laki", "Perempuan" }));

        lblTempatLahir.setText("Tempat Lahir *");

        lblTglLahir.setText("Tanggal Lahir *");

        dcTanggalLahir.setDateFormatString("yyyy-MM-dd");

        lblTelp.setText("No. Telepon *");

        lblEmail.setText("Email");

        lblAlamat.setText("Alamat *");

        txtAlamat.setColumns(20);
        txtAlamat.setLineWrap(true);
        txtAlamat.setRows(3);
        txtAlamat.setWrapStyleWord(true);
        spAlamat.setViewportView(txtAlamat);

        lblTglDaftar.setText("Tgl Daftar (YYYY-MM-DD) *");

        txtTanggalDaftar.setToolTipText("Contoh: 2026-12-04");

        lblStatus.setText("Status Anggota *");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Aktif", "Non-Aktif" }));

        btnSimpan.setBackground(new java.awt.Color(39, 174, 96));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setBackground(new java.awt.Color(243, 156, 18));
        btnUbah.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUbah.setForeground(new java.awt.Color(255, 255, 255));
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(192, 57, 43));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setBackground(new java.awt.Color(127, 140, 141));
        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnReset.setForeground(new java.awt.Color(255, 255, 255));
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlFormLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(pnlFormLayout);
        pnlFormLayout.setHorizontalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlFormLayout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlFormLayout.createSequentialGroup()
                        .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblId)
                            .addComponent(lblNama)
                            .addComponent(lblJK)
                            .addComponent(lblTempatLahir)
                            .addComponent(lblTglLahir)
                            .addComponent(lblTelp)
                            .addComponent(lblEmail)
                            .addComponent(lblAlamat)
                            .addComponent(lblTglDaftar)
                            .addComponent(lblStatus))
                        .addGap(12, 12, 12)
                        .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlFormLayout.createSequentialGroup()
                                .addComponent(txtIdAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAutoId, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(txtNamaAnggota)
                            .addComponent(cmbJenisKelamin, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtTempatLahir)
                            .addComponent(dcTanggalLahir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNoTelepon)
                            .addComponent(txtEmail)
                            .addComponent(spAlamat, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                            .addComponent(txtTanggalDaftar)
                            .addComponent(cmbStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        pnlFormLayout.setVerticalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(txtIdAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAutoId))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNamaAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJK)
                    .addComponent(cmbJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTempatLahir)
                    .addComponent(txtTempatLahir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTglLahir)
                    .addComponent(dcTanggalLahir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelp)
                    .addComponent(txtNoTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEmail)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAlamat)
                    .addComponent(spAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTglDaftar)
                    .addComponent(txtTanggalDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStatus)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pnlTable.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Daftar Anggota Perpustakaan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(25, 55, 109))); // NOI18N

        lblCari.setText("Kata Kunci:");

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });

        btnCari.setBackground(new java.awt.Color(41, 128, 185));
        btnCari.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCari.setForeground(new java.awt.Color(255, 255, 255));
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        btnRefresh.setBackground(new java.awt.Color(52, 73, 94));
        btnRefresh.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRefresh.setForeground(new java.awt.Color(255, 255, 255));
        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        btnCetak.setBackground(new java.awt.Color(142, 68, 173));
        btnCetak.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCetak.setForeground(new java.awt.Color(255, 255, 255));
        btnCetak.setText("Cetak Report");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        tblAnggota.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID Anggota", "Nama Anggota", "Jenis Kelamin", "Tempat Lahir", "Tgl Lahir", "No. Telepon", "Email", "Alamat", "Tgl Daftar", "Status"}
        ));
        tblAnggota.setRowHeight(24);
        tblAnggota.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblAnggota.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAnggotaMouseClicked(evt);
            }
        });
        spTable.setViewportView(tblAnggota);

        javax.swing.GroupLayout pnlTableLayout = new javax.swing.GroupLayout(pnlTable);
        pnlTable.setLayout(pnlTableLayout);
        pnlTableLayout.setHorizontalGroup(
            pnlTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTableLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(pnlTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spTable, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
                    .addGroup(pnlTableLayout.createSequentialGroup()
                        .addComponent(lblCari)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(8, 8, 8))
        );
        pnlTableLayout.setVerticalGroup(
            pnlTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTableLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(pnlTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCari)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(spTable)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlTable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlTable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAutoIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAutoIdActionPerformed
        generateAutoId();
    }//GEN-LAST:event_btnAutoIdActionPerformed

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

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        loadData(txtCari.getText().trim());
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        loadData(txtCari.getText().trim());
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        txtCari.setText("");
        loadData("");
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        MenuUtama.tampilkanLaporanAnggota(this);
    }//GEN-LAST:event_btnCetakActionPerformed

    private void tblAnggotaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAnggotaMouseClicked
        isiFormDariTabel();
    }//GEN-LAST:event_tblAnggotaMouseClicked

    private void generateAutoId() {
        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }
        String sql = "SELECT id_anggota FROM anggota ORDER BY id_anggota DESC LIMIT 1";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                String lastId = rs.getString("id_anggota");
                if (lastId != null && lastId.startsWith("AGT") && lastId.length() > 3) {
                    int num = Integer.parseInt(lastId.substring(3)) + 1;
                    txtIdAnggota.setText(String.format("AGT%03d", num));
                } else {
                    txtIdAnggota.setText("AGT001");
                }
            } else {
                txtIdAnggota.setText("AGT001");
            }
        } catch (Exception e) {
            txtIdAnggota.setText("AGT001");
        }
    }

    private void loadData(String keyword) {
        tableModel.setRowCount(0);
        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }

        String sql = "SELECT * FROM anggota WHERE id_anggota LIKE ? OR nama_anggota LIKE ? "
                + "OR alamat LIKE ? OR status_anggota LIKE ? ORDER BY id_anggota ASC";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            pst.setString(1, kw);
            pst.setString(2, kw);
            pst.setString(3, kw);
            pst.setString(4, kw);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    tableModel.addRow(new Object[]{
                        rs.getString("id_anggota"),
                        rs.getString("nama_anggota"),
                        rs.getString("jenis_kelamin"),
                        rs.getString("tempat_lahir"),
                        rs.getString("tanggal_lahir"),
                        rs.getString("no_telepon"),
                        rs.getString("email"),
                        rs.getString("alamat"),
                        rs.getString("tanggal_daftar"),
                        rs.getString("status_anggota")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat data anggota:\n" + e.getMessage(),
                    "Error Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validasiInput() {
        if (txtIdAnggota.getText().trim().isEmpty()
                || txtNamaAnggota.getText().trim().isEmpty()
                || cmbJenisKelamin.getSelectedIndex() == 0
                || txtTempatLahir.getText().trim().isEmpty()
                || dcTanggalLahir.getDate() == null
                || txtNoTelepon.getText().trim().isEmpty()
                || txtAlamat.getText().trim().isEmpty()
                || txtTanggalDaftar.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Semua field bertanda (*) wajib diisi (termasuk Tanggal Lahir)!",
                    "Validasi Input",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }

        try {
            LocalDate.parse(txtTanggalDaftar.getText().trim(), DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Format Tanggal Daftar tidak valid! Gunakan format YYYY-MM-DD (contoh: 2026-12-04).",
                    "Validasi Tanggal",
                    JOptionPane.WARNING_MESSAGE);
            txtTanggalDaftar.requestFocus();
            return false;
        }

        String telp = txtNoTelepon.getText().trim();
        if (!telp.matches("\\d{9,15}")) {
            JOptionPane.showMessageDialog(this,
                    "No. Telepon harus berupa angka (9 sampai 15 digit)!",
                    "Validasi Input",
                    JOptionPane.WARNING_MESSAGE);
            txtNoTelepon.requestFocus();
            return false;
        }

        return true;
    }

    private void simpanData() {
        if (!validasiInput()) {
            return;
        }

        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }

        String tglLahirStr = SQL_DATE_FORMAT.format(dcTanggalLahir.getDate());
        String sql = "INSERT INTO anggota (id_anggota, nama_anggota, jenis_kelamin, tempat_lahir, "
                + "tanggal_lahir, no_telepon, email, alamat, tanggal_daftar, status_anggota) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, txtIdAnggota.getText().trim().toUpperCase());
            pst.setString(2, txtNamaAnggota.getText().trim());
            pst.setString(3, cmbJenisKelamin.getSelectedItem().toString());
            pst.setString(4, txtTempatLahir.getText().trim());
            pst.setString(5, tglLahirStr);
            pst.setString(6, txtNoTelepon.getText().trim());
            pst.setString(7, txtEmail.getText().trim());
            pst.setString(8, txtAlamat.getText().trim());
            pst.setString(9, txtTanggalDaftar.getText().trim());
            pst.setString(10, cmbStatus.getSelectedItem().toString());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this,
                    "Data anggota berhasil disimpan!",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);
            loadData(txtCari.getText().trim());
            resetForm();
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                JOptionPane.showMessageDialog(this,
                        "ID Anggota '" + txtIdAnggota.getText().trim() + "' sudah terdaftar!",
                        "Duplikasi Data",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Gagal menyimpan data anggota:\n" + e.getMessage(),
                        "Error Database",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void isiFormDariTabel() {
        int row = tblAnggota.getSelectedRow();
        if (row == -1) {
            return;
        }

        txtIdAnggota.setText(tableModel.getValueAt(row, 0).toString());
        txtIdAnggota.setEditable(false);
        txtIdAnggota.setBackground(new Color(230, 230, 230));
        btnAutoId.setEnabled(false);

        txtNamaAnggota.setText(tableModel.getValueAt(row, 1).toString());
        cmbJenisKelamin.setSelectedItem(tableModel.getValueAt(row, 2).toString());
        txtTempatLahir.setText(tableModel.getValueAt(row, 3).toString());

        try {
            Date tglLahir = SQL_DATE_FORMAT.parse(tableModel.getValueAt(row, 4).toString());
            dcTanggalLahir.setDate(tglLahir);
        } catch (ParseException e) {
            dcTanggalLahir.setDate(null);
        }

        txtNoTelepon.setText(tableModel.getValueAt(row, 5).toString());

        Object emailObj = tableModel.getValueAt(row, 6);
        txtEmail.setText(emailObj != null ? emailObj.toString() : "");

        txtAlamat.setText(tableModel.getValueAt(row, 7).toString());
        txtTanggalDaftar.setText(tableModel.getValueAt(row, 8).toString());
        cmbStatus.setSelectedItem(tableModel.getValueAt(row, 9).toString());

        btnSimpan.setEnabled(false);
        btnUbah.setEnabled(true);
        btnHapus.setEnabled(true);
    }

    private void ubahData() {
        if (!validasiInput()) {
            return;
        }

        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }

        String tglLahirStr = SQL_DATE_FORMAT.format(dcTanggalLahir.getDate());
        String sql = "UPDATE anggota SET nama_anggota = ?, jenis_kelamin = ?, tempat_lahir = ?, "
                + "tanggal_lahir = ?, no_telepon = ?, email = ?, alamat = ?, tanggal_daftar = ?, "
                + "status_anggota = ? WHERE id_anggota = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, txtNamaAnggota.getText().trim());
            pst.setString(2, cmbJenisKelamin.getSelectedItem().toString());
            pst.setString(3, txtTempatLahir.getText().trim());
            pst.setString(4, tglLahirStr);
            pst.setString(5, txtNoTelepon.getText().trim());
            pst.setString(6, txtEmail.getText().trim());
            pst.setString(7, txtAlamat.getText().trim());
            pst.setString(8, txtTanggalDaftar.getText().trim());
            pst.setString(9, cmbStatus.getSelectedItem().toString());
            pst.setString(10, txtIdAnggota.getText().trim());

            int updated = pst.executeUpdate();
            if (updated > 0) {
                JOptionPane.showMessageDialog(this,
                        "Data anggota berhasil diperbarui!",
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);
                loadData(txtCari.getText().trim());
                resetForm();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal mengubah data anggota:\n" + e.getMessage(),
                    "Error Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusData() {
        String id = txtIdAnggota.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data anggota dari tabel yang akan dihapus!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin menghapus data anggota dengan ID '" + id + "'?",
                "Konfirmasi Hapus Data",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }

        String sql = "DELETE FROM anggota WHERE id_anggota = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, id);
            int deleted = pst.executeUpdate();
            if (deleted > 0) {
                JOptionPane.showMessageDialog(this,
                        "Data anggota berhasil dihapus!",
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);
                loadData(txtCari.getText().trim());
                resetForm();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menghapus data anggota:\n" + e.getMessage(),
                    "Error Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtIdAnggota.setEditable(true);
        txtIdAnggota.setBackground(Color.WHITE);
        btnAutoId.setEnabled(true);
        generateAutoId();

        txtNamaAnggota.setText("");
        cmbJenisKelamin.setSelectedIndex(0);
        txtTempatLahir.setText("");
        dcTanggalLahir.setDate(null);
        txtNoTelepon.setText("");
        txtEmail.setText("");
        txtAlamat.setText("");
        txtTanggalDaftar.setText(LocalDate.now().format(DATE_FORMATTER));
        cmbStatus.setSelectedIndex(0);

        tblAnggota.clearSelection();
        btnSimpan.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        txtNamaAnggota.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAutoId;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbJenisKelamin;
    private javax.swing.JComboBox<String> cmbStatus;
    private com.toedter.calendar.JDateChooser dcTanggalLahir;
    private javax.swing.JLabel lblAlamat;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblJK;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTelp;
    private javax.swing.JLabel lblTempatLahir;
    private javax.swing.JLabel lblTglDaftar;
    private javax.swing.JLabel lblTglLahir;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlTable;
    private javax.swing.JScrollPane spAlamat;
    private javax.swing.JScrollPane spTable;
    private javax.swing.JTable tblAnggota;
    private javax.swing.JTextArea txtAlamat;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtIdAnggota;
    private javax.swing.JTextField txtNamaAnggota;
    private javax.swing.JTextField txtNoTelepon;
    private javax.swing.JTextField txtTanggalDaftar;
    private javax.swing.JTextField txtTempatLahir;
    // End of variables declaration//GEN-END:variables
}
