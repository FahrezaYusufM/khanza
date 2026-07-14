/*
 * Kontribusi dari MDSI AMINO HOSPITAL
 */


package rekammedis;

import com.lowagie.text.pdf.PdfName;
import fungsi.WarnaTable;
import fungsi.WarnaTable5;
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
import org.xhtmlrenderer.css.parser.Token;


/**
 *
 * @author perpustakaan
 */
public final class RMLaporanPascaPersalinan extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeAPGAR;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
     private int i=0,pilihan=0; 
//    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private StringBuilder htmlContent;
    private String finger="",namabidan="",kddpjp="",namadpjp="";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMLaporanPascaPersalinan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        BtnPrint.setVisible(false);
        jLabel79.setVisible(false);
        sebab.setVisible(false);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","J.K.","Tgl.Lahir","Tanggal Laporan","Keadaan Umum Ibu","Nadi","Tekanan Darah","Suhu",
            "Hb","Uterus","Perdarahan Kala III","Perdarahan Kala IV","Bentuk/ukuran Plasenta","Tali pusat","Kulit Ketuban","JK Bayi","Kondisi Lahir Bayi",
            "Sebab Kematian","BB Bayi","PB Bayi","LD Bayi","LK Bayi","Kelainan konginental","Lahir hidup kemudian meninggal","F1","U1","T1","R1","W1","N1",
            "F5","U5","T5","R5","W5","N5","F10","U10","T10","R10","W10","N10","O2 dimuka mulut","sampai dengan","Pompa udara","sampai dengan",
            "intratrakheal","sampai dengan","Tgl. KK pecah","Tgl Lahir","Macam persalinan","Indikasi","Lama persalinan","Catatan Lain","NIP Bidan"
         
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 56; i++) {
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
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(170);
            }else if(i==10){
                column.setPreferredWidth(80);
            }else if(i==11){
                column.setPreferredWidth(170);
            }else if(i==12){
                column.setPreferredWidth(150);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(40);
            }else if(i==15){
                column.setPreferredWidth(40);
            }else if(i==16){
                column.setPreferredWidth(40);
            }else if(i==17){
                column.setPreferredWidth(40);
            }else if(i==18){
                column.setPreferredWidth(40);
            }else if(i==19){
                column.setPreferredWidth(40);
            }else if(i==20){
                column.setPreferredWidth(40);
            }else if(i==21){
                column.setPreferredWidth(40);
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
                column.setPreferredWidth(100);
            }else if(i==31){
                column.setPreferredWidth(55);
            }else if(i==32){
                column.setPreferredWidth(97);
            }else if(i==33){
                column.setPreferredWidth(90);
            }else if(i==34){
                column.setPreferredWidth(50);
            }else if(i==35){
                column.setPreferredWidth(90);
            }else if(i==36){
                column.setPreferredWidth(150);
            }else if(i==37){
                column.setPreferredWidth(150);
            }else if(i==38){
                column.setPreferredWidth(150);
            }else if(i==39){
                column.setPreferredWidth(150);
            }else if(i==40){
                column.setPreferredWidth(120);
            }else if(i==41){
                column.setPreferredWidth(70);
            }else if(i==42){
                column.setPreferredWidth(95);
            }else if(i==43){
                column.setPreferredWidth(140);
            }else if(i==44){
                column.setPreferredWidth(140);
            }else if(i==45){
                column.setPreferredWidth(140);
            }else if(i==46){
                column.setPreferredWidth(140);
            }else if(i==47){
                column.setPreferredWidth(140);
            }else if(i==48){
                column.setPreferredWidth(140);
            }else if(i==49){
                column.setPreferredWidth(140);
            }else if(i==50){
                column.setPreferredWidth(140);
            }else if(i==51){
                column.setPreferredWidth(140);
            }else if(i==52){
                column.setPreferredWidth(140);
            }else{
                column.setPreferredWidth(140);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
         tabModeAPGAR=new DefaultTableModel(null,new Object[]{
                "Tanda","0","1","2","N 1'","N 5'","N 10'"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                    boolean a = false;
                    if ((colIndex==4)||(colIndex==5)||(colIndex==6)) {
                        a=true;
                    }
                    return a;
             }
             Class[] types = new Class[] {
                java.lang.String.class,java.lang.String.class,java.lang.String.class,java.lang.String.class,
                java.lang.String.class,java.lang.String.class,java.lang.String.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }  
        };
        tbAPGAR.setModel(tabModeAPGAR);
        tbAPGAR.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (int i = 0; i < 7; i++) {
            TableColumn column = tbAPGAR.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(55);
            }else if(i==1){
                column.setPreferredWidth(61);
            }else if(i==2){
                column.setPreferredWidth(120);
            }else if(i==3){
                column.setPreferredWidth(63);
            }else if(i==4){
                column.setPreferredWidth(28);
            }else if(i==5){
                column.setPreferredWidth(28);
            }else if(i==6){
                column.setPreferredWidth(33);              
            }
        }
        
        tbAPGAR.setRowHeight(34);
        tbAPGAR.setDefaultRenderer(Object.class, new WarnaTable5());
        tabModeAPGAR.addRow(new Object[]{"Frekuensi Jantung","Tidak Ada","< 100","> 100","","",""});
        tabModeAPGAR.addRow(new Object[]{"Usaha Nafas","Tidak Ada","Lambat Tak Teratur","Menangis Kuat","","",""});
        tabModeAPGAR.addRow(new Object[]{"Tanus Otot","Lumpuh","Ext. Fleksi Sedikit","Gerakan Aktif","","",""});
        tabModeAPGAR.addRow(new Object[]{"Refleks","Tidak Ada Respon","Pergerakan Sedikit","Menangis","","",""});
        tabModeAPGAR.addRow(new Object[]{"Warna","Biru Pucat","Tubuh Kemerahan, Tangan & Kaki Biru","Kemerahan","","",""});
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        KeadaanUmumIbu.setDocument(new batasInput((byte)5).getKata(KeadaanUmumIbu));
        ketuban.setDocument(new batasInput((byte)100).getKata(ketuban));
        kala3.setDocument(new batasInput((byte)100).getKata(kala3));
        hr.setDocument(new batasInput((byte)100).getKata(hr));
        suhu.setDocument(new batasInput((byte)100).getKata(suhu));
        hb.setDocument(new batasInput((byte)100).getKata(hb));
  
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
        
