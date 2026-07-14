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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;
import permintaan.DlgRehabSos;


/**
 *
 * @author perpustakaan
 */
public final class RMPenilaianAwalRehabSos extends javax.swing.JDialog {
    private final DefaultTableModel tabMode, tabPengiriman, tabEvaluasi;
//    private final DefaultTableModel tabPengiriman;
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
    public RMPenilaianAwalRehabSos(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Kode Dokter","Nama Dokter","Tanggal","Riw.Pen.Sekarang","Wir.Pen.Dahulu","Gejala Psikiatri Menonjol","MMSE","PANSS-EC","Intelegensi Umum","Seleksi","GAF","Rekomendasi","Pendidikan","vokasional","eva","kesimpulan","gaf","Diagnosa"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
//        tabPengiriman=new DefaultTableModel(null,new Object[]{
//            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Kode Dokter","Nama Dokter","Tanggal","Diagnosis","GAF","Rekomendasi","Program","Sebanyak"
////                13 Kolom
//        }){
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
//        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 23; i++) {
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
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(100);
            }else if(i==10){
                column.setPreferredWidth(300);
            }else if(i==11){
                column.setPreferredWidth(150);
            }else if(i==12){
                column.setPreferredWidth(150);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(150);
            }
            else if(i==15){
                column.setPreferredWidth(150);
            }else if(i==16){
                column.setPreferredWidth(150);
            }else if(i==17){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==18){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==19){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==20){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==21){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==22){
                column.setPreferredWidth(150);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabPengiriman=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Kode Dokter","Nama Dokter","Tanggal","Diagnosis","GAF","Rekomendasi","Program","Sebanyak",
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat2.setModel(tabPengiriman);
        tbObat2.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 13; i++) {
            TableColumn column = tbObat2.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(100);
            }else if(i==10){
                column.setPreferredWidth(300);
            }else if(i==11){
                column.setPreferredWidth(150);
            }else if(i==12){
                column.setPreferredWidth(150);
            }
        }
        tbObat2.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabEvaluasi=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Kode Dokter","Nama Dokter","Tanggal","Pendidikan","Kelas Vokasional","GAF Awal","GAF Akhir","Kesimpulan","Rekomendasi",
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat3.setModel(tabEvaluasi);
        tbObat3.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat3.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 13; i++) {
            TableColumn column = tbObat3.getColumnModel().getColumn(i);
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
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(100);
            }
        }
        tbObat3.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        riwayatPenyakitDahulu.setDocument(new batasInput((int)2000).getKata(riwayatPenyakitDahulu));
//        RPS.setDocument(new batasInput((int)2000).getKata(RPS));
//        RPD.setDocument(new batasInput((int)1000).getKata(RPD));
//        RPO.setDocument(new batasInput((int)1000).getKata(RPO));
//        Alergi.setDocument(new batasInput((int)50).getKata(Alergi));
//        KondisiUmum.setDocument(new batasInput((int)1000).getKata(KondisiUmum));
//        KondisiSosial.setDocument(new batasInput((int)500).getKata(KondisiSosial));
//        TD.setDocument(new batasInput((byte)8).getKata(TD));
//        Nadi.setDocument(new batasInput((byte)5).getKata(Nadi));
//        Suhu.setDocument(new batasInput((byte)5).getKata(Suhu));
//        RR.setDocument(new batasInput((byte)5).getKata(RR));
//        KeteranganKepala.setDocument(new batasInput((byte)100).getKata(KeteranganKepala));
//        KeteranganThoraks.setDocument(new batasInput((byte)100).getKata(KeteranganThoraks));
//        KeteranganAbdomen.setDocument(new batasInput((byte)100).getKata(KeteranganAbdomen));
//        KeteranganEkstremitas.setDocument(new batasInput((byte)100).getKata(KeteranganEkstremitas));
//        Lainnya.setDocument(new batasInput((int)1000).getKata(Lainnya));
//        Lab.setDocument(new batasInput((int)1000).getKata(Lab));
//        Rad.setDocument(new batasInput((int)1000).getKata(Rad));
//        PenunjangLain.setDocument(new batasInput((int)1000).getKata(PenunjangLain));
        pemeriksaanPanssEc.setDocument(new batasInput((int)500).getKata(pemeriksaanPanssEc));
        diagnosisGaf.setDocument(new batasInput((int)500).getKata(diagnosisGaf));
        rekomendasi.setDocument(new batasInput((int)500).getKata(rekomendasi));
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
                    KdDokter.requestFocus();
                    KdDokter1.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmDokter1.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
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
        jam();
    }

//    kirimPasien.setSize(675,275);
//    kirimPasien.setLocationRelativeTo(null);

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
        pengirimanRehabSos = new javax.swing.JMenuItem();
        hasilRehabilitasi = new javax.swing.JMenuItem();
        hasilEvaluasiRehab = new javax.swing.JMenuItem();
        kirimPasien = new javax.swing.JDialog();
        internalFrame4 = new widget.InternalFrame();
        norawat = new widget.TextBox();
        TPasien1 = new widget.TextBox();
        jLabel3 = new widget.Label();
        TNoRM1 = new widget.TextBox();
        jLabel14 = new widget.Label();
        BtnCloseIn = new widget.Button();
        jLabel20 = new widget.Label();
        BtnSimpan1 = new widget.Button();
        BtnBatal1 = new widget.Button();
        cmbStatus = new widget.ComboBox();
        jLabel26 = new widget.Label();
        scrollPane5 = new widget.ScrollPane();
        program = new widget.TextArea();
        jLabel27 = new widget.Label();
        jLabel28 = new widget.Label();
        scrollPane6 = new widget.ScrollPane();
        diberikan = new widget.TextArea();
        jLabel4 = new widget.Label();
        gaf2 = new widget.TextBox();
        tanggalTindakan1 = new widget.Tanggal();
        hasilEvaluasi = new javax.swing.JDialog();
        internalFrame5 = new widget.InternalFrame();
        norawat1 = new widget.TextBox();
        TPasien2 = new widget.TextBox();
        jLabel5 = new widget.Label();
        TNoRM2 = new widget.TextBox();
        jLabel15 = new widget.Label();
        BtnCloseIn1 = new widget.Button();
        jLabel22 = new widget.Label();
        BtnSimpan2 = new widget.Button();
        BtnBatal2 = new widget.Button();
        scrollPane7 = new widget.ScrollPane();
        kesimpulan = new widget.TextArea();
        jLabel30 = new widget.Label();
        jLabel31 = new widget.Label();
        scrollPane9 = new widget.ScrollPane();
        finalGaf = new widget.TextArea();
        jLabel9 = new widget.Label();
        gaf3 = new widget.TextBox();
        tanggalTindakan2 = new widget.Tanggal();
        jLabel12 = new widget.Label();
        pendidikan = new widget.TextBox();
        jLabel13 = new widget.Label();
        vokasional = new widget.TextBox();
        scrollPane10 = new widget.ScrollPane();
        rekomendasiEvaluasi = new widget.TextArea();
        jLabel32 = new widget.Label();
        label15 = new widget.Label();
        KdDokter1 = new widget.TextBox();
        NmDokter1 = new widget.TextBox();
        BtnDokter1 = new widget.Button();
        BtnEdit1 = new widget.Button();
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
        scrollPane1 = new widget.ScrollPane();
        riwayatPenyakitDahulu = new widget.TextArea();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel99 = new widget.Label();
        jLabel95 = new widget.Label();
        jSeparator13 = new javax.swing.JSeparator();
        jLabel94 = new widget.Label();
        jLabel106 = new widget.Label();
        jLabel82 = new widget.Label();
        scrollPane15 = new widget.ScrollPane();
        pemeriksaanPanssEc = new widget.TextArea();
        jLabel107 = new widget.Label();
        jLabel108 = new widget.Label();
        scrollPane20 = new widget.ScrollPane();
        diagnosisGaf = new widget.TextArea();
        jSeparator18 = new javax.swing.JSeparator();
        jLabel110 = new widget.Label();
        scrollPane14 = new widget.ScrollPane();
        rekomendasi = new widget.TextArea();
        scrollPane3 = new widget.ScrollPane();
        riwayatPenyakitSekarang = new widget.TextArea();
        jLabel96 = new widget.Label();
        scrollPane8 = new widget.ScrollPane();
        gejalaPsikiatriMenonjol = new widget.TextArea();
        jLabel83 = new widget.Label();
        scrollPane18 = new widget.ScrollPane();
        pemeriksaanMMSE = new widget.TextArea();
        jLabel84 = new widget.Label();
        scrollPane21 = new widget.ScrollPane();
        pemeriksaanIq = new widget.TextArea();
        scrollPane22 = new widget.ScrollPane();
        pemeriksaanSeleksi = new widget.TextArea();
        jLabel86 = new widget.Label();
        scrollPane23 = new widget.ScrollPane();
        diagnosis = new widget.TextArea();
        DTPTgl = new widget.Tanggal();
        cmbJam = new widget.ComboBox();
        cmbMnt = new widget.ComboBox();
        cmbDtk = new widget.ComboBox();
        ChkJln = new widget.CekBox();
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
        internalFrame8 = new widget.InternalFrame();
        Scroll2 = new widget.ScrollPane();
        tbObat2 = new widget.Table();
        panelGlass11 = new widget.panelisi();
        jLabel35 = new widget.Label();
        DTPCari5 = new widget.Tanggal();
        jLabel36 = new widget.Label();
        DTPCari6 = new widget.Tanggal();
        jLabel37 = new widget.Label();
        TCari2 = new widget.TextBox();
        BtnCari2 = new widget.Button();
        jLabel38 = new widget.Label();
        LCount2 = new widget.Label();
        internalFrame9 = new widget.InternalFrame();
        Scroll3 = new widget.ScrollPane();
        tbObat3 = new widget.Table();
        panelGlass12 = new widget.panelisi();
        jLabel39 = new widget.Label();
        DTPCari7 = new widget.Tanggal();
        jLabel40 = new widget.Label();
        DTPCari8 = new widget.Tanggal();
        jLabel41 = new widget.Label();
        TCari3 = new widget.TextBox();
        BtnCari3 = new widget.Button();
        jLabel42 = new widget.Label();
        LCount3 = new widget.Label();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N
        jPopupMenu1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPopupMenu1MouseClicked(evt);
            }
        });

        MnPenilaianMedis.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianMedis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianMedis.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianMedis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianMedis.setText("Cetak Laporan");
        MnPenilaianMedis.setName("MnPenilaianMedis"); // NOI18N
        MnPenilaianMedis.setPreferredSize(new java.awt.Dimension(220, 26));
        MnPenilaianMedis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianMedisActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianMedis);

        pengirimanRehabSos.setBackground(new java.awt.Color(255, 255, 254));
        pengirimanRehabSos.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        pengirimanRehabSos.setForeground(new java.awt.Color(50, 50, 50));
        pengirimanRehabSos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        pengirimanRehabSos.setText("Lembar Pengiriman ke Rehab Psikososial");
        pengirimanRehabSos.setName("pengirimanRehabSos"); // NOI18N
        pengirimanRehabSos.setPreferredSize(new java.awt.Dimension(220, 26));
        pengirimanRehabSos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pengirimanRehabSosActionPerformed(evt);
            }
        });
        jPopupMenu1.add(pengirimanRehabSos);

        hasilRehabilitasi.setBackground(new java.awt.Color(255, 255, 254));
        hasilRehabilitasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        hasilRehabilitasi.setForeground(new java.awt.Color(50, 50, 50));
        hasilRehabilitasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        hasilRehabilitasi.setText("Hasil Latihan Kerja");
        hasilRehabilitasi.setName("hasilRehabilitasi"); // NOI18N
        hasilRehabilitasi.setPreferredSize(new java.awt.Dimension(220, 26));
        hasilRehabilitasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hasilRehabilitasiActionPerformed(evt);
            }
        });
        jPopupMenu1.add(hasilRehabilitasi);

        hasilEvaluasiRehab.setBackground(new java.awt.Color(255, 255, 254));
        hasilEvaluasiRehab.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        hasilEvaluasiRehab.setForeground(new java.awt.Color(50, 50, 50));
        hasilEvaluasiRehab.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        hasilEvaluasiRehab.setText("Hasil Evaluasi");
        hasilEvaluasiRehab.setName("hasilEvaluasiRehab"); // NOI18N
        hasilEvaluasiRehab.setPreferredSize(new java.awt.Dimension(220, 26));
        hasilEvaluasiRehab.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                hasilEvaluasiRehabFocusLost(evt);
            }
        });
        hasilEvaluasiRehab.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hasilEvaluasiRehabActionPerformed(evt);
            }
        });
        jPopupMenu1.add(hasilEvaluasiRehab);

        kirimPasien.setName("kirimPasien"); // NOI18N

        internalFrame4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(215, 225, 205)), "::[ Lembar Pengiriman ke Rehab Psikososial ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame4.setName("internalFrame4"); // NOI18N
        internalFrame4.setLayout(null);

        norawat.setEditable(false);
        norawat.setFocusable(false);
        norawat.setHighlighter(null);
        norawat.setName("norawat"); // NOI18N
        norawat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                norawatKeyPressed(evt);
            }
        });
        internalFrame4.add(norawat);
        norawat.setBounds(75, 25, 150, 23);

        TPasien1.setEditable(false);
        TPasien1.setFocusable(false);
        TPasien1.setHighlighter(null);
        TPasien1.setName("TPasien1"); // NOI18N
        internalFrame4.add(TPasien1);
        TPasien1.setBounds(359, 25, 260, 23);

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("Diagnosis GAF :");
        jLabel3.setName("jLabel3"); // NOI18N
        internalFrame4.add(jLabel3);
        jLabel3.setBounds(10, 60, 80, 23);

        TNoRM1.setEditable(false);
        TNoRM1.setFocusable(false);
        TNoRM1.setHighlighter(null);
        TNoRM1.setName("TNoRM1"); // NOI18N
        internalFrame4.add(TNoRM1);
        TNoRM1.setBounds(227, 25, 130, 23);

        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel14.setText("Tangga Periksal :");
        jLabel14.setName("jLabel14"); // NOI18N
        internalFrame4.add(jLabel14);
        jLabel14.setBounds(10, 100, 90, 23);

        BtnCloseIn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseIn.setMnemonic('U');
        BtnCloseIn.setText("Tutup");
        BtnCloseIn.setToolTipText("Alt+U");
        BtnCloseIn.setName("BtnCloseIn"); // NOI18N
        BtnCloseIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseInActionPerformed(evt);
            }
        });
        BtnCloseIn.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCloseInKeyPressed(evt);
            }
        });
        internalFrame4.add(BtnCloseIn);
        BtnCloseIn.setBounds(560, 350, 100, 30);

        jLabel20.setText("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel20.setName("jLabel20"); // NOI18N
        internalFrame4.add(jLabel20);
        jLabel20.setBounds(0, 320, 850, 14);

        BtnSimpan1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan1.setMnemonic('S');
        BtnSimpan1.setText("Simpan");
        BtnSimpan1.setToolTipText("Alt+S");
        BtnSimpan1.setName("BtnSimpan1"); // NOI18N
        BtnSimpan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpan1ActionPerformed(evt);
            }
        });
        BtnSimpan1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpan1KeyPressed(evt);
            }
        });
        internalFrame4.add(BtnSimpan1);
        BtnSimpan1.setBounds(20, 350, 100, 30);

        BtnBatal1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal1.setMnemonic('B');
        BtnBatal1.setText("Batal");
        BtnBatal1.setToolTipText("Alt+B");
        BtnBatal1.setName("BtnBatal1"); // NOI18N
        BtnBatal1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatal1ActionPerformed(evt);
            }
        });
        BtnBatal1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatal1KeyPressed(evt);
            }
        });
        internalFrame4.add(BtnBatal1);
        BtnBatal1.setBounds(120, 350, 100, 30);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Belum dapat mengikuti program rehabilitasi psikososial", "Dapat mulai mengikuti program rehabilitasi psikososial (pra latihan)", "Dapat melanjutkan program rehabilitasi psikososial (latihan)", "Dapat melanjutkan program rehabilitasi (pasca latihan)", "Bekerja di masyarakat" }));
        cmbStatus.setName("cmbStatus"); // NOI18N
        cmbStatus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbStatusKeyPressed(evt);
            }
        });
        internalFrame4.add(cmbStatus);
        cmbStatus.setBounds(90, 130, 320, 23);

        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel26.setText("Rekomendasi :");
        jLabel26.setName("jLabel26"); // NOI18N
        internalFrame4.add(jLabel26);
        jLabel26.setBounds(10, 130, 80, 23);

        scrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane5.setName("scrollPane5"); // NOI18N

        program.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        program.setColumns(20);
        program.setRows(5);
        program.setName("program"); // NOI18N
        program.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                programKeyPressed(evt);
            }
        });
        scrollPane5.setViewportView(program);

        internalFrame4.add(scrollPane5);
        scrollPane5.setBounds(10, 170, 400, 40);

        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel27.setText("Program :");
        jLabel27.setName("jLabel27"); // NOI18N
        internalFrame4.add(jLabel27);
        jLabel27.setBounds(10, 150, 120, 23);

        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel28.setText("Diberikan sebanyak :");
        jLabel28.setName("jLabel28"); // NOI18N
        internalFrame4.add(jLabel28);
        jLabel28.setBounds(10, 210, 120, 23);

        scrollPane6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane6.setName("scrollPane6"); // NOI18N

        diberikan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        diberikan.setColumns(20);
        diberikan.setRows(5);
        diberikan.setName("diberikan"); // NOI18N
        diberikan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                diberikanKeyPressed(evt);
            }
        });
        scrollPane6.setViewportView(diberikan);

        internalFrame4.add(scrollPane6);
        scrollPane6.setBounds(10, 230, 400, 40);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4"); // NOI18N
        internalFrame4.add(jLabel4);
        jLabel4.setBounds(0, 25, 72, 23);

        gaf2.setEditable(false);
        gaf2.setFocusable(false);
        gaf2.setHighlighter(null);
        gaf2.setName("gaf2"); // NOI18N
        gaf2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gaf2ActionPerformed(evt);
            }
        });
        internalFrame4.add(gaf2);
        gaf2.setBounds(90, 60, 269, 23);

        tanggalTindakan1.setForeground(new java.awt.Color(50, 70, 50));
        tanggalTindakan1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
        tanggalTindakan1.setDisplayFormat("dd-MM-yyyy");
        tanggalTindakan1.setName("tanggalTindakan1"); // NOI18N
        tanggalTindakan1.setOpaque(false);
        tanggalTindakan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tanggalTindakan1Assesment(evt);
            }
        });
        tanggalTindakan1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tanggalTindakan1KeyPressed(evt);
            }
        });
        internalFrame4.add(tanggalTindakan1);
        tanggalTindakan1.setBounds(100, 100, 90, 23);

        kirimPasien.getContentPane().add(internalFrame4, java.awt.BorderLayout.CENTER);

        hasilEvaluasi.setName("hasilEvaluasi"); // NOI18N
        hasilEvaluasi.addWindowFocusListener(new java.awt.event.WindowFocusListener() {
            public void windowGainedFocus(java.awt.event.WindowEvent evt) {
            }
            public void windowLostFocus(java.awt.event.WindowEvent evt) {
                hasilEvaluasiWindowLostFocus(evt);
            }
        });

        internalFrame5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(215, 225, 205)), "::[ Hasil Evaluasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame5.setName("internalFrame5"); // NOI18N
        internalFrame5.setLayout(null);

        norawat1.setEditable(false);
        norawat1.setFocusable(false);
        norawat1.setHighlighter(null);
        norawat1.setName("norawat1"); // NOI18N
        norawat1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                norawat1KeyPressed(evt);
            }
        });
        internalFrame5.add(norawat1);
        norawat1.setBounds(80, 50, 150, 23);

        TPasien2.setEditable(false);
        TPasien2.setFocusable(false);
        TPasien2.setHighlighter(null);
        TPasien2.setName("TPasien2"); // NOI18N
        internalFrame5.add(TPasien2);
        TPasien2.setBounds(380, 50, 260, 23);

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel5.setText("Diagnosis GAF :");
        jLabel5.setName("jLabel5"); // NOI18N
        internalFrame5.add(jLabel5);
        jLabel5.setBounds(20, 140, 80, 23);

        TNoRM2.setEditable(false);
        TNoRM2.setFocusable(false);
        TNoRM2.setHighlighter(null);
        TNoRM2.setName("TNoRM2"); // NOI18N
        internalFrame5.add(TNoRM2);
        TNoRM2.setBounds(240, 50, 130, 23);

        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel15.setText("Tanggal dilakukan evaluasi :");
        jLabel15.setName("jLabel15"); // NOI18N
        internalFrame5.add(jLabel15);
        jLabel15.setBounds(400, 80, 140, 23);

        BtnCloseIn1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseIn1.setMnemonic('U');
        BtnCloseIn1.setText("Tutup");
        BtnCloseIn1.setToolTipText("Alt+U");
        BtnCloseIn1.setName("BtnCloseIn1"); // NOI18N
        BtnCloseIn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseIn1ActionPerformed(evt);
            }
        });
        BtnCloseIn1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCloseIn1KeyPressed(evt);
            }
        });
        internalFrame5.add(BtnCloseIn1);
        BtnCloseIn1.setBounds(560, 440, 100, 30);

        jLabel22.setText("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel22.setName("jLabel22"); // NOI18N
        internalFrame5.add(jLabel22);
        jLabel22.setBounds(0, 410, 850, 14);

        BtnSimpan2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan2.setMnemonic('S');
        BtnSimpan2.setText("Simpan");
        BtnSimpan2.setToolTipText("Alt+S");
        BtnSimpan2.setName("BtnSimpan2"); // NOI18N
        BtnSimpan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpan2ActionPerformed(evt);
            }
        });
        BtnSimpan2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpan2KeyPressed(evt);
            }
        });
        internalFrame5.add(BtnSimpan2);
        BtnSimpan2.setBounds(20, 440, 100, 30);

        BtnBatal2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal2.setMnemonic('B');
        BtnBatal2.setText("Batal");
        BtnBatal2.setToolTipText("Alt+B");
        BtnBatal2.setName("BtnBatal2"); // NOI18N
        BtnBatal2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatal2ActionPerformed(evt);
            }
        });
        BtnBatal2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatal2KeyPressed(evt);
            }
        });
        internalFrame5.add(BtnBatal2);
        BtnBatal2.setBounds(120, 440, 100, 30);

        scrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane7.setName("scrollPane7"); // NOI18N

        kesimpulan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        kesimpulan.setColumns(20);
        kesimpulan.setRows(5);
        kesimpulan.setName("kesimpulan"); // NOI18N
        kesimpulan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kesimpulanKeyPressed(evt);
            }
        });
        scrollPane7.setViewportView(kesimpulan);

        internalFrame5.add(scrollPane7);
        scrollPane7.setBounds(20, 190, 620, 40);

        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel30.setText("Kesimpulan :");
        jLabel30.setName("jLabel30"); // NOI18N
        internalFrame5.add(jLabel30);
        jLabel30.setBounds(20, 170, 120, 23);

        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel31.setText("Nilai Akhir GAF :");
        jLabel31.setName("jLabel31"); // NOI18N
        internalFrame5.add(jLabel31);
        jLabel31.setBounds(20, 230, 120, 23);

        scrollPane9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane9.setName("scrollPane9"); // NOI18N

        finalGaf.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        finalGaf.setColumns(20);
        finalGaf.setRows(5);
        finalGaf.setName("finalGaf"); // NOI18N
        finalGaf.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                finalGafKeyPressed(evt);
            }
        });
        scrollPane9.setViewportView(finalGaf);

        internalFrame5.add(scrollPane9);
        scrollPane9.setBounds(20, 250, 400, 40);

        jLabel9.setText("No.Rawat :");
        jLabel9.setName("jLabel9"); // NOI18N
        internalFrame5.add(jLabel9);
        jLabel9.setBounds(0, 50, 72, 23);

        gaf3.setEditable(false);
        gaf3.setFocusable(false);
        gaf3.setHighlighter(null);
        gaf3.setName("gaf3"); // NOI18N
        gaf3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gaf3ActionPerformed(evt);
            }
        });
        internalFrame5.add(gaf3);
        gaf3.setBounds(110, 140, 269, 23);

        tanggalTindakan2.setForeground(new java.awt.Color(50, 70, 50));
        tanggalTindakan2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
        tanggalTindakan2.setDisplayFormat("dd-MM-yyyy");
        tanggalTindakan2.setName("tanggalTindakan2"); // NOI18N
        tanggalTindakan2.setOpaque(false);
        tanggalTindakan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tanggalTindakan2Assesment(evt);
            }
        });
        tanggalTindakan2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tanggalTindakan2KeyPressed(evt);
            }
        });
        internalFrame5.add(tanggalTindakan2);
        tanggalTindakan2.setBounds(540, 80, 90, 23);

        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel12.setText("Pendidikan :");
        jLabel12.setName("jLabel12"); // NOI18N
        internalFrame5.add(jLabel12);
        jLabel12.setBounds(20, 80, 60, 23);

        pendidikan.setEditable(false);
        pendidikan.setFocusable(false);
        pendidikan.setHighlighter(null);
        pendidikan.setName("pendidikan"); // NOI18N
        pendidikan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pendidikanActionPerformed(evt);
            }
        });
        internalFrame5.add(pendidikan);
        pendidikan.setBounds(110, 80, 269, 23);

        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel13.setText("Kelas Vokasional :");
        jLabel13.setName("jLabel13"); // NOI18N
        internalFrame5.add(jLabel13);
        jLabel13.setBounds(20, 110, 90, 23);

        vokasional.setEditable(false);
        vokasional.setFocusable(false);
        vokasional.setHighlighter(null);
        vokasional.setName("vokasional"); // NOI18N
        vokasional.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vokasionalActionPerformed(evt);
            }
        });
        internalFrame5.add(vokasional);
        vokasional.setBounds(110, 110, 269, 23);

        scrollPane10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane10.setName("scrollPane10"); // NOI18N

        rekomendasiEvaluasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        rekomendasiEvaluasi.setColumns(20);
        rekomendasiEvaluasi.setRows(5);
        rekomendasiEvaluasi.setName("rekomendasiEvaluasi"); // NOI18N
        rekomendasiEvaluasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                rekomendasiEvaluasiKeyPressed(evt);
            }
        });
        scrollPane10.setViewportView(rekomendasiEvaluasi);

        internalFrame5.add(scrollPane10);
        scrollPane10.setBounds(20, 310, 620, 40);

        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel32.setText("Rekomendasi :");
        jLabel32.setName("jLabel32"); // NOI18N
        internalFrame5.add(jLabel32);
        jLabel32.setBounds(20, 290, 120, 23);

        label15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label15.setText("Dokter :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        internalFrame5.add(label15);
        label15.setBounds(20, 20, 50, 23);

        KdDokter1.setEditable(false);
        KdDokter1.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        KdDokter1.setName("KdDokter1"); // NOI18N
        KdDokter1.setPreferredSize(new java.awt.Dimension(80, 23));
        internalFrame5.add(KdDokter1);
        KdDokter1.setBounds(60, 20, 90, 23);

        NmDokter1.setEditable(false);
        NmDokter1.setName("NmDokter1"); // NOI18N
        NmDokter1.setPreferredSize(new java.awt.Dimension(207, 23));
        internalFrame5.add(NmDokter1);
        NmDokter1.setBounds(150, 20, 180, 23);

        BtnDokter1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter1.setMnemonic('2');
        BtnDokter1.setToolTipText("Alt+2");
        BtnDokter1.setName("BtnDokter1"); // NOI18N
        BtnDokter1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokter1ActionPerformed(evt);
            }
        });
        BtnDokter1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDokter1KeyPressed(evt);
            }
        });
        internalFrame5.add(BtnDokter1);
        BtnDokter1.setBounds(330, 20, 28, 23);

        BtnEdit1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit1.setMnemonic('G');
        BtnEdit1.setText("Ganti");
        BtnEdit1.setToolTipText("Alt+G");
        BtnEdit1.setName("BtnEdit1"); // NOI18N
        BtnEdit1.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEdit1ActionPerformed(evt);
            }
        });
        BtnEdit1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEdit1KeyPressed(evt);
            }
        });
        internalFrame5.add(BtnEdit1);
        BtnEdit1.setBounds(230, 440, 100, 30);

        hasilEvaluasi.getContentPane().add(internalFrame5, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[Penilaian Awal Rehabilitasi Psikososial ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(870, 1063));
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
        label14.setBounds(0, 40, 70, 23);

        KdDokter.setEditable(false);
        KdDokter.setName("KdDokter"); // NOI18N
        KdDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdDokter);
        KdDokter.setBounds(74, 40, 90, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(166, 40, 180, 23);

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
        BtnDokter.setBounds(348, 40, 28, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(580, 10, 60, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(644, 10, 80, 23);

        Jk.setEditable(false);
        Jk.setHighlighter(null);
        Jk.setName("Jk"); // NOI18N
        FormInput.add(Jk);
        Jk.setBounds(774, 10, 80, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        jLabel11.setText("J.K. :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(740, 10, 30, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        riwayatPenyakitDahulu.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        riwayatPenyakitDahulu.setColumns(20);
        riwayatPenyakitDahulu.setRows(5);
        riwayatPenyakitDahulu.setName("riwayatPenyakitDahulu"); // NOI18N
        riwayatPenyakitDahulu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                riwayatPenyakitDahuluKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(riwayatPenyakitDahulu);

        FormInput.add(scrollPane1);
        scrollPane1.setBounds(30, 230, 830, 73);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 70, 880, 1);

        jLabel99.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel99.setText("I. Tanggal / Jam dilakukan Assement Awal :");
        jLabel99.setName("jLabel99"); // NOI18N
        FormInput.add(jLabel99);
        jLabel99.setBounds(10, 80, 210, 23);

        jLabel95.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel95.setText("II. Riwayat Penyakit Sekarang");
        jLabel95.setName("jLabel95"); // NOI18N
        FormInput.add(jLabel95);
        jLabel95.setBounds(10, 110, 180, 23);

        jSeparator13.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator13.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator13.setName("jSeparator13"); // NOI18N
        FormInput.add(jSeparator13);
        jSeparator13.setBounds(0, 300, 880, 1);

        jLabel94.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel94.setText("III. Riwayat Penyakit Dahulu");
        jLabel94.setName("jLabel94"); // NOI18N
        FormInput.add(jLabel94);
        jLabel94.setBounds(10, 210, 150, 23);

        jLabel106.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel106.setText("V. Pemeriksaan Penunjang");
        jLabel106.setName("jLabel106"); // NOI18N
        FormInput.add(jLabel106);
        jLabel106.setBounds(10, 410, 190, 23);

        jLabel82.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel82.setText("b. PANSS-EC");
        jLabel82.setName("jLabel82"); // NOI18N
        FormInput.add(jLabel82);
        jLabel82.setBounds(160, 430, 100, 23);

        scrollPane15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane15.setName("scrollPane15"); // NOI18N

        pemeriksaanPanssEc.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pemeriksaanPanssEc.setColumns(20);
        pemeriksaanPanssEc.setRows(3);
        pemeriksaanPanssEc.setName("pemeriksaanPanssEc"); // NOI18N
        pemeriksaanPanssEc.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pemeriksaanPanssEcKeyPressed(evt);
            }
        });
        scrollPane15.setViewportView(pemeriksaanPanssEc);

        FormInput.add(scrollPane15);
        scrollPane15.setBounds(160, 450, 100, 30);

        jLabel107.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel107.setText("VI. Diagnosis");
        jLabel107.setName("jLabel107"); // NOI18N
        FormInput.add(jLabel107);
        jLabel107.setBounds(10, 490, 230, 23);

        jLabel108.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel108.setText("GAF :");
        jLabel108.setName("jLabel108"); // NOI18N
        FormInput.add(jLabel108);
        jLabel108.setBounds(30, 560, 190, 20);

        scrollPane20.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane20.setName("scrollPane20"); // NOI18N

        diagnosisGaf.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        diagnosisGaf.setColumns(20);
        diagnosisGaf.setRows(3);
        diagnosisGaf.setName("diagnosisGaf"); // NOI18N
        diagnosisGaf.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                diagnosisGafKeyPressed(evt);
            }
        });
        scrollPane20.setViewportView(diagnosisGaf);

        FormInput.add(scrollPane20);
        scrollPane20.setBounds(30, 580, 400, 43);

        jSeparator18.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator18.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator18.setName("jSeparator18"); // NOI18N
        FormInput.add(jSeparator18);
        jSeparator18.setBounds(0, 970, 880, 1);

        jLabel110.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel110.setText("VII.Rekomendasi");
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(10, 630, 190, 23);

        scrollPane14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane14.setName("scrollPane14"); // NOI18N

        rekomendasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        rekomendasi.setColumns(20);
        rekomendasi.setRows(5);
        rekomendasi.setName("rekomendasi"); // NOI18N
        rekomendasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                rekomendasiKeyPressed(evt);
            }
        });
        scrollPane14.setViewportView(rekomendasi);

        FormInput.add(scrollPane14);
        scrollPane14.setBounds(30, 650, 830, 63);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        riwayatPenyakitSekarang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        riwayatPenyakitSekarang.setColumns(20);
        riwayatPenyakitSekarang.setRows(5);
        riwayatPenyakitSekarang.setName("riwayatPenyakitSekarang"); // NOI18N
        riwayatPenyakitSekarang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                riwayatPenyakitSekarangKeyPressed(evt);
            }
        });
        scrollPane3.setViewportView(riwayatPenyakitSekarang);

        FormInput.add(scrollPane3);
        scrollPane3.setBounds(30, 130, 830, 73);

        jLabel96.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel96.setText("IV. Gejala Psikiatri yang menonjol");
        jLabel96.setName("jLabel96"); // NOI18N
        FormInput.add(jLabel96);
        jLabel96.setBounds(10, 310, 180, 23);

        scrollPane8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane8.setName("scrollPane8"); // NOI18N

        gejalaPsikiatriMenonjol.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        gejalaPsikiatriMenonjol.setColumns(20);
        gejalaPsikiatriMenonjol.setRows(5);
        gejalaPsikiatriMenonjol.setName("gejalaPsikiatriMenonjol"); // NOI18N
        gejalaPsikiatriMenonjol.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                gejalaPsikiatriMenonjolKeyPressed(evt);
            }
        });
        scrollPane8.setViewportView(gejalaPsikiatriMenonjol);

        FormInput.add(scrollPane8);
        scrollPane8.setBounds(30, 330, 830, 73);

        jLabel83.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel83.setText("a. MMSE");
        jLabel83.setName("jLabel83"); // NOI18N
        FormInput.add(jLabel83);
        jLabel83.setBounds(30, 430, 150, 23);

        scrollPane18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane18.setName("scrollPane18"); // NOI18N

        pemeriksaanMMSE.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pemeriksaanMMSE.setColumns(20);
        pemeriksaanMMSE.setRows(3);
        pemeriksaanMMSE.setName("pemeriksaanMMSE"); // NOI18N
        pemeriksaanMMSE.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pemeriksaanMMSEKeyPressed(evt);
            }
        });
        scrollPane18.setViewportView(pemeriksaanMMSE);

        FormInput.add(scrollPane18);
        scrollPane18.setBounds(30, 450, 100, 30);

        jLabel84.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel84.setText("c. Intelegensi Umum");
        jLabel84.setName("jLabel84"); // NOI18N
        FormInput.add(jLabel84);
        jLabel84.setBounds(290, 430, 100, 23);

        scrollPane21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane21.setName("scrollPane21"); // NOI18N

        pemeriksaanIq.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pemeriksaanIq.setColumns(20);
        pemeriksaanIq.setRows(3);
        pemeriksaanIq.setName("pemeriksaanIq"); // NOI18N
        pemeriksaanIq.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pemeriksaanIqKeyPressed(evt);
            }
        });
        scrollPane21.setViewportView(pemeriksaanIq);

        FormInput.add(scrollPane21);
        scrollPane21.setBounds(290, 450, 100, 30);

        scrollPane22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane22.setName("scrollPane22"); // NOI18N

        pemeriksaanSeleksi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pemeriksaanSeleksi.setColumns(20);
        pemeriksaanSeleksi.setRows(3);
        pemeriksaanSeleksi.setName("pemeriksaanSeleksi"); // NOI18N
        pemeriksaanSeleksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pemeriksaanSeleksiKeyPressed(evt);
            }
        });
        scrollPane22.setViewportView(pemeriksaanSeleksi);

        FormInput.add(scrollPane22);
        scrollPane22.setBounds(420, 450, 100, 30);

        jLabel86.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel86.setText("d. Seleksi");
        jLabel86.setName("jLabel86"); // NOI18N
        FormInput.add(jLabel86);
        jLabel86.setBounds(420, 430, 150, 23);

        scrollPane23.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane23.setName("scrollPane23"); // NOI18N

        diagnosis.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        diagnosis.setColumns(20);
        diagnosis.setRows(3);
        diagnosis.setName("diagnosis"); // NOI18N
        diagnosis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                diagnosisKeyPressed(evt);
            }
        });
        scrollPane23.setViewportView(diagnosis);

        FormInput.add(scrollPane23);
        scrollPane23.setBounds(30, 510, 400, 43);

        DTPTgl.setForeground(new java.awt.Color(50, 70, 50));
        DTPTgl.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
        DTPTgl.setDisplayFormat("dd-MM-yyyy");
        DTPTgl.setName("DTPTgl"); // NOI18N
        DTPTgl.setOpaque(false);
        DTPTgl.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPTglKeyPressed(evt);
            }
        });
        FormInput.add(DTPTgl);
        DTPTgl.setBounds(230, 80, 90, 23);

        cmbJam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        cmbJam.setName("cmbJam"); // NOI18N
        cmbJam.setPreferredSize(new java.awt.Dimension(55, 28));
        cmbJam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbJamKeyPressed(evt);
            }
        });
        FormInput.add(cmbJam);
        cmbJam.setBounds(330, 80, 62, 23);

        cmbMnt.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        cmbMnt.setName("cmbMnt"); // NOI18N
        cmbMnt.setPreferredSize(new java.awt.Dimension(55, 28));
        cmbMnt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbMntKeyPressed(evt);
            }
        });
        FormInput.add(cmbMnt);
        cmbMnt.setBounds(390, 80, 62, 23);

        cmbDtk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        cmbDtk.setName("cmbDtk"); // NOI18N
        cmbDtk.setPreferredSize(new java.awt.Dimension(55, 28));
        cmbDtk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbDtkKeyPressed(evt);
            }
        });
        FormInput.add(cmbDtk);
        cmbDtk.setBounds(460, 80, 62, 23);

        ChkJln.setBorder(null);
        ChkJln.setSelected(true);
        ChkJln.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkJln.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkJln.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkJln.setName("ChkJln"); // NOI18N
        ChkJln.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkJlnActionPerformed(evt);
            }
        });
        FormInput.add(ChkJln);
        ChkJln.setBounds(520, 80, 23, 23);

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
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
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

        internalFrame8.setBorder(null);
        internalFrame8.setName("internalFrame8"); // NOI18N
        internalFrame8.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);
        Scroll2.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat2.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat2.setComponentPopupMenu(jPopupMenu1);
        tbObat2.setName("tbObat2"); // NOI18N
        tbObat2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObat2MouseClicked(evt);
            }
        });
        tbObat2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObat2KeyPressed(evt);
            }
        });
        Scroll2.setViewportView(tbObat2);

        internalFrame8.add(Scroll2, java.awt.BorderLayout.CENTER);

        panelGlass11.setName("panelGlass11"); // NOI18N
        panelGlass11.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass11.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel35.setText("Tgl.Asuhan :");
        jLabel35.setName("jLabel35"); // NOI18N
        jLabel35.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass11.add(jLabel35);

        DTPCari5.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
        DTPCari5.setDisplayFormat("dd-MM-yyyy");
        DTPCari5.setName("DTPCari5"); // NOI18N
        DTPCari5.setOpaque(false);
        DTPCari5.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass11.add(DTPCari5);

        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel36.setText("s.d.");
        jLabel36.setName("jLabel36"); // NOI18N
        jLabel36.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass11.add(jLabel36);

        DTPCari6.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
        DTPCari6.setDisplayFormat("dd-MM-yyyy");
        DTPCari6.setName("DTPCari6"); // NOI18N
        DTPCari6.setOpaque(false);
        DTPCari6.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass11.add(DTPCari6);

        jLabel37.setText("Key Word :");
        jLabel37.setName("jLabel37"); // NOI18N
        jLabel37.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass11.add(jLabel37);

        TCari2.setName("TCari2"); // NOI18N
        TCari2.setPreferredSize(new java.awt.Dimension(195, 23));
        TCari2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCari2KeyPressed(evt);
            }
        });
        panelGlass11.add(TCari2);

        BtnCari2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari2.setMnemonic('3');
        BtnCari2.setToolTipText("Alt+3");
        BtnCari2.setName("BtnCari2"); // NOI18N
        BtnCari2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari2ActionPerformed(evt);
            }
        });
        BtnCari2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCari2KeyPressed(evt);
            }
        });
        panelGlass11.add(BtnCari2);

        jLabel38.setText("Record :");
        jLabel38.setName("jLabel38"); // NOI18N
        jLabel38.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass11.add(jLabel38);

        LCount2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount2.setText("0");
        LCount2.setName("LCount2"); // NOI18N
        LCount2.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass11.add(LCount2);

        internalFrame8.add(panelGlass11, java.awt.BorderLayout.PAGE_END);

        TabRawat.addTab("Data Pengiriman", internalFrame8);

        internalFrame9.setBorder(null);
        internalFrame9.setName("internalFrame9"); // NOI18N
        internalFrame9.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setOpaque(true);
        Scroll3.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat3.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat3.setComponentPopupMenu(jPopupMenu1);
        tbObat3.setName("tbObat3"); // NOI18N
        tbObat3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObat3MouseClicked(evt);
            }
        });
        tbObat3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObat3KeyPressed(evt);
            }
        });
        Scroll3.setViewportView(tbObat3);

        internalFrame9.add(Scroll3, java.awt.BorderLayout.CENTER);

        panelGlass12.setName("panelGlass12"); // NOI18N
        panelGlass12.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass12.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel39.setText("Tgl.Asuhan :");
        jLabel39.setName("jLabel39"); // NOI18N
        jLabel39.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass12.add(jLabel39);

        DTPCari7.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari7.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
        DTPCari7.setDisplayFormat("dd-MM-yyyy");
        DTPCari7.setName("DTPCari7"); // NOI18N
        DTPCari7.setOpaque(false);
        DTPCari7.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass12.add(DTPCari7);

        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel40.setText("s.d.");
        jLabel40.setName("jLabel40"); // NOI18N
        jLabel40.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass12.add(jLabel40);

        DTPCari8.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari8.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2025" }));
        DTPCari8.setDisplayFormat("dd-MM-yyyy");
        DTPCari8.setName("DTPCari8"); // NOI18N
        DTPCari8.setOpaque(false);
        DTPCari8.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass12.add(DTPCari8);

        jLabel41.setText("Key Word :");
        jLabel41.setName("jLabel41"); // NOI18N
        jLabel41.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass12.add(jLabel41);

        TCari3.setName("TCari3"); // NOI18N
        TCari3.setPreferredSize(new java.awt.Dimension(195, 23));
        TCari3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCari3KeyPressed(evt);
            }
        });
        panelGlass12.add(TCari3);

        BtnCari3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari3.setMnemonic('3');
        BtnCari3.setToolTipText("Alt+3");
        BtnCari3.setName("BtnCari3"); // NOI18N
        BtnCari3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari3ActionPerformed(evt);
            }
        });
        BtnCari3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCari3KeyPressed(evt);
            }
        });
        panelGlass12.add(BtnCari3);

        jLabel42.setText("Record :");
        jLabel42.setName("jLabel42"); // NOI18N
        jLabel42.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass12.add(jLabel42);

        LCount3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount3.setText("0");
        LCount3.setName("LCount3"); // NOI18N
        LCount3.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass12.add(LCount3);

        internalFrame9.add(panelGlass12, java.awt.BorderLayout.PAGE_END);

        TabRawat.addTab("Hasil Evaluasi", internalFrame9);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);
        internalFrame1.getAccessibleContext().setAccessibleName("::[ Penilaian Awal Rehabilitasi Psikososial ]::");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
//            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
//            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
//            BtnKeluar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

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

//    private void MenusKlik(){
//        int selectedIndex = TabRawat.getSelectedIndex();
//        if(selectedIndex==0){
////            tampil();
//            MnPenilaianMedis.setEnabled(true);
//            pengirimanRehabSos.setEnabled(true);
//            hasilRehabilitasi.setEnabled(false);
//            hasilEvaluasiRehab.setEnabled(false);
//        }else if ((selectedIndex==1)) {
////            tampil();
//            tampil3();
//            pengirimanRehabSos.setEnabled(true);
//            hasilRehabilitasi.setEnabled(true);
//            hasilEvaluasiRehab.setEnabled(true);
//        }else if ((selectedIndex==2)) {
//            tampil2();
//            MnPenilaianMedis.setEnabled(false);
//            pengirimanRehabSos.setEnabled(false);
//            hasilRehabilitasi.setEnabled(false);
//            hasilEvaluasiRehab.setEnabled(true);
//        }else if ((selectedIndex==3)) {
////            tampil();
//            tampil3();
//            pengirimanRehabSos.setEnabled(false);
//            hasilRehabilitasi.setEnabled(false);
//            hasilEvaluasiRehab.setEnabled(false);
//        }
//}
    
    private void MenusKlik(){
        int selectedIndex = TabRawat.getSelectedIndex();
        if(selectedIndex==1){
            pengirimanRehabSos.setEnabled(true);
            hasilRehabilitasi.setEnabled(true);
            hasilEvaluasiRehab.setEnabled(true);
            tampil();
        } else if ((selectedIndex==2) || (selectedIndex==3)) {
            tampil();
            pengirimanRehabSos.setEnabled(false);
            hasilRehabilitasi.setEnabled(false);
            hasilEvaluasiRehab.setEnabled(false);
        }else if ((selectedIndex==3) || (selectedIndex==3)) {
            tampil();
            pengirimanRehabSos.setEnabled(false);
            hasilRehabilitasi.setEnabled(false);
            hasilEvaluasiRehab.setEnabled(false);
        }
}
    
    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
MenusKlik();
    }//GEN-LAST:event_TabRawatMouseClicked

    private void MnPenilaianMedisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianMedisActionPerformed
//    JOptionPane.showMessageDialog(this, "Fitur cetak dalam tahap pengembangan.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
int selectedIndex = TabRawat.getSelectedIndex();

if (selectedIndex == 1) {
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
            Valid.MyReportqry("rptCetakPenilaianAwalRehabsos.jasper","report","::[ Laporan Penilaian Awal Medis Rawat Jalan Geriatri ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,"+
                        "rehabsos_assesment_awal.*,dokter.nm_dokter,rehabsos_evaluasi.no_rawat as 'eva',rehabsos_evaluasi.kesimpulan,rehabsos_evaluasi.gaf,rehabsos_evaluasi.rekomendasi from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat "+
"left join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat "+
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter "
                      + "LEFT JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat where rehabsos_assesment_awal.no_rawat ='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
        }
else if (selectedIndex == 2) {
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());          
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat2.getValueAt(tbObat2.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat2.getValueAt(tbObat2.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat2.getValueAt(tbObat2.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat2.getValueAt(tbObat2.getSelectedRow(),7).toString())); 
            Valid.MyReportqry("rptCetakPenilaianAwalRehabsosLembarPengiriman.jasper","report","::[ Laporan Penilaian Awal Medis Rawat Jalan Geriatri ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,\n" +
"dokter.nm_dokter,rehabsos_evaluasi.no_rawat as 'eva',\n" +
"rehabsos_pengiriman.* ,rehabsos_assesment_awal.diagnosa\n" +
"from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"right join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter \n" +
"LEFT JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat where rehabsos_assesment_awal.no_rawat ='"+tbObat2.getValueAt(tbObat2.getSelectedRow(),0).toString()+"'",param);
        }
else if (selectedIndex == 3) {
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());          
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat3.getValueAt(tbObat3.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat3.getValueAt(tbObat3.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat3.getValueAt(tbObat3.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat3.getValueAt(tbObat3.getSelectedRow(),7).toString())); 
            Valid.MyReportqry("rptCetakPenilaianAwalRehabsosHasilEvaluasi.jasper","report","::[ Laporan Penilaian Awal Medis Rawat Jalan Geriatri ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,\n" +
"dokter.nm_dokter,rehabsos_evaluasi.*,rehabsos_evaluasi.no_rawat as 'eva',\n" +
"rehabsos_pengiriman.* ,rehabsos_assesment_awal.diagnosa\n" +
"from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"LEFT join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter \n" +
"right JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat where rehabsos_assesment_awal.no_rawat ='"+tbObat3.getValueAt(tbObat3.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void rekomendasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rekomendasiKeyPressed
//        Valid.pindah2(evt,Tindakan,BtnSimpan);
    }//GEN-LAST:event_rekomendasiKeyPressed

    private void diagnosisGafKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_diagnosisGafKeyPressed
//        Valid.pindah2(evt,Diagnosis2,Terapi);
    }//GEN-LAST:event_diagnosisGafKeyPressed

    private void pemeriksaanPanssEcKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pemeriksaanPanssEcKeyPressed
//        Valid.pindah2(evt,PenunjangLain,Diagnosis2);
    }//GEN-LAST:event_pemeriksaanPanssEcKeyPressed

    private void riwayatPenyakitDahuluKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_riwayatPenyakitDahuluKeyPressed
//        Valid.pindah2(evt,Hubungan,RPS);
    }//GEN-LAST:event_riwayatPenyakitDahuluKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{
//            Valid.pindah(evt,TCari,BtnDokter);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void riwayatPenyakitSekarangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_riwayatPenyakitSekarangKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_riwayatPenyakitSekarangKeyPressed

    private void gejalaPsikiatriMenonjolKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_gejalaPsikiatriMenonjolKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_gejalaPsikiatriMenonjolKeyPressed

    private void pemeriksaanMMSEKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pemeriksaanMMSEKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pemeriksaanMMSEKeyPressed

    private void pemeriksaanIqKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pemeriksaanIqKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pemeriksaanIqKeyPressed

    private void pemeriksaanSeleksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pemeriksaanSeleksiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pemeriksaanSeleksiKeyPressed
private DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
private Date date = new Date();
private String now=dateFormat.format(date),kmr="",key="",tglmasuk,jammasuk,kd_pj,
            hariawal="",pilihancetak="",aktifkan_hapus_data_salah="",dpjp="";
    private void pengirimanRehabSosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pengirimanRehabSosActionPerformed
        // TODO add your handling code here:
//         if(tbObat2.getSelectedRow()>-1){
//            JOptionPane.showMessageDialog(this, "Fitur hanya bisa di tab Data Penilaian, anda berada di Data Pengiriman", "Informasi", JOptionPane.INFORMATION_MESSAGE);
//            return;
//         }
//         if(tbObat3.getSelectedRow()>-1){
//            JOptionPane.showMessageDialog(this, "Fitur hanya bisa di tab Data Penilaian, anda berada di Data Pengiriman", "Informasi", JOptionPane.INFORMATION_MESSAGE);
//            return;
//         }
        kirimPasien.setSize(680,440);
        kirimPasien.setLocationRelativeTo(internalFrame1);
            kirimPasien.setVisible(true);
        date = new Date();
            now=dateFormat.format(date);
            norawat.setText(TNoRw.getText());
            TNoRM1.setText(TNoRM.getText());
            TPasien1.setText(TPasien.getText());
            gaf2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
//            tanggalTindakan1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
//            tanggalTindakan1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
//            CmbTahunpindah.setSelectedItem(now.substring(0,4));
//            CmbBlnpindah.setSelectedItem(now.substring(5,7));
//            CmbTglpindah.setSelectedItem(now.substring(8,10));
//            cmbJampindah.setSelectedItem(now.substring(11,13));
//            cmbMntpindah.setSelectedItem(now.substring(14,16));
//            cmbDtkpindah.setSelectedItem(now.substring(17,19));  
//            Rganti3.setSelected(true);
            i=2;
//         kdkamarpindah.setText("");
//            TKdBngsalpindah.setText("");
//            TBangsalpindah.setText("");
//            TJmlHaripindah.setText("1");
//            TTarifpindah.setText("0");
//            ttlbiayapindah.setText("0");
//            date = new Date();
//            now=dateFormat.format(date);
//            CmbTahunpindah.setSelectedItem(now.substring(0,4));
//            CmbBlnpindah.setSelectedItem(now.substring(5,7));
//            CmbTglpindah.setSelectedItem(now.substring(8,10));
//            cmbJampindah.setSelectedItem(now.substring(11,13));
//            cmbMntpindah.setSelectedItem(now.substring(14,16));
//            cmbDtkpindah.setSelectedItem(now.substring(17,19));  
//            Rganti3.setSelected(true);
//            norawat.requestFocus();   
//            WindowPindahKamar.setLocationRelativeTo(internalFrame1);
//            WindowPindahKamar.setVisible(true);
//            lama=Sequel.cariIsiAngka("select lamajam from set_jam_minimal");
//            i=2;
//            isKmr();
//            isjml();
//            
//        if(tabMode.getRowCount()==0){
//            JOptionPane.showMessageDialog(null,"Maaf, data kamar inap pasien sudah habis...!!!!");
////            BtnIn.requestFocus();
//        }else if(norawat.getText().trim().equals("")){
//            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu data inap pasien yang mau pindah dengan menklik data pada table...!!!");
//            tbObat.requestFocus();
//        }else if(TOut.getText().trim().length()>0){
//            JOptionPane.showMessageDialog(null,"Maaf, pasien ini sudah pulang pada tanggal "+TOut.getText()+" ...!!!");
//            emptTeks();
//            tbObat.requestFocus();
//        }else if(Sequel.cariInteger("select count(*) from kamar_inap WHERE kamar_inap.no_rawat= ? "
//                + "AND kamar_inap.tgl_masuk = ? "
//                + "AND kamar_inap.jam_masuk = ? "
//                + "AND kamar_inap.kd_kamar = ? "
//                + "AND kamar_inap.stts_pulang = '-'",
//            tbObat.getValueAt(tbObat.getSelectedRow(), 0).toString(),
//            tbObat.getValueAt(tbObat.getSelectedRow(), 11).toString(),
//            tbObat.getValueAt(tbObat.getSelectedRow(), 12).toString(),
//            tbObat.getValueAt(tbObat.getSelectedRow(), 19).toString())==0){
//            
//            JOptionPane.showMessageDialog(null, "Maaf, Pasien sudah dipindahkan... Silahkan refresh data pasien!!!");
//            tampil();
//        }else if((TOut.getText().length()==0)&&(norawat.getText().length()>0)){ 
//            kdkamarpindah.setText("");
//            TKdBngsalpindah.setText("");
//            TBangsalpindah.setText("");
//            TJmlHaripindah.setText("1");
//            TTarifpindah.setText("0");
//            ttlbiayapindah.setText("0");
//            date = new Date();
//            now=dateFormat.format(date);
//            CmbTahunpindah.setSelectedItem(now.substring(0,4));
//            CmbBlnpindah.setSelectedItem(now.substring(5,7));
//            CmbTglpindah.setSelectedItem(now.substring(8,10));
//            cmbJampindah.setSelectedItem(now.substring(11,13));
//            cmbMntpindah.setSelectedItem(now.substring(14,16));
//            cmbDtkpindah.setSelectedItem(now.substring(17,19));  
//            Rganti3.setSelected(true);
//            norawat.requestFocus();   
//            WindowPindahKamar.setLocationRelativeTo(internalFrame1);
//            WindowPindahKamar.setVisible(true);
//            lama=Sequel.cariIsiAngka("select lamajam from set_jam_minimal");
//            i=2;
//            isKmr();
//            isjml();
//        }
            
