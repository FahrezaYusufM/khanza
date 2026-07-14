package inventory;

import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.Cursor;
import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

 public class InventoryKartuStok extends javax.swing.JDialog {
       private final validasi Valid = new validasi();
       private final Connection koneksi = koneksiDB.condb();
       private sekuel Sequel = new sekuel();
       private PreparedStatement ps;
       private ResultSet rs;

       public InventoryKartuStok(java.awt.Frame parent, boolean modal) {
           super(parent, modal);
           initComponents();
           loadObatToComboBox();
       }

       @SuppressWarnings("unchecked")
       private void initComponents() {
           internalFrame1 = new widget.InternalFrame();
           panelisi1 = new widget.panelisi();
           label9 = new widget.Label();
           TCari = new widget.TextBox();
           BtnCari = new widget.Button();
           BtnAll = new widget.Button();
           BtnPrint = new widget.Button();
           BtnKeluar = new widget.Button();
           jPanel1 = new javax.swing.JPanel();
           jLabel1 = new javax.swing.JLabel();
           cmbObat = new widget.ComboBox();
           btnTampilkan = new widget.Button();
           jScrollPane1 = new javax.swing.JScrollPane();
           tblKartuStok = new widget.Table();

           setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
           setUndecorated(true);
           setResizable(false);

           internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(
               javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)),
               "::[ Kartu Stok Farmasi - Sistem FEFO ]::",
               javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
               javax.swing.border.TitledBorder.DEFAULT_POSITION,
               new java.awt.Font("Tahoma", 0, 11),
               new java.awt.Color(50, 50, 50)
           ));
           internalFrame1.setName("internalFrame1");
           internalFrame1.setLayout(new java.awt.BorderLayout());

           panelisi1.setName("panelisi1");
           panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
           panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

           label9.setText("Cari Obat :");
           label9.setName("label9");
           label9.setPreferredSize(new java.awt.Dimension(70, 23));
           panelisi1.add(label9);

           TCari.setName("TCari");
           TCari.setPreferredSize(new java.awt.Dimension(200, 23));
           panelisi1.add(TCari);

           BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png")));
           BtnCari.setMnemonic('2');
           BtnCari.setToolTipText("Alt+2");
           BtnCari.setName("BtnCari");
           BtnCari.setPreferredSize(new java.awt.Dimension(28, 23));
           BtnCari.addActionListener(e -> BtnCariActionPerformed());
           panelisi1.add(BtnCari);

           BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png")));
           BtnAll.setMnemonic('M');
           BtnAll.setToolTipText("Alt+M");
           BtnAll.setName("BtnAll");
           BtnAll.setPreferredSize(new java.awt.Dimension(28, 23));
           BtnAll.addActionListener(e -> BtnAllActionPerformed());
           panelisi1.add(BtnAll);

           BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png")));
           BtnPrint.setMnemonic('T');
           BtnPrint.setText("Cetak");
           BtnPrint.setName("BtnPrint");
           BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
           BtnPrint.addActionListener(e -> BtnPrintActionPerformed());
           panelisi1.add(BtnPrint);

           BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png")));
           BtnKeluar.setMnemonic('K');
           BtnKeluar.setText("Keluar");
           BtnKeluar.setName("BtnKeluar");
           BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
           BtnKeluar.addActionListener(e -> dispose());
           panelisi1.add(BtnKeluar);

           internalFrame1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

           jPanel1.setName("jPanel1");
           jPanel1.setPreferredSize(new java.awt.Dimension(600, 50));
           jPanel1.setLayout(null);

           jLabel1.setText("Pilih Obat :");
           jLabel1.setName("jLabel1");
           jLabel1.setBounds(10, 10, 80, 23);
           jPanel1.add(jLabel1);

           cmbObat.setName("cmbObat");
           cmbObat.setBounds(100, 10, 400, 23);
           jPanel1.add(cmbObat);

           btnTampilkan.setText("Tampilkan");
           btnTampilkan.setName("btnTampilkan");
           btnTampilkan.setBounds(510, 10, 100, 25);
           btnTampilkan.addActionListener(e -> btnTampilkanActionPerformed());
           jPanel1.add(btnTampilkan);

           internalFrame1.add(jPanel1, java.awt.BorderLayout.PAGE_START);

           tblKartuStok.setModel(new javax.swing.table.DefaultTableModel(
               new Object[][] {},
               new String[] {"No.", "Tanggal", "No. Batch", "Tgl. Expired", "Masuk", "Keluar", "Sisa", "Keterangan"}
           ));
           tblKartuStok.setName("tblKartuStok");
           jScrollPane1.setViewportView(tblKartuStok);
           internalFrame1.add(jScrollPane1, java.awt.BorderLayout.CENTER);

           getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);
           pack();
       }

       private void BtnCariActionPerformed() { filterObat(); }
       private void BtnAllActionPerformed() { TCari.setText(""); loadObatToComboBox(); }

       private void BtnPrintActionPerformed() {
           this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
           try {
               String selected = (String) cmbObat.getSelectedItem();
               if (selected == null || selected.startsWith("- Pilih")) {
                   JOptionPane.showMessageDialog(null, "Silakan pilih obat terlebih dahulu!");
                   return;
               }
               String[] parts = selected.split(" - ", 2);
               String kodeObat = parts[0].trim();
               String namaObat = parts.length > 1 ? parts[1].trim() : "";
               String html = generateKartuStokHTML(kodeObat, namaObat);
               File f = new File("kartuStok_" + kodeObat + ".html");
               try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) { bw.write(html); }
               Desktop.getDesktop().browse(f.toURI());
           } catch (Exception e) {
               JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
           } finally {
               this.setCursor(Cursor.getDefaultCursor());
           }
       }

       private void btnTampilkanActionPerformed() {
           String selected = (String) cmbObat.getSelectedItem();
           if (selected == null || selected.startsWith("- Pilih")) {
               JOptionPane.showMessageDialog(null, "Silakan pilih obat terlebih dahulu!");
               return;
           }
           tampilkanKartuStok(selected.split(" - ")[0].trim());
       }

       private void loadObatToComboBox() {
           try {
               ps = koneksi.prepareStatement("SELECT kode_brng, nama_brng FROM databarang WHERE status = '1' ORDER BY nama_brng");
               rs = ps.executeQuery();
               DefaultComboBoxModel model = new DefaultComboBoxModel();
               model.addElement("- Pilih Obat -");
               while (rs.next()) {
                   model.addElement(rs.getString("kode_brng") + " - " + rs.getString("nama_brng"));
               }
               cmbObat.setModel(model);
               rs.close(); ps.close();
           } catch (Exception e) { System.out.println("Error: " + e); }
       }

       private void filterObat() {
           try {
               PreparedStatement psFilter;
               if (TCari.getText().trim().isEmpty()) {
                   psFilter = koneksi.prepareStatement("SELECT kode_brng, nama_brng FROM databarang WHERE status = '1' ORDER BY nama_brng");
               } else {
                   psFilter = koneksi.prepareStatement("SELECT kode_brng, nama_brng FROM databarang WHERE status = '1' AND (kode_brng LIKE ? OR nama_brng LIKE ?) ORDER BY nama_brng");
                   psFilter.setString(1, "%" + TCari.getText().trim() + "%");
                   psFilter.setString(2, "%" + TCari.getText().trim() + "%");
               }
               rs = psFilter.executeQuery();
               DefaultComboBoxModel model = new DefaultComboBoxModel();
               model.addElement("- Pilih Obat -");
               while (rs.next()) {
                   model.addElement(rs.getString("kode_brng") + " - " + rs.getString("nama_brng"));
               }
               cmbObat.setModel(model);
               rs.close(); psFilter.close();
           } catch (Exception e) { System.out.println("Error: " + e); }
       }

       private void tampilkanKartuStok(String kodeObat) {
           try {
               String sql = "SELECT gb.tanggal, gb.no_batch, db.tgl_kadaluarsa, gb.stok, gb.no_faktur " +
                            "FROM gudangbarang gb INNER JOIN data_batch db ON db.kode_brng = gb.kode_brng " +
                            "AND db.no_batch = gb.no_batch AND db.no_faktur = gb.no_faktur " +
                            "WHERE gb.kode_brng = ? ORDER BY gb.tanggal ASC, gb.no_batch ASC";
               ps = koneksi.prepareStatement(sql);
               ps.setString(1, kodeObat);
               rs = ps.executeQuery();

               SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
               DecimalFormatSymbols symbols = new DecimalFormatSymbols();
               symbols.setGroupingSeparator('.');
               DecimalFormat df = new DecimalFormat("#,##0", symbols);
               DefaultTableModel model = (DefaultTableModel) tblKartuStok.getModel();
               model.setRowCount(0);

               int no = 1, balance = 0;
               List<KartuStokRow> rows = new ArrayList<>();
               while (rs.next()) {
                   KartuStokRow row = new KartuStokRow();
                   row.no = no++; row.tanggal = rs.getDate("tanggal");
                   row.noBatch = rs.getString("no_batch"); row.tglExpired = rs.getDate("tgl_kadaluarsa");
                   row.stok = rs.getDouble("stok"); row.noFaktur = rs.getString("no_faktur");
                   rows.add(row);
               }
               for (KartuStokRow row : rows) { balance += row.stok; row.balance = balance; }

               Calendar cal = Calendar.getInstance(); cal.add(Calendar.DAY_OF_MONTH, 30);
               java.util.Date thresholdDate = cal.getTime();

               for (KartuStokRow row : rows) {
                   String tgl = row.tanggal != null ? dateFormat.format(row.tanggal) : "-";
                   String tglExp = row.tglExpired != null ? dateFormat.format(row.tglExpired) : "-";
                   boolean nearlyExpired = row.tglExpired != null && row.tglExpired.compareTo(thresholdDate) <= 0 &&
 row.tglExpired.compareTo(new java.util.Date()) >= 0;
                   boolean expired = row.tglExpired != null && row.tglExpired.compareTo(new java.util.Date()) < 0;

                   Object[] rowData;
                   if (expired) {
                       rowData = new Object[]{"<html><font color='red'><b>"+row.no+"</b></font></html>",
                           "<html><font color='red'>"+tgl+"</font></html>",
                           "<html><font color='red'>"+row.noBatch+"</font></html>",
                           "<html><font color='red'><b>EXPIRED: "+tglExp+"</b></font></html>",
                           "<html><font color='red'>"+(row.stok > 0 ? df.format(row.stok) : "-")+"</font></html>",
                           "<html><font color='red'>"+(row.stok < 0 ? df.format(Math.abs(row.stok)) :
 "-")+"</font></html>",
                           "<html><font color='red'><b>"+df.format(row.balance)+"</b></font></html>",
                           "<html><font color='red'>"+determineKet(row)+"</font></html>"};
                   } else if (nearlyExpired) {
                       rowData = new Object[]{"<html><font color='orange'><b>"+row.no+"</b></font></html>",
                           "<html><font color='orange'>"+tgl+"</font></html>",
                           "<html><font color='orange'>"+row.noBatch+"</font></html>",
                           "<html><font color='orange'><b>!"+tglExp+"</b></font></html>",
                           "<html><font color='orange'>"+(row.stok > 0 ? df.format(row.stok) : "-")+"</font></html>",
                           "<html><font color='orange'>"+(row.stok < 0 ? df.format(Math.abs(row.stok)) :
 "-")+"</font></html>",
                           "<html><font color='orange'><b>"+df.format(row.balance)+"</b></font></html>",
                           "<html><font color='orange'>"+determineKet(row)+"</font></html>"};
                   } else {
                       rowData = new Object[]{row.no, tgl, row.noBatch, tglExp,
                           row.stok > 0 ? df.format(row.stok) : "-",
                           row.stok < 0 ? df.format(Math.abs(row.stok)) : "-",
                           df.format(row.balance), determineKet(row)};
                   }
                   model.addRow(rowData);
               }
               rs.close(); ps.close();
           } catch (Exception e) { e.printStackTrace(); }
       }

       private String determineKet(KartuStokRow row) {
           if (row.noFaktur != null && !row.noFaktur.isEmpty()) {
               return row.stok > 0 ? "Pembelian / Masuk" : "Penjualan / Keluar";
           }
           return row.stok > 0 ? "Retur / Masuk" : "Pengeluaran";
       }

       private String generateKartuStokHTML(String kodeObat, String namaObat) {
           StringBuilder html = new StringBuilder();
           html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
           html.append("<title>Kartu Stok - "+namaObat+"</title>");
           html.append("<style>body{font-family:Tahoma;font-size:11px}table{border-collapse:collapse;width:100%}");
           html.append("th,td{border:1px solid #000;padding:5px}th{background-color:#FFFAFA}");
           html.append(".center{text-align:center}.right{text-align:right}.warning{background-color:#FFFF00}");
           html.append(".danger{background-color:#FFCCCC;color:red}</style></head><body>");
           html.append("<h2>KARTU STOK FARMASI - FEFO</h2>");
           html.append("<p><strong>Obat:</strong> "+kodeObat+" - "+namaObat+"</p>");
           html.append("<table><tr><th>No</th><th>Tanggal</th><th>No. Batch</th><th>Tgl. Expired</th>");
           html.append("<th>Masuk</th><th>Keluar</th><th>Sisa</th><th>Keterangan</th></tr>");

           try {
               String sql = "SELECT gb.tanggal, gb.no_batch, db.tgl_kadaluarsa, gb.stok, gb.no_faktur " +
                            "FROM gudangbarang gb INNER JOIN data_batch db ON db.kode_brng = gb.kode_brng " +
                            "AND db.no_batch = gb.no_batch AND db.no_faktur = gb.no_faktur " +
                            "WHERE gb.kode_brng = ? ORDER BY gb.tanggal ASC, gb.no_batch ASC";
               ps = koneksi.prepareStatement(sql); ps.setString(1, kodeObat);
               rs = ps.executeQuery();
               SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
               DecimalFormat df = new DecimalFormat("#,##0", new DecimalFormatSymbols());
               Calendar cal = Calendar.getInstance(); cal.add(Calendar.DAY_OF_MONTH, 30);
               java.util.Date thresholdDate = cal.getTime();
               int no = 1, balance = 0;
               while (rs.next()) {
                   balance += rs.getDouble("stok");
                   String tgl = rs.getDate("tanggal") != null ? dateFormat.format(rs.getDate("tanggal")) : "-";
                   String tglExp = rs.getDate("tgl_kadaluarsa") != null ?
 dateFormat.format(rs.getDate("tgl_kadaluarsa")) : "-";
                   double stok = rs.getDouble("stok");
                   String rowClass = "";
                   java.util.Date tglE = rs.getDate("tgl_kadaluarsa");
                   if (tglE != null && tglE.compareTo(new java.util.Date()) < 0) rowClass = " class='danger'";
                   else if (tglE != null && tglE.compareTo(thresholdDate) <= 0) rowClass = " class='warning'";
                   html.append("<tr"+rowClass+"><td class='center'>"+no+++"</td><tdclass='center'>"+tgl+"</td><td>"+rs.getString("no_batch")+"</td>");
                   html.append("<td class='center'>"+tglExp+"</td>");
                   html.append("<td class='right'>"+(stok > 0 ? df.format(stok) : "-")+"</td>");
                   html.append("<td class='right'>"+(stok < 0 ? df.format(Math.abs(stok)) : "-")+"</td>");
                   html.append("<td class='right'><strong>"+df.format(balance)+"</strong></td>");
                   String ket = (rs.getString("no_faktur") != null && !rs.getString("no_faktur").isEmpty()) ?
                       (stok > 0 ? "Pembelian / Masuk" : "Penjualan / Keluar") :
                       (stok > 0 ? "Retur / Masuk" : "Pengeluaran");
                   html.append("<td>"+ket+"</td></tr>");
               }
               html.append("</table><p><strong>Total Stok Akhir: "+df.format(balance)+"</strong></p>");
               html.append("<p><em>Generated by SIMRS-Khanza - FEFO Stock Card</em></p></body></html>");
               rs.close(); ps.close();
           } catch (Exception e) { System.out.println("Error: " + e); }
           return html.toString();
       }

       private class KartuStokRow {
           int no; java.util.Date tanggal; String noBatch; java.util.Date tglExpired;
           double stok; String noFaktur; int balance;
       }

       // Variables declaration
       private widget.Button BtnAll, BtnCari, BtnKeluar, BtnPrint, btnTampilkan;
       private widget.ComboBox cmbObat;
       private widget.InternalFrame internalFrame1;
       private widget.Label label9;
       private widget.Table tblKartuStok;
       private javax.swing.JPanel jPanel1;
       private javax.swing.JLabel jLabel1;
       private javax.swing.JScrollPane jScrollPane1;
       private widget.panelisi panelisi1;
       private widget.TextBox TCari;
   }