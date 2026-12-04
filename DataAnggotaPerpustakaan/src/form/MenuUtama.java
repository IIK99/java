package form;

import java.awt.Component;
import java.io.InputStream;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import koneksi.Koneksi;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 * Menu Utama aplikasi Sistem Informasi Perpustakaan (NetBeans GUI Builder).
 */
public class MenuUtama extends javax.swing.JFrame {

    private final String usernameAktif;
    private final String namaLengkap;
    private final String roleAktif;
    private FormAnggota formAnggota;

    public MenuUtama() {
        this("admin", "Administrator Perpustakaan", "Admin");
    }

    public MenuUtama(String username, String namaLengkap, String role) {
        this.usernameAktif = username;
        this.namaLengkap = namaLengkap;
        this.roleAktif = role;
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        lblUserAktif.setText("User Aktif: " + usernameAktif + " (" + namaLengkap + " - " + roleAktif + ")");
        lblTanggal.setText("Tanggal: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        btnDataAnggota = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        lblUserAktif = new javax.swing.JLabel();
        lblTanggal = new javax.swing.JLabel();
        desktopPane = new javax.swing.JDesktopPane();
        lblWelcome = new javax.swing.JLabel();
        pnlStatus = new javax.swing.JPanel();
        lblStatus = new javax.swing.JLabel();
        menuBar = new javax.swing.JMenuBar();
        menuMaster = new javax.swing.JMenu();
        itemAnggota = new javax.swing.JMenuItem();
        menuLaporan = new javax.swing.JMenu();
        itemLaporanAnggota = new javax.swing.JMenuItem();
        menuAkun = new javax.swing.JMenu();
        itemLogout = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        itemKeluar = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Menu Utama - Sistem Informasi Perpustakaan");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        pnlTop.setBackground(new java.awt.Color(25, 55, 109));

        btnDataAnggota.setBackground(new java.awt.Color(41, 128, 185));
        btnDataAnggota.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDataAnggota.setForeground(new java.awt.Color(255, 255, 255));
        btnDataAnggota.setText("Data Anggota Perpustakaan");
        btnDataAnggota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDataAnggotaActionPerformed(evt);
            }
        });

        btnLaporan.setBackground(new java.awt.Color(39, 174, 96));
        btnLaporan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLaporan.setForeground(new java.awt.Color(255, 255, 255));
        btnLaporan.setText("Cetak Laporan");
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        btnLogout.setBackground(new java.awt.Color(192, 57, 43));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        lblUserAktif.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblUserAktif.setForeground(new java.awt.Color(255, 255, 255));
        lblUserAktif.setText("User Aktif: -");

        lblTanggal.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblTanggal.setForeground(new java.awt.Color(210, 225, 245));
        lblTanggal.setText("Tanggal: -");

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnDataAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 120, Short.MAX_VALUE)
                .addComponent(lblUserAktif)
                .addGap(18, 18, 18)
                .addComponent(lblTanggal)
                .addGap(18, 18, 18))
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDataAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUserAktif)
                    .addComponent(lblTanggal))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        desktopPane.setBackground(new java.awt.Color(230, 236, 245));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(90, 105, 130));
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblWelcome.setText("Selamat Datang di Sistem Informasi Data Anggota Perpustakaan");

        desktopPane.setLayer(lblWelcome, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout desktopPaneLayout = new javax.swing.GroupLayout(desktopPane);
        desktopPane.setLayout(desktopPaneLayout);
        desktopPaneLayout.setHorizontalGroup(
            desktopPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(desktopPaneLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblWelcome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        desktopPaneLayout.setVerticalGroup(
            desktopPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(desktopPaneLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(430, Short.MAX_VALUE))
        );

        pnlStatus.setBackground(new java.awt.Color(240, 242, 245));

        lblStatus.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblStatus.setForeground(new java.awt.Color(100, 110, 120));
        lblStatus.setText("Sistem Informasi - Universitas Pamulang | Pemrograman Berorientasi Obyek (Java II)");

        javax.swing.GroupLayout pnlStatusLayout = new javax.swing.GroupLayout(pnlStatus);
        pnlStatus.setLayout(pnlStatusLayout);
        pnlStatusLayout.setHorizontalGroup(
            pnlStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStatusLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblStatus)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlStatusLayout.setVerticalGroup(
            pnlStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStatusLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblStatus)
                .addContainerGap(6, Short.MAX_VALUE))
        );

        menuMaster.setText("Data Master");

        itemAnggota.setText("Data Anggota Perpustakaan");
        itemAnggota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemAnggotaActionPerformed(evt);
            }
        });
        menuMaster.add(itemAnggota);

        menuBar.add(menuMaster);

        menuLaporan.setText("Laporan");

        itemLaporanAnggota.setText("Cetak Laporan Anggota");
        itemLaporanAnggota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemLaporanAnggotaActionPerformed(evt);
            }
        });
        menuLaporan.add(itemLaporanAnggota);

        menuBar.add(menuLaporan);

        menuAkun.setText("Akun");

        itemLogout.setText("Logout");
        itemLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemLogoutActionPerformed(evt);
            }
        });
        menuAkun.add(itemLogout);
        menuAkun.add(jSeparator1);

        itemKeluar.setText("Keluar Aplikasi");
        itemKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemKeluarActionPerformed(evt);
            }
        });
        menuAkun.add(itemKeluar);

        menuBar.add(menuAkun);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(desktopPane)
            .addComponent(pnlStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(desktopPane)
                .addGap(0, 0, 0)
                .addComponent(pnlStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        konfirmasiKeluar();
    }//GEN-LAST:event_formWindowClosing

    private void btnDataAnggotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataAnggotaActionPerformed
        bukaFormAnggota();
    }//GEN-LAST:event_btnDataAnggotaActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        tampilkanLaporanAnggota(this);
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        prosesLogout();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void itemAnggotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAnggotaActionPerformed
        bukaFormAnggota();
    }//GEN-LAST:event_itemAnggotaActionPerformed

    private void itemLaporanAnggotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemLaporanAnggotaActionPerformed
        tampilkanLaporanAnggota(this);
    }//GEN-LAST:event_itemLaporanAnggotaActionPerformed

    private void itemLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemLogoutActionPerformed
        prosesLogout();
    }//GEN-LAST:event_itemLogoutActionPerformed

    private void itemKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemKeluarActionPerformed
        konfirmasiKeluar();
    }//GEN-LAST:event_itemKeluarActionPerformed

    private void bukaFormAnggota() {
        try {
            if (formAnggota == null || formAnggota.isClosed()) {
                formAnggota = new FormAnggota();
                desktopPane.add(formAnggota);
                formAnggota.setVisible(true);
                int x = Math.max(0, (desktopPane.getWidth() - formAnggota.getWidth()) / 2);
                int y = Math.max(0, (desktopPane.getHeight() - formAnggota.getHeight()) / 2);
                formAnggota.setLocation(x, y);
            } else {
                if (formAnggota.isIcon()) {
                    formAnggota.setIcon(false);
                }
                formAnggota.toFront();
                formAnggota.setSelected(true);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal membuka Form Data Anggota:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void tampilkanLaporanAnggota(Component parent) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return;
        }
        try {
            JasperReport jasperReport = null;
            InputStream jasperStream = MenuUtama.class.getResourceAsStream("/report/LaporanAnggota.jasper");
            if (jasperStream != null) {
                jasperReport = (JasperReport) JRLoader.loadObject(jasperStream);
            } else {
                InputStream jrxmlStream = MenuUtama.class.getResourceAsStream("/report/LaporanAnggota.jrxml");
                if (jrxmlStream != null) {
                    jasperReport = JasperCompileManager.compileReport(jrxmlStream);
                } else {
                    jasperReport = JasperCompileManager.compileReport("src/report/LaporanAnggota.jrxml");
                }
            }

            HashMap<String, Object> parameters = new HashMap<>();
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);

            // Parameter false memastikan menutup preview report TIDAK menutup aplikasi utama
            JasperViewer.viewReport(jasperPrint, false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent,
                    "Gagal menampilkan laporan JasperReports:\n" + e.getMessage()
                    + "\n\nPastikan library JasperReports beserta dependensinya sudah ditambahkan.",
                    "Error Report",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void prosesLogout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin logout dari akun '" + usernameAktif + "'?",
                "Konfirmasi Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            new FormLogin().setVisible(true);
            this.dispose();
        }
    }

    private void konfirmasiKeluar() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin keluar dari aplikasi?",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDataAnggota;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnLogout;
    private javax.swing.JDesktopPane desktopPane;
    private javax.swing.JMenuItem itemAnggota;
    private javax.swing.JMenuItem itemKeluar;
    private javax.swing.JMenuItem itemLaporanAnggota;
    private javax.swing.JMenuItem itemLogout;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JLabel lblUserAktif;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JMenu menuAkun;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuLaporan;
    private javax.swing.JMenu menuMaster;
    private javax.swing.JPanel pnlStatus;
    private javax.swing.JPanel pnlTop;
    // End of variables declaration//GEN-END:variables
}