//        System.out.println("NiceTry");
    }//GEN-LAST:event_pengirimanRehabSosActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            //            Valid.pindah(evt,rekomendasi,BtnBatal);
        }
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else if(DTPTgl.getSelectedItem().equals("")){
            Valid.textKosong(DTPTgl,"Tanggal Tindakan");
        }else{
            if(Sequel.menyimpantf("rehabsos_assesment_awal","?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",13,new String[]{
                TNoRw.getText(),Valid.SetTgl(DTPTgl.getSelectedItem()+""+ cmbJam.getSelectedItem()+":"+cmbMnt.getSelectedItem()+":"+cmbDtk.getSelectedItem()),riwayatPenyakitSekarang.getText(),riwayatPenyakitDahulu.getText(),gejalaPsikiatriMenonjol.getText(),pemeriksaanMMSE.getText(), pemeriksaanPanssEc.getText(),pemeriksaanIq.getText(),pemeriksaanSeleksi.getText(),
                diagnosisGaf.getText(),rekomendasi.getText(),KdDokter.getText(),diagnosis.getText()

            })==true){
                emptTeks();
            }
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        //Valid.pindah(evt,Edukasi,Hubungan);
    }//GEN-LAST:event_BtnDokterKeyPressed

   
    
    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setAlwaysOnTop(false);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            //            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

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

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
    }//GEN-LAST:event_BtnEditKeyPressed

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

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            //            BtnBatal.requestFocus();
        }else if(tabMode.getRowCount()!=0){
            try{
                htmlContent = new StringBuilder();
                htmlContent.append(
                    "<tr class='isi'>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Lahir</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>J.K.</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Dokter</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Anamnesis</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hubungan</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keluhan Utama</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Riwayat Penyakit Sekarang</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Riwayat Penyakit Dahulu</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Riwayat Penggunakan Obat</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Riwayat Alergi</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kondisi Umum</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TD(mmHg)</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nadi(x/menit)</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Suhu</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>RR(x/menit)</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tulang Belakang</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kepala</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan Kepala</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Thoraks</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan Thoraks</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Abdomen</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan Abdomen</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ekstremitas</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan Ekstremitas</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>In.Kebersihan</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>In.Warna</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>In.Kelembaban</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>In.Gangguan</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lainnya</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kondisi Sosial</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status Psikologis (GDS)</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status Kognitif (MMSE)</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status Nutrisi (MNA)</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Skrinning Risiko Jatuh (OMS)</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status Fungsional (ADL: BARTHEL INDEX)</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laboratorium</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Banding</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permasalahan</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terapi</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tindakan</b></td>"+
                    "<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Edukasi</b></td>"+
                    "</tr>"
                );
                for (i = 0; i < tabMode.getRowCount(); i++) {
                    htmlContent.append(
                        "<tr class='isi'>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,0).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,1).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,2).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,3).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,4).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,5).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,6).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,7).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,8).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,9).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,10).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,11).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,12).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,13).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,14).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,15).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,16).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,17).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,18).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,19).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,20).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,21).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,22).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,23).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,24).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,25).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,26).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,27).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,28).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,29).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,30).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,31).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,32).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,33).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,34).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,35).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,36).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,37).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,38).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,39).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,40).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,41).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,42).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,43).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,44).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,45).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,46).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,47).toString()+"</td>"+
                        "<td valign='top'>"+tbObat.getValueAt(i,48).toString()+"</td>"+
                        "</tr>");
                }
                LoadHTML.setText(
                    "<html>"+
                    "<table width='5400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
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

                File f = new File("DataPenilaianAwalMedisRalanGeriatri.html");
                BufferedWriter bw = new BufferedWriter(new FileWriter(f));
                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                    "<table width='5400px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                    "<tr class='isi2'>"+
                    "<td valign='top' align='center'>"+
                    "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                    akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                    akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                    "<font size='2' face='Tahoma'>DATA PENILAIAN AWAL MEDIS RAWAT JALAN GERIATRI<br><br></font>"+
                    "</td>"+
                    "</tr>"+
                    "</table>")
            );
            bw.close();
            Desktop.getDesktop().browse(f.toURI());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        }
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            //            Valid.pindah(evt, TCari, BtnAll);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampil();
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
    }//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            TCari2.setText("");
            TCari3.setText("");
            tampil();
            tampil2();
            tampil3();
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        TCari2.setText("");
        TCari3.setText("");
        tampil();
        tampil2();
        tampil3();
    }//GEN-LAST:event_BtnAllActionPerformed

    private void norawatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_norawatKeyPressed
//        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
//            Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",TNoRM,norawat.getText());
//            Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",TPasien,TNoRM.getText());
//        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
//            btnRegActionPerformed(null);
//        }else{
//            Valid.pindah(evt,BtnCloseIn,kdkamar);
//        }
    }//GEN-LAST:event_norawatKeyPressed

    private void BtnCloseInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseInActionPerformed
        program.setText("");
        diberikan.setText("");
        akses.setstatus(false);
        kirimPasien.dispose();
        tampil();
        tampil2();
        tampil3();
    }//GEN-LAST:event_BtnCloseInActionPerformed

    private void BtnCloseInKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCloseInKeyPressed
//        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
//            WindowInputKamar.dispose();
//        }else{Valid.pindah(evt, BtnBatal, norawat);}
    }//GEN-LAST:event_BtnCloseInKeyPressed

    private void BtnSimpan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpan1ActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else if(DTPTgl.getSelectedItem().equals("")){
            Valid.textKosong(DTPTgl,"Tanggal Tindakan");
        }else{
            if(Sequel.menyimpantf("rehabsos_pengiriman","?,?,?,?,?,?,?","No.Rawat",7,new String[]{
                norawat.getText(),Valid.SetTgl(DTPTgl.getSelectedItem()+""),cmbStatus.getSelectedItem().toString(),gaf2.getText(),program.getText(),diberikan.getText(),KdDokter.getText()

            })==true){
                emptTeks();
                kirimPasien.dispose();
            }
        }
        tampil();
        tampil2();
        tampil3();
        emptTeks2();
    }//GEN-LAST:event_BtnSimpan1ActionPerformed

    private void BtnSimpan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpan1KeyPressed
//        Valid.pindah(evt,cmbDtk,BtnBatal);
    }//GEN-LAST:event_BtnSimpan1KeyPressed

    private void BtnBatal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatal1ActionPerformed
        if(norawat.isEditable()==true){
            emptTeks();
        }else if(norawat.isEditable()==false){
            emptTeks();
            kirimPasien.dispose();
        }
        tampil();
        tampil2();
        tampil3();
    }//GEN-LAST:event_BtnBatal1ActionPerformed

    private void BtnBatal1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatal1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnCloseIn);}
    }//GEN-LAST:event_BtnBatal1KeyPressed

    private void cmbStatusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbStatusKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbStatusKeyPressed

    private void programKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_programKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_programKeyPressed

    private void diberikanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_diberikanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_diberikanKeyPressed

    private void gaf2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gaf2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gaf2ActionPerformed

    private void tanggalTindakan1Assesment(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tanggalTindakan1Assesment
        // TODO add your handling code here:
    }//GEN-LAST:event_tanggalTindakan1Assesment

    private void tanggalTindakan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tanggalTindakan1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tanggalTindakan1KeyPressed

    private void hasilRehabilitasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hasilRehabilitasiActionPerformed
        // TODO add your handling code here:
//        kirimPasien.setSize(680,440);
//        kirimPasien.setLocationRelativeTo(internalFrame1);
//            kirimPasien.setVisible(true);
//        date = new Date();
//            now=dateFormat.format(date);
//            norawat.setText(TNoRw.getText());
//            TNoRM1.setText(TNoRM.getText());
//            TPasien1.setText(TPasien.getText());
//            gaf2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
//            i=2;
//            
//            if(tbObat2.getSelectedRow()>-1){
//            JOptionPane.showMessageDialog(this, "Fitur hanya bisa di tab Data Penilaian, anda berada di Data Evaluasi", "Informasi", JOptionPane.INFORMATION_MESSAGE);
//            return;
//         }
//         if(tbObat3.getSelectedRow()>-1){
//            JOptionPane.showMessageDialog(this, "Fitur hanya bisa di tab Data Penilaian, anda berada di Data Evaluasi", "Informasi", JOptionPane.INFORMATION_MESSAGE);
//            return;
//         }
             if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
            TCari.requestFocus();
        }else if(TNoRw.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu dengan menklik data pada table...!!!");
            tbObat.requestFocus();
        }else{
//            tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()
            if(tbObat.getSelectedRow()!= -1){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                DlgRehabSos form=new DlgRehabSos(null,false);
                form.isCek();
                form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                form.setLocationRelativeTo(internalFrame1);
                form.setNoRm(TNoRw.getText(),TNoRM.getText(),TPasien.getText(),null,"Ralan");
                form.setVisible(true);
                this.setCursor(Cursor.getDefaultCursor());
            }
        }
    }//GEN-LAST:event_hasilRehabilitasiActionPerformed

    private void hasilEvaluasiRehabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hasilEvaluasiRehabActionPerformed
        // TODO add your handling code here:
//        if(tbObat2.getSelectedRow()>-1){
//            JOptionPane.showMessageDialog(this, "Fitur hanya bisa di tab Data Penilaian, anda berada di Data Evaluasi", "Informasi", JOptionPane.INFORMATION_MESSAGE);
//            return;
//         }
//         if(tbObat3.getSelectedRow()>-1){
//            JOptionPane.showMessageDialog(this, "Fitur hanya bisa di tab Data Penilaian, anda berada di Data Evaluasi", "Informasi", JOptionPane.INFORMATION_MESSAGE);
//            return;
//         }
    hasilEvaluasi.setSize(680, 940);
    hasilEvaluasi.setLocationRelativeTo(internalFrame1);
    hasilEvaluasi.setVisible(true);
    date = new Date();
    now = dateFormat.format(date);
    norawat1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
    KdDokter1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
    NmDokter1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
    TNoRM2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
    TPasien2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());    
    i = 2;

int selectedRow = tbObat.getSelectedRow();
Object kesimpulanObject = tbObat.getValueAt(selectedRow, 20);
Object gafObject = tbObat.getValueAt(selectedRow, 21);
Object rekomendasiObject = tbObat.getValueAt(selectedRow, 22);
boolean isEvaTrue = false; 
Object evaObject = tbObat.getValueAt(selectedRow, 19);

