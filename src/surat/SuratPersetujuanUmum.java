/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package surat;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariPetugas;


/**
 * 
 * @author windiartohugroho
 */
public final class SuratPersetujuanUmum extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private String finger="",cek="";
    private Date lahir;
    private LocalDate today=LocalDate.now();
    private LocalDate birthday;
    private Period p;
    
    public SuratPersetujuanUmum(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Persetujuan","No.Rawat","No.R.M.","Nama Pasien","Umur","J.K.","Tgl.Lahir","Tanggal","Pengobatan Kepada","Nilai Kepercayaan","Yang Mengizinkan","Izin Menengok",
            "Nama Penanggung Jawab","Umur PJ","Nomor KTP P.J.","J.K. P.J.","Nomor Telp/HP","Bertindak Untuk","Alamat PJ","Tgl. Lahir PJ","Edukasi","Permintaan Khusus",
            "Menolak Pulang Hari","Menolak Dilayani Lawan Jenis","Menolak Makanan",
            "Kepercayaan Lainnya","Nama Keluarga","Umur Keluarga",
            "Ktp Keluarga","JK Keluarga","Status Keluarga","Telp Keluarga",
            "Alamat Keluarga","Tgl Lahir Keluarga",
            "NIP","Nama Petugas"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 36; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(45);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(105);
            }else if(i==9){
                column.setPreferredWidth(150);
            }else if(i==10){
                column.setPreferredWidth(100);
            }else if(i==11){
                column.setPreferredWidth(100);
            }else if(i==12){
                column.setPreferredWidth(125);
            }else if(i==13){
                column.setPreferredWidth(50);
            }else if(i==14){
                column.setPreferredWidth(100);
            }else if(i==15){
                column.setPreferredWidth(45);
            }else if(i==16){
                column.setPreferredWidth(90);
            }else if(i==17){
                column.setPreferredWidth(85);
            }else if(i==18){
                column.setPreferredWidth(150);
            }else if(i==19){
                column.setPreferredWidth(150);
            }else if(i==20){
                column.setPreferredWidth(150);
            }else if(i==21){
                column.setPreferredWidth(150);
            }else if(i==22){
                column.setPreferredWidth(150);
            }else if(i==23){
                column.setPreferredWidth(150);
            }else{
                column.setPreferredWidth(150);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));    
        NIP.setDocument(new batasInput((byte)20).getKata(NIP));  
        NoSurat.setDocument(new batasInput((byte)20).getKata(NoSurat));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        NamaPJ.setDocument(new batasInput((byte)50).getKata(NamaPJ));
        NoKTP.setDocument(new batasInput((byte)20).getKata(NoKTP)); 
        UmurPJ.setDocument(new batasInput((byte)3).getKata(UmurPJ));  
        NoTelp.setDocument(new batasInput((byte)30).getKata(NoTelp));    
        
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
            });
        }
        
        petugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){                   
                    NIP.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NamaPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                }  
                NIP.requestFocus();
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
        }); 
        
        ChkInput.setSelected(false);
        isForm();
        
        ChkAccor.setSelected(false);
        isPhoto();
        
        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML2.setEditable(true);
        LoadHTML2.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi5 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#AA0000;}"+
                ".isi6 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#FF0000;}"+
                ".isi7 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#C8C800;}"+
                ".isi8 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#00AA00;}"+
                ".isi9 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#969696;}"
        );
        Document doc = kit.createDefaultDocument();
        LoadHTML2.setDocument(doc);
    }
    
    
    
    
    
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JK = new widget.TextBox();
        Umur = new widget.TextBox();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnCetakPersetujuan = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnPrint = new widget.Button();
        BtnEdit = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollPane1 = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        jLabel8 = new widget.Label();
        NamaPJ = new widget.TextBox();
        jLabel9 = new widget.Label();
        JKPJ = new widget.ComboBox();
        jLabel10 = new widget.Label();
        BertindakAtas = new widget.ComboBox();
        jLabel17 = new widget.Label();
        LahirPasien = new widget.TextBox();
        jLabel18 = new widget.Label();
        NIP = new widget.TextBox();
        NamaPetugas = new widget.TextBox();
        btnPetugas = new widget.Button();
        jLabel16 = new widget.Label();
        UmurPJ = new widget.TextBox();
        Tanggal = new widget.Tanggal();
        jLabel14 = new widget.Label();
        jLabel3 = new widget.Label();
        NoSurat = new widget.TextBox();
        jLabel15 = new widget.Label();
        NoKTP = new widget.TextBox();
        NoTelp = new widget.TextBox();
        jLabel20 = new widget.Label();
        jLabel45 = new widget.Label();
        jLabel11 = new widget.Label();
        Edukasi = new widget.ComboBox();
        jLabel22 = new widget.Label();
        AlamatPJ = new widget.TextBox();
        DTPLahir = new widget.Tanggal();
        jLabel12 = new widget.Label();
        jLabel13 = new widget.Label();
        NamaPJ1 = new widget.TextBox();
        jLabel23 = new widget.Label();
        JKPJ1 = new widget.ComboBox();
        jLabel24 = new widget.Label();
        BertindakAtas1 = new widget.ComboBox();
        UmurPJ1 = new widget.TextBox();
        jLabel25 = new widget.Label();
        NoKTP1 = new widget.TextBox();
        NoTelp1 = new widget.TextBox();
        jLabel26 = new widget.Label();
        jLabel46 = new widget.Label();
        jLabel28 = new widget.Label();
        AlamatPJ1 = new widget.TextBox();
        DTPLahir1 = new widget.Tanggal();
        jLabel29 = new widget.Label();
        jLabel27 = new widget.Label();
        jLabel31 = new widget.Label();
        jLabel32 = new widget.Label();
        NamaPJ2 = new widget.TextBox();
        jLabel33 = new widget.Label();
        JKPJ2 = new widget.ComboBox();
        jLabel34 = new widget.Label();
        BertindakAtas2 = new widget.ComboBox();
        UmurPJ2 = new widget.TextBox();
        jLabel35 = new widget.Label();
        NoKTP2 = new widget.TextBox();
        NoTelp2 = new widget.TextBox();
        jLabel36 = new widget.Label();
        jLabel47 = new widget.Label();
        jLabel37 = new widget.Label();
        AlamatPJ2 = new widget.TextBox();
        DTPLahir2 = new widget.Tanggal();
        jLabel38 = new widget.Label();
        jLabel39 = new widget.Label();
        jLabel40 = new widget.Label();
        NamaPJ3 = new widget.TextBox();
        jLabel41 = new widget.Label();
        JKPJ3 = new widget.ComboBox();
        jLabel42 = new widget.Label();
        BertindakAtas3 = new widget.ComboBox();
        UmurPJ3 = new widget.TextBox();
        jLabel43 = new widget.Label();
        NoKTP3 = new widget.TextBox();
        NoTelp3 = new widget.TextBox();
        jLabel44 = new widget.Label();
        jLabel48 = new widget.Label();
        jLabel49 = new widget.Label();
        AlamatPJ3 = new widget.TextBox();
        DTPLahir3 = new widget.Tanggal();
        jLabel50 = new widget.Label();
        jLabel51 = new widget.Label();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        FormPhoto = new widget.PanelBiasa();
        FormPass3 = new widget.PanelBiasa();
        btnAmbil = new widget.Button();
        BtnRefreshPhoto1 = new widget.Button();
        Scroll5 = new widget.ScrollPane();
        LoadHTML2 = new widget.editorpane();

        JK.setHighlighter(null);
        JK.setName("JK"); // NOI18N

        Umur.setHighlighter(null);
        Umur.setName("Umur"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnCetakPersetujuan.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakPersetujuan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakPersetujuan.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakPersetujuan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakPersetujuan.setText("Persetujuan Umum");
        MnCetakPersetujuan.setName("MnCetakPersetujuan"); // NOI18N
        MnCetakPersetujuan.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakPersetujuan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakPersetujuanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetakPersetujuan);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Persetujuan Umum ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setAutoCreateRowSorter(true);
        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbObatKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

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
        panelGlass8.add(BtnPrint);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(100, 30));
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
        panelGlass8.add(BtnAll);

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
        panelGlass8.add(BtnKeluar);

        jPanel3.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(57, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2025" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2025" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(215, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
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
        panelGlass9.add(BtnCari);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(65, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass9.add(LCount);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 175));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setPreferredSize(new java.awt.Dimension(900, 500));

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 650));
        FormInput.setLayout(null);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 70, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(74, 10, 140, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        TPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasienKeyPressed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(310, 10, 270, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(220, 10, 90, 23);

        jLabel8.setText("Tanggal Lahir P.J. :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(420, 160, 150, 23);

        NamaPJ.setName("NamaPJ"); // NOI18N
        NamaPJ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NamaPJKeyPressed(evt);
            }
        });
        FormInput.add(NamaPJ);
        NamaPJ.setBounds(90, 100, 260, 23);

        jLabel9.setText("J.K. :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(590, 100, 30, 23);

        JKPJ.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Laki-laki", "Perempuan" }));
        JKPJ.setName("JKPJ"); // NOI18N
        JKPJ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JKPJKeyPressed(evt);
            }
        });
        FormInput.add(JKPJ);
        JKPJ.setBounds(620, 100, 110, 23);

        jLabel10.setText("2.");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 340, 30, 23);

        BertindakAtas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Suami", "Istri", "Anak", "Ayah", "Ibu", "Saudara", "Keponakan", "Diri Sendiri", "Lain-lain" }));
        BertindakAtas.setName("BertindakAtas"); // NOI18N
        BertindakAtas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BertindakAtasActionPerformed(evt);
            }
        });
        BertindakAtas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BertindakAtasKeyPressed(evt);
            }
        });
        FormInput.add(BertindakAtas);
        BertindakAtas.setBounds(580, 130, 150, 23);

        jLabel17.setText("Tgl.Lahir :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(580, 10, 60, 23);

        LahirPasien.setHighlighter(null);
        LahirPasien.setName("LahirPasien"); // NOI18N
        FormInput.add(LahirPasien);
        LahirPasien.setBounds(650, 10, 85, 23);

        jLabel18.setText("Petugas :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(170, 40, 60, 23);

        NIP.setEditable(false);
        NIP.setHighlighter(null);
        NIP.setName("NIP"); // NOI18N
        FormInput.add(NIP);
        NIP.setBounds(240, 40, 80, 23);

        NamaPetugas.setEditable(false);
        NamaPetugas.setName("NamaPetugas"); // NOI18N
        NamaPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NamaPetugasActionPerformed(evt);
            }
        });
        FormInput.add(NamaPetugas);
        NamaPetugas.setBounds(320, 40, 170, 23);

        btnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPetugas.setMnemonic('2');
        btnPetugas.setToolTipText("ALt+2");
        btnPetugas.setName("btnPetugas"); // NOI18N
        btnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPetugasActionPerformed(evt);
            }
        });
        btnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(btnPetugas);
        btnPetugas.setBounds(490, 40, 28, 23);

        jLabel16.setText("Tanggal :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setVerifyInputWhenFocusTarget(false);
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 40, 70, 23);

        UmurPJ.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        UmurPJ.setName("UmurPJ"); // NOI18N
        UmurPJ.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UmurPJActionPerformed(evt);
            }
        });
        UmurPJ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UmurPJKeyPressed(evt);
            }
        });
        FormInput.add(UmurPJ);
        UmurPJ.setBounds(370, 130, 50, 23);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2025" }));
        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.setOpaque(false);
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        FormInput.add(Tanggal);
        Tanggal.setBounds(74, 40, 90, 23);

        jLabel14.setText("Persetujuan Pelepasan Informasi : ");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(0, 200, 190, 23);

        jLabel3.setText("No.Persetujuan :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(520, 40, 90, 23);

        NoSurat.setHighlighter(null);
        NoSurat.setName("NoSurat"); // NOI18N
        NoSurat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoSuratKeyPressed(evt);
            }
        });
        FormInput.add(NoSurat);
        NoSurat.setBounds(614, 40, 119, 23);

        jLabel15.setText("Nomor KTP :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(360, 100, 70, 23);

        NoKTP.setName("NoKTP"); // NOI18N
        NoKTP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoKTPKeyPressed(evt);
            }
        });
        FormInput.add(NoKTP);
        NoKTP.setBounds(430, 100, 150, 23);

        NoTelp.setName("NoTelp"); // NOI18N
        NoTelp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NoTelpActionPerformed(evt);
            }
        });
        NoTelp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoTelpKeyPressed(evt);
            }
        });
        FormInput.add(NoTelp);
        NoTelp.setBounds(100, 130, 160, 23);

        jLabel20.setText("Nomor Telp/HP :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(0, 130, 96, 23);

        jLabel45.setText("Umur PJ (Tahun)   :");
        jLabel45.setName("jLabel45"); // NOI18N
        FormInput.add(jLabel45);
        jLabel45.setBounds(260, 130, 100, 23);

        jLabel11.setText("Edukasi biaya perawatan Rumah Sakit :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 590, 210, 23);

        Edukasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Telah dilakukan edukasi", "Belum dilakukan edukasi" }));
        Edukasi.setName("Edukasi"); // NOI18N
        Edukasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EdukasiActionPerformed(evt);
            }
        });
        Edukasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EdukasiKeyPressed(evt);
            }
        });
        FormInput.add(Edukasi);
        Edukasi.setBounds(220, 590, 150, 23);

        jLabel22.setText("Alamat P.J. :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(0, 160, 96, 23);

        AlamatPJ.setName("AlamatPJ"); // NOI18N
        AlamatPJ.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AlamatPJActionPerformed(evt);
            }
        });
        AlamatPJ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlamatPJKeyPressed(evt);
            }
        });
        FormInput.add(AlamatPJ);
        AlamatPJ.setBounds(100, 160, 360, 23);

        DTPLahir.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2025" }));
        DTPLahir.setDisplayFormat("dd-MM-yyyy");
        DTPLahir.setName("DTPLahir"); // NOI18N
        DTPLahir.setOpaque(false);
        DTPLahir.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                DTPLahirItemStateChanged(evt);
            }
        });
        DTPLahir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPLahirKeyPressed(evt);
            }
        });
        FormInput.add(DTPLahir);
        DTPLahir.setBounds(580, 160, 100, 23);

        jLabel12.setText("Hubungan dengan pasien :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(420, 130, 150, 23);

        jLabel13.setText("Tanggal Lahir P.J. :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(420, 310, 150, 23);

        NamaPJ1.setName("NamaPJ1"); // NOI18N
        NamaPJ1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NamaPJ1KeyPressed(evt);
            }
        });
        FormInput.add(NamaPJ1);
        NamaPJ1.setBounds(90, 250, 260, 23);

        jLabel23.setText("J.K. :");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(590, 250, 30, 23);

        JKPJ1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-- Pilih --", "Laki-laki", "Perempuan" }));
        JKPJ1.setName("JKPJ1"); // NOI18N
        JKPJ1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JKPJ1KeyPressed(evt);
            }
        });
        FormInput.add(JKPJ1);
        JKPJ1.setBounds(620, 250, 110, 23);

        jLabel24.setText("Nama :");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(0, 250, 85, 23);

        BertindakAtas1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-- Pilih --", "Suami", "Istri", "Anak", "Ayah", "Ibu", "Saudara", "Keponakan", "Diri Sendiri", "Lain-lain" }));
        BertindakAtas1.setName("BertindakAtas1"); // NOI18N
        BertindakAtas1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BertindakAtas1ActionPerformed(evt);
            }
        });
        BertindakAtas1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BertindakAtas1KeyPressed(evt);
            }
        });
        FormInput.add(BertindakAtas1);
        BertindakAtas1.setBounds(580, 280, 150, 23);

        UmurPJ1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        UmurPJ1.setName("UmurPJ1"); // NOI18N
        UmurPJ1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UmurPJ1ActionPerformed(evt);
            }
        });
        UmurPJ1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UmurPJ1KeyPressed(evt);
            }
        });
        FormInput.add(UmurPJ1);
        UmurPJ1.setBounds(370, 280, 50, 23);

        jLabel25.setText("Nomor KTP :");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(360, 250, 70, 23);

        NoKTP1.setName("NoKTP1"); // NOI18N
        NoKTP1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoKTP1KeyPressed(evt);
            }
        });
        FormInput.add(NoKTP1);
        NoKTP1.setBounds(430, 250, 150, 23);

        NoTelp1.setName("NoTelp1"); // NOI18N
        NoTelp1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NoTelp1ActionPerformed(evt);
            }
        });
        NoTelp1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoTelp1KeyPressed(evt);
            }
        });
        FormInput.add(NoTelp1);
        NoTelp1.setBounds(100, 280, 160, 23);

        jLabel26.setText("Nomor Telp/HP :");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(0, 280, 96, 23);

        jLabel46.setText("Umur PJ (Tahun)   :");
        jLabel46.setName("jLabel46"); // NOI18N
        FormInput.add(jLabel46);
        jLabel46.setBounds(260, 280, 100, 23);

        jLabel28.setText("Alamat P.J. :");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(0, 310, 96, 23);

        AlamatPJ1.setName("AlamatPJ1"); // NOI18N
        AlamatPJ1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AlamatPJ1ActionPerformed(evt);
            }
        });
        AlamatPJ1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlamatPJ1KeyPressed(evt);
            }
        });
        FormInput.add(AlamatPJ1);
        AlamatPJ1.setBounds(100, 310, 360, 23);

        DTPLahir1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2025" }));
        DTPLahir1.setDisplayFormat("dd-MM-yyyy");
        DTPLahir1.setName("DTPLahir1"); // NOI18N
        DTPLahir1.setOpaque(false);
        DTPLahir1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                DTPLahir1ItemStateChanged(evt);
            }
        });
        DTPLahir1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPLahir1KeyPressed(evt);
            }
        });
        FormInput.add(DTPLahir1);
        DTPLahir1.setBounds(580, 310, 100, 23);

        jLabel29.setText("Hubungan dengan pasien :");
        jLabel29.setName("jLabel29"); // NOI18N
        FormInput.add(jLabel29);
        jLabel29.setBounds(420, 280, 150, 23);

        jLabel27.setText("Nama :");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(0, 100, 85, 23);

        jLabel31.setText("3.");
        jLabel31.setName("jLabel31"); // NOI18N
        FormInput.add(jLabel31);
        jLabel31.setBounds(0, 450, 30, 23);

        jLabel32.setText("Tanggal Lahir P.J. :");
        jLabel32.setName("jLabel32"); // NOI18N
        FormInput.add(jLabel32);
        jLabel32.setBounds(420, 420, 150, 23);

        NamaPJ2.setName("NamaPJ2"); // NOI18N
        NamaPJ2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NamaPJ2KeyPressed(evt);
            }
        });
        FormInput.add(NamaPJ2);
        NamaPJ2.setBounds(90, 360, 260, 23);

        jLabel33.setText("J.K. :");
        jLabel33.setName("jLabel33"); // NOI18N
        FormInput.add(jLabel33);
        jLabel33.setBounds(590, 360, 30, 23);

        JKPJ2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-- Pilih --", "Laki-laki", "Perempuan" }));
        JKPJ2.setName("JKPJ2"); // NOI18N
        JKPJ2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JKPJ2KeyPressed(evt);
            }
        });
        FormInput.add(JKPJ2);
        JKPJ2.setBounds(620, 360, 110, 23);

        jLabel34.setText("Nama :");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(0, 360, 85, 23);

        BertindakAtas2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-- Pilih --", "Suami", "Istri", "Anak", "Ayah", "Ibu", "Saudara", "Keponakan", "Diri Sendiri", "Lain-lain" }));
        BertindakAtas2.setName("BertindakAtas2"); // NOI18N
        BertindakAtas2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BertindakAtas2ActionPerformed(evt);
            }
        });
        BertindakAtas2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BertindakAtas2KeyPressed(evt);
            }
        });
        FormInput.add(BertindakAtas2);
        BertindakAtas2.setBounds(580, 390, 150, 23);

        UmurPJ2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        UmurPJ2.setName("UmurPJ2"); // NOI18N
        UmurPJ2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UmurPJ2ActionPerformed(evt);
            }
        });
        UmurPJ2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UmurPJ2KeyPressed(evt);
            }
        });
        FormInput.add(UmurPJ2);
        UmurPJ2.setBounds(370, 390, 50, 23);

        jLabel35.setText("Nomor KTP :");
        jLabel35.setName("jLabel35"); // NOI18N
        FormInput.add(jLabel35);
        jLabel35.setBounds(360, 360, 70, 23);

        NoKTP2.setName("NoKTP2"); // NOI18N
        NoKTP2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoKTP2KeyPressed(evt);
            }
        });
        FormInput.add(NoKTP2);
        NoKTP2.setBounds(430, 360, 150, 23);

        NoTelp2.setName("NoTelp2"); // NOI18N
        NoTelp2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NoTelp2ActionPerformed(evt);
            }
        });
        NoTelp2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoTelp2KeyPressed(evt);
            }
        });
        FormInput.add(NoTelp2);
        NoTelp2.setBounds(100, 390, 160, 23);

        jLabel36.setText("Nomor Telp/HP :");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(0, 390, 96, 23);

        jLabel47.setText("Umur PJ (Tahun)   :");
        jLabel47.setName("jLabel47"); // NOI18N
        FormInput.add(jLabel47);
        jLabel47.setBounds(260, 390, 100, 23);

        jLabel37.setText("Alamat P.J. :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(0, 420, 96, 23);

        AlamatPJ2.setName("AlamatPJ2"); // NOI18N
        AlamatPJ2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AlamatPJ2ActionPerformed(evt);
            }
        });
        AlamatPJ2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlamatPJ2KeyPressed(evt);
            }
        });
        FormInput.add(AlamatPJ2);
        AlamatPJ2.setBounds(100, 420, 360, 23);

        DTPLahir2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2025" }));
        DTPLahir2.setDisplayFormat("dd-MM-yyyy");
        DTPLahir2.setName("DTPLahir2"); // NOI18N
        DTPLahir2.setOpaque(false);
        DTPLahir2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                DTPLahir2ItemStateChanged(evt);
            }
        });
        DTPLahir2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPLahir2KeyPressed(evt);
            }
        });
        FormInput.add(DTPLahir2);
        DTPLahir2.setBounds(580, 420, 100, 23);

        jLabel38.setText("Hubungan dengan pasien :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(420, 390, 150, 23);

        jLabel39.setText("1.");
        jLabel39.setName("jLabel39"); // NOI18N
        FormInput.add(jLabel39);
        jLabel39.setBounds(0, 230, 30, 23);

        jLabel40.setText("Tanggal Lahir P.J. :");
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(420, 530, 150, 23);

        NamaPJ3.setName("NamaPJ3"); // NOI18N
        NamaPJ3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NamaPJ3KeyPressed(evt);
            }
        });
        FormInput.add(NamaPJ3);
        NamaPJ3.setBounds(90, 470, 260, 23);

        jLabel41.setText("J.K. :");
        jLabel41.setName("jLabel41"); // NOI18N
        FormInput.add(jLabel41);
        jLabel41.setBounds(590, 470, 30, 23);

        JKPJ3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-- Pilih --", "Laki-laki", "Perempuan" }));
        JKPJ3.setName("JKPJ3"); // NOI18N
        JKPJ3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JKPJ3KeyPressed(evt);
            }
        });
        FormInput.add(JKPJ3);
        JKPJ3.setBounds(620, 470, 110, 23);

        jLabel42.setText("Nama :");
        jLabel42.setName("jLabel42"); // NOI18N
        FormInput.add(jLabel42);
        jLabel42.setBounds(0, 470, 85, 23);

        BertindakAtas3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-- Pilih --", "Suami", "Istri", "Anak", "Ayah", "Ibu", "Saudara", "Keponakan", "Diri Sendiri", "Lain-lain" }));
        BertindakAtas3.setName("BertindakAtas3"); // NOI18N
        BertindakAtas3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BertindakAtas3ActionPerformed(evt);
            }
        });
        BertindakAtas3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BertindakAtas3KeyPressed(evt);
            }
        });
        FormInput.add(BertindakAtas3);
        BertindakAtas3.setBounds(580, 500, 150, 23);

        UmurPJ3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        UmurPJ3.setName("UmurPJ3"); // NOI18N
        UmurPJ3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UmurPJ3ActionPerformed(evt);
            }
        });
        UmurPJ3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UmurPJ3KeyPressed(evt);
            }
        });
        FormInput.add(UmurPJ3);
        UmurPJ3.setBounds(370, 500, 50, 23);

        jLabel43.setText("Nomor KTP :");
        jLabel43.setName("jLabel43"); // NOI18N
        FormInput.add(jLabel43);
        jLabel43.setBounds(360, 470, 70, 23);

        NoKTP3.setName("NoKTP3"); // NOI18N
        NoKTP3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoKTP3KeyPressed(evt);
            }
        });
        FormInput.add(NoKTP3);
        NoKTP3.setBounds(430, 470, 150, 23);

        NoTelp3.setName("NoTelp3"); // NOI18N
        NoTelp3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NoTelp3ActionPerformed(evt);
            }
        });
        NoTelp3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoTelp3KeyPressed(evt);
            }
        });
        FormInput.add(NoTelp3);
        NoTelp3.setBounds(100, 500, 160, 23);

        jLabel44.setText("Nomor Telp/HP :");
        jLabel44.setName("jLabel44"); // NOI18N
        FormInput.add(jLabel44);
        jLabel44.setBounds(0, 500, 96, 23);

        jLabel48.setText("Umur PJ (Tahun)   :");
        jLabel48.setName("jLabel48"); // NOI18N
        FormInput.add(jLabel48);
        jLabel48.setBounds(260, 500, 100, 23);

        jLabel49.setText("Alamat P.J. :");
        jLabel49.setName("jLabel49"); // NOI18N
        FormInput.add(jLabel49);
        jLabel49.setBounds(0, 530, 96, 23);

        AlamatPJ3.setName("AlamatPJ3"); // NOI18N
        AlamatPJ3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AlamatPJ3ActionPerformed(evt);
            }
        });
        AlamatPJ3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlamatPJ3KeyPressed(evt);
            }
        });
        FormInput.add(AlamatPJ3);
        AlamatPJ3.setBounds(100, 530, 360, 23);

        DTPLahir3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2025" }));
        DTPLahir3.setDisplayFormat("dd-MM-yyyy");
        DTPLahir3.setName("DTPLahir3"); // NOI18N
        DTPLahir3.setOpaque(false);
        DTPLahir3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                DTPLahir3ItemStateChanged(evt);
            }
        });
        DTPLahir3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPLahir3KeyPressed(evt);
            }
        });
        FormInput.add(DTPLahir3);
        DTPLahir3.setBounds(580, 530, 100, 23);

        jLabel50.setText("Hubungan dengan pasien :");
        jLabel50.setName("jLabel50"); // NOI18N
        FormInput.add(jLabel50);
        jLabel50.setBounds(420, 500, 150, 23);

        jLabel51.setText("Penanggung Jawab Pasien :");
        jLabel51.setName("jLabel51"); // NOI18N
        FormInput.add(jLabel51);
        jLabel51.setBounds(0, 70, 154, 23);

        scrollPane1.setViewportView(FormInput);

        PanelInput.add(scrollPane1, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(430, 43));
        PanelAccor.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccor.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setSelected(true);
        ChkAccor.setFocusable(false);
        ChkAccor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccor.setName("ChkAccor"); // NOI18N
        ChkAccor.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccor.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorActionPerformed(evt);
            }
        });
        PanelAccor.add(ChkAccor, java.awt.BorderLayout.WEST);

        FormPhoto.setBackground(new java.awt.Color(255, 255, 255));
        FormPhoto.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1), " Bukti Pengambilan Persetujuan : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        FormPhoto.setName("FormPhoto"); // NOI18N
        FormPhoto.setPreferredSize(new java.awt.Dimension(115, 73));
        FormPhoto.setLayout(new java.awt.BorderLayout());

        FormPass3.setBackground(new java.awt.Color(255, 255, 255));
        FormPass3.setBorder(null);
        FormPass3.setName("FormPass3"); // NOI18N
        FormPass3.setPreferredSize(new java.awt.Dimension(115, 40));

        btnAmbil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        btnAmbil.setMnemonic('U');
        btnAmbil.setText("Ambil");
        btnAmbil.setToolTipText("Alt+U");
        btnAmbil.setName("btnAmbil"); // NOI18N
        btnAmbil.setPreferredSize(new java.awt.Dimension(100, 30));
        btnAmbil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAmbilActionPerformed(evt);
            }
        });
        FormPass3.add(btnAmbil);

        BtnRefreshPhoto1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/refresh.png"))); // NOI18N
        BtnRefreshPhoto1.setMnemonic('U');
        BtnRefreshPhoto1.setText("Refresh");
        BtnRefreshPhoto1.setToolTipText("Alt+U");
        BtnRefreshPhoto1.setName("BtnRefreshPhoto1"); // NOI18N
        BtnRefreshPhoto1.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnRefreshPhoto1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRefreshPhoto1ActionPerformed(evt);
            }
        });
        FormPass3.add(BtnRefreshPhoto1);

        FormPhoto.add(FormPass3, java.awt.BorderLayout.PAGE_END);

        Scroll5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll5.setName("Scroll5"); // NOI18N
        Scroll5.setOpaque(true);
        Scroll5.setPreferredSize(new java.awt.Dimension(200, 200));

        LoadHTML2.setBorder(null);
        LoadHTML2.setName("LoadHTML2"); // NOI18N
        Scroll5.setViewportView(LoadHTML2);

        FormPhoto.add(Scroll5, java.awt.BorderLayout.CENTER);

        PanelAccor.add(FormPhoto, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.EAST);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);
        internalFrame1.getAccessibleContext().setAccessibleDescription("");

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(NamaPJ.getText().trim().equals("")){
            Valid.textKosong(NamaPJ,"Nama Penanggung Jawab");
        }else if(UmurPJ.getText().trim().equals("")){
            Valid.textKosong(UmurPJ,"Umur");
        }else if(NoTelp.getText().trim().equals("")){
            Valid.textKosong(NoTelp,"Nomor Telp");
        }else if(NoKTP.getText().trim().equals("")){
            Valid.textKosong(NoKTP,"Nomor KTP");
        }else if(NamaPetugas.getText().trim().equals("")){
            Valid.textKosong(NamaPetugas,"Petugas");
        }else if(NoSurat.getText().trim().equals("")){
            Valid.textKosong(NoSurat,"No.Pernyataan");
        }else{
            String namapj = "";
            String umurpj = "";
            String ktppj = "";
            String jkpj = "";
            String bertindakatas = "";
            String telppj = "";
            String alamatpj = "";
            String lahirpj = "";
            
            LocalDate now = LocalDate.now();
            String nowStr = now.toString(); // format yyyy-MM-dd

            String tgl1 = Valid.SetTgl(DTPLahir1.getSelectedItem() + "");
            String tgl2 = Valid.SetTgl(DTPLahir2.getSelectedItem() + "");
            String tgl3 = Valid.SetTgl(DTPLahir3.getSelectedItem() + "");

            if (tgl1.equals(nowStr)) {
                tgl1 = "0000-00-00";
            }
            if (tgl2.equals(nowStr)) {
                tgl2 = "0000-00-00";
            }
            if (tgl3.equals(nowStr)) {
                tgl3 = "0000-00-00";
            }
            
            String bertindakatas1 = BertindakAtas1.getSelectedIndex() == 0 ? "-" : BertindakAtas1.getSelectedItem().toString();
            String bertindakatas2 = BertindakAtas2.getSelectedIndex() == 0 ? "-" : BertindakAtas2.getSelectedItem().toString();
            String bertindakatas3 = BertindakAtas3.getSelectedIndex() == 0 ? "-" : BertindakAtas3.getSelectedItem().toString();
            
            String jk1 = JKPJ1.getSelectedIndex() == 0 ? "-" : JKPJ1.getSelectedItem().toString().substring(0,1);
            String jk2 = JKPJ2.getSelectedIndex() == 0 ? "-" : JKPJ2.getSelectedItem().toString().substring(0,1);
            String jk3 = JKPJ3.getSelectedIndex() == 0 ? "-" : JKPJ3.getSelectedItem().toString().substring(0,1);

            
            namapj = NamaPJ1.getText() + "#" + NamaPJ2.getText() + "#" + NamaPJ3.getText();
            umurpj = UmurPJ1.getText()+" Th" + "#" + UmurPJ2.getText()+" Th" + "#" + UmurPJ3.getText()+" Th";
            ktppj = NoKTP1.getText() + "#" + NoKTP2.getText() + "#" + NoKTP3.getText();
//            jkpj = JKPJ1.getSelectedItem().toString().substring(0,1) + "#" + JKPJ2.getSelectedItem().toString().substring(0,1) + "#" + JKPJ3.getSelectedItem().toString().substring(0,1);
            jkpj = jk1 + "#" + jk2 + "#" + jk3;
            bertindakatas = bertindakatas1 + "#" + bertindakatas2 + "#" + bertindakatas3;
//            bertindakatas = BertindakAtas1.getSelectedItem().toString() + "#" + BertindakAtas2.getSelectedItem().toString() + "#" + BertindakAtas3.getSelectedItem().toString();
            telppj = NoTelp1.getText() + "#" + NoTelp2.getText() + "#" + NoTelp3.getText();
            alamatpj = AlamatPJ1.getText() + "#" + AlamatPJ2.getText() + "#" + AlamatPJ3.getText();
            lahirpj = tgl1 + "#" + tgl2 + "#" + tgl3;
//            lahirpj = Valid.SetTgl(DTPLahir1.getSelectedItem()+"") + "#" + Valid.SetTgl(DTPLahir2.getSelectedItem()+"") + "#" + Valid.SetTgl(DTPLahir3.getSelectedItem()+"");

            if(Sequel.menyimpantf("surat_persetujuan_umum","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","Data",30,new String[]{
                    NoSurat.getText(),TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+""),"-","-","-","-",NamaPJ.getText(),UmurPJ.getText()+" Th",NoKTP.getText(),
                    JKPJ.getSelectedItem().toString().substring(0,1),BertindakAtas.getSelectedItem().toString(),NoTelp.getText(),AlamatPJ.getText(),
                    Valid.SetTgl(DTPLahir.getSelectedItem()+""),Edukasi.getSelectedItem().toString(),"-","-","-","-","-",
                    namapj,umurpj,ktppj,jkpj,bertindakatas,telppj,alamatpj,lahirpj,
                    NIP.getText()
                })==true){
                tampil();
//                tabMode.addRow(new String[]{
//                    NoSurat.getText(),TNoRw.getText(),TNoRM.getText(),TPasien.getText(),JK.getText(),LahirPasien.getText(),
//                    Valid.SetTgl(Tanggal.getSelectedItem()+""),"-","-","-","-",NamaPJ.getText(),UmurPJ.getText(),NoKTP.getText(),JKPJ.getSelectedItem().toString().substring(0,1),
//                    NoTelp.getText(),BertindakAtas.getSelectedItem().toString(),NIP.getText(),NamaPetugas.getText()
//                });
                LCount.setText(""+tabMode.getRowCount());
                emptTeks();
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,JKPJ,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
        ChkInput.setSelected(true);
        isForm();  
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(NIP.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString())){
                    hapus();
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }   

}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(NamaPJ.getText().trim().equals("")){
            Valid.textKosong(NamaPJ,"Nama Penanggung Jawab");
        }else if(UmurPJ.getText().trim().equals("")){
            Valid.textKosong(UmurPJ,"Umur");
        }else if(NoTelp.getText().trim().equals("")){
            Valid.textKosong(NoTelp,"Nomor Telp");
        }else if(NoKTP.getText().trim().equals("")){
            Valid.textKosong(NoKTP,"Nomor KTP");
        }else if(NamaPetugas.getText().trim().equals("")){
            Valid.textKosong(NamaPetugas,"Petugas");
        }else if(NoSurat.getText().trim().equals("")){
            Valid.textKosong(NoSurat,"No.Pernyataan");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(NIP.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        petugas.dispose();
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
        }else if(tabMode.getRowCount()!=0){
            Map<String, Object> param = new HashMap<>(); 
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            
            if(TCari.getText().trim().equals("")){
                Valid.MyReportqry("rptDataPersetujuanUmum.jasper","report","::[ Data Persetujuan Umum ]::",
                    "select surat_persetujuan_umum.no_surat,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,reg_periksa.umurdaftar,"+
                    "reg_periksa.sttsumur,pasien.jk,pasien.tgl_lahir,surat_persetujuan_umum.tanggal,surat_persetujuan_umum.pengobatan_kepada,"+
                    "surat_persetujuan_umum.nilai_kepercayaan,surat_persetujuan_umum.orang_menengok,surat_persetujuan_umum.izin_menengok,surat_persetujuan_umum.nama_pj,surat_persetujuan_umum.umur_pj,surat_persetujuan_umum.no_ktppj,"+
                    "surat_persetujuan_umum.jkpj,surat_persetujuan_umum.bertindak_atas,surat_persetujuan_umum.no_telp,surat_persetujuan_umum.nip,"+
                    "petugas.nama from surat_persetujuan_umum inner join reg_periksa on surat_persetujuan_umum.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join petugas on surat_persetujuan_umum.nip=petugas.nip where "+
                    "surat_persetujuan_umum.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' order by surat_persetujuan_umum.tanggal",param);
            }else{
                Valid.MyReportqry("rptDataPersetujuanUmum.jasper","report","::[ Data Persetujuan Umum ]::",
                    "select surat_persetujuan_umum.no_surat,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,reg_periksa.umurdaftar,"+
                    "reg_periksa.sttsumur,pasien.jk,pasien.tgl_lahir,surat_persetujuan_umum.tanggal,surat_persetujuan_umum.pengobatan_kepada,"+
                    "surat_persetujuan_umum.nilai_kepercayaan,surat_persetujuan_umum.orang_menengok,surat_persetujuan_umum.izin_menengok,surat_persetujuan_umum.nama_pj,surat_persetujuan_umum.umur_pj,surat_persetujuan_umum.no_ktppj,"+
                    "surat_persetujuan_umum.jkpj,surat_persetujuan_umum.bertindak_atas,surat_persetujuan_umum.no_telp,surat_persetujuan_umum.nip,"+
                    "petugas.nama from surat_persetujuan_umum inner join reg_periksa on surat_persetujuan_umum.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join petugas on surat_persetujuan_umum.nip=petugas.nip where "+
                    "surat_persetujuan_umum.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' and "+
                    "(reg_periksa.no_rawat like '%"+TCari.getText().trim()+"%' or pasien.no_rkm_medis like '%"+TCari.getText().trim()+"%' or pasien.nm_pasien like '%"+TCari.getText().trim()+"%' or "+
                    "surat_persetujuan_umum.no_telp like '%"+TCari.getText().trim()+"%' or surat_persetujuan_umum.nama_pj like '%"+TCari.getText().trim()+"%' or "+
                    "surat_persetujuan_umum.nip like '%"+TCari.getText().trim()+"%' or petugas.nama like '%"+TCari.getText().trim()+"%') "+
                    "order by surat_persetujuan_umum.tanggal",param);
            }  
        }
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampil();
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampil();
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            tampil();
            TCari.setText("");
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed
   
                                  
    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
            try {
                isPhoto();
                panggilPhoto();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbObatKeyReleased

    private void btnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnPetugasKeyPressed
        Valid.pindah(evt,Tanggal,NamaPJ);
    }//GEN-LAST:event_btnPetugasKeyPressed

    private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPetugasActionPerformed
        petugas.emptTeks();
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setVisible(true);
    }//GEN-LAST:event_btnPetugasActionPerformed

    private void BertindakAtasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BertindakAtasKeyPressed
        Valid.pindah(evt,NoTelp,BtnSimpan);
    }//GEN-LAST:event_BertindakAtasKeyPressed

    private void JKPJKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JKPJKeyPressed
        Valid.pindah(evt,NoKTP,NoTelp);
    }//GEN-LAST:event_JKPJKeyPressed

    private void NamaPJKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NamaPJKeyPressed
        Valid.pindah(evt,NoSurat,UmurPJ);
    }//GEN-LAST:event_NamaPJKeyPressed

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
    // Valid.pindah(evt, TNm, BtnSimpan);
    }//GEN-LAST:event_TNoRMKeyPressed

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasienKeyPressed
        Valid.pindah(evt,TCari,BtnSimpan);
    }//GEN-LAST:event_TPasienKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{
            Valid.pindah(evt,TCari,Tanggal);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        Valid.pindah2(evt,TCari,NoSurat);
    }//GEN-LAST:event_TanggalKeyPressed

    private void NoSuratKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoSuratKeyPressed
        Valid.pindah(evt,btnPetugas,NamaPJ);
    }//GEN-LAST:event_NoSuratKeyPressed

    private void NoKTPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoKTPKeyPressed
        Valid.pindah(evt,UmurPJ,JKPJ);
    }//GEN-LAST:event_NoKTPKeyPressed

    private void NoTelpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoTelpKeyPressed
        Valid.pindah(evt,JKPJ,BertindakAtas);
    }//GEN-LAST:event_NoTelpKeyPressed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isPhoto();
            panggilPhoto();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Silahkan pilih No.Pernyataan..!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void btnAmbilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAmbilActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            TCari.requestFocus();
        }else{
            if(tbObat.getSelectedRow()>-1){
                Sequel.queryu("delete from antripersetujuanumum");
                Sequel.queryu("insert into antripersetujuanumum values('"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"','"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"')");
                Sequel.queryu("delete from surat_persetujuan_umum_pembuat_pernyataan where no_surat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'");
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih No.Pernyataan terlebih dahulu..!!");
            }
            Valid.panggilUrl("persetujuanumum/index.php?act=Kamera");
        }
    }//GEN-LAST:event_btnAmbilActionPerformed

    private void BtnRefreshPhoto1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRefreshPhoto1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            panggilPhoto();
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih No.Pernyataan terlebih dahulu..!!");
        }
    }//GEN-LAST:event_BtnRefreshPhoto1ActionPerformed

    private void UmurPJKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UmurPJKeyPressed
        Valid.pindah(evt,NamaPJ,NoKTP);
    }//GEN-LAST:event_UmurPJKeyPressed

    private void MnCetakPersetujuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakPersetujuanActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            cek = Sequel.cariIsi("select status_lanjut from reg_periksa where reg_periksa.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            if (cek.equals("Ranap")) {
                param.put("bangsal", Sequel.cariIsi("SELECT bangsal.nm_bangsal FROM bangsal INNER JOIN kamar ON bangsal.kd_bangsal=kamar.kd_bangsal INNER JOIN kamar_inap ON kamar.kd_kamar=kamar_inap.kd_kamar WHERE kamar_inap.no_rawat =? AND kamar_inap.stts_pulang = '-'",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
                param.put("kelas", Sequel.cariIsi("SELECT kamar.kelas FROM kamar inner JOIN kamar_inap ON kamar_inap.kd_kamar=kamar.kd_kamar WHERE kamar_inap.no_rawat = ? AND kamar_inap.stts_pulang = '-'",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }else {
                param.put("bangsal", "");
                param.put("kelas", "");
            }
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
//            param.put("bangsal", Sequel.cariIsi("SELECT bangsal.nm_bangsal FROM bangsal INNER JOIN kamar ON bangsal.kd_bangsal=kamar.kd_bangsal INNER JOIN kamar_inap ON kamar.kd_kamar=kamar_inap.kd_kamar WHERE kamar_inap.no_rawat =? AND kamar_inap.stts_pulang = '-'",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
//            param.put("kelas", Sequel.cariIsi("SELECT kamar.kelas FROM kamar inner JOIN kamar_inap ON kamar_inap.kd_kamar=kamar.kd_kamar WHERE kamar_inap.no_rawat = ? AND kamar_inap.stts_pulang = '-'",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            param.put("photo",Sequel.cariGambar("select surat_persetujuan_umum_pembuat_pernyataan.photo from surat_persetujuan_umum_pembuat_pernyataan"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),34).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),35).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),34).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()));


            Valid.MyReportqry("rptCtkPersetujuanUmumBaru.jasper","report","::[ Persetujuan Umum ]::",
                    "SELECT\n" +
                    "  reg_periksa.no_rawat,\n" +
                    "  pasien.no_rkm_medis,\n" +
                    "  pasien.nm_pasien,\n" +
                    "  pasien.umur,\n" +
                    "  CASE WHEN pasien.jk = 'L' THEN 'LAKI-LAKI' ELSE 'PEREMPUAN' END AS jk,\n" +
                    "  DATE_FORMAT(pasien.tgl_lahir, '%d-%m-%Y') AS tgl_lahir,\n" +
                    "  CONCAT(pasien.alamat, ', ', kelurahan.nm_kel, ', ', kecamatan.nm_kec, ', ', kabupaten.nm_kab) AS alamat,\n" +
                    "  pasien.no_tlp,\n" +
                    "  pasien.agama,\n" +
                    "  pasien.pnd,\n" +
                    "  pasien.pekerjaan, \n" +
                    "  penjab.png_jawab,\n" +
                    "  surat_persetujuan_umum.no_surat,\n" +
                    "  DATE_FORMAT(surat_persetujuan_umum.tanggal, '%d-%m-%Y') AS tanggal,\n" +
                    "  surat_persetujuan_umum.nama_pj,\n" +
                    "  DATE_FORMAT(surat_persetujuan_umum.tgl_lahirpj, '%d-%m-%Y') as tgl_lahirpj,\n" +
                    "  surat_persetujuan_umum.edukasi,\n" +
                    "  surat_persetujuan_umum.umur_pj,\n" +
                    "  surat_persetujuan_umum.no_ktppj,\n" +
                    "  CASE WHEN surat_persetujuan_umum.jkpj = 'L' THEN 'LAKI-LAKI' ELSE 'PEREMPUAN' END AS jkpj,\n" +
                    "  surat_persetujuan_umum.bertindak_atas,\n" +
                    "  surat_persetujuan_umum.pengobatan_kepada,\n" +
                    "  surat_persetujuan_umum.orang_menengok,\n" +
                    "  surat_persetujuan_umum.izin_menengok,\n" +
                    "  surat_persetujuan_umum.no_telp,\n" +
                    "  surat_persetujuan_umum.nilai_kepercayaan,\n" +
                    "  surat_persetujuan_umum.permintaan_khusus, "+
                    "  surat_persetujuan_umum.menolak_pulang, "+
                    "surat_persetujuan_umum.menolak_dilayani, "+
                    "surat_persetujuan_umum.menolak_makan, "+
                    "surat_persetujuan_umum.lainnya, "+
                    "surat_persetujuan_umum.nama_keluarga, "+
                    "surat_persetujuan_umum.umur_keluarga, "+
                    "surat_persetujuan_umum.ktp_keluarga, "+
                    "surat_persetujuan_umum.jk_keluarga, "+
                    "surat_persetujuan_umum.status_keluarga, "+
                    "surat_persetujuan_umum.telp_keluarga, "+
                    "surat_persetujuan_umum.alamat_keluarga, "+
                    "surat_persetujuan_umum.lahir_keluarga, "+
                    "  surat_persetujuan_umum_pembuat_pernyataan.photo,\n" +
                    "  pegawai.nama \n" +
                    "FROM reg_periksa \n" +
                    "  INNER JOIN pasien \n" +
                    "    ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis\n" +
                    "  INNER JOIN kelurahan\n" +
                    "    ON pasien.kd_kel = kelurahan.kd_kel\n" +
                    "  INNER JOIN kabupaten\n" +
                    "    ON pasien.kd_kab = kabupaten.kd_kab\n" +
                    "  INNER JOIN kecamatan\n" +
                    "    ON pasien.kd_kec = kecamatan.kd_kec\n" +
                    "  INNER JOIN penjab\n" +
                    "    ON pasien.kd_pj = penjab.kd_pj\n" +
                    "  INNER JOIN surat_persetujuan_umum\n" +
                    "    ON surat_persetujuan_umum.no_rawat = reg_periksa.no_rawat\n" +
                    "  INNER JOIN surat_persetujuan_umum_pembuat_pernyataan\n" +
                    "    ON surat_persetujuan_umum_pembuat_pernyataan.no_surat = surat_persetujuan_umum.no_surat\n" +
                    "  INNER JOIN pegawai\n" +
                    "    ON surat_persetujuan_umum.nip = pegawai.nik\n" +
                    "  WHERE surat_persetujuan_umum.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"'",param);
            

        }
    }//GEN-LAST:event_MnCetakPersetujuanActionPerformed

    private void UmurPJActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UmurPJActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UmurPJActionPerformed

    private void NoTelpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NoTelpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoTelpActionPerformed

    private void NamaPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NamaPetugasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NamaPetugasActionPerformed

    private void BertindakAtasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BertindakAtasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BertindakAtasActionPerformed

    private void EdukasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EdukasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_EdukasiActionPerformed

    private void EdukasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EdukasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_EdukasiKeyPressed

    private void AlamatPJActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AlamatPJActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatPJActionPerformed

    private void AlamatPJKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlamatPJKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatPJKeyPressed

    private void DTPLahirItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPLahirItemStateChanged
        lahir = DTPLahir.getDate();
        birthday = lahir.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        p = Period.between(birthday,today);
        UmurPJ.setText(String.valueOf(p.getYears()));
//        TUmurBl.setText(String.valueOf(p.getMonths()));
//        TUmurHr.setText(String.valueOf(p.getDays()));
    }//GEN-LAST:event_DTPLahirItemStateChanged

    private void DTPLahirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPLahirKeyPressed
//        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
//            TUmurTh.requestFocus();
//        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
//            TTmp.requestFocus();
//        }
    }//GEN-LAST:event_DTPLahirKeyPressed

    private void NamaPJ1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NamaPJ1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NamaPJ1KeyPressed

    private void JKPJ1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JKPJ1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JKPJ1KeyPressed

    private void BertindakAtas1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BertindakAtas1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BertindakAtas1ActionPerformed

    private void BertindakAtas1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BertindakAtas1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BertindakAtas1KeyPressed

    private void UmurPJ1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UmurPJ1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UmurPJ1ActionPerformed

    private void UmurPJ1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UmurPJ1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_UmurPJ1KeyPressed

    private void NoKTP1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoKTP1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoKTP1KeyPressed

    private void NoTelp1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NoTelp1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoTelp1ActionPerformed

    private void NoTelp1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoTelp1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoTelp1KeyPressed

    private void AlamatPJ1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AlamatPJ1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatPJ1ActionPerformed

    private void AlamatPJ1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlamatPJ1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatPJ1KeyPressed

    private void DTPLahir1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPLahir1ItemStateChanged
        lahir = DTPLahir1.getDate();
        birthday = lahir.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        p = Period.between(birthday,today);
        UmurPJ1.setText(String.valueOf(p.getYears()));
    }//GEN-LAST:event_DTPLahir1ItemStateChanged

    private void DTPLahir1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPLahir1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPLahir1KeyPressed

    private void NamaPJ2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NamaPJ2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NamaPJ2KeyPressed

    private void JKPJ2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JKPJ2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JKPJ2KeyPressed

    private void BertindakAtas2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BertindakAtas2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BertindakAtas2ActionPerformed

    private void BertindakAtas2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BertindakAtas2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BertindakAtas2KeyPressed

    private void UmurPJ2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UmurPJ2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UmurPJ2ActionPerformed

    private void UmurPJ2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UmurPJ2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_UmurPJ2KeyPressed

    private void NoKTP2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoKTP2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoKTP2KeyPressed

    private void NoTelp2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NoTelp2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoTelp2ActionPerformed

    private void NoTelp2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoTelp2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoTelp2KeyPressed

    private void AlamatPJ2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AlamatPJ2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatPJ2ActionPerformed

    private void AlamatPJ2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlamatPJ2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatPJ2KeyPressed

    private void DTPLahir2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPLahir2ItemStateChanged
        lahir = DTPLahir2.getDate();
        birthday = lahir.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        p = Period.between(birthday,today);
        UmurPJ2.setText(String.valueOf(p.getYears()));
    }//GEN-LAST:event_DTPLahir2ItemStateChanged

    private void DTPLahir2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPLahir2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPLahir2KeyPressed

    private void NamaPJ3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NamaPJ3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NamaPJ3KeyPressed

    private void JKPJ3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JKPJ3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JKPJ3KeyPressed

    private void BertindakAtas3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BertindakAtas3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BertindakAtas3ActionPerformed

    private void BertindakAtas3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BertindakAtas3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BertindakAtas3KeyPressed

    private void UmurPJ3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UmurPJ3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UmurPJ3ActionPerformed

    private void UmurPJ3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UmurPJ3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_UmurPJ3KeyPressed

    private void NoKTP3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoKTP3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoKTP3KeyPressed

    private void NoTelp3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NoTelp3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoTelp3ActionPerformed

    private void NoTelp3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoTelp3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoTelp3KeyPressed

    private void AlamatPJ3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AlamatPJ3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatPJ3ActionPerformed

    private void AlamatPJ3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlamatPJ3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatPJ3KeyPressed

    private void DTPLahir3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPLahir3ItemStateChanged
        lahir = DTPLahir3.getDate();
        birthday = lahir.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        p = Period.between(birthday,today);
        UmurPJ3.setText(String.valueOf(p.getYears()));
    }//GEN-LAST:event_DTPLahir3ItemStateChanged

    private void DTPLahir3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPLahir3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPLahir3KeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SuratPersetujuanUmum dialog = new SuratPersetujuanUmum(new javax.swing.JFrame(), true);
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
    private widget.TextBox AlamatPJ;
    private widget.TextBox AlamatPJ1;
    private widget.TextBox AlamatPJ2;
    private widget.TextBox AlamatPJ3;
    private widget.ComboBox BertindakAtas;
    private widget.ComboBox BertindakAtas1;
    private widget.ComboBox BertindakAtas2;
    private widget.ComboBox BertindakAtas3;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnRefreshPhoto1;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkAccor;
    private widget.CekBox ChkInput;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.Tanggal DTPLahir;
    private widget.Tanggal DTPLahir1;
    private widget.Tanggal DTPLahir2;
    private widget.Tanggal DTPLahir3;
    private widget.ComboBox Edukasi;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormPass3;
    private widget.PanelBiasa FormPhoto;
    private widget.TextBox JK;
    private widget.ComboBox JKPJ;
    private widget.ComboBox JKPJ1;
    private widget.ComboBox JKPJ2;
    private widget.ComboBox JKPJ3;
    private widget.Label LCount;
    private widget.TextBox LahirPasien;
    private widget.editorpane LoadHTML2;
    private javax.swing.JMenuItem MnCetakPersetujuan;
    private widget.TextBox NIP;
    private widget.TextBox NamaPJ;
    private widget.TextBox NamaPJ1;
    private widget.TextBox NamaPJ2;
    private widget.TextBox NamaPJ3;
    private widget.TextBox NamaPetugas;
    private widget.TextBox NoKTP;
    private widget.TextBox NoKTP1;
    private widget.TextBox NoKTP2;
    private widget.TextBox NoKTP3;
    private widget.TextBox NoSurat;
    private widget.TextBox NoTelp;
    private widget.TextBox NoTelp1;
    private widget.TextBox NoTelp2;
    private widget.TextBox NoTelp3;
    private widget.PanelBiasa PanelAccor;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll5;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal Tanggal;
    private widget.TextBox Umur;
    private widget.TextBox UmurPJ;
    private widget.TextBox UmurPJ1;
    private widget.TextBox UmurPJ2;
    private widget.TextBox UmurPJ3;
    private widget.Button btnAmbil;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel28;
    private widget.Label jLabel29;
    private widget.Label jLabel3;
    private widget.Label jLabel31;
    private widget.Label jLabel32;
    private widget.Label jLabel33;
    private widget.Label jLabel34;
    private widget.Label jLabel35;
    private widget.Label jLabel36;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel39;
    private widget.Label jLabel4;
    private widget.Label jLabel40;
    private widget.Label jLabel41;
    private widget.Label jLabel42;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel47;
    private widget.Label jLabel48;
    private widget.Label jLabel49;
    private widget.Label jLabel50;
    private widget.Label jLabel51;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select surat_persetujuan_umum.no_surat,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,reg_periksa.umurdaftar,"+
                    "reg_periksa.sttsumur,pasien.jk,pasien.tgl_lahir,surat_persetujuan_umum.tanggal,surat_persetujuan_umum.pengobatan_kepada,"+
                    "surat_persetujuan_umum.nilai_kepercayaan,surat_persetujuan_umum.orang_menengok,surat_persetujuan_umum.izin_menengok,surat_persetujuan_umum.nama_pj,surat_persetujuan_umum.umur_pj,surat_persetujuan_umum.no_ktppj,"+
                    "surat_persetujuan_umum.jkpj,surat_persetujuan_umum.bertindak_atas,surat_persetujuan_umum.no_telp," +
                    "surat_persetujuan_umum.alamat_pj, " +
                    "surat_persetujuan_umum.tgl_lahirpj, " +
                    "surat_persetujuan_umum.edukasi, " +
                    "surat_persetujuan_umum.permintaan_khusus,"+
                    "surat_persetujuan_umum.menolak_pulang,"+
                    "surat_persetujuan_umum.menolak_dilayani,"+
                    "surat_persetujuan_umum.menolak_makan,"+
                    "surat_persetujuan_umum.lainnya,"+
                    "surat_persetujuan_umum.nama_keluarga,"+
                    "surat_persetujuan_umum.umur_keluarga,"+
                    "surat_persetujuan_umum.ktp_keluarga,"+
                    "surat_persetujuan_umum.jk_keluarga,"+
                    "surat_persetujuan_umum.status_keluarga,"+
                    "surat_persetujuan_umum.telp_keluarga,"+
                    "surat_persetujuan_umum.alamat_keluarga,"+
                    "surat_persetujuan_umum.lahir_keluarga,"+
                    "surat_persetujuan_umum.nip,"+
                    "petugas.nama from surat_persetujuan_umum inner join reg_periksa on surat_persetujuan_umum.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join petugas on surat_persetujuan_umum.nip=petugas.nip where "+
                    "surat_persetujuan_umum.tanggal between ? and ? order by surat_persetujuan_umum.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                    "select surat_persetujuan_umum.no_surat,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,reg_periksa.umurdaftar,"+
                    "reg_periksa.sttsumur,pasien.jk,pasien.tgl_lahir,surat_persetujuan_umum.tanggal,surat_persetujuan_umum.pengobatan_kepada,"+
                    "surat_persetujuan_umum.nilai_kepercayaan,surat_persetujuan_umum.orang_menengok,surat_persetujuan_umum.izin_menengok,surat_persetujuan_umum.nama_pj,surat_persetujuan_umum.umur_pj,surat_persetujuan_umum.no_ktppj,"+
                    "surat_persetujuan_umum.jkpj,surat_persetujuan_umum.bertindak_atas,surat_persetujuan_umum.no_telp," +
                    "surat_persetujuan_umum.alamat_pj, " +
                    "surat_persetujuan_umum.tgl_lahirpj, " +
                    "surat_persetujuan_umum.edukasi, " +
                    "surat_persetujuan_umum.permintaan_khusus,"+
                    "surat_persetujuan_umum.menolak_pulang,"+
                    "surat_persetujuan_umum.menolak_dilayani,"+
                    "surat_persetujuan_umum.menolak_makan,"+
                    "surat_persetujuan_umum.lainnya,"+
                    "surat_persetujuan_umum.nama_keluarga,"+
                    "surat_persetujuan_umum.umur_keluarga,"+
                    "surat_persetujuan_umum.ktp_keluarga,"+
                    "surat_persetujuan_umum.jk_keluarga,"+
                    "surat_persetujuan_umum.status_keluarga,"+
                    "surat_persetujuan_umum.telp_keluarga,"+
                    "surat_persetujuan_umum.alamat_keluarga,"+
                    "surat_persetujuan_umum.lahir_keluarga,"+
                    "surat_persetujuan_umum.nip,"+
                    "petugas.nama from surat_persetujuan_umum inner join reg_periksa on surat_persetujuan_umum.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join petugas on surat_persetujuan_umum.nip=petugas.nip where "+
                    "surat_persetujuan_umum.tanggal between ? and ? and "+
                    "(reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                    "surat_persetujuan_umum.no_telp like ? or surat_persetujuan_umum.nama_pj like ? or "+
                    "surat_persetujuan_umum.nip like ? or petugas.nama like ?) "+
                    "order by surat_persetujuan_umum.tanggal");
            }
                
            try {
                if(TCari.getText().toString().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                }
                  
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_surat"),rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getString("umurdaftar")+" "+rs.getString("sttsumur"),rs.getString("jk"),rs.getString("tgl_lahir"),
                        rs.getString("tanggal"),rs.getString("pengobatan_kepada"),rs.getString("nilai_kepercayaan"),rs.getString("orang_menengok"),rs.getString("izin_menengok"),rs.getString("nama_pj"),
                        rs.getString("umur_pj"),rs.getString("no_ktppj"),rs.getString("jkpj"),rs.getString("no_telp"),rs.getString("bertindak_atas"),
                        rs.getString("alamat_pj"),rs.getString("tgl_lahirpj"),rs.getString("edukasi"),rs.getString("permintaan_khusus"),
                        rs.getString("menolak_pulang"),rs.getString("menolak_dilayani"),rs.getString("menolak_makan"),rs.getString("lainnya"),
                        rs.getString("nama_keluarga"),rs.getString("umur_keluarga"),rs.getString("ktp_keluarga"),rs.getString("jk_keluarga"),
                        rs.getString("status_keluarga"),rs.getString("telp_keluarga"),rs.getString("alamat_keluarga"),rs.getString("lahir_keluarga"),
                        rs.getString("nip"),rs.getString("nama") 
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
        LCount.setText(""+tabMode.getRowCount());
    }

    public void emptTeks() {
        NamaPJ.setText("");
        UmurPJ.setText("");
        BertindakAtas.setSelectedIndex(0);
        JKPJ.setSelectedIndex(0);
        NoTelp.setText("");
        NoKTP.setText("");
        AlamatPJ.setText("");
        Edukasi.setSelectedIndex(0);
        Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(surat_persetujuan_umum.no_surat,3),signed)),0) from surat_persetujuan_umum where surat_persetujuan_umum.tanggal='"+Valid.SetTgl(Tanggal.getSelectedItem()+"")+"' ",
                "PSU"+Tanggal.getSelectedItem().toString().substring(6,10)+Tanggal.getSelectedItem().toString().substring(3,5)+Tanggal.getSelectedItem().toString().substring(0,2),3,NoSurat);
        NamaPJ.requestFocus();
    }

 
    private void getData() {
         if(tbObat.getSelectedRow()!= -1){
            NoSurat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            //Umur.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            JK.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            LahirPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Valid.SetTgl(Tanggal,tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            
            NamaPJ.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString()); 
            UmurPJ.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString().substring(0,2));  
            NoKTP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString()); 
            JKPJ.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString().replaceAll("L","Laki-laki").replaceAll("P","Perempuan")); 
            NoTelp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString()); 
            BertindakAtas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString()); 
            AlamatPJ.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString()); 
            Valid.SetTgl(DTPLahir,tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            Edukasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString()); 
            
            String[] namaArr = tbObat.getValueAt(tbObat.getSelectedRow(), 26).toString().split("#");
            NamaPJ1.setText(namaArr.length > 0 ? namaArr[0] : "");
            NamaPJ2.setText(namaArr.length > 1 ? namaArr[1] : "");
            NamaPJ3.setText(namaArr.length > 2 ? namaArr[2] : "");

            String[] umurArr = tbObat.getValueAt(tbObat.getSelectedRow(), 27).toString().split("#");
            UmurPJ1.setText(umurArr.length > 0 ? umurArr[0] : "");
            UmurPJ2.setText(umurArr.length > 1 ? umurArr[1] : "");
            UmurPJ3.setText(umurArr.length > 2 ? umurArr[2] : "");

            String[] ktpArr = tbObat.getValueAt(tbObat.getSelectedRow(), 28).toString().split("#");
            NoKTP1.setText(ktpArr.length > 0 ? ktpArr[0] : "");
            NoKTP2.setText(ktpArr.length > 1 ? ktpArr[1] : "");
            NoKTP3.setText(ktpArr.length > 2 ? ktpArr[2] : "");

            String[] jkArr = tbObat.getValueAt(tbObat.getSelectedRow(), 29).toString().split("#");
            JKPJ1.setSelectedItem(jkArr.length > 0 ? (jkArr[0].equals("L") ? "Laki-laki" : "Perempuan") : "");
            JKPJ2.setSelectedItem(jkArr.length > 1 ? (jkArr[1].equals("L") ? "Laki-laki" : "Perempuan") : "");
            JKPJ3.setSelectedItem(jkArr.length > 2 ? (jkArr[2].equals("L") ? "Laki-laki" : "Perempuan") : "");

            String[] atasArr = tbObat.getValueAt(tbObat.getSelectedRow(), 30).toString().split("#");
            BertindakAtas1.setSelectedItem(atasArr.length > 0 ? atasArr[0] : "");
            BertindakAtas2.setSelectedItem(atasArr.length > 1 ? atasArr[1] : "");
            BertindakAtas3.setSelectedItem(atasArr.length > 2 ? atasArr[2] : "");

            String[] telpArr = tbObat.getValueAt(tbObat.getSelectedRow(), 31).toString().split("#");
            NoTelp1.setText(telpArr.length > 0 ? telpArr[0] : "");
            NoTelp2.setText(telpArr.length > 1 ? telpArr[1] : "");
            NoTelp3.setText(telpArr.length > 2 ? telpArr[2] : "");

            String[] alamatArr = tbObat.getValueAt(tbObat.getSelectedRow(), 32).toString().split("#");
            AlamatPJ1.setText(alamatArr.length > 0 ? alamatArr[0] : "");
            AlamatPJ2.setText(alamatArr.length > 1 ? alamatArr[1] : "");
            AlamatPJ3.setText(alamatArr.length > 2 ? alamatArr[2] : "");

            String[] lahirArr = tbObat.getValueAt(tbObat.getSelectedRow(), 33).toString().split("#");
            Valid.SetTgl(DTPLahir1, lahirArr.length > 0 && !lahirArr[0].equals("0000-00-00") ? lahirArr[0] : "");
            Valid.SetTgl(DTPLahir2, lahirArr.length > 1 && !lahirArr[1].equals("0000-00-00") ? lahirArr[1] : "");
            Valid.SetTgl(DTPLahir3, lahirArr.length > 2 && !lahirArr[2].equals("0000-00-00") ? lahirArr[2] : "");

