/*
 * Kontribusi dari tim IT RSUD Prembun
 */


package rekammedis;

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
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;


/**
 *
 * @author perpustakaan
 */
public final class RMPenilaianPasienTrauma extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private StringBuilder htmlContent;
    private String finger="";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMPenilaianPasienTrauma(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        bayangan.setVisible(false);
        bayangan1.setVisible(false);
        bayangan2.setVisible(false);
        bayangan3.setVisible(false);
        bayangan4.setVisible(false);
        bayangan5.setVisible(false);
        bayangan6.setVisible(false);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Kode Dokter","Nama Dokter","Tanggal","Sebab","Tidak Ditemukan 1","Tidak Ditemukan 2","Ket. Lain 1","Tidak Ditemukan 3","Ket. Lain 2", "Tidak Ditemukan 4","Ket. Lain 3",
            "Kerja","Ket. Jatuh","Ket. Olahraga","Rumah Tangga","Ket Benda Tajam","Ket Lain 4","Lingkungan","Ket. Bencana","Ket Lain 5","Lokasi Jalan","Lokasi RT","Lokasi RW","Lokasi Desa",
            "Lokasi Kec", "Lokasi Kota", "Lokasi Kejadian", "Ket Lain 6","Tanggal Kejadian","Aktivitas","Ket Hobby","Ket Lain 7","Keterangan"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 38; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(115);
            }else if(i==8){
                column.setPreferredWidth(170);
            }else if(i==9){
                column.setPreferredWidth(170);
            }else if(i==10){
                column.setPreferredWidth(170);
            }else if(i==11){
                column.setPreferredWidth(170);
            }else if(i==12){
                column.setPreferredWidth(170);
            }else if(i==13){
                column.setPreferredWidth(170);
            }else if(i==14){
                column.setPreferredWidth(170);
            }else if(i==15){
                column.setPreferredWidth(170);
            }else if(i==16){
                column.setPreferredWidth(170);
            }else if(i==17){
                column.setPreferredWidth(170);
            }else if(i==18){
                column.setPreferredWidth(170);
            }else if(i==19){
                column.setPreferredWidth(170);
            }else if(i==20){
                column.setPreferredWidth(170);
            }else if(i==21){
                column.setPreferredWidth(170);
            }else if(i==22){
                column.setPreferredWidth(170);
            }else if(i==23){
                column.setPreferredWidth(170);
            }else if(i==24){
                column.setPreferredWidth(170);
            }else if(i==25){
                column.setPreferredWidth(170);
            }else if(i==26){
                column.setPreferredWidth(170);
            }else if(i==27){
                column.setPreferredWidth(170);
            }else if(i==28){
                column.setPreferredWidth(170);
            }else if(i==29){
                column.setPreferredWidth(170);
            }else if(i==30){
                column.setPreferredWidth(170);
            }else if(i==31){
                column.setPreferredWidth(170);
            }else if(i==32){
                column.setPreferredWidth(170);
            }else if(i==33){
                column.setPreferredWidth(170);
            }else if(i==34){
                column.setPreferredWidth(170);
            }else if(i==35){
                column.setPreferredWidth(170);
            }else if(i==36){
                column.setPreferredWidth(170);
            }else if(i==37){
                column.setPreferredWidth(170);
            }else if(i==38){
                column.setPreferredWidth(170);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        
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
        
         dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){ 
                    KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());   
                }              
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
         
        dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){
                    KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    KdDokter.requestFocus();
                }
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
        
        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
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
        LoadHTML.setDocument(doc);
    }


    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LoadHTML = new widget.editorpane();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnPenilaianMedis = new javax.swing.JMenuItem();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        buttonGroup5 = new javax.swing.ButtonGroup();
        buttonGroup6 = new javax.swing.ButtonGroup();
        buttonGroup7 = new javax.swing.ButtonGroup();
        buttonGroup8 = new javax.swing.ButtonGroup();
        buttonGroup9 = new javax.swing.ButtonGroup();
        buttonGroup10 = new javax.swing.ButtonGroup();
        internalFrame1 = new widget.InternalFrame();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new javax.swing.JTabbedPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        label14 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        Jk = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel11 = new widget.Label();
        jSeparator1 = new javax.swing.JSeparator();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        jSeparator2 = new javax.swing.JSeparator();
        penumpang = new javax.swing.JRadioButton();
        a1 = new javax.swing.JRadioButton();
        pejalan = new javax.swing.JRadioButton();
        pengemudi = new javax.swing.JRadioButton();
        sepeda1 = new javax.swing.JRadioButton();
        kenamesin = new javax.swing.JRadioButton();
        motor1 = new javax.swing.JRadioButton();
        ketkecelakaanolahraga = new widget.TextBox();
        jSeparator9 = new javax.swing.JSeparator();
        jSeparator10 = new javax.swing.JSeparator();
        jLabel15 = new widget.Label();
        jSeparator11 = new javax.swing.JSeparator();
        jSeparator12 = new javax.swing.JSeparator();
        jLabel17 = new widget.Label();
        jLabel22 = new widget.Label();
        a5 = new javax.swing.JRadioButton();
        mobil1 = new javax.swing.JRadioButton();
        lain1 = new javax.swing.JRadioButton();
        kereta1 = new javax.swing.JRadioButton();
        truk1 = new javax.swing.JRadioButton();
        tabrakan = new javax.swing.JRadioButton();
        selip = new javax.swing.JRadioButton();
        benda = new javax.swing.JRadioButton();
        lubang = new javax.swing.JRadioButton();
        lain2 = new javax.swing.JRadioButton();
        ketlain2 = new widget.TextBox();
        pejalan2 = new javax.swing.JRadioButton();
        motor2 = new javax.swing.JRadioButton();
        mobil2 = new javax.swing.JRadioButton();
        bus2 = new javax.swing.JRadioButton();
        truk2 = new javax.swing.JRadioButton();
        kereta2 = new javax.swing.JRadioButton();
        lain3 = new javax.swing.JRadioButton();
        ketlain3 = new widget.TextBox();
        sepeda2 = new javax.swing.JRadioButton();
        bus1 = new javax.swing.JRadioButton();
        ketlain1 = new widget.TextBox();
        jLabel18 = new widget.Label();
        jatuhketinggian = new javax.swing.JRadioButton();
        kejatuhan = new javax.swing.JRadioButton();
        a2 = new javax.swing.JRadioButton();
        ketjatuh = new widget.TextBox();
        a3 = new javax.swing.JRadioButton();
        lain4 = new javax.swing.JRadioButton();
        ketlain4 = new widget.TextBox();
        bencanaalam = new javax.swing.JRadioButton();
        terpeleset = new javax.swing.JRadioButton();
        jatuhdiri = new javax.swing.JRadioButton();
        ketbencana = new widget.TextBox();
        a4 = new javax.swing.JRadioButton();
        bendatajam = new javax.swing.JRadioButton();
        lain6 = new javax.swing.JRadioButton();
        kerusuhan = new javax.swing.JRadioButton();
        lokasi = new widget.TextBox();
        bayangan = new javax.swing.JRadioButton();
        desa = new widget.TextBox();
        jLabel20 = new widget.Label();
        ketbendatajam = new widget.TextBox();
        jLabel24 = new widget.Label();
        jLabel25 = new widget.Label();
        jLabel26 = new widget.Label();
        ketlain6 = new widget.TextBox();
        rt = new widget.TextBox();
        rw = new widget.TextBox();
        jLabel27 = new widget.Label();
        kec = new widget.TextBox();
        jLabel28 = new widget.Label();
        kota = new widget.TextBox();
        aniaya = new javax.swing.JRadioButton();
        jalan = new javax.swing.JRadioButton();
        jurang = new javax.swing.JRadioButton();
        sawah = new javax.swing.JRadioButton();
        rumah = new javax.swing.JRadioButton();
        ketlain5 = new widget.TextBox();
        label12 = new widget.Label();
        TglPerkara = new widget.Tanggal();
        olahraga = new javax.swing.JRadioButton();
        bekerja = new javax.swing.JRadioButton();
        hobby = new javax.swing.JRadioButton();
        lain7 = new javax.swing.JRadioButton();
        kethobby = new widget.TextBox();
        ketlain7 = new widget.TextBox();
        jSeparator15 = new javax.swing.JSeparator();
        jSeparator16 = new javax.swing.JSeparator();
        jLabel29 = new widget.Label();
        scrollPane5 = new widget.ScrollPane();
        Ket = new widget.TextArea();
        lain5 = new javax.swing.JRadioButton();
        bayangan1 = new javax.swing.JRadioButton();
        bayangan2 = new javax.swing.JRadioButton();
        bayangan3 = new javax.swing.JRadioButton();
        bayangan4 = new javax.swing.JRadioButton();
        bayangan5 = new javax.swing.JRadioButton();
        bayangan6 = new javax.swing.JRadioButton();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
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

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianMedis.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianMedis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianMedis.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianMedis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianMedis.setText("Laporan Pasien Dengan Trauma");
        MnPenilaianMedis.setName("MnPenilaianMedis"); // NOI18N
        MnPenilaianMedis.setPreferredSize(new java.awt.Dimension(220, 26));
        MnPenilaianMedis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianMedisActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianMedis);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Laporan Pasien Dengan Trauma ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setPreferredSize(new java.awt.Dimension(467, 500));
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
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

        internalFrame1.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.setPreferredSize(new java.awt.Dimension(457, 480));
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setPreferredSize(new java.awt.Dimension(102, 480));
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(750, 1150));
        FormInput.setLayout(null);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(74, 10, 131, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(309, 10, 260, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(207, 10, 100, 23);

        label14.setText("Dokter :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(166, 40, 50, 23);

        KdDokter.setEditable(false);
        KdDokter.setName("KdDokter"); // NOI18N
        KdDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdDokter);
        KdDokter.setBounds(220, 40, 90, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(312, 40, 180, 23);

        BtnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter.setMnemonic('2');
        BtnDokter.setToolTipText("Alt+2");
        BtnDokter.setName("BtnDokter"); // NOI18N
        BtnDokter.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokterActionPerformed(evt);
            }
        });
        BtnDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDokterKeyPressed(evt);
            }
        });
        FormInput.add(BtnDokter);
        BtnDokter.setBounds(494, 40, 28, 23);

        jLabel8.setText("M");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(430, 410, 20, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(644, 10, 80, 23);

        Jk.setEditable(false);
        Jk.setHighlighter(null);
        Jk.setName("Jk"); // NOI18N
        FormInput.add(Jk);
        Jk.setBounds(80, 40, 80, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        jLabel11.setText("A. Sebab");
        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 80, 100, 23);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 70, 750, 1);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(538, 40, 52, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-10-2024 07:19:44" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.setOpaque(false);
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(594, 40, 130, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 70, 750, 1);

        penumpang.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup2.add(penumpang);
        penumpang.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        penumpang.setForeground(new java.awt.Color(51, 51, 51));
        penumpang.setText("Penumpang");
        penumpang.setToolTipText("");
        penumpang.setEnabled(false);
        penumpang.setName("penumpang"); // NOI18N
        penumpang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                penumpangActionPerformed(evt);
            }
        });
        FormInput.add(penumpang);
        penumpang.setBounds(270, 140, 90, 20);

        a1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(a1);
        a1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        a1.setForeground(new java.awt.Color(51, 51, 51));
        a1.setText("Kecelakaan Lalu Lintas");
        a1.setToolTipText("");
        a1.setName("a1"); // NOI18N
        a1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                a1MousePressed(evt);
            }
        });
        a1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a1ActionPerformed(evt);
            }
        });
        FormInput.add(a1);
        a1.setBounds(110, 110, 140, 19);

        pejalan.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup2.add(pejalan);
        pejalan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        pejalan.setForeground(new java.awt.Color(51, 51, 51));
        pejalan.setText("Pejalan kaki ditabrak");
        pejalan.setToolTipText("");
        pejalan.setEnabled(false);
        pejalan.setName("pejalan"); // NOI18N
        pejalan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pejalanActionPerformed(evt);
            }
        });
        FormInput.add(pejalan);
        pejalan.setBounds(270, 170, 130, 20);

        pengemudi.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup2.add(pengemudi);
        pengemudi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        pengemudi.setForeground(new java.awt.Color(51, 51, 51));
        pengemudi.setText("Pengemudi");
        pengemudi.setToolTipText("");
        pengemudi.setEnabled(false);
        pengemudi.setName("pengemudi"); // NOI18N
        pengemudi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pengemudiActionPerformed(evt);
            }
        });
        FormInput.add(pengemudi);
        pengemudi.setBounds(270, 110, 80, 20);

        sepeda1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup3.add(sepeda1);
        sepeda1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        sepeda1.setForeground(new java.awt.Color(51, 51, 51));
        sepeda1.setText("Sepeda/Becak");
        sepeda1.setToolTipText("");
        sepeda1.setEnabled(false);
        sepeda1.setName("sepeda1"); // NOI18N
        sepeda1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sepeda1ActionPerformed(evt);
            }
        });
        FormInput.add(sepeda1);
        sepeda1.setBounds(430, 110, 100, 20);

        kenamesin.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup6.add(kenamesin);
        kenamesin.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        kenamesin.setForeground(new java.awt.Color(51, 51, 51));
        kenamesin.setText("Kena Mesin");
        kenamesin.setToolTipText("");
        kenamesin.setEnabled(false);
        kenamesin.setName("kenamesin"); // NOI18N
        kenamesin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kenamesinActionPerformed(evt);
            }
        });
        FormInput.add(kenamesin);
        kenamesin.setBounds(710, 410, 130, 20);

        motor1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup3.add(motor1);
        motor1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        motor1.setForeground(new java.awt.Color(51, 51, 51));
        motor1.setText("Sepeda motor");
        motor1.setToolTipText("");
        motor1.setEnabled(false);
        motor1.setName("motor1"); // NOI18N
        motor1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                motor1ActionPerformed(evt);
            }
        });
        FormInput.add(motor1);
        motor1.setBounds(430, 140, 110, 20);

        ketkecelakaanolahraga.setEnabled(false);
        ketkecelakaanolahraga.setHighlighter(null);
        ketkecelakaanolahraga.setName("ketkecelakaanolahraga"); // NOI18N
        ketkecelakaanolahraga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketkecelakaanolahragaActionPerformed(evt);
            }
        });
        FormInput.add(ketkecelakaanolahraga);
        ketkecelakaanolahraga.setBounds(260, 460, 110, 23);

        jSeparator9.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator9.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator9.setName("jSeparator9"); // NOI18N
        FormInput.add(jSeparator9);
        jSeparator9.setBounds(0, 640, 750, 1);

        jSeparator10.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator10.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator10.setName("jSeparator10"); // NOI18N
        FormInput.add(jSeparator10);
        jSeparator10.setBounds(0, 640, 750, 1);

        jLabel15.setText("B. Lokasi Kejadian Perkara");
        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(0, 660, 190, 23);

        jSeparator11.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator11.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator11.setName("jSeparator11"); // NOI18N
        FormInput.add(jSeparator11);
        jSeparator11.setBounds(0, 840, 750, 1);

        jSeparator12.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator12.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator12.setName("jSeparator12"); // NOI18N
        FormInput.add(jSeparator12);
        jSeparator12.setBounds(0, 840, 750, 1);

        jLabel17.setText("C. Aktivitas");
        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(0, 860, 110, 23);

        jLabel22.setText("J.K. :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(0, 40, 70, 23);

        a5.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(a5);
        a5.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        a5.setForeground(new java.awt.Color(51, 51, 51));
        a5.setText("Kecelakaan Lingkungan");
        a5.setToolTipText("");
        a5.setName("a5"); // NOI18N
        a5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                a5MousePressed(evt);
            }
        });
        a5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a5ActionPerformed(evt);
            }
        });
        FormInput.add(a5);
        a5.setBounds(110, 570, 160, 19);

        mobil1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup3.add(mobil1);
        mobil1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        mobil1.setForeground(new java.awt.Color(51, 51, 51));
        mobil1.setText("Mobil");
        mobil1.setToolTipText("");
        mobil1.setEnabled(false);
        mobil1.setName("mobil1"); // NOI18N
        mobil1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mobil1ActionPerformed(evt);
            }
        });
        FormInput.add(mobil1);
        mobil1.setBounds(430, 170, 100, 20);

        lain1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup3.add(lain1);
        lain1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lain1.setForeground(new java.awt.Color(51, 51, 51));
        lain1.setText("Lain");
        lain1.setToolTipText("");
        lain1.setEnabled(false);
        lain1.setName("lain1"); // NOI18N
        lain1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lain1ActionPerformed(evt);
            }
        });
        FormInput.add(lain1);
        lain1.setBounds(430, 290, 50, 20);

        kereta1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup3.add(kereta1);
        kereta1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        kereta1.setForeground(new java.awt.Color(51, 51, 51));
        kereta1.setText("Kereta Api");
        kereta1.setToolTipText("");
        kereta1.setEnabled(false);
        kereta1.setName("kereta1"); // NOI18N
        kereta1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kereta1ActionPerformed(evt);
            }
        });
        FormInput.add(kereta1);
        kereta1.setBounds(430, 260, 100, 20);

        truk1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup3.add(truk1);
        truk1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        truk1.setForeground(new java.awt.Color(51, 51, 51));
        truk1.setText("Truk");
        truk1.setToolTipText("");
        truk1.setEnabled(false);
        truk1.setName("truk1"); // NOI18N
        truk1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                truk1ActionPerformed(evt);
            }
        });
        FormInput.add(truk1);
        truk1.setBounds(430, 230, 110, 20);

        tabrakan.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup4.add(tabrakan);
        tabrakan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        tabrakan.setForeground(new java.awt.Color(51, 51, 51));
        tabrakan.setText("Tabrakan");
        tabrakan.setToolTipText("");
        tabrakan.setEnabled(false);
        tabrakan.setName("tabrakan"); // NOI18N
        tabrakan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tabrakanActionPerformed(evt);
            }
        });
        FormInput.add(tabrakan);
        tabrakan.setBounds(610, 110, 100, 20);

        selip.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup4.add(selip);
        selip.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        selip.setForeground(new java.awt.Color(51, 51, 51));
        selip.setText("Selip");
        selip.setToolTipText("");
        selip.setEnabled(false);
        selip.setName("selip"); // NOI18N
        selip.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                selipActionPerformed(evt);
            }
        });
        FormInput.add(selip);
        selip.setBounds(610, 140, 100, 20);

        benda.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup4.add(benda);
        benda.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        benda.setForeground(new java.awt.Color(51, 51, 51));
        benda.setText("Benda Tak Bergerak");
        benda.setToolTipText("");
        benda.setEnabled(false);
        benda.setName("benda"); // NOI18N
        benda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bendaActionPerformed(evt);
            }
        });
        FormInput.add(benda);
        benda.setBounds(610, 170, 130, 20);

        lubang.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup4.add(lubang);
        lubang.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lubang.setForeground(new java.awt.Color(51, 51, 51));
        lubang.setText("Lubang");
        lubang.setToolTipText("");
        lubang.setEnabled(false);
        lubang.setName("lubang"); // NOI18N
        lubang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lubangActionPerformed(evt);
            }
        });
        FormInput.add(lubang);
        lubang.setBounds(610, 200, 100, 20);

        lain2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup4.add(lain2);
        lain2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lain2.setForeground(new java.awt.Color(51, 51, 51));
        lain2.setText("Lain");
        lain2.setToolTipText("");
        lain2.setEnabled(false);
        lain2.setName("lain2"); // NOI18N
        lain2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lain2ActionPerformed(evt);
            }
        });
        FormInput.add(lain2);
        lain2.setBounds(610, 230, 50, 20);

        ketlain2.setEnabled(false);
        ketlain2.setHighlighter(null);
        ketlain2.setName("ketlain2"); // NOI18N
        ketlain2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketlain2ActionPerformed(evt);
            }
        });
        FormInput.add(ketlain2);
        ketlain2.setBounds(660, 230, 110, 23);

        pejalan2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(pejalan2);
        pejalan2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        pejalan2.setForeground(new java.awt.Color(51, 51, 51));
        pejalan2.setText("Pejalan kaki");
        pejalan2.setToolTipText("");
        pejalan2.setEnabled(false);
        pejalan2.setName("pejalan2"); // NOI18N
        pejalan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pejalan2ActionPerformed(evt);
            }
        });
        FormInput.add(pejalan2);
        pejalan2.setBounds(810, 110, 100, 20);

        motor2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(motor2);
        motor2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        motor2.setForeground(new java.awt.Color(51, 51, 51));
        motor2.setText("Sepeda motor");
        motor2.setToolTipText("");
        motor2.setEnabled(false);
        motor2.setName("motor2"); // NOI18N
        motor2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                motor2ActionPerformed(evt);
            }
        });
        FormInput.add(motor2);
        motor2.setBounds(810, 170, 110, 20);

        mobil2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(mobil2);
        mobil2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        mobil2.setForeground(new java.awt.Color(51, 51, 51));
        mobil2.setText("Mobil");
        mobil2.setToolTipText("");
        mobil2.setEnabled(false);
        mobil2.setName("mobil2"); // NOI18N
        mobil2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mobil2ActionPerformed(evt);
            }
        });
        FormInput.add(mobil2);
        mobil2.setBounds(810, 200, 100, 20);

        bus2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(bus2);
        bus2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bus2.setForeground(new java.awt.Color(51, 51, 51));
        bus2.setText("Bus");
        bus2.setToolTipText("");
        bus2.setEnabled(false);
        bus2.setName("bus2"); // NOI18N
        bus2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bus2ActionPerformed(evt);
            }
        });
        FormInput.add(bus2);
        bus2.setBounds(810, 230, 100, 20);

        truk2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(truk2);
        truk2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        truk2.setForeground(new java.awt.Color(51, 51, 51));
        truk2.setText("Truk");
        truk2.setToolTipText("");
        truk2.setEnabled(false);
        truk2.setName("truk2"); // NOI18N
        truk2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                truk2ActionPerformed(evt);
            }
        });
        FormInput.add(truk2);
        truk2.setBounds(810, 260, 110, 20);

        kereta2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(kereta2);
        kereta2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        kereta2.setForeground(new java.awt.Color(51, 51, 51));
        kereta2.setText("Kereta Api");
        kereta2.setToolTipText("");
        kereta2.setEnabled(false);
        kereta2.setName("kereta2"); // NOI18N
        kereta2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kereta2ActionPerformed(evt);
            }
        });
        FormInput.add(kereta2);
        kereta2.setBounds(810, 290, 100, 20);

        lain3.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(lain3);
        lain3.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lain3.setForeground(new java.awt.Color(51, 51, 51));
        lain3.setText("Lain");
        lain3.setToolTipText("");
        lain3.setEnabled(false);
        lain3.setName("lain3"); // NOI18N
        lain3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lain3ActionPerformed(evt);
            }
        });
        FormInput.add(lain3);
        lain3.setBounds(810, 320, 50, 20);

        ketlain3.setEnabled(false);
        ketlain3.setHighlighter(null);
        ketlain3.setName("ketlain3"); // NOI18N
        ketlain3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketlain3ActionPerformed(evt);
            }
        });
        FormInput.add(ketlain3);
        ketlain3.setBounds(860, 320, 110, 23);

        sepeda2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(sepeda2);
        sepeda2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        sepeda2.setForeground(new java.awt.Color(51, 51, 51));
        sepeda2.setText("Sepeda/Becak");
        sepeda2.setToolTipText("");
        sepeda2.setEnabled(false);
        sepeda2.setName("sepeda2"); // NOI18N
        sepeda2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sepeda2ActionPerformed(evt);
            }
        });
        FormInput.add(sepeda2);
        sepeda2.setBounds(810, 140, 100, 20);

        bus1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup3.add(bus1);
        bus1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bus1.setForeground(new java.awt.Color(51, 51, 51));
        bus1.setText("Bus");
        bus1.setToolTipText("");
        bus1.setEnabled(false);
        bus1.setName("bus1"); // NOI18N
        bus1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bus1ActionPerformed(evt);
            }
        });
        FormInput.add(bus1);
        bus1.setBounds(430, 200, 100, 20);

        ketlain1.setEnabled(false);
        ketlain1.setHighlighter(null);
        ketlain1.setName("ketlain1"); // NOI18N
        ketlain1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketlain1ActionPerformed(evt);
            }
        });
        FormInput.add(ketlain1);
        ketlain1.setBounds(480, 290, 110, 23);

        jLabel18.setText("Desa");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(810, 690, 40, 23);

        jatuhketinggian.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup6.add(jatuhketinggian);
        jatuhketinggian.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jatuhketinggian.setForeground(new java.awt.Color(51, 51, 51));
        jatuhketinggian.setText("Jatuh dari ketinggian");
        jatuhketinggian.setToolTipText("");
        jatuhketinggian.setEnabled(false);
        jatuhketinggian.setName("jatuhketinggian"); // NOI18N
        jatuhketinggian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jatuhketinggianActionPerformed(evt);
            }
        });
        FormInput.add(jatuhketinggian);
        jatuhketinggian.setBounds(190, 410, 130, 20);

        kejatuhan.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup6.add(kejatuhan);
        kejatuhan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        kejatuhan.setForeground(new java.awt.Color(51, 51, 51));
        kejatuhan.setText("Kejatuhan");
        kejatuhan.setToolTipText("");
        kejatuhan.setEnabled(false);
        kejatuhan.setName("kejatuhan"); // NOI18N
        kejatuhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kejatuhanActionPerformed(evt);
            }
        });
        FormInput.add(kejatuhan);
        kejatuhan.setBounds(530, 410, 130, 20);

        a2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(a2);
        a2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        a2.setForeground(new java.awt.Color(51, 51, 51));
        a2.setText("Kecelakaan Kerja/Industri");
        a2.setToolTipText("");
        a2.setName("a2"); // NOI18N
        a2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                a2MousePressed(evt);
            }
        });
        a2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a2ActionPerformed(evt);
            }
        });
        FormInput.add(a2);
        a2.setBounds(110, 380, 160, 19);

        ketjatuh.setEnabled(false);
        ketjatuh.setHighlighter(null);
        ketjatuh.setName("ketjatuh"); // NOI18N
        ketjatuh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketjatuhActionPerformed(evt);
            }
        });
        FormInput.add(ketjatuh);
        ketjatuh.setBounds(320, 410, 110, 23);

        a3.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(a3);
        a3.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        a3.setForeground(new java.awt.Color(51, 51, 51));
        a3.setText("Kecelakaan Olahraga");
        a3.setToolTipText("");
        a3.setName("a3"); // NOI18N
        a3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                a3MousePressed(evt);
            }
        });
        a3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a3ActionPerformed(evt);
            }
        });
        FormInput.add(a3);
        a3.setBounds(110, 460, 130, 19);

        lain4.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup7.add(lain4);
        lain4.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lain4.setForeground(new java.awt.Color(51, 51, 51));
        lain4.setText("Lain");
        lain4.setToolTipText("");
        lain4.setEnabled(false);
        lain4.setName("lain4"); // NOI18N
        lain4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lain4ActionPerformed(evt);
            }
        });
        FormInput.add(lain4);
        lain4.setBounds(710, 530, 50, 20);

        ketlain4.setEnabled(false);
        ketlain4.setHighlighter(null);
        ketlain4.setName("ketlain4"); // NOI18N
        ketlain4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketlain4ActionPerformed(evt);
            }
        });
        FormInput.add(ketlain4);
        ketlain4.setBounds(760, 530, 110, 23);

        bencanaalam.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup8.add(bencanaalam);
        bencanaalam.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bencanaalam.setForeground(new java.awt.Color(51, 51, 51));
        bencanaalam.setText("Bencana alam");
        bencanaalam.setToolTipText("");
        bencanaalam.setEnabled(false);
        bencanaalam.setName("bencanaalam"); // NOI18N
        bencanaalam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bencanaalamActionPerformed(evt);
            }
        });
        FormInput.add(bencanaalam);
        bencanaalam.setBounds(450, 600, 100, 20);

        terpeleset.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup7.add(terpeleset);
        terpeleset.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        terpeleset.setForeground(new java.awt.Color(51, 51, 51));
        terpeleset.setText("Terpeleset");
        terpeleset.setToolTipText("");
        terpeleset.setEnabled(false);
        terpeleset.setName("terpeleset"); // NOI18N
        terpeleset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                terpelesetActionPerformed(evt);
            }
        });
        FormInput.add(terpeleset);
        terpeleset.setBounds(450, 530, 100, 20);

        jatuhdiri.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup7.add(jatuhdiri);
        jatuhdiri.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jatuhdiri.setForeground(new java.awt.Color(51, 51, 51));
        jatuhdiri.setText("Jatuh diri");
        jatuhdiri.setToolTipText("");
        jatuhdiri.setEnabled(false);
        jatuhdiri.setName("jatuhdiri"); // NOI18N
        jatuhdiri.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jatuhdiriActionPerformed(evt);
            }
        });
        FormInput.add(jatuhdiri);
        jatuhdiri.setBounds(580, 530, 100, 20);

        ketbencana.setEnabled(false);
        ketbencana.setHighlighter(null);
        ketbencana.setName("ketbencana"); // NOI18N
        ketbencana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketbencanaActionPerformed(evt);
            }
        });
        FormInput.add(ketbencana);
        ketbencana.setBounds(550, 600, 110, 23);

        a4.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(a4);
        a4.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        a4.setForeground(new java.awt.Color(51, 51, 51));
        a4.setText("Kecelakaan Rumah Tangga");
        a4.setToolTipText("");
        a4.setName("a4"); // NOI18N
        a4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                a4MousePressed(evt);
            }
        });
        a4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a4ActionPerformed(evt);
            }
        });
        FormInput.add(a4);
        a4.setBounds(110, 500, 160, 19);

        bendatajam.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup7.add(bendatajam);
        bendatajam.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bendatajam.setForeground(new java.awt.Color(51, 51, 51));
        bendatajam.setText("Benda Tajam");
        bendatajam.setToolTipText("");
        bendatajam.setEnabled(false);
        bendatajam.setName("bendatajam"); // NOI18N
        bendatajam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bendatajamActionPerformed(evt);
            }
        });
        FormInput.add(bendatajam);
        bendatajam.setBounds(190, 530, 100, 20);

        lain6.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup9.add(lain6);
        lain6.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lain6.setForeground(new java.awt.Color(51, 51, 51));
        lain6.setText("Lain");
        lain6.setToolTipText("");
        lain6.setName("lain6"); // NOI18N
        lain6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lain6ActionPerformed(evt);
            }
        });
        FormInput.add(lain6);
        lain6.setBounds(620, 760, 50, 20);

        kerusuhan.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup8.add(kerusuhan);
        kerusuhan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        kerusuhan.setForeground(new java.awt.Color(51, 51, 51));
        kerusuhan.setText("Kerusuhan");
        kerusuhan.setToolTipText("");
        kerusuhan.setEnabled(false);
        kerusuhan.setName("kerusuhan"); // NOI18N
        kerusuhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kerusuhanActionPerformed(evt);
            }
        });
        FormInput.add(kerusuhan);
        kerusuhan.setBounds(310, 600, 100, 20);

        lokasi.setHighlighter(null);
        lokasi.setName("lokasi"); // NOI18N
        lokasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lokasiActionPerformed(evt);
            }
        });
        FormInput.add(lokasi);
        lokasi.setBounds(110, 690, 440, 23);

        bayangan.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup8.add(bayangan);
        bayangan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bayangan.setForeground(new java.awt.Color(51, 51, 51));
        bayangan.setText("Lain");
        bayangan.setToolTipText("");
        bayangan.setEnabled(false);
        bayangan.setName("bayangan"); // NOI18N
        bayangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bayanganActionPerformed(evt);
            }
        });
        FormInput.add(bayangan);
        bayangan.setBounds(910, 600, 50, 20);

        desa.setHighlighter(null);
        desa.setName("desa"); // NOI18N
        desa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                desaActionPerformed(evt);
            }
        });
        FormInput.add(desa);
        desa.setBounds(860, 690, 110, 23);

        jLabel20.setText("Tgl.Lahir :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(580, 10, 60, 23);

        ketbendatajam.setEnabled(false);
        ketbendatajam.setHighlighter(null);
        ketbendatajam.setName("ketbendatajam"); // NOI18N
        ketbendatajam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketbendatajamActionPerformed(evt);
            }
        });
        FormInput.add(ketbendatajam);
        ketbendatajam.setBounds(290, 530, 110, 23);

        jLabel24.setText("Jl.");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(40, 690, 60, 23);

        jLabel25.setText("RT.");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(560, 690, 50, 23);

        jLabel26.setText("RW.");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(690, 690, 40, 23);

        ketlain6.setEnabled(false);
        ketlain6.setHighlighter(null);
        ketlain6.setName("ketlain6"); // NOI18N
        ketlain6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketlain6ActionPerformed(evt);
            }
        });
        FormInput.add(ketlain6);
        ketlain6.setBounds(670, 760, 110, 23);

        rt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rt.setHighlighter(null);
        rt.setName("rt"); // NOI18N
        rt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rtActionPerformed(evt);
            }
        });
        FormInput.add(rt);
        rt.setBounds(620, 690, 64, 23);

        rw.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rw.setHighlighter(null);
        rw.setName("rw"); // NOI18N
        rw.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rwActionPerformed(evt);
            }
        });
        FormInput.add(rw);
        rw.setBounds(740, 690, 64, 23);

        jLabel27.setText("Kec.");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(40, 720, 60, 23);

        kec.setHighlighter(null);
        kec.setName("kec"); // NOI18N
        kec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kecActionPerformed(evt);
            }
        });
        FormInput.add(kec);
        kec.setBounds(110, 720, 290, 23);

        jLabel28.setText("Kota/Kab.");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(420, 720, 70, 23);

        kota.setHighlighter(null);
        kota.setName("kota"); // NOI18N
        kota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kotaActionPerformed(evt);
            }
        });
        FormInput.add(kota);
        kota.setBounds(500, 720, 290, 23);

        aniaya.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup8.add(aniaya);
        aniaya.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        aniaya.setForeground(new java.awt.Color(51, 51, 51));
        aniaya.setText("Aniaya");
        aniaya.setToolTipText("");
        aniaya.setEnabled(false);
        aniaya.setName("aniaya"); // NOI18N
        aniaya.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aniayaActionPerformed(evt);
            }
        });
        FormInput.add(aniaya);
        aniaya.setBounds(190, 600, 100, 20);

        jalan.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup9.add(jalan);
        jalan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jalan.setForeground(new java.awt.Color(51, 51, 51));
        jalan.setText("Jalan");
        jalan.setToolTipText("");
        jalan.setName("jalan"); // NOI18N
        jalan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jalanActionPerformed(evt);
            }
        });
        FormInput.add(jalan);
        jalan.setBounds(80, 760, 100, 20);

        jurang.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup9.add(jurang);
        jurang.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jurang.setForeground(new java.awt.Color(51, 51, 51));
        jurang.setText("Sungai Jurang");
        jurang.setToolTipText("");
        jurang.setName("jurang"); // NOI18N
        jurang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jurangActionPerformed(evt);
            }
        });
        FormInput.add(jurang);
        jurang.setBounds(200, 760, 100, 20);

        sawah.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup9.add(sawah);
        sawah.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        sawah.setForeground(new java.awt.Color(51, 51, 51));
        sawah.setText("Sawah/Ladang");
        sawah.setToolTipText("");
        sawah.setName("sawah"); // NOI18N
        sawah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sawahActionPerformed(evt);
            }
        });
        FormInput.add(sawah);
        sawah.setBounds(350, 760, 100, 20);

        rumah.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup9.add(rumah);
        rumah.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        rumah.setForeground(new java.awt.Color(51, 51, 51));
        rumah.setText("Rumah");
        rumah.setToolTipText("");
        rumah.setName("rumah"); // NOI18N
        rumah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rumahActionPerformed(evt);
            }
        });
        FormInput.add(rumah);
        rumah.setBounds(500, 760, 100, 20);

        ketlain5.setEnabled(false);
        ketlain5.setHighlighter(null);
        ketlain5.setName("ketlain5"); // NOI18N
        ketlain5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketlain5ActionPerformed(evt);
            }
        });
        FormInput.add(ketlain5);
        ketlain5.setBounds(760, 600, 110, 23);

        label12.setText("Tanggal & Jam Kejadian :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label12);
        label12.setBounds(70, 790, 130, 23);

        TglPerkara.setForeground(new java.awt.Color(50, 70, 50));
        TglPerkara.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-10-2024 08:05:25" }));
        TglPerkara.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglPerkara.setName("TglPerkara"); // NOI18N
        TglPerkara.setOpaque(false);
        TglPerkara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPerkaraKeyPressed(evt);
            }
        });
        FormInput.add(TglPerkara);
        TglPerkara.setBounds(210, 790, 130, 23);

        olahraga.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup10.add(olahraga);
        olahraga.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        olahraga.setForeground(new java.awt.Color(51, 51, 51));
        olahraga.setText("Olahraga");
        olahraga.setToolTipText("");
        olahraga.setName("olahraga"); // NOI18N
        olahraga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                olahragaActionPerformed(evt);
            }
        });
        FormInput.add(olahraga);
        olahraga.setBounds(80, 890, 100, 20);

        bekerja.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup10.add(bekerja);
        bekerja.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bekerja.setForeground(new java.awt.Color(51, 51, 51));
        bekerja.setText("Bekerja");
        bekerja.setToolTipText("");
        bekerja.setName("bekerja"); // NOI18N
        bekerja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bekerjaActionPerformed(evt);
            }
        });
        FormInput.add(bekerja);
        bekerja.setBounds(200, 890, 100, 20);

        hobby.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup10.add(hobby);
        hobby.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        hobby.setForeground(new java.awt.Color(51, 51, 51));
        hobby.setText("Hobby");
        hobby.setToolTipText("");
        hobby.setName("hobby"); // NOI18N
        hobby.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hobbyActionPerformed(evt);
            }
        });
        FormInput.add(hobby);
        hobby.setBounds(320, 890, 60, 20);

        lain7.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup10.add(lain7);
        lain7.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lain7.setForeground(new java.awt.Color(51, 51, 51));
        lain7.setText("Lain");
        lain7.setToolTipText("");
        lain7.setName("lain7"); // NOI18N
        lain7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lain7ActionPerformed(evt);
            }
        });
        FormInput.add(lain7);
        lain7.setBounds(550, 890, 50, 20);

        kethobby.setEnabled(false);
        kethobby.setHighlighter(null);
        kethobby.setName("kethobby"); // NOI18N
        kethobby.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kethobbyActionPerformed(evt);
            }
        });
        FormInput.add(kethobby);
        kethobby.setBounds(390, 890, 110, 23);

        ketlain7.setEnabled(false);
        ketlain7.setHighlighter(null);
        ketlain7.setName("ketlain7"); // NOI18N
        ketlain7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketlain7ActionPerformed(evt);
            }
        });
        FormInput.add(ketlain7);
        ketlain7.setBounds(600, 890, 110, 23);

        jSeparator15.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator15.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator15.setName("jSeparator15"); // NOI18N
        FormInput.add(jSeparator15);
        jSeparator15.setBounds(0, 940, 750, 1);

        jSeparator16.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator16.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator16.setName("jSeparator16"); // NOI18N
        FormInput.add(jSeparator16);
        jSeparator16.setBounds(0, 940, 750, 1);

        jLabel29.setText("D. Keterangan");
        jLabel29.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel29.setName("jLabel29"); // NOI18N
        FormInput.add(jLabel29);
        jLabel29.setBounds(0, 960, 130, 23);

        scrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane5.setName("scrollPane5"); // NOI18N

        Ket.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Ket.setColumns(20);
        Ket.setRows(8);
        Ket.setName("Ket"); // NOI18N
        Ket.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKeyPressed(evt);
            }
        });
        scrollPane5.setViewportView(Ket);

        FormInput.add(scrollPane5);
        scrollPane5.setBounds(80, 990, 710, 90);

        lain5.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup8.add(lain5);
        lain5.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        lain5.setForeground(new java.awt.Color(51, 51, 51));
        lain5.setText("Lain");
        lain5.setToolTipText("");
        lain5.setEnabled(false);
        lain5.setName("lain5"); // NOI18N
        lain5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lain5ActionPerformed(evt);
            }
        });
        FormInput.add(lain5);
        lain5.setBounds(710, 600, 50, 20);

        bayangan1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup7.add(bayangan1);
        bayangan1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bayangan1.setForeground(new java.awt.Color(51, 51, 51));
        bayangan1.setText("Lain");
        bayangan1.setToolTipText("");
        bayangan1.setEnabled(false);
        bayangan1.setName("bayangan1"); // NOI18N
        bayangan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bayangan1ActionPerformed(evt);
            }
        });
        FormInput.add(bayangan1);
        bayangan1.setBounds(910, 530, 50, 20);

        bayangan2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup6.add(bayangan2);
        bayangan2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bayangan2.setForeground(new java.awt.Color(51, 51, 51));
        bayangan2.setText("Lain");
        bayangan2.setToolTipText("");
        bayangan2.setEnabled(false);
        bayangan2.setName("bayangan2"); // NOI18N
        bayangan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bayangan2ActionPerformed(evt);
            }
        });
        FormInput.add(bayangan2);
        bayangan2.setBounds(860, 410, 50, 20);

        bayangan3.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup2.add(bayangan3);
        bayangan3.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bayangan3.setForeground(new java.awt.Color(51, 51, 51));
        bayangan3.setText("Lain");
        bayangan3.setToolTipText("");
        bayangan3.setEnabled(false);
        bayangan3.setName("bayangan3"); // NOI18N
        bayangan3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bayangan3ActionPerformed(evt);
            }
        });
        FormInput.add(bayangan3);
        bayangan3.setBounds(270, 200, 50, 20);

        bayangan4.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup3.add(bayangan4);
        bayangan4.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bayangan4.setForeground(new java.awt.Color(51, 51, 51));
        bayangan4.setText("Lain");
        bayangan4.setToolTipText("");
        bayangan4.setEnabled(false);
        bayangan4.setName("bayangan4"); // NOI18N
        bayangan4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bayangan4ActionPerformed(evt);
            }
        });
        FormInput.add(bayangan4);
        bayangan4.setBounds(430, 320, 50, 20);

        bayangan5.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup4.add(bayangan5);
        bayangan5.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bayangan5.setForeground(new java.awt.Color(51, 51, 51));
        bayangan5.setText("Lain");
        bayangan5.setToolTipText("");
        bayangan5.setEnabled(false);
        bayangan5.setName("bayangan5"); // NOI18N
        bayangan5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bayangan5ActionPerformed(evt);
            }
        });
        FormInput.add(bayangan5);
        bayangan5.setBounds(610, 260, 50, 20);

        bayangan6.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup5.add(bayangan6);
        bayangan6.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        bayangan6.setForeground(new java.awt.Color(51, 51, 51));
        bayangan6.setText("Lain");
        bayangan6.setToolTipText("");
        bayangan6.setEnabled(false);
        bayangan6.setName("bayangan6"); // NOI18N
        bayangan6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bayangan6ActionPerformed(evt);
            }
        });
        FormInput.add(bayangan6);
        bayangan6.setBounds(810, 350, 50, 20);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Penilaian", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame3.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl.Asuhan :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-10-2024" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-10-2024" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(195, 23));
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
        jLabel7.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(LCount);

        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        TabRawat.addTab("Data Penilaian", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{            
            Valid.pindah(evt,TCari,BtnDokter);
        }
}//GEN-LAST:event_TNoRwKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        String sebab = "";
        String tidakditemukan1 = "";
        String tidakditemukan2 = "";
        String tidakditemukan3 = "";
        String tidakditemukan4 = "";
        String kerja = "";
        String rumahtangga = "";
        String lingkungan = "";
        String lok = "";
        String aktivitas = "";
        
        if (a1.isSelected()){
            sebab = "Kecelakaan Lalu Lintas";
        } if (a2.isSelected()){
            sebab = "Kecelakaan Kerja/Industri";
        } if (a3.isSelected()){
            sebab = "Kecelakaan Olahraga";
        } if (a4.isSelected()){
            sebab = "Kecelakaan Rumah Tangga";
        } if (a5.isSelected()){
            sebab = "Kecelakaan Lingkungan";
        } 
        
        if (pengemudi.isSelected()){
            tidakditemukan1 = "Pengemudi";
        } if (penumpang.isSelected()){
            tidakditemukan1 = "Penumpang";
        } if (pejalan.isSelected()){
            tidakditemukan1 = "Pejalan kaki ditabrak";
        } 
        
        if (sepeda1.isSelected()){
            tidakditemukan2 = "Sepeda/Becak";
        } if (motor1.isSelected()){
            tidakditemukan2 = "Sepeda motor";
        } if (mobil1.isSelected()){
            tidakditemukan2 = "Mobil";
        } if (bus1.isSelected()){
            tidakditemukan2 = "Bus";
        } if (truk1.isSelected()){
            tidakditemukan2 = "Truk";
        } if (kereta1.isSelected()){
            tidakditemukan2 = "Kereta Api";
        } if (lain1.isSelected()){
            tidakditemukan2 = "Lain";
        } 
        
        if (tabrakan.isSelected()){
            tidakditemukan3 = "Tabrakan";
        } if (selip.isSelected()){
            tidakditemukan3 = "Selip";
        } if (benda.isSelected()){
            tidakditemukan3 = "Benda Tak Bergerak";
        } if (lubang.isSelected()){
            tidakditemukan3 = "Lubang";
        } if (lain2.isSelected()){
            tidakditemukan3 = "Lain";
        }
        
        if (pejalan2.isSelected()){
            tidakditemukan4 = "Pejalan kaki";
        } if (sepeda2.isSelected()){
            tidakditemukan4 = "Sepeda/Becak";
        } if (motor2.isSelected()){
            tidakditemukan4 = "Sepeda motor";
        } if (mobil2.isSelected()){
            tidakditemukan4 = "Mobil";
        } if (bus2.isSelected()){
            tidakditemukan4 = "Bus";
        } if (truk2.isSelected()){
            tidakditemukan4 = "Truk";
        } if (kereta2.isSelected()){
            tidakditemukan4 = "Kereta Api";
        } if (lain3.isSelected()){
            tidakditemukan4 = "Lain";
        } 
        
        if (jatuhketinggian.isSelected()){
            kerja = "Jatuh dari ketinggian";
        } if (kejatuhan.isSelected()){
            kerja = "Kejatuhan";
        } if (kenamesin.isSelected()){
            kerja = "Kena Mesin";
        } 
        
        if (bendatajam.isSelected()){
            rumahtangga = "Benda Tajam";
        } if (terpeleset.isSelected()){
            rumahtangga = "Terpeleset";
        } if (jatuhdiri.isSelected()){
            rumahtangga = "Jatuh diri";
        } if (lain4.isSelected()){
            rumahtangga = "Lain";
        } 
        
        if (aniaya.isSelected()){
            lingkungan = "Aniaya";
        } if (kerusuhan.isSelected()){
            lingkungan = "Kerusuhan";
        } if (bencanaalam.isSelected()){
            lingkungan = "Bencana alam";
        } if (lain5.isSelected()){
            lingkungan = "Lain";
        } 
        
        if (jalan.isSelected()){
            lok = "Jalan";
        } if (jurang.isSelected()){
            lok = "Sungai Jurang";
        } if (sawah.isSelected()){
            lok = "Sawah/Ladang";
        } if (rumah.isSelected()){
            lok = "Rumah";
        } if (lain6.isSelected()){
            lok = "Lain";
        } 
        
        if (olahraga.isSelected()){
            aktivitas = "Olahraga";
        } if (bekerja.isSelected()){
            aktivitas = "Bekerja";
        } if (hobby.isSelected()){
            aktivitas = "Hobby";
        } if (lain7.isSelected()){
            aktivitas = "Lain";
        } 
        
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else{
            if(Sequel.menyimpantf("penilaian_pasien_trauma","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat, Tanggal & Jam",33,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdDokter.getText(),sebab, 
                tidakditemukan1, tidakditemukan2,ketlain1.getText(),tidakditemukan3,ketlain2.getText(),tidakditemukan4,ketlain3.getText(),
                kerja,ketjatuh.getText(),
                ketkecelakaanolahraga.getText(),
                rumahtangga,ketbendatajam.getText(),ketlain4.getText(),
                lingkungan,ketbencana.getText(),ketlain5.getText(),
                lokasi.getText(), rt.getText(), rw.getText(), desa.getText(), kec.getText(), kota.getText(),lok,ketlain6.getText(),Valid.SetTgl(TglPerkara.getSelectedItem()+"")+" "+TglPerkara.getSelectedItem().toString().substring(11,19),
                aktivitas, kethobby.getText(), ketlain7.getText(),
                Ket.getText()
                })==true){
                    emptTeks();
            }
        }
    
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
//        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
//            BtnSimpanActionPerformed(null);
//        }else{
//           Valid.pindah(evt,CatatanKhusus,BtnBatal);
//        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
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
                if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                    hapus();
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh dokter yang bersangkutan..!!");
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
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh dokter yang bersangkutan..!!");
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
            try{
                if(TCari.getText().trim().equals("")){
                    ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_ranap_panss_ec.tanggal,"+
                        "penilaian_ranap_panss_ec.kd_dokter,penilaian_ranap_panss_ec.gaduh_gelisah,penilaian_ranap_panss_ec.skor_p4,penilaian_ranap_panss_ec.permusuhan,penilaian_ranap_panss_ec.skor_p7, penilaian_ranap_panss_ec.ketegangan,penilaian_ranap_panss_ec.skor_g4, penilaian_ranap_panss_ec.tidak_kooperatif,"+
                        "penilaian_ranap_panss_ec.skor_g8,penilaian_ranap_panss_ec.pengendalian_impuls_buruk,penilaian_ranap_panss_ec.skor_g14,penilaian_ranap_panss_ec.total_skor,penilaian_ranap_panss_ec.kesimpulan,dokter.nm_dokter "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_ranap_panss_ec on reg_periksa.no_rawat=penilaian_ranap_panss_ec.no_rawat "+
                        "inner join dokter on penilaian_ranap_panss_ec.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_ranap_panss_ec.tanggal between ? and ? order by penilaian_ranap_panss_ec.tanggal");
                }else{
                    ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_ranap_panss_ec.tanggal,"+
                        "penilaian_ranap_panss_ec.kd_dokter,penilaian_ranap_panss_ec.gaduh_gelisah,penilaian_ranap_panss_ec.skor_p4,penilaian_ranap_panss_ec.permusuhan,penilaian_ranap_panss_ec.skor_p7, penilaian_ranap_panss_ec.ketegangan,penilaian_ranap_panss_ec.skor_g4, penilaian_ranap_panss_ec.tidak_kooperatif,"+
                        "penilaian_ranap_panss_ec.skor_g8,penilaian_ranap_panss_ec.pengendalian_impuls_buruk,penilaian_ranap_panss_ec.skor_g14,penilaian_ranap_panss_ec.total_skor,penilaian_ranap_panss_ec.kesimpulan,dokter.nm_dokter "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_ranap_panss_ec on reg_periksa.no_rawat=penilaian_ranap_panss_ec.no_rawat "+
                        "inner join dokter on penilaian_ranap_panss_ec.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_ranap_panss_ec.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_ranap_panss_ec.kd_dokter like ? or dokter.nm_dokter like ?) order by penilaian_ranap_panss_ec.tanggal");
                }

                try {
                    if(TCari.getText().trim().equals("")){
                        ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                    }else{
                        ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                        ps.setString(3,"%"+TCari.getText()+"%");
                        ps.setString(4,"%"+TCari.getText()+"%");
                        ps.setString(5,"%"+TCari.getText()+"%");
                        ps.setString(6,"%"+TCari.getText()+"%");
                        ps.setString(7,"%"+TCari.getText()+"%");
                    }  
                    rs=ps.executeQuery();
                    htmlContent = new StringBuilder();
                    htmlContent.append(                             
                        "<tr class='isi'>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>No.Rawat</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>No.RM</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Nama Pasien</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Tgl.Lahir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>J.K.</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Kode Dokter</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Nama Dokter</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Tanggal</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Gaduh Gelisah (P4)</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Permusuhan (P7)</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Ketegangan (G4)</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Tidak Kooperatif (G8)</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Pengendalian Impuls yang Buruk (G14)</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Total Skor</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Kesimpulan Masuk Ruangan</b></td>"+
                                
                        "</tr>"
                    );
                    while(rs.next()){
                        htmlContent.append(
                            "<tr class='isi'>"+
                               "<td valign='top'>"+rs.getString("no_rawat")+"</td>"+
                               "<td valign='top'>"+rs.getString("no_rkm_medis")+"</td>"+
                               "<td valign='top'>"+rs.getString("nm_pasien")+"</td>"+
                               "<td valign='top'>"+rs.getString("tgl_lahir")+"</td>"+
                               "<td valign='top'>"+rs.getString("jk")+"</td>"+
                               "<td valign='top'>"+rs.getString("kd_dokter")+"</td>"+
                               "<td valign='top'>"+rs.getString("nm_dokter")+"</td>"+
                               "<td valign='top'>"+rs.getString("tanggal")+"</td>"+
                               "<td valign='top'>"+rs.getString("gaduh_gelisah")+"</td>"+
                               "<td valign='top'>"+rs.getString("permusuhan")+"</td>"+
                               "<td valign='top'>"+rs.getString("ketegangan")+"</td>"+
                               "<td valign='top'>"+rs.getString("tidak_kooperatif")+"</td>"+
                               "<td valign='top'>"+rs.getString("pengendalian_impuls_buruk")+"</td>"+
                               "<td valign='top'>"+rs.getString("total_skor")+"</td>"+
                               "<td valign='top'>"+rs.getString("kesimpulan")+"</td>"+
                            "</tr>");
                    }
                    LoadHTML.setText(
                        "<html>"+
                          "<table width='4500px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                           htmlContent.toString()+
                          "</table>"+
                        "</html>"
                    );

                    File g = new File("file2.css");            
                    BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                    bg.write(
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
                    bg.close();

                    File f = new File("DataPenilaianAwalMedisRalan.html");            
                    BufferedWriter bw = new BufferedWriter(new FileWriter(f));            
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='4500px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA PENILAIAN PRE ANESTESI<br><br></font>"+        
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();                         
                    Desktop.getDesktop().browse(f.toURI());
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
            TCari.setText("");
            tampil();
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
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                TabRawat.setSelectedIndex(0);
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                    TabRawat.setSelectedIndex(0);
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setAlwaysOnTop(false);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        //Valid.pindah(evt,Edukasi,Hubungan);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==1){
            tampil();
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void TglAsuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglAsuhanKeyPressed
//        Valid.pindah(evt,BtnDokter,Diagnosa);
    }//GEN-LAST:event_TglAsuhanKeyPressed

    private void MnPenilaianMedisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianMedisActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());          
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString())); 
            
            Valid.MyReportqry("rptCetakPenilaianPasienTrauma.jasper","report","::[ Laporan Pasien Dengan Trauma ]::",
                "select reg_periksa.no_rawat,   " +
"                    	 pasien.no_rkm_medis,   " +
"                    	 pasien.nm_pasien,   " +
"                    	 if(pasien.jk='L','Laki-Laki','Perempuan') as jk,   " +
"                    	 pasien.tgl_lahir,   " +
"                    	 penilaian_pasien_trauma.kd_dokter,   " +
"                    	 penilaian_pasien_trauma.tanggal,   " +
"                    	 penilaian_pasien_trauma.sebab,   " +
"                    	 penilaian_pasien_trauma.tidakditemukan1,   " +
"                    	 penilaian_pasien_trauma.tidakditemukan2,   " +
"                    	 penilaian_pasien_trauma.ketlain1,   " +
"                    	 penilaian_pasien_trauma.tidakditemukan3,   " +
"                    	 penilaian_pasien_trauma.ketlain2,   " +
"                    	 penilaian_pasien_trauma.tidakditemukan4,   " +
"                    	 penilaian_pasien_trauma.ketlain3,   " +
"                    	 penilaian_pasien_trauma.kerja,   " +
"                    	 penilaian_pasien_trauma.ketjatuh,   " +
"                    	 penilaian_pasien_trauma.ketolahraga,   " +
"                    	 penilaian_pasien_trauma.rumahtangga,   " +
"                    	 penilaian_pasien_trauma.ketbendatajam,   " +
"                    	 penilaian_pasien_trauma.ketlain4,   " +
"                    	 penilaian_pasien_trauma.lingkungan,   " +
"                    	 penilaian_pasien_trauma.ketbencana,   " +
"                    	 penilaian_pasien_trauma.ketlain5,   " +
"                    	 penilaian_pasien_trauma.lokasi_jl,   " +
"                    	 penilaian_pasien_trauma.lokasi_rt,   " +
"                    	 penilaian_pasien_trauma.lokasi_rw,   " +
"                    	 penilaian_pasien_trauma.lokasi_desa,   " +
"                    	 penilaian_pasien_trauma.lokasi_kec,   " +
"                    	 penilaian_pasien_trauma.lokasi_kota,   " +
"                    	 penilaian_pasien_trauma.lokasi_kejadian,   " +
"                    	 penilaian_pasien_trauma.ketlain6,   " +
"                    	 penilaian_pasien_trauma.tanggalkejadian,   " +
"                    	 penilaian_pasien_trauma.aktivitas,   " +
"                    	 penilaian_pasien_trauma.kethobby,   " +
"                    	 penilaian_pasien_trauma.ketlain7,   " +
"                    	 penilaian_pasien_trauma.ket,   " +
"                    	 dokter.nm_dokter    " +
"                    	 from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis    " +
"                        inner join penilaian_pasien_trauma on reg_periksa.no_rawat=penilaian_pasien_trauma.no_rawat    " +
"                        inner join dokter on penilaian_pasien_trauma.kd_dokter=dokter.kd_dokter " +
                "where penilaian_pasien_trauma.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                "and penilaian_pasien_trauma.tanggal='"+tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    
    private void motor1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_motor1ActionPerformed
        if (motor1.isSelected()){
            tabrakan.setEnabled(true);
            selip.setEnabled(true);
            benda.setEnabled(true);
            lubang.setEnabled(true);
            lain2.setEnabled(true);
        }
    }//GEN-LAST:event_motor1ActionPerformed

    private void ketkecelakaanolahragaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketkecelakaanolahragaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketkecelakaanolahragaActionPerformed

    private void a1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_a1MousePressed
        // TODO add your handling code here:
        

    }//GEN-LAST:event_a1MousePressed

    private void a1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a1ActionPerformed
        // TODO add your handling code here:
        if (a1.isSelected()){
            pengemudi.setEnabled(true);
            penumpang.setEnabled(true);
            pejalan.setEnabled(true);
            
            jatuhketinggian.setEnabled(false);
            jatuhketinggian.setSelected(false);
            ketjatuh.setEnabled(false);
            ketjatuh.setText("");
            kejatuhan.setEnabled(false);
            kejatuhan.setSelected(false);
            kenamesin.setEnabled(false);
            kenamesin.setSelected(false);
            
            ketkecelakaanolahraga.setEnabled(false);
            ketkecelakaanolahraga.setText("");
            
            bendatajam.setEnabled(false);
            bendatajam.setSelected(false);
            ketbendatajam.setEnabled(false);
            ketbendatajam.setText("");
            terpeleset.setEnabled(false);
            terpeleset.setSelected(false);
            jatuhdiri.setEnabled(false);
            jatuhdiri.setSelected(false);
            lain4.setEnabled(false);
            lain4.setSelected(false);
            ketlain4.setEnabled(false);
            ketlain4.setText("");
            
            aniaya.setEnabled(false);
            aniaya.setSelected(false);
            kerusuhan.setEnabled(false);
            kerusuhan.setSelected(false);
            bencanaalam.setEnabled(false);
            bencanaalam.setSelected(false);
            ketbendatajam.setEnabled(false);
            ketbendatajam.setText("");
            lain5.setEnabled(false);
            lain5.setSelected(false);
            ketlain5.setEnabled(false);
            ketlain5.setText("");
            
            bayangan.setSelected(true);
            bayangan1.setSelected(true);
            bayangan2.setSelected(true);
        }
    }//GEN-LAST:event_a1ActionPerformed

    private void pengemudiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pengemudiActionPerformed
        // TODO add your handling code here:
        if (pengemudi.isSelected()){
            sepeda1.setEnabled(true);
            motor1.setEnabled(true);
            mobil1.setEnabled(true);
            bus1.setEnabled(true);
            truk1.setEnabled(true);
            kereta1.setEnabled(true);
            lain1.setEnabled(true);
        }
    }//GEN-LAST:event_pengemudiActionPerformed

    private void penumpangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_penumpangActionPerformed
        if (penumpang.isSelected()){
            sepeda1.setEnabled(true);
            motor1.setEnabled(true);
            mobil1.setEnabled(true);
            bus1.setEnabled(true);
            truk1.setEnabled(true);
            kereta1.setEnabled(true);
            lain1.setEnabled(true);
        }
    }//GEN-LAST:event_penumpangActionPerformed

    private void pejalanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pejalanActionPerformed
        if (pejalan.isSelected()){
            sepeda1.setEnabled(true);
            motor1.setEnabled(true);
            mobil1.setEnabled(true);
            bus1.setEnabled(true);
            truk1.setEnabled(true);
            kereta1.setEnabled(true);
            lain1.setEnabled(true);
        }
    }//GEN-LAST:event_pejalanActionPerformed

    private void sepeda1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sepeda1ActionPerformed
        if (sepeda1.isSelected()){
            tabrakan.setEnabled(true);
            selip.setEnabled(true);
            benda.setEnabled(true);
            lubang.setEnabled(true);
            lain2.setEnabled(true);
        }
    }//GEN-LAST:event_sepeda1ActionPerformed

    private void kenamesinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kenamesinActionPerformed
        
    }//GEN-LAST:event_kenamesinActionPerformed

    private void a5MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_a5MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_a5MousePressed

    private void a5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a5ActionPerformed
        if (a5.isSelected()){
            aniaya.setEnabled(true);
            kerusuhan.setEnabled(true);
            bencanaalam.setEnabled(true);
            lain5.setEnabled(true);
            
            pengemudi.setEnabled(false);
            pengemudi.setSelected(false);
            penumpang.setEnabled(false);
            penumpang.setSelected(false);
            pejalan.setEnabled(false);
            pejalan.setSelected(false);
            sepeda1.setEnabled(false);
            sepeda1.setSelected(false);
            motor1.setEnabled(false);
            motor1.setSelected(false);
            mobil1.setEnabled(false);
            mobil1.setSelected(false);
            bus1.setEnabled(false);
            bus1.setSelected(false);
            truk1.setEnabled(false);
            truk1.setSelected(false);
            kereta1.setEnabled(false);
            kereta1.setSelected(false);
            lain1.setEnabled(false);
            lain1.setSelected(false);
            tabrakan.setEnabled(false);
            tabrakan.setSelected(false);
            selip.setEnabled(false);
            selip.setSelected(false);
            benda.setEnabled(false);
            benda.setSelected(false);
            lubang.setEnabled(false);
            lubang.setSelected(false);
            lain2.setEnabled(false);
            lain2.setSelected(false);
            pejalan2.setEnabled(false);
            pejalan2.setSelected(false);
            sepeda2.setEnabled(false);
            sepeda2.setSelected(false);
            motor2.setEnabled(false);
            motor2.setSelected(false);
            mobil2.setEnabled(false);
            mobil2.setSelected(false);
            bus2.setEnabled(false);
            bus2.setSelected(false);
            truk2.setEnabled(false);
            truk2.setSelected(false);
            kereta2.setEnabled(false);
            kereta2.setSelected(false);
            lain3.setEnabled(false);
            lain3.setSelected(false);
            ketlain1.setEnabled(false);
            ketlain1.setText("");
            ketlain2.setEnabled(false);
            ketlain2.setText("");
            ketlain3.setEnabled(false);
            ketlain3.setText("");
            
            jatuhketinggian.setEnabled(false);
            jatuhketinggian.setSelected(false);
            ketjatuh.setEnabled(false);
            ketjatuh.setText("");
            kejatuhan.setEnabled(false);
            kejatuhan.setSelected(false);
            kenamesin.setEnabled(false);
            kenamesin.setSelected(false);
            
            ketkecelakaanolahraga.setEnabled(false);
            ketkecelakaanolahraga.setText("");
            
            bendatajam.setEnabled(false);
            bendatajam.setSelected(false);
            ketbendatajam.setEnabled(false);
            ketbendatajam.setText("");
            terpeleset.setEnabled(false);
            terpeleset.setSelected(false);
            jatuhdiri.setEnabled(false);
            jatuhdiri.setSelected(false);
            lain4.setEnabled(false);
            lain4.setSelected(false);
            ketlain4.setEnabled(false);
            ketlain4.setText("");
            
            bayangan1.setSelected(true);
            bayangan2.setSelected(true);
            bayangan3.setSelected(true);
            bayangan4.setSelected(true);
            bayangan5.setSelected(true);
            bayangan6.setSelected(true);
        }
    }//GEN-LAST:event_a5ActionPerformed

    private void mobil1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mobil1ActionPerformed
        if (mobil1.isSelected()){
            tabrakan.setEnabled(true);
            selip.setEnabled(true);
            benda.setEnabled(true);
            lubang.setEnabled(true);
            lain2.setEnabled(true);
        }
    }//GEN-LAST:event_mobil1ActionPerformed

    private void lain1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lain1ActionPerformed
        if (lain1.isSelected()){
            tabrakan.setEnabled(true);
            selip.setEnabled(true);
            benda.setEnabled(true);
            lubang.setEnabled(true);
            lain2.setEnabled(true);
            ketlain1.setEnabled(true);
        }
    }//GEN-LAST:event_lain1ActionPerformed

    private void kereta1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kereta1ActionPerformed
        if (kereta1.isSelected()){
            tabrakan.setEnabled(true);
            selip.setEnabled(true);
            benda.setEnabled(true);
            lubang.setEnabled(true);
            lain2.setEnabled(true);
        }
    }//GEN-LAST:event_kereta1ActionPerformed

    private void truk1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_truk1ActionPerformed
        if (truk1.isSelected()){
            tabrakan.setEnabled(true);
            selip.setEnabled(true);
            benda.setEnabled(true);
            lubang.setEnabled(true);
            lain2.setEnabled(true);
        }
    }//GEN-LAST:event_truk1ActionPerformed

    private void tabrakanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tabrakanActionPerformed
        if (tabrakan.isSelected()){
            pejalan2.setEnabled(true);
            sepeda2.setEnabled(true);
            motor2.setEnabled(true);
            mobil2.setEnabled(true);
            bus2.setEnabled(true);
            truk2.setEnabled(true);
            kereta2.setEnabled(true);
            lain3.setEnabled(true);
        }
    }//GEN-LAST:event_tabrakanActionPerformed

    private void selipActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selipActionPerformed
        if (selip.isSelected()){
            pejalan2.setEnabled(true);
            sepeda2.setEnabled(true);
            motor2.setEnabled(true);
            mobil2.setEnabled(true);
            bus2.setEnabled(true);
            truk2.setEnabled(true);
            kereta2.setEnabled(true);
            lain3.setEnabled(true);
        }
    }//GEN-LAST:event_selipActionPerformed

    private void bendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bendaActionPerformed
        if (benda.isSelected()){
            pejalan2.setEnabled(true);
            sepeda2.setEnabled(true);
            motor2.setEnabled(true);
            mobil2.setEnabled(true);
            bus2.setEnabled(true);
            truk2.setEnabled(true);
            kereta2.setEnabled(true);
            lain3.setEnabled(true);
        }
    }//GEN-LAST:event_bendaActionPerformed

    private void lubangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lubangActionPerformed
        if (lubang.isSelected()){
            pejalan2.setEnabled(true);
            sepeda2.setEnabled(true);
            motor2.setEnabled(true);
            mobil2.setEnabled(true);
            bus2.setEnabled(true);
            truk2.setEnabled(true);
            kereta2.setEnabled(true);
            lain3.setEnabled(true);
        }
    }//GEN-LAST:event_lubangActionPerformed

    private void lain2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lain2ActionPerformed
        if (lain2.isSelected()){
            pejalan2.setEnabled(true);
            sepeda2.setEnabled(true);
            motor2.setEnabled(true);
            mobil2.setEnabled(true);
            bus2.setEnabled(true);
            truk2.setEnabled(true);
            kereta2.setEnabled(true);
            lain3.setEnabled(true);
            ketlain2.setEnabled(true);
        }
    }//GEN-LAST:event_lain2ActionPerformed

    private void ketlain2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketlain2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketlain2ActionPerformed

    private void pejalan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pejalan2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pejalan2ActionPerformed

    private void motor2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_motor2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_motor2ActionPerformed

    private void mobil2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mobil2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mobil2ActionPerformed

    private void bus2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bus2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bus2ActionPerformed

    private void truk2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_truk2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_truk2ActionPerformed

    private void kereta2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kereta2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kereta2ActionPerformed

    private void lain3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lain3ActionPerformed
        if (lain3.isSelected()){
            ketlain3.setEnabled(true);
        }
    }//GEN-LAST:event_lain3ActionPerformed

    private void ketlain3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketlain3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketlain3ActionPerformed

    private void sepeda2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sepeda2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sepeda2ActionPerformed

    private void bus1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bus1ActionPerformed
        if (bus1.isSelected()){
            tabrakan.setEnabled(true);
            selip.setEnabled(true);
            benda.setEnabled(true);
            lubang.setEnabled(true);
            lain2.setEnabled(true);
        }
    }//GEN-LAST:event_bus1ActionPerformed

    private void ketlain1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketlain1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketlain1ActionPerformed

    private void jatuhketinggianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jatuhketinggianActionPerformed
        if (jatuhketinggian.isSelected()){
            ketjatuh.setEnabled(true);
        }
    }//GEN-LAST:event_jatuhketinggianActionPerformed

    private void kejatuhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kejatuhanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kejatuhanActionPerformed

    private void a2MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_a2MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_a2MousePressed

    private void a2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a2ActionPerformed
        if (a2.isSelected()){
            jatuhketinggian.setEnabled(true);
            kejatuhan.setEnabled(true);
            kenamesin.setEnabled(true);
            
            pengemudi.setEnabled(false);
            pengemudi.setSelected(false);
            penumpang.setEnabled(false);
            penumpang.setSelected(false);
            pejalan.setEnabled(false);
            pejalan.setSelected(false);
            sepeda1.setEnabled(false);
            sepeda1.setSelected(false);
            motor1.setEnabled(false);
            motor1.setSelected(false);
            mobil1.setEnabled(false);
            mobil1.setSelected(false);
            bus1.setEnabled(false);
            bus1.setSelected(false);
            truk1.setEnabled(false);
            truk1.setSelected(false);
            kereta1.setEnabled(false);
            kereta1.setSelected(false);
            lain1.setEnabled(false);
            lain1.setSelected(false);
            tabrakan.setEnabled(false);
            tabrakan.setSelected(false);
            selip.setEnabled(false);
            selip.setSelected(false);
            benda.setEnabled(false);
            benda.setSelected(false);
            lubang.setEnabled(false);
            lubang.setSelected(false);
            lain2.setEnabled(false);
            lain2.setSelected(false);
            pejalan2.setEnabled(false);
            pejalan2.setSelected(false);
            sepeda2.setEnabled(false);
            sepeda2.setSelected(false);
            motor2.setEnabled(false);
            motor2.setSelected(false);
            mobil2.setEnabled(false);
            mobil2.setSelected(false);
            bus2.setEnabled(false);
            bus2.setSelected(false);
            truk2.setEnabled(false);
            truk2.setSelected(false);
            kereta2.setEnabled(false);
            kereta2.setSelected(false);
            lain3.setEnabled(false);
            lain3.setSelected(false);
            ketlain1.setEnabled(false);
            ketlain1.setText("");
            ketlain2.setEnabled(false);
            ketlain2.setText("");
            ketlain3.setEnabled(false);
            ketlain3.setText("");
            
            ketkecelakaanolahraga.setEnabled(false);
            ketkecelakaanolahraga.setText("");
            
            bendatajam.setEnabled(false);
            bendatajam.setSelected(false);
            ketbendatajam.setEnabled(false);
            ketbendatajam.setText("");
            terpeleset.setEnabled(false);
            terpeleset.setSelected(false);
            jatuhdiri.setEnabled(false);
            jatuhdiri.setSelected(false);
            lain4.setEnabled(false);
            lain4.setSelected(false);
            ketlain4.setEnabled(false);
            ketlain4.setText("");
            
            aniaya.setEnabled(false);
            aniaya.setSelected(false);
            kerusuhan.setEnabled(false);
            kerusuhan.setSelected(false);
            bencanaalam.setEnabled(false);
            bencanaalam.setSelected(false);
            ketbendatajam.setEnabled(false);
            ketbendatajam.setText("");
            lain5.setEnabled(false);
            lain5.setSelected(false);
            ketlain5.setEnabled(false);
            ketlain5.setText("");
            
            bayangan.setSelected(true);
            bayangan1.setSelected(true);
            bayangan2.setSelected(true);
            bayangan3.setSelected(true);
            bayangan4.setSelected(true);
            bayangan5.setSelected(true);
            bayangan6.setSelected(true);
        }
    }//GEN-LAST:event_a2ActionPerformed

    private void ketjatuhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketjatuhActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketjatuhActionPerformed

    private void a3MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_a3MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_a3MousePressed

    private void a3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a3ActionPerformed
        if (a3.isSelected()){
            ketkecelakaanolahraga.setEnabled(true);
            
            jatuhketinggian.setEnabled(false);
            jatuhketinggian.setSelected(false);
            ketjatuh.setEnabled(false);
            ketjatuh.setText("");
            kejatuhan.setEnabled(false);
            kejatuhan.setSelected(false);
            kenamesin.setEnabled(false);
            kenamesin.setSelected(false);
            
            pengemudi.setEnabled(false);
            pengemudi.setSelected(false);
            penumpang.setEnabled(false);
            penumpang.setSelected(false);
            pejalan.setEnabled(false);
            pejalan.setSelected(false);
            sepeda1.setEnabled(false);
            sepeda1.setSelected(false);
            motor1.setEnabled(false);
            motor1.setSelected(false);
            mobil1.setEnabled(false);
            mobil1.setSelected(false);
            bus1.setEnabled(false);
            bus1.setSelected(false);
            truk1.setEnabled(false);
            truk1.setSelected(false);
            kereta1.setEnabled(false);
            kereta1.setSelected(false);
            lain1.setEnabled(false);
            lain1.setSelected(false);
            tabrakan.setEnabled(false);
            tabrakan.setSelected(false);
            selip.setEnabled(false);
            selip.setSelected(false);
            benda.setEnabled(false);
            benda.setSelected(false);
            lubang.setEnabled(false);
            lubang.setSelected(false);
            lain2.setEnabled(false);
            lain2.setSelected(false);
            pejalan2.setEnabled(false);
            pejalan2.setSelected(false);
            sepeda2.setEnabled(false);
            sepeda2.setSelected(false);
            motor2.setEnabled(false);
            motor2.setSelected(false);
            mobil2.setEnabled(false);
            mobil2.setSelected(false);
            bus2.setEnabled(false);
            bus2.setSelected(false);
            truk2.setEnabled(false);
            truk2.setSelected(false);
            kereta2.setEnabled(false);
            kereta2.setSelected(false);
            lain3.setEnabled(false);
            lain3.setSelected(false);
            ketlain1.setEnabled(false);
            ketlain1.setText("");
            ketlain2.setEnabled(false);
            ketlain2.setText("");
            ketlain3.setEnabled(false);
            ketlain3.setText("");
            
            bendatajam.setEnabled(false);
            bendatajam.setSelected(false);
            ketbendatajam.setEnabled(false);
            ketbendatajam.setText("");
            terpeleset.setEnabled(false);
            terpeleset.setSelected(false);
            jatuhdiri.setEnabled(false);
            jatuhdiri.setSelected(false);
            lain4.setEnabled(false);
            lain4.setSelected(false);
            ketlain4.setEnabled(false);
            ketlain4.setText("");
            
            aniaya.setEnabled(false);
            aniaya.setSelected(false);
            kerusuhan.setEnabled(false);
            kerusuhan.setSelected(false);
            bencanaalam.setEnabled(false);
            bencanaalam.setSelected(false);
            ketbendatajam.setEnabled(false);
            ketbendatajam.setText("");
            lain5.setEnabled(false);
            lain5.setSelected(false);
            ketlain5.setEnabled(false);
            ketlain5.setText("");
            
            bayangan.setSelected(true);
            bayangan1.setSelected(true);
            bayangan2.setSelected(true);
            bayangan3.setSelected(true);
            bayangan4.setSelected(true);
            bayangan5.setSelected(true);
            bayangan6.setSelected(true);
        }
    }//GEN-LAST:event_a3ActionPerformed

    private void lain4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lain4ActionPerformed
        if (lain4.isSelected()){
            ketlain4.setEnabled(true);
        }
    }//GEN-LAST:event_lain4ActionPerformed

    private void ketlain4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketlain4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketlain4ActionPerformed

    private void bencanaalamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bencanaalamActionPerformed
        if (bencanaalam.isSelected()){
            ketbencana.setEnabled(true);
        }
    }//GEN-LAST:event_bencanaalamActionPerformed

    private void terpelesetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_terpelesetActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_terpelesetActionPerformed

    private void jatuhdiriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jatuhdiriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jatuhdiriActionPerformed

    private void ketbencanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketbencanaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketbencanaActionPerformed

    private void a4MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_a4MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_a4MousePressed

    private void a4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a4ActionPerformed
        if (a4.isSelected()){
            bendatajam.setEnabled(true);
            terpeleset.setEnabled(true);
            jatuhdiri.setEnabled(true);
            lain4.setEnabled(true);
            
            pengemudi.setEnabled(false);
            pengemudi.setSelected(false);
            penumpang.setEnabled(false);
            penumpang.setSelected(false);
            pejalan.setEnabled(false);
            pejalan.setSelected(false);
            sepeda1.setEnabled(false);
            sepeda1.setSelected(false);
            motor1.setEnabled(false);
            motor1.setSelected(false);
            mobil1.setEnabled(false);
            mobil1.setSelected(false);
            bus1.setEnabled(false);
            bus1.setSelected(false);
            truk1.setEnabled(false);
            truk1.setSelected(false);
            kereta1.setEnabled(false);
            kereta1.setSelected(false);
            lain1.setEnabled(false);
            lain1.setSelected(false);
            tabrakan.setEnabled(false);
            tabrakan.setSelected(false);
            selip.setEnabled(false);
            selip.setSelected(false);
            benda.setEnabled(false);
            benda.setSelected(false);
            lubang.setEnabled(false);
            lubang.setSelected(false);
            lain2.setEnabled(false);
            lain2.setSelected(false);
            pejalan2.setEnabled(false);
            pejalan2.setSelected(false);
            sepeda2.setEnabled(false);
            sepeda2.setSelected(false);
            motor2.setEnabled(false);
            motor2.setSelected(false);
            mobil2.setEnabled(false);
            mobil2.setSelected(false);
            bus2.setEnabled(false);
            bus2.setSelected(false);
            truk2.setEnabled(false);
            truk2.setSelected(false);
            kereta2.setEnabled(false);
            kereta2.setSelected(false);
            lain3.setEnabled(false);
            lain3.setSelected(false);
            ketlain1.setEnabled(false);
            ketlain1.setText("");
            ketlain2.setEnabled(false);
            ketlain2.setText("");
            ketlain3.setEnabled(false);
            ketlain3.setText("");
            
            jatuhketinggian.setEnabled(false);
            jatuhketinggian.setSelected(false);
            ketjatuh.setEnabled(false);
            ketjatuh.setText("");
            kejatuhan.setEnabled(false);
            kejatuhan.setSelected(false);
            kenamesin.setEnabled(false);
            kenamesin.setSelected(false);
            
            ketkecelakaanolahraga.setEnabled(false);
            ketkecelakaanolahraga.setText("");
            
            aniaya.setEnabled(false);
            aniaya.setSelected(false);
            kerusuhan.setEnabled(false);
            kerusuhan.setSelected(false);
            bencanaalam.setEnabled(false);
            bencanaalam.setSelected(false);
            ketbendatajam.setEnabled(false);
            ketbendatajam.setText("");
            lain5.setEnabled(false);
            lain5.setSelected(false);
            ketlain5.setEnabled(false);
            ketlain5.setText("");
            
            bayangan.setSelected(true);
            bayangan2.setSelected(true);
            bayangan3.setSelected(true);
            bayangan4.setSelected(true);
            bayangan5.setSelected(true);
            bayangan6.setSelected(true);
        }
    }//GEN-LAST:event_a4ActionPerformed

    private void bendatajamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bendatajamActionPerformed
        if (bendatajam.isSelected()){
            ketbendatajam.setEnabled(true);
        }
    }//GEN-LAST:event_bendatajamActionPerformed

    private void lain6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lain6ActionPerformed
        if (lain6.isSelected()){
            ketlain6.setEnabled(true);
        }
    }//GEN-LAST:event_lain6ActionPerformed

    private void kerusuhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kerusuhanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kerusuhanActionPerformed

    private void lokasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lokasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lokasiActionPerformed

    private void bayanganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bayanganActionPerformed
        if (lain5.isSelected()){
            ketlain5.setEnabled(true);
        }
    }//GEN-LAST:event_bayanganActionPerformed

    private void desaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_desaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_desaActionPerformed

    private void ketbendatajamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketbendatajamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketbendatajamActionPerformed

    private void ketlain6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketlain6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketlain6ActionPerformed

    private void rtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rtActionPerformed

    private void rwActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rwActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rwActionPerformed

    private void kecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kecActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kecActionPerformed

    private void kotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kotaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kotaActionPerformed

    private void aniayaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aniayaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_aniayaActionPerformed

    private void jalanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jalanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jalanActionPerformed

    private void jurangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jurangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jurangActionPerformed

    private void sawahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sawahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sawahActionPerformed

    private void rumahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rumahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rumahActionPerformed

    private void ketlain5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketlain5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketlain5ActionPerformed

    private void TglPerkaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPerkaraKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPerkaraKeyPressed

    private void olahragaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_olahragaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_olahragaActionPerformed

    private void bekerjaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bekerjaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bekerjaActionPerformed

    private void hobbyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hobbyActionPerformed
        if (hobby.isSelected()){
            kethobby.setEnabled(true);
        }
    }//GEN-LAST:event_hobbyActionPerformed

    private void lain7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lain7ActionPerformed
        if (lain7.isSelected()){
            ketlain7.setEnabled(true);
        }
    }//GEN-LAST:event_lain7ActionPerformed

    private void kethobbyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kethobbyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kethobbyActionPerformed

    private void ketlain7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketlain7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketlain7ActionPerformed

    private void KetKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetKeyPressed
//        Valid.pindah2(evt,Kulit,KetLokalis);
    }//GEN-LAST:event_KetKeyPressed

    private void lain5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lain5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lain5ActionPerformed

    private void bayangan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bayangan1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bayangan1ActionPerformed

    private void bayangan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bayangan2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bayangan2ActionPerformed

    private void bayangan3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bayangan3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bayangan3ActionPerformed

    private void bayangan4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bayangan4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bayangan4ActionPerformed

    private void bayangan5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bayangan5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bayangan5ActionPerformed

    private void bayangan6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bayangan6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bayangan6ActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMPenilaianPasienTrauma dialog = new RMPenilaianPasienTrauma(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDokter;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.TextBox Jk;
    private widget.TextBox KdDokter;
    private widget.TextArea Ket;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private widget.TextBox NmDokter;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal TglAsuhan;
    private widget.TextBox TglLahir;
    private widget.Tanggal TglPerkara;
    private javax.swing.JRadioButton a1;
    private javax.swing.JRadioButton a2;
    private javax.swing.JRadioButton a3;
    private javax.swing.JRadioButton a4;
    private javax.swing.JRadioButton a5;
    private javax.swing.JRadioButton aniaya;
    private javax.swing.JRadioButton bayangan;
    private javax.swing.JRadioButton bayangan1;
    private javax.swing.JRadioButton bayangan2;
    private javax.swing.JRadioButton bayangan3;
    private javax.swing.JRadioButton bayangan4;
    private javax.swing.JRadioButton bayangan5;
    private javax.swing.JRadioButton bayangan6;
    private javax.swing.JRadioButton bekerja;
    private javax.swing.JRadioButton bencanaalam;
    private javax.swing.JRadioButton benda;
    private javax.swing.JRadioButton bendatajam;
    private javax.swing.JRadioButton bus1;
    private javax.swing.JRadioButton bus2;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup10;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.ButtonGroup buttonGroup5;
    private javax.swing.ButtonGroup buttonGroup6;
    private javax.swing.ButtonGroup buttonGroup7;
    private javax.swing.ButtonGroup buttonGroup8;
    private javax.swing.ButtonGroup buttonGroup9;
    private widget.TextBox desa;
    private javax.swing.JRadioButton hobby;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel15;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel28;
    private widget.Label jLabel29;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator11;
    private javax.swing.JSeparator jSeparator12;
    private javax.swing.JSeparator jSeparator15;
    private javax.swing.JSeparator jSeparator16;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JRadioButton jalan;
    private javax.swing.JRadioButton jatuhdiri;
    private javax.swing.JRadioButton jatuhketinggian;
    private javax.swing.JRadioButton jurang;
    private widget.TextBox kec;
    private javax.swing.JRadioButton kejatuhan;
    private javax.swing.JRadioButton kenamesin;
    private javax.swing.JRadioButton kereta1;
    private javax.swing.JRadioButton kereta2;
    private javax.swing.JRadioButton kerusuhan;
    private widget.TextBox ketbencana;
    private widget.TextBox ketbendatajam;
    private widget.TextBox kethobby;
    private widget.TextBox ketjatuh;
    private widget.TextBox ketkecelakaanolahraga;
    private widget.TextBox ketlain1;
    private widget.TextBox ketlain2;
    private widget.TextBox ketlain3;
    private widget.TextBox ketlain4;
    private widget.TextBox ketlain5;
    private widget.TextBox ketlain6;
    private widget.TextBox ketlain7;
    private widget.TextBox kota;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label14;
    private javax.swing.JRadioButton lain1;
    private javax.swing.JRadioButton lain2;
    private javax.swing.JRadioButton lain3;
    private javax.swing.JRadioButton lain4;
    private javax.swing.JRadioButton lain5;
    private javax.swing.JRadioButton lain6;
    private javax.swing.JRadioButton lain7;
    private widget.TextBox lokasi;
    private javax.swing.JRadioButton lubang;
    private javax.swing.JRadioButton mobil1;
    private javax.swing.JRadioButton mobil2;
    private javax.swing.JRadioButton motor1;
    private javax.swing.JRadioButton motor2;
    private javax.swing.JRadioButton olahraga;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private javax.swing.JRadioButton pejalan;
    private javax.swing.JRadioButton pejalan2;
    private javax.swing.JRadioButton pengemudi;
    private javax.swing.JRadioButton penumpang;
    private widget.TextBox rt;
    private javax.swing.JRadioButton rumah;
    private widget.TextBox rw;
    private javax.swing.JRadioButton sawah;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane5;
    private javax.swing.JRadioButton selip;
    private javax.swing.JRadioButton sepeda1;
    private javax.swing.JRadioButton sepeda2;
    private javax.swing.JRadioButton tabrakan;
    private widget.Table tbObat;
    private javax.swing.JRadioButton terpeleset;
    private javax.swing.JRadioButton truk1;
    private javax.swing.JRadioButton truk2;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat, " +
                    "	 pasien.no_rkm_medis, " +
                    "	 pasien.nm_pasien, " +
                    "	 if(pasien.jk='L','Laki-Laki','Perempuan') as jk, " +
                    "	 pasien.tgl_lahir, " +
                    "	 penilaian_pasien_trauma.kd_dokter, " +
                    "	 penilaian_pasien_trauma.tanggal, " +
                    "	 penilaian_pasien_trauma.sebab, " +
                    "	 penilaian_pasien_trauma.tidakditemukan1, " +
                    "	 penilaian_pasien_trauma.tidakditemukan2, " +
                    "	 penilaian_pasien_trauma.ketlain1, " +
                    "	 penilaian_pasien_trauma.tidakditemukan3, " +
                    "	 penilaian_pasien_trauma.ketlain2, " +
                    "	 penilaian_pasien_trauma.tidakditemukan4, " +
                    "	 penilaian_pasien_trauma.ketlain3, " +
                    "	 penilaian_pasien_trauma.kerja, " +
                    "	 penilaian_pasien_trauma.ketjatuh, " +
                    "	 penilaian_pasien_trauma.ketolahraga, " +
                    "	 penilaian_pasien_trauma.rumahtangga, " +
                    "	 penilaian_pasien_trauma.ketbendatajam, " +
                    "	 penilaian_pasien_trauma.ketlain4, " +
                    "	 penilaian_pasien_trauma.lingkungan, " +
                    "	 penilaian_pasien_trauma.ketbencana, " +
                    "	 penilaian_pasien_trauma.ketlain5, " +
                    "	 penilaian_pasien_trauma.lokasi_jl, " +
                    "	 penilaian_pasien_trauma.lokasi_rt, " +
                    "	 penilaian_pasien_trauma.lokasi_rw, " +
                    "	 penilaian_pasien_trauma.lokasi_desa, " +
                    "	 penilaian_pasien_trauma.lokasi_kec, " +
                    "	 penilaian_pasien_trauma.lokasi_kota, " +
                    "	 penilaian_pasien_trauma.lokasi_kejadian, " +
                    "	 penilaian_pasien_trauma.ketlain6, " +
                    "	 penilaian_pasien_trauma.tanggalkejadian, " +
                    "	 penilaian_pasien_trauma.aktivitas, " +
                    "	 penilaian_pasien_trauma.kethobby, " +
                    "	 penilaian_pasien_trauma.ketlain7, " +
                    "	 penilaian_pasien_trauma.ket, " +
                    "	 dokter.nm_dokter  " +
                    "	 from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis  " +
                    "    inner join penilaian_pasien_trauma on reg_periksa.no_rawat=penilaian_pasien_trauma.no_rawat  " +
                    "    inner join dokter on penilaian_pasien_trauma.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_pasien_trauma.tanggal between ? and ? order by penilaian_pasien_trauma.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat, " +
                    "	 pasien.no_rkm_medis, " +
                    "	 pasien.nm_pasien, " +
                    "	 if(pasien.jk='L','Laki-Laki','Perempuan') as jk, " +
                    "	 pasien.tgl_lahir, " +
                    "	 penilaian_pasien_trauma.kd_dokter, " +
                    "	 penilaian_pasien_trauma.tanggal, " +
                    "	 penilaian_pasien_trauma.sebab, " +
                    "	 penilaian_pasien_trauma.tidakditemukan1, " +
                    "	 penilaian_pasien_trauma.tidakditemukan2, " +
                    "	 penilaian_pasien_trauma.ketlain1, " +
                    "	 penilaian_pasien_trauma.tidakditemukan3, " +
                    "	 penilaian_pasien_trauma.ketlain2, " +
                    "	 penilaian_pasien_trauma.tidakditemukan4, " +
                    "	 penilaian_pasien_trauma.ketlain3, " +
                    "	 penilaian_pasien_trauma.kerja, " +
                    "	 penilaian_pasien_trauma.ketjatuh, " +
                    "	 penilaian_pasien_trauma.ketolahraga, " +
                    "	 penilaian_pasien_trauma.rumahtangga, " +
                    "	 penilaian_pasien_trauma.ketbendatajam, " +
                    "	 penilaian_pasien_trauma.ketlain4, " +
                    "	 penilaian_pasien_trauma.lingkungan, " +
                    "	 penilaian_pasien_trauma.ketbencana, " +
                    "	 penilaian_pasien_trauma.ketlain5, " +
                    "	 penilaian_pasien_trauma.lokasi_jl, " +
                    "	 penilaian_pasien_trauma.lokasi_rt, " +
                    "	 penilaian_pasien_trauma.lokasi_rw, " +
                    "	 penilaian_pasien_trauma.lokasi_desa, " +
                    "	 penilaian_pasien_trauma.lokasi_kec, " +
                    "	 penilaian_pasien_trauma.lokasi_kota, " +
                    "	 penilaian_pasien_trauma.lokasi_kejadian, " +
                    "	 penilaian_pasien_trauma.ketlain6, " +
                    "	 penilaian_pasien_trauma.tanggalkejadian, " +
                    "	 penilaian_pasien_trauma.aktivitas, " +
                    "	 penilaian_pasien_trauma.kethobby, " +
                    "	 penilaian_pasien_trauma.ketlain7, " +
                    "	 penilaian_pasien_trauma.ket, " +
                    "	 dokter.nm_dokter  " +
                    "	 from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis  " +
                    "    inner join penilaian_pasien_trauma on reg_periksa.no_rawat=penilaian_pasien_trauma.no_rawat  " +
                    "    inner join dokter on penilaian_pasien_trauma.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_pasien_trauma.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_pasien_trauma.kd_dokter like ? or dokter.kd_dokter like ?) order by penilaian_pasien_trauma.tanggal");
            }
                
            try {
                if(TCari.getText().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }   
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),rs.getString("tanggal"),
                        rs.getString("sebab"),rs.getString("tidakditemukan1"),rs.getString("tidakditemukan2"),rs.getString("ketlain1"),rs.getString("tidakditemukan3"),rs.getString("ketlain2"),rs.getString("tidakditemukan4"),rs.getString("ketlain3"),
                        rs.getString("kerja"),rs.getString("ketjatuh"),rs.getString("ketolahraga"),rs.getString("rumahtangga"),rs.getString("ketbendatajam"),rs.getString("ketlain4"),rs.getString("lingkungan"),rs.getString("ketbencana"),rs.getString("ketlain5"),
                        rs.getString("lokasi_jl"),rs.getString("lokasi_rt"),rs.getString("lokasi_rw"),rs.getString("lokasi_desa"),rs.getString("lokasi_kec"),rs.getString("lokasi_kota"),rs.getString("lokasi_kejadian"),rs.getString("ketlain6"),rs.getString("tanggalkejadian"),
                        rs.getString("aktivitas"),rs.getString("kethobby"),rs.getString("ketlain7"),rs.getString("ket")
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
        // Mengatur tanggal menjadi tanggal saat ini
        TglAsuhan.setDate(new Date());
        TglPerkara.setDate(new Date());

        // Mengatur tab yang dipilih menjadi indeks 0
        TabRawat.setSelectedIndex(0);

        // Mengosongkan teks di Jk
        Jk.setText("");

        // Mengosongkan teks tskor dan ruangan
        lokasi.setText("");
        rt.setText("");
        rw.setText("");
        desa.setText("");
        kec.setText("");
        kota.setText("");
        jatuhketinggian.setEnabled(false);
        jatuhketinggian.setSelected(false);
        ketjatuh.setEnabled(false);
        ketjatuh.setText("");
        kejatuhan.setEnabled(false);
        kejatuhan.setSelected(false);
        kenamesin.setEnabled(false);
        kenamesin.setSelected(false);
        
        pengemudi.setEnabled(false);
        pengemudi.setSelected(false);
        penumpang.setEnabled(false);
        penumpang.setSelected(false);
        pejalan.setEnabled(false);
        pejalan.setSelected(false);
        sepeda1.setEnabled(false);
        sepeda1.setSelected(false);
        motor1.setEnabled(false);
        motor1.setSelected(false);
        mobil1.setEnabled(false);
        mobil1.setSelected(false);
        bus1.setEnabled(false);
        bus1.setSelected(false);
        truk1.setEnabled(false);
        truk1.setSelected(false);
        kereta1.setEnabled(false);
        kereta1.setSelected(false);
        lain1.setEnabled(false);
        lain1.setSelected(false);
        tabrakan.setEnabled(false);
        tabrakan.setSelected(false);
        selip.setEnabled(false);
        selip.setSelected(false);
        benda.setEnabled(false);
        benda.setSelected(false);
        lubang.setEnabled(false);
        lubang.setSelected(false);
        lain2.setEnabled(false);
        lain2.setSelected(false);
        pejalan2.setEnabled(false);
        pejalan2.setSelected(false);
        sepeda2.setEnabled(false);
        sepeda2.setSelected(false);
        motor2.setEnabled(false);
        motor2.setSelected(false);
        mobil2.setEnabled(false);
        mobil2.setSelected(false);
        bus2.setEnabled(false);
        bus2.setSelected(false);
        truk2.setEnabled(false);
        truk2.setSelected(false);
        kereta2.setEnabled(false);
        kereta2.setSelected(false);
        lain3.setEnabled(false);
        lain3.setSelected(false);
        ketlain1.setEnabled(false);
        ketlain1.setText("");
        ketlain2.setEnabled(false);
        ketlain2.setText("");
        ketlain3.setEnabled(false);
        ketlain3.setText("");
            
        ketkecelakaanolahraga.setEnabled(false);
        ketkecelakaanolahraga.setText("");
            
        bendatajam.setEnabled(false);
        bendatajam.setSelected(false);
        ketbendatajam.setEnabled(false);
        ketbendatajam.setText("");
        terpeleset.setEnabled(false);
        terpeleset.setSelected(false);
        jatuhdiri.setEnabled(false);
        jatuhdiri.setSelected(false);
        lain4.setEnabled(false);
        lain4.setSelected(false);
        ketlain4.setEnabled(false);
        ketlain4.setText("");
            
        aniaya.setEnabled(false);
        aniaya.setSelected(false);
        kerusuhan.setEnabled(false);
        kerusuhan.setSelected(false);
        bencanaalam.setEnabled(false);
        bencanaalam.setSelected(false);
        ketbendatajam.setEnabled(false);
        ketbendatajam.setText("");
        lain5.setEnabled(false);
        lain5.setSelected(false);
        ketlain5.setEnabled(false);
        ketlain5.setText("");
            
        bayangan.setSelected(true);
        bayangan1.setSelected(true);
        bayangan2.setSelected(true);
        bayangan3.setSelected(true);
        bayangan4.setSelected(true);
        bayangan5.setSelected(true);
        bayangan6.setSelected(true);
        
        
        jalan.setSelected(false);
        
        jurang.setSelected(false);
        
        sawah.setSelected(false);
        
        rumah.setSelected(false);
        
        lain6.setSelected(false);
        
        ketlain6.setText("");
        
        
        olahraga.setSelected(false);
        
        bekerja.setSelected(false);
        
        hobby.setSelected(false);
        
        lain7.setSelected(false);
        
        kethobby.setText("");
        
        ketlain7.setText("");
        Ket.setText("");
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()); 
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()); 
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()); 
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            
            String sebab = tbObat.getValueAt(tbObat.getSelectedRow(), 8).toString();
            if (sebab.contains("Kecelakaan Lalu Lintas")) {
                a1.setSelected(true);
                a1.setEnabled(true);
            } if (sebab.contains("Kecelakaan Kerja/Industri")) {
                a2.setSelected(true);
                a2.setEnabled(true);
            } if (sebab.contains("Kecelakaan Olahraga")) {
                a3.setSelected(true);
                a3.setEnabled(true);
            } if (sebab.contains("Kecelakaan Rumah Tangga")) {
                a4.setSelected(true);
                a4.setEnabled(true);
            } if (sebab.contains("Kecelakaan Lingkungan")) {
                a5.setSelected(true);
                a5.setEnabled(true);
            } 
            
            String tidakditemukan1 = tbObat.getValueAt(tbObat.getSelectedRow(), 9).toString();
            if (tidakditemukan1.contains("Pengemudi")) {
                pengemudi.setSelected(true);
                pengemudi.setEnabled(true);
            } if (tidakditemukan1.contains("Penumpang")) {
                penumpang.setSelected(true);
                penumpang.setEnabled(true);
            } if (tidakditemukan1.contains("Pejalan kaki ditabrak")) {
                pejalan.setSelected(true);
                pejalan.setEnabled(true);
            } 
            
            String tidakditemukan2 = tbObat.getValueAt(tbObat.getSelectedRow(), 10).toString();
            if (tidakditemukan2.contains("Sepeda/Becak")) {
                sepeda1.setSelected(true);
                sepeda1.setEnabled(true);
            } if (tidakditemukan2.contains("Sepeda motor")) {
                motor1.setSelected(true);
                motor1.setEnabled(true);
            } if (tidakditemukan2.contains("Mobil")) {
                mobil1.setSelected(true);
                mobil1.setEnabled(true);
            } if (tidakditemukan2.contains("Bus")) {
                bus1.setSelected(true);
                bus1.setEnabled(true);
            } if (tidakditemukan2.contains("Truk")) {
                truk1.setSelected(true);
                truk1.setEnabled(true);
            } if (tidakditemukan2.contains("Kereta Api")) {
                kereta1.setSelected(true);
                kereta1.setEnabled(true);
            } if (tidakditemukan2.contains("Lain")) {
                lain1.setSelected(true);
                lain1.setEnabled(true);
                ketlain1.setEnabled(true);
            }
            
            ketlain1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            
            String tidakditemukan3 = tbObat.getValueAt(tbObat.getSelectedRow(), 12).toString();
            if (tidakditemukan3.contains("Tabrakan")) {
                tabrakan.setSelected(true);
                tabrakan.setEnabled(true);
            } if (tidakditemukan3.contains("Selip")) {
                selip.setSelected(true);
                selip.setEnabled(true);
            } if (tidakditemukan3.contains("Benda Tak Bergerak")) {
                benda.setSelected(true);
                benda.setEnabled(true);
            } if (tidakditemukan3.contains("Lubang")) {
                lubang.setSelected(true);
                lubang.setEnabled(true);
            } if (tidakditemukan3.contains("Lain")) {
                lain2.setSelected(true);
                lain2.setEnabled(true);
                ketlain2.setEnabled(true);
            } 
            
            ketlain2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            
            String tidakditemukan4 = tbObat.getValueAt(tbObat.getSelectedRow(), 14).toString();
            if (tidakditemukan4.contains("Pejalan kaki")) {
                pejalan2.setSelected(true);
                pejalan2.setEnabled(true);
            } if (tidakditemukan4.contains("Sepeda/Becak")) {
                sepeda2.setSelected(true);
                sepeda2.setEnabled(true);
            } if (tidakditemukan4.contains("Sepeda motor")) {
                motor2.setSelected(true);
                motor2.setEnabled(true);
            } if (tidakditemukan4.contains("Mobil")) {
                mobil2.setSelected(true);
                mobil2.setEnabled(true);
            } if (tidakditemukan4.contains("Bus")) {
                bus2.setSelected(true);
                bus2.setEnabled(true);
            } if (tidakditemukan4.contains("Truk")) {
                truk2.setSelected(true);
                truk2.setEnabled(true);
            } if (tidakditemukan4.contains("Kereta Api")) {
                kereta2.setSelected(true);
                kereta2.setEnabled(true);
            } if (tidakditemukan4.contains("Lain")) {
                lain3.setSelected(true);
                lain3.setEnabled(true);
                ketlain3.setEnabled(true);
            } 
            
            ketlain3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            
            String kerja = tbObat.getValueAt(tbObat.getSelectedRow(), 16).toString();
            if (kerja.contains("Jatuh dari ketinggian")) {
                jatuhketinggian.setSelected(true);
                jatuhketinggian.setEnabled(true);
            } if (kerja.contains("Kejatuhan")) {
                kejatuhan.setSelected(true);
                kejatuhan.setEnabled(true);
            } if (kerja.contains("Kena Mesin")) {
                kenamesin.setSelected(true);
                kenamesin.setEnabled(true);
            } 
            
            ketjatuh.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            ketkecelakaanolahraga.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            
            String rumahtangga = tbObat.getValueAt(tbObat.getSelectedRow(), 19).toString();
            if (rumahtangga.contains("Benda Tajam")) {
                bendatajam.setSelected(true);
                bendatajam.setEnabled(true);
            } if (rumahtangga.contains("Terpeleset")) {
                terpeleset.setSelected(true);
                terpeleset.setEnabled(true);
            } if (rumahtangga.contains("Jatuh diri")) {
                jatuhdiri.setSelected(true);
                jatuhdiri.setEnabled(true);
            } if (rumahtangga.contains("Lain")) {
                lain4.setSelected(true);
                lain4.setEnabled(true);
                ketlain4.setEnabled(true);
            } 
            
            ketbendatajam.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            ketlain4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            
            String lingkungan = tbObat.getValueAt(tbObat.getSelectedRow(), 22).toString();
            if (lingkungan.contains("Aniaya")) {
                aniaya.setSelected(true);
                aniaya.setEnabled(true);
            } if (lingkungan.contains("Kerusuhan")) {
                kerusuhan.setSelected(true);
                kerusuhan.setEnabled(true);
            } if (lingkungan.contains("Bencana alam")) {
                bencanaalam.setSelected(true);
                bencanaalam.setEnabled(true);
            } if (lingkungan.contains("Lain")) {
                lain5.setSelected(true);
                lain5.setEnabled(true);
                ketlain5.setEnabled(true);
            }
            
            ketbencana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            ketlain5.setText(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            
            lokasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            rt.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            rw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            desa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            kec.setText(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            kota.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            
            String lokasi = tbObat.getValueAt(tbObat.getSelectedRow(), 31).toString();
            if (lokasi.contains("Jalan")) {
                jalan.setSelected(true);
                jalan.setEnabled(true);
            } if (lokasi.contains("Sungai Jurang")) {
                jurang.setSelected(true);
                jurang.setEnabled(true);
            } if (lokasi.contains("Sawah/Ladang")) {
                sawah.setSelected(true);
                sawah.setEnabled(true);
            } if (lokasi.contains("Rumah")) {
                rumah.setSelected(true);
                rumah.setEnabled(true);
            } if (lokasi.contains("Lain")) {
                lain6.setSelected(true);
                lain6.setEnabled(true);
                ketlain6.setEnabled(true);
            }
            
            ketlain6.setText(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            Valid.SetTgl2(TglPerkara,tbObat.getValueAt(tbObat.getSelectedRow(),33).toString());
            
            String aktivitas = tbObat.getValueAt(tbObat.getSelectedRow(), 34).toString();
            if (aktivitas.contains("Olahraga")) {
                olahraga.setSelected(true);
                olahraga.setEnabled(true);
            } if (aktivitas.contains("Bekerja")) {
                bekerja.setSelected(true);
                bekerja.setEnabled(true);
            } if (aktivitas.contains("Hobby")) {
                hobby.setSelected(true);
                hobby.setEnabled(true);
                kethobby.setEnabled(true);
            } if (aktivitas.contains("Lain")) {
                lain7.setSelected(true);
                lain7.setEnabled(true);
                ketlain7.setEnabled(true);
            } 
            
            kethobby.setText(tbObat.getValueAt(tbObat.getSelectedRow(),35).toString());
            ketlain7.setText(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString());
            Ket.setText(tbObat.getValueAt(tbObat.getSelectedRow(),37).toString()); 
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien, if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Jk.setText(rs.getString("jk"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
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
        DTPCari2.setDate(tgl2);    
        isRawat(); 
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getpanss_ec());
        BtnHapus.setEnabled(akses.getpanss_ec());
        BtnEdit.setEnabled(akses.getpanss_ec());
        BtnEdit.setEnabled(akses.getpanss_ec());
        if(akses.getjml2()>=1){
            KdDokter.setEditable(false);
            BtnDokter.setEnabled(false);
            KdDokter.setText(akses.getkode());
            NmDokter.setText(dokter.tampil3(KdDokter.getText()));
            if(NmDokter.getText().equals("")){
                KdDokter.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan Dokter...!!");
            }
        }            
    }
    
    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from penilaian_pasien_trauma where no_rawat=? and tanggal=?",2,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {
        String sebab = "";
        String tidakditemukan1 = "";
        String tidakditemukan2 = "";
        String tidakditemukan3 = "";
        String tidakditemukan4 = "";
        String kerja = "";
        String rumahtangga = "";
        String lingkungan = "";
        String lok = "";
        String aktivitas = "";
        
        if (a1.isSelected()){
            sebab = "Kecelakaan Lalu Lintas";
        } if (a2.isSelected()){
            sebab = "Kecelakaan Kerja/Industri";
        } if (a3.isSelected()){
            sebab = "Kecelakaan Olahraga";
        } if (a4.isSelected()){
            sebab = "Kecelakaan Rumah Tangga";
        } if (a5.isSelected()){
            sebab = "Kecelakaan Lingkungan";
        } 
        
        if (pengemudi.isSelected()){
            tidakditemukan1 = "Pengemudi";
        } if (penumpang.isSelected()){
            tidakditemukan1 = "Penumpang";
        } if (pejalan.isSelected()){
            tidakditemukan1 = "Pejalan kaki ditabrak";
        } 
        
        if (sepeda1.isSelected()){
            tidakditemukan2 = "Sepeda/Becak";
        } if (motor1.isSelected()){
            tidakditemukan2 = "Sepeda motor";
        } if (mobil1.isSelected()){
            tidakditemukan2 = "Mobil";
        } if (bus1.isSelected()){
            tidakditemukan2 = "Bus";
        } if (truk1.isSelected()){
            tidakditemukan2 = "Truk";
        } if (kereta1.isSelected()){
            tidakditemukan2 = "Kereta Api";
        } if (lain1.isSelected()){
            tidakditemukan2 = "Lain";
        } 
        
        if (tabrakan.isSelected()){
            tidakditemukan3 = "Tabrakan";
        } if (selip.isSelected()){
            tidakditemukan3 = "Selip";
        } if (benda.isSelected()){
            tidakditemukan3 = "Benda Tak Bergerak";
        } if (lubang.isSelected()){
            tidakditemukan3 = "Lubang";
        } if (lain2.isSelected()){
            tidakditemukan3 = "Lain";
        }
        
        if (pejalan2.isSelected()){
            tidakditemukan4 = "Pejalan kaki";
        } if (sepeda2.isSelected()){
            tidakditemukan4 = "Sepeda/Becak";
        } if (motor2.isSelected()){
            tidakditemukan4 = "Sepeda motor";
        } if (mobil2.isSelected()){
            tidakditemukan4 = "Mobil";
        } if (bus2.isSelected()){
            tidakditemukan4 = "Bus";
        } if (truk2.isSelected()){
            tidakditemukan4 = "Truk";
        } if (kereta2.isSelected()){
            tidakditemukan4 = "Kereta Api";
        } if (lain3.isSelected()){
            tidakditemukan4 = "Lain";
        } 
        
        if (jatuhketinggian.isSelected()){
            kerja = "Jatuh dari ketinggian";
        } if (kejatuhan.isSelected()){
            kerja = "Kejatuhan";
        } if (kenamesin.isSelected()){
            kerja = "Kena Mesin";
        } 
        
        if (bendatajam.isSelected()){
            rumahtangga = "Benda Tajam";
        } if (terpeleset.isSelected()){
            rumahtangga = "Terpeleset";
        } if (jatuhdiri.isSelected()){
            rumahtangga = "Jatuh diri";
        } if (lain4.isSelected()){
            rumahtangga = "Lain";
        } 
        
        if (aniaya.isSelected()){
            lingkungan = "Aniaya";
        } if (kerusuhan.isSelected()){
            lingkungan = "Kerusuhan";
        } if (bencanaalam.isSelected()){
            lingkungan = "Bencana alam";
        } if (lain5.isSelected()){
            lingkungan = "Lain";
        } 
        
        if (jalan.isSelected()){
            lok = "Jalan";
        } if (jurang.isSelected()){
            lok = "Sungai Jurang";
        } if (sawah.isSelected()){
            lok = "Sawah/Ladang";
        } if (rumah.isSelected()){
            lok = "Rumah";
        } if (lain6.isSelected()){
            lok = "Lain";
        } 
        
        if (olahraga.isSelected()){
            aktivitas = "Olahraga";
        } if (bekerja.isSelected()){
            aktivitas = "Bekerja";
        } if (hobby.isSelected()){
            aktivitas = "Hobby";
        } if (lain7.isSelected()){
            aktivitas = "Lain";
        } 
        
        if(Sequel.mengedittf("penilaian_pasien_trauma","no_rawat=? and tanggal=?","no_rawat=?,tanggal=?,kd_dokter=?,sebab=?,tidakditemukan1=?,tidakditemukan2=?,"
                + "ketlain1=?,tidakditemukan3=?,ketlain2=?,tidakditemukan4=?,ketlain3=?,kerja=?,ketjatuh=?,ketolahraga=?,rumahtangga=?,"
                + "ketbendatajam=?,ketlain4=?,lingkungan=?,ketbencana=?,ketlain5=?,lokasi_jl=?,lokasi_rt=?,lokasi_rw=?,lokasi_desa=?,"
                + "lokasi_kec=?,lokasi_kota=?,lokasi_kejadian=?,ketlain6=?,tanggalkejadian=?,aktivitas=?,kethobby=?,ketlain7=?,ket=?",35,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdDokter.getText(),
                sebab, tidakditemukan1, tidakditemukan2,ketlain1.getText(),tidakditemukan3,ketlain2.getText(),tidakditemukan4,ketlain3.getText(),
                kerja,ketjatuh.getText(),
                ketkecelakaanolahraga.getText(),
                rumahtangga,ketbendatajam.getText(),ketlain4.getText(),
                lingkungan,ketbencana.getText(),ketlain5.getText(),
                lokasi.getText(), rt.getText(), rw.getText(), desa.getText(), kec.getText(), kota.getText(),lok,ketlain6.getText(),Valid.SetTgl(TglPerkara.getSelectedItem()+"")+" "+TglPerkara.getSelectedItem().toString().substring(11,19),
                aktivitas, kethobby.getText(), ketlain7.getText(),
                Ket.getText(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),
                tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()
            })==true){
               tampil();
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }
}
