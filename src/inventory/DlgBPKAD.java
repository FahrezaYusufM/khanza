/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package inventory;

import fungsi.akses;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.Dimension;
import java.sql.CallableStatement;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
// "-----------------------------------"
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import java.sql.Timestamp;
import java.time.LocalDate;

/**
 *
 * @author firka
 */
public class DlgBPKAD extends javax.swing.JDialog {
    
    private final DefaultTableModel tr_BPKAD,dt_BPKAD,tr_amino,dt_amino,so_amino;
    private Connection koneksi=koneksiDB.condb(); 
    private Connection SqlServ;
//    private Connection KoneksiBPKAD=koneksiDB.Kondb();
//   private String url ="jdbc:sqlserver://103.9.227.98:1433;databaseName=AsetIntegrasi;encrypt=false;trustServerCertificate=false";
    private String url = "jdbc:sqlserver://103.9.227.98\\bpkad:1433;databaseName=AsetIntegrasi";
    private CallableStatement cs;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i;
    private JFileChooser op;
    private FileNameExtensionFilter ftype;
    /**
     * Creates new form DlgBPKAD
     */
    public DlgBPKAD(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
//        System.setProperty("http.protocols", "TLSv1.0");
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        }catch(ClassNotFoundException e){
            System.out.println("Jar : "+e.getMessage());
        }
        try {
        SqlServ=DriverManager.getConnection(url, "010206", "010206");
        }catch(SQLException e){
            System.out.println("Error SQL Server :" + e.getMessage());
        }
//        Object[] head_bpkad={"NoBA","KdKeg","KdRek","IDTerima","NoSJ","TglSJ","TglTerima","PbSubK","Supplier","Alamat","Kota","Keterangan","AsalUsul"};
//        Object[] det_bpkad={"IDTerima","kdBarang","Jumlah","Harga","ExpDate","Satuan","MerkType","ObjekRSSub","No Batch","Fifo"};
//        Object[] head_amino={"No Faktur","No Order","Nama Supplier","Tgl Pesan","Tgl Faktur","Alamat","Kota"};
//        Object[] det_amino={"No Faktur","Kode Brg","Satuan","Jumlah","Harga","No Batch","Exp Date"};
        tr_BPKAD=new DefaultTableModel(null,new Object[]{
            "No","","NoBA","KdKeg","KdRek","IDTerima","NoSJ","TglSJ","TglTerima","PbSubK","Supplier","Alamat","Kota","Keterangan","AsalUsul"}){
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
                @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==1)||(colIndex==8)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Integer.class,java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,
                java.lang.Object.class, Object.class
             };
             /*Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };*/
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        dt_BPKAD=new DefaultTableModel(null,new Object[]{
            "No","","IDTerima","kdBarang","Jumlah","Harga","ExpDate","Satuan",
            "MerkType","ObjekRSSub","No Batch","Fifo"})
              {
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
                  @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==1)||(colIndex==8)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Integer.class,java.lang.Boolean.class, 
                java.lang.Object.class, java.lang.Object.class, 
                java.lang.Double.class, java.lang.Double.class, 
                java.lang.Object.class, java.lang.Object.class,
                java.lang.Object.class,java.lang.Object.class,
                java.lang.Object.class,java.lang.Object.class
             };
             /*Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };*/
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tr_amino=new DefaultTableModel(null,new Object[]{"No","","No Faktur","No Order","Nama Supplier","Tgl Pesan","Alamat","Kota"}){
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==1)||(colIndex==8)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Integer.class,java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };
             /*Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };*/
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        dt_amino=new DefaultTableModel(null,new Object[]{"No","","No Faktur","Kode Brg","Nama Brg","Satuan","Jumlah","Harga","No Batch","Exp Date","ObjectRsSub"}){
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==1)||(colIndex==8)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Integer.class,java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Double.class, java.lang.Double.class,java.lang.Object.class,
                java.lang.Object.class,java.lang.Object.class
             };
             /*Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };*/
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        so_amino=new DefaultTableModel(null,new Object[]{"Periode","","PBSUBK","KdBarang","Stok"}){
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==1)||(colIndex==5)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Integer.class,java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class,java.lang.Object.class,
             };
             /*Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };*/
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        hd_bpkad.setModel(tr_BPKAD);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        hd_bpkad.setPreferredScrollableViewportSize(new Dimension(500,500));
        hd_bpkad.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

       for (int i = 0; i < hd_bpkad.getColumnCount(); i++) {
    TableColumn column = hd_bpkad.getColumnModel().getColumn(i);
    if (i == 0) {
        column.setPreferredWidth(30);
    } else if (i == 1) {
        column.setPreferredWidth(20);
    } else if (i == 2) {
        column.setPreferredWidth(100);
    } else if (i == 3) {
        column.setPreferredWidth(85);
    } else if (i == 4) {
        column.setPreferredWidth(85);
    } else if (i == 5) {
        column.setPreferredWidth(150);
    } else if (i == 6) {
        column.setPreferredWidth(75);
    } else if (i == 7) {
        column.setPreferredWidth(75);
    } else if (i == 8) {
        column.setPreferredWidth(75);
    } else if (i == 9) {
        column.setPreferredWidth(100);
    } else if (i == 10) {
        column.setPreferredWidth(150);
    } else if (i == 11) {
        column.setPreferredWidth(100);
    } else if (i == 12) {
        column.setPreferredWidth(85);
    } else if (i == 13) {
        column.setPreferredWidth(100);
    } else {
        column.setPreferredWidth(80); // default untuk kolom di luar range spesifik
    }
}

        det_bpkad.setModel(dt_BPKAD);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        det_bpkad.setPreferredScrollableViewportSize(new Dimension(500,500));
        det_bpkad.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 12; i++) {
            TableColumn column = det_bpkad.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(30);
            }else if(i==1){
                column.setPreferredWidth(20);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(100);
            }else if(i==4){
                column.setPreferredWidth(45);  
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(75);
            }else if(i==7){
                column.setPreferredWidth(75);
            }else if(i==8){
                column.setPreferredWidth(180);
            }else if(i==9){
                column.setPreferredWidth(120);
            }else if(i==10){
                column.setPreferredWidth(85);
            }else if(i==11){
                column.setPreferredWidth(150);
            }
        }
        hd_amino.setModel(tr_amino);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        hd_amino.setPreferredScrollableViewportSize(new Dimension(500,500));
        hd_amino.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i <= 7; i++) {
            TableColumn column = hd_amino.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(30);
            }else if(i==1){
                column.setPreferredWidth(25);
            }else if(i==2){
                column.setPreferredWidth(120);
            }else if(i==3){
                column.setPreferredWidth(85);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(180);
            }else if(i==7){
                column.setPreferredWidth(100);
            }
        }
        dtl_amino.setModel(dt_amino);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        dtl_amino.setPreferredScrollableViewportSize(new Dimension(500,500));
        dtl_amino.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = dtl_amino.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(30);
            }else if(i==1){
                column.setPreferredWidth(20);
            }else if(i==2){
                column.setPreferredWidth(85);
            }else if(i==3){
                column.setPreferredWidth(75); 
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(45);
            }else if(i==6){
                column.setPreferredWidth(45);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(75);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(130);
            }
        }
        
        so_bpkad.setModel(so_amino);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
       so_bpkad.setPreferredScrollableViewportSize(new Dimension(500,500));
        so_bpkad.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = dtl_amino.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(30);
            }else if(i==1){
                column.setPreferredWidth(20);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(75); 
            }else if(i==4){
                column.setPreferredWidth(180);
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

        PP1 = new javax.swing.JPopupMenu();
        hps_det_bpkad = new javax.swing.JMenuItem();
        hps_sbg_det_bpkad = new javax.swing.JMenuItem();
        PP2 = new javax.swing.JPopupMenu();
        hps_hd_bpkad = new javax.swing.JMenuItem();
        hps_sbg_ba_bpkad = new javax.swing.JMenuItem();
        PP3 = new javax.swing.JPopupMenu();
        krm_ba_amino = new javax.swing.JMenuItem();
        krm_sbg_ba_amino = new javax.swing.JMenuItem();
        PP4 = new javax.swing.JPopupMenu();
        krm_det_amino = new javax.swing.JMenuItem();
        krm_sbg_det_amino = new javax.swing.JMenuItem();
        PP5 = new javax.swing.JPopupMenu();
        krm_det_so = new javax.swing.JMenuItem();
        krm_sbg_det_so = new javax.swing.JMenuItem();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        internalFrame1 = new widget.InternalFrame();
        panelBwh = new widget.PanelBiasa();
        label1 = new widget.Label();
        tgl1 = new widget.Tanggal();
        label2 = new widget.Label();
        tgl2 = new widget.Tanggal();
        panelisi3 = new widget.panelisi();
        label3 = new widget.Label();
        cbGdg = new widget.ComboBox();
        button4 = new widget.Button();
        panelisi2 = new widget.panelisi();
        button3 = new widget.Button();
        panelAMINO = new widget.PanelBiasa();
        jScrollPane3 = new javax.swing.JScrollPane();
        hd_amino = new widget.Table();
        jScrollPane4 = new javax.swing.JScrollPane();
        dtl_amino = new widget.Table();
        panelBPKAD = new widget.PanelBiasa();
        jScrollPane2 = new javax.swing.JScrollPane();
        hd_bpkad = new widget.Table();
        jScrollPane1 = new javax.swing.JScrollPane();
        det_bpkad = new widget.Table();
        internalFrame2 = new widget.InternalFrame();
        panelBwh1 = new widget.PanelBiasa();
        label4 = new widget.Label();
        tgl3 = new widget.Tanggal();
        label5 = new widget.Label();
        tgl4 = new widget.Tanggal();
        panelisi4 = new widget.panelisi();
        label6 = new widget.Label();
        cbGdg1 = new widget.ComboBox();
        button5 = new widget.Button();
        panelisi5 = new widget.panelisi();
        button6 = new widget.Button();
        panelAMINO1 = new widget.PanelBiasa();
        jScrollPane8 = new javax.swing.JScrollPane();
        dt_so = new widget.Table();
        panelBPKAD1 = new widget.PanelBiasa();
        jScrollPane7 = new javax.swing.JScrollPane();
        so_bpkad = new widget.Table();

        hps_det_bpkad.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        hps_det_bpkad.setText("Hapus Det BPKAD");
        hps_det_bpkad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hps_det_bpkadActionPerformed(evt);
            }
        });
        PP1.add(hps_det_bpkad);

        hps_sbg_det_bpkad.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        hps_sbg_det_bpkad.setText("Hapus Sebagian Detail");
        hps_sbg_det_bpkad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hps_sbg_det_bpkadActionPerformed(evt);
            }
        });
        PP1.add(hps_sbg_det_bpkad);

        hps_hd_bpkad.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        hps_hd_bpkad.setText("Hapus BA BPKAD");
        hps_hd_bpkad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hps_hd_bpkadActionPerformed(evt);
            }
        });
        PP2.add(hps_hd_bpkad);

        hps_sbg_ba_bpkad.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        hps_sbg_ba_bpkad.setText("Hapus Sebagian BA");
        hps_sbg_ba_bpkad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hps_sbg_ba_bpkadActionPerformed(evt);
            }
        });
        PP2.add(hps_sbg_ba_bpkad);

        krm_ba_amino.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        krm_ba_amino.setText("Kirim Semua BA");
        krm_ba_amino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                krm_ba_aminoActionPerformed(evt);
            }
        });
        PP3.add(krm_ba_amino);

        krm_sbg_ba_amino.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        krm_sbg_ba_amino.setText("Kirim Sebagian BA");
        krm_sbg_ba_amino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                krm_sbg_ba_aminoActionPerformed(evt);
            }
        });
        PP3.add(krm_sbg_ba_amino);

        krm_det_amino.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        krm_det_amino.setText("Kirim Semua Detail");
        krm_det_amino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                krm_det_aminoActionPerformed(evt);
            }
        });
        PP4.add(krm_det_amino);

        krm_sbg_det_amino.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        krm_sbg_det_amino.setText("Kirim Sebagian Detail");
        krm_sbg_det_amino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                krm_sbg_det_aminoActionPerformed(evt);
            }
        });
        PP4.add(krm_sbg_det_amino);

        krm_det_so.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        krm_det_so.setText("Kirim Semua Detail");
        krm_det_so.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                krm_det_soActionPerformed(evt);
            }
        });
        PP5.add(krm_det_so);

        krm_sbg_det_so.setFont(new java.awt.Font("sansserif", 0, 11)); // NOI18N
        krm_sbg_det_so.setText("Kirim Sebagian Detail");
        krm_sbg_det_so.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                krm_sbg_det_soActionPerformed(evt);
            }
        });
        PP5.add(krm_sbg_det_so);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "..:: Bridging BPKAD ::..", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 10))); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout());

        label1.setText("Periode");
        panelBwh.add(label1);

        tgl1.setDisplayFormat("dd/MM/yyyy");
        tgl1.setPreferredSize(new java.awt.Dimension(85, 26));
        panelBwh.add(tgl1);

        label2.setText("s/d");
        panelBwh.add(label2);

        tgl2.setDisplayFormat("dd/MM/yyyy");
        tgl2.setPreferredSize(new java.awt.Dimension(85, 26));
        panelBwh.add(tgl2);

        javax.swing.GroupLayout panelisi3Layout = new javax.swing.GroupLayout(panelisi3);
        panelisi3.setLayout(panelisi3Layout);
        panelisi3Layout.setHorizontalGroup(
            panelisi3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 15, Short.MAX_VALUE)
        );
        panelisi3Layout.setVerticalGroup(
            panelisi3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 36, Short.MAX_VALUE)
        );

        panelBwh.add(panelisi3);

        label3.setText("Gudang");
        panelBwh.add(label3);

        cbGdg.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Umum", "Farmasi", "Gizi", "Farmasi Hibah" }));
        panelBwh.add(cbGdg);

        button4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        button4.setText("Cari");
        button4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button4ActionPerformed(evt);
            }
        });
        panelBwh.add(button4);

        panelisi2.setPreferredSize(new java.awt.Dimension(200, 38));

        javax.swing.GroupLayout panelisi2Layout = new javax.swing.GroupLayout(panelisi2);
        panelisi2.setLayout(panelisi2Layout);
        panelisi2Layout.setHorizontalGroup(
            panelisi2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 198, Short.MAX_VALUE)
        );
        panelisi2Layout.setVerticalGroup(
            panelisi2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 36, Short.MAX_VALUE)
        );

        panelBwh.add(panelisi2);

        button3.setText("Tutup");
        button3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button3ActionPerformed(evt);
            }
        });
        panelBwh.add(button3);

        internalFrame1.add(panelBwh, java.awt.BorderLayout.PAGE_END);

        panelAMINO.setPreferredSize(new java.awt.Dimension(500, 269));
        panelAMINO.setLayout(new javax.swing.BoxLayout(panelAMINO, javax.swing.BoxLayout.LINE_AXIS));

        hd_amino.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        hd_amino.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                hd_aminoMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                hd_aminoMouseReleased(evt);
            }
        });
        jScrollPane3.setViewportView(hd_amino);

        panelAMINO.add(jScrollPane3);

        dtl_amino.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        dtl_amino.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                dtl_aminoMouseReleased(evt);
            }
        });
        jScrollPane4.setViewportView(dtl_amino);

        panelAMINO.add(jScrollPane4);

        internalFrame1.add(panelAMINO, java.awt.BorderLayout.CENTER);

        panelBPKAD.setPreferredSize(new java.awt.Dimension(500, 247));
        panelBPKAD.setLayout(new javax.swing.BoxLayout(panelBPKAD, javax.swing.BoxLayout.LINE_AXIS));

        hd_bpkad.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        hd_bpkad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                hd_bpkadMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                hd_bpkadMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(hd_bpkad);

        panelBPKAD.add(jScrollPane2);

        det_bpkad.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        det_bpkad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                det_bpkadMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(det_bpkad);

        panelBPKAD.add(jScrollPane1);

        internalFrame1.add(panelBPKAD, java.awt.BorderLayout.PAGE_START);

        jTabbedPane1.addTab("PENERIMAAN", internalFrame1);

        internalFrame2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "..:: Bridging BPKAD ::..", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 10))); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout());

        label4.setText("Periode");
        panelBwh1.add(label4);

        tgl3.setDisplayFormat("dd/MM/yyyy");
        tgl3.setPreferredSize(new java.awt.Dimension(85, 26));
        panelBwh1.add(tgl3);

        label5.setText("s/d");
        panelBwh1.add(label5);

        tgl4.setDisplayFormat("dd/MM/yyyy");
        tgl4.setPreferredSize(new java.awt.Dimension(85, 26));
        panelBwh1.add(tgl4);

        javax.swing.GroupLayout panelisi4Layout = new javax.swing.GroupLayout(panelisi4);
        panelisi4.setLayout(panelisi4Layout);
        panelisi4Layout.setHorizontalGroup(
            panelisi4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 15, Short.MAX_VALUE)
        );
        panelisi4Layout.setVerticalGroup(
            panelisi4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 36, Short.MAX_VALUE)
        );

        panelBwh1.add(panelisi4);

        label6.setText("Gudang");
        panelBwh1.add(label6);

        cbGdg1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Umum", "Farmasi", "Gizi" }));
        panelBwh1.add(cbGdg1);

        button5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        button5.setText("Cari");
        button5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button5ActionPerformed(evt);
            }
        });
        panelBwh1.add(button5);

        panelisi5.setPreferredSize(new java.awt.Dimension(200, 38));

        javax.swing.GroupLayout panelisi5Layout = new javax.swing.GroupLayout(panelisi5);
        panelisi5.setLayout(panelisi5Layout);
        panelisi5Layout.setHorizontalGroup(
            panelisi5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 198, Short.MAX_VALUE)
        );
        panelisi5Layout.setVerticalGroup(
            panelisi5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 36, Short.MAX_VALUE)
        );

        panelBwh1.add(panelisi5);

        button6.setText("Tutup");
        button6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button6ActionPerformed(evt);
            }
        });
        panelBwh1.add(button6);

        internalFrame2.add(panelBwh1, java.awt.BorderLayout.PAGE_END);

        panelAMINO1.setPreferredSize(new java.awt.Dimension(500, 269));
        panelAMINO1.setLayout(new javax.swing.BoxLayout(panelAMINO1, javax.swing.BoxLayout.LINE_AXIS));

        dt_so.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        dt_so.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                dt_soMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                dt_soMouseReleased(evt);
            }
        });
        jScrollPane8.setViewportView(dt_so);

        panelAMINO1.add(jScrollPane8);

        internalFrame2.add(panelAMINO1, java.awt.BorderLayout.CENTER);

        panelBPKAD1.setPreferredSize(new java.awt.Dimension(500, 247));
        panelBPKAD1.setLayout(new javax.swing.BoxLayout(panelBPKAD1, javax.swing.BoxLayout.LINE_AXIS));

        so_bpkad.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        so_bpkad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                so_bpkadMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                so_bpkadMouseReleased(evt);
            }
        });
        jScrollPane7.setViewportView(so_bpkad);

        panelBPKAD1.add(jScrollPane7);

        internalFrame2.add(panelBPKAD1, java.awt.BorderLayout.PAGE_START);

        jTabbedPane1.addTab("SO", internalFrame2);
        internalFrame2.getAccessibleContext().setAccessibleName("..:: Bridging SO ::..");

        getContentPane().add(jTabbedPane1, java.awt.BorderLayout.PAGE_START);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void button3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button3ActionPerformed
        dispose();
    }//GEN-LAST:event_button3ActionPerformed

    private void hps_head_bpkad(){
        try {
            cs=SqlServ.prepareCall("{sp_DeletePenerimaan010206}");
            cs.setString(1, hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 5).toString());
            cs.execute();
        }catch(Exception e){
            System.out.println("Hps Head : "+e.getMessage());
        }finally{
            System.out.println("Sukses");
        }
    }
    
    private void hps_det_bpkad(){
        try {
            cs=SqlServ.prepareCall("{sp_DeletePenerimaanDet010206}");
            cs.setString(1, hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 5).toString());
            cs.setString(2, det_bpkad.getValueAt(det_bpkad.getSelectedRow(), 1).toString());
            cs.setString(3, det_bpkad.getValueAt(det_bpkad.getSelectedRow(), 9).toString());
            cs.execute();
        }catch(Exception e){
            System.out.println("Hps Head : "+e.getMessage());
        }finally{
            System.out.println("Sukses");
        }
    }
    
    private void det_terima(){
        try{
           cs = koneksi.prepareCall("{call get_det_penerimaan(?)}");
//           Date dt = Date.valueOf(Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
//           Date dt0 = Date.valueOf(Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
//            cs.setString(1, Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
//           cs.setString(2, Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
           cs.setString(1, hd_amino.getValueAt(hd_amino.getSelectedRow(), 2).toString());
           cs.execute();
           rs = cs.getResultSet();
           dt_amino.setRowCount(0);
           int jml = 1;
           while(rs.next()){
               dt_amino.addRow(new Object[]{
//                   "No Faktur","Kode Brg","Satuan","Jumlah","Harga","No Batch","Exp Date"
               jml,false,rs.getString("no_faktur"),rs.getString("kode_brng"),rs.getString("nama_brng"),rs.getString("satuan"),
               rs.getDouble("jumlah"),rs.getDouble("h_beli"),rs.getString("no_batch"),rs.getString("kadaluarsa"),
               rs.getString("kd_ObjectRsSub")
               });
               jml++;
           }
           
             cs = koneksi.prepareCall("{call get_det_umum(?)}");
        cs.setString(1, hd_amino.getValueAt(hd_amino.getSelectedRow(), 2).toString());
        cs.execute();
        rs = cs.getResultSet();
        
        // Menambahkan data dari get_det_umum (misal data tambahan)
        while (rs.next()) {
            dt_amino.addRow(new Object[]{
                jml, false, rs.getString("no_faktur"), rs.getString("kode_brng"), rs.getString("nama_brng"), 
                rs.getString("kode_sat"), rs.getDouble("jumlah"), rs.getDouble("harga"), 
              "","", rs.getString("kd_ObjectRsSub")
            });
            jml++;
        }
        
         cs = koneksi.prepareCall("{call get_det_gizi(?)}");
        cs.setString(1, hd_amino.getValueAt(hd_amino.getSelectedRow(), 2).toString());
        cs.execute();
        rs = cs.getResultSet();
        
        // Menambahkan data dari get_det_umum (misal data tambahan)
        while (rs.next()) {
            dt_amino.addRow(new Object[]{
                jml, false, rs.getString("no_faktur"), rs.getString("kode_brng"), rs.getString("nama_brng"), 
                rs.getString("kode_sat"), rs.getDouble("jumlah"), rs.getDouble("harga"), 
              "","", rs.getString("kd_ObjectRsSub")
            });
            jml++;
        }
        
          cs = koneksi.prepareCall("{call get_det_hibah(?)}");
        cs.setString(1, hd_amino.getValueAt(hd_amino.getSelectedRow(), 2).toString());
        cs.execute();
        rs = cs.getResultSet();
        
        // Menambahkan data dari get_det_umum (misal data tambahan)
       while(rs.next()){
               dt_amino.addRow(new Object[]{
//                   "No Faktur","Kode Brg","Satuan","Jumlah","Harga","No Batch","Exp Date"
               jml,false,rs.getString("no_hibah"),rs.getString("kode_brng"),rs.getString("nama_brng"),rs.getString("satuan"),
               rs.getDouble("jumlah"),rs.getDouble("h_hibah"),rs.getString("no_batch"),rs.getString("kadaluarsa"),
               rs.getString("kd_ObjectRsSub")
               });
            jml++;
        }
        
        
       }catch(Exception e){
           System.out.println("ErrorDetAmino : "+e.getMessage());
       }
    }
    
    
    
    private void button4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button4ActionPerformed
       if (cbGdg.getSelectedItem().equals("Umum")){
           try{
                    cs = koneksi.prepareCall("{call get_header_umum(?,?)}");
                    cs.setString(1, Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
                    cs.setString(2, Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
                    cs.execute();
                    int jml = 1;
                    rs = cs.getResultSet();
                    tr_amino.setRowCount(0);
                    while(rs.next()){
                        tr_amino.addRow(new Object[]{
                        jml,false,rs.getString("no_order"),rs.getString("no_order"),rs.getString("nama_suplier"),
                        rs.getString("tgl_pesan"),rs.getString("alamat"),rs.getString("kota")
                        });
                        jml++;
                    }
                }catch (Exception e){
                    System.out.println("ErrorHdAmino : "+e.getMessage());
                }
               
            }else if (cbGdg.getSelectedItem().equals("Farmasi")) {
    try {
        // Menjalankan prosedur tersimpan untuk header Farmasi
        cs = koneksi.prepareCall("{call get_header_farmasi(?,?)}");
        cs.setString(1, Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
        cs.setString(2, Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
        cs.execute();
        int jml = 1;
        rs = cs.getResultSet();
        tr_amino.setRowCount(0);  // Mengosongkan tabel header farmasi sebelumnya
        while (rs.next()) {
            // Menambahkan data header ke tabel tr_amino
            tr_amino.addRow(new Object[] {
                jml, false, rs.getString("no_faktur"), rs.getString("no_order"), rs.getString("nama_suplier"),
                rs.getString("tgl_faktur"), rs.getString("alamat"), rs.getString("kota")
            });
            jml++;
        }
        // Menampilkan semua detail dari setiap no_faktur yang ditemukan
    } catch (Exception e) {
        System.out.println("ErrorHdAmino: " + e.getMessage());
    }
}else if (cbGdg.getSelectedItem().equals("Gizi")) {
                try {
        // Menjalankan prosedur tersimpan untuk header Farmasi
        cs = koneksi.prepareCall("{call get_header_gizi(?,?)}");
        cs.setString(1, Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
        cs.setString(2, Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
        cs.execute();
        int jml = 1;
        rs = cs.getResultSet();
        tr_amino.setRowCount(0);  // Mengosongkan tabel header farmasi sebelumnya

    
        
        while (rs.next()) {
            // Menambahkan data header ke tabel tr_amino
            tr_amino.addRow(new Object[] {
                jml, false, rs.getString("no_faktur"), "",rs.getString("nama_suplier"),
                rs.getString("tgl_beli"), rs.getString("alamat"), rs.getString("kota")
            });
            jml++;
        }
        // Menampilkan semua detail dari setiap no_faktur yang ditemukan
          } catch (Exception e) {
        System.out.println("ErrorHdAmino: " + e.getMessage());
    }
            }
       else  {
                try {
        // Menjalankan prosedur tersimpan untuk header Farmasi
        cs = koneksi.prepareCall("{call get_header_hibah(?,?)}");
        cs.setString(1, Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
        cs.setString(2, Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
        cs.execute();
        int jml = 1;
        rs = cs.getResultSet();
        tr_amino.setRowCount(0);  // Mengosongkan tabel header farmasi sebelumnya

    
        
        while (rs.next()) {
            // Menambahkan data header ke tabel tr_amino
            tr_amino.addRow(new Object[] {
                jml, false, rs.getString("no_faktur"), "",rs.getString("nama_suplier"),
                rs.getString("tgl_faktur"), rs.getString("alamat"), rs.getString("kota")
            });
            jml++;
        }
        // Menampilkan semua detail dari setiap no_faktur yang ditemukan
          } catch (Exception e) {
        System.out.println("ErrorHdAmino: " + e.getMessage());
    }
            }
       try {
    // Ambil tanggal dari tgl1 dan tgl2
    Date startDate = Date.valueOf(Valid.SetTgl(tgl1.getSelectedItem() + ""));
    Date endDate = Date.valueOf(Valid.SetTgl(tgl2.getSelectedItem() + ""));

    // Bersihkan tabel sebelumnya
    tr_BPKAD.setRowCount(0);
    int jml = 1;

    // Inisialisasi prepared statement
    PreparedStatement ps = null;

    // Cek gudang terpilih
    if (cbGdg.getSelectedItem().equals("Umum")) {
        ps = SqlServ.prepareStatement(
            "SELECT NoBA, IDTerima, PbSubK, TglTerima, AsalUsul, AsalAnggaran, " +
            "NoSJ, TglSJ, Supplier, Alamat, Kota, Keterangan, KdKeg, KdRek " +
            "FROM dbo.Penerimaan010206 " +
            "WHERE TglTerima BETWEEN ? AND ? AND PbSubK = ?"
        );
        ps.setDate(1, startDate);
        ps.setDate(2, endDate);
        ps.setString(3, "010206.00000.00001"); // Kode gudang Umum

    } else if (cbGdg.getSelectedItem().equals("Farmasi")) {
        ps = SqlServ.prepareStatement(
            "SELECT NoBA, IDTerima, PbSubK, TglTerima, AsalUsul, AsalAnggaran, " +
            "NoSJ, TglSJ, Supplier, Alamat, Kota, Keterangan, KdKeg, KdRek " +
            "FROM dbo.Penerimaan010206 " +
            "WHERE TglTerima BETWEEN ? AND ? AND PbSubK = ? AND AsalUsul = 'Beli'"
        );
        ps.setDate(1, startDate);
        ps.setDate(2, endDate);
        ps.setString(3, "010206.00000.00002"); // Kode gudang Farmasi (non-hibah)

    } else if (cbGdg.getSelectedItem().equals("Gizi")) {
        ps = SqlServ.prepareStatement(
            "SELECT NoBA, IDTerima, PbSubK, TglTerima, AsalUsul, AsalAnggaran, " +
            "NoSJ, TglSJ, Supplier, Alamat, Kota, Keterangan, KdKeg, KdRek " +
            "FROM dbo.Penerimaan010206 " +
            "WHERE TglTerima BETWEEN ? AND ? AND PbSubK = ?"
        );
        ps.setDate(1, startDate);
        ps.setDate(2, endDate);
        ps.setString(3, "010206.00000.00003"); // Kode gudang Gizi

    } else if (cbGdg.getSelectedItem().equals("Farmasi Hibah")) {
        ps = SqlServ.prepareStatement(
            "SELECT NoBA, IDTerima, PbSubK, TglTerima, AsalUsul, AsalAnggaran, " +
            "NoSJ, TglSJ, Supplier, Alamat, Kota, Keterangan, KdKeg, KdRek " +
            "FROM dbo.Penerimaan010206 " +
            "WHERE TglTerima BETWEEN ? AND ? AND PbSubK = ? AND AsalUsul = 'HIBAH'"
        );
        ps.setDate(1, startDate);
        ps.setDate(2, endDate);
        ps.setString(3, "010206.00000.00002"); // Farmasi Hibah
    }


    // Eksekusi query dan isi tabel
    if (ps != null) {
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            tr_BPKAD.addRow(new Object[]{
                jml, false,
                rs.getString("NoBA"),
                rs.getString("KdKeg"),
                rs.getString("KdRek"),
                rs.getString("IDTerima"),
                rs.getString("NoSJ"),
                rs.getString("TglSJ"),
                rs.getString("TglTerima"),
                rs.getString("PbSubK"),
                rs.getString("Supplier"),
                rs.getString("Alamat"),
                rs.getString("Kota"),
                rs.getString("Keterangan"),
                rs.getString("AsalUsul")
            });
            jml++;
        }
    }

} catch (Exception e) {
    System.out.println("Error HdSqlSrv : " + e.getMessage());
}
    }//GEN-LAST:event_button4ActionPerformed

   
    private void kirim_ba_amino(){
       for (int i = 0; i < tr_amino.getRowCount(); i++) {
    String pb, asalUsul, asalAnggaran, kdKeg, kdRek;

    // Default values
    asalUsul = "Beli";
    asalAnggaran = "NBLU";
    kdKeg = "0.00.01.1.10.0001";
    kdRek = "510299999999";

    // Tentukan gudang & pengaturan hibah
    if (cbGdg.getSelectedItem().equals("Umum")) {
        pb = "010206.00000.00001";
    } else if (cbGdg.getSelectedItem().equals("Farmasi")) {
        pb = "010206.00000.00002";
    } else if (cbGdg.getSelectedItem().equals("Farmasi Hibah")) {
        pb = "010206.00000.00002";     // Tetap Farmasi
        asalUsul = "HIBAH";            // Ubah asal usul
        asalAnggaran = "HBHB";         // Anggaran hibah
        kdKeg = "";                    // Kosongkan kode kegiatan
        kdRek = "";                    // Kosongkan kode rekening
    } else {
        pb = "010206.00000.00003"; // Gizi atau lainnya
    }

    try {
        cs = SqlServ.prepareCall("{call sp_InsertPenerimaan010206(?,?,?,?,?,?,?,?,?,?,?,?,?)}");

        cs.setString(1, hd_amino.getValueAt(i, 2).toString());   // NoBA
        cs.setString(2, pb);                                     // PbSubK
        cs.setString(3, hd_amino.getValueAt(i, 5).toString());   // TglTerima
        cs.setString(4, asalUsul);                               // AsalUsul
        cs.setString(5, asalAnggaran);                           // AsalAnggaran
        cs.setString(6, hd_amino.getValueAt(i, 2).toString());   // NoSJ
        cs.setString(7, hd_amino.getValueAt(i, 5).toString());   // TglSJ
        cs.setString(8, hd_amino.getValueAt(i, 4).toString());   // Supplier
        cs.setString(9, hd_amino.getValueAt(i, 6).toString());   // Alamat
        cs.setString(10, hd_amino.getValueAt(i, 7).toString());  // Kota
        cs.setString(11, "-");                                   // Keterangan
        cs.setString(12, kdKeg);                                 // KdKeg
        cs.setString(13, kdRek);                                 // KdRek

        cs.execute();
    } catch (Exception e) {
        System.out.println("Error BA AMINO : " + e.getMessage());
    }
}

    }
    
    private void kirim_ba_amino_cek(){
        String pb;
        String asalUsul = "Beli";
        String asalAnggaran = "NBLU";
        String kdKeg = "0.00.01.1.10.0001";
        String kdRek = "510299999999";

// Tentukan kode gudang dan atur khusus jika Farmasi Hibah
        if (cbGdg.getSelectedItem().equals("Umum")) {
                pb = "010206.00000.00001";
      } else if (cbGdg.getSelectedItem().equals("Farmasi")) {
                pb = "010206.00000.00002";
      } else if (cbGdg.getSelectedItem().equals("Farmasi Hibah")) {
                pb = "010206.00000.00002";
                asalUsul = "HIBAH";
                asalAnggaran = "HBHB";
                kdKeg = "";
                kdRek = "";
      } else {
                pb = "010206.00000.00003"; // Gizi atau lainnya
      }

            for (i = tr_amino.getRowCount() - 1; i >= 0; i--) {
            Boolean isCek = (Boolean) tr_amino.getValueAt(i, 1);
            if (isCek) {
        try {
            cs = SqlServ.prepareCall("{call sp_InsertPenerimaan010206(?,?,?,?,?,?,?,?,?,?,?,?,?)}");

            cs.setString(1, hd_amino.getValueAt(i, 2).toString()); // NoBA
            cs.setString(2, pb);                                   // PbSubK
            cs.setString(3, hd_amino.getValueAt(i, 5).toString()); // TglTerima
            cs.setString(4, asalUsul);                             // AsalUsul
            cs.setString(5, asalAnggaran);                         // AsalAnggaran
            cs.setString(6, hd_amino.getValueAt(i, 2).toString()); // NoSJ
            cs.setString(7, hd_amino.getValueAt(i, 5).toString()); // TglSJ
            cs.setString(8, hd_amino.getValueAt(i, 4).toString()); // Supplier
            cs.setString(9, hd_amino.getValueAt(i, 6).toString()); // Alamat
            cs.setString(10, hd_amino.getValueAt(i, 7).toString());// Kota
            cs.setString(11, "-");                                 // Keterangan
            cs.setString(12, kdKeg);                               // KdKeg
            cs.setString(13, kdRek);                               // KdRek

            cs.execute();
        } catch (Exception e) {
            System.out.println("Kirim : " + e.getMessage());
        }
    }
}

// Tampilkan notifikasi hanya sekali setelah loop selesai
JOptionPane.showMessageDialog(null, "Selesai");

    }
    
    private void hd_bpkadMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hd_bpkadMousePressed
         try{
           ps=SqlServ.prepareStatement("SELECT IDTerima,kdBarang,Jumlah,Harga,ExpDate,Satuan,MerkType,ObjekRSSub,NoBatch,"
                   + "Fifo FROM dbo.PenerimaanDet010206 where "
                   + "IDTerima=?");
           ps.setString(1, hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 5).toString());
           rs = ps.executeQuery();
           dt_BPKAD.setRowCount(0);
           int jml =1;
//           IDTerima","kdBarang","Jumlah","Harga","ExpDate","Satuan","MerkType","ObjekRSSub","No Batch","Fifo"
           while(rs.next()){
               dt_BPKAD.addRow(new Object[]{
               jml,false,    
               rs.getString("IDTerima"),rs.getString("kdBarang"),rs.getDouble("Jumlah"),
               rs.getDouble("Harga"),rs.getString("ExpDate"),rs.getString("Satuan"),rs.getString("MerkType"),
               rs.getString("ObjekRSSub"),rs.getString("NoBatch"),rs.getString("Fifo")
               });
               jml++;
           }
       }catch(Exception e){
           System.out.println("Error DetSqlSrv : "+e.getMessage());
       }
         
          try{
           cs = koneksi.prepareCall("{call get_det_penerimaan(?)}");
//           Date dt = Date.valueOf(Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
//           Date dt0 = Date.valueOf(Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
//            cs.setString(1, Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
//           cs.setString(2, Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
           cs.setString(1, hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 2).toString());
           cs.execute();
           rs = cs.getResultSet();
           dt_amino.setRowCount(0);
           int jml = 1;
           while(rs.next()){
               dt_amino.addRow(new Object[]{
//                   "No Faktur","Kode Brg","Satuan","Jumlah","Harga","No Batch","Exp Date"
               jml,false,rs.getString("no_faktur"),rs.getString("kode_brng"),rs.getString("nama_brng"),rs.getString("satuan"),
               rs.getDouble("jumlah"),rs.getDouble("h_beli"),rs.getString("no_batch"),rs.getString("kadaluarsa"),
               rs.getString("kd_ObjectRsSub")
               });
               jml++;
           }
       }catch(Exception e){
           System.out.println("ErrorDetAmino : "+e.getMessage());
       }
          
           try{
           cs = koneksi.prepareCall("{call get_det_umum(?)}");
//           Date dt = Date.valueOf(Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
//           Date dt0 = Date.valueOf(Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
//            cs.setString(1, Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
//           cs.setString(2, Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
           cs.setString(1, hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 2).toString());
           cs.execute();
           rs = cs.getResultSet();
           dt_amino.setRowCount(0);
           int jml = 1;
           while(rs.next()){
               dt_amino.addRow(new Object[]{
//                   "No Faktur","Kode Brg","Satuan","Jumlah","Harga","No Batch","Exp Date"
               jml,false,rs.getString("no_faktur"),rs.getString("kode_brng"),rs.getString("nama_brng"),rs.getString("kode_sat"),
               rs.getDouble("jumlah"),rs.getDouble("harga"),rs.getString("kd_ObjectRsSub")
               });
               jml++;
           }
       }catch(Exception e){
           System.out.println("ErrorDetAmino : "+e.getMessage());
       }
           try{
           cs = koneksi.prepareCall("{call get_det_gizi(?)}");
//           Date dt = Date.valueOf(Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
//           Date dt0 = Date.valueOf(Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
//            cs.setString(1, Valid.SetTgl(tgl1.getSelectedItem()+"")+" 00:00:00");
//           cs.setString(2, Valid.SetTgl(tgl2.getSelectedItem()+"")+" 23:59:59");
           cs.setString(1, hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 2).toString());
           cs.execute();
           rs = cs.getResultSet();
           dt_amino.setRowCount(0);
           int jml = 1;
           while(rs.next()){
               dt_amino.addRow(new Object[]{
//                   "No Faktur","Kode Brg","Satuan","Jumlah","Harga","No Batch","Exp Date"
               jml,false,rs.getString("no_faktur"),rs.getString("kode_brng"),rs.getString("nama_brng"),rs.getString("kode_sat"),
               rs.getDouble("jumlah"),rs.getDouble("harga"),rs.getString("kd_ObjectRsSub")
               });
               jml++;
           }
       }catch(Exception e){
           System.out.println("ErrorDetAmino : "+e.getMessage());
       }
           try {
    // Menyiapkan pemanggilan stored procedure get_det_hibah dengan 1 parameter
    cs = koneksi.prepareCall("{call get_det_hibah(?)}");

    // Ambil no_hibah dari kolom ke-2 (index = 2) dari baris yang dipilih di tabel hd_bpkad
    String noHibah = hd_amino.getValueAt(hd_amino.getSelectedRow(), 2).toString();

    cs.setString(1, noHibah);  // Set parameter stored procedure
    cs.execute();

    // Ambil hasil dan siapkan untuk ditampilkan ke tabel dt_amino
    rs = cs.getResultSet();
    dt_amino.setRowCount(0); // Kosongkan data sebelumnya

    int jml = 1;
    while (rs.next()) {
        dt_amino.addRow(new Object[]{
            jml,
            false,
            rs.getString("no_hibah"),
            rs.getString("kode_brng"),
            rs.getString("nama_brng"),
            rs.getString("satuan"),
            rs.getDouble("jumlah"),
            rs.getDouble("h_hibah"),rs.getString("no_batch"),rs.getString("kadaluarsa"),
               rs.getString("kd_ObjectRsSub")
        });
        jml++;
    }

} catch (Exception e) {
    System.out.println("ErrorDetAmino : " + e.getMessage());
}

           
    }//GEN-LAST:event_hd_bpkadMousePressed

    private void hd_aminoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hd_aminoMousePressed
        det_terima();
    }//GEN-LAST:event_hd_aminoMousePressed

    private void ins_det_amino() {
    int i = 0;
    try {   
         // tanggal kadaluarsa otomatis = hari ini + 1 tahun, jam 00:00:00
        Timestamp kadaluarsaOtomatis = Timestamp.valueOf(
            LocalDate.now().plusYears(1).atStartOfDay()
        );

        for(i = 0; i < hd_bpkad.getRowCount(); i++) {
            // Stored procedure pertama: get_det_penerimaan
            cs = koneksi.prepareCall("{call get_det_penerimaan(?)}");
            cs.setString(1, hd_bpkad.getValueAt(i, 2).toString());
            cs.execute();
            rs = cs.getResultSet();

            // Memasukkan hasil dari get_det_penerimaan
            while(rs.next()) {
                try {
                    cs = SqlServ.prepareCall("{call sp_InsertPenerimaanDet010206(?,?,?,?,?,?,?,?,?)}");
                    cs.setString(1, hd_bpkad.getValueAt(i, 5).toString());
                    cs.setString(2, rs.getString("kode_brng"));
                    cs.setDouble(3, rs.getDouble("jumlah"));
                    cs.setDouble(4, rs.getDouble("h_beli"));
                    cs.setDate(5, rs.getDate("kadaluarsa"));
                    cs.setString(6, rs.getString("satuan"));
                    cs.setString(7, rs.getString("nama_brng"));
                    cs.setString(8, rs.getString("kd_ObjectRsSub"));
                    cs.setString(9, rs.getString("no_batch"));
                    cs.execute();
                } catch (Exception e) {
                    System.out.println("Kirim Det Farmasi: " + e.getMessage());
                    System.out.println("Terjadi error pada Kode Barang: " + rs.getString("kode_brng"));
                }

            }

            // Stored procedure kedua: get_det_umum
            cs = koneksi.prepareCall("{call get_det_umum(?)}");
            cs.setString(1, hd_bpkad.getValueAt(i, 2).toString());
            cs.execute();
            rs = cs.getResultSet();

            // Memasukkan hasil dari get_det_umum
            while(rs.next()) {
                try {
                    cs = SqlServ.prepareCall("{call sp_InsertPenerimaanDet010206(?,?,?,?,?,?,?,?,?)}");
                    cs.setString(1, hd_bpkad.getValueAt(i, 5).toString());
                    cs.setString(2, rs.getString("kode_brng"));
                    cs.setDouble(3, rs.getDouble("jumlah"));
                    cs.setDouble(4, rs.getDouble("harga"));
                    cs.setTimestamp(5, kadaluarsaOtomatis);
                    cs.setString(6, rs.getString("kode_sat"));
                    cs.setString(7, rs.getString("nama_brng"));
                    cs.setString(8, rs.getString("kd_ObjectRsSub"));
                    cs.setString(9, "");
                    cs.execute();
                } catch (Exception e) {
                    System.out.println("Kirim Det Umum: " + e.getMessage());
                }
            }
            
             // Stored procedure ketiga: get_det_gizi
            cs = koneksi.prepareCall("{call get_det_gizi(?)}");
            cs.setString(1, hd_bpkad.getValueAt(i, 2).toString());
            cs.execute();
            rs = cs.getResultSet();

            // Memasukkan hasil dari get_det_gizi
            while(rs.next()) {
                try {
                    cs = SqlServ.prepareCall("{call sp_InsertPenerimaanDet010206(?,?,?,?,?,?,?,?,?)}");
                    cs.setString(1, hd_bpkad.getValueAt(i, 5).toString());
                    cs.setString(2, rs.getString("kode_brng"));
                    cs.setDouble(3, rs.getDouble("jumlah"));
                    cs.setDouble(4, rs.getDouble("harga"));
                    cs.setTimestamp(5, kadaluarsaOtomatis);
                    cs.setString(6, rs.getString("kode_sat"));
                    cs.setString(7, rs.getString("nama_brng"));
                    cs.setString(8, rs.getString("kd_ObjectRsSub"));
                    cs.setString(9, "");
                    cs.execute();
                } catch (Exception e) {
                    System.out.println("Kirim Det Gizi: " + e.getMessage());
                }
            }
            
             // Stored procedure terakhir: get_det_hibah
            cs = koneksi.prepareCall("{call get_det_hibah(?)}");
            cs.setString(1, hd_bpkad.getValueAt(i, 2).toString());
            cs.execute();
            rs = cs.getResultSet();

            // Memasukkan hasil dari get_det_penerimaan
            while(rs.next()) {
                try {
                    cs = SqlServ.prepareCall("{call sp_InsertPenerimaanDet010206(?,?,?,?,?,?,?,?,?)}");
                    cs.setString(1, hd_bpkad.getValueAt(i, 5).toString());
                    cs.setString(2, rs.getString("kode_brng"));
                    cs.setDouble(3, rs.getDouble("jumlah"));
                    cs.setDouble(4, rs.getDouble("h_hibah"));
                    cs.setDate(5, rs.getDate("kadaluarsa"));
                    cs.setString(6, rs.getString("satuan"));
                    cs.setString(7, rs.getString("nama_brng"));
                    cs.setString(8, rs.getString("kd_ObjectRsSub"));
                    cs.setString(9, rs.getString("no_batch"));
                    cs.execute();
                } catch (Exception e) {
                    System.out.println("Kirim Det Farmasi Hibah: " + e.getMessage());
                }
            }
            
        }
    } catch(Exception e) {
        System.out.println("Kirim Det: " + e.getMessage());
    } finally {
        System.out.println("Sukses");
    }
}

    
    private void hps_hd_bpkadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hps_hd_bpkadActionPerformed
        hps_head_bpkad();
    }//GEN-LAST:event_hps_hd_bpkadActionPerformed

    private void hps_det_bpkadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hps_det_bpkadActionPerformed
        hps_det_bpkad();
    }//GEN-LAST:event_hps_det_bpkadActionPerformed

    private void det_bpkadMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_det_bpkadMouseReleased
        if (evt.isPopupTrigger()) {
            PP1.show(evt.getComponent(), evt.getX(), evt.getY());
        }
    }//GEN-LAST:event_det_bpkadMouseReleased

    private void hd_bpkadMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hd_bpkadMouseReleased
         if (evt.isPopupTrigger()) {
            PP2.show(evt.getComponent(), evt.getX(), evt.getY());
        }
    }//GEN-LAST:event_hd_bpkadMouseReleased

    private void hd_aminoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hd_aminoMouseReleased
        if(evt.isPopupTrigger()){
            PP3.show(evt.getComponent(), evt.getX(), evt.getY());
        }
    }//GEN-LAST:event_hd_aminoMouseReleased

    private void dtl_aminoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dtl_aminoMouseReleased
        if(evt.isPopupTrigger()){
            PP4.show(evt.getComponent(), evt.getX(), evt.getY());
        }
    }//GEN-LAST:event_dtl_aminoMouseReleased

    private void hps_sbg_det_bpkadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hps_sbg_det_bpkadActionPerformed
        for(int i= dt_BPKAD.getRowCount()-1; i>=0; i--){
        Boolean isCek = (Boolean)det_bpkad.getValueAt(i, 1);
        if (isCek!=null && isCek){
                try{
                   cs = SqlServ.prepareCall("{call sp_DeletePenerimaanDet010206(?)}");
                   cs.setString(1, det_bpkad.getValueAt(i, 2).toString());
                   cs.execute();
                   dt_BPKAD.removeRow(i);
                }catch(Exception e){
                   System.out.println("Error HD BA BPKAD : "+e.getMessage());
                }
            }
        }
    }//GEN-LAST:event_hps_sbg_det_bpkadActionPerformed

    private void hps_sbg_ba_bpkadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hps_sbg_ba_bpkadActionPerformed
       for(int i= tr_BPKAD.getRowCount()-1; i>=0; i--){
        Boolean isCek = (Boolean)hd_bpkad.getValueAt(i, 1);
        if (isCek!=null && isCek){
                try{
                   cs = SqlServ.prepareCall("{call sp_DeletePenerimaan010206(?)}");
                   cs.setString(1, hd_bpkad.getValueAt(i, 2).toString());
                   cs.execute();
                   tr_BPKAD.removeRow(i);
                }catch(Exception e){
                   System.out.println("Error Det BA BPKAD : "+e.getMessage());
                }
            }
        }
    }//GEN-LAST:event_hps_sbg_ba_bpkadActionPerformed

    private void krm_sbg_ba_aminoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_krm_sbg_ba_aminoActionPerformed
//        for(int i= tr_amino.getRowCount()-1; i>=0; i--){
//        Boolean isCek = (Boolean)hd_amino.getValueAt(i, 1);
//        if (isCek!=null && isCek){
                kirim_ba_amino_cek();
//            }
//        }
    }//GEN-LAST:event_krm_sbg_ba_aminoActionPerformed
   
    private void krm_ba_aminoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_krm_ba_aminoActionPerformed
        kirim_ba_amino();  
    }//GEN-LAST:event_krm_ba_aminoActionPerformed

    public void isCek(){
       
        panelisi2.setEnabled(akses.getbridgingBPKAD());
//        if(akses.getkode().equals("Admin Utama")){
//            MnRestore.setEnabled(true);
//        }else{
//            MnRestore.setEnabled(false);
//        }
//        TCari.requestFocus();
    }
    private void krm_det_aminoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_krm_det_aminoActionPerformed
        ins_det_amino();        
    }//GEN-LAST:event_krm_det_aminoActionPerformed

    private void ins_sbg_det_umum(){
        try{   
            for(int i= dt_amino.getRowCount()-1; i>=0; i--){
               Boolean isCek = (Boolean)dt_amino.getValueAt(i, 1);
                Boolean isCek2 = (Boolean)hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 1);
              if (isCek && isCek2!=null){
              cs = koneksi.prepareCall("{call get_det_umum(?)}"); // get Data Umum
              cs.setString(1, hd_bpkad.getValueAt(i, 2).toString());
              cs.execute();
              rs = cs.getResultSet();
              while(rs.next()){
                  try{
                        cs=SqlServ.prepareCall("{call sp_InsertPenerimaanDet010206(?,?,?,?,?,?,?,?,?)}");
                        cs.setString(1,hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 5).toString());
                        cs.setString(2, rs.getString("kode_brng"));
                        cs.setDouble(3, rs.getDouble("jumlah"));
                        cs.setDouble(4, rs.getDouble("harga"));
                        cs.setTimestamp(5, java.sql.Timestamp.valueOf("2026-01-01 00:00:00"));
                        cs.setString(6, rs.getString("kode_sat"));
                        cs.setString(7, rs.getString("nama_brng"));
                        cs.setString(8, rs.getString("kd_ObjectRsSub"));
                        cs.setString(9, "");
                        cs.execute();
                  }catch(Exception e){
                      System.out.println("Kirim Det Sbg Amino : "+e.getMessage());
                  }
              }
              } 
            }
            }catch(Exception e){
                  System.out.println("Kirim Det : "+ e.getMessage());
            }finally{
                    System.out.println("Sukses");
            }     
    }
    private void ins_sbg_det_farmasi(){
        try{   
            for(int i= dt_amino.getRowCount()-1; i>=0; i--){
               Boolean isCek = (Boolean)dt_amino.getValueAt(i, 1);
               Boolean isCek2 = (Boolean)hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 1);
              if (isCek && isCek2!=null){
//              cs = koneksi.prepareCall("{call get_det_penerimaan(?)}"); // get Data Farmasi
//              cs.setString(1, hd_bpkad.getValueAt(i, 2).toString());
//              cs.execute();
//              rs = cs.getResultSet();
//              while(rs.next()){
                  try{
                        cs=SqlServ.prepareCall("{call sp_InsertPenerimaanDet010206(?,?,?,?,?,?,?,?,?)}");
                        cs.setString(1, hd_bpkad.getValueAt(hd_bpkad.getSelectedRow(), 5).toString());
                        cs.setString(2, dtl_amino.getValueAt(i, 3).toString());
                        cs.setString(3, dtl_amino.getValueAt(i, 6).toString());
                        cs.setString(4, dtl_amino.getValueAt(i, 7).toString());
                        cs.setString(5, dtl_amino.getValueAt(i, 9).toString());
                        cs.setString(6, dtl_amino.getValueAt(i, 5).toString());
                        cs.setString(7, dtl_amino.getValueAt(i, 4).toString());
                        cs.setString(8, dtl_amino.getValueAt(i, 10).toString());
                        cs.setString(9, dtl_amino.getValueAt(i, 8).toString());
                        cs.execute();
                  }catch(Exception e){
                      System.out.println("Kirim Det Sbg Amino : "+e.getMessage());
                  }
//              }
              } 
            }
            }catch(Exception e){
                  System.out.println("Kirim Det : "+ e.getMessage());
            }
//                finally{
//                    System.out.println("Sukses");
//            }   
    }
    private void ins_sbg_det_gizi(){
        try{   
            for(int i= tr_amino.getRowCount()-1; i>=0; i--){
               Boolean isCek = (Boolean)hd_amino.getValueAt(i, 1);
              if (isCek){
              cs = koneksi.prepareCall("{call get_det_penerimaan(?)}"); // get Data Gizi
              cs.setString(1, hd_bpkad.getValueAt(i, 2).toString());
              cs.execute();
              rs = cs.getResultSet();
              while(rs.next()){
                  try{
                        cs=SqlServ.prepareCall("{call sp_InsertPenerimaanDet010206(?,?,?,?,?,?,?,?,?)}");
                        cs.setString(1, hd_bpkad.getValueAt(i, 5).toString());
                        cs.setString(2, rs.getString("kode_brng"));
                        cs.setDouble(3, rs.getDouble("jumlah"));
                        cs.setDouble(4, rs.getDouble("harga"));
                        cs.setDate(5, rs.getDate("kadaluarsa"));
                        cs.setString(6, rs.getString("satuan"));
                        cs.setString(7, rs.getString("nama_brng"));
                        cs.setString(8, rs.getString("kd_ObjectRsSub"));
                        cs.setString(9, rs.getString("no_batch"));
                        cs.execute();
                  }catch(Exception e){
                      System.out.println("Kirim Det Sbg Amino : "+e.getMessage());
                  }
              }
              } 
            }
            }catch(Exception e){
                  System.out.println("Kirim Det : "+ e.getMessage());
            }finally{
                    System.out.println("Sukses");
            }   
    }
    
    private void krm_sbg_det_aminoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_krm_sbg_det_aminoActionPerformed
