/*
 MDSI AMINO HOSPITAL
 */

/*
 * DlgLhtBiaya.java
 *
 * Created on 12 Jul 10, 16:21:34
 */

package laporan;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author perpustakaan
 */
public final class DlgLaporMingguanWabah extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement pstindakan;
    private ResultSet rstindakan;
    private int i=0,ttl=0;
    private double total,totalsemua;   
    private StringBuilder htmlContent;
    private String pilihan="";
    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgLaporMingguanWabah(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
//        BtnPrint.setEnabled(false);
        this.setLocation(8,1);
        setSize(885,674);

        Object[] rowRwJlDr={"No.","Tgl Masuk","No RM","Nama Pasien","Umur","Tgl Lahir","JK","Nama Ibu","Alamat","Kelurahan","Kecamatan","Diagnosa","Keterangan","No HP"};
        tabMode=new DefaultTableModel(null,rowRwJlDr){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal.setModel(tabMode);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(25);
            }else if(i==1){
                column.setPreferredWidth(125);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(250);
            }else if(i==4){
                column.setPreferredWidth(100);
            }else if(i==5){
                column.setPreferredWidth(100);
            }else if(i==6){
                column.setPreferredWidth(50);
            }else if(i==7){
                column.setPreferredWidth(170);
            }else if(i==8){
                column.setPreferredWidth(220);
            }else if(i==9){
                column.setPreferredWidth(150);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(250);
            }else if(i==12){
                column.setPreferredWidth(150);
            }else if(i==13){
                column.setPreferredWidth(170);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());

//        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
                   
        try {            
            pstindakan=koneksi.prepareStatement("SELECT\n" +
                            "  reg_periksa.tgl_registrasi,\n" +
                            "  reg_periksa.no_rawat,\n" +
                            "  pasien.no_rkm_medis,\n" +
                            "  pasien.nm_pasien,\n" +
                            "  pasien.no_tlp,\n" +
                            "  pasien.umur,\n" +
                            "  pasien.tgl_lahir,\n" +
                            "  pasien.jk,\n" +
                            "  pasien.nm_ibu,\n" +
                            "  pasien.alamat,\n" +
                            "  kelurahan.nm_kel,\n" +
                            "  kecamatan.nm_kec,\n" +
                            "  diagnosa_pasien.kd_penyakit,\n" +
                            "  penyakit.nm_penyakit,\n" +
                            "  CASE WHEN permintaan_lab.no_rawat IS NOT NULL THEN CONCAT(reg_periksa.status_lanjut, ' dengan lab') ELSE CONCAT(reg_periksa.status_lanjut, ' tanpa lab') END AS keterangan,\n" +
                            "  reg_periksa.status_bayar\n" +
                            "FROM reg_periksa\n" +
                            "  INNER JOIN pasien\n" +
                            "    ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis\n" +
                            "  INNER JOIN diagnosa_pasien\n" +
                            "    ON diagnosa_pasien.no_rawat = reg_periksa.no_rawat\n" +
                            "  LEFT OUTER JOIN permintaan_lab\n" +
                            "    ON permintaan_lab.no_rawat = reg_periksa.no_rawat\n" +
                            "  INNER JOIN kelurahan\n" +
                            "    ON pasien.kd_kel = kelurahan.kd_kel\n" +
                            "  INNER JOIN kecamatan\n" +
                            "    ON pasien.kd_kec = kecamatan.kd_kec\n" +
                            "  INNER JOIN penyakit\n" +
                            "    ON penyakit.kd_penyakit = diagnosa_pasien.kd_penyakit\n" +
                            "WHERE reg_periksa.tgl_registrasi BETWEEN ? AND ?\n" +
                            "AND diagnosa_pasien.prioritas = 1\n" +
                            "AND diagnosa_pasien.stts_icd = 'IN'\n" +
                            "AND (diagnosa_pasien.kd_penyakit = 'A09.9'\n" +
                            "OR diagnosa_pasien.kd_penyakit >= 'B50'\n" +
                            "AND diagnosa_pasien.kd_penyakit < 'B55'\n" +
                            "OR diagnosa_pasien.kd_penyakit >= 'A90'\n" +
                            "AND diagnosa_pasien.kd_penyakit < 'A92'\n" +
                            "OR diagnosa_pasien.kd_penyakit >= 'J12'\n" +
                            "AND diagnosa_pasien.kd_penyakit < 'J19'\n" +
                            "OR diagnosa_pasien.kd_penyakit IN ('A06.0', 'A09.0')\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A01.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit >= 'B18'\n" +
                            "AND diagnosa_pasien.kd_penyakit < 'B20'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A92.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'J09'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'B05'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A36'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A37.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit IN ('G83', 'A80.0')\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A82'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A22'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A27'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A00'\n" +
                            "OR diagnosa_pasien.kd_penyakit >= 'G00'\n" +
                            "AND diagnosa_pasien.kd_penyakit < 'G10'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A33'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A35'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'J10'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'B08.4'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'J06.9'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'A80'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G54'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G56'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G57'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G61.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G61.8'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G62'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G63.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G70.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G70.1'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G71.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G72.3'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G73.4'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G73.5'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G73.6'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G73.7'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G81.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G82.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G82.3'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G83.0'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G83.1'\n" +
                            "OR diagnosa_pasien.kd_penyakit = 'G83.2')\n" +
                            "GROUP BY reg_periksa.no_rawat");
        } catch (Exception e) {
            System.out.println(e);
        }
    }    

   
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        label10 = new widget.Label();
        LCount = new widget.Label();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Laporan Mingguan Wabah ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setName("tbBangsal"); // NOI18N
        tbBangsal.setPreferredScrollableViewportSize(new java.awt.Dimension(600, 400));
        Scroll.setViewportView(tbBangsal);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(90, 23));
        Tgl1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Tgl1ActionPerformed(evt);
            }
        });
        panelGlass5.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(25, 23));
        panelGlass5.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass5.add(Tgl2);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('2');
        BtnCari.setToolTipText("Alt+2");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        BtnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariKeyPressed(evt);
            }
        });
        panelGlass5.add(BtnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllActionPerformed(evt);
            }
        });
        BtnAll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllKeyPressed(evt);
            }
        });
        panelGlass5.add(BtnAll);

        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(30, 23));
        panelGlass5.add(jLabel7);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrintActionPerformed(evt);
            }
        });
        BtnPrint.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrintKeyPressed(evt);
            }
        });
        panelGlass5.add(BtnPrint);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setText("Keluar");
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        BtnKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluarKeyPressed(evt);
            }
        });
        panelGlass5.add(BtnKeluar);

        label10.setText("Record :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass5.add(label10);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(43, 23));
        panelGlass5.add(LCount);

        internalFrame1.add(panelGlass5, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            //TCari.requestFocus();
        }else if(tabMode.getRowCount()!=0){
            try {            
                File f;            
                BufferedWriter bw; 

                pilihan = (String)JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (CSV)","Laporan 2 (Jasper)"},"Laporan 1 (CSV)");
                switch (pilihan) {
                    case "Laporan 1 (CSV)":
                            htmlContent = new StringBuilder();
                            htmlContent.append(         
                                    "\"No\";\"Tgl Masuk\";"+
                                    "\"No Rekam Medis\";\"Nama Pasien\";"+
                                    "\"Umur\";\"Tgl Lahir\";"+
                                    "\"Jenis Kelamin\";\"Nama Ibu\";"+
                                    "\"Alamat\";\"Kelurahan\";\"Kecamatan\";\"Diagnosa\";\"Keterangan\";\"No HP\"\n");
                            for(i=0;i<tabMode.getRowCount();i++){  
                                htmlContent.append(      
                                    "\""+tabMode.getValueAt(i,0)+"\";"+
                                    "\""+tabMode.getValueAt(i,1)+"\";"+
                                    "\"'"+tabMode.getValueAt(i,2)+"\";"+
                                    "\""+tabMode.getValueAt(i,3)+"\";"+
                                    "\""+tabMode.getValueAt(i,4)+"\";"+
                                    "\""+tabMode.getValueAt(i,5)+"\";"+
                                    "\""+tabMode.getValueAt(i,6)+"\";"+
                                    "\""+tabMode.getValueAt(i,7)+"\";"+
                                    "\""+tabMode.getValueAt(i,8)+"\";"+
                                    "\""+tabMode.getValueAt(i,9)+"\";"+
                                    "\""+tabMode.getValueAt(i,10)+"\";"+
                                    "\""+tabMode.getValueAt(i,11)+"\";"+
                                    "\""+tabMode.getValueAt(i,12)+"\";"+
                                    "\"'"+tabMode.getValueAt(i,13)+"\"\n"
                                ); 
                            }            

                            f = new File("LaporanMingguanWabah.csv");            
                            bw = new BufferedWriter(new FileWriter(f));            
                            bw.write(htmlContent.toString());

                            bw.close();                         
                            Desktop.getDesktop().browse(f.toURI());
                        break; 
                        case "Laporan 2 (Jasper)":
                            JOptionPane.showMessageDialog(rootPane,"Maaf opsi jasper belum tersedia");
//                            Map<String, Object> param = new HashMap<>();         
//                            param.put("namars",akses.getnamars());
//                            param.put("alamatrs",akses.getalamatrs());
//                            param.put("kotars",akses.getkabupatenrs());
//                            param.put("propinsirs",akses.getpropinsirs());
//                            param.put("kontakrs",akses.getkontakrs());
//                            param.put("emailrs",akses.getemailrs());   
//                            param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem());   
//                            param.put("tgl1",Tgl1.getDate());
//                            param.put("tanggal",Tgl2.getDate());  
//                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));  
//                            Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
//                            for(int r=0;r<tabMode.getRowCount();r++){ 
//                                if(!tbBangsal.getValueAt(r,0).toString().contains(">>")){
//                                    Sequel.menyimpan("temporary","'"+r+"','"+
//                                                    tabMode.getValueAt(r,0).toString()+"','"+
//                                                    tabMode.getValueAt(r,1).toString()+"','"+
//                                                    tabMode.getValueAt(r,2).toString()+"','"+
//                                                    tabMode.getValueAt(r,3).toString()+"','"+
//                                                    tabMode.getValueAt(r,4).toString()+"','"+
//                                                    tabMode.getValueAt(r,5).toString()+"','"+
//                                                    tabMode.getValueAt(r,6).toString()+"','"+
//                                                    tabMode.getValueAt(r,7).toString()+"','"+
//                                                    tabMode.getValueAt(r,8).toString()+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Rekap Nota Pembayaran");
//                                }                    
//                            }
//
//                            Valid.MyReportqry("rptPoliSore.jasper","report","::[ Report Data Poli Sore ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
                        break;
                }                 
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }    
        }
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            //Valid.pindah(evt, BtnHapus, BtnAll);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }//else{Valid.pindah(evt,BtnKeluar,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
       tampil();
}//GEN-LAST:event_BtnCariActionPerformed