if (selectedRow != -1) {
    Object valueGaf3 = tbObat.getValueAt(selectedRow, 15);
    if (valueGaf3 != null && !valueGaf3.toString().trim().isEmpty()) {
        gaf3.setText(valueGaf3.toString());
    } else {
        gaf3.setText("0"); 
    }
    Object valuePendidikan = tbObat.getValueAt(selectedRow, 17);
    if (valuePendidikan != null && !valuePendidikan.toString().trim().isEmpty()) {
        pendidikan.setText(valuePendidikan.toString());
    } else {
        pendidikan.setText("");
    }
    
    Object valueVokasional = tbObat.getValueAt(selectedRow, 18);
    if (valueVokasional != null 
            ) {
        vokasional.setText(valueVokasional.toString());
    } else {
        javax.swing.JOptionPane.showMessageDialog(null, 
            "Kelas Vokasional mengambil data Program dari lembar Pengiriman Pasien", 
            "Belum Mengisi Lembar Pengiriman", 
            javax.swing.JOptionPane.INFORMATION_MESSAGE);
        vokasional.setText(""); 
    }
    
if (evaObject != null) {
    String evaString = evaObject.toString().trim();
    kesimpulan.setText(kesimpulanObject.toString());
    finalGaf.setText(gafObject.toString());
    rekomendasiEvaluasi.setText(rekomendasiObject.toString());
    isEvaTrue = Boolean.parseBoolean(evaString);
    BtnSimpan2.setVisible(false);
    BtnEdit1.setVisible(true);
}else{
    BtnSimpan2.setVisible(true);
    BtnEdit1.setVisible(false);
}
} else {
     JOptionPane.showMessageDialog(null, "Pilih baris terlebih dahulu.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
}
    }//GEN-LAST:event_hasilEvaluasiRehabActionPerformed

    private void norawat1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_norawat1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_norawat1KeyPressed

    private void BtnCloseIn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseIn1ActionPerformed
        // TODO add your handling code here:
         pendidikan.setText("");
         vokasional.setText("");
         gaf3.setText("");
         kesimpulan.setText("");
         finalGaf.setText("");
        rekomendasiEvaluasi.setText("");
        diagnosis.setText("");
        akses.setstatus(false);
        hasilEvaluasi.dispose();
    }//GEN-LAST:event_BtnCloseIn1ActionPerformed

    private void BtnCloseIn1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCloseIn1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCloseIn1KeyPressed

    private void BtnSimpan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpan2ActionPerformed
        // TODO add your handling code here:
        if(TNoRM2.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(DTPTgl.getSelectedItem().equals("")){
            Valid.textKosong(DTPTgl,"Tanggal Tindakan");
        }else{
            if(Sequel.menyimpantf("rehabsos_evaluasi","?,?,?,?,?,?,?,?,?","No.Rawat",9,new String[]{
                norawat1.getText(),Valid.SetTgl(DTPTgl.getSelectedItem()+""),pendidikan.getText(),vokasional.getText(),gaf3.getText(),kesimpulan.getText(),finalGaf.getText(),rekomendasiEvaluasi.getText(),KdDokter1.getText()

            })){
                emptTeks();
                hasilEvaluasi.dispose();
            }
        }
        tampil();
        tampil2();
        tampil3();
        emptTeks2();
    }//GEN-LAST:event_BtnSimpan2ActionPerformed

    private void BtnSimpan2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpan2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnSimpan2KeyPressed

    private void BtnBatal2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatal2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnBatal2ActionPerformed

    private void BtnBatal2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatal2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnBatal2KeyPressed

    private void kesimpulanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kesimpulanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kesimpulanKeyPressed

    private void finalGafKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_finalGafKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_finalGafKeyPressed

    private void gaf3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gaf3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gaf3ActionPerformed

    private void tanggalTindakan2Assesment(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tanggalTindakan2Assesment
        // TODO add your handling code here:
    }//GEN-LAST:event_tanggalTindakan2Assesment

    private void tanggalTindakan2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tanggalTindakan2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tanggalTindakan2KeyPressed

    private void pendidikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pendidikanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pendidikanActionPerformed

    private void vokasionalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vokasionalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_vokasionalActionPerformed

    private void rekomendasiEvaluasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rekomendasiEvaluasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_rekomendasiEvaluasiKeyPressed

    private void BtnDokter1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokter1ActionPerformed
        // TODO add your handling code here:
         dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setAlwaysOnTop(false);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokter1ActionPerformed

    private void BtnDokter1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokter1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnDokter1KeyPressed

    private void tbObat2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObat2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbObat2MouseClicked

    private void tbObat2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObat2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbObat2KeyPressed

    private void TCari2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCari2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TCari2KeyPressed

    private void BtnCari2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari2ActionPerformed
        // TODO add your handling code here:
//        tampil2();
        if(TabRawat.getSelectedIndex()==1){
            tampil();
        } else if (TabRawat.getSelectedIndex()==2) {
            tampil2();
            pengirimanRehabSos.setEnabled(false);
            hasilRehabilitasi.setEnabled(false);
            hasilEvaluasiRehab.setEnabled(false);
        } else if (TabRawat.getSelectedIndex()==3) {
            tampil3();
            pengirimanRehabSos.setEnabled(false);
            hasilRehabilitasi.setEnabled(false);
            hasilEvaluasiRehab.setEnabled(false);
        }
    }//GEN-LAST:event_BtnCari2ActionPerformed

    private void BtnCari2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCari2KeyPressed

    private void BtnEdit1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEdit1ActionPerformed
        // TODO add your handling code here:
        if(TNoRM2.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(DTPTgl.getSelectedItem().equals("")){
            Valid.textKosong(DTPTgl,"Tanggal Tindakan");
        }else{
            if(Sequel.mengedittf("rehabsos_evaluasi","no_rawat=?",
                    "no_rawat=?,tanggal=?,pend=?,vokasional=?,gaf=?,kesimpulan=?,final_gaf=?,rekomendasi=?,kd_dokter=?,diagnosis=?",9,new String[]{
                norawat1.getText(),Valid.SetTgl(DTPTgl.getSelectedItem()+""),pendidikan.getText(),vokasional.getText(),gaf3.getText(),kesimpulan.getText(),finalGaf.getText(),rekomendasiEvaluasi.getText(),KdDokter1.getText(),diagnosis.getText()

            })==true){
                tampil();
                tampil2();
                tampil3();
                emptTeks2();
                emptTeks();
                hasilEvaluasi.dispose();
            }
        }
        
        
        
    }//GEN-LAST:event_BtnEdit1ActionPerformed

    private void BtnEdit1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEdit1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnEdit1KeyPressed

    private void hasilEvaluasiRehabFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_hasilEvaluasiRehabFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_hasilEvaluasiRehabFocusLost

    private void hasilEvaluasiWindowLostFocus(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_hasilEvaluasiWindowLostFocus
        // TODO add your handling code here:
        tampil();
        tampil2();
        tampil3();
        emptTeks2();
    }//GEN-LAST:event_hasilEvaluasiWindowLostFocus

    private void diagnosisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_diagnosisKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_diagnosisKeyPressed

    private void tbObat3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObat3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbObat3MouseClicked

    private void tbObat3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObat3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbObat3KeyPressed

    private void TCari3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCari3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TCari3KeyPressed

    private void BtnCari3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari3ActionPerformed
        // TODO add your handling code here:
        tampil3();
    }//GEN-LAST:event_BtnCari3ActionPerformed

    private void BtnCari3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCari3KeyPressed

    private void jPopupMenu1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPopupMenu1MouseClicked
        // TODO add your handling code here:
        
    }//GEN-LAST:event_jPopupMenu1MouseClicked

    private void DTPTglKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPTglKeyPressed
//        Valid.pindah(evt,TCariTindakan,cmbJam);
    }//GEN-LAST:event_DTPTglKeyPressed

    private void cmbJamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbJamKeyPressed
        Valid.pindah(evt,DTPTgl,cmbMnt);
    }//GEN-LAST:event_cmbJamKeyPressed

    private void cmbMntKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbMntKeyPressed
        Valid.pindah(evt,cmbJam,cmbDtk);
    }//GEN-LAST:event_cmbMntKeyPressed

    private void cmbDtkKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbDtkKeyPressed
//        Valid.pindah(evt,cmbMnt,BtnSimpanTindakan);
    }//GEN-LAST:event_cmbDtkKeyPressed

    private void ChkJlnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkJlnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ChkJlnActionPerformed

    private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            @Override
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";
                // Membuat Date
                //Date dt = new Date();
                Date now = Calendar.getInstance().getTime();

                // Mengambil nilaj JAM, MENIT, dan DETIK Sekarang
                if(ChkJln.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkJln.isSelected()==false){
                    nilai_jam =cmbJam.getSelectedIndex();
                    nilai_menit =cmbMnt.getSelectedIndex();
                    nilai_detik =cmbDtk.getSelectedIndex();
                }

                // Jika nilai JAM lebih kecil dari 10 (hanya 1 digit)
                if (nilai_jam <= 9) {
                    // Tambahkan "0" didepannya
                    nol_jam = "0";
                }
                // Jika nilai MENIT lebih kecil dari 10 (hanya 1 digit)
                if (nilai_menit <= 9) {
                    // Tambahkan "0" didepannya
                    nol_menit = "0";
                }
                // Jika nilai DETIK lebih kecil dari 10 (hanya 1 digit)
                if (nilai_detik <= 9) {
                    // Tambahkan "0" didepannya
                    nol_detik = "0";
                }
                // Membuat String JAM, MENIT, DETIK
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                // Menampilkan pada Layar
                //tampil_jam.setText("  " + jam + " : " + menit + " : " + detik + "  ");
                cmbJam.setSelectedItem(jam);
                cmbMnt.setSelectedItem(menit);
                cmbDtk.setSelectedItem(detik);
            }
        };
        // Timer
        new Timer(1000, taskPerformer).start();
    }
    /**
    * @param args the command line arguments
    */
//    public static void main(String args[]) {
//        java.awt.EventQueue.invokeLater(() -> {
//            RMPenilaianAwalRehabSos dialog = new RMPenilaianAwalRehabSos(new javax.swing.JFrame(), true);
//            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
//                @Override
//                public void windowClosing(java.awt.event.WindowEvent e) {
//                    System.exit(0);
//                }
//            });
//            dialog.setVisible(true);
//        });
//    }
    

    
//    JButton btnTampilkanDialog = new JButton("Tampilkan Dialog");
     
            


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnBatal1;
    private widget.Button BtnBatal2;
    private widget.Button BtnCari;
    private widget.Button BtnCari2;
    private widget.Button BtnCari3;
    private widget.Button BtnCloseIn;
    private widget.Button BtnCloseIn1;
    private widget.Button BtnDokter;
    private widget.Button BtnDokter1;
    private widget.Button BtnEdit;
    private widget.Button BtnEdit1;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpan1;
    private widget.Button BtnSimpan2;
    private widget.CekBox ChkJln;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.Tanggal DTPCari5;
    private widget.Tanggal DTPCari6;
    private widget.Tanggal DTPCari7;
    private widget.Tanggal DTPCari8;
    private widget.Tanggal DTPTgl;
    private widget.PanelBiasa FormInput;
    private widget.TextBox Jk;
    private widget.TextBox KdDokter;
    private widget.TextBox KdDokter1;
    private widget.Label LCount;
    private widget.Label LCount2;
    private widget.Label LCount3;
    private widget.editorpane LoadHTML;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private widget.TextBox NmDokter;
    private widget.TextBox NmDokter1;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.ScrollPane Scroll3;
    private widget.TextBox TCari;
    private widget.TextBox TCari2;
    private widget.TextBox TCari3;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRM1;
    private widget.TextBox TNoRM2;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TextBox TPasien1;
    private widget.TextBox TPasien2;
    private javax.swing.JTabbedPane TabRawat;
    private widget.TextBox TglLahir;
    private widget.ComboBox cmbDtk;
    private widget.ComboBox cmbJam;
    private widget.ComboBox cmbMnt;
    private widget.ComboBox cmbStatus;
    private widget.TextArea diagnosis;
    private widget.TextArea diagnosisGaf;
    private widget.TextArea diberikan;
    private widget.TextArea finalGaf;
    private widget.TextBox gaf2;
    private widget.TextBox gaf3;
    private widget.TextArea gejalaPsikiatriMenonjol;
    private javax.swing.JDialog hasilEvaluasi;
    private javax.swing.JMenuItem hasilEvaluasiRehab;
    private javax.swing.JMenuItem hasilRehabilitasi;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame4;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel106;
    private widget.Label jLabel107;
    private widget.Label jLabel108;
    private widget.Label jLabel11;
    private widget.Label jLabel110;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel28;
    private widget.Label jLabel3;
    private widget.Label jLabel30;
    private widget.Label jLabel31;
    private widget.Label jLabel32;
    private widget.Label jLabel35;
    private widget.Label jLabel36;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel39;
    private widget.Label jLabel4;
    private widget.Label jLabel40;
    private widget.Label jLabel41;
    private widget.Label jLabel42;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel82;
    private widget.Label jLabel83;
    private widget.Label jLabel84;
    private widget.Label jLabel86;
    private widget.Label jLabel9;
    private widget.Label jLabel94;
    private widget.Label jLabel95;
    private widget.Label jLabel96;
    private widget.Label jLabel99;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator13;
    private javax.swing.JSeparator jSeparator18;
    private widget.TextArea kesimpulan;
    private javax.swing.JDialog kirimPasien;
    private widget.Label label14;
    private widget.Label label15;
    private widget.TextBox norawat;
    private widget.TextBox norawat1;
    private widget.panelisi panelGlass11;
    private widget.panelisi panelGlass12;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.TextArea pemeriksaanIq;
    private widget.TextArea pemeriksaanMMSE;
    private widget.TextArea pemeriksaanPanssEc;
    private widget.TextArea pemeriksaanSeleksi;
    private widget.TextBox pendidikan;
    private javax.swing.JMenuItem pengirimanRehabSos;
    private widget.TextArea program;
    private widget.TextArea rekomendasi;
    private widget.TextArea rekomendasiEvaluasi;
    private widget.TextArea riwayatPenyakitDahulu;
    private widget.TextArea riwayatPenyakitSekarang;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane10;
    private widget.ScrollPane scrollPane14;
    private widget.ScrollPane scrollPane15;
    private widget.ScrollPane scrollPane18;
    private widget.ScrollPane scrollPane20;
    private widget.ScrollPane scrollPane21;
    private widget.ScrollPane scrollPane22;
    private widget.ScrollPane scrollPane23;
    private widget.ScrollPane scrollPane3;
    private widget.ScrollPane scrollPane5;
    private widget.ScrollPane scrollPane6;
    private widget.ScrollPane scrollPane7;
    private widget.ScrollPane scrollPane8;
    private widget.ScrollPane scrollPane9;
    private widget.Tanggal tanggalTindakan1;
    private widget.Tanggal tanggalTindakan2;
    private widget.Table tbObat;
    private widget.Table tbObat2;
    private widget.Table tbObat3;
    private widget.TextBox vokasional;
    // End of variables declaration//GEN-END:variables


    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,"+
                        "rehabsos_assesment_awal.*,dokter.nm_dokter,rehabsos_evaluasi.no_rawat as 'eva',rehabsos_evaluasi.kesimpulan,rehabsos_evaluasi.gaf,rehabsos_evaluasi.rekomendasi from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat "+
