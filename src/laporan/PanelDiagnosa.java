/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package laporan;

import fungsi.WarnaTable;
import fungsi.WarnaTable2;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author khanzamedia
 */
public class PanelDiagnosa extends widget.panelisi {
    private final DefaultTableModel TabModeDiagnosaPasien,tabModeDiagnosa,tabModeProsedur,TabModeTindakanPasien, tabMode, TabModeDiagnosaPasienInacbg, TabModeTindakanPasienInacbg;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement pspenyakit,psdiagnosapasien,psprosedur,pstindakanpasien, ps;
    private ResultSet rs;
    private int jml=0,i=0,index=0;
    private String[] kode,nama,ciripny,keterangan,kategori,cirium,kode2,panjang,pendek,validcode,accpdx,asterisk,jumlah,vcode;
    private boolean[] pilih;
    public String norawat="",status="",norm="",tanggal1="",tanggal2="",keyword="";
    private WarnaTable2 warna=new WarnaTable2();
    /**
     * Creates new form panelDiagnosa
     */
    public PanelDiagnosa() {
        initComponents();
        TabModeDiagnosaPasien=new DefaultTableModel(null,new Object[]{
            "P","Tgl.Rawat","No.Rawat","No.R.M.","Nama Pasien","Kode","Nama Penyakit",
            "Status","Kasus","Prioritas"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class,java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbDiagnosaPasien.setModel(TabModeDiagnosaPasien);
        tbDiagnosaPasien.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDiagnosaPasien.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbDiagnosaPasien.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(160);
            }else if(i==5){
                column.setPreferredWidth(50);
            }else if(i==6){
                column.setPreferredWidth(350);
            }else if(i==7){
                column.setPreferredWidth(50);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(50);
            }
        }
        tbDiagnosaPasien.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeDiagnosa=new DefaultTableModel(null,new Object[]{
            "P","Kode","Nama Penyakit","Ciri-ciri Penyakit","Keterangan","Ktg.Penyakit","Ciri-ciri Umum","Valid Code","ACCPDX","Asterisk"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbDiagnosa.setModel(tabModeDiagnosa);
        //tbPenyakit.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbPenyakit.getBackground()));
        tbDiagnosa.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDiagnosa.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (i= 0; i < 10; i++) {
            TableColumn column = tbDiagnosa.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(40);
            }else if(i==2){
                column.setPreferredWidth(280);
            }else if(i==3){
                column.setPreferredWidth(285);
            }else if(i==4){
                column.setPreferredWidth(75);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(75);
            }else if(i==7){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==8){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==9){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        tbDiagnosa.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeProsedur=new DefaultTableModel(null,new Object[]{
            "P","Kode","Deskripsi Panjang","Deskripsi Pendek","Jml","Valid Code"}){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==4)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class,java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbProsedur.setModel(tabModeProsedur);
        //tbPenyakit.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbPenyakit.getBackground()));
        tbProsedur.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbProsedur.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbProsedur.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(50);
            }else if(i==2){
                column.setPreferredWidth(330);
            }else if(i==3){
                column.setPreferredWidth(330);
            }else if(i==4){
                column.setPreferredWidth(42);
            }else if(i==5){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        warna.kolom=4;
        tbProsedur.setDefaultRenderer(Object.class, warna);
        
        TabModeTindakanPasien=new DefaultTableModel(null,new Object[]{
            "P","Tgl.Rawat","No.Rawat","No.R.M.","Nama Pasien","Kode","Nama Prosedur","Status","Jumlah","Prioritas","Timestamp"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class,
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbTindakanPasien.setModel(TabModeTindakanPasien);
        tbTindakanPasien.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbTindakanPasien.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbTindakanPasien.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(160);
            }else if(i==5){
                column.setPreferredWidth(50);
            }else if(i==6){
                column.setPreferredWidth(300);
            }else if(i==7){
                column.setPreferredWidth(50);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(50);
            }else if(i==10){
                column.setPreferredWidth(150);
            }
        }
        tbTindakanPasien.setDefaultRenderer(Object.class, new WarnaTable());
           
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","Nama Pasien","Tanggal","Jam","Diagnosa","Petugas Casemix"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDiagnosaCasemix.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbDiagnosaCasemix.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDiagnosaCasemix.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbDiagnosaCasemix.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(150);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(100);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==6){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        tbDiagnosaCasemix.setDefaultRenderer(Object.class, new WarnaTable());
        
        TabModeDiagnosaPasienInacbg=new DefaultTableModel(null,new Object[]{
            "P","Tgl.Rawat","No.Rawat","No.R.M.","Nama Pasien","Kode","Nama Penyakit",
            "Status","Kasus","Prioritas"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class,java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbDiagnosaPasien1.setModel(TabModeDiagnosaPasienInacbg);
        tbDiagnosaPasien1.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDiagnosaPasien1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbDiagnosaPasien1.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(160);
            }else if(i==5){
                column.setPreferredWidth(50);
            }else if(i==6){
                column.setPreferredWidth(350);
            }else if(i==7){
                column.setPreferredWidth(50);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(50);
            }
        }
        tbDiagnosaPasien1.setDefaultRenderer(Object.class, new WarnaTable());
        
        TabModeTindakanPasienInacbg=new DefaultTableModel(null,new Object[]{
            "P","Tgl.Rawat","No.Rawat","No.R.M.","Nama Pasien","Kode","Nama Prosedur","Status","Jumlah","Prioritas","Timestamp"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class,
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbTindakanPasien1.setModel(TabModeTindakanPasienInacbg);
        tbTindakanPasien1.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbTindakanPasien1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbTindakanPasien1.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(160);
            }else if(i==5){
                column.setPreferredWidth(50);
            }else if(i==6){
                column.setPreferredWidth(300);
            }else if(i==7){
                column.setPreferredWidth(50);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(50);
            }else if(i==10){
                column.setPreferredWidth(150);
            }
        }
        tbTindakanPasien1.setDefaultRenderer(Object.class, new WarnaTable());
        
        Diagnosa.setDocument(new batasInput((byte)100).getKata(Diagnosa));
        Prosedur.setDocument(new batasInput((byte)100).getKata(Prosedur));
        
        if(koneksiDB.CARICEPAT().equals("aktif")){
            Diagnosa.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(Diagnosa.getText().length()>2){
                        tampildiagnosa();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(Diagnosa.getText().length()>2){
                        tampildiagnosa();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(Diagnosa.getText().length()>2){
                        tampildiagnosa();
                    }
                }
            });
        } 
        
        if(koneksiDB.CARICEPAT().equals("aktif")){
            Prosedur.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(Prosedur.getText().length()>2){
//                        tampilprosedure();
                        tampilprosedur();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(Prosedur.getText().length()>2){
//                        tampilprosedure();
                        tampilprosedur();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(Prosedur.getText().length()>2){
//                        tampilprosedure();
                        tampilprosedur();
                    }
                }
            });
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

        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnStatusBaru = new javax.swing.JMenuItem();
        MnStatusLama = new javax.swing.JMenuItem();
        TabRawat = new javax.swing.JTabbedPane();
        ScrollInput = new widget.ScrollPane();
        FormData = new widget.PanelBiasa();
        jLabel13 = new widget.Label();
        Diagnosa = new widget.TextBox();
        BtnCariPenyakit = new widget.Button();
        btnTambahPenyakit = new widget.Button();
        Scroll1 = new widget.ScrollPane();
        tbDiagnosa = new widget.Table();
        jLabel15 = new widget.Label();
        Prosedur = new widget.TextBox();
        btnTambahProsedur = new widget.Button();
        BtnCariProsedur = new widget.Button();
        Scroll2 = new widget.ScrollPane();
        tbProsedur = new widget.Table();
        internalFrame2 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbDiagnosaPasien = new widget.Table();
        internalFrame3 = new widget.InternalFrame();
        Scroll3 = new widget.ScrollPane();
        tbTindakanPasien = new widget.Table();
        internalFrame4 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        label6 = new widget.Label();
        diagnosaCasemix = new widget.TextBox();
        Scroll4 = new widget.ScrollPane();
        tbDiagnosaCasemix = new widget.Table();
        internalFrame5 = new widget.InternalFrame();
        Scroll5 = new widget.ScrollPane();
        tbDiagnosaPasien1 = new widget.Table();
        internalFrame6 = new widget.InternalFrame();
        Scroll6 = new widget.ScrollPane();
        tbTindakanPasien1 = new widget.Table();

        MnStatusBaru.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnStatusBaru.setForeground(new java.awt.Color(50, 50, 50));
        MnStatusBaru.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnStatusBaru.setText("Status Penyakit Baru");
        MnStatusBaru.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnStatusBaru.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnStatusBaru.setPreferredSize(new java.awt.Dimension(170, 26));
        MnStatusBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnStatusBaruActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnStatusBaru);

        MnStatusLama.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnStatusLama.setForeground(new java.awt.Color(50, 50, 50));
        MnStatusLama.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnStatusLama.setText("Status Penyakit Lama");
        MnStatusLama.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnStatusLama.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnStatusLama.setIconTextGap(5);
        MnStatusLama.setPreferredSize(new java.awt.Dimension(170, 26));
        MnStatusLama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnStatusLamaActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnStatusLama);

        setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat.setBackground(new java.awt.Color(255, 255, 253));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        ScrollInput.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollInput.setOpaque(true);

        FormData.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        FormData.setPreferredSize(new java.awt.Dimension(865, 417));
        FormData.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                FormDataMouseClicked(evt);
            }
        });
        FormData.setLayout(null);

        jLabel13.setText("Diagnosa :");
        FormData.add(jLabel13);
        jLabel13.setBounds(0, 10, 68, 23);

        Diagnosa.setHighlighter(null);
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        FormData.add(Diagnosa);
        Diagnosa.setBounds(71, 10, 687, 23);

        BtnCariPenyakit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariPenyakit.setMnemonic('1');
        BtnCariPenyakit.setToolTipText("Alt+1");
        BtnCariPenyakit.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCariPenyakit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariPenyakitActionPerformed(evt);
            }
        });
        FormData.add(BtnCariPenyakit);
        BtnCariPenyakit.setBounds(761, 10, 28, 23);

        btnTambahPenyakit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        btnTambahPenyakit.setMnemonic('2');
        btnTambahPenyakit.setToolTipText("Alt+2");
        btnTambahPenyakit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahPenyakitActionPerformed(evt);
            }
        });
        FormData.add(btnTambahPenyakit);
        btnTambahPenyakit.setBounds(792, 10, 28, 23);

        Scroll1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)));
        Scroll1.setOpaque(true);
        Scroll1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Scroll1MouseClicked(evt);
            }
        });

        tbDiagnosa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDiagnosaMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tbDiagnosaMousePressed(evt);
            }
        });
        tbDiagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbDiagnosaKeyPressed(evt);
            }
        });
        Scroll1.setViewportView(tbDiagnosa);

        FormData.add(Scroll1);
        Scroll1.setBounds(11, 36, 810, 165);

        jLabel15.setText("Prosedur :");
        FormData.add(jLabel15);
        jLabel15.setBounds(0, 211, 68, 23);

        Prosedur.setHighlighter(null);
        Prosedur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ProsedurKeyPressed(evt);
            }
        });
        FormData.add(Prosedur);
        Prosedur.setBounds(71, 211, 687, 23);

        btnTambahProsedur.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        btnTambahProsedur.setMnemonic('2');
        btnTambahProsedur.setToolTipText("Alt+2");
        btnTambahProsedur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahProsedurActionPerformed(evt);
            }
        });
        FormData.add(btnTambahProsedur);
        btnTambahProsedur.setBounds(792, 211, 28, 23);

        BtnCariProsedur.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariProsedur.setMnemonic('1');
        BtnCariProsedur.setToolTipText("Alt+1");
        BtnCariProsedur.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCariProsedur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariProsedurActionPerformed(evt);
            }
        });
        FormData.add(BtnCariProsedur);
        BtnCariProsedur.setBounds(761, 211, 28, 23);

        Scroll2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)));
        Scroll2.setOpaque(true);
        Scroll2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Scroll2MouseClicked(evt);
            }
        });

        tbProsedur.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbProsedur.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbProsedurMouseClicked(evt);
            }
        });
        Scroll2.setViewportView(tbProsedur);

        FormData.add(Scroll2);
        Scroll2.setBounds(11, 237, 810, 165);

        ScrollInput.setViewportView(FormData);

        TabRawat.addTab("Input Data", ScrollInput);

        internalFrame2.setBorder(null);
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll.setOpaque(true);

        tbDiagnosaPasien.setAutoCreateRowSorter(true);
        tbDiagnosaPasien.setComponentPopupMenu(jPopupMenu1);
        Scroll.setViewportView(tbDiagnosaPasien);

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Data Diagnosa iDRG", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll3.setOpaque(true);

        tbTindakanPasien.setAutoCreateRowSorter(true);
        tbTindakanPasien.setComponentPopupMenu(jPopupMenu1);
        tbTindakanPasien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbTindakanPasienMouseClicked(evt);
            }
        });
        Scroll3.setViewportView(tbTindakanPasien);

        internalFrame3.add(Scroll3, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Data Prosedur iDRG", internalFrame3);

        internalFrame4.setBorder(null);
        internalFrame4.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setPreferredSize(new java.awt.Dimension(102, 70));

        FormInput.setBackground(new java.awt.Color(204, 255, 255));
        FormInput.setPreferredSize(new java.awt.Dimension(100, 70));
        FormInput.setLayout(null);

        label6.setText("Diagnosa : ");
        FormInput.add(label6);
        label6.setBounds(0, 20, 100, 20);
        FormInput.add(diagnosaCasemix);
        diagnosaCasemix.setBounds(110, 20, 470, 24);

        scrollPane1.setViewportView(FormInput);

        internalFrame4.add(scrollPane1, java.awt.BorderLayout.PAGE_START);

        Scroll4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll4.setOpaque(true);

        tbDiagnosaCasemix.setAutoCreateRowSorter(true);
        tbDiagnosaCasemix.setComponentPopupMenu(jPopupMenu1);
        Scroll4.setViewportView(tbDiagnosaCasemix);

        internalFrame4.add(Scroll4, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Diagnosa Casemix", internalFrame4);

        internalFrame5.setBorder(null);
        internalFrame5.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll5.setOpaque(true);

        tbDiagnosaPasien1.setAutoCreateRowSorter(true);
        tbDiagnosaPasien1.setComponentPopupMenu(jPopupMenu1);
        Scroll5.setViewportView(tbDiagnosaPasien1);

        internalFrame5.add(Scroll5, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Data Diagnosa INACBG", internalFrame5);

        internalFrame6.setBorder(null);
        internalFrame6.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll6.setOpaque(true);

        tbTindakanPasien1.setAutoCreateRowSorter(true);
        tbTindakanPasien1.setComponentPopupMenu(jPopupMenu1);
        tbTindakanPasien1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbTindakanPasien1MouseClicked(evt);
            }
        });
        Scroll6.setViewportView(tbTindakanPasien1);

        internalFrame6.add(Scroll6, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Data Prosedur INACBG", internalFrame6);

        add(TabRawat, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            tampildiagnosa();            
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            if(akses.getpenyakit()==true){
                btnTambahPenyakitActionPerformed(null);
            }
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbDiagnosa.requestFocus();
        }
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void BtnCariPenyakitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariPenyakitActionPerformed
        tampildiagnosa();
    }//GEN-LAST:event_BtnCariPenyakitActionPerformed

    private void btnTambahPenyakitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahPenyakitActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        DlgPenyakit tariflab=new DlgPenyakit(null,false);
        tariflab.emptTeks();
        tariflab.isCek();
        tariflab.setSize(this.getWidth(),this.getHeight()+100);
        tariflab.setLocationRelativeTo(this);
        tariflab.setVisible(true);
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_btnTambahPenyakitActionPerformed

    private void ProsedurKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ProsedurKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            tampilprosedur();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            if(akses.geticd9()==true){
                btnTambahProsedurActionPerformed(null);
            }
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbProsedur.requestFocus();
        }
    }//GEN-LAST:event_ProsedurKeyPressed

    private void btnTambahProsedurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahProsedurActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        DlgICD9 tariflab=new DlgICD9(null,false);
        tariflab.emptTeks();
        tariflab.isCek();
        tariflab.setSize(this.getWidth(),this.getHeight()+100);
        tariflab.setLocationRelativeTo(this);
        tariflab.setVisible(true);
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_btnTambahProsedurActionPerformed

    private void BtnCariProsedurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariProsedurActionPerformed
        tampilprosedur();
    }//GEN-LAST:event_BtnCariProsedurActionPerformed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        pilihTab();
    }//GEN-LAST:event_TabRawatMouseClicked

    private void MnStatusBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnStatusBaruActionPerformed
        if(norawat.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu pasien...!!!");
        }else{
            Sequel.queryu2("update diagnosa_pasien set status_penyakit='Baru' where no_rawat=? and kd_penyakit=?",2,new String[]{
                tbDiagnosaPasien.getValueAt(tbDiagnosaPasien.getSelectedRow(),2).toString(),tbDiagnosaPasien.getValueAt(tbDiagnosaPasien.getSelectedRow(),5).toString()
            });
            tampil();
        }
    }//GEN-LAST:event_MnStatusBaruActionPerformed

    private void MnStatusLamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnStatusLamaActionPerformed
        if(norawat.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu pasien...!!!");
        }else{
            Sequel.queryu2("update diagnosa_pasien set status_penyakit='Lama' where no_rawat=? and kd_penyakit=?",2,new String[]{
                tbDiagnosaPasien.getValueAt(tbDiagnosaPasien.getSelectedRow(),2).toString(),tbDiagnosaPasien.getValueAt(tbDiagnosaPasien.getSelectedRow(),5).toString()
            });
            tampil();
        }
    }//GEN-LAST:event_MnStatusLamaActionPerformed

    private void tbTindakanPasienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTindakanPasienMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbTindakanPasienMouseClicked

    private void Scroll2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Scroll2MouseClicked
        // TODO add your handling code here:
//        for (int i = 0; i < tbTindakanPasien.getRowCount(); i++) {
//            if (tbTindakanPasien.getValueAt(i, 0) != null && tbTindakanPasien.getValueAt(i, 0).toString().equals("true")) {
//                String kodeDiagnosa = tbTindakanPasien.getValueAt(i, 1).toString();
//                Object kolom5 = tbTindakanPasien.getValueAt(i, 5);
//
//                int nilai = 0;
//                try {
//                    nilai = Integer.parseInt(kolom5.toString());
//                } catch (Exception e) {
//                    nilai = 0; // fallback jika parsing gagal
//                }
//
//                if (nilai == 0) {
//                    JOptionPane.showMessageDialog(FormInput, 
//                        "Kode diagnosis " + kodeDiagnosa + " tidak valid untuk grouping.");
//                }
//            }
//        }
//        if(tbTindakanPasien.getValueAt(i,0).toString().equals("true")){
//            if (tbTindakanPasien.getValueAt(i,5).toString() == 0) {
//                JOptionPane.showMessageDialog(FormInput, "This diagnosis code" + tbTindakanPasien.getValueAt(i,1).toString() + "is not valid for grouping");
//            }
//        }
    }//GEN-LAST:event_Scroll2MouseClicked

    private void Scroll1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Scroll1MouseClicked
        // TODO add your handling code here:
        validcodediagnosa();
    }//GEN-LAST:event_Scroll1MouseClicked

    private void tbDiagnosaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDiagnosaMouseClicked
        // TODO add your handling code here:
        validcodediagnosa();