//        for(int i= tr_amino.getRowCount()-1; i>=0; i--){
//        Boolean isCek = (Boolean)hd_amino.getValueAt(i, 1);
//        if (isCek!=null && isCek){
                if (cbGdg.getSelectedItem().equals("Umum")){
                    ins_sbg_det_umum();
                }else if(cbGdg.getSelectedItem().equals("Farmasi")){
                    ins_sbg_det_farmasi();
                }else{
                    ins_sbg_det_gizi();
                }
//            }
//        }
    }//GEN-LAST:event_krm_sbg_det_aminoActionPerformed

    private void button5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button5ActionPerformed
        // TODO add your handling code here
        
        if (cbGdg1.getSelectedItem().equals("Umum")){
           try{
                    cs = koneksi.prepareCall("{CALL so_umum(?, ?)}");
                    cs.setString(1, Valid.SetTgl(tgl3.getSelectedItem()+"")+" 00:00:00");
                    cs.setString(2, Valid.SetTgl(tgl4.getSelectedItem()+"")+" 23:59:59");
                    cs.execute();
                    int jml = 1;
                    rs = cs.getResultSet();
                    so_amino.setRowCount(0);
                    while(rs.next()){
                        so_amino.addRow(new Object[]{
                      rs.getString("periode"),false,rs.getString("PBSUBK"),rs.getString("kode_brng"),
                        rs.getDouble("stokakhir")
                        });
                        jml++;
                    }
                }catch (Exception e){
                    System.out.println("ErrorHdAmino : "+e.getMessage());
                    System.out.println("Error saat memuat data dari gudang " + cbGdg1.getSelectedItem() + ": " + e.getMessage());
                }
               
            }
        else if (cbGdg1.getSelectedItem().equals("Farmasi")){
           try{
                    cs = koneksi.prepareCall("{CALL so_farmasi(?, ?)}");
                    cs.setString(1, Valid.SetTgl(tgl3.getSelectedItem()+"")+" 00:00:00");
                    cs.setString(2, Valid.SetTgl(tgl4.getSelectedItem()+"")+" 23:59:59");
                    cs.execute();
                    int jml = 1;
                    rs = cs.getResultSet();
                    so_amino.setRowCount(0);
                    while(rs.next()){
                        so_amino.addRow(new Object[]{
                      rs.getString("periode"),false,rs.getString("PBSUBK"),rs.getString("kode_brng"),
                        rs.getDouble("stokakhir")
                        });
                        jml++;
                    }
        // Menampilkan semua detail dari setiap no_faktur yang ditemukan
    } catch (Exception e) {
        System.out.println("ErrorHdAmino: " + e.getMessage());
        System.out.println("Error saat memuat data dari gudang " + cbGdg1.getSelectedItem() + ": " + e.getMessage());
    }
}else { 
                try {
        // Menjalankan prosedur tersimpan untuk header Farmasi
        cs = koneksi.prepareCall("{call so_gizi(?,?)}");
        cs.setString(1, Valid.SetTgl(tgl3.getSelectedItem()+"")+" 00:00:00");
        cs.setString(2, Valid.SetTgl(tgl4.getSelectedItem()+"")+" 23:59:59");
        cs.execute();
        int jml = 1;
        rs = cs.getResultSet();
        so_amino.setRowCount(0);  // Mengosongkan tabel header farmasi sebelumnya
      while(rs.next()){
                        so_amino.addRow(new Object[]{
                      rs.getString("periode"),false,rs.getString("PBSUBK"),rs.getString("kode_brng"),
                        rs.getDouble("stokakhir")
                        });
                        jml++;
        }
        // Menampilkan semua detail dari setiap no_faktur yang ditemukan
          } catch (Exception e) {
        System.out.println("ErrorHdAmino: " + e.getMessage());
        System.out.println("Error saat memuat data dari gudang " + cbGdg1.getSelectedItem() + ": " + e.getMessage());
    }
            }
        
    }//GEN-LAST:event_button5ActionPerformed

    private void button6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_button6ActionPerformed

    private void so_bpkadMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_so_bpkadMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_so_bpkadMousePressed

    private void so_bpkadMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_so_bpkadMouseReleased
           if(evt.isPopupTrigger()){
            PP5.show(evt.getComponent(), evt.getX(), evt.getY());
    }               
    }//GEN-LAST:event_so_bpkadMouseReleased

    private void dt_soMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dt_soMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_dt_soMousePressed

    private void dt_soMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dt_soMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_dt_soMouseReleased

    private void krm_det_soActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_krm_det_soActionPerformed
        // TODO add your handling code here:
        ins_det_so();
    }//GEN-LAST:event_krm_det_soActionPerformed