//        dokter.addWindowListener(new WindowListener() {
//            @Override
//            public void windowOpened(WindowEvent e) {}
//            @Override
//            public void windowClosing(WindowEvent e) {}
//            @Override
//            public void windowClosed(WindowEvent e) {
//                if(dokter.getTable().getSelectedRow()!= -1){      
//                    if(pilihan==1){
//                        KodeDokterOperator.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
//                        KeadaanUmumIbu.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
//                       BtnDokterOperator.requestFocus();
//                    }else if(pilihan==2){
//                        KodeDokterAnestesi.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
//                        NmDokterAnestesi.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
//                       BtnDokterAnestesi.requestFocus();
//                    }   
//                }  
//                    
//            }
//            @Override
//            public void windowIconified(WindowEvent e) {}
//            @Override
//            public void windowDeiconified(WindowEvent e) {}
//            @Override
//            public void windowActivated(WindowEvent e) {}
//            @Override
//            public void windowDeactivated(WindowEvent e) {}
//        });
        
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
        internalFrame1 = new widget.InternalFrame();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnEdit = new widget.Button();
        BtnHapus = new widget.Button();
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
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        Jk = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel11 = new widget.Label();
        jSeparator1 = new javax.swing.JSeparator();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel15 = new widget.Label();
        KeadaanUmumIbu = new widget.TextBox();
        ketuban = new widget.TextBox();
        jLabel33 = new widget.Label();
        kala3 = new widget.TextBox();
        jLabel34 = new widget.Label();
        hr = new widget.TextBox();
        jLabel37 = new widget.Label();
        suhu = new widget.TextBox();
        jLabel38 = new widget.Label();
        hb = new widget.TextBox();
        jLabel110 = new widget.Label();
        jLabel40 = new widget.Label();
        jLabel112 = new widget.Label();
        jSeparator13 = new javax.swing.JSeparator();
        jSeparator14 = new javax.swing.JSeparator();
        jLabel32 = new widget.Label();
        jLabel42 = new widget.Label();
        jLabel48 = new widget.Label();
        jLabel69 = new widget.Label();
        jLabel70 = new widget.Label();
        cmbKondisi = new widget.ComboBox();
        jLabel129 = new widget.Label();
        jLabel35 = new widget.Label();
        jLabel74 = new widget.Label();
        td = new widget.TextBox();
        jLabel75 = new widget.Label();
        jLabel76 = new widget.Label();
        kala4 = new widget.TextBox();
        jLabel77 = new widget.Label();
        jLabel78 = new widget.Label();
        jLabel79 = new widget.Label();
        jLabel80 = new widget.Label();
        jLabel81 = new widget.Label();
        uterus = new widget.TextBox();
        bentuk = new widget.TextBox();
        pusar = new widget.TextBox();
        cmbJK = new widget.ComboBox();
        jLabel36 = new widget.Label();
        menitHidup = new widget.TextBox();
        jLabel82 = new widget.Label();
        jLabel39 = new widget.Label();
        pb = new widget.TextBox();
        jLabel83 = new widget.Label();
        jLabel41 = new widget.Label();
        ld = new widget.TextBox();
        jLabel84 = new widget.Label();
        jLabel68 = new widget.Label();
        lk = new widget.TextBox();
        jLabel85 = new widget.Label();
        jLabel16 = new widget.Label();
        sebab = new widget.TextBox();
        jLabel86 = new widget.Label();
        jLabel87 = new widget.Label();
        bb = new widget.TextBox();
        jLabel88 = new widget.Label();
        jLabel89 = new widget.Label();
        lamaPersalinan = new widget.TextBox();
        Scroll2 = new widget.ScrollPane();
        tbAPGAR = new widget.Table();
        label13 = new widget.Label();
        label71 = new widget.Label();
        N10 = new widget.TextBox2();
        N5 = new widget.TextBox2();
        N1 = new widget.TextBox2();
        jLabel90 = new widget.Label();
        jLabel91 = new widget.Label();
        o21 = new widget.TextBox();
        jLabel92 = new widget.Label();
        o2 = new widget.TextBox();
        jLabel93 = new widget.Label();
        jLabel94 = new widget.Label();
        pompaUdara = new widget.TextBox();
        jLabel95 = new widget.Label();
        pompaUdara1 = new widget.TextBox();
        jLabel96 = new widget.Label();
        jLabel97 = new widget.Label();
        intubasi = new widget.TextBox();
        jLabel98 = new widget.Label();
        intubasi1 = new widget.TextBox();
        jLabel99 = new widget.Label();
        jLabel100 = new widget.Label();
        jLabel101 = new widget.Label();
        jLabel102 = new widget.Label();
        jLabel103 = new widget.Label();
        jLabel104 = new widget.Label();
        TglByLahir = new widget.Tanggal();
        jLabel105 = new widget.Label();
        TglKKpecah = new widget.Tanggal();
        kelainan = new widget.TextBox();
        MacamPersalinan = new widget.TextBox();
        Indikasi = new widget.TextBox();
        label68 = new widget.Label();
        scrollPane4 = new widget.ScrollPane();
        LainLain = new widget.TextArea();
        jLabel106 = new widget.Label();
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
        MnPenilaianMedis.setText("Laporan Penilaian Pasca Persalinan");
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Laporan Pasca Persalinan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(750, 1100));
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

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(400, 40, 60, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(470, 40, 80, 23);

        Jk.setEditable(false);
        Jk.setHighlighter(null);
        Jk.setName("Jk"); // NOI18N
        FormInput.add(Jk);
        Jk.setBounds(74, 40, 80, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        jLabel11.setText("J.K. :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 40, 70, 23);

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
        label11.setBounds(180, 40, 52, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-03-2025 10:30:22" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.setOpaque(false);
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(240, 40, 130, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 70, 750, 1);

        jLabel15.setText("Keadaan umum :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(0, 100, 130, 23);

        KeadaanUmumIbu.setFocusTraversalPolicyProvider(true);
        KeadaanUmumIbu.setName("KeadaanUmumIbu"); // NOI18N
        KeadaanUmumIbu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeadaanUmumIbuKeyPressed(evt);
            }
        });
        FormInput.add(KeadaanUmumIbu);
        KeadaanUmumIbu.setBounds(140, 100, 260, 23);

        ketuban.setFocusTraversalPolicyProvider(true);
        ketuban.setName("ketuban"); // NOI18N
        ketuban.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ketubanKeyPressed(evt);
            }
        });
        FormInput.add(ketuban);
        ketuban.setBounds(240, 280, 260, 23);

        jLabel33.setText("TD :");
        jLabel33.setName("jLabel33"); // NOI18N
        FormInput.add(jLabel33);
        jLabel33.setBounds(240, 130, 30, 23);

        kala3.setFocusTraversalPolicyProvider(true);
        kala3.setName("kala3"); // NOI18N
        kala3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kala3KeyPressed(evt);
            }
        });
        FormInput.add(kala3);
        kala3.setBounds(210, 190, 50, 23);

        jLabel34.setText("Nadi :");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(100, 130, 30, 23);

        hr.setFocusTraversalPolicyProvider(true);
        hr.setName("hr"); // NOI18N
        hr.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                hrKeyPressed(evt);
            }
        });
        FormInput.add(hr);
        hr.setBounds(140, 130, 50, 23);

        jLabel37.setText("Hb :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(510, 130, 40, 23);

        suhu.setFocusTraversalPolicyProvider(true);
        suhu.setName("suhu"); // NOI18N
        suhu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                suhuKeyPressed(evt);
            }
        });
        FormInput.add(suhu);
        suhu.setBounds(430, 130, 50, 23);

        jLabel38.setText("Suhu :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(390, 130, 40, 23);

        hb.setFocusTraversalPolicyProvider(true);
        hb.setName("hb"); // NOI18N
        hb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hbActionPerformed(evt);
            }
        });
        hb.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                hbKeyPressed(evt);
            }
        });
        FormInput.add(hb);
        hb.setBounds(550, 130, 50, 23);

        jLabel110.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel110.setText("Anak");
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(10, 330, 130, 23);

        jLabel40.setText("Kondisi lahir");
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(230, 360, 60, 23);

        jLabel112.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel112.setText("Keadaan Ibu pasca persalinan");
        jLabel112.setName("jLabel112"); // NOI18N
        FormInput.add(jLabel112);
        jLabel112.setBounds(10, 80, 150, 23);

        jSeparator13.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator13.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator13.setName("jSeparator13"); // NOI18N
        FormInput.add(jSeparator13);
        jSeparator13.setBounds(0, 320, 750, 1);

        jSeparator14.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator14.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator14.setName("jSeparator14"); // NOI18N
        FormInput.add(jSeparator14);
        jSeparator14.setBounds(0, 320, 750, 1);

        jLabel32.setText("Kala III :");
        jLabel32.setName("jLabel32"); // NOI18N
        FormInput.add(jLabel32);
        jLabel32.setBounds(140, 190, 70, 23);

        jLabel42.setText("CC");
        jLabel42.setName("jLabel42"); // NOI18N
        FormInput.add(jLabel42);
        jLabel42.setBounds(260, 190, 20, 23);

        jLabel48.setText("x/menit");
        jLabel48.setName("jLabel48"); // NOI18N
        FormInput.add(jLabel48);
        jLabel48.setBounds(190, 130, 40, 23);

        jLabel69.setText("gr%");
        jLabel69.setName("jLabel69"); // NOI18N
        FormInput.add(jLabel69);
        jLabel69.setBounds(610, 130, 21, 23);

        jLabel70.setText("C");
        jLabel70.setName("jLabel70"); // NOI18N
        FormInput.add(jLabel70);
        jLabel70.setBounds(480, 130, 10, 23);

        cmbKondisi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Hidup", "Mati" }));
        cmbKondisi.setName("cmbKondisi"); // NOI18N
        cmbKondisi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbKondisiItemStateChanged(evt);
            }
        });
        FormInput.add(cmbKondisi);
        cmbKondisi.setBounds(300, 360, 100, 23);

        jLabel129.setText("Jenis Kelamin:");
        jLabel129.setName("jLabel129"); // NOI18N
        FormInput.add(jLabel129);
        jLabel129.setBounds(0, 360, 100, 23);

        jLabel35.setText("Uterus :");
        jLabel35.setName("jLabel35"); // NOI18N
        FormInput.add(jLabel35);
        jLabel35.setBounds(10, 160, 120, 23);

        jLabel74.setText("Kulit ketuban :");
        jLabel74.setName("jLabel74"); // NOI18N
        FormInput.add(jLabel74);
        jLabel74.setBounds(140, 280, 90, 23);

        td.setFocusTraversalPolicyProvider(true);
        td.setName("td"); // NOI18N
        td.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tdKeyPressed(evt);
            }
        });
        FormInput.add(td);
        td.setBounds(280, 130, 50, 23);

        jLabel75.setText("mmHg");
        jLabel75.setName("jLabel75"); // NOI18N
        FormInput.add(jLabel75);
        jLabel75.setBounds(330, 130, 29, 23);

        jLabel76.setText("Kala IV :");
        jLabel76.setName("jLabel76"); // NOI18N
        FormInput.add(jLabel76);
        jLabel76.setBounds(300, 190, 70, 23);

        kala4.setFocusTraversalPolicyProvider(true);
        kala4.setName("kala4"); // NOI18N
        kala4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kala4KeyPressed(evt);
            }
        });
        FormInput.add(kala4);
        kala4.setBounds(370, 190, 50, 23);

        jLabel77.setText("CC");
        jLabel77.setName("jLabel77"); // NOI18N
        FormInput.add(jLabel77);
        jLabel77.setBounds(420, 190, 20, 23);

        jLabel78.setText("Perdarahan :");
        jLabel78.setName("jLabel78"); // NOI18N
        FormInput.add(jLabel78);
        jLabel78.setBounds(10, 190, 120, 23);

        jLabel79.setText("Sebab kematian :");
        jLabel79.setToolTipText("");
        jLabel79.setName("jLabel79"); // NOI18N
        FormInput.add(jLabel79);
        jLabel79.setBounds(410, 360, 100, 23);

        jLabel80.setText("Bentuk/ukuran :");
        jLabel80.setName("jLabel80"); // NOI18N
        FormInput.add(jLabel80);
        jLabel80.setBounds(140, 220, 90, 23);

        jLabel81.setText("Tali pusar :");
        jLabel81.setName("jLabel81"); // NOI18N
        FormInput.add(jLabel81);
        jLabel81.setBounds(140, 250, 90, 23);

        uterus.setFocusTraversalPolicyProvider(true);
        uterus.setName("uterus"); // NOI18N
        uterus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                uterusKeyPressed(evt);
            }
        });
        FormInput.add(uterus);
        uterus.setBounds(140, 160, 260, 23);

        bentuk.setFocusTraversalPolicyProvider(true);
        bentuk.setName("bentuk"); // NOI18N
        bentuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                bentukKeyPressed(evt);
            }
        });
        FormInput.add(bentuk);
        bentuk.setBounds(240, 220, 260, 23);

        pusar.setFocusTraversalPolicyProvider(true);
        pusar.setName("pusar"); // NOI18N
        pusar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pusarKeyPressed(evt);
            }
        });
        FormInput.add(pusar);
        pusar.setBounds(240, 250, 260, 23);

        cmbJK.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Laki-laki", "Perempuan" }));
        cmbJK.setName("cmbJK"); // NOI18N
        cmbJK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbJKActionPerformed(evt);
            }
        });
        cmbJK.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbJKKeyPressed(evt);
            }
        });
        FormInput.add(cmbJK);
        cmbJK.setBounds(110, 360, 100, 23);

        jLabel36.setText("BB: ");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(0, 390, 100, 23);

        menitHidup.setFocusTraversalPolicyProvider(true);
        menitHidup.setName("menitHidup"); // NOI18N
        menitHidup.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                menitHidupKeyPressed(evt);
            }
        });
        FormInput.add(menitHidup);
        menitHidup.setBounds(210, 470, 50, 23);

        jLabel82.setText("menit post parfum");
        jLabel82.setName("jLabel82"); // NOI18N
        FormInput.add(jLabel82);
        jLabel82.setBounds(260, 470, 90, 23);

        jLabel39.setText("PB :");
        jLabel39.setName("jLabel39"); // NOI18N
        FormInput.add(jLabel39);
        jLabel39.setBounds(170, 390, 40, 23);

        pb.setFocusTraversalPolicyProvider(true);
        pb.setName("pb"); // NOI18N
        pb.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pbKeyPressed(evt);
            }
        });
        FormInput.add(pb);
        pb.setBounds(210, 390, 50, 23);

        jLabel83.setText("cm");
        jLabel83.setName("jLabel83"); // NOI18N
        FormInput.add(jLabel83);
        jLabel83.setBounds(260, 390, 20, 23);

        jLabel41.setText("LD :");
        jLabel41.setName("jLabel41"); // NOI18N
        FormInput.add(jLabel41);
        jLabel41.setBounds(280, 390, 40, 23);

        ld.setFocusTraversalPolicyProvider(true);
        ld.setName("ld"); // NOI18N
        ld.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ldKeyPressed(evt);
            }
        });
        FormInput.add(ld);
        ld.setBounds(320, 390, 50, 23);

        jLabel84.setText("cm");
        jLabel84.setName("jLabel84"); // NOI18N
        FormInput.add(jLabel84);
        jLabel84.setBounds(370, 390, 20, 23);

        jLabel68.setText("LK :");
        jLabel68.setName("jLabel68"); // NOI18N
        FormInput.add(jLabel68);
        jLabel68.setBounds(400, 390, 40, 23);

        lk.setFocusTraversalPolicyProvider(true);
        lk.setName("lk"); // NOI18N
        lk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                lkKeyPressed(evt);
            }
        });
        FormInput.add(lk);
        lk.setBounds(440, 390, 50, 23);

        jLabel85.setText("cm");
        jLabel85.setName("jLabel85"); // NOI18N
        FormInput.add(jLabel85);
        jLabel85.setBounds(490, 390, 20, 23);

        jLabel16.setText("Kelainan kongenital :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 420, 130, 23);

        sebab.setFocusTraversalPolicyProvider(true);
        sebab.setName("sebab"); // NOI18N
        sebab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                sebabKeyPressed(evt);
            }
        });
        FormInput.add(sebab);
        sebab.setBounds(510, 360, 170, 23);

        jLabel86.setText("Plasenta");
        jLabel86.setToolTipText("");
        jLabel86.setName("jLabel86"); // NOI18N
        FormInput.add(jLabel86);
        jLabel86.setBounds(10, 220, 120, 23);

        jLabel87.setText("Untuk bayi yang keadaanya jelek");
        jLabel87.setToolTipText("");
        jLabel87.setName("jLabel87"); // NOI18N
        FormInput.add(jLabel87);
        jLabel87.setBounds(10, 450, 190, 23);

        bb.setFocusTraversalPolicyProvider(true);
        bb.setName("bb"); // NOI18N
        bb.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                bbKeyPressed(evt);
            }
        });
        FormInput.add(bb);
        bb.setBounds(100, 390, 50, 23);

        jLabel88.setText("gr");
        jLabel88.setName("jLabel88"); // NOI18N
        FormInput.add(jLabel88);
        jLabel88.setBounds(150, 390, 20, 23);

        jLabel89.setText("Ikhtisar persalinan");
        jLabel89.setToolTipText("");
        jLabel89.setName("jLabel89"); // NOI18N
        FormInput.add(jLabel89);
        jLabel89.setBounds(40, 860, 90, 23);

        lamaPersalinan.setFocusTraversalPolicyProvider(true);
        lamaPersalinan.setName("lamaPersalinan"); // NOI18N
        lamaPersalinan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                lamaPersalinanKeyPressed(evt);
            }
        });
        FormInput.add(lamaPersalinan);
        lamaPersalinan.setBounds(210, 970, 50, 23);

        Scroll2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(150, 150, 150)));
        Scroll2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        Scroll2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        Scroll2.setName("Scroll2"); // NOI18N

        tbAPGAR.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbAPGAR.setAutoscrolls(false);
        tbAPGAR.setGridColor(new java.awt.Color(150, 150, 150));
        tbAPGAR.setName("tbAPGAR"); // NOI18N
        tbAPGAR.setRowHeight(150);
        tbAPGAR.getTableHeader().setResizingAllowed(false);
        tbAPGAR.getTableHeader().setReorderingAllowed(false);
        tbAPGAR.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                tbAPGARPropertyChange(evt);
            }
        });
        Scroll2.setViewportView(tbAPGAR);

        FormInput.add(Scroll2);
        Scroll2.setBounds(40, 520, 389, 187);

        label13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label13.setText("Nilai APGAR :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(65, 23));
        FormInput.add(label13);
        label13.setBounds(40, 500, 120, 23);

        label71.setText("Jumlah Nilai :");
        label71.setName("label71"); // NOI18N
        label71.setPreferredSize(new java.awt.Dimension(65, 23));
        FormInput.add(label71);
        label71.setBounds(220, 710, 100, 27);

        N10.setEditable(false);
        N10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(150, 150, 150)));
        N10.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        N10.setName("N10"); // NOI18N
        FormInput.add(N10);
        N10.setBounds(395, 706, 34, 27);

        N5.setEditable(false);
        N5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(150, 150, 150)));
        N5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        N5.setName("N5"); // NOI18N
        FormInput.add(N5);
        N5.setBounds(367, 706, 29, 27);

        N1.setEditable(false);
        N1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(150, 150, 150)));
        N1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        N1.setName("N1"); // NOI18N
        FormInput.add(N1);
        N1.setBounds(339, 706, 29, 27);

        jLabel90.setText("Lahir hidup kemudian meninggal :");
        jLabel90.setToolTipText("");
        jLabel90.setName("jLabel90"); // NOI18N
        FormInput.add(jLabel90);
        jLabel90.setBounds(10, 470, 190, 23);

        jLabel91.setText("O2 dimuka mulut :");
        jLabel91.setToolTipText("");
        jLabel91.setName("jLabel91"); // NOI18N
        FormInput.add(jLabel91);
        jLabel91.setBounds(10, 770, 190, 23);

        o21.setFocusTraversalPolicyProvider(true);
        o21.setName("o21"); // NOI18N
        o21.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                o21KeyPressed(evt);
            }
        });
        FormInput.add(o21);
        o21.setBounds(320, 770, 50, 23);

        jLabel92.setText("menit sesudah lahir");
        jLabel92.setName("jLabel92"); // NOI18N
        FormInput.add(jLabel92);
        jLabel92.setBounds(370, 770, 100, 23);

        o2.setFocusTraversalPolicyProvider(true);
        o2.setName("o2"); // NOI18N
        o2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                o2KeyPressed(evt);
            }
        });
        FormInput.add(o2);
        o2.setBounds(210, 770, 50, 23);

        jLabel93.setText("menit s/d");
        jLabel93.setName("jLabel93"); // NOI18N
        FormInput.add(jLabel93);
        jLabel93.setBounds(260, 770, 50, 23);

        jLabel94.setText("Pompa udara berulang :");
        jLabel94.setToolTipText("");
        jLabel94.setName("jLabel94"); // NOI18N
        FormInput.add(jLabel94);
        jLabel94.setBounds(10, 800, 190, 23);

        pompaUdara.setFocusTraversalPolicyProvider(true);
        pompaUdara.setName("pompaUdara"); // NOI18N
        pompaUdara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pompaUdaraKeyPressed(evt);
            }
        });
        FormInput.add(pompaUdara);
        pompaUdara.setBounds(210, 800, 50, 23);

        jLabel95.setText("menit s/d");
        jLabel95.setName("jLabel95"); // NOI18N
        FormInput.add(jLabel95);
        jLabel95.setBounds(260, 800, 50, 23);

        pompaUdara1.setFocusTraversalPolicyProvider(true);
        pompaUdara1.setName("pompaUdara1"); // NOI18N
        pompaUdara1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pompaUdara1KeyPressed(evt);
            }
        });
        FormInput.add(pompaUdara1);
        pompaUdara1.setBounds(320, 800, 50, 23);

        jLabel96.setText("menit sesudah lahir");
        jLabel96.setName("jLabel96"); // NOI18N
        FormInput.add(jLabel96);
        jLabel96.setBounds(370, 800, 100, 23);

        jLabel97.setText("Intratrakheal intubasi :");
        jLabel97.setToolTipText("");
        jLabel97.setName("jLabel97"); // NOI18N
        FormInput.add(jLabel97);
        jLabel97.setBounds(10, 830, 190, 23);

        intubasi.setFocusTraversalPolicyProvider(true);
        intubasi.setName("intubasi"); // NOI18N
        intubasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                intubasiKeyPressed(evt);
            }
        });
        FormInput.add(intubasi);
        intubasi.setBounds(210, 830, 50, 23);

        jLabel98.setText("jam");
        jLabel98.setName("jLabel98"); // NOI18N
        FormInput.add(jLabel98);
        jLabel98.setBounds(260, 970, 20, 23);

        intubasi1.setFocusTraversalPolicyProvider(true);
        intubasi1.setName("intubasi1"); // NOI18N
        intubasi1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                intubasi1KeyPressed(evt);
            }
        });
        FormInput.add(intubasi1);
        intubasi1.setBounds(320, 830, 50, 23);

        jLabel99.setText("menit sesudah lahir");
        jLabel99.setName("jLabel99"); // NOI18N
        FormInput.add(jLabel99);
        jLabel99.setBounds(370, 830, 100, 23);

        jLabel100.setText("Resisutasi :");
        jLabel100.setToolTipText("");
        jLabel100.setName("jLabel100"); // NOI18N
        FormInput.add(jLabel100);
        jLabel100.setBounds(10, 750, 90, 23);

        jLabel101.setText("Lahir tanggal :");
        jLabel101.setToolTipText("");
        jLabel101.setName("jLabel101"); // NOI18N
        FormInput.add(jLabel101);
        jLabel101.setBounds(350, 880, 80, 23);

        jLabel102.setText("Macam persalinan :");
        jLabel102.setToolTipText("");
        jLabel102.setName("jLabel102"); // NOI18N
        FormInput.add(jLabel102);
        jLabel102.setBounds(10, 910, 190, 23);

        jLabel103.setText("Lama persalinan :");
        jLabel103.setToolTipText("");
        jLabel103.setName("jLabel103"); // NOI18N
        FormInput.add(jLabel103);
        jLabel103.setBounds(10, 970, 190, 23);

        jLabel104.setText("Indikasi :");
        jLabel104.setToolTipText("");
        jLabel104.setName("jLabel104"); // NOI18N
        FormInput.add(jLabel104);
        jLabel104.setBounds(10, 940, 190, 23);

        TglByLahir.setForeground(new java.awt.Color(50, 70, 50));
        TglByLahir.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-03-2025 10:30:23" }));
        TglByLahir.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglByLahir.setName("TglByLahir"); // NOI18N
        TglByLahir.setOpaque(false);
        TglByLahir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglByLahirKeyPressed(evt);
            }
        });
        FormInput.add(TglByLahir);
        TglByLahir.setBounds(440, 880, 130, 23);

        jLabel105.setText("KK pecah :");
        jLabel105.setToolTipText("");
        jLabel105.setName("jLabel105"); // NOI18N
        FormInput.add(jLabel105);
        jLabel105.setBounds(10, 880, 190, 23);

        TglKKpecah.setForeground(new java.awt.Color(50, 70, 50));
        TglKKpecah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-03-2025 10:30:23" }));
        TglKKpecah.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglKKpecah.setName("TglKKpecah"); // NOI18N
        TglKKpecah.setOpaque(false);
        TglKKpecah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglKKpecahKeyPressed(evt);
            }
        });
        FormInput.add(TglKKpecah);
        TglKKpecah.setBounds(210, 880, 130, 23);

        kelainan.setFocusTraversalPolicyProvider(true);
        kelainan.setName("kelainan"); // NOI18N
        kelainan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kelainanKeyPressed(evt);
            }
        });
        FormInput.add(kelainan);
        kelainan.setBounds(140, 420, 260, 23);

        MacamPersalinan.setFocusTraversalPolicyProvider(true);
        MacamPersalinan.setName("MacamPersalinan"); // NOI18N
        MacamPersalinan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MacamPersalinanKeyPressed(evt);
            }
        });
        FormInput.add(MacamPersalinan);
        MacamPersalinan.setBounds(210, 910, 260, 23);

        Indikasi.setFocusTraversalPolicyProvider(true);
        Indikasi.setName("Indikasi"); // NOI18N
        Indikasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IndikasiKeyPressed(evt);
            }
        });
        FormInput.add(Indikasi);
        Indikasi.setBounds(210, 940, 260, 23);

        label68.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label68.setText("Lain-lain:");
        label68.setName("label68"); // NOI18N
        label68.setPreferredSize(new java.awt.Dimension(65, 23));
        FormInput.add(label68);
        label68.setBounds(50, 1000, 280, 23);

        scrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane4.setName("scrollPane4"); // NOI18N

        LainLain.setColumns(20);
        LainLain.setRows(5);
        LainLain.setName("LainLain"); // NOI18N
        LainLain.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LainLainKeyPressed(evt);
            }
        });
        scrollPane4.setViewportView(LainLain);

        FormInput.add(scrollPane4);
        scrollPane4.setBounds(100, 1020, 389, 52);

        jLabel106.setText("menit s/d");
        jLabel106.setName("jLabel106"); // NOI18N
        FormInput.add(jLabel106);
        jLabel106.setBounds(260, 830, 50, 23);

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
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-03-2025" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-03-2025" }));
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
         
        }
}//GEN-LAST:event_TNoRwKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
//        }else if(NmDokterAnestesi.getText().trim().equals("")){
//            Valid.textKosong(BtnDokterAnestesi,"Dokter Anastesi");
//        }else if(diagnosa_awal.getText().trim().equals("")){
//            Valid.textKosong(diagnosa_awal,"Diagnosa");
//        }else if(ketuban.getText().trim().equals("")){
//            Valid.textKosong(ketuban,"Rencana Tindakan");
//        }
        } else {
            if(Sequel.menyimpantf("penilaian_pasca_persalinan","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",53,new String[]{
                    TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),akses.getkode(),KeadaanUmumIbu.getText(),td.getText(),hr.getText(),suhu.getText(),hb.getText(),
                    uterus.getText(),kala3.getText(),kala4.getText(),bentuk.getText(),pusar.getText(),ketuban.getText(),cmbJK.getSelectedItem().toString(),cmbKondisi.getSelectedItem().toString(),sebab.getText(),
                    bb.getText(),pb.getText(),ld.getText(),lk.getText(),kelainan.getText(),menitHidup.getText(),tbAPGAR.getValueAt(0,4).toString(),tbAPGAR.getValueAt(1,4).toString(),tbAPGAR.getValueAt(2,4).toString(),tbAPGAR.getValueAt(3,4).toString(),
                    tbAPGAR.getValueAt(4,4).toString(),N1.getText(),tbAPGAR.getValueAt(0,5).toString(),tbAPGAR.getValueAt(1,5).toString(),tbAPGAR.getValueAt(2,5).toString(),tbAPGAR.getValueAt(3,5).toString(),tbAPGAR.getValueAt(4,5).toString(),
                    N5.getText(),tbAPGAR.getValueAt(0,6).toString(),tbAPGAR.getValueAt(1,6).toString(),tbAPGAR.getValueAt(2,6).toString(),tbAPGAR.getValueAt(3,6).toString(),tbAPGAR.getValueAt(4,6).toString(),N10.getText(),
                    o2.getText(),o21.getText(),pompaUdara.getText(),pompaUdara1.getText(),intubasi.getText(),intubasi1.getText(),Valid.SetTgl(TglKKpecah.getSelectedItem()+"")+" "+TglKKpecah.getSelectedItem().toString().substring(11,19),
                    Valid.SetTgl(TglByLahir.getSelectedItem()+"")+" "+TglByLahir.getSelectedItem().toString().substring(11,19),MacamPersalinan.getText(),Indikasi.getText(),lamaPersalinan.getText(),LainLain.getText()
                })==true){
                    emptTeks();
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
//           Valid.pindah(evt,CatatanKhusus,BtnBatal);
        }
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
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),56).toString())){
                   hapus();
                } else{
                   JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh pembuat laporan..!!");
                }
            }
        }else {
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
//        }else if(NmDokterAnestesi.getText().trim().equals("")){
//            Valid.textKosong(BtnDokterAnestesi,"Dokter Anastesi");
//        }else if(diagnosa_awal.getText().trim().equals("")){
//            Valid.textKosong(diagnosa_awal,"Diagnosa");
//        }else if(ketuban.getText().trim().equals("")){
//            Valid.textKosong(ketuban,"Diagnosa Akhir");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),56).toString())){
                        ganti();
                }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh dokter yang bersangkutan..!!");
                }
                
            }else {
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
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_pre_anestesi.tanggal,"+
                        "penilaian_pre_anestesi.kd_dokter,penilaian_pre_anestesi.tanggal_operasi,penilaian_pre_anestesi.diagnosa,penilaian_pre_anestesi.rencana_tindakan,penilaian_pre_anestesi.tb,"+
                        "penilaian_pre_anestesi.bb,penilaian_pre_anestesi.td,penilaian_pre_anestesi.io2,penilaian_pre_anestesi.nadi,penilaian_pre_anestesi.pernapasan,penilaian_pre_anestesi.suhu,"+
                        "penilaian_pre_anestesi.fisik_cardiovasculer,penilaian_pre_anestesi.fisik_paru,penilaian_pre_anestesi.fisik_abdomen,penilaian_pre_anestesi.fisik_extrimitas,"+
                        "penilaian_pre_anestesi.fisik_endokrin,penilaian_pre_anestesi.fisik_ginjal,penilaian_pre_anestesi.fisik_obatobatan,penilaian_pre_anestesi.fisik_laborat,"+
                        "penilaian_pre_anestesi.fisik_penunjang,penilaian_pre_anestesi.riwayat_penyakit_alergiobat,penilaian_pre_anestesi.riwayat_penyakit_alergilainnya,"+
                        "penilaian_pre_anestesi.riwayat_penyakit_terapi,penilaian_pre_anestesi.riwayat_kebiasaan_merokok,penilaian_pre_anestesi.riwayat_kebiasaan_ket_merokok,"+
                        "penilaian_pre_anestesi.riwayat_kebiasaan_alkohol,penilaian_pre_anestesi.riwayat_kebiasaan_ket_alkohol,penilaian_pre_anestesi.riwayat_kebiasaan_obat,"+
                        "penilaian_pre_anestesi.riwayat_kebiasaan_ket_obat,penilaian_pre_anestesi.riwayat_medis_cardiovasculer,penilaian_pre_anestesi.riwayat_medis_respiratory,"+
                        "penilaian_pre_anestesi.riwayat_medis_endocrine,penilaian_pre_anestesi.riwayat_medis_lainnya,penilaian_pre_anestesi.asa,penilaian_pre_anestesi.puasa,"+
                        "penilaian_pre_anestesi.rencana_anestesi,penilaian_pre_anestesi.rencana_perawatan,penilaian_pre_anestesi.catatan_khusus,dokter.nm_dokter "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_pre_anestesi on reg_periksa.no_rawat=penilaian_pre_anestesi.no_rawat "+
                        "inner join dokter on penilaian_pre_anestesi.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_pre_anestesi.tanggal between ? and ? order by penilaian_pre_anestesi.tanggal");
                }else{
                    ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_pre_anestesi.tanggal,"+
                        "penilaian_pre_anestesi.kd_dokter,penilaian_pre_anestesi.tanggal_operasi,penilaian_pre_anestesi.diagnosa,penilaian_pre_anestesi.rencana_tindakan,penilaian_pre_anestesi.tb,"+
                        "penilaian_pre_anestesi.bb,penilaian_pre_anestesi.td,penilaian_pre_anestesi.io2,penilaian_pre_anestesi.nadi,penilaian_pre_anestesi.pernapasan,penilaian_pre_anestesi.suhu,"+
                        "penilaian_pre_anestesi.fisik_cardiovasculer,penilaian_pre_anestesi.fisik_paru,penilaian_pre_anestesi.fisik_abdomen,penilaian_pre_anestesi.fisik_extrimitas,"+
                        "penilaian_pre_anestesi.fisik_endokrin,penilaian_pre_anestesi.fisik_ginjal,penilaian_pre_anestesi.fisik_obatobatan,penilaian_pre_anestesi.fisik_laborat,"+
                        "penilaian_pre_anestesi.fisik_penunjang,penilaian_pre_anestesi.riwayat_penyakit_alergiobat,penilaian_pre_anestesi.riwayat_penyakit_alergilainnya,"+
                        "penilaian_pre_anestesi.riwayat_penyakit_terapi,penilaian_pre_anestesi.riwayat_kebiasaan_merokok,penilaian_pre_anestesi.riwayat_kebiasaan_ket_merokok,"+
                        "penilaian_pre_anestesi.riwayat_kebiasaan_alkohol,penilaian_pre_anestesi.riwayat_kebiasaan_ket_alkohol,penilaian_pre_anestesi.riwayat_kebiasaan_obat,"+
                        "penilaian_pre_anestesi.riwayat_kebiasaan_ket_obat,penilaian_pre_anestesi.riwayat_medis_cardiovasculer,penilaian_pre_anestesi.riwayat_medis_respiratory,"+
                        "penilaian_pre_anestesi.riwayat_medis_endocrine,penilaian_pre_anestesi.riwayat_medis_lainnya,penilaian_pre_anestesi.asa,penilaian_pre_anestesi.puasa,"+
                        "penilaian_pre_anestesi.rencana_anestesi,penilaian_pre_anestesi.rencana_perawatan,penilaian_pre_anestesi.catatan_khusus,dokter.nm_dokter "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_pre_anestesi on reg_periksa.no_rawat=penilaian_pre_anestesi.no_rawat "+
                        "inner join dokter on penilaian_pre_anestesi.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_pre_anestesi.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_pre_anestesi.kd_dokter like ? or dokter.nm_dokter like ?) order by penilaian_pre_anestesi.tanggal");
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
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Tgl.Operasi</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Diagnosa</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Rencana Tindakan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>TB</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>BB</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>TD</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>IO2</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Nadi</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Pernapasan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Suhu</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Cardiovasculer</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Paru</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Abdomen</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Extrimitas</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Endokrin</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Ginjal</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Obat-obatan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Laborat</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Asesmen Fisik Penunjang</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Penyakit Alergi Obat</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Penyakit Alergi Lainnya</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Penyakit Terapi</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Kebiasaan Merokok</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Jml.Rokok</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Kebiasaan Alkohol</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Jml.Alko</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Penggunaan Obat</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Obat Dikonsumsi</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Medis Cardiovasculer</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Medis Respiratory</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Medis Endocrine</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Medis Lainnya</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Angka ASA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Mulai Puasa</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Rencana Anestesi</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Rencana Perawatan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Catatan Khusus</b></td>"+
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
                               "<td valign='top'>"+rs.getString("tanggal_operasi")+"</td>"+
                               "<td valign='top'>"+rs.getString("diagnosa")+"</td>"+
                               "<td valign='top'>"+rs.getString("rencana_tindakan")+"</td>"+
                               "<td valign='top'>"+rs.getString("tb")+"</td>"+
                               "<td valign='top'>"+rs.getString("bb")+"</td>"+
                               "<td valign='top'>"+rs.getString("td")+"</td>"+
                               "<td valign='top'>"+rs.getString("io2")+"</td>"+
                               "<td valign='top'>"+rs.getString("nadi")+"</td>"+
                               "<td valign='top'>"+rs.getString("pernapasan")+"</td>"+
                               "<td valign='top'>"+rs.getString("suhu")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_cardiovasculer")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_paru")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_abdomen")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_extrimitas")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_endokrin")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_ginjal")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_obatobatan")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_laborat")+"</td>"+
                               "<td valign='top'>"+rs.getString("fisik_penunjang")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_penyakit_alergiobat")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_penyakit_alergilainnya")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_penyakit_terapi")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_kebiasaan_merokok")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_kebiasaan_ket_merokok")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_kebiasaan_alkohol")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_kebiasaan_ket_alkohol")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_kebiasaan_obat")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_kebiasaan_ket_obat")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_medis_cardiovasculer")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_medis_respiratory")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_medis_endocrine")+"</td>"+
                               "<td valign='top'>"+rs.getString("riwayat_medis_lainnya")+"</td>"+
                               "<td valign='top'>"+rs.getString("asa")+"</td>"+
                               "<td valign='top'>"+rs.getString("puasa")+"</td>"+
                               "<td valign='top'>"+rs.getString("rencana_anestesi")+"</td>"+
                               "<td valign='top'>"+rs.getString("rencana_perawatan")+"</td>"+
                               "<td valign='top'>"+rs.getString("catatan_khusus")+"</td>"+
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
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),56).toString());
            namabidan=Sequel.cariIsi("select petugas.nama from petugas where petugas.nip=?",tbObat.getValueAt(tbObat.getSelectedRow(),56).toString());
            kddpjp=Sequel.cariIsi("select dpjp_ranap.kd_dokter from dpjp_ranap where dpjp_ranap.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            namadpjp=Sequel.cariIsi("SELECT dokter.nm_dokter FROM dokter WHERE dokter.kd_dokter=?",kddpjp);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+namabidan+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),56).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())); 
            param.put("finger1","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+namadpjp+"\nID "+(finger.equals("")?kddpjp:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())); 
            
            Valid.MyReportqry("rptCetakPascaPersalinan.jasper","report","::[ Laporan Pasca Persalinan ]::",
                        "SELECT "+
                           "reg_periksa.no_rawat,"+
                            "pasien.no_rkm_medis,"+
                            "pasien.nm_pasien,"+
                            "IF(pasien.jk = 'L', 'Laki-Laki', 'Perempuan') AS jk,"+
                            "pasien.tgl_lahir,"+
                            "pasca.*,"+
                            "dpjp_ranap.kd_dokter,"+
                            "dokter.nm_dokter,"+
                            "petugas.nama, "+
                            "bangsal.nm_bangsal "+
                        "from reg_periksa "+
                        "INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis "+
                        "INNER JOIN penilaian_pasca_persalinan pasca ON pasca.no_rawat=reg_periksa.no_rawat "+
                        "INNER JOIN dpjp_ranap ON dpjp_ranap.no_rawat = reg_periksa.no_rawat "+
                        "INNER JOIN dokter ON dokter.kd_dokter = dpjp_ranap.kd_dokter "+
                        "INNER JOIN petugas ON petugas.nip = pasca.nip "+
                        "INNER JOIN kamar_inap ON kamar_inap.no_rawat=reg_periksa.no_rawat "+
                        "INNER JOIN kamar ON kamar.kd_kamar=kamar_inap.kd_kamar "+
                        "INNER JOIN bangsal ON bangsal.kd_bangsal=kamar.kd_bangsal "+
                        "WHERE reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void KeadaanUmumIbuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeadaanUmumIbuKeyPressed
//        Valid.pindah(evt,RencanaTindakan,BB);
    }//GEN-LAST:event_KeadaanUmumIbuKeyPressed

    private void kala3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kala3KeyPressed
        Valid.pindah(evt,TCari,hb);
    }//GEN-LAST:event_kala3KeyPressed

    private void hrKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_hrKeyPressed
        Valid.pindah(evt,hb,suhu);
    }//GEN-LAST:event_hrKeyPressed

    private void suhuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_suhuKeyPressed