private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            tampil();
            this.setCursor(Cursor.getDefaultCursor());
        }else{
//            Valid.pindah(evt, TCari, BtnPrint);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tampil();
    }//GEN-LAST:event_formWindowOpened

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
//           TCari.setText("");
           tampil();
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        tampil();

    }//GEN-LAST:event_formWindowActivated

    private void Tgl1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tgl1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tgl1ActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgLaporMingguanWabah dialog = new DlgLaporMingguanWabah(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.Button BtnAll;
    private widget.Button BtnCari;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Label LCount;
    private widget.ScrollPane Scroll;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel7;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.Table tbBangsal;
    // End of variables declaration//GEN-END:variables

    public void tampil(){        
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Valid.tabelKosong(tabMode);
            pstindakan.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
            pstindakan.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
            // pstindakan.setString(3,"%"+TCari.getText().trim()+"%");
            rstindakan=pstindakan.executeQuery();
            i=1;
//            ttl=0;
//            total=0;
//            totalsemua=0;
            
//            NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
            
            while(rstindakan.next()){
//                total=rstindakan.getInt(2)*rstindakan.getDouble(3);
                tabMode.addRow(new Object[]{
                    i,rstindakan.getString("tgl_registrasi"),rstindakan.getString("no_rkm_medis"),rstindakan.getString("nm_pasien"),rstindakan.getString("umur"),
                    rstindakan.getString("tgl_lahir"),rstindakan.getString("jk"),rstindakan.getString("nm_ibu"),rstindakan.getString("alamat"),
                    rstindakan.getString("nm_kel"),rstindakan.getString("nm_kec"),rstindakan.getString("nm_penyakit"),rstindakan.getString("keterangan"),
                    rstindakan.getString("no_tlp")
                });
//                ttl=ttl+i;
//                totalsemua=totalsemua+total;
                i++;                    
            }
            
//            if(i>1){
//                tabMode.addRow(new Object[]{
//                    "","TOTAL",ttl//,formatter.format(totalsemua)
//                });
//            }
            LCount.setText(""+tabMode.getRowCount());
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }

}
