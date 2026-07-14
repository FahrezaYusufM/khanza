/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package keuangan;

//import com.mysql.jdbc.CallableStatement;
import java.sql.CallableStatement;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.DecimalFormat;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;

/**
 *
 * @author firka
 */
public class DlgJaspel extends javax.swing.JDialog {
    private final DefaultTableModel tabBPJS,tabTunai,tabTunaiFarm,tabTunaiLab,tabTunaiRad,tabAkomodasi;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private String Tgl1;
    private Connection  koneksi=koneksiDB.condb();
    private List<String> Listjmralan = new ArrayList<>();
    private List<String> Listjmranap = new ArrayList<>();
    private List<String> Listjmlab = new ArrayList<>();
    private List<String> Listjmrad = new ArrayList<>();
    private List<String> Listjmoperasi = new ArrayList<>();
    private CallableStatement ps,ps2,ps3,psjmralan,psjmranap,psjmlab,psjmrad,psjmoperasi;
    private ResultSet rs,rs2,rs3,rsjmralan,rsjmranap,rsjmlab,rsjmrad,rsjmoperasi;
    private String sql,asetDokter = "tabTunai.setRowCount(0);\n" +
"            while(rs.next()){\n" +
"                NumberFormat formatter = new DecimalFormat(\"#,###\");\n" +
"            tabTunai.addRow(new String[]{\n" +
"                rs.getString(\"tanggal\"),rs.getString(\"no_rawat\"),rs.getString(\"no_rkm_medis\"),rs.getString(\"nm_pasien\"),\n" +
"                    rs.getString(\"status_lanjut\"),\n" +
"                    formatter.format(rs.getDouble(\"Sarana\")),\n" +
"                    formatter.format(rs.getDouble(\"JasaPelayanan\")),\n" +
"                    formatter.format(rs.getDouble(\"TakLangsung\")),\n" +
"                    formatter.format(rs.getDouble(\"Struktural\")),\n" +
"                    formatter.format(rs.getDouble(\"JasaMedis\")),\n" +
"                    formatter.format(rs.getDouble(\"Keperawatan\")),\n" +
"                    formatter.format(rs.getDouble(\"Sekretariat\")),\n" +
"                    formatter.format(rs.getDouble(\"JangMed\")),\n" +
"                    formatter.format(rs.getDouble(\"Pelayanan\"))\n" +
"                });\n" +
"            }";
    private DecimalFormat desimalFormat;
    private int total;
    
   
    /**
     * Creates new form DlgJaspel
     */
    public DlgJaspel(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        
        tabBPJS=new DefaultTableModel(null,new Object[]{
                "TINDAKAN MEDIK","PENDAPATAN","SARANA (65%)","JASPEL (35%)","STRUKTURAL (14.25%)","JASA MEDIK (40%)",
            "KEPERAWATAN (25.24%)","TL (37%)",
            "SEKRETARIAT (7.14%)","PENUNJANG (10%)","PELAYANAN (3.33%)"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        bpjsBesaran.setModel(tabBPJS);
        bpjsBesaran.setPreferredScrollableViewportSize(new Dimension(800,800));
        bpjsBesaran.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 11; i++) {
            TableColumn column = bpjsBesaran.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(85);
            }else if(i==1){
                column.setPreferredWidth(95);
            }else if(i==2){
                column.setPreferredWidth(95);
            }else if(i==3){
                column.setPreferredWidth(95);
            }else if(i==4){
                column.setPreferredWidth(95);
            }else if(i==5){
                column.setPreferredWidth(95);
            }else if(i==6){
                column.setPreferredWidth(95);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(95);
            }else if(i==9){
                column.setPreferredWidth(95);
            }else if(i==10){
                column.setPreferredWidth(95);
//            }else if(i==11){
//                column.setPreferredWidth(65);
//            }else if(i==12){
//                column.setPreferredWidth(65);
//            }else if(i==13){
//                column.setPreferredWidth(65);
            }
        }
//        bpjsLab.setModel(tabBPJS);
//        bpjsLab.setPreferredScrollableViewportSize(new Dimension(800,800));
//        bpjsLab.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
//
//        for (int i = 0; i < 13; i++) {
//            TableColumn column = bpjsLab.getColumnModel().getColumn(i);
//            if(i==0){
//                column.setPreferredWidth(120);
//            }else if(i==1){
//                column.setPreferredWidth(85);
//            }else if(i==2){
//                column.setPreferredWidth(150);
//            }else if(i==3){
//                column.setPreferredWidth(250);
//            }else if(i==4){
//                column.setPreferredWidth(65);
//            }else if(i==5){
//                column.setPreferredWidth(100);
//            }else if(i==6){
//                column.setPreferredWidth(65);
//            }else if(i==7){
//                column.setPreferredWidth(65);
//            }else if(i==8){
//                column.setPreferredWidth(65);
//            }else if(i==9){
//                column.setPreferredWidth(65);
//            }else if(i==10){
//                column.setPreferredWidth(65);
//            }else if(i==11){
//                column.setPreferredWidth(65);
//            }else if(i==12){
//                column.setPreferredWidth(65);
//            }else if(i==12){
//                column.setPreferredWidth(65);
//            }
//        }
//        bpjsRad.setModel(tabBPJS);
//        bpjsRad.setPreferredScrollableViewportSize(new Dimension(800,800));
//        bpjsRad.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
//
//        for (int i = 0; i < 13; i++) {
//            TableColumn column = bpjsRad.getColumnModel().getColumn(i);
//            if(i==0){
//                column.setPreferredWidth(120);
//            }else if(i==1){
//                column.setPreferredWidth(85);
//            }else if(i==2){
//                column.setPreferredWidth(150);
//            }else if(i==3){
//                column.setPreferredWidth(250);
//            }else if(i==4){
//                column.setPreferredWidth(65);
//            }else if(i==5){
//                column.setPreferredWidth(100);
//            }else if(i==6){
//                column.setPreferredWidth(65);
//            }else if(i==7){
//                column.setPreferredWidth(65);
//            }else if(i==8){
//                column.setPreferredWidth(65);
//            }else if(i==9){
//                column.setPreferredWidth(65);
//            }else if(i==10){
//                column.setPreferredWidth(65);
//            }else if(i==11){
//                column.setPreferredWidth(65);
//            }else if(i==12){
//                column.setPreferredWidth(65);
//            }else if(i==13){
//                column.setPreferredWidth(65);
//            }
//        }
//        bpjsFarmasi.setModel(tabBPJS);
//        bpjsFarmasi.setPreferredScrollableViewportSize(new Dimension(800,800));
//        bpjsFarmasi.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
//
//        for (int i = 0; i < 13; i++) {
//            TableColumn column = bpjsFarmasi.getColumnModel().getColumn(i);
//            if(i==0){
//                column.setPreferredWidth(120);
//            }else if(i==1){
//                column.setPreferredWidth(85);
//            }else if(i==2){
//                column.setPreferredWidth(150);
//            }else if(i==3){
//                column.setPreferredWidth(250);
//            }else if(i==4){
//                column.setPreferredWidth(65);
//            }else if(i==5){
//                column.setPreferredWidth(100);
//            }else if(i==6){
//                column.setPreferredWidth(65);
//            }else if(i==7){
//                column.setPreferredWidth(65);
//            }else if(i==8){
//                column.setPreferredWidth(65);
//            }else if(i==9){
//                column.setPreferredWidth(65);
//            }else if(i==10){
//                column.setPreferredWidth(65);
//            }else if(i==11){
//                column.setPreferredWidth(65);
//            }else if(i==12){
//                column.setPreferredWidth(65);
//            }else if(i==13){
//                column.setPreferredWidth(65);
//            }
//        }
        tabTunai=new DefaultTableModel(null,new Object[]{
                "Kode","Nama Tindakan","TotalBiaya","Sarana","Jasa Pelayanan","Jasa Tak Langsung",
            "Struktural","JasaMedik","Keperawatan","Sekretariat","Penunjang","Pelayanan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tunaiBesaran.setModel(tabTunai);
        tunaiBesaran.setDefaultRenderer(Object.class, new CellRenderer());
        tunaiBesaran.setPreferredScrollableViewportSize(new Dimension(800,800));
        tunaiBesaran.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 11; i++) {
            TableColumn column = tunaiBesaran.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(250);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(65);
            }else if(i==11){
                column.setPreferredWidth(65);
            }
        }
        tabTunaiLab=new DefaultTableModel(null,new Object[]{
                 "Kode","Nama Tindakan","TotalBiaya","Sarana","Jasa Pelayanan","Jasa Tak Langsung",
            "Struktural","JasaMedik","Keperawatan","Sekretariat","Penunjang","Pelayanan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        TunaiLab.setModel(tabTunaiLab);
        TunaiLab.setDefaultRenderer(Object.class, new CellRenderer());
        TunaiLab.setPreferredScrollableViewportSize(new Dimension(800,800));
        TunaiLab.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 11; i++) {
            TableColumn column = TunaiLab.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(250);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(65);
            }else if(i==11){
                column.setPreferredWidth(65);
            }
        }    
        tabTunaiRad=new DefaultTableModel(null,new Object[]{
                "Kode","Nama Tindakan","TotalBiaya","Sarana","Jasa Pelayanan","Jasa Tak Langsung",
            "Struktural","JasaMedik","Keperawatan","Sekretariat","Penunjang","Pelayanan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        TunaiRad.setModel(tabTunaiRad);
        TunaiRad.setDefaultRenderer(Object.class, new CellRenderer());
        TunaiRad.setPreferredScrollableViewportSize(new Dimension(800,800));
        TunaiRad.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

         for (int i = 0; i < 11; i++) {
            TableColumn column = TunaiRad.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(250);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(65);
            }else if(i==11){
                column.setPreferredWidth(65);
            }
        }    
        tabTunaiFarm=new DefaultTableModel(null,new Object[]{
                "Tanggal","No Rawat","NoRM","Nama Pasien","SttsPeriksa","TotalBiaya","Sarana","Jasa Pelayanan","Jasa Tak Langsung",
            "Struktural","JasaMedik","Keperawatan","Sekretariat","Penunjang","Pelayanan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        TunaiFarmasi.setModel(tabTunaiFarm);
        TunaiFarmasi.setPreferredScrollableViewportSize(new Dimension(800,800));
        TunaiFarmasi.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 14; i++) {
            TableColumn column = TunaiFarmasi.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(100);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(250);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(65);
            }else if(i==11){
                column.setPreferredWidth(65);
            }else if(i==12){
                column.setPreferredWidth(65);
            }else if(i==13){
                column.setPreferredWidth(65);
            }else if(i==14){
                column.setPreferredWidth(65);
            }
        }
        tabAkomodasi=new DefaultTableModel(null,new Object[]{
               "Nama Bangsal","TotalBiaya","Sarana","Jasa Pelayanan","Jasa Tak Langsung",
            "Struktural","JasaMedik","Keperawatan","Sekretariat","Penunjang","Pelayanan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbTunaiAkm.setModel(tabAkomodasi);
        tbTunaiAkm.setDefaultRenderer(Object.class, new CellRenderer());
        tbTunaiAkm.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbTunaiAkm.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 10; i++) {
            TableColumn column = tbTunaiAkm.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(200);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(65);
            }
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

        internalFrame1 = new widget.InternalFrame();
        panelGlass1 = new widget.panelGlass();
        tabJP = new widget.TabPane();
        Tunai = new widget.TabPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        tunaiBesaran = new widget.Table();
        jScrollPane6 = new javax.swing.JScrollPane();
        TunaiLab = new widget.Table();
        jScrollPane7 = new javax.swing.JScrollPane();
        TunaiRad = new widget.Table();
        jScrollPane8 = new javax.swing.JScrollPane();
        TunaiFarmasi = new widget.Table();
        jScrollPane10 = new javax.swing.JScrollPane();
        tbTunaiAkm = new widget.Table();
        tabBpjs = new widget.TabPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        bpjsBesaran = new widget.Table();
        panelGlass2 = new widget.panelGlass();
        tanggal1 = new widget.Tanggal();
        label1 = new widget.Label();
        tanggal2 = new widget.Tanggal();
        cmbRwt = new widget.ComboBox();
        button2 = new widget.Button();
        txtKoreksi = new widget.TextBox();
        btnCetak = new widget.Button();
        panelisi1 = new widget.panelisi();
        button1 = new widget.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "..:: Perhitungan Jaspel Besaran ::..", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 11))); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout());

        panelGlass1.setLayout(new java.awt.BorderLayout());

        tunaiBesaran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tunaiBesaran);

        Tunai.addTab("Jasa Medis", jScrollPane1);

        TunaiLab.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane6.setViewportView(TunaiLab);

        Tunai.addTab("Lab", jScrollPane6);

        TunaiRad.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane7.setViewportView(TunaiRad);

        Tunai.addTab("Radiologi", jScrollPane7);

        TunaiFarmasi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane8.setViewportView(TunaiFarmasi);

        Tunai.addTab("Farmasi", jScrollPane8);

        tbTunaiAkm.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane10.setViewportView(tbTunaiAkm);

        Tunai.addTab("Akomodasi", jScrollPane10);

        tabJP.addTab("Tunai", Tunai);

        bpjsBesaran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(bpjsBesaran);

        tabBpjs.addTab("Besaran", jScrollPane2);

        tabJP.addTab("BPJS", tabBpjs);

        panelGlass1.add(tabJP, java.awt.BorderLayout.CENTER);

        internalFrame1.add(panelGlass1, java.awt.BorderLayout.CENTER);

        tanggal1.setDisplayFormat("dd-MM-yyyy");
        panelGlass2.add(tanggal1);

        label1.setText("s/d");
        panelGlass2.add(label1);

        tanggal2.setDisplayFormat("dd-MM-yyyy");
        panelGlass2.add(tanggal2);

        cmbRwt.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ralan", "Ranap" }));
        cmbRwt.setPreferredSize(new java.awt.Dimension(65, 24));
        panelGlass2.add(cmbRwt);

        button2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        button2.setPreferredSize(new java.awt.Dimension(45, 32));
        button2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button2ActionPerformed(evt);
            }
        });
        panelGlass2.add(button2);

        txtKoreksi.setPreferredSize(new java.awt.Dimension(55, 24));
        panelGlass2.add(txtKoreksi);

        btnCetak.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/print.png"))); // NOI18N
        btnCetak.setText("Cetak");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });
        btnCetak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCetakKeyPressed(evt);
            }
        });
        panelGlass2.add(btnCetak);

        panelisi1.setMinimumSize(new java.awt.Dimension(98, 24));
        panelisi1.setPreferredSize(new java.awt.Dimension(200, 24));

        javax.swing.GroupLayout panelisi1Layout = new javax.swing.GroupLayout(panelisi1);
        panelisi1.setLayout(panelisi1Layout);
        panelisi1Layout.setHorizontalGroup(
            panelisi1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 198, Short.MAX_VALUE)
        );
        panelisi1Layout.setVerticalGroup(
            panelisi1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 22, Short.MAX_VALUE)
        );

        panelGlass2.add(panelisi1);

        button1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/101.png"))); // NOI18N
        button1.setText("Keluar");
        button1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button1ActionPerformed(evt);
            }
        });
        panelGlass2.add(button1);

        internalFrame1.add(panelGlass2, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public class CellRenderer extends DefaultTableCellRenderer {

    private static final long serialVersionUID = 1L;

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row,
            int column) {
        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        int i;
        DefaultTableCellRenderer kanan = new DefaultTableCellRenderer();
        DefaultTableCellRenderer tengah = new DefaultTableCellRenderer();
        kanan.setFont(this.getFont().deriveFont(Font.BOLD));
        kanan.setHorizontalAlignment(JLabel.RIGHT);
        tengah.setHorizontalAlignment(JLabel.CENTER);
       for(i=2;i<12;i++){      
            tunaiBesaran.getColumnModel().getColumn(i).setCellRenderer(kanan);
            TunaiLab.getColumnModel().getColumn(i).setCellRenderer(kanan);
            TunaiRad.getColumnModel().getColumn(i).setCellRenderer(kanan);
            TunaiFarmasi.getColumnModel().getColumn(i).setCellRenderer(kanan);
//            tbTunaiAkm.getColumnModel().getColumn(i).setCellRenderer(kanan);
            }
//        for(i=1;i<10;i++){
//            tbTunaiAkm.getColumnModel().getColumn(i).setCellRenderer(kanan);
//            }
            tunaiBesaran.getColumnModel().getColumn(0).setCellRenderer(tengah);
            tunaiBesaran.getColumnModel().getColumn(2).setCellRenderer(kanan);
            TunaiLab.getColumnModel().getColumn(0).setCellRenderer(tengah);
            TunaiLab.getColumnModel().getColumn(2).setCellRenderer(kanan);
            TunaiRad.getColumnModel().getColumn(0).setCellRenderer(tengah);
            TunaiRad.getColumnModel().getColumn(2).setCellRenderer(kanan);
            TunaiFarmasi.getColumnModel().getColumn(0).setCellRenderer(tengah);
            TunaiFarmasi.getColumnModel().getColumn(2).setCellRenderer(kanan);
//            tbTunaiAkm.getColumnModel().getColumn(0).setCellRenderer(tengah);
//            tbTunaiAkm.getColumnModel().getColumn(2).setCellRenderer(kanan);
        
        return this;
    }
    }