"left join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat "+
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter "
                      + "LEFT JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat where "+
                        "rehabsos_assesment_awal.tanggal between ? and ? order by rehabsos_assesment_awal.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,"+
                        "rehabsos_assesment_awal.*,dokter.nm_dokter,rehabsos_evaluasi.no_rawat as 'eva',rehabsos_evaluasi.kesimpulan,rehabsos_evaluasi.gaf,rehabsos_evaluasi.rekomendasi from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat "+
"left join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat "+
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter "
                      + "LEFT JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat where "+
                        "rehabsos_assesment_awal.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "rehabsos_assesment_awal.kd_dokter like ? or dokter.nm_dokter like ?) order by rehabsos_assesment_awal.tanggal");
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
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),
                        rs.getString("tanggal"),rs.getString("riw_penyakit_skrg"),rs.getString("riw_penyakit_dulu"),rs.getString("gejala_mnonjol"),rs.getString("p_mmse"),rs.getString("p_pans_ec"),
                        rs.getString("p_iq"),rs.getString("p_seleksi"),rs.getString("d_gaf"),rs.getString("rekomendasi"),rs.getString("pnd"),rs.getString("program"),rs.getString("eva"),
                        rs.getString("kesimpulan"),rs.getString("gaf"),rs.getString("diagnosa")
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
    
    
    public void tampil2() {
        Valid.tabelKosong(tabPengiriman);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,\n" +
"dokter.nm_dokter,rehabsos_evaluasi.no_rawat as 'eva',\n" +
"rehabsos_pengiriman.* ,rehabsos_assesment_awal.diagnosa\n" +
"from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"right join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter \n" +
"LEFT JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat " +
"where "+
                        "rehabsos_assesment_awal.tanggal between ? and ? order by rehabsos_assesment_awal.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,\n" +
"dokter.nm_dokter,rehabsos_evaluasi.no_rawat as 'eva',\n" +
"rehabsos_pengiriman.* ,rehabsos_assesment_awal.diagnosa\n" +
"from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"right join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter \n" +
"LEFT JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat " +
"where "+
                        "rehabsos_assesment_awal.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "rehabsos_assesment_awal.kd_dokter like ? or dokter.nm_dokter like ?) order by rehabsos_assesment_awal.tanggal");
            }
                
            try {
                if(TCari.getText().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari5.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari6.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari5.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari6.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari2.getText()+"%");
                    ps.setString(4,"%"+TCari2.getText()+"%");
                    ps.setString(5,"%"+TCari2.getText()+"%");
                    ps.setString(6,"%"+TCari2.getText()+"%");
                    ps.setString(7,"%"+TCari2.getText()+"%");
                }   

                rs=ps.executeQuery();
                while(rs.next()){
                    tabPengiriman.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),
                        rs.getString("tanggal"),rs.getString("diagnosa"),rs.getString("d_gaf"),rs.getString("rekomendasi"),rs.getString("program"),rs.getString("diberikan")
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
        LCount.setText(""+tabPengiriman.getRowCount());
    }
    
    
    public void tampil3() {
        Valid.tabelKosong(tabEvaluasi);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,\n" +
"dokter.nm_dokter,rehabsos_evaluasi.*,\n" +
"rehabsos_pengiriman.* ,rehabsos_assesment_awal.diagnosa\n" +
"from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"LEFT join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter \n" +
"right JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat " +
"where "+
                        "rehabsos_assesment_awal.tanggal between ? and ? order by rehabsos_assesment_awal.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"pasien.tgl_lahir,pasien.pnd,rehabsos_pengiriman.program,\n" +
"dokter.nm_dokter,rehabsos_evaluasi.*,\n" +
"rehabsos_pengiriman.* ,rehabsos_assesment_awal.diagnosa\n" +
"from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"inner join rehabsos_assesment_awal on reg_periksa.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"LEFT join rehabsos_pengiriman on rehabsos_pengiriman.no_rawat=rehabsos_assesment_awal.no_rawat \n" +
"inner join dokter on rehabsos_assesment_awal.kd_dokter=dokter.kd_dokter \n" +
"right JOIN rehabsos_evaluasi ON rehabsos_assesment_awal.no_rawat=rehabsos_evaluasi.no_rawat " +
"where "+
                        "rehabsos_assesment_awal.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "rehabsos_assesment_awal.kd_dokter like ? or dokter.nm_dokter like ?) order by rehabsos_assesment_awal.tanggal");
            }
                
            try {
                if(TCari.getText().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari7.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari8.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari7.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari8.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari3.getText()+"%");
                    ps.setString(4,"%"+TCari3.getText()+"%");
                    ps.setString(5,"%"+TCari3.getText()+"%");
                    ps.setString(6,"%"+TCari3.getText()+"%");
                    ps.setString(7,"%"+TCari3.getText()+"%");
                }   

                rs=ps.executeQuery();
                while(rs.next()){
                    tabEvaluasi.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),
                        rs.getString("tanggal"),rs.getString("pend"),rs.getString("vokasional"),rs.getString("gaf"),rs.getString("final_gaf"),rs.getString("kesimpulan"),rs.getString("rekomendasi")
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
        LCount.setText(""+tabPengiriman.getRowCount());
    }
    public void emptTeks() {
        riwayatPenyakitSekarang.setText("");
        riwayatPenyakitDahulu.setText("");
        gejalaPsikiatriMenonjol.setText("");
        pemeriksaanMMSE.setText("");
        pemeriksaanPanssEc.setText("");
        pemeriksaanIq.setText("");
        pemeriksaanSeleksi.setText("");
        diagnosisGaf.setText("");
        rekomendasi.setText("");
        diagnosis.setText("");
        KdDokter.setText("");
        NmDokter.setText("");
        TglLahir.setText("");
        Jk.setText("");
        TPasien.setText("");
        TNoRM.setText("");
        norawat.setText("");
        TNoRM1.setText("");
        TPasien1.setText("");
        gaf2.setText("");
        program.setText("");
        diberikan.setText("");
        norawat.setText("");
        TNoRM1.setText("");
        TPasien1.setText("");
        gaf2.setText("");
        program.setText("");
        diberikan.setText("");
    } 
    
        public void emptTeks2() {
            kesimpulan.setText("");
            finalGaf.setText("");
            rekomendasiEvaluasi.setText("");
            program.setText("");
            diberikan.setText("");
            gaf2.setText("");
            kesimpulan.setText("");
            finalGaf.setText("");
            rekomendasiEvaluasi.setText("");
        }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
//            tanggalTindakan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()); 
            riwayatPenyakitDahulu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            riwayatPenyakitSekarang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            gejalaPsikiatriMenonjol.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            pemeriksaanMMSE.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            pemeriksaanPanssEc.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            pemeriksaanIq.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            pemeriksaanSeleksi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            diagnosisGaf.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            diagnosis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            rekomendasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            Valid.SetTgl2(DTPTgl,tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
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
 
    public void setNoRm(String TNoRwCari,String TNoRMCari,String TPasienCari) {
        TNoRw.setText(TNoRwCari);
        TCari.setText(TNoRwCari);
        TCari2.setText(TNoRwCari);
        TCari3.setText(TNoRwCari);
//        DTPCari2.setDate(TNoRMCari);    
        isRawat(); 
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getrehabsos());
        BtnHapus.setEnabled(akses.getrehabsos());
        BtnEdit.setEnabled(akses.getrehabsos());
        BtnEdit.setEnabled(akses.getrehabsos());
        BtnSimpan1.setEnabled(akses.getrehabsos());
        BtnSimpan2.setEnabled(akses.getrehabsos());
        BtnEdit1.setEnabled(akses.getrehabsos());
        MnPenilaianMedis.setEnabled(akses.getrehabsos());
        pengirimanRehabSos.setEnabled(akses.getrehabsos());
        hasilRehabilitasi.setEnabled(akses.getrehabsos());
        hasilEvaluasiRehab.setEnabled(akses.getrehabsos());
        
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
        if(Sequel.queryu2tf("delete from rehabsos_assesment_awal where no_rawat=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {           
        if(Sequel.mengedittf("rehabsos_assesment_awal","no_rawat=?",
                "tanggal=?,riw_penyakit_skrg=?,riw_penyakit_dulu=?,gejala_mnonjol=?,p_mmse=?,p_pans_ec=?,p_iq=?,p_seleksi=?,d_gaf=?,rekomendasi=?,kd_dokter=?,diagnosa=?",13,new String[]{
                Valid.SetTgl(DTPTgl.getSelectedItem()+"")+" "+cmbJam.getSelectedItem()+":"+cmbMnt.getSelectedItem()+":"+cmbDtk.getSelectedItem(),riwayatPenyakitSekarang.getText(),riwayatPenyakitDahulu.getText(),gejalaPsikiatriMenonjol.getText(),pemeriksaanMMSE.getText(), pemeriksaanPanssEc.getText(),pemeriksaanIq.getText(),pemeriksaanSeleksi.getText(),
                diagnosisGaf.getText(),rekomendasi.getText(),KdDokter.getText(),diagnosis.getText(),TNoRw.getText()
            })==true){
               tampil();
               tampil2();
               tampil3();
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }
}