//        Valid.pindah(evt,hr,rr);
    }//GEN-LAST:event_suhuKeyPressed

    private void hbKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_hbKeyPressed
        Valid.pindah(evt,kala3,hr);
    }//GEN-LAST:event_hbKeyPressed

    private void ketubanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ketubanKeyPressed
//        Valid.pindah(evt, diagnosa_awal, kala3);
    }//GEN-LAST:event_ketubanKeyPressed

    private void hbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hbActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hbActionPerformed

    private void tdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tdKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tdKeyPressed

    private void kala4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kala4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kala4KeyPressed

    private void uterusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_uterusKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_uterusKeyPressed

    private void bentukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_bentukKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_bentukKeyPressed

    private void pusarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pusarKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pusarKeyPressed

    private void cmbJKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbJKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbJKActionPerformed

    private void cmbJKKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbJKKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbJKKeyPressed

    private void menitHidupKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_menitHidupKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_menitHidupKeyPressed

    private void pbKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pbKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pbKeyPressed

    private void ldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ldKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_ldKeyPressed

    private void lkKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_lkKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_lkKeyPressed

    private void sebabKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_sebabKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_sebabKeyPressed

    private void bbKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_bbKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_bbKeyPressed

    private void lamaPersalinanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_lamaPersalinanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_lamaPersalinanKeyPressed

    private void tbAPGARPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_tbAPGARPropertyChange
        if(this.isVisible()==true){
            getDataApgar();
        }
    }//GEN-LAST:event_tbAPGARPropertyChange

    private void o21KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_o21KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_o21KeyPressed

    private void o2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_o2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_o2KeyPressed

    private void pompaUdaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pompaUdaraKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pompaUdaraKeyPressed

    private void pompaUdara1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pompaUdara1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pompaUdara1KeyPressed

    private void intubasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_intubasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_intubasiKeyPressed

    private void intubasi1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_intubasi1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_intubasi1KeyPressed

    private void TglByLahirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglByLahirKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglByLahirKeyPressed

    private void TglKKpecahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglKKpecahKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglKKpecahKeyPressed

    private void kelainanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kelainanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kelainanKeyPressed

    private void MacamPersalinanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MacamPersalinanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_MacamPersalinanKeyPressed

    private void IndikasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IndikasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_IndikasiKeyPressed

    private void LainLainKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LainLainKeyPressed