/* Class JMDOKTER */
  
        
   public int jumlah_total(){
    if (Tunai.getSelectedIndex()==0&&cmbRwt.getSelectedIndex()==0){
      for(int i = 0; i < tunaiBesaran.getRowCount(); i++){
        int Amount = Integer.parseInt(tunaiBesaran.getValueAt(i, 7)+"");
        total = Amount+total;
        }
   }else if (Tunai.getSelectedIndex()==0&&cmbRwt.getSelectedIndex()==1){
      for(int i = 0; i < tunaiBesaran.getRowCount(); i++){
        int Amount = Integer.parseInt(tunaiBesaran.getValueAt(i, 7)+"");
        total = Amount+total;
        }
   }else if (Tunai.getSelectedIndex()==1&&cmbRwt.getSelectedIndex()==0){
      for(int i = 0; i < TunaiLab.getRowCount(); i++){
        int Amount = Integer.parseInt(TunaiLab.getValueAt(i, 7)+"");
        total = Amount+total;
        }
   }else if (Tunai.getSelectedIndex()==1&&cmbRwt.getSelectedIndex()==1){
      for(int i = 0; i < TunaiLab.getRowCount(); i++){
        int Amount = Integer.parseInt(TunaiLab.getValueAt(i, 7)+"");
        total = Amount+total;
        }
   }else if (Tunai.getSelectedIndex()==2&&cmbRwt.getSelectedIndex()==0){
      for(int i = 0; i < TunaiRad.getRowCount(); i++){
        int Amount = Integer.parseInt(TunaiRad.getValueAt(i, 7)+"");
        total = Amount+total;
        }
   }if (Tunai.getSelectedIndex()==2&&cmbRwt.getSelectedIndex()==1){
      for(int i = 0; i < TunaiRad.getRowCount(); i++){
        int Amount = Integer.parseInt(TunaiRad.getValueAt(i, 7)+"");
        total = Amount+total;
        }
   }else if (Tunai.getSelectedIndex()==3&&cmbRwt.getSelectedIndex()==0){
      for(int i = 0; i < TunaiFarmasi.getRowCount(); i++){
        int Amount = Integer.parseInt(TunaiFarmasi.getValueAt(i, 7)+"");
        total = Amount+total;
        }
   }else if (Tunai.getSelectedIndex()==3&&cmbRwt.getSelectedIndex()==1){
      for(int i = 0; i < TunaiFarmasi.getRowCount(); i++){
        int Amount = Integer.parseInt(TunaiFarmasi.getValueAt(i, 7)+"");
        total = Amount+total;
        }
   }
    return total;
    }
    class DokterJM{
        String  kategori, nmDokter, nmTindakan;
        int jml;
        double jasaMedis;

    public DokterJM( String nmDokter,String kategori, String nmTindakan, int jml, double jasaMedis) {
        this.kategori = kategori;
        this.nmDokter = nmDokter;
        this.nmTindakan = nmTindakan;
        this.jml = jml;
        this.jasaMedis = jasaMedis;
        }
    }
   public void executeProcedure(Connection koneksi, String prosedur, String kategori, String tanggal, Double koreksi){
       CallableStatement stmt = null;
       ResultSet rsstmt;
       try {
            String sql = "{call " + prosedur + "(?, ?)}"; // Adjust this according to the procedure's signature
            stmt = koneksi.prepareCall(sql);
            stmt.execute();
            rsstmt = stmt.getResultSet();
//            while(rsstmt.next()) {
//                String namaDokter = rsstmt.getString("nama_dokter");
//                DokterJM d = new DokterJM(namaDokter, kategori, rsstmt.getString("tindakan_medis"), 
//                        rsstmt.getInt("jumlah"), rsstmt.getDouble("jasa_medis"));

//                 Masukkan ke dalam struktur Map (dokterJM -> kategori -> daftar tindakan)
//                dokterMap.computeIfAbsent(namaDokter, k -> new LinkedHashMap<>())
//                         .computeIfAbsent(kategori, k -> new ArrayList<>())
//                         .add(d);
//            }
            stmt.setString(1, tanggal); 
            stmt.setDouble(2, koreksi);            
            System.out.println("Stored procedure berhasil.");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Clean up resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
   }
   
   private void tampil_bpjs(){
//       (Connection koneksi, String proc, String kategori, String tanggal, Double koreksi)
       try{
            Tgl1= dateFormat.format(tanggal1.getSelectedItem());
             String[][] procedures = {
                {"CALL bpjs_jm_ralan(?,?)", "Rawat Jalan",Tgl1,txtKoreksi.getText()},
                {"CALL bpjs_jm_ranap(?,?)", "Rawat Inap",Tgl1,txtKoreksi.getText()},
                {"CALL bpjs_jm_lab(?,?)", "Lab",Tgl1,txtKoreksi.getText()},
                {"CALL bpjs_jm_operasi(?,?)", "Operasi",Tgl1,txtKoreksi.getText()},
                {"CALL bpjs_jm_rad(?,?)", "Radiologi",Tgl1,txtKoreksi.getText()}                   
            };
             for (String[] proc : procedures) {
                executeProcedure(koneksi, proc[0], proc[1], proc[2], Double.valueOf(proc[3]));
            }  
       }catch(Exception e){
           System.out.println(e.getMessage());
       }
   }
   
   
    private void tampil_tunai(){
        // "Tanggal","No Rawat","NoRM","Nama Pasien","SttsPeriksa","Sarana","Jasa Pelayanan","Jasa Tak Langsung",
  //          "Struktural","JasaMedik","Keperawatan","Sekretariat","Penunjang","Pelayanan"
        
            if(Tunai.getSelectedIndex()==0&&cmbRwt.getSelectedIndex()==0){
            sql="{CALL tunai_dokter_ralan(?,?)}";    
            }else if(Tunai.getSelectedIndex()==0&&cmbRwt.getSelectedIndex()==1){
            sql="{CALL tunai_dokter_ranap(?,?)}";
            }else if(Tunai.getSelectedIndex()==1&&cmbRwt.getSelectedIndex()==0){
            sql="{CALL tunai_ralan_lab(?,?)}";
            }else if(Tunai.getSelectedIndex()==1&&cmbRwt.getSelectedIndex()==1){
            sql="{CALL tunai_ranap_lab(?,?)}";
            }else if(Tunai.getSelectedIndex()==2&&cmbRwt.getSelectedIndex()==0){
            sql="{CALL tunai_ralan_rad(?,?)}";
            }else if(Tunai.getSelectedIndex()==2&&cmbRwt.getSelectedIndex()==1){
            sql="{CALL tunai_ranap_rad(?,?)}";
            }else if(Tunai.getSelectedIndex()==3&&cmbRwt.getSelectedIndex()==0){
            sql="{CALL tunai_obat_ralan(?,?)}";
            }else if(Tunai.getSelectedIndex()==3&&cmbRwt.getSelectedIndex()==1){
            sql="{CALL tunai_obat_ranap(?,?)}";
            }else if(Tunai.getSelectedIndex()==4&&cmbRwt.getSelectedIndex()==0){
//                String a = tanggal1.getSelectedItem().toString().substring(3, 5);
                
   //         JOptionPane.showMessageDialog(null, "Hanya untuk Rawat Inap ");
            }else if(Tunai.getSelectedIndex()==4&&cmbRwt.getSelectedIndex()==1){
            sql="{CALL tunai_akomodasi(?,?)}";
            }
            try{
            ps=koneksi.prepareCall(sql);
            ps.setString(1, Valid.SetTgl(tanggal1.getSelectedItem()+""));
            ps.setString(2, Valid.SetTgl(tanggal2.getSelectedItem()+""));
            ps.execute();
            rs=ps.getResultSet();
            if(Tunai.getSelectedIndex()==0&&cmbRwt.getSelectedIndex()==0){
            tabTunai.setRowCount(0);
//            tabTunai.addRow(new Object[]{
//                "--","@LAPORAN JASA MEDIK TUNAI","--","--","--","--","--",
//                "--","--","--","--","--"
//                });
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabTunai.addRow(new String[]{
                rs.getString("kd_jenis_prw"),rs.getString("nm_perawatan"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
//            int tot = jumlah_total();
//            tabTunai.addRow(new Object[]{
//                "--","TOTAL","","","","","",
//                formatter.format(tot),"--","--","--","--"
//                });
            }else if(Tunai.getSelectedIndex()==0&&cmbRwt.getSelectedIndex()==1){
                tabTunai.setRowCount(0);
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabTunai.addRow(new String[]{
                rs.getString("kd_jenis_prw"),rs.getString("nm_perawatan"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabTunai.addRow(new Object[]{
                "--","TOTAL","--","--","--","--","--",
                formatter.format(tot),"--","--","--","--"
                });
            }else if(Tunai.getSelectedIndex()==1&&cmbRwt.getSelectedIndex()==0){
            tabTunaiLab.setRowCount(0);
//            tabTunai.addRow(new Object[]{
//                "--","@LAPORAN JASA MEDIK TUNAI","--","--","--","--","--",
//                "--","--","--","--","--"
//                });
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabTunaiLab.addRow(new String[]{
                rs.getString("kd_jenis_prw"),rs.getString("nm_perawatan"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabTunaiLab.addRow(new Object[]{
                "--","TOTAL","","","","","",
                formatter.format(tot),"--","--","--","--"
                });
            }else if(Tunai.getSelectedIndex()==1&&cmbRwt.getSelectedIndex()==1){
                tabTunaiLab.setRowCount(0);
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabTunaiLab.addRow(new String[]{
                rs.getString("kd_jenis_prw"),rs.getString("nm_perawatan"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabTunaiLab.addRow(new Object[]{
                "--","TOTAL","--","--","--","--","--",
                formatter.format(tot),"--","--","--","--"
                });
            }else if(Tunai.getSelectedIndex()==2&&cmbRwt.getSelectedIndex()==0){
            tabTunaiRad.setRowCount(0);
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabTunaiRad.addRow(new String[]{
                rs.getString("kd_jenis_prw"),rs.getString("nm_perawatan"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabTunaiRad.addRow(new Object[]{
                "--","TOTAL","--","--","--","--","--",
                formatter.format(tot),"--","--","--","--"
                });
            }else if(Tunai.getSelectedIndex()==2&&cmbRwt.getSelectedIndex()==1){
            tabTunaiRad.setRowCount(0);
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabTunaiRad.addRow(new String[]{
                rs.getString("kd_jenis_prw"),rs.getString("nm_perawatan"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabTunaiRad.addRow(new Object[]{
                "--","TOTAL","--","--","--","--","--",
                formatter.format(tot),"--","--","--","--"
                });
            }else if(Tunai.getSelectedIndex()==3&&cmbRwt.getSelectedIndex()==0){
            tabTunaiFarm.setRowCount(0);
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabTunaiFarm.addRow(new String[]{
                rs.getString("kd_jenis_prw"),rs.getString("nm_perawatan"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabTunaiFarm.addRow(new Object[]{
                "--","TOTAL","--","--","--","--","--",
                formatter.format(tot),"--","--","--","--"
                });
            }else if(Tunai.getSelectedIndex()==3&&cmbRwt.getSelectedIndex()==1){
            tabTunaiFarm.setRowCount(0);
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabTunaiFarm.addRow(new String[]{
                rs.getString("kd_jenis_prw"),rs.getString("nm_perawatan"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabTunaiFarm.addRow(new Object[]{
                "--","TOTAL","--","--","--","--","--",
                formatter.format(tot),"--","--","--","--"
                });
            }else if(Tunai.getSelectedIndex()==4&&cmbRwt.getSelectedIndex()==0){
            tabAkomodasi.setRowCount(0);
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabAkomodasi.addRow(new String[]{
                rs.getString("nm_bangsal"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabAkomodasi.addRow(new Object[]{
                "--","TOTAL","--","--","--","--","--",
                formatter.format(tot),"--","--","--","--"
                });
            }else if(Tunai.getSelectedIndex()==4&&cmbRwt.getSelectedIndex()==1){
            tabAkomodasi.setRowCount(0);
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("####");
            tabAkomodasi.addRow(new String[]{
                rs.getString("nm_bangsal"),
                    formatter.format(rs.getDouble("TotalBiaya")),
                    formatter.format(rs.getDouble("Sarana")),
                    formatter.format(rs.getDouble("JasaPelayanan")),
                    formatter.format(rs.getDouble("TakLangsung")),
                    formatter.format(rs.getDouble("Struktural")),
                    formatter.format(rs.getDouble("JasaMedis")),
                    formatter.format(rs.getDouble("Keperawatan")),
                    formatter.format(rs.getDouble("Sekretariat")),
                    formatter.format(rs.getDouble("JangMed")),
                    formatter.format(rs.getDouble("Pelayanan"))
                });
            };    
            NumberFormat formatter = new DecimalFormat("#,###");
            int tot = jumlah_total();
            tabAkomodasi.addRow(new Object[]{
                "--","TOTAL","--","--","--","--","--",
                formatter.format(tot),"--","--","--","--"
                });
            }
        }catch(Exception e){
            System.out.println("Error Tampil : "+e.getMessage());
        }
           
    }
    
    private void tampil_bpjs_besaran_ralan(){
        double pendapatan,sarana,jaspel,struktural,JM,keperawatan,TL,sekretariat,pelayanan,penunjang;
//        "TINDAKAN MEDIK","PENDAPATAN","SARANA (65%)","JASPEL (35%)","STRUKTURAL (14.25%)","JASA MEDIK (40%)",
//            "KEPERAWATAN (25.24%)","TL (37%)",
//            "SEKRETARIAT (7.14%)","PENUNJANG (10%)","PELAYANAN (3.33%)"
        try{
            ps=koneksi.prepareCall("{CALL bpjs_rekap_besaran_ralan(?,?)}");
            ps.setString(1, Valid.SetTgl(tanggal1.getSelectedItem()+""));
            ps.setString(2, Integer.toString(0));
            ps.execute();
            rs=ps.getResultSet();
            while(rs.next()){
                NumberFormat formatter = new DecimalFormat("#,###");
                pendapatan = rs.getDouble("biayatindakanSetelahKonversi");
                sarana = pendapatan*0.65;
                jaspel = pendapatan*0.35;
                struktural = jaspel*0.1429;
                JM = jaspel*0.4;
                keperawatan = jaspel*0.2524;
                TL = 0;
                sekretariat = jaspel*0.0714;
                pelayanan = jaspel*0.0333;
                penunjang = jaspel*0.1;
            tabBPJS.addRow(new String[]{
                "TIND. RALAN",formatter.format(pendapatan),formatter.format(sarana),
                formatter.format(jaspel),formatter.format(struktural),formatter.format(JM),
                formatter.format(keperawatan),formatter.format(TL),formatter.format(sekretariat),
                formatter.format(penunjang),formatter.format(pelayanan),
                });
            }
        }catch(Exception e){
            System.out.println("Error Tampil : "+e.getMessage());
        }
        
//        BESARAN RANAP

        try{
            ps=koneksi.prepareCall("{CALL bpjs_rekap_besaran_ranap(?,?)}");
            ps.setString(1, Valid.SetTgl(tanggal1.getSelectedItem()+""));
            ps.setString(2, Integer.toString(0));
            ps.execute();
            rs=ps.getResultSet();
            while(rs.next()){
                pendapatan = rs.getDouble("biayatindakanSetelahKonversi");
                sarana = pendapatan*0.65;
                jaspel = pendapatan*0.35;
                struktural = jaspel*0.1429;
                JM = jaspel*0.4;
                keperawatan = jaspel*0.2524;
                TL = 0;
                sekretariat = jaspel*0.0714;
                pelayanan = jaspel*0.0333;
                penunjang = jaspel*0.1;
                NumberFormat formatter = new DecimalFormat("#,###");
            tabBPJS.addRow(new String[]{
                "TIND. RANAP",formatter.format(pendapatan),formatter.format(sarana),
                formatter.format(jaspel),formatter.format(struktural),formatter.format(JM),
                formatter.format(keperawatan),formatter.format(TL),formatter.format(sekretariat),
                formatter.format(penunjang),formatter.format(pelayanan),
                });
            }
        }catch(Exception e){
            System.out.println("Error Tampil : "+e.getMessage());
        }
//        OPERASI
        try{
            ps=koneksi.prepareCall("{CALL bpjs_rekap_besaran_operasi(?,?)}");
            ps.setString(1, Valid.SetTgl(tanggal1.getSelectedItem()+""));
            ps.setString(2, Integer.toString(0));
            ps.execute();
            rs=ps.getResultSet();
            while(rs.next()){
                pendapatan = rs.getDouble("biayatindakanSetelahKonversi");
                sarana = pendapatan*0.65;
                jaspel = pendapatan*0.35;
                struktural = jaspel*0.1429;
                JM = jaspel*0.4;
                keperawatan = jaspel*0.2524;
                TL = 0;
                sekretariat = jaspel*0.0714;
                pelayanan = jaspel*0.0333;
                penunjang = jaspel*0.1;
                NumberFormat formatter = new DecimalFormat("#,###");
            tabBPJS.addRow(new String[]{
                "OPERASI",formatter.format(pendapatan),formatter.format(sarana),
                formatter.format(jaspel),formatter.format(struktural),formatter.format(JM),
                formatter.format(keperawatan),formatter.format(TL),formatter.format(sekretariat),
                formatter.format(penunjang),formatter.format(pelayanan),
                });
            }
        }catch(Exception e){
            System.out.println("Error Tampil : "+e.getMessage());
        }
        
//        Radiologi
        try{
            ps=koneksi.prepareCall("{CALL bpjs_rekap_besaran_rad(?,?)}");
            ps.setString(1, Valid.SetTgl(tanggal1.getSelectedItem()+""));
            ps.setString(2, Integer.toString(0));
            ps.execute();
            rs=ps.getResultSet();
            while(rs.next()){
                pendapatan = rs.getDouble("biayatindakanSetelahKonversi");
                sarana = pendapatan*0.65;
                jaspel = pendapatan*0.35;
                struktural = jaspel*0.1429;
                JM = jaspel*0.4;
                keperawatan = jaspel*0.2524;
                TL = 0;
                sekretariat = jaspel*0.0714;
                pelayanan = jaspel*0.0333;
                penunjang = jaspel*0.1;
                NumberFormat formatter = new DecimalFormat("#,###");
            tabBPJS.addRow(new String[]{
                "RADIOLOGI",formatter.format(pendapatan),formatter.format(sarana),
                formatter.format(jaspel),formatter.format(struktural),formatter.format(JM),
                formatter.format(keperawatan),formatter.format(TL),formatter.format(sekretariat),
                formatter.format(penunjang),formatter.format(pelayanan),
                });
            }
        }catch(Exception e){
            System.out.println("Error Tampil : "+e.getMessage());
        }
//        Laborat
        try{
            ps=koneksi.prepareCall("{CALL bpjs_rekap_besaran_lab(?,?)}");
            ps.setString(1, Valid.SetTgl(tanggal1.getSelectedItem()+""));
            ps.setString(2, Integer.toString(0));
            ps.execute();
            rs=ps.getResultSet();
            while(rs.next()){
                pendapatan = rs.getDouble("biayatindakanSetelahKonversi");
                sarana = pendapatan*0.65;
                jaspel = pendapatan*0.35;
                struktural = jaspel*0.1429;
                JM = jaspel*0.4;
                keperawatan = jaspel*0.2524;
                TL = 0;
                sekretariat = jaspel*0.0714;
                pelayanan = jaspel*0.0333;
                penunjang = jaspel*0.1;
                NumberFormat formatter = new DecimalFormat("#,###");
            tabBPJS.addRow(new String[]{
                "RADIOLOGI",formatter.format(pendapatan),formatter.format(sarana),
                formatter.format(jaspel),formatter.format(struktural),formatter.format(JM),
                formatter.format(keperawatan),formatter.format(TL),formatter.format(sekretariat),
                formatter.format(penunjang),formatter.format(pelayanan),
                });
            }
        }catch(Exception e){
            System.out.println("Error Tampil : "+e.getMessage());
        }
    }
    
    private void button2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button2ActionPerformed
        if(tabJP.getSelectedIndex()==0){
        tampil_tunai();
        }else{
        tampil_bpjs_besaran_ralan();
        System.out.println("Start");
        }
    }//GEN-LAST:event_button2ActionPerformed

    private void besaran(){
        
    }
    
    private void button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button1ActionPerformed
        dispose();
    }//GEN-LAST:event_button1ActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
//         this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
//        if(! TCari.getText().trim().equals("")){
//            button2(evt);
//        }
//        switch (tabJP.getSelectedIndex()) {}
    }//GEN-LAST:event_btnCetakActionPerformed

    private void btnCetakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCetakKeyPressed
         if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            btnCetakActionPerformed(null);
        }else{
            // Valid.pindah(evt, BtnHapus,BtnCari);
        }
    }//GEN-LAST:event_btnCetakKeyPressed
   private void depan(){
//       if(tabJP.getSelectedIndex()==0){
//           switch(cmbBayar.getSelectedIndex()){
//               case 0:
//                   sql="tunai_besaran_ralan";
//                   break;
//               case 1:
//                   sql="tunai_besaran_ranap";
//                   break;
//               case 2:
//                   sql="bpjs_besaran_ralan";
//                   break;
//               case 3:
//                   sql="bpjs_besaran_ranap";
//                   break;
//           }
//           tampil();
//       }else if(tabJP.getSelectedIndex()==1){
//           sql = "tunai_besaran_ranap";
//       }else if(tabJP.getSelectedIndex()==2){
//           
//       }else if(tabJP.getSelectedIndex()==3){
//           
//       }else if(tabJP.getSelectedIndex()==4){
//           
//       }
//       
   }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DlgJaspel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DlgJaspel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DlgJaspel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DlgJaspel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                DlgJaspel dialog = new DlgJaspel(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.TabPane Tunai;
    private widget.Table TunaiFarmasi;
    private widget.Table TunaiLab;
    private widget.Table TunaiRad;
    private widget.Table bpjsBesaran;
    private widget.Button btnCetak;
    private widget.Button button1;
    private widget.Button button2;
    private widget.ComboBox cmbRwt;
    private widget.InternalFrame internalFrame1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private widget.Label label1;
    private widget.panelGlass panelGlass1;
    private widget.panelGlass panelGlass2;
    private widget.panelisi panelisi1;
    private widget.TabPane tabBpjs;
    private widget.TabPane tabJP;
    private widget.Tanggal tanggal1;
    private widget.Tanggal tanggal2;
    private widget.Table tbTunaiAkm;
    private widget.Table tunaiBesaran;
    private widget.TextBox txtKoreksi;
    // End of variables declaration//GEN-END:variables
}