private void ins_det_so() {
   
try {
    int totalData = so_bpkad.getRowCount();
    int successCount = 0;
    int failureCount = 0;
    StringBuilder failureDetails = new StringBuilder();

    for (int i = 0; i < totalData; i++) {
        // Cek apakah baris dicentang (kolom ke-1 biasanya untuk checkbox)
        if (Boolean.FALSE.equals(so_bpkad.getValueAt(i, 1))) {
            try {
                String periode = so_bpkad.getValueAt(i, 0).toString();
                String pbsubk = so_bpkad.getValueAt(i, 2).toString();
                String kodeBarang = so_bpkad.getValueAt(i, 3).toString();
                double stok = Double.parseDouble(so_bpkad.getValueAt(i, 4).toString());

                // Kirim data ke SQL Server
                cs = SqlServ.prepareCall("{call sp_InsertHasilSO010206(?,?,?,?)}");
                cs.setString(1, periode);
                cs.setString(2, pbsubk);
                cs.setString(3, kodeBarang);
                cs.setDouble(4, stok);
                cs.execute();

                successCount++;  // Increment count if successful
            } catch (Exception e) {
                failureCount++;  // Increment failure count
                failureDetails.append("Row ke-").append(i).append(", Kode Barang: ")
                              .append(so_bpkad.getValueAt(i, 3)).append(" - ")
                              .append(e.getMessage()).append("\n");
                System.out.println("Error kirim data (row ke-" + i + ", Kode Barang: " + so_bpkad.getValueAt(i, 3) + "): " + e.getMessage());
            }
        }
    }

    // Menampilkan hasil pop-up
    if (failureCount == 0) {
        JOptionPane.showMessageDialog(null, "Data berhasil dikirim semua.", "Success", JOptionPane.INFORMATION_MESSAGE);
    } else {
        String message = "Data gagal dikirim: " + failureCount + " item(s).\n";
        message += "Detail kegagalan:\n" + failureDetails.toString();
        JOptionPane.showMessageDialog(null, message, "Failure", JOptionPane.ERROR_MESSAGE);
    }
} catch (Exception e) {
    System.out.println("Error utama: " + e.getMessage());
} finally {
    System.out.println("Proses selesai kirim SO.");
}
}

    private void krm_sbg_det_soActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_krm_sbg_det_soActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_krm_sbg_det_soActionPerformed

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
            java.util.logging.Logger.getLogger(DlgBPKAD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DlgBPKAD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DlgBPKAD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DlgBPKAD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                DlgBPKAD dialog = new DlgBPKAD(new javax.swing.JFrame(), true);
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
    private javax.swing.JPopupMenu PP1;
    private javax.swing.JPopupMenu PP2;
    private javax.swing.JPopupMenu PP3;
    private javax.swing.JPopupMenu PP4;
    private javax.swing.JPopupMenu PP5;
    private widget.Button button3;
    private widget.Button button4;
    private widget.Button button5;
    private widget.Button button6;
    private widget.ComboBox cbGdg;
    private widget.ComboBox cbGdg1;
    private widget.Table det_bpkad;
    private widget.Table dt_so;
    private widget.Table dtl_amino;
    private widget.Table hd_amino;
    private widget.Table hd_bpkad;
    private javax.swing.JMenuItem hps_det_bpkad;
    private javax.swing.JMenuItem hps_hd_bpkad;
    private javax.swing.JMenuItem hps_sbg_ba_bpkad;
    private javax.swing.JMenuItem hps_sbg_det_bpkad;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JMenuItem krm_ba_amino;
    private javax.swing.JMenuItem krm_det_amino;
    private javax.swing.JMenuItem krm_det_so;
    private javax.swing.JMenuItem krm_sbg_ba_amino;
    private javax.swing.JMenuItem krm_sbg_det_amino;
    private javax.swing.JMenuItem krm_sbg_det_so;
    private widget.Label label1;
    private widget.Label label2;
    private widget.Label label3;
    private widget.Label label4;
    private widget.Label label5;
    private widget.Label label6;
    private widget.PanelBiasa panelAMINO;
    private widget.PanelBiasa panelAMINO1;
    private widget.PanelBiasa panelBPKAD;
    private widget.PanelBiasa panelBPKAD1;
    private widget.PanelBiasa panelBwh;
    private widget.PanelBiasa panelBwh1;
    private widget.panelisi panelisi2;
    private widget.panelisi panelisi3;
    private widget.panelisi panelisi4;
    private widget.panelisi panelisi5;
    private widget.Table so_bpkad;
    private widget.Tanggal tgl1;
    private widget.Tanggal tgl2;
    private widget.Tanggal tgl3;
    private widget.Tanggal tgl4;
    // End of variables declaration//GEN-END:variables
}
