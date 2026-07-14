/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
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
public final class DlgPoliPagi extends javax.swing.JDialog {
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
    public DlgPoliPagi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        Object[] rowRwJlDr={"No.","No Rawat","Nama Pasien","Cara Bayar","Nama Poli","Jam Periksa","Dokter","Status Daftar","Cara Daftar","Status Lanjut"};
        tabMode=new DefaultTableModel(null,rowRwJlDr){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal.setModel(tabMode);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(25);
            }else if(i==1){
                column.setPreferredWidth(125);
            }else if(i==2){
                column.setPreferredWidth(225);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(200);
            }else if(i==7){
                column.setPreferredWidth(80);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(80);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());

        try {            
            pstindakan=koneksi.prepareStatement( "SELECT  " +
                    "            reg_periksa.no_rawat,   " +
                    "            pasien.nm_pasien,   " +
                    "            penjab.png_jawab,   " +
                    "            poliklinik.nm_poli,   " +
                    "            reg_periksa.jam_reg, " +
                    "            dokter.nm_dokter,   " +
                    "            reg_periksa.stts_daftar,  " +
                    "CASE WHEN referensi_mobilejkn_bpjs.nobooking IS NULL THEN 'non MJKN' ELSE 'MJKN' END AS status_mjkn,   " +
                    "            reg_periksa.status_lanjut   " +
                    "FROM reg_periksa  " +
                    "	INNER JOIN pasien   " +
                    "              ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis   " +
                    "            INNER JOIN poliklinik   " +
                    "              ON reg_periksa.kd_poli = poliklinik.kd_poli   " +
                    "            INNER JOIN dokter   " +
                    "              ON reg_periksa.kd_dokter = dokter.kd_dokter   " +
                    "            INNER JOIN penjab   " +
                    "              ON reg_periksa.kd_pj = penjab.kd_pj   " +
                    "            LEFT OUTER JOIN referensi_mobilejkn_bpjs   " +
                    "              ON referensi_mobilejkn_bpjs.norm = pasien.no_rkm_medis  " +
                    "  WHERE (? = 'Semua' OR reg_periksa.stts_daftar = ?)   " +
                    "AND reg_periksa.tgl_registrasi BETWEEN ? AND ? " +
                    "AND reg_periksa.jam_reg BETWEEN '06:00:00' AND '13:59:59' " +
                    "AND reg_periksa.kd_poli NOT IN ('9501','1905','PR001','IGDK')   " +
                    "AND (reg_periksa.stts LIKE '%Sudah%' OR reg_periksa.stts LIKE '%Berkas Diterima%') "+
                    "group by reg_periksa.no_rawat  " +
                    "          order by poliklinik.nm_poli ASC, reg_periksa.jam_reg ASC "
//                    "SELECT " +
//                "  reg_periksa.no_rawat, " +
//                "  pasien.nm_pasien, " +
//                "  penjab.png_jawab, " +
//                "  poliklinik.nm_poli, " +
//                "  pemeriksaan_ralan.jam_rawat, " +
//                "  dokter.nm_dokter, " +
//                "  reg_periksa.stts_daftar, " +
//                "  CASE WHEN referensi_mobilejkn_bpjs.nobooking IS NULL THEN 'non MJKN' ELSE 'MJKN' END AS status_mjkn, " +
//                "  reg_periksa.status_lanjut "+    
//                "FROM reg_periksa " +
//                "  INNER JOIN pasien " +
//                "    ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis " +
//                "  INNER JOIN poliklinik " +
//                "    ON reg_periksa.kd_poli = poliklinik.kd_poli " +
//                "  INNER JOIN dokter " +
//                "    ON reg_periksa.kd_dokter = dokter.kd_dokter " +
//                "  LEFT OUTER JOIN referensi_mobilejkn_bpjs " +
//                "    ON referensi_mobilejkn_bpjs.norm = pasien.no_rkm_medis " +
//                "  INNER JOIN penjab " +
//                "    ON reg_periksa.kd_pj = penjab.kd_pj " +
//                " inner join pemeriksaan_ralan on reg_periksa.no_rawat = pemeriksaan_ralan.no_rawat "+   
//                " AND pemeriksaan_ralan.jam_rawat = (" +
//                "      SELECT MIN(pemeriksaan_ralan.jam_rawat)" +
//                "      FROM pemeriksaan_ralan" +
//                "      WHERE pemeriksaan_ralan.no_rawat = reg_periksa.no_rawat ) "+
//                "WHERE (? = 'Semua' OR reg_periksa.stts_daftar = ?) "+
//                "AND pemeriksaan_ralan.tgl_perawatan BETWEEN ? AND ? "+
//                "AND pemeriksaan_ralan.jam_rawat BETWEEN '06:00:00' AND '13:59:59' " +
//                "AND reg_periksa.kd_poli NOT IN ('9501','1905','PR001','IGDK') " +
//                "AND (reg_periksa.stts LIKE '%Sudah%' OR reg_periksa.stts LIKE '%Berkas Diterima%') "+
//                "group by reg_periksa.no_rawat "+
//                "order by poliklinik.nm_poli asc"
            );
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
        label12 = new widget.Label();
        sttsdaftar = new widget.ComboBox();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Pasien Poli Pagi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setName("tbBangsal"); // NOI18N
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

        label12.setText("Status :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(label12);

        sttsdaftar.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Lama", "Baru" }));
        sttsdaftar.setName("sttsdaftar"); // NOI18N
        sttsdaftar.setPreferredSize(new java.awt.Dimension(90, 23));
        sttsdaftar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sttsdaftarActionPerformed(evt);
            }
        });
        panelGlass5.add(sttsdaftar);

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
                File g = new File("file2.css");            
                BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                bg.write(
                        ".isi td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                        ".isi2 td{font: 11px tahoma;height:12px;background: #ffffff;color:#323232;}"+                    
                        ".isi3 td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                        ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
                );
                bg.close();

                File f;            
                BufferedWriter bw; 

                pilihan = (String)JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (CSV)","Laporan 4 (Jasper)"},"Laporan 1 (HTML)");
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                            htmlContent = new StringBuilder();
                            htmlContent.append(                             
                                "<tr class='isi'>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'>No</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>No Rawat</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Nama Pasien</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Cara Bayar</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Nama Poli</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Jam Daftar</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Dokter</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Status Daftar</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Cara Daftar</td>"+
                                "</tr>"
                            ); 
                            for(i=0;i<tabMode.getRowCount();i++){  
                                htmlContent.append(                             
                                    "<tr class='isi'>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,0)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,1)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,2)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,3)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,4)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,5)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,6)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,7)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,8)+"</td>"+
                                    "</tr>"
                                ); 
                            }            

                            f = new File("PoliPagi.html");            
                            bw = new BufferedWriter(new FileWriter(f));            
                            bw.write("<html>"+
                                        "<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" /></head>"+
                                        "<body>"+
                                            "<table width='1900px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                                "<tr class='isi2'>"+
                                                    "<td valign='top' align='center'>"+
                                                        "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                        akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                                        akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
//                                                        "<font size='2' face='Tahoma'>STOK AKHIR FARMASI TAHUN "+ThnCari.getSelectedItem()+" BULAN "+BlnCari.getSelectedItem()+"<br><br></font>"+        
                                                    "</td>"+
                                               "</tr>"+
                                            "</table>"+
                                            "<table width='1900px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                                htmlContent.toString()+
                                            "</table>"+
                                        "</body>"+                   
                                     "</html>"
                            );

                            bw.close();                         
                            Desktop.getDesktop().browse(f.toURI());
                        break;
                    case "Laporan 2 (WPS)":
                            htmlContent = new StringBuilder();
                            htmlContent.append(                             
                                "<tr class='isi'>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'>No</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>No Rawat</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Nama Pasien</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Cara Bayar</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Stock Akhir</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Nama Poli</td>"+
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Jam Daftar</td>"+    
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Dokter</td>"+    
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Status Daftar</td>"+    
                                    "<td valign='middle' bgcolor='#FFFAFA' align='center' width='190px'>Cara Daftar</td>"+    
                                "</tr>"
                            ); 
                            for(i=0;i<tabMode.getRowCount();i++){  
                                htmlContent.append(                             
                                    "<tr class='isi'>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,0)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,1)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,2)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,3)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,4)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,5)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,6)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,7)+"</td>"+
                                        "<td valign='top'>"+tabMode.getValueAt(i,8)+"</td>"+
                                    "</tr>"
                                ); 
                            }              

                            f = new File("PoliPagi.wps");            
                            bw = new BufferedWriter(new FileWriter(f));            
                            bw.write("<html>"+
                                        "<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" /></head>"+
                                        "<body>"+
                                            "<table width='1900px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                                "<tr class='isi2'>"+
                                                    "<td valign='top' align='center'>"+
                                                        "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                        akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                                        akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
//                                                        "<font size='2' face='Tahoma'>STOK AKHIR FARMASI TAHUN "+ThnCari.getSelectedItem()+" BULAN "+BlnCari.getSelectedItem()+"<br><br></font>"+        
                                                    "</td>"+
                                               "</tr>"+
                                            "</table>"+
                                            "<table width='1900px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                                htmlContent.toString()+
                                            "</table>"+
                                        "</body>"+                   
                                     "</html>"
                            );

                            bw.close();                         
                            Desktop.getDesktop().browse(f.toURI());
                        break;
                    case "Laporan 3 (CSV)":
                            htmlContent = new StringBuilder();
                            htmlContent.append(         
                                    "\"No\";\"No Rawat\";"+
                                    "\"Nama Pasien\";\"Cara Bayar\";"+
                                    "\"Nama Poli\";\"Jam Daftar\";"+
                                    "\"Dokter\";\"Status Daftar\";"+
                                    "\"Cara Daftar\"\n");
                            for(i=0;i<tabMode.getRowCount();i++){  
                                htmlContent.append(      
                                    "\""+tabMode.getValueAt(i,0)+"\";"+
                                    "\""+tabMode.getValueAt(i,1)+"\";"+
                                    "\""+tabMode.getValueAt(i,2)+"\";"+
                                    "\""+tabMode.getValueAt(i,3)+"\";"+
                                    "\""+tabMode.getValueAt(i,4)+"\";"+
                                    "\""+tabMode.getValueAt(i,5)+"\";"+
                                    "\""+tabMode.getValueAt(i,6)+"\";"+
                                    "\""+tabMode.getValueAt(i,7)+"\";"+
                                    "\""+tabMode.getValueAt(i,8)+"\"\n"
                                ); 
                            }            

                            f = new File("PoliPagi.csv");            
                            bw = new BufferedWriter(new FileWriter(f));            
                            bw.write(htmlContent.toString());

                            bw.close();                         
                            Desktop.getDesktop().browse(f.toURI());
                        break; 
                        case "Laporan 4 (Jasper)":
                            Map<String, Object> param = new HashMap<>();         
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());   
                            param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem());   
                            param.put("tanggal",Tgl2.getDate());  
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));  
                            Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                            for(int r=0;r<tabMode.getRowCount();r++){ 
                                if(!tbBangsal.getValueAt(r,0).toString().contains(">>")){
                                    Sequel.menyimpan("temporary","'"+r+"','"+
                                                    tabMode.getValueAt(r,0).toString()+"','"+
                                                    tabMode.getValueAt(r,1).toString()+"','"+
                                                    tabMode.getValueAt(r,2).toString()+"','"+
                                                    tabMode.getValueAt(r,3).toString()+"','"+
                                                    tabMode.getValueAt(r,4).toString()+"','"+
                                                    tabMode.getValueAt(r,5).toString()+"','"+
                                                    tabMode.getValueAt(r,6).toString()+"','"+
                                                    tabMode.getValueAt(r,7).toString()+"','"+
                                                    tabMode.getValueAt(r,8).toString()+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Rekap Nota Pembayaran");
                                }                    
                            }

                            Valid.MyReportqry("rptPoliPagi.jasper","report","::[ Report Data Poli Pagi ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
                        break;
                }                 
            } catch (Exception e) {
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

    private void sttsdaftarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sttsdaftarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sttsdaftarActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgPoliPagi dialog = new DlgPoliPagi(new javax.swing.JFrame(), true);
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
    private widget.Label label12;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.ComboBox sttsdaftar;
    private widget.Table tbBangsal;
    // End of variables declaration//GEN-END:variables

    public void tampil(){        
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode);
            if (sttsdaftar.getSelectedItem().equals("Lama")) {
                pstindakan.setString(1, "Lama");
                pstindakan.setString(2, "Lama");
                pstindakan.setString(3, Valid.SetTgl(Tgl1.getSelectedItem() + ""));
                pstindakan.setString(4, Valid.SetTgl(Tgl2.getSelectedItem() + ""));
            } else if (sttsdaftar.getSelectedItem().equals("Baru")) {
                pstindakan.setString(1, "Baru");
                pstindakan.setString(2, "Baru");
                pstindakan.setString(3, Valid.SetTgl(Tgl1.getSelectedItem() + ""));
                pstindakan.setString(4, Valid.SetTgl(Tgl2.getSelectedItem() + ""));
            } else {
                pstindakan.setString(1, "Semua");
                pstindakan.setString(2, "Semua");
                pstindakan.setString(3, Valid.SetTgl(Tgl1.getSelectedItem() + ""));
                pstindakan.setString(4, Valid.SetTgl(Tgl2.getSelectedItem() + ""));
            }
            rstindakan=pstindakan.executeQuery();
            i=1;
            while(rstindakan.next()){
                tabMode.addRow(new Object[]{
                    i,rstindakan.getString(1),rstindakan.getString(2),rstindakan.getString(3),rstindakan.getString(4),
                    rstindakan.getString(5),rstindakan.getString(6),rstindakan.getString(7),rstindakan.getString(8),rstindakan.getString(9)
                });
                i++;                    
            }
            LCount.setText(""+tabMode.getRowCount());
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }

}