//        Valid.pindah(evt,Resusitas,Mikasi);
    }//GEN-LAST:event_LainLainKeyPressed

    private void cmbKondisiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbKondisiItemStateChanged
        if (cmbKondisi.getSelectedIndex()==1) {
            jLabel79.setVisible(true);
            sebab.setVisible(true);
        } else{
            jLabel79.setVisible(false);
            sebab.setVisible(false);
            sebab.setText("");
        }
    }//GEN-LAST:event_cmbKondisiItemStateChanged

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMLaporanPascaPersalinan dialog = new RMLaporanPascaPersalinan(new javax.swing.JFrame(), true);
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
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.TextBox Indikasi;
    private widget.TextBox Jk;
    private widget.TextBox KeadaanUmumIbu;
    private widget.Label LCount;
    private widget.TextArea LainLain;
    private widget.editorpane LoadHTML;
    private widget.TextBox MacamPersalinan;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private widget.TextBox2 N1;
    private widget.TextBox2 N10;
    private widget.TextBox2 N5;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal TglAsuhan;
    private widget.Tanggal TglByLahir;
    private widget.Tanggal TglKKpecah;
    private widget.TextBox TglLahir;
    private widget.TextBox bb;
    private widget.TextBox bentuk;
    private widget.ComboBox cmbJK;
    private widget.ComboBox cmbKondisi;
    private widget.TextBox hb;
    private widget.TextBox hr;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.TextBox intubasi;
    private widget.TextBox intubasi1;
    private widget.Label jLabel10;
    private widget.Label jLabel100;
    private widget.Label jLabel101;
    private widget.Label jLabel102;
    private widget.Label jLabel103;
    private widget.Label jLabel104;
    private widget.Label jLabel105;
    private widget.Label jLabel106;
    private widget.Label jLabel11;
    private widget.Label jLabel110;
    private widget.Label jLabel112;
    private widget.Label jLabel129;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel32;
    private widget.Label jLabel33;
    private widget.Label jLabel34;
    private widget.Label jLabel35;
    private widget.Label jLabel36;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel39;
    private widget.Label jLabel40;
    private widget.Label jLabel41;
    private widget.Label jLabel42;
    private widget.Label jLabel48;
    private widget.Label jLabel6;
    private widget.Label jLabel68;
    private widget.Label jLabel69;
    private widget.Label jLabel7;
    private widget.Label jLabel70;
    private widget.Label jLabel74;
    private widget.Label jLabel75;
    private widget.Label jLabel76;
    private widget.Label jLabel77;
    private widget.Label jLabel78;
    private widget.Label jLabel79;
    private widget.Label jLabel8;
    private widget.Label jLabel80;
    private widget.Label jLabel81;
    private widget.Label jLabel82;
    private widget.Label jLabel83;
    private widget.Label jLabel84;
    private widget.Label jLabel85;
    private widget.Label jLabel86;
    private widget.Label jLabel87;
    private widget.Label jLabel88;
    private widget.Label jLabel89;
    private widget.Label jLabel90;
    private widget.Label jLabel91;
    private widget.Label jLabel92;
    private widget.Label jLabel93;
    private widget.Label jLabel94;
    private widget.Label jLabel95;
    private widget.Label jLabel96;
    private widget.Label jLabel97;
    private widget.Label jLabel98;
    private widget.Label jLabel99;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator13;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator2;
    private widget.TextBox kala3;
    private widget.TextBox kala4;
    private widget.TextBox kelainan;
    private widget.TextBox ketuban;
    private widget.Label label11;
    private widget.Label label13;
    private widget.Label label68;
    private widget.Label label71;
    private widget.TextBox lamaPersalinan;
    private widget.TextBox ld;
    private widget.TextBox lk;
    private widget.TextBox menitHidup;
    private widget.TextBox o2;
    private widget.TextBox o21;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.TextBox pb;
    private widget.TextBox pompaUdara;
    private widget.TextBox pompaUdara1;
    private widget.TextBox pusar;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane4;
    private widget.TextBox sebab;
    private widget.TextBox suhu;
    private widget.Table tbAPGAR;
    private widget.Table tbObat;
    private widget.TextBox td;
    private widget.TextBox uterus;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "SELECT "+
                           " reg_periksa.no_rawat,"+
                           " pasien.no_rkm_medis,"+
                           " pasien.nm_pasien,"+
                           " IF(pasien.jk = 'L', 'Laki-Laki', 'Perempuan') AS jk,"+
                           " pasien.tgl_lahir,"+
                           " pasca.* "+
                           " from reg_periksa "+
                        "INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis "+
                        "INNER JOIN penilaian_pasca_persalinan pasca ON pasca.no_rawat=reg_periksa.no_rawat "+
                        "WHERE pasca.tanggal BETWEEN ? AND ? ORDER BY pasca.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                         "SELECT "+
                           " reg_periksa.no_rawat,"+
                           " pasien.no_rkm_medis,"+
                           " pasien.nm_pasien,"+
                           " IF(pasien.jk = 'L', 'Laki-Laki', 'Perempuan') AS jk,"+
                           " pasien.tgl_lahir,"+
                           " pasca.* "+
                           " from reg_periksa "+
                        "INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis "+
                        "INNER JOIN penilaian_pasca_persalinan pasca ON pasca.no_rawat=reg_periksa.no_rawat "+
                        "where pasca.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ?) "+ 
                        "order by pasca.tanggal ");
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
                }   
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getString("tgl_lahir"),rs.getString("tanggal"),rs.getString("keadaan_umum"),rs.getString("td"),
                        rs.getString("hr"),rs.getString("suhu"),rs.getString("hb"),rs.getString("uterus"),rs.getString("kala3"),rs.getString("kala4"),rs.getString("plasenta_bentuk"),rs.getString("plasenta_pusar"),rs.getString("plasenta_kk"),
                        rs.getString("ank_jk"),rs.getString("ank_kondisi"),rs.getString("ank_sebab"),rs.getString("ank_bb"),rs.getString("ank_pb"),rs.getString("ank_ld"),rs.getString("ank_lk"),rs.getString("kelainan_konginental"),rs.getString("menit_hidup"),
                        rs.getString("f1"),rs.getString("u1"),rs.getString("t1"),rs.getString("r1"),rs.getString("w1"),rs.getString("n1"),
                        rs.getString("f5"),rs.getString("u5"),rs.getString("t5"),rs.getString("r5"),rs.getString("w5"),rs.getString("n5"),
                        rs.getString("f10"),rs.getString("u10"),rs.getString("t10"),rs.getString("r10"),rs.getString("w10"),rs.getString("n10"),
                        rs.getString("o2"),rs.getString("o21"),rs.getString("pompaUdara"),rs.getString("pompaUdara1"),rs.getString("intubasi"),rs.getString("intubasi1"),
                        rs.getString("tglKKpecah"),rs.getString("tglByLahir"),rs.getString("macam_persalinan"),rs.getString("indikasi"),rs.getString("lama_persalinan"),rs.getString("lain"),rs.getString("nip")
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
        KeadaanUmumIbu.setText("");
        td.setText("");
        hr.setText("");
        suhu.setText("");
        hb.setText("");
        uterus.setText("");
        kala3.setText("");
        kala4.setText("");
        bentuk.setText("");
        pusar.setText("");
        ketuban.setText("");
        cmbJK.setSelectedIndex(0);
        cmbKondisi.setSelectedIndex(0);
        sebab.setText("");
        kelainan.setText("");
        menitHidup.setText("");
        o2.setText("");
        o21.setText("");
        pompaUdara.setText("");
        pompaUdara1.setText("");
        intubasi.setText("");
        intubasi1.setText("");
        MacamPersalinan.setText("");
        Indikasi.setText("");
        lamaPersalinan.setText("");
        LainLain.setText("");
       
        TglAsuhan.setDate(new Date());
        TglKKpecah.setDate(new Date());
        TglByLahir.setDate(new Date());

    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()); 
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()); 
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            KeadaanUmumIbu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            td.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());       
            hr.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());       
            suhu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            hb.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            uterus.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            kala3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            kala4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            bentuk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            pusar.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());  
            ketuban.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            cmbJK.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            cmbKondisi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            sebab.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            bb.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            pb.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            ld.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            lk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            kelainan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            menitHidup.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString(),0,4);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString(),1,4);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString(),2,4);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString(),3,4);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString(),4,4);
            N1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString(),0,5);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),33).toString(),1,5);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString(),2,5);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),35).toString(),3,5);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString(),4,5);
            N5.setText(tbObat.getValueAt(tbObat.getSelectedRow(),37).toString());
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),38).toString(),0,6);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString(),1,6);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),40).toString(),2,6);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),41).toString(),3,6);
            tbAPGAR.setValueAt(tbObat.getValueAt(tbObat.getSelectedRow(),42).toString(),4,6);
            N10.setText(tbObat.getValueAt(tbObat.getSelectedRow(),43).toString());
            o2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),44).toString());
            o21.setText(tbObat.getValueAt(tbObat.getSelectedRow(),45).toString());
            pompaUdara.setText(tbObat.getValueAt(tbObat.getSelectedRow(),46).toString());
            pompaUdara1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),47).toString());
            intubasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),48).toString());
            intubasi1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),49).toString());
            Valid.SetTgl2(TglKKpecah,tbObat.getValueAt(tbObat.getSelectedRow(),50).toString());
            Valid.SetTgl2(TglByLahir,tbObat.getValueAt(tbObat.getSelectedRow(),51).toString());
            MacamPersalinan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),52).toString());
            Indikasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),53).toString());
            lamaPersalinan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),54).toString());
            LainLain.setText(tbObat.getValueAt(tbObat.getSelectedRow(),55).toString());
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                "SELECT " +
                "    rg.no_rawat2, " +
                "    rp1.no_rkm_medis AS no_rkm_medis_awal, " +
                "    rp2.no_rkm_medis AS no_rkm_medis_gabung, " +
                "    p.nm_pasien, " +
                "    IF(p.jk='L', 'Laki-Laki', 'Perempuan') AS jk, " +
                "    p.tgl_lahir, " +
                "    rp1.tgl_registrasi, " +
                "    pb.f1, pb.u1, pb.t1, pb.r1, pb.w1, pb.n1, " +
                "    pb.f5, pb.u5, pb.t5, pb.r5, pb.w5, pb.n5, " +
                "    pb.f10, pb.u10, pb.t10, pb.r10, pb.w10, pb.n10, pb.berat_badan,pb.panjang_badan," + 
                "    pb.lingkar_kepala, pb.lingkar_dada " +
                "FROM ranap_gabung rg " +
                "INNER JOIN reg_periksa rp1 ON rg.no_rawat = rp1.no_rawat " +
                "INNER JOIN reg_periksa rp2 ON rg.no_rawat2 = rp2.no_rawat " +
                "INNER JOIN pasien_bayi pb ON pb.no_rkm_medis = rp2.no_rkm_medis " +
                "INNER JOIN pasien p ON rp1.no_rkm_medis = p.no_rkm_medis " +
                "WHERE rp1.no_rawat = ?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis_awal"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Jk.setText(rs.getString("jk"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    tbAPGAR.setValueAt(rs.getString("f1"),0,4);
                    tbAPGAR.setValueAt(rs.getString("u1"),1,4);
                    tbAPGAR.setValueAt(rs.getString("t1"),2,4);
                    tbAPGAR.setValueAt(rs.getString("r1"),3,4);
                    tbAPGAR.setValueAt(rs.getString("w1"),4,4);
                    N1.setText(rs.getString("n1"));
                    tbAPGAR.setValueAt(rs.getString("f5"),0,5);
                    tbAPGAR.setValueAt(rs.getString("u5"),1,5);
                    tbAPGAR.setValueAt(rs.getString("t5"),2,5);
                    tbAPGAR.setValueAt(rs.getString("r5"),3,5);
                    tbAPGAR.setValueAt(rs.getString("w5"),4,5);
                    N5.setText(rs.getString("n5"));
                    tbAPGAR.setValueAt(rs.getString("f10"),0,6);
                    tbAPGAR.setValueAt(rs.getString("u10"),1,6);
                    tbAPGAR.setValueAt(rs.getString("t10"),2,6);
                    tbAPGAR.setValueAt(rs.getString("r10"),3,6);
                    tbAPGAR.setValueAt(rs.getString("w10"),4,6);
                    N10.setText(rs.getString("n10"));
                    bb.setText(rs.getString("berat_badan"));
                    pb.setText(rs.getString("panjang_badan"));
                    ld.setText(rs.getString("lingkar_dada"));
                    lk.setText(rs.getString("lingkar_kepala"));   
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
        BtnSimpan.setEnabled(akses.getkelahiran_bayi());
        BtnHapus.setEnabled(akses.getkelahiran_bayi());
        BtnEdit.setEnabled(akses.getkelahiran_bayi());
        if(akses.getjml2()>=1){
//            String cekdokAnes = Sequel.cariIsi("Select kd_sps from dokter where kd_dokter=?",akses.getkode());
//            if (cekdokAnes.equals("2")) {
//                KodeDokterAnestesi.setEditable(false);
////                BtnDokterAnestesi.setEnabled(false);
//                KodeDokterAnestesi.setText(akses.getkode());
//                NmDokterAnestesi.setText(dokter.tampil3(KodeDokterAnestesi.getText()));
//            }else{
//                JOptionPane.showMessageDialog(null,"Maaf,harap konfirmasi ke dokter anastesi atau ganti akun dokter anastesi");
//            }
        }
       
    }
    
    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from penilaian_pasca_persalinan where no_rawat=? and tanggal=?",2,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),
            tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }
    
    private void getDataApgar() {
        try {
            if(tbAPGAR.getValueAt(0,4).toString().equals("")||tbAPGAR.getValueAt(1,4).toString().equals("")||tbAPGAR.getValueAt(2,4).toString().equals("")||
                tbAPGAR.getValueAt(3,4).toString().equals("")||tbAPGAR.getValueAt(4,4).toString().equals("")){
                N1.setText("");
            }else{
                N1.setText((Valid.SetInteger(tbAPGAR.getValueAt(0,4).toString())+Valid.SetInteger(tbAPGAR.getValueAt(1,4).toString())+Valid.SetInteger(tbAPGAR.getValueAt(2,4).toString())+Valid.SetInteger(tbAPGAR.getValueAt(3,4).toString())+Valid.SetInteger(tbAPGAR.getValueAt(4,4).toString()))+"");
            }
        } catch (Exception e) {
            N1.setText("");
        }
        
        try {
            if(tbAPGAR.getValueAt(0,5).toString().equals("")||tbAPGAR.getValueAt(1,5).toString().equals("")||tbAPGAR.getValueAt(2,5).toString().equals("")||
                tbAPGAR.getValueAt(3,5).toString().equals("")||tbAPGAR.getValueAt(4,5).toString().equals("")){
                N5.setText("");
            }else{
                N5.setText((Valid.SetInteger(tbAPGAR.getValueAt(0,5).toString())+Valid.SetInteger(tbAPGAR.getValueAt(1,5).toString())+Valid.SetInteger(tbAPGAR.getValueAt(2,5).toString())+Valid.SetInteger(tbAPGAR.getValueAt(3,5).toString())+Valid.SetInteger(tbAPGAR.getValueAt(4,5).toString()))+"");
            }
        } catch (Exception e) {
            N5.setText("");
        }
        
        try {
            if(tbAPGAR.getValueAt(0,6).toString().equals("")||tbAPGAR.getValueAt(1,6).toString().equals("")||tbAPGAR.getValueAt(2,6).toString().equals("")||
                tbAPGAR.getValueAt(3,6).toString().equals("")||tbAPGAR.getValueAt(4,6).toString().equals("")){
                N10.setText("");
            }else{
                N10.setText((Valid.SetInteger(tbAPGAR.getValueAt(0,6).toString())+Valid.SetInteger(tbAPGAR.getValueAt(1,6).toString())+Valid.SetInteger(tbAPGAR.getValueAt(2,6).toString())+Valid.SetInteger(tbAPGAR.getValueAt(3,6).toString())+Valid.SetInteger(tbAPGAR.getValueAt(4,6).toString()))+"");
            }
        } catch (Exception e) {
            N10.setText("");
        }
    }

    private void ganti() {
        if(Sequel.mengedittf("penilaian_pasca_persalinan","no_rawat=? and tanggal=?","no_rawat=?,tanggal=?,keadaan_umum=?,td=?,hr=?,suhu=?,hb=?,uterus=?,kala3=?,kala4=?,"
                + "plasenta_bentuk=?,plasenta_pusar=?,plasenta_kk=?,ank_jk=?,ank_kondisi=?,ank_sebab=?,ank_bb=?,ank_pb=?,ank_ld=?,ank_lk=?,kelainan_konginental=?,menit_hidup=?,"+
                "f1=?,u1=?,t1=?,r1=?,w1=?,n1=?,f5=?,u5=?,t5=?,r5=?,w5=?,n5=?,f10=?,u10=?,t10=?,r10=?,w10=?,n10=?,o2=?,o21=?,pompaUdara=?,pompaUdara1=?,intubasi=?,intubasi1=?,"+
                "tglKKpecah=?,tglByLahir=?,macam_persalinan=?,indikasi=?,lama_persalinan=?,lain=?,nip=?",55,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KeadaanUmumIbu.getText(),
                td.getText(),hr.getText(),suhu.getText(),hb.getText(),uterus.getText(),kala3.getText(),kala4.getText(),bentuk.getText(),pusar.getText(),ketuban.getText(),
                cmbJK.getSelectedItem().toString(),cmbKondisi.getSelectedItem().toString(),sebab.getText(),bb.getText(),pb.getText(),ld.getText(),lk.getText(),kelainan.getText(),
                menitHidup.getText(),tbAPGAR.getValueAt(0,4).toString(),tbAPGAR.getValueAt(1,4).toString(),tbAPGAR.getValueAt(2,4).toString(),tbAPGAR.getValueAt(3,4).toString(),
                tbAPGAR.getValueAt(4,4).toString(),N1.getText(),tbAPGAR.getValueAt(0,5).toString(),tbAPGAR.getValueAt(1,5).toString(),tbAPGAR.getValueAt(2,5).toString(),tbAPGAR.getValueAt(3,5).toString(),tbAPGAR.getValueAt(4,5).toString(),
                N5.getText(),tbAPGAR.getValueAt(0,6).toString(),tbAPGAR.getValueAt(1,6).toString(),tbAPGAR.getValueAt(2,6).toString(),tbAPGAR.getValueAt(3,6).toString(),tbAPGAR.getValueAt(4,6).toString(),N10.getText(),
                o2.getText(),o21.getText(),pompaUdara.getText(),pompaUdara1.getText(),intubasi.getText(),intubasi1.getText(),Valid.SetTgl(TglKKpecah.getSelectedItem()+"")+" "+TglKKpecah.getSelectedItem().toString().substring(11,19),
                Valid.SetTgl(TglByLahir.getSelectedItem()+"")+" "+TglByLahir.getSelectedItem().toString().substring(11,19),MacamPersalinan.getText(),Indikasi.getText(),lamaPersalinan.getText(),LainLain.getText(),akses.getkode(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
            })==true){
               tampil();
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }
}