//        for (int i = 0; i < tbDiagnosa.getRowCount(); i++) {
//            if (tbDiagnosa.getValueAt(i, 0) != null && tbDiagnosa.getValueAt(i, 0).toString().equals("true")) {
//                String kodeDiagnosa = tbDiagnosa.getValueAt(i, 1).toString();
////                Object vc = tbDiagnosa.getValueAt(i, 7);
//                Object vc = Sequel.cariIsi("select penyakit_idrg.validcode from penyakit_idrg where penyakit_idrg.kd_penyakit = ?",kodeDiagnosa);
//                Object acc = tbDiagnosa.getValueAt(i, 8);
//                Object ax = tbDiagnosa.getValueAt(i, 9);
//
//                int validcode = 0;
//                try {
//                    validcode = Integer.parseInt(vc.toString());
//                } catch (Exception e) {
//                    validcode = 0;
//                }
//
//                String accpdx = "N";
//                try {
//                    accpdx = acc.toString();
//                } catch (Exception e) {
//                    accpdx = "N"; 
//                }
//                
//                int asterisk = 0;
//                try {
//                    asterisk = Integer.parseInt(ax.toString());
//                } catch (Exception e) {
//                    asterisk = 0;
//                }
//
//                if (validcode == 0) {
//                    tbDiagnosa.setValueAt(false, i, 0);
//                    JOptionPane.showMessageDialog(FormInput, 
//                        "This diagnosis code " + kodeDiagnosa + " is not valid for grouping.");
//                }
//
//                if (accpdx.equals("N")||asterisk == 1) {
//                    if(Sequel.cariInteger("select count(*) from diagnosa_pasien where diagnosa_pasien.no_rawat=?",norawat)==0){
//                        tbDiagnosa.setValueAt(false, i, 0);
//                        JOptionPane.showMessageDialog(FormInput, 
//                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
//                    }
//                }
//            }
//        }
    }//GEN-LAST:event_tbDiagnosaMouseClicked

    private void tbProsedurMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbProsedurMouseClicked
        // TODO add your handling code here:
        validcodeprosedure();
//        for (int i = 0; i < tbProsedur.getRowCount(); i++) {
//            if (tbProsedur.getValueAt(i, 0) != null && tbProsedur.getValueAt(i, 0).toString().equals("true")) {
//                String kodeDiagnosa = tbProsedur.getValueAt(i, 1).toString();
//                Object kolom5 = tbProsedur.getValueAt(i, 5);
//                
//                int nilai = 0;
//                nilai = Integer.parseInt(kolom5.toString());
//
////                int nilai = 0;
////                try {
////                    nilai = Integer.parseInt(kolom5.toString());
////                } catch (Exception e) {
////                    nilai = 0; // fallback jika parsing gagal
////                }
//
//                if (nilai == 0) {
//                    tbProsedur.setValueAt(false, i, 0);
//                    JOptionPane.showMessageDialog(FormInput, 
//                        "This diagnosis code " + kodeDiagnosa + " is not valid for grouping.");
//                }
//            }
//        }
    }//GEN-LAST:event_tbProsedurMouseClicked

    private void FormDataMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FormDataMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_FormDataMouseClicked

    private void tbDiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDiagnosaKeyPressed
        // TODO add your handling code here:
//        validcode();
        if(tabModeDiagnosa.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                validcodediagnosa();
            }
        }
    }//GEN-LAST:event_tbDiagnosaKeyPressed

    private void tbDiagnosaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDiagnosaMousePressed
        // TODO add your handling code here:
        validcodediagnosa();
    }//GEN-LAST:event_tbDiagnosaMousePressed

    private void tbTindakanPasien1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTindakanPasien1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbTindakanPasien1MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.Button BtnCariPenyakit;
    private widget.Button BtnCariProsedur;
    public widget.TextBox Diagnosa;
    public widget.PanelBiasa FormData;
    private widget.PanelBiasa FormInput;
    private javax.swing.JMenuItem MnStatusBaru;
    private javax.swing.JMenuItem MnStatusLama;
    private widget.TextBox Prosedur;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll1;
    private widget.ScrollPane Scroll2;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.ScrollPane Scroll5;
    private widget.ScrollPane Scroll6;
    public widget.ScrollPane ScrollInput;
    public javax.swing.JTabbedPane TabRawat;
    public widget.Button btnTambahPenyakit;
    public widget.Button btnTambahProsedur;
    private widget.TextBox diagnosaCasemix;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame4;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame6;
    private widget.Label jLabel13;
    private widget.Label jLabel15;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.Label label6;
    private widget.ScrollPane scrollPane1;
    public widget.Table tbDiagnosa;
    public widget.Table tbDiagnosaCasemix;
    public widget.Table tbDiagnosaPasien;
    public widget.Table tbDiagnosaPasien1;
    public widget.Table tbProsedur;
    public widget.Table tbTindakanPasien;
    public widget.Table tbTindakanPasien1;
    // End of variables declaration//GEN-END:variables
    public void tampil() {
        Valid.tabelKosong(TabModeDiagnosaPasien);
        try{            
            psdiagnosapasien=koneksi.prepareStatement("select reg_periksa.tgl_registrasi,diagnosa_pasien.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                    "diagnosa_pasien.kd_penyakit,penyakit_idrg.nm_penyakit, diagnosa_pasien.status,diagnosa_pasien.status_penyakit,diagnosa_pasien.prioritas, "+
                    "diagnosa_pasien.stts_icd "+
                    "from diagnosa_pasien inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join penyakit_idrg on diagnosa_pasien.kd_penyakit=penyakit_idrg.kd_penyakit "+
                    "where penyakit_idrg.stts_icd='ID' and diagnosa_pasien.stts_icd = 'ID' and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.no_rkm_medis like ? "+
                    (keyword.trim().equals("")?"":"and (diagnosa_pasien.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                    "pasien.nm_pasien like ? or diagnosa_pasien.kd_penyakit like ? or penyakit_idrg.nm_penyakit like ? or "+
                    "diagnosa_pasien.status_penyakit like ? or diagnosa_pasien.status like ?)")+
                    "order by reg_periksa.tgl_registrasi,diagnosa_pasien.prioritas ");
            try {
                psdiagnosapasien.setString(1,tanggal1);
                psdiagnosapasien.setString(2,tanggal2);
                psdiagnosapasien.setString(3,"%"+norm+"%"); 
                if(!keyword.trim().equals("")){
                    psdiagnosapasien.setString(4,"%"+keyword+"%");         
                    psdiagnosapasien.setString(5,"%"+keyword+"%");         
                    psdiagnosapasien.setString(6,"%"+keyword+"%");         
                    psdiagnosapasien.setString(7,"%"+keyword+"%");         
                    psdiagnosapasien.setString(8,"%"+keyword+"%");         
                    psdiagnosapasien.setString(9,"%"+keyword+"%");          
                    psdiagnosapasien.setString(10,"%"+keyword+"%");   
                }
                    
                rs=psdiagnosapasien.executeQuery();
                while(rs.next()){
                    TabModeDiagnosaPasien.addRow(new Object[]{
                        false,rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8),rs.getString(9),rs.getString(10)
                    });
                }            
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psdiagnosapasien!=null){
                    psdiagnosapasien.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public int getRecord(){
        if(TabRawat.getSelectedIndex()==0){
            i=0;
        }else if(TabRawat.getSelectedIndex()==1){
            i=tbDiagnosaPasien.getRowCount();
        }else if(TabRawat.getSelectedIndex()==2){
            i=tbTindakanPasien.getRowCount();
        }
        return i;
    }
    
    private void tampildiagnosa() {
        try{
            jml=0;
            for(i=0;i<tbDiagnosa.getRowCount();i++){
                if(tbDiagnosa.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }

            pilih=null;
            pilih=new boolean[jml];
            kode=null;
            kode=new String[jml];
            nama=null;
            nama=new String[jml];
            ciripny=null;
            ciripny=new String[jml];
            keterangan=null;
            keterangan=new String[jml];
            kategori=null;
            kategori=new String[jml];
            cirium=null;
            cirium=new String[jml];
            validcode=null;
            validcode=new String[jml];
            accpdx=null;
            accpdx=new String[jml];
            asterisk=null;
            asterisk=new String[jml];

            index=0; 
            for(i=0;i<tbDiagnosa.getRowCount();i++){
                if(tbDiagnosa.getValueAt(i,0).toString().equals("true")){
                    pilih[index]=true;
                    kode[index]=tbDiagnosa.getValueAt(i,1).toString();
                    nama[index]=tbDiagnosa.getValueAt(i,2).toString();
                    ciripny[index]=tbDiagnosa.getValueAt(i,3).toString();
                    keterangan[index]=tbDiagnosa.getValueAt(i,4).toString();
                    kategori[index]=tbDiagnosa.getValueAt(i,5).toString();
                    cirium[index]=tbDiagnosa.getValueAt(i,6).toString();
                    validcode[index]=tbDiagnosa.getValueAt(i,7).toString();
                    accpdx[index]=tbDiagnosa.getValueAt(i,8).toString();
                    asterisk[index]=tbDiagnosa.getValueAt(i,9).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabModeDiagnosa);
            for(i=0;i<jml;i++){
                tabModeDiagnosa.addRow(new Object[] {pilih[i],kode[i],nama[i],ciripny[i],keterangan[i],kategori[i],cirium[i],validcode[i],accpdx[i],asterisk[i]});
            }       

            pspenyakit=koneksi.prepareStatement("select penyakit_idrg.kd_penyakit,penyakit_idrg.nm_penyakit,penyakit_idrg.ciri_ciri,penyakit_idrg.keterangan, " +
                        "kategori_penyakit.nm_kategori,kategori_penyakit.ciri_umum,penyakit_idrg.validcode,penyakit_idrg.accpdx,penyakit_idrg.asterisk " +
                        "from kategori_penyakit inner join penyakit_idrg " +
                        "on penyakit_idrg.kd_ktg=kategori_penyakit.kd_ktg where  " +
                        " (penyakit_idrg.kd_penyakit like ? or " +
                        " penyakit_idrg.nm_penyakit like ? or " +
                        " penyakit_idrg.ciri_ciri like ? or " +
                        " penyakit_idrg.keterangan like ? or " +
                        " kategori_penyakit.nm_kategori like ? or " +
                        " kategori_penyakit.ciri_umum like ?) " +
                        " and penyakit_idrg.stts_icd = 'ID' " +
//                        "and penyakit_idrg.validcode = '1' " +
                        "order by penyakit_idrg.kd_penyakit LIMIT 1000");
            try {
                pspenyakit.setString(1,"%"+Diagnosa.getText().trim()+"%");
                pspenyakit.setString(2,"%"+Diagnosa.getText().trim()+"%");
                pspenyakit.setString(3,"%"+Diagnosa.getText().trim()+"%");
                pspenyakit.setString(4,"%"+Diagnosa.getText().trim()+"%");
                pspenyakit.setString(5,"%"+Diagnosa.getText().trim()+"%");
                pspenyakit.setString(6,"%"+Diagnosa.getText().trim()+"%");  
                rs=pspenyakit.executeQuery();
                while(rs.next()){
                    tabModeDiagnosa.addRow(new Object[]{false,rs.getString(1),
                                   rs.getString(2),
                                   rs.getString(3),
                                   rs.getString(4),
                                   rs.getString(5),
                                   rs.getString(6),
                                   rs.getString(7),
                                   rs.getString(8),
                                   rs.getString(9)});
                } 
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(pspenyakit!=null){
                    pspenyakit.close();
                }
            }           
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    private void tampilprosedur(){
        try{
            jml=0;
            for(i=0;i<tbProsedur.getRowCount();i++){
                if(tbProsedur.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }

            pilih=null;
            pilih=new boolean[jml];
            kode2=null;
            kode2=new String[jml];
            panjang=null;
            panjang=new String[jml];
            pendek=null;
            pendek=new String[jml];
            jumlah=null;
            jumlah=new String[jml];
            vcode=null;
            vcode=new String[jml];

            index=0; 
            for(i=0;i<tbProsedur.getRowCount();i++){
                if(tbProsedur.getValueAt(i,0).toString().equals("true")){
                    pilih[index]=true;
                    kode2[index]=tbProsedur.getValueAt(i,1).toString();
                    panjang[index]=tbProsedur.getValueAt(i,2).toString();
                    pendek[index]=tbProsedur.getValueAt(i,3).toString();
                    jumlah[index]=tbProsedur.getValueAt(i,4).toString();
                    vcode[index]=tbProsedur.getValueAt(i,5).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabModeProsedur);
            for(i=0;i<jml;i++){
                tabModeProsedur.addRow(new Object[] {pilih[i],kode2[i],panjang[i],pendek[i],jumlah[i],vcode[i]});
            }
            
            psprosedur=koneksi.prepareStatement("select *  from icd9_idrg where (icd9_idrg.kode like ? or "+
                    " icd9_idrg.deskripsi_panjang like ? or  icd9_idrg.deskripsi_pendek like ?) and icd9_idrg.stts_icd='ID' order by icd9_idrg.kode");
            try{
                psprosedur.setString(1,"%"+Prosedur.getText().trim()+"%");
                psprosedur.setString(2,"%"+Prosedur.getText().trim()+"%");
                psprosedur.setString(3,"%"+Prosedur.getText().trim()+"%");
                rs=psprosedur.executeQuery();
                while(rs.next()){
                    tabModeProsedur.addRow(new Object[]{
                        false,rs.getString(1),rs.getString(3),rs.getString(4),"",rs.getString(5)});
                }
            }catch(Exception ex){
                System.out.println(ex);
            }finally{
                if(rs != null){
                    rs.close();
                }
                if(psprosedur != null){
                    psprosedur.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    private void tampilprosedure() {
        try{
            jml=0;
            for(i=0;i<tbProsedur.getRowCount();i++){
                if(tbProsedur.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }

            pilih=null;
            pilih=new boolean[jml];
            kode2=null;
            kode2=new String[jml];
            panjang=null;
            panjang=new String[jml];
            pendek=null;
            pendek=new String[jml];

            index=0; 
            for(i=0;i<tbProsedur.getRowCount();i++){
                if(tbProsedur.getValueAt(i,0).toString().equals("true")){
                    pilih[index]=true;
                    kode2[index]=tbProsedur.getValueAt(i,1).toString();
                    panjang[index]=tbProsedur.getValueAt(i,2).toString();
                    pendek[index]=tbProsedur.getValueAt(i,3).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabModeProsedur);
            for(i=0;i<jml;i++){
                tabModeProsedur.addRow(new Object[] {pilih[i],kode2[i],panjang[i],pendek[i]});
            }
            
            psprosedur=koneksi.prepareStatement("select * from icd9 where kode like ? or "+
                    " deskripsi_panjang like ? or  deskripsi_pendek like ? order by kode");
            try{
                psprosedur.setString(1,"%"+Prosedur.getText().trim()+"%");
                psprosedur.setString(2,"%"+Prosedur.getText().trim()+"%");
                psprosedur.setString(3,"%"+Prosedur.getText().trim()+"%");
                rs=psprosedur.executeQuery();
                while(rs.next()){
                    tabModeProsedur.addRow(new Object[]{
                        false,rs.getString(1),rs.getString(2),rs.getString(3)});
                }
            }catch(Exception ex){
                System.out.println(ex);
            }finally{
                if(rs != null){
                    rs.close();
                }
                if(psprosedur != null){
                    psprosedur.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil2() {
        Valid.tabelKosong(TabModeTindakanPasien);
        try{            
            pstindakanpasien=koneksi.prepareStatement("select reg_periksa.tgl_registrasi,prosedur_pasien.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                    "prosedur_pasien.kode,icd9_idrg.deskripsi_panjang, prosedur_pasien.status,prosedur_pasien.jumlah, "+
                    "prosedur_pasien.prioritas, prosedur_pasien.timestamp,prosedur_pasien.jns "+
                    "from prosedur_pasien inner join reg_periksa on prosedur_pasien.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join icd9_idrg on prosedur_pasien.kode=icd9_idrg.kode "+
                    "where icd9_idrg.stts_icd = 'ID' and prosedur_pasien.jns = 'ID' and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.no_rkm_medis like ? "+
                    (keyword.trim().equals("")?"":"and (prosedur_pasien.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                    "pasien.nm_pasien like ? or prosedur_pasien.kode like ? or icd9_idrg.deskripsi_panjang like ? or "+
                    "prosedur_pasien.status like ?) ")+"order by reg_periksa.tgl_registrasi,prosedur_pasien.prioritas ");
            try {
                pstindakanpasien.setString(1,tanggal1);
                pstindakanpasien.setString(2,tanggal2);
                pstindakanpasien.setString(3,"%"+norm+"%");  
                if(!keyword.trim().equals("")){
                    pstindakanpasien.setString(4,"%"+keyword+"%");       
                    pstindakanpasien.setString(5,"%"+keyword+"%");        
                    pstindakanpasien.setString(6,"%"+keyword+"%");         
                    pstindakanpasien.setString(7,"%"+keyword+"%");         
                    pstindakanpasien.setString(8,"%"+keyword+"%");          
                    pstindakanpasien.setString(9,"%"+keyword+"%");  
                }
                     
                rs=pstindakanpasien.executeQuery();
                while(rs.next()){
                    TabModeTindakanPasien.addRow(new Object[]{false,rs.getString(1),
                                   rs.getString(2),
                                   rs.getString(3),
                                   rs.getString(4),
                                   rs.getString(5),
                                   rs.getString(6),
                                   rs.getString(7),
                                   rs.getString(8),
                                   rs.getString(9),
                                   rs.getString(10),
                                   rs.getString(11)});
                }            
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(pstindakanpasien!=null){
                    pstindakanpasien.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void setRM(String norawat,String norm,String tanggal1,String tanggal2,String status,String keyword){
        this.norawat=norawat;
        this.norm=norm;
        this.tanggal1=tanggal1;
        this.tanggal2=tanggal2;
        this.status=status;
        this.keyword=keyword;
    }
    
    public void simpan(){
        switch (TabRawat.getSelectedIndex()) {
            case 0:
                try {
                    koneksi.setAutoCommit(false);
                    index=1;
                    for(i=0;i<tbDiagnosa.getRowCount();i++){ 
                        if(tbDiagnosa.getValueAt(i,0).toString().equals("true")){
                            String kodeDiagnosa = tbDiagnosa.getValueAt(i, 1).toString();
                //                Object vc = tbDiagnosa.getValueAt(i, 7);
                            Object vc = Sequel.cariIsi("select penyakit_idrg.validcode from penyakit_idrg where penyakit_idrg.kd_penyakit = ?",kodeDiagnosa);
                            Object acc = tbDiagnosa.getValueAt(i, 8).toString();
                            Object ax = tbDiagnosa.getValueAt(i, 9);
                            
                            int validcode = 0;
                            try {
                                validcode = Integer.parseInt(vc.toString());
                            } catch (Exception e) {
                                validcode = 0;
                            }

                            int asterisk = 0;
                            try {
                                asterisk = Integer.parseInt(ax.toString());
                            } catch (Exception e) {
                                asterisk = 0;
                            }
                            
                            if (validcode == 0) {
                                tbDiagnosa.setValueAt(false, i, 0);
                                JOptionPane.showMessageDialog(FormInput, 
                                    "This diagnosis code " + kodeDiagnosa + " is not valid for grouping.");
                                
                            }else if (validcode == 1 && acc.equals("N")) {
//                                if (accpdx.equals("N")||asterisk == 1) {
                                    if(Sequel.cariInteger("select count(*) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.stts_icd = 'ID'",norawat)==0){
                                        tbDiagnosa.setValueAt(false, i, 0);
                                        JOptionPane.showMessageDialog(FormInput, 
                                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
                                    }else {
                                        if(Sequel.cariInteger(
                                                "select count(diagnosa_pasien.kd_penyakit) from diagnosa_pasien "+
                                                "inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                                                "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where "+
                                                "pasien.no_rkm_medis='"+norm+"' and diagnosa_pasien.kd_penyakit='"+tbDiagnosa.getValueAt(i,1).toString()+"'")>0){
                                            Sequel.menyimpan("diagnosa_pasien","?,?,?,?,?,?","Penyakit",6,new String[]{
                                                norawat,tbDiagnosa.getValueAt(i,1).toString(),status,
                                                Sequel.cariIsi("select ifnull(MAX(diagnosa_pasien.prioritas)+1,1) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and stts_icd='ID' and diagnosa_pasien.status='"+status+"'",norawat),
                                                "Lama","ID"
                                            });
                                        }else{
                                            Sequel.menyimpan("diagnosa_pasien","?,?,?,?,?,?","Penyakit",6,new String[]{
                                                norawat,tbDiagnosa.getValueAt(i,1).toString(),status,
                                                Sequel.cariIsi("select ifnull(MAX(diagnosa_pasien.prioritas)+1,1) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and stts_icd='ID' and diagnosa_pasien.status='"+status+"'",norawat),
                                                "Baru","ID"
                                            });
                                        }  
                                        if(index==1){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_utama=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else{
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_utama=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }   
                                        }else if(index==2){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else if(status.equals("Ranap")){
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }
                                        }else if(index==3){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder2=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else if(status.equals("Ranap")){
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder2=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }
                                        }else if(index==4){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder3=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else if(status.equals("Ranap")){
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder3=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }   
                                        }else if(index==5){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder4=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else if(status.equals("Ranap")){
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder4=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }
                                        }
                                        index++;
                                    }
//                                }
                            }else if (validcode == 1 && asterisk == 1){
                                    if(Sequel.cariInteger("select count(*) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.stts_icd = 'ID'",norawat)==0){
                                        tbDiagnosa.setValueAt(false, i, 0);
                                        JOptionPane.showMessageDialog(FormInput, 
                                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
                                    } else {
                                        if(Sequel.cariInteger(
                                                "select count(diagnosa_pasien.kd_penyakit) from diagnosa_pasien "+
                                                "inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                                                "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where "+
                                                "pasien.no_rkm_medis='"+norm+"' and diagnosa_pasien.kd_penyakit='"+tbDiagnosa.getValueAt(i,1).toString()+"'")>0){
                                            Sequel.menyimpan("diagnosa_pasien","?,?,?,?,?,?","Penyakit",6,new String[]{
                                                norawat,tbDiagnosa.getValueAt(i,1).toString(),status,
                                                Sequel.cariIsi("select ifnull(MAX(diagnosa_pasien.prioritas)+1,1) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and stts_icd='ID' and diagnosa_pasien.status='"+status+"'",norawat),
                                                "Lama","ID"
                                            });
                                        }else{
                                            Sequel.menyimpan("diagnosa_pasien","?,?,?,?,?,?","Penyakit",6,new String[]{
                                                norawat,tbDiagnosa.getValueAt(i,1).toString(),status,
                                                Sequel.cariIsi("select ifnull(MAX(diagnosa_pasien.prioritas)+1,1) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and stts_icd='ID' and diagnosa_pasien.status='"+status+"'",norawat),
                                                "Baru","ID"
                                            });
                                        }  
                                        if(index==1){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_utama=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else{
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_utama=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }   
                                        }else if(index==2){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else if(status.equals("Ranap")){
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }
                                        }else if(index==3){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder2=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else if(status.equals("Ranap")){
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder2=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }
                                        }else if(index==4){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder3=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else if(status.equals("Ranap")){
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder3=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }   
                                        }else if(index==5){
                                            if(status.equals("Ralan")){
                                                Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder4=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }else if(status.equals("Ranap")){
                                                Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder4=?",2,new String[]{
                                                    tbDiagnosa.getValueAt(i,1).toString(),norawat
                                                });
                                            }
                                        }
                                        index++;
                                    }
                            }else {
                                if(Sequel.cariInteger(
                                        "select count(diagnosa_pasien.kd_penyakit) from diagnosa_pasien "+
                                        "inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where "+
                                        "pasien.no_rkm_medis='"+norm+"' and diagnosa_pasien.kd_penyakit='"+tbDiagnosa.getValueAt(i,1).toString()+"'")>0){
                                    Sequel.menyimpan("diagnosa_pasien","?,?,?,?,?,?","Penyakit",6,new String[]{
                                        norawat,tbDiagnosa.getValueAt(i,1).toString(),status,
                                        Sequel.cariIsi("select ifnull(MAX(diagnosa_pasien.prioritas)+1,1) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and stts_icd='ID' and diagnosa_pasien.status='"+status+"'",norawat),
                                        "Lama","ID"
                                    });
                                }else{
                                    Sequel.menyimpan("diagnosa_pasien","?,?,?,?,?,?","Penyakit",6,new String[]{
                                        norawat,tbDiagnosa.getValueAt(i,1).toString(),status,
                                        Sequel.cariIsi("select ifnull(MAX(diagnosa_pasien.prioritas)+1,1) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and stts_icd='ID' and diagnosa_pasien.status='"+status+"'",norawat),
                                        "Baru","ID"
                                    });
                                }  
                                if(index==1){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_utama=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }else{
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_utama=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }   
                                }else if(index==2){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }else if(status.equals("Ranap")){
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }
                                }else if(index==3){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder2=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }else if(status.equals("Ranap")){
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder2=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }
                                }else if(index==4){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder3=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }else if(status.equals("Ranap")){
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder3=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }   
                                }else if(index==5){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_diagnosa_sekunder4=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }else if(status.equals("Ranap")){
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_diagnosa_sekunder4=?",2,new String[]{
                                            tbDiagnosa.getValueAt(i,1).toString(),norawat
                                        });
                                    }
                                }
                                index++;
                            }
                            
                            
                        }                    
                    }
                    koneksi.setAutoCommit(true);  
                    for(i=0;i<tbDiagnosa.getRowCount();i++){ 
                       tbDiagnosa.setValueAt(false,i,0);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,"Maaf, gagal menyimpan data. Kemungkinan ada data diagnosa yang sama dimasukkan sebelumnya...!");
                }
                try {
                    koneksi.setAutoCommit(false);
                    index=1;
                    for(i=0;i<tbProsedur.getRowCount();i++){ 
                        if(tbProsedur.getValueAt(i,0).toString().equals("true")){
                            String kodePros = tbProsedur.getValueAt(i, 1).toString();
                            Object vc = tbProsedur.getValueAt(i, 5);
                            
                            int validcode = 0;
                            try {
                                validcode = Integer.parseInt(vc.toString());
                            } catch (Exception e) {
                                validcode = 0;
                            }
                            
                            if (validcode == 0) {
                                tbProsedur.setValueAt(false, i, 0);
                                JOptionPane.showMessageDialog(FormInput, 
                                    "This procedure code " + kodePros + " is not valid for grouping.");
                                
                            }else {
                                String nilaiKeempat = "0";
                                Object val = tbProsedur.getValueAt(i, 4);

                                if(val != null && !val.toString().trim().equals("")){
                                    nilaiKeempat = val.toString().trim();
                                }
                                Sequel.menyimpan("prosedur_pasien","?,?,?,?,?,?,NOW()","ICD 9",6,new String[]{
                                    norawat,tbProsedur.getValueAt(i,1).toString(),status,
                                    Sequel.cariIsi("select ifnull(MAX(prioritas)+1,1) from prosedur_pasien where no_rawat=? and jns='ID' and status='"+status+"'",norawat),
                                    nilaiKeempat,"ID"
                                });
                                if(index==1){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_prosedur_utama=?",2,new String[]{
                                            tbProsedur.getValueAt(i,1).toString(),norawat
                                        });
                                    }else if(status.equals("Ranap")){
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_prosedur_utama=?",2,new String[]{
                                            tbProsedur.getValueAt(i,1).toString(),norawat
                                        });
                                    }
                                }else if(index==2){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_prosedur_sekunder=?",2,new String[]{
                                            tbProsedur.getValueAt(i,1).toString(),norawat
                                        });
                                    }else if(status.equals("Ranap")){
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_prosedur_sekunder=?",2,new String[]{
                                            tbProsedur.getValueAt(i,1).toString(),norawat
                                        });
                                    }
                                }else if(index==3){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_prosedur_sekunder2=?",2,new String[]{
                                            tbProsedur.getValueAt(i,1).toString(),norawat
                                        });
                                    }else if(status.equals("Ranap")){
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_prosedur_sekunder2=?",2,new String[]{
                                            tbProsedur.getValueAt(i,1).toString(),norawat
                                        });
                                    }
                                }else if(index==4){
                                    if(status.equals("Ralan")){
                                        Sequel.mengedit("resume_pasien","no_rawat=?","kd_prosedur_sekunder3=?",2,new String[]{
                                            tbProsedur.getValueAt(i,1).toString(),norawat
                                        });
                                    }else if(status.equals("Ranap")){
                                        Sequel.mengedit("resume_pasien_ranap","no_rawat=?","kd_prosedur_sekunder3=?",2,new String[]{
                                            tbProsedur.getValueAt(i,1).toString(),norawat
                                        });
                                    }
                                }
                                index++;
                                
                            }
                        }                    
                    }
                    koneksi.setAutoCommit(true);  
                    for(i=0;i<tbProsedur.getRowCount();i++){ 
                       tbProsedur.setValueAt(false,i,0);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,"Maaf, gagal menyimpan data. Kemungkinan ada data prosedur/ICD9 yang sama dimasukkan sebelumnya...!");
                }
                pilihTab();  
                break;
            case 3:
                if(diagnosaCasemix.getText().trim().equals("")){
                    Valid.textKosong(diagnosaCasemix,"Diagnosa");
                }else{
                    if(Sequel.menyimpantf("diagnosa_casemix","?,CURDATE(),CURTIME(),?,?","No.Rawat, Tanggal & Jam",3,new String[]{
                        norawat,
                        diagnosaCasemix.getText(),
                        akses.getkode().replaceAll(" ","_")
                        })==true){
                            JOptionPane.showMessageDialog(null, "Data Diagnosa berhasil tersimpan...");
                            tampil();
                    }
                }
                pilihTab();
                break;
            default:
                break;
        }
    }

    public void pilihTab() {
        if(TabRawat.getSelectedIndex()==0){
            tampildiagnosa();
            tampilprosedur();
        }else if(TabRawat.getSelectedIndex()==1){
            tampil();
        }else if(TabRawat.getSelectedIndex()==2){
            tampil2();
        }else if(TabRawat.getSelectedIndex()==3){
            tampil3();
        }else if(TabRawat.getSelectedIndex()==4){
            tampilinacbg();
        }else if(TabRawat.getSelectedIndex()==5){
            tampilproinacbg();
        }
    }
    
    public void batal(){
        Diagnosa.setText("");
        for(i=0;i<tbDiagnosa.getRowCount();i++){ 
            tbDiagnosa.setValueAt(false,i,0);
        }
        for(i=0;i<tbProsedur.getRowCount();i++){ 
            tbProsedur.setValueAt(false,i,0);
        }
        Prosedur.setText("");
    }
    
    public void hapus(){
        if(TabRawat.getSelectedIndex()==1){
            if(TabModeDiagnosaPasien.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            }else{
                for(i=0;i<tbDiagnosaPasien.getRowCount();i++){ 
                    if(tbDiagnosaPasien.getValueAt(i,0).toString().equals("true")){
                        Sequel.queryu2("delete from diagnosa_pasien where no_rawat=? and kd_penyakit=? and prioritas=? and stts_icd='ID'",3,new String[]{
                            tbDiagnosaPasien.getValueAt(i,2).toString(),tbDiagnosaPasien.getValueAt(i,5).toString(),tbDiagnosaPasien.getValueAt(i,9).toString()
                        });
                    }
                }
            }                     
        }else if(TabRawat.getSelectedIndex()==2){
            if(TabModeTindakanPasien.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            }else{
                for(i=0;i<tbTindakanPasien.getRowCount();i++){ 
                    if(tbTindakanPasien.getValueAt(i,0).toString().equals("true")){
                        Sequel.queryu2("delete from prosedur_pasien where no_rawat=? and kode=? and prioritas=? and timestamp=? and jns='ID'",4,new String[]{
                            tbTindakanPasien.getValueAt(i,2).toString(),tbTindakanPasien.getValueAt(i,5).toString(),tbTindakanPasien.getValueAt(i,9).toString(),tbTindakanPasien.getValueAt(i,10).toString()
                        });
                    }
                }
            }
        }else if(TabRawat.getSelectedIndex()==3){
            if(tbDiagnosaCasemix.getSelectedRow()!= -1){
                if(Sequel.queryu2tf("delete from diagnosa_casemix where tanggal=? and no_rawat=?",2,new String[]{
                    tbDiagnosaCasemix.getValueAt(tbDiagnosaCasemix.getSelectedRow(),2).toString(),tbDiagnosaCasemix.getValueAt(tbDiagnosaCasemix.getSelectedRow(),0).toString()
                })==true){
                    pilihTab();
                }else{
                    JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
                }
            } 
        }
        pilihTab();
    }
    
    public void cetak(){
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(TabRawat.getSelectedIndex()==1){
            if(TabModeDiagnosaPasien.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else if(TabModeDiagnosaPasien.getRowCount()!=0){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptDiagnosa.jasper","report","::[ Data Diagnosa Pasien ]::",
                        "select reg_periksa.tgl_registrasi,diagnosa_pasien.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                        "diagnosa_pasien.kd_penyakit,penyakit.nm_penyakit, diagnosa_pasien.status,diagnosa_pasien.status_penyakit "+
                        "from diagnosa_pasien inner join reg_periksa inner join pasien inner join penyakit "+
                        "on diagnosa_pasien.no_rawat=reg_periksa.no_rawat and reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "and diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit "+
                        "where reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and reg_periksa.tgl_registrasi like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and diagnosa_pasien.no_rawat like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and reg_periksa.no_rkm_medis like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and pasien.nm_pasien like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and diagnosa_pasien.kd_penyakit like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and penyakit.nm_penyakit like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and diagnosa_pasien.status_penyakit like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and diagnosa_pasien.status like '%"+keyword+"%' "+
                        "order by reg_periksa.tgl_registrasi,diagnosa_pasien.prioritas ",param);
            }
        }else if(TabRawat.getSelectedIndex()==2){
            if(TabModeTindakanPasien.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else if(TabModeTindakanPasien.getRowCount()!=0){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptProsedur.jasper","report","::[ Data Prosedur Tindakan Pasien ]::",
                        "select reg_periksa.tgl_registrasi,prosedur_pasien.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                        "prosedur_pasien.kode,icd9.deskripsi_panjang, prosedur_pasien.status "+
                        "from prosedur_pasien inner join reg_periksa inner join pasien inner join icd9 "+
                        "on prosedur_pasien.no_rawat=reg_periksa.no_rawat and reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "and prosedur_pasien.kode=icd9.kode "+
                        "where reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and reg_periksa.tgl_registrasi like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and prosedur_pasien.no_rawat like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and reg_periksa.no_rkm_medis like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and pasien.nm_pasien like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and prosedur_pasien.kode like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and icd9.deskripsi_panjang like '%"+keyword+"%' or "+
                        "reg_periksa.tgl_registrasi between '"+tanggal1+"' and '"+tanggal2+"' and reg_periksa.no_rkm_medis like '%"+norm+"%' and prosedur_pasien.status like '%"+keyword+"%' "+
                        "order by reg_periksa.tgl_registrasi,prosedur_pasien.prioritas ",param);
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
    }
    
    public void tampil3() {
        Valid.tabelKosong(tabMode);
        try{
                ps=koneksi.prepareStatement(
                        "SELECT " +
                        "  diagnosa_casemix.no_rawat, " +
                        "  pasien.nm_pasien, " +
                        "  diagnosa_casemix.tanggal, " +
                        "  diagnosa_casemix.jam, " +
                        "  diagnosa_casemix.diagnosa, " +
                        "  diagnosa_casemix.petugas_casemix " +
                        "FROM diagnosa_casemix " +
                        "  INNER JOIN reg_periksa " +
                        "    ON reg_periksa.no_rawat = diagnosa_casemix.no_rawat " +
                        "  INNER JOIN pasien " +
                        "    ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis "+
                        "where reg_periksa.tgl_registrasi between ? and ? and reg_periksa.no_rkm_medis like ? "+
                        (keyword.trim().equals("")?"":"and (diagnosa_casemix.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                        "pasien.nm_pasien like ?)")+
                        "order by reg_periksa.tgl_registrasi,diagnosa_casemix.tanggal,diagnosa_casemix.jam ");
            try {
                ps.setString(1,tanggal1);
                ps.setString(2,tanggal2);
                ps.setString(3,"%"+norm+"%");  
                if(!keyword.trim().equals("")){
                    ps.setString(4,"%"+keyword+"%");       
                    ps.setString(5,"%"+keyword+"%");        
                    ps.setString(6,"%"+keyword+"%"); 
                }
                ps.setString(1, norawat);
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),
                        rs.getString("nm_pasien"),
                        rs.getString("tanggal"),
                        rs.getString("jam"),
                        rs.getString("diagnosa"),
                        rs.getString("petugas_casemix")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
//    public void validcodediagnosa() {
//        tbDiagnosa.getModel().addTableModelListener(e -> {
//        int col = e.getColumn();
//        int row = e.getFirstRow();
//        if (col == 0) {
//            Object val = tbDiagnosa.getValueAt(row, 0);
//            boolean isChecked = Boolean.TRUE.equals(val);
//
//            if (isChecked) {
//                String vc = String.valueOf(tbDiagnosa.getValueAt(row, 7));
//                String accpdx = String.valueOf(tbDiagnosa.getValueAt(row, 8));
//                String asterisk = String.valueOf(tbDiagnosa.getValueAt(row, 9));
//                int valid = 0;
//                try {
//                    valid = Integer.parseInt(vc);
//                } catch (Exception ex) {
//                    valid = 0;
//                }
//
//                if (valid == 0) {
//                    tbDiagnosa.setValueAt(false, row, 0);
//                    JOptionPane.showMessageDialog(null,
//                        "Diagnosis " + tbDiagnosa.getValueAt(row, 1) + " tidak valid (validcode = 0).");
//                }
//                
////                 Validasi kode tidak bisa jadi primer
//                if (accpdx.equalsIgnoreCase("N") || asterisk == 1) {
//                    int jmlID = Sequel.cariInteger(
//                        "SELECT COUNT(*) FROM diagnosa_pasien WHERE diagnosa_pasien.no_rawat=? AND diagnosa_pasien.stts_icd = 'ID'",
//                        norawat
//                    );
//                    if (jmlID == 0) {
//                        tbDiagnosa.setValueAt(false, i, 0);
//                        JOptionPane.showMessageDialog(FormInput,
//                            "Diagnosis code " + tbDiagnosa.getValueAt(row, 1) + " cannot be set as primary.");
//                    }
//                }
//            }
//        }
//    });

//        Object val = tbDiagnosa.getValueAt(i, 0);
//        if (Boolean.TRUE.equals(val)) {
//            String kodeDiagnosa = Objects.toString(tbDiagnosa.getValueAt(i, 1), "");
//
//            // Ambil validcode langsung sebagai integer
//            int validcode = Sequel.cariInteger(
//                "SELECT penyakit_idrg.validcode FROM penyakit_idrg WHERE penyakit_idrg.kd_penyakit = ?",
//                kodeDiagnosa
//            );
//
//            // Ambil accpdx & asterisk secara aman
//            String accpdx = Objects.toString(tbDiagnosa.getValueAt(i, 8), "N");
//            int asterisk = 0;
//            try {
//                asterisk = Integer.parseInt(Objects.toString(tbDiagnosa.getValueAt(i, 9), "0"));
//            } catch (NumberFormatException e) {
//                asterisk = 0;
//            }
//
//            // Validasi kode tidak valid
//            if (validcode == 0) {
//                tbDiagnosa.setValueAt(false, i, 0);
//                JOptionPane.showMessageDialog(FormInput,
//                    "Diagnosis code " + kodeDiagnosa + " is not valid for grouping.");
//                return;
//            }
//
//            // Validasi kode tidak bisa jadi primer
//            if (accpdx.equalsIgnoreCase("N") || asterisk == 1) {
//                int jmlID = Sequel.cariInteger(
//                    "SELECT COUNT(*) FROM diagnosa_pasien WHERE diagnosa_pasien.no_rawat=? AND diagnosa_pasien.stts_icd = 'ID'",
//                    norawat
//                );
//                if (jmlID == 0) {
//                    tbDiagnosa.setValueAt(false, i, 0);
//                    JOptionPane.showMessageDialog(FormInput,
//                        "Diagnosis code " + kodeDiagnosa + " cannot be set as primary.");
//                }
//            }
//        }

//    }
    
    public void validcodediagnosa() {
        tbDiagnosa.getModel().addTableModelListener(e -> {
            int col = e.getColumn();
            int row = e.getFirstRow();

            if (col == 0 && row >= 0) {
                Object val = tbDiagnosa.getValueAt(row, 0);
                boolean isChecked = Boolean.TRUE.equals(val);

                if (isChecked) {
                    String kodeDiagnosa = String.valueOf(tbDiagnosa.getValueAt(row, 1));
                    String vc = String.valueOf(tbDiagnosa.getValueAt(row, 7));
                    String accpdx = String.valueOf(tbDiagnosa.getValueAt(row, 8));
                    String asterisk = String.valueOf(tbDiagnosa.getValueAt(row, 9));

                    int valid = 0;
                    try {
                        valid = Integer.parseInt(vc);
                    } catch (Exception ex) {
                        valid = 0;
                    }

                    int asteriskVal = 0;
                    try {
                        asteriskVal = Integer.parseInt(asterisk);
                    } catch (Exception ex) {
                        asteriskVal = 0;
                    }

                    if (valid == 0) {
                        tbDiagnosa.setValueAt(false, row, 0);
                        JOptionPane.showMessageDialog(null,
                            "This diagnosis code " + kodeDiagnosa + " is not valid for grouping.");
                        return;
                    }

                    // Validasi: tidak boleh jadi primer
                    if (accpdx.equalsIgnoreCase("N") || asteriskVal == 1) {
                        int jmlID = Sequel.cariInteger(
                            "SELECT COUNT(*) FROM diagnosa_pasien WHERE diagnosa_pasien.no_rawat=? AND diagnosa_pasien.stts_icd = 'ID'",
                            norawat
                        );
                        if (jmlID == 0) {
                            tbDiagnosa.setValueAt(false, row, 0);
                            JOptionPane.showMessageDialog(FormInput,
                                "Diagnosis code " + kodeDiagnosa + " cannot be set as primary.");
                        }
                    }
                }
            }
        });
    }
    
    public void validcodediagnosalama() {
//        Object selected = tbDiagnosa.getValueAt(i, 0);
//        if (selected instanceof Boolean && (Boolean) selected) {
        Object val = tbDiagnosa.getValueAt(i, 0);
        if (val instanceof Boolean && (Boolean) val) {
//        if (tbDiagnosa.getValueAt(i, 0).toString().equals("true")) {
            String kodeDiagnosa = tbDiagnosa.getValueAt(i, 1).toString();
//                Object vc = tbDiagnosa.getValueAt(i, 7);
            Object vc = Sequel.cariIsi("select penyakit_idrg.validcode from penyakit_idrg where penyakit_idrg.kd_penyakit = ?",kodeDiagnosa);
            Object acc = tbDiagnosa.getValueAt(i, 8);
            Object ax = tbDiagnosa.getValueAt(i, 9);

            int validcode = 0;
            try {
                validcode = Integer.parseInt(vc.toString());
            } catch (Exception e) {
                validcode = 0;
            }

            String accpdx = "N";
            try {
                accpdx = acc.toString();
            } catch (Exception e) {
                accpdx = "N"; 
            }
                
            int asterisk = 0;
            try {
                asterisk = Integer.parseInt(ax.toString());
            } catch (Exception e) {
                asterisk = 0;
            }
            
            if (validcode == 0) {
                tbDiagnosa.setValueAt(false, i, 0);
                JOptionPane.showMessageDialog(FormInput,
                    "This diagnosis code " + kodeDiagnosa + " is not valid for grouping.");
            } 
            if (accpdx.equals("N")||asterisk == 1) {
                    if(Sequel.cariInteger("select count(*) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.stts_icd = 'ID'",norawat)==0){
                        tbDiagnosa.setValueAt(false, i, 0);
                        JOptionPane.showMessageDialog(FormInput, 
                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
                    }
                }
            
//            if (validcode == 1 && accpdx.equals("N")) {
//                if(Sequel.cariInteger("select count(*) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.stts_icd = 'ID'",norawat)==0){
//                        tbDiagnosa.setValueAt(false, i, 0);
//                        JOptionPane.showMessageDialog(FormInput, 
//                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
//                    }
//            } else if (validcode == 1 && asterisk == 1) {
//                if(Sequel.cariInteger("select count(*) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.stts_icd = 'ID'",norawat)==0){
//                        tbDiagnosa.setValueAt(false, i, 0);
//                        JOptionPane.showMessageDialog(FormInput, 
//                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
//                    }
//            }

            
//            else if (validcode == 1) {
//                if (accpdx.equalsIgnoreCase("N") || asterisk == 1) {
//                    if (Sequel.cariInteger("SELECT COUNT(*) FROM diagnosa_pasien WHERE diagnosa_pasien.no_rawat=? AND diagnosa_pasien.stts_icd = 'ID'", norawat) == 0) {
//                        tbDiagnosa.setValueAt(false, i, 0);
//                        JOptionPane.showMessageDialog(FormInput,
//                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
//                    }
//                }
//            }

//            if (validcode == 0) {
//                tbDiagnosa.setValueAt(false, i, 0);
//                JOptionPane.showMessageDialog(FormInput, 
//                    "This diagnosis code " + kodeDiagnosa + " is not valid for grouping.");
//            }  else if (validcode == 1) {
//                if (accpdx.equals("N") || asterisk == 1){
//                    if(Sequel.cariInteger("select count(*) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.stts_icd = 'ID'",norawat)==0){
//                        tbDiagnosa.setValueAt(false, i, 0);
//                        JOptionPane.showMessageDialog(FormInput, 
//                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
//                    }
//                }
//            } 
//            else {
//                if (accpdx.equals("N")||asterisk == 1) {
//                    if(Sequel.cariInteger("select count(*) from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.stts_icd = 'ID'",norawat)==0){
//                        tbDiagnosa.setValueAt(false, i, 0);
//                        JOptionPane.showMessageDialog(FormInput, 
//                            "This code " + kodeDiagnosa + " cannot be primary diagnosis.");
//                    }
//                }
//            }
        }
    }
    
    public void validcodeprosedure() {
        tbProsedur.getModel().addTableModelListener(e -> {
            int row = e.getFirstRow();
            int col = e.getColumn();

            // Validasi hanya jika checkbox kolom ke-0 diubah
            if (col == 0 && row >= 0) {
                Object val = tbProsedur.getValueAt(row, 0);
                boolean isChecked = Boolean.TRUE.equals(val);

                if (isChecked) {
                    String kodeProsedur = String.valueOf(tbProsedur.getValueAt(row, 1));
                    String validcodeStr = String.valueOf(tbProsedur.getValueAt(row, 5));

                    int validcode = 0;
                    try {
                        validcode = Integer.parseInt(validcodeStr);
                    } catch (Exception ex) {
                        validcode = 0;
                    }

                    if (validcode == 0) {
                        tbProsedur.setValueAt(false, row, 0);
                        JOptionPane.showMessageDialog(FormInput,
                            "Procedure code " + kodeProsedur + " is not valid for grouping.");
                    }
                }
            }
        });
    }

    
//    public void validcodeprosedure() {
//        if (tbProsedur.getValueAt(i, 0).toString().equals("true")) {
//                String kodeDiagnosa = tbProsedur.getValueAt(i, 1).toString();
//                Object kolom5 = tbProsedur.getValueAt(i, 5);
//                
//                int nilai = 0;
//                nilai = Integer.parseInt(kolom5.toString());
//
////                int nilai = 0;
////                try {
////                    nilai = Integer.parseInt(kolom5.toString());
////                } catch (Exception e) {
////                    nilai = 0; // fallback jika parsing gagal
////                }
//
//                if (nilai == 0) {
//                    tbProsedur.setValueAt(false, i, 0);
//                    JOptionPane.showMessageDialog(FormInput, 
//                        "This diagnosis code " + kodeDiagnosa + " is not valid for grouping.");
//                }
//            }
//    }
    
    public void tampilinacbg() {
        Valid.tabelKosong(TabModeDiagnosaPasienInacbg);
        try{            
            psdiagnosapasien=koneksi.prepareStatement("select reg_periksa.tgl_registrasi,diagnosa_pasien.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                    "diagnosa_pasien.kd_penyakit,penyakit_idrg.nm_penyakit, diagnosa_pasien.status,diagnosa_pasien.status_penyakit,diagnosa_pasien.prioritas, "+
                    "diagnosa_pasien.stts_icd "+
                    "from diagnosa_pasien inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join penyakit_idrg on diagnosa_pasien.kd_penyakit=penyakit_idrg.kd_penyakit "+
                    "where penyakit_idrg.stts_icd='IN' and diagnosa_pasien.stts_icd = 'IN' and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.no_rkm_medis like ? "+
                    (keyword.trim().equals("")?"":"and (diagnosa_pasien.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                    "pasien.nm_pasien like ? or diagnosa_pasien.kd_penyakit like ? or penyakit_idrg.nm_penyakit like ? or "+
                    "diagnosa_pasien.status_penyakit like ? or diagnosa_pasien.status like ?)")+
                    "order by reg_periksa.tgl_registrasi,diagnosa_pasien.prioritas ");
            try {
                psdiagnosapasien.setString(1,tanggal1);
                psdiagnosapasien.setString(2,tanggal2);
                psdiagnosapasien.setString(3,"%"+norm+"%"); 
                if(!keyword.trim().equals("")){
                    psdiagnosapasien.setString(4,"%"+keyword+"%");         
                    psdiagnosapasien.setString(5,"%"+keyword+"%");         
                    psdiagnosapasien.setString(6,"%"+keyword+"%");         
                    psdiagnosapasien.setString(7,"%"+keyword+"%");         
                    psdiagnosapasien.setString(8,"%"+keyword+"%");         
                    psdiagnosapasien.setString(9,"%"+keyword+"%");          
                    psdiagnosapasien.setString(10,"%"+keyword+"%");   
                }
                    
                rs=psdiagnosapasien.executeQuery();
                while(rs.next()){
                    TabModeDiagnosaPasienInacbg.addRow(new Object[]{
                        false,rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8),rs.getString(9),rs.getString(10)
                    });
                }            
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psdiagnosapasien!=null){
                    psdiagnosapasien.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampilproinacbg() {
        Valid.tabelKosong(TabModeTindakanPasienInacbg);
        try{            
            pstindakanpasien=koneksi.prepareStatement("select reg_periksa.tgl_registrasi,prosedur_pasien.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,"+
                    "prosedur_pasien.kode,icd9_idrg.deskripsi_panjang, prosedur_pasien.status,prosedur_pasien.jumlah, "+
                    "prosedur_pasien.prioritas, prosedur_pasien.timestamp,prosedur_pasien.jns "+
                    "from prosedur_pasien inner join reg_periksa on prosedur_pasien.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join icd9_idrg on prosedur_pasien.kode=icd9_idrg.kode "+
                    "where icd9_idrg.stts_icd = 'IN' and prosedur_pasien.jns = 'IN' and reg_periksa.tgl_registrasi between ? and ? and reg_periksa.no_rkm_medis like ? "+
                    (keyword.trim().equals("")?"":"and (prosedur_pasien.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                    "pasien.nm_pasien like ? or prosedur_pasien.kode like ? or icd9_idrg.deskripsi_panjang like ? or "+
                    "prosedur_pasien.status like ?) ")+"order by reg_periksa.tgl_registrasi,prosedur_pasien.prioritas ");
            try {
                pstindakanpasien.setString(1,tanggal1);
                pstindakanpasien.setString(2,tanggal2);
                pstindakanpasien.setString(3,"%"+norm+"%");  
                if(!keyword.trim().equals("")){
                    pstindakanpasien.setString(4,"%"+keyword+"%");       
                    pstindakanpasien.setString(5,"%"+keyword+"%");        
                    pstindakanpasien.setString(6,"%"+keyword+"%");         
                    pstindakanpasien.setString(7,"%"+keyword+"%");         
                    pstindakanpasien.setString(8,"%"+keyword+"%");          
                    pstindakanpasien.setString(9,"%"+keyword+"%");  
                }
                     
                rs=pstindakanpasien.executeQuery();
                while(rs.next()){
                    TabModeTindakanPasienInacbg.addRow(new Object[]{false,rs.getString(1),
                                   rs.getString(2),
                                   rs.getString(3),
                                   rs.getString(4),
                                   rs.getString(5),
                                   rs.getString(6),
                                   rs.getString(7),
                                   rs.getString(8),
                                   rs.getString(9),
                                   rs.getString(10),
                                   rs.getString(11)});
                }            
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(pstindakanpasien!=null){
                    pstindakanpasien.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
}