//            NamaPJ1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString()); 
//            NamaPJ2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString()); 
//            NamaPJ3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString()); 
//            UmurPJ1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString()); 
//            UmurPJ2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString()); 
//            UmurPJ3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString()); 
//            NoKTP1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString()); 
//            NoKTP2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString()); 
//            NoKTP3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString()); 
//            JKPJ1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString().replaceAll("L","Laki-laki").replaceAll("P","Perempuan")); 
//            JKPJ2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString().replaceAll("L","Laki-laki").replaceAll("P","Perempuan")); 
//            JKPJ3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString().replaceAll("L","Laki-laki").replaceAll("P","Perempuan")); 
//            BertindakAtas1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString()); 
//            BertindakAtas2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString()); 
//            BertindakAtas3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString()); 
//            NoTelp1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString()); 
//            NoTelp2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString()); 
//            NoTelp3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString()); 
//            AlamatPJ1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString()); 
//            AlamatPJ2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString()); 
//            AlamatPJ3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString()); 
//            Valid.SetTgl(DTPLahir1,tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
//            Valid.SetTgl(DTPLahir2,tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
//            Valid.SetTgl(DTPLahir3,tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
//            Edukasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString()); 
//            NIP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString()); 
//            NamaPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()); 
            
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi, " +
                    "reg_periksa.umurdaftar,reg_periksa.sttsumur, " +
                    "pasien.namakeluarga,CONCAT(pasien.alamatpj,' ',pasien.kelurahanpj,', ',pasien.kecamatanpj,', ',pasien.kabupatenpj,', ',pasien.propinsipj) AS alamat_penjab   " +
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis  " +
                    "where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    JK.setText(rs.getString("jk"));
                    LahirPasien.setText(rs.getString("tgl_lahir"));
                    NamaPJ.setText(rs.getString("namakeluarga"));
                    AlamatPJ.setText(rs.getString("alamat_penjab"));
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
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }
    
    public void setNoRm(String norwt,Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
//        UmurPJ.setText(umrPJ);
        DTPCari2.setDate(tgl2);
        isRawat();
        ChkInput.setSelected(true);
        isForm();
    }
    
//    private void isForm() {
//        if (ChkInput.isSelected()) {
//            PanelInput.setPreferredSize(new Dimension(this.getWidth(), 400)); // Atur tinggi sesuai kebutuhan
//            PanelInput.setVisible(true);
//            ChkInput.setVisible(true);
//        } else {
//            PanelInput.setPreferredSize(new Dimension(this.getWidth(), 20));
//            PanelInput.setVisible(false);
//            ChkInput.setVisible(true);
//        }
//
//        // Refresh tampilan agar perubahan terlihat
//        PanelInput.revalidate();
//        PanelInput.repaint();
//    }

    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,340));
            FormInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
//        
//        if(ChkInput.isSelected()==true){
//            ChkInput.setVisible(false);
//            PanelInput.setPreferredSize(new Dimension(this.getWidth(), 300)); // Atur tinggi sesuai kebutuhan
//            PanelInput.setVisible(true);
//            ChkInput.setVisible(true);
//        } else {
//            ChkInput.setVisible(false);
//            PanelInput.setPreferredSize(new Dimension(this.getWidth(), 20));
//            PanelInput.setVisible(false);
//            ChkInput.setVisible(true);
//        }
//
//        // Refresh tampilan agar perubahan terlihat
//        PanelInput.revalidate();
//        PanelInput.repaint();
    }
       
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getsurat_persetujuan_umum());
        BtnHapus.setEnabled(akses.getsurat_persetujuan_umum());
        BtnEdit.setEnabled(akses.getsurat_persetujuan_umum());
        BtnPrint.setEnabled(akses.getsurat_persetujuan_umum()); 
        if(akses.getjml2()>=1){
            NIP.setEditable(false);
            btnPetugas.setEnabled(false);
            NIP.setText(akses.getkode());
            NamaPetugas.setText(petugas.tampil3(NIP.getText()));
            if(NamaPetugas.getText().equals("")){
                NIP.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
        }            
    }
  
    private void ganti() {
        String namapj = "";
        String umurpj = "";
        String ktppj = "";
        String jkpj = "";
        String bertindakatas = "";
        String telppj = "";
        String alamatpj = "";
        String lahirpj = "";
            
        LocalDate now = LocalDate.now();
        String nowStr = now.toString(); // format yyyy-MM-dd

        String tgl1 = Valid.SetTgl(DTPLahir1.getSelectedItem() + "");
        String tgl2 = Valid.SetTgl(DTPLahir2.getSelectedItem() + "");
        String tgl3 = Valid.SetTgl(DTPLahir3.getSelectedItem() + "");

        if (tgl1.equals(nowStr)) {
            tgl1 = "0000-00-00";
        }
        if (tgl2.equals(nowStr)) {
            tgl2 = "0000-00-00";
        }
        if (tgl3.equals(nowStr)) {
            tgl3 = "0000-00-00";
        }
            
        String bertindakatas1 = BertindakAtas1.getSelectedIndex() == 0 ? "" : BertindakAtas1.getSelectedItem().toString();
        String bertindakatas2 = BertindakAtas2.getSelectedIndex() == 0 ? "" : BertindakAtas2.getSelectedItem().toString();
        String bertindakatas3 = BertindakAtas3.getSelectedIndex() == 0 ? "" : BertindakAtas3.getSelectedItem().toString();
            
        String jk1 = JKPJ1.getSelectedIndex() == 0 ? "" : JKPJ1.getSelectedItem().toString().substring(0,1);
        String jk2 = JKPJ2.getSelectedIndex() == 0 ? "" : JKPJ2.getSelectedItem().toString().substring(0,1);
        String jk3 = JKPJ3.getSelectedIndex() == 0 ? "" : JKPJ3.getSelectedItem().toString().substring(0,1);
            
        namapj = NamaPJ1.getText() + "#" + NamaPJ2.getText() + "#" + NamaPJ3.getText();
        umurpj = UmurPJ1.getText()+" Th" + "#" + UmurPJ2.getText()+" Th" + "#" + UmurPJ3.getText()+" Th";
        ktppj = NoKTP1.getText() + "#" + NoKTP2.getText() + "#" + NoKTP3.getText();
        jkpj = jk1 + "#" + jk2 + "#" + jk3;
        bertindakatas = bertindakatas1 + "#" + bertindakatas2 + "#" + bertindakatas3;
        telppj = NoTelp1.getText() + "#" + NoTelp2.getText() + "#" + NoTelp3.getText();
        alamatpj = AlamatPJ1.getText() + "#" + AlamatPJ2.getText() + "#" + AlamatPJ3.getText();
        lahirpj = tgl1 + "#" + tgl2 + "#" + tgl3;

        if(Sequel.mengedittf("surat_persetujuan_umum","no_surat=?",
                        "no_surat=?,"
                        + "no_rawat=?,"
                        + "tanggal=?,"
                        + "nama_pj=?,"
                        + "umur_pj=?,"
                        + "no_ktppj=?,"
                        + "jkpj=?,"
                        + "bertindak_atas=?,"
                        + "no_telp=?,"
                        + "nip=?,"
                        + "alamat_pj=?,"
                        + "tgl_lahirpj=?,"
                        + "edukasi=?,"
                        + "nama_keluarga=?,"
                        + "umur_keluarga=?,"
                        + "ktp_keluarga=?,"
                        + "jk_keluarga=?,"
                        + "status_keluarga=?,"
                        + "telp_keluarga=?,"
                        + "alamat_keluarga=?,"
                        + "lahir_keluarga=?",22,new String[]{
            NoSurat.getText(),TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+""),NamaPJ.getText(),UmurPJ.getText()+" Th",NoKTP.getText(),
            JKPJ.getSelectedItem().toString().substring(0,1),BertindakAtas.getSelectedItem().toString(),NoTelp.getText(),NIP.getText(),
            AlamatPJ.getText(),Valid.SetTgl(DTPLahir.getSelectedItem()+""),Edukasi.getSelectedItem().toString(),
            namapj,umurpj,ktppj,jkpj,bertindakatas,telppj,alamatpj,lahirpj,
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tampil();
//            tbObat.setValueAt(NoSurat.getText(),tbObat.getSelectedRow(),0);
//            tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),1);
//            tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),2);
//            tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),3);
////            tbObat.setValueAt(Umur.getText(),tbObat.getSelectedRow(),4);
//            tbObat.setValueAt(JK.getText(),tbObat.getSelectedRow(),4);
//            tbObat.setValueAt(LahirPasien.getText(),tbObat.getSelectedRow(),5);
//            tbObat.setValueAt(Valid.SetTgl(Tanggal.getSelectedItem()+""),tbObat.getSelectedRow(),6);
//            tbObat.setValueAt(NamaPJ.getText(),tbObat.getSelectedRow(),11);
//            tbObat.setValueAt(UmurPJ.getText(),tbObat.getSelectedRow(),12);
//            tbObat.setValueAt(NoKTP.getText(),tbObat.getSelectedRow(),13);
//            tbObat.setValueAt(JKPJ.getSelectedItem().toString().substring(0,1),tbObat.getSelectedRow(),14);
//            tbObat.setValueAt(NoTelp.getText(),tbObat.getSelectedRow(),15);
//            tbObat.setValueAt(BertindakAtas.getSelectedItem().toString(),tbObat.getSelectedRow(),16);
//            tbObat.setValueAt(NIP.getText(),tbObat.getSelectedRow(),17);
//            tbObat.setValueAt(NamaPetugas.getText(),tbObat.getSelectedRow(),18);
            emptTeks();
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from surat_persetujuan_umum where no_surat=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }
    
    private void isPhoto(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(480,HEIGHT));
            FormPhoto.setVisible(true);  
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){    
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormPhoto.setVisible(false);  
            ChkAccor.setVisible(true);
        }
    }

    private void panggilPhoto() {
        if(FormPhoto.isVisible()==true){
            try {
                ps=koneksi.prepareStatement("select surat_persetujuan_umum_pembuat_pernyataan.photo from surat_persetujuan_umum_pembuat_pernyataan where surat_persetujuan_umum_pembuat_pernyataan.no_surat=?");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        if(rs.getString("photo").equals("")||rs.getString("photo").equals("-")){
                            LoadHTML2.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
                        }else{
                            LoadHTML2.setText("<html><body><center><img src='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuanumum/"+rs.getString("photo")+"' alt='photo' width='500' height='500'/></center></body></html>");
                        }  
                    }else{
                        LoadHTML2.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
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
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }
        }
    }
}



