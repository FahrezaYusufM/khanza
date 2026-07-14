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
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.Timer;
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
public final class RMPemantauanAnestesi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode, tabMode2;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private PreparedStatement ps;
    private ResultSet rs;
     private int i=0,pilihan=0,sudah_terisi=0; 
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private StringBuilder htmlContent;
    private String finger="";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMPemantauanAnestesi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        jLabel34.setVisible(false);
        jLabel36.setVisible(false);
        jamterakhir.setVisible(false);
        if(Sequel.cariInteger("select count(pemantauan_anestesi_lokal.no_rawat) from pemantauan_anestesi_lokal where pemantauan_anestesi_lokal.no_rawat=? ",TNoRw.getText())>0){
            sudah_terisi = 1;
            ceki();
        }
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","J.K.","Tgl.Lahir","Tanggal Asuhan","Bangsal","Diagnosa","Prosedur Operasi","Teknik Anestesi","Diagnosis Pra Bedah",
            "Diagnosis Pasca Bedah","BB","TB","Alergi","TD","Nadi","Suhu",
            "Jalan Nafas","Ket. Jalan Nafas","Obat Anestesi","Obat Diencerkan","Jenis Pengencer","Jumlah Obat",
            "Lokasi Anestesi","Jam Pemberian","Adrenalin","Dosis","Kejadian Penting","Penanganan","Kode Dokter","Nama Dokter"
         
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 32; i++) {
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
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(105);
            }else if(i==8){
                column.setPreferredWidth(115);
            }else if(i==9){
                column.setPreferredWidth(170);
            }else if(i==10){
                column.setPreferredWidth(170);
            }else if(i==11){
                column.setPreferredWidth(50);
            }else if(i==12){
                column.setPreferredWidth(150);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(90);
            }else if(i==15){
                column.setPreferredWidth(35);
            }else if(i==16){
                column.setPreferredWidth(55);
            }else if(i==17){
                column.setPreferredWidth(35);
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
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new Object[]{
            "No.Rawat","Jam Anestesi","TD","Nadi","Suhu","SpO2"
         
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat1.setModel(tabMode2);
        tbObat1.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbObat1.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(105);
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
            }
        }
        tbObat1.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
       
     
//        td.setDocument(new batasInput((byte)100).getKata(td));
//        nadi.setDocument(new batasInput((byte)100).getKata(nadi));
//        
//       
//        fn.setDocument(new batasInput((byte)100).getKata(fn));
      
      
     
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
                    kdperawat.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    perawat.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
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
        
        
        petugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){ 
//                    kdperawat1.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
//                    perawat1.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());   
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
        
        jam();
        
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
        java.awt.GridBagConstraints gridBagConstraints;

        LoadHTML = new widget.editorpane();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnPenilaianMedis = new javax.swing.JMenuItem();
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
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel11 = new widget.Label();
        jSeparator1 = new javax.swing.JSeparator();
        label11 = new widget.Label();
        label12 = new widget.Label();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel110 = new widget.Label();
        jScrollPane1 = new javax.swing.JScrollPane();
        kejadian_penting = new javax.swing.JTextArea();
        jSeparator21 = new javax.swing.JSeparator();
        jSeparator23 = new javax.swing.JSeparator();
        jSeparator24 = new javax.swing.JSeparator();
        label16 = new widget.Label();
        Jk = new widget.TextBox();
        label17 = new widget.Label();
        teknik_anestesi = new widget.TextBox();
        label19 = new widget.Label();
        diagnosa = new widget.TextBox();
        bangsal = new widget.TextBox();
        pros_operasi = new widget.TextBox();
        label20 = new widget.Label();
        ChkKejadian = new widget.CekBox();
        Detik1 = new widget.ComboBox();
        Menit1 = new widget.ComboBox();
        Jam1 = new widget.ComboBox();
        jLabel12 = new widget.Label();
        kdperawat = new widget.TextBox();
        perawat = new widget.TextBox();
        BtnDokter = new widget.Button();
        Tanggal = new widget.Tanggal();
        label13 = new widget.Label();
        diag_pra_bedah = new widget.TextBox();
        label14 = new widget.Label();
        diag_pasca_bedah = new widget.TextBox();
        jSeparator22 = new javax.swing.JSeparator();
        jLabel13 = new widget.Label();
        bb = new widget.TextBox();
        jLabel14 = new widget.Label();
        tb = new widget.TextBox();
        jLabel17 = new widget.Label();
        td = new widget.TextBox();
        jLabel18 = new widget.Label();
        nadi = new widget.TextBox();
        jLabel20 = new widget.Label();
        suhu = new widget.TextBox();
        jamterakhir = new widget.Label();
        cmbAlergi = new widget.ComboBox();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel113 = new widget.Label();
        jLabel25 = new widget.Label();
        nafas_ket = new widget.TextBox();
        cmbNafas = new widget.ComboBox();
        jLabel26 = new widget.Label();
        obat_anestesi = new widget.TextBox();
        jLabel27 = new widget.Label();
        cmbDiencerkan = new widget.ComboBox();
        jLabel28 = new widget.Label();
        jns_pengencer = new widget.TextBox();
        jLabel29 = new widget.Label();
        jml_obat = new widget.TextBox();
        jLabel30 = new widget.Label();
        lokasi_anestesi = new widget.TextBox();
        label15 = new widget.Label();
        Jam2 = new widget.ComboBox();
        Menit2 = new widget.ComboBox();
        Detik2 = new widget.ComboBox();
        jLabel31 = new widget.Label();
        cmbAdrenalin = new widget.ComboBox();
        jLabel32 = new widget.Label();
        dosis = new widget.TextBox();
        jSeparator7 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        jScrollPane2 = new javax.swing.JScrollPane();
        penanganan = new javax.swing.JTextArea();
        jLabel111 = new widget.Label();
        panelBiasa1 = new widget.PanelBiasa();
        jLabel35 = new widget.Label();
        jLabel38 = new widget.Label();
        td_pantau = new widget.TextBox();
        jLabel39 = new widget.Label();
        nadi_pantau = new widget.TextBox();
        jLabel40 = new widget.Label();
        suhu_pantau = new widget.TextBox();
        jLabel114 = new widget.Label();
        jLabel43 = new widget.Label();
        oksigen_pantau = new widget.TextBox();
        jLabel77 = new widget.Label();
        jLabel79 = new widget.Label();
        jLabel80 = new widget.Label();
        Jam3 = new widget.ComboBox();
        Menit3 = new widget.ComboBox();
        Detik3 = new widget.ComboBox();
        jLabel81 = new widget.Label();
        jLabel33 = new widget.Label();
        jLabel34 = new widget.Label();
        jLabel36 = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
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
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel2 = new javax.swing.JPanel();
        Scroll2 = new widget.ScrollPane();
        tbObat1 = new widget.Table();
        panelGlass10 = new widget.panelisi();
        BtnHapus1 = new widget.Button();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianMedis.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianMedis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianMedis.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianMedis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianMedis.setText("Laporan Pemantauan Anestesi Lokal");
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pemantauan Anestesi Lokal ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(1404, 950));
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
        jLabel8.setBounds(570, 10, 60, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(640, 10, 80, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        jLabel11.setText("Dokter Operator :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(10, 70, 90, 23);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 210, 750, 1);

        label11.setText("Tanggal Tindakan :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(160, 40, 100, 23);

        label12.setText("Teknik Anestesi :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label12);
        label12.setBounds(10, 170, 90, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 210, 750, 1);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 840, 750, 1);

        jSeparator4.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator4.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator4.setName("jSeparator4"); // NOI18N
        FormInput.add(jSeparator4);
        jSeparator4.setBounds(0, 840, 750, 1);

        jLabel110.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel110.setText("Kejadian penting selama operasi :");
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(10, 560, 330, 23);

        jScrollPane1.setName("jScrollPane1"); // NOI18N

        kejadian_penting.setColumns(20);
        kejadian_penting.setRows(5);
        kejadian_penting.setName("kejadian_penting"); // NOI18N
        jScrollPane1.setViewportView(kejadian_penting);

        FormInput.add(jScrollPane1);
        jScrollPane1.setBounds(30, 590, 670, 100);

        jSeparator21.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator21.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator21.setName("jSeparator21"); // NOI18N
        FormInput.add(jSeparator21);
        jSeparator21.setBounds(0, 100, 750, 2);

        jSeparator23.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator23.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator23.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator23.setName("jSeparator23"); // NOI18N
        FormInput.add(jSeparator23);
        jSeparator23.setBounds(0, 160, 750, 1);

        jSeparator24.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator24.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator24.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator24.setName("jSeparator24"); // NOI18N
        FormInput.add(jSeparator24);
        jSeparator24.setBounds(0, 160, 750, 1);

        label16.setText("Prosedur Operasi :");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label16);
        label16.setBounds(10, 140, 100, 23);

        Jk.setEditable(false);
        Jk.setHighlighter(null);
        Jk.setName("Jk"); // NOI18N
        FormInput.add(Jk);
        Jk.setBounds(74, 40, 80, 23);

        label17.setText("Bangsal :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label17);
        label17.setBounds(480, 70, 60, 23);

        teknik_anestesi.setHighlighter(null);
        teknik_anestesi.setName("teknik_anestesi"); // NOI18N
        FormInput.add(teknik_anestesi);
        teknik_anestesi.setBounds(110, 170, 630, 23);

        label19.setText("Diagnosa :  ");
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label19);
        label19.setBounds(0, 110, 80, 23);

        diagnosa.setHighlighter(null);
        diagnosa.setName("diagnosa"); // NOI18N
        FormInput.add(diagnosa);
        diagnosa.setBounds(80, 110, 660, 23);

        bangsal.setEditable(false);
        bangsal.setHighlighter(null);
        bangsal.setName("bangsal"); // NOI18N
        FormInput.add(bangsal);
        bangsal.setBounds(550, 70, 190, 23);

        pros_operasi.setHighlighter(null);
        pros_operasi.setName("pros_operasi"); // NOI18N
        FormInput.add(pros_operasi);
        pros_operasi.setBounds(120, 140, 620, 23);

        label20.setText("Keadaan Pra Bedah : ");
        label20.setName("label20"); // NOI18N
        label20.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label20);
        label20.setBounds(10, 280, 130, 23);

        ChkKejadian.setBorder(null);
        ChkKejadian.setSelected(true);
        ChkKejadian.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setName("ChkKejadian"); // NOI18N
        ChkKejadian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkKejadianActionPerformed(evt);
            }
        });
        FormInput.add(ChkKejadian);
        ChkKejadian.setBounds(580, 40, 23, 23);

        Detik1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik1.setName("Detik1"); // NOI18N
        Detik1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Detik1ActionPerformed(evt);
            }
        });
        Detik1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Detik1KeyPressed(evt);
            }
        });
        FormInput.add(Detik1);
        Detik1.setBounds(510, 40, 62, 23);

        Menit1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit1.setName("Menit1"); // NOI18N
        Menit1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menit1KeyPressed(evt);
            }
        });
        FormInput.add(Menit1);
        Menit1.setBounds(440, 40, 62, 23);

        Jam1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam1.setName("Jam1"); // NOI18N
        Jam1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Jam1KeyPressed(evt);
            }
        });
        FormInput.add(Jam1);
        Jam1.setBounds(370, 40, 62, 23);

        jLabel12.setText("J.K. :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 40, 70, 23);

        kdperawat.setHighlighter(null);
        kdperawat.setName("kdperawat"); // NOI18N
        FormInput.add(kdperawat);
        kdperawat.setBounds(110, 70, 110, 23);

        perawat.setHighlighter(null);
        perawat.setName("perawat"); // NOI18N
        FormInput.add(perawat);
        perawat.setBounds(220, 70, 210, 23);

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
        FormInput.add(BtnDokter);
        BtnDokter.setBounds(430, 70, 28, 23);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-01-2026" }));
        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.setOpaque(false);
        Tanggal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TanggalActionPerformed(evt);
            }
        });
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        FormInput.add(Tanggal);
        Tanggal.setBounds(270, 40, 90, 23);

        label13.setText("Diagnosis Pra Bedah :  ");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label13);
        label13.setBounds(10, 200, 120, 23);

        diag_pra_bedah.setHighlighter(null);
        diag_pra_bedah.setName("diag_pra_bedah"); // NOI18N
        FormInput.add(diag_pra_bedah);
        diag_pra_bedah.setBounds(140, 200, 600, 23);

        label14.setText("Diagnosis Pasca Bedah : ");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(10, 230, 130, 23);

        diag_pasca_bedah.setHighlighter(null);
        diag_pasca_bedah.setName("diag_pasca_bedah"); // NOI18N
        FormInput.add(diag_pasca_bedah);
        diag_pasca_bedah.setBounds(150, 230, 590, 23);

        jSeparator22.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator22.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator22.setName("jSeparator22"); // NOI18N
        FormInput.add(jSeparator22);
        jSeparator22.setBounds(0, 270, 750, 2);

        jLabel13.setText("BB :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(0, 310, 70, 23);

        bb.setHighlighter(null);
        bb.setName("bb"); // NOI18N
        FormInput.add(bb);
        bb.setBounds(80, 310, 80, 23);

        jLabel14.setText("TB :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(160, 310, 70, 23);

        tb.setHighlighter(null);
        tb.setName("tb"); // NOI18N
        FormInput.add(tb);
        tb.setBounds(240, 310, 80, 23);

        jLabel17.setText("TD :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(0, 340, 70, 23);

        td.setHighlighter(null);
        td.setName("td"); // NOI18N
        FormInput.add(td);
        td.setBounds(80, 340, 80, 23);

        jLabel18.setText("Nadi :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(160, 340, 70, 23);

        nadi.setHighlighter(null);
        nadi.setName("nadi"); // NOI18N
        FormInput.add(nadi);
        nadi.setBounds(240, 340, 80, 23);

        jLabel20.setText("Suhu :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(340, 310, 70, 23);

        suhu.setHighlighter(null);
        suhu.setName("suhu"); // NOI18N
        FormInput.add(suhu);
        suhu.setBounds(420, 310, 80, 23);

        jamterakhir.setForeground(new java.awt.Color(255, 0, 0));
        jamterakhir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jamterakhir.setText(".");
        jamterakhir.setName("jamterakhir"); // NOI18N
        FormInput.add(jamterakhir);
        jamterakhir.setBounds(1400, 350, 60, 23);

        cmbAlergi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbAlergi.setName("cmbAlergi"); // NOI18N
        FormInput.add(cmbAlergi);
        cmbAlergi.setBounds(420, 340, 80, 20);

        jSeparator5.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator5.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator5.setName("jSeparator5"); // NOI18N
        FormInput.add(jSeparator5);
        jSeparator5.setBounds(0, 380, 750, 1);

        jSeparator6.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator6.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator6.setName("jSeparator6"); // NOI18N
        FormInput.add(jSeparator6);
        jSeparator6.setBounds(0, 380, 750, 1);

        jLabel113.setText("Pemeriksaan Fisik : ");
        jLabel113.setName("jLabel113"); // NOI18N
        FormInput.add(jLabel113);
        jLabel113.setBounds(0, 390, 140, 20);

        jLabel25.setText("Jalan Nafas : ");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(0, 420, 90, 23);

        nafas_ket.setHighlighter(null);
        nafas_ket.setName("nafas_ket"); // NOI18N
        FormInput.add(nafas_ket);
        nafas_ket.setBounds(180, 420, 150, 23);

        cmbNafas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Abnormal" }));
        cmbNafas.setName("cmbNafas"); // NOI18N
        cmbNafas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbNafasActionPerformed(evt);
            }
        });
        FormInput.add(cmbNafas);
        cmbNafas.setBounds(100, 420, 77, 20);

        jLabel26.setText("diencerkan :");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(400, 450, 80, 23);

        obat_anestesi.setHighlighter(null);
        obat_anestesi.setName("obat_anestesi"); // NOI18N
        obat_anestesi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                obat_anestesiActionPerformed(evt);
            }
        });
        FormInput.add(obat_anestesi);
        obat_anestesi.setBounds(210, 450, 200, 23);

        jLabel27.setText("Obat lokal anestesi yang digunakan :  ");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(0, 450, 210, 23);

        cmbDiencerkan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbDiencerkan.setName("cmbDiencerkan"); // NOI18N
        FormInput.add(cmbDiencerkan);
        cmbDiencerkan.setBounds(490, 450, 51, 20);

        jLabel28.setText("jenis pengencer :  ");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(560, 450, 110, 23);

        jns_pengencer.setHighlighter(null);
        jns_pengencer.setName("jns_pengencer"); // NOI18N
        FormInput.add(jns_pengencer);
        jns_pengencer.setBounds(670, 450, 170, 23);

        jLabel29.setText("Dosis/Jumlah obat yang digunakan :  ");
        jLabel29.setName("jLabel29"); // NOI18N
        FormInput.add(jLabel29);
        jLabel29.setBounds(0, 480, 210, 23);

        jml_obat.setHighlighter(null);
        jml_obat.setName("jml_obat"); // NOI18N
        FormInput.add(jml_obat);
        jml_obat.setBounds(210, 480, 220, 23);

        jLabel30.setText("lokasi pemberian lokal anestesi : ");
        jLabel30.setName("jLabel30"); // NOI18N
        FormInput.add(jLabel30);
        jLabel30.setBounds(430, 480, 170, 23);

        lokasi_anestesi.setHighlighter(null);
        lokasi_anestesi.setName("lokasi_anestesi"); // NOI18N
        FormInput.add(lokasi_anestesi);
        lokasi_anestesi.setBounds(610, 480, 230, 23);

        label15.setText("Jam pemberian : ");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label15);
        label15.setBounds(20, 510, 90, 23);

        Jam2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam2.setName("Jam2"); // NOI18N
        Jam2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Jam2KeyPressed(evt);
            }
        });
        FormInput.add(Jam2);
        Jam2.setBounds(120, 510, 62, 23);

        Menit2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit2.setName("Menit2"); // NOI18N
        Menit2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menit2KeyPressed(evt);
            }
        });
        FormInput.add(Menit2);
        Menit2.setBounds(190, 510, 62, 23);

        Detik2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik2.setName("Detik2"); // NOI18N
        Detik2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Detik2KeyPressed(evt);
            }
        });
        FormInput.add(Detik2);
        Detik2.setBounds(260, 510, 62, 23);

        jLabel31.setText("Menggunakan adrenalin : ");
        jLabel31.setName("jLabel31"); // NOI18N
        FormInput.add(jLabel31);
        jLabel31.setBounds(350, 510, 150, 23);

        cmbAdrenalin.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbAdrenalin.setName("cmbAdrenalin"); // NOI18N
        FormInput.add(cmbAdrenalin);
        cmbAdrenalin.setBounds(510, 510, 51, 20);

        jLabel32.setText("dosis :");
        jLabel32.setName("jLabel32"); // NOI18N
        FormInput.add(jLabel32);
        jLabel32.setBounds(590, 510, 50, 23);

        dosis.setHighlighter(null);
        dosis.setName("dosis"); // NOI18N
        FormInput.add(dosis);
        dosis.setBounds(650, 510, 190, 23);

        jSeparator7.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator7.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator7.setName("jSeparator7"); // NOI18N
        FormInput.add(jSeparator7);
        jSeparator7.setBounds(0, 550, 750, 1);

        jSeparator8.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator8.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator8.setName("jSeparator8"); // NOI18N
        FormInput.add(jSeparator8);
        jSeparator8.setBounds(0, 550, 750, 1);

        jScrollPane2.setName("jScrollPane2"); // NOI18N

        penanganan.setColumns(20);
        penanganan.setRows(5);
        penanganan.setName("penanganan"); // NOI18N
        jScrollPane2.setViewportView(penanganan);

        FormInput.add(jScrollPane2);
        jScrollPane2.setBounds(30, 730, 670, 100);

        jLabel111.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel111.setText("Penanganan :");
        jLabel111.setName("jLabel111"); // NOI18N
        FormInput.add(jLabel111);
        jLabel111.setBounds(10, 700, 330, 23);

        panelBiasa1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        panelBiasa1.setName("panelBiasa1"); // NOI18N
        panelBiasa1.setLayout(null);

        jLabel35.setText("Jam :");
        jLabel35.setName("jLabel35"); // NOI18N
        panelBiasa1.add(jLabel35);
        jLabel35.setBounds(0, 50, 110, 23);

        jLabel38.setText("Tekanan Darah : ");
        jLabel38.setName("jLabel38"); // NOI18N
        panelBiasa1.add(jLabel38);
        jLabel38.setBounds(0, 80, 110, 23);

        td_pantau.setFocusTraversalPolicyProvider(true);
        td_pantau.setName("td_pantau"); // NOI18N
        td_pantau.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                td_pantauKeyPressed(evt);
            }
        });
        panelBiasa1.add(td_pantau);
        td_pantau.setBounds(110, 80, 380, 23);

        jLabel39.setText("Nadi : ");
        jLabel39.setName("jLabel39"); // NOI18N
        panelBiasa1.add(jLabel39);
        jLabel39.setBounds(0, 110, 110, 23);

        nadi_pantau.setFocusTraversalPolicyProvider(true);
        nadi_pantau.setName("nadi_pantau"); // NOI18N
        nadi_pantau.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nadi_pantauKeyPressed(evt);
            }
        });
        panelBiasa1.add(nadi_pantau);
        nadi_pantau.setBounds(110, 110, 380, 23);

        jLabel40.setText("Suhu : ");
        jLabel40.setName("jLabel40"); // NOI18N
        panelBiasa1.add(jLabel40);
        jLabel40.setBounds(0, 140, 110, 23);

        suhu_pantau.setFocusTraversalPolicyProvider(true);
        suhu_pantau.setName("suhu_pantau"); // NOI18N
        suhu_pantau.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                suhu_pantauKeyPressed(evt);
            }
        });
        panelBiasa1.add(suhu_pantau);
        suhu_pantau.setBounds(110, 140, 380, 23);

        jLabel114.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel114.setText("Pemantauan waktu setelah pemberian lokal anestesi ( Tiap 15 Menit )");
        jLabel114.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel114.setName("jLabel114"); // NOI18N
        panelBiasa1.add(jLabel114);
        jLabel114.setBounds(0, 0, 580, 40);

        jLabel43.setText("SpO2 : ");
        jLabel43.setName("jLabel43"); // NOI18N
        panelBiasa1.add(jLabel43);
        jLabel43.setBounds(0, 170, 110, 23);

        oksigen_pantau.setFocusTraversalPolicyProvider(true);
        oksigen_pantau.setName("oksigen_pantau"); // NOI18N
        oksigen_pantau.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                oksigen_pantauKeyPressed(evt);
            }
        });
        panelBiasa1.add(oksigen_pantau);
        oksigen_pantau.setBounds(110, 170, 380, 23);

        jLabel77.setText("mmHg");
        jLabel77.setName("jLabel77"); // NOI18N
        panelBiasa1.add(jLabel77);
        jLabel77.setBounds(490, 80, 40, 23);

        jLabel79.setText("C  ");
        jLabel79.setName("jLabel79"); // NOI18N
        panelBiasa1.add(jLabel79);
        jLabel79.setBounds(490, 140, 20, 23);

        jLabel80.setText("x/menit  ");
        jLabel80.setName("jLabel80"); // NOI18N
        panelBiasa1.add(jLabel80);
        jLabel80.setBounds(490, 110, 50, 23);

        Jam3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam3.setDoubleBuffered(true);
        Jam3.setName("Jam3"); // NOI18N
        Jam3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jam3ActionPerformed(evt);
            }
        });
        Jam3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Jam3KeyPressed(evt);
            }
        });
        panelBiasa1.add(Jam3);
        Jam3.setBounds(120, 50, 62, 23);

        Menit3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit3.setName("Menit3"); // NOI18N
        Menit3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menit3KeyPressed(evt);
            }
        });
        panelBiasa1.add(Menit3);
        Menit3.setBounds(190, 50, 62, 23);

        Detik3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik3.setName("Detik3"); // NOI18N
        Detik3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Detik3KeyPressed(evt);
            }
        });
        panelBiasa1.add(Detik3);
        Detik3.setBounds(260, 50, 62, 23);

        jLabel81.setText("%");
        jLabel81.setName("jLabel81"); // NOI18N
        panelBiasa1.add(jLabel81);
        jLabel81.setBounds(490, 170, 20, 23);

        FormInput.add(panelBiasa1);
        panelBiasa1.setBounds(880, 80, 580, 260);

        jLabel33.setText("Alergi :");
        jLabel33.setName("jLabel33"); // NOI18N
        FormInput.add(jLabel33);
        jLabel33.setBounds(340, 340, 70, 23);

        jLabel34.setForeground(new java.awt.Color(255, 0, 0));
        jLabel34.setText("*data pemberian anestesi sudah diisi, silahkan isi data pemantauan dibawah ini saja dan klik simpan ...");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(910, 40, 510, 23);

        jLabel36.setForeground(new java.awt.Color(255, 0, 0));
        jLabel36.setText("pemantauan terakhir jam : ");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(1200, 350, 200, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Penilaian", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl.Asuhan :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-01-2026" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-01-2026" }));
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

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(816, 102));
        jPanel1.setLayout(new java.awt.GridBagLayout());

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)), " Data Anestesi ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(300, 102));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));
        Scroll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ScrollKeyPressed(evt);
            }
        });

        tbObat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                tbObatInputMethodTextChanged(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        jPanel3.add(Scroll, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.7;
        gridBagConstraints.weighty = 0.7;
        jPanel1.add(jPanel3, gridBagConstraints);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)), "Pemantauan Anestesi (Tiap 15 Menit)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        jPanel2.setName("jPanel2"); // NOI18N
        jPanel2.setOpaque(false);
        jPanel2.setPreferredSize(new java.awt.Dimension(350, 102));
        jPanel2.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 253)));
        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        tbObat1.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat1.setName("tbObat1"); // NOI18N
        tbObat1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObat1MouseClicked(evt);
            }
        });
        tbObat1.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                tbObat1InputMethodTextChanged(evt);
            }
        });
        tbObat1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObat1KeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbObat1KeyReleased(evt);
            }
        });
        Scroll2.setViewportView(tbObat1);

        jPanel2.add(Scroll2, java.awt.BorderLayout.CENTER);

        panelGlass10.setName("panelGlass10"); // NOI18N
        panelGlass10.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnHapus1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus1.setMnemonic('H');
        BtnHapus1.setText("Hapus Pemantauan");
        BtnHapus1.setToolTipText("Alt+H");
        BtnHapus1.setName("BtnHapus1"); // NOI18N
        BtnHapus1.setPreferredSize(new java.awt.Dimension(150, 30));
        BtnHapus1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapus1ActionPerformed(evt);
            }
        });
        BtnHapus1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapus1KeyPressed(evt);
            }
        });
        panelGlass10.add(BtnHapus1);

        jPanel2.add(panelGlass10, java.awt.BorderLayout.PAGE_END);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.3;
        gridBagConstraints.weighty = 0.3;
        jPanel1.add(jPanel2, gridBagConstraints);

        internalFrame3.add(jPanel1, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Data Penilaian", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);
        internalFrame1.getAccessibleContext().setAccessibleName("::[ ASESMEN PASCAS SEDASI ]::");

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
            Valid.textKosong(TNoRw,"No Rawat");
        }else if(diagnosa.getText().trim().equals("")){
            Valid.textKosong(diagnosa,"Diagnosa");
        }
        else{
            if (sudah_terisi>0){
                if(Sequel.menyimpantf("pemantauan_anestesi_lokal_detail","?,?,?,?,?,?","No.Rawat, Tanggal & Jam",6,new String[]{
                    TNoRw.getText(),
                    Jam3.getSelectedItem()+":"+Menit3.getSelectedItem()+":"+Detik3.getSelectedItem(),
                    td_pantau.getText(),nadi_pantau.getText(),suhu_pantau.getText(),oksigen_pantau.getText()
                })==true){
                    JOptionPane.showMessageDialog(rootPane, "Data Pemantauan Anestesi Berhasil disimpan!!!");
                    tampil();
                    emptTeks();
                    terakhirrawat();
                }else {
                    JOptionPane.showMessageDialog(rootPane, "Data Pemantauan Anestesi Gagal disimpan!!!"); 
                }
            } else {
                if(Sequel.menyimpantf("pemantauan_anestesi_lokal","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat, Tanggal & Jam",27,new String[]{
                    TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam1.getSelectedItem()+":"+Menit1.getSelectedItem()+":"+Detik1.getSelectedItem(),
                    bangsal.getText(),diagnosa.getText(),pros_operasi.getText(),teknik_anestesi.getText(),diag_pra_bedah.getText(),diag_pasca_bedah.getText(),
                    bb.getText(),tb.getText(),cmbAlergi.getSelectedItem().toString(),
                    td.getText(),nadi.getText(),suhu.getText(),
                    cmbNafas.getSelectedItem().toString(),nafas_ket.getText(),obat_anestesi.getText(),cmbDiencerkan.getSelectedItem().toString(),
                    jns_pengencer.getText(),jml_obat.getText(),lokasi_anestesi.getText(),Jam2.getSelectedItem()+":"+Menit2.getSelectedItem()+":"+Detik2.getSelectedItem(),
                    cmbAdrenalin.getSelectedItem().toString(),dosis.getText(),
                    kejadian_penting.getText(),penanganan.getText(),kdperawat.getText()
                })==true){
                    JOptionPane.showMessageDialog(rootPane, "Data Anestesi Berhasil disimpan!!!");
                    Sequel.menyimpantf("pemantauan_anestesi_lokal_detail","?,?,?,?,?,?","No.Rawat, Tanggal & Jam",6,new String[]{
                        TNoRw.getText(),
                        Jam3.getSelectedItem()+":"+Menit3.getSelectedItem()+":"+Detik3.getSelectedItem(),
                        td_pantau.getText(),nadi_pantau.getText(),suhu_pantau.getText(),oksigen_pantau.getText()
                    });
                    JOptionPane.showMessageDialog(rootPane, "Data Pemantauan Anestesi Berhasil disimpan!!!");
                    tampil();
                    emptTeks();
                    terakhirrawat();
                }else {
                    JOptionPane.showMessageDialog(rootPane, "Data Gagal disimpan!!!");
                }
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
                if(kdperawat.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString())){
                    hapus();
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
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
        }else{
            if(tbObat.getSelectedRow()>-1||tbObat1.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }
                else if(kdperawat.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString())){
                        ganti();
                }
                else{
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
                tampildetail();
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
                    tampildetail();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                    tampildetail();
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
            
            param.put("td",Sequel.cariIsi("WITH NumberedRows AS ( SELECT ROW_NUMBER() OVER (ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi) AS nomor_urut,pemantauan_anestesi_lokal_detail.td FROM pemantauan_anestesi_lokal_detail WHERE pemantauan_anestesi_lokal_detail.no_rawat = ?)SELECT td, nomor_urut FROM NumberedRows WHERE nomor_urut = 1 ORDER BY nomor_urut",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 12; i++) {
                    param.put("td" + i, Sequel.cariIsi("WITH NumberedRows AS ( SELECT ROW_NUMBER() OVER (ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi) AS nomor_urut, pemantauan_anestesi_lokal_detail.td FROM pemantauan_anestesi_lokal_detail WHERE pemantauan_anestesi_lokal_detail.no_rawat = ?) SELECT td, nomor_urut FROM NumberedRows WHERE nomor_urut = " + i + " ORDER BY nomor_urut", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            param.put("nadi",Sequel.cariIsi("WITH NumberedRows AS ( SELECT ROW_NUMBER() OVER (ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi) AS nomor_urut,pemantauan_anestesi_lokal_detail.nadi FROM pemantauan_anestesi_lokal_detail WHERE pemantauan_anestesi_lokal_detail.no_rawat = ?)SELECT nadi, nomor_urut FROM NumberedRows WHERE nomor_urut = 1 ORDER BY nomor_urut",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 12; i++) {
                    param.put("nadi" + i, Sequel.cariIsi("WITH NumberedRows AS ( SELECT ROW_NUMBER() OVER (ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi) AS nomor_urut, pemantauan_anestesi_lokal_detail.nadi FROM pemantauan_anestesi_lokal_detail WHERE pemantauan_anestesi_lokal_detail.no_rawat = ?) SELECT nadi, nomor_urut FROM NumberedRows WHERE nomor_urut = " + i + " ORDER BY nomor_urut", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            param.put("suhu",Sequel.cariIsi("WITH NumberedRows AS ( SELECT ROW_NUMBER() OVER (ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi) AS nomor_urut,pemantauan_anestesi_lokal_detail.suhu FROM pemantauan_anestesi_lokal_detail WHERE pemantauan_anestesi_lokal_detail.no_rawat = ?)SELECT suhu, nomor_urut FROM NumberedRows WHERE nomor_urut = 1 ORDER BY nomor_urut",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 12; i++) {
                    param.put("suhu" + i, Sequel.cariIsi("WITH NumberedRows AS ( SELECT ROW_NUMBER() OVER (ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi) AS nomor_urut, pemantauan_anestesi_lokal_detail.suhu FROM pemantauan_anestesi_lokal_detail WHERE pemantauan_anestesi_lokal_detail.no_rawat = ?) SELECT suhu, nomor_urut FROM NumberedRows WHERE nomor_urut = " + i + " ORDER BY nomor_urut", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            param.put("spo2",Sequel.cariIsi("WITH NumberedRows AS ( SELECT ROW_NUMBER() OVER (ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi) AS nomor_urut,pemantauan_anestesi_lokal_detail.spo2 FROM pemantauan_anestesi_lokal_detail WHERE pemantauan_anestesi_lokal_detail.no_rawat = ?)SELECT spo2, nomor_urut FROM NumberedRows WHERE nomor_urut = 1 ORDER BY nomor_urut",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 12; i++) {
                    param.put("spo2" + i, Sequel.cariIsi("WITH NumberedRows AS ( SELECT ROW_NUMBER() OVER (ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi) AS nomor_urut, pemantauan_anestesi_lokal_detail.spo2 FROM pemantauan_anestesi_lokal_detail WHERE pemantauan_anestesi_lokal_detail.no_rawat = ?) SELECT spo2, nomor_urut FROM NumberedRows WHERE nomor_urut = " + i + " ORDER BY nomor_urut", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
                
            Valid.MyReportqry("rptCetakPemantauanAnestesi.jasper","report","::[ Laporan Pemantauan Anestesi Lokal ]::",
                "SELECT pemantauan_anestesi_lokal.no_rawat, " +
"                          pasien.no_rkm_medis, " +
"                          pasien.nm_pasien, " +
"                          IF(pasien.jk = 'L', 'Laki-Laki', 'Perempuan') AS jk, " +
"                          pasien.tgl_lahir, " +
"                          pemantauan_anestesi_lokal.tanggal, " +
"                          pemantauan_anestesi_lokal.bangsal, " +
"                          pemantauan_anestesi_lokal.diagnosa, " +
"                          pemantauan_anestesi_lokal.proc_operasi, " +
"                          pemantauan_anestesi_lokal.teknik_anestesi, " +
"                          pemantauan_anestesi_lokal.diag_pra_bedah, " +
"                          pemantauan_anestesi_lokal.diag_pasca_bedah, " +
"                          pemantauan_anestesi_lokal.bb, " +
"                          pemantauan_anestesi_lokal.tb, " +
"                          pemantauan_anestesi_lokal.alergi, " +
"                          pemantauan_anestesi_lokal.td, " +
"                          pemantauan_anestesi_lokal.nadi, " +
"                          pemantauan_anestesi_lokal.suhu, " +
"                          pemantauan_anestesi_lokal.jalan_nafas, " +
"                          pemantauan_anestesi_lokal.jalan_nafas_ket, " +
"                          pemantauan_anestesi_lokal.obat_anestesi, " +
"                          pemantauan_anestesi_lokal.obat_diencerkan, " +
"                          pemantauan_anestesi_lokal.jenis_pengencer, " +
"                          pemantauan_anestesi_lokal.jml_obat, " +
"                          pemantauan_anestesi_lokal.lokasi_anestesi, " +
"                          pemantauan_anestesi_lokal.jam_pemberian, " +
"                          pemantauan_anestesi_lokal.adrenalin, " +
"                          pemantauan_anestesi_lokal.dosis, " +
"                          pemantauan_anestesi_lokal.kejadian_penting, " +
"                          pemantauan_anestesi_lokal.penanganan, " +
"                          pemantauan_anestesi_lokal.kd_dokter, " +
"                          dokter.nm_dokter          " +
"                        FROM pemantauan_anestesi_lokal  " +
"                           INNER JOIN reg_periksa ON pemantauan_anestesi_lokal.no_rawat = reg_periksa.no_rawat  " +
"                           INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis " +
"                           INNER JOIN dokter ON dokter.kd_dokter = pemantauan_anestesi_lokal.kd_dokter "+
                "where pemantauan_anestesi_lokal.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                "and pemantauan_anestesi_lokal.tanggal='"+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void Detik1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik1KeyPressed
//        Valid.pindah(evt,Menit,BtnDokter);
    }//GEN-LAST:event_Detik1KeyPressed

    private void Menit1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit1KeyPressed
//        Valid.pindah(evt,Jam,Detik);
    }//GEN-LAST:event_Menit1KeyPressed

    private void Jam1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam1KeyPressed
//        Valid.pindah(evt,TglMasuk,Menit);
    }//GEN-LAST:event_Jam1KeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setAlwaysOnTop(false);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void TanggalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TanggalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TanggalActionPerformed

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TanggalKeyPressed

    private void Jam2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam2KeyPressed

    private void Menit2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit2KeyPressed

    private void Detik2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik2KeyPressed

    private void td_pantauKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_td_pantauKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_td_pantauKeyPressed

    private void nadi_pantauKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nadi_pantauKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nadi_pantauKeyPressed

    private void suhu_pantauKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_suhu_pantauKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_suhu_pantauKeyPressed

    private void oksigen_pantauKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_oksigen_pantauKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_oksigen_pantauKeyPressed

    private void Jam3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam3ActionPerformed

    private void Jam3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam3KeyPressed

    private void Menit3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit3KeyPressed

    private void Detik3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik3KeyPressed

    private void Detik1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Detik1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik1ActionPerformed

    private void tbObat1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObat1MouseClicked
        if(tbObat1.getRowCount()!=0){
            try {
                getData();
                getDataDetail();
            } catch (java.lang.NullPointerException e) {
            }
        }
//        LTotal.setText("Total Biaya : "+Valid.SetAngka(biayaobat+biayatindakan));
    }//GEN-LAST:event_tbObat1MouseClicked

    private void tbObat1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObat1KeyPressed
        if(tabMode2.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                    getDataDetail();
//                    tampildetail();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                    getDataDetail();
//                    tampildetail();
                    TabRawat.setSelectedIndex(0);
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbObat1KeyPressed

    private void cmbNafasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbNafasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbNafasActionPerformed

    private void obat_anestesiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obat_anestesiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_obat_anestesiActionPerformed

    private void ChkKejadianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkKejadianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ChkKejadianActionPerformed

    private void tbObat1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObat1KeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tbObat1KeyReleased

    private void tbObat1InputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_tbObat1InputMethodTextChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_tbObat1InputMethodTextChanged

    private void BtnHapus1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapus1ActionPerformed
        if(tbObat1.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapusdetail();
            }else{
                if(kdperawat.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString())){
                    hapusdetail();
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                }
            }
        } 
    }//GEN-LAST:event_BtnHapus1ActionPerformed

    private void BtnHapus1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapus1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnHapus1KeyPressed

    private void tbObatInputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_tbObatInputMethodTextChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_tbObatInputMethodTextChanged

    private void ScrollKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ScrollKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_ScrollKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMPemantauanAnestesi dialog = new RMPemantauanAnestesi(new javax.swing.JFrame(), true);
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
    private widget.Button BtnHapus1;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkKejadian;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.ComboBox Detik1;
    private widget.ComboBox Detik2;
    private widget.ComboBox Detik3;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox Jam1;
    private widget.ComboBox Jam2;
    private widget.ComboBox Jam3;
    private widget.TextBox Jk;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.ComboBox Menit1;
    private widget.ComboBox Menit2;
    private widget.ComboBox Menit3;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal Tanggal;
    private widget.TextBox TglLahir;
    private widget.TextBox bangsal;
    private widget.TextBox bb;
    private widget.ComboBox cmbAdrenalin;
    private widget.ComboBox cmbAlergi;
    private widget.ComboBox cmbDiencerkan;
    private widget.ComboBox cmbNafas;
    private widget.TextBox diag_pasca_bedah;
    private widget.TextBox diag_pra_bedah;
    private widget.TextBox diagnosa;
    private widget.TextBox dosis;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel110;
    private widget.Label jLabel111;
    private widget.Label jLabel113;
    private widget.Label jLabel114;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel28;
    private widget.Label jLabel29;
    private widget.Label jLabel30;
    private widget.Label jLabel31;
    private widget.Label jLabel32;
    private widget.Label jLabel33;
    private widget.Label jLabel34;
    private widget.Label jLabel35;
    private widget.Label jLabel36;
    private widget.Label jLabel38;
    private widget.Label jLabel39;
    private widget.Label jLabel40;
    private widget.Label jLabel43;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel77;
    private widget.Label jLabel79;
    private widget.Label jLabel8;
    private widget.Label jLabel80;
    private widget.Label jLabel81;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator21;
    private javax.swing.JSeparator jSeparator22;
    private javax.swing.JSeparator jSeparator23;
    private javax.swing.JSeparator jSeparator24;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private widget.Label jamterakhir;
    private widget.TextBox jml_obat;
    private widget.TextBox jns_pengencer;
    private widget.TextBox kdperawat;
    private javax.swing.JTextArea kejadian_penting;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.Label label19;
    private widget.Label label20;
    private widget.TextBox lokasi_anestesi;
    private widget.TextBox nadi;
    private widget.TextBox nadi_pantau;
    private widget.TextBox nafas_ket;
    private widget.TextBox obat_anestesi;
    private widget.TextBox oksigen_pantau;
    private widget.PanelBiasa panelBiasa1;
    private widget.panelisi panelGlass10;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private javax.swing.JTextArea penanganan;
    private widget.TextBox perawat;
    private widget.TextBox pros_operasi;
    private widget.ScrollPane scrollInput;
    private widget.TextBox suhu;
    private widget.TextBox suhu_pantau;
    private widget.TextBox tb;
    private widget.Table tbObat;
    private widget.Table tbObat1;
    private widget.TextBox td;
    private widget.TextBox td_pantau;
    private widget.TextBox teknik_anestesi;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                          "SELECT pemantauan_anestesi_lokal.no_rawat, " +
"                          pasien.no_rkm_medis, " +
"                          pasien.nm_pasien, " +
"                          IF(pasien.jk = 'L', 'Laki-Laki', 'Perempuan') AS jk, " +
"                          pasien.tgl_lahir, " +
"                          pemantauan_anestesi_lokal.tanggal, " +
"                          pemantauan_anestesi_lokal.bangsal, " +
"                          pemantauan_anestesi_lokal.diagnosa, " +
"                          pemantauan_anestesi_lokal.proc_operasi, " +
"                          pemantauan_anestesi_lokal.teknik_anestesi, " +
"                          pemantauan_anestesi_lokal.diag_pra_bedah, " +
"                          pemantauan_anestesi_lokal.diag_pasca_bedah, " +
"                          pemantauan_anestesi_lokal.bb, " +
"                          pemantauan_anestesi_lokal.tb, " +
"                          pemantauan_anestesi_lokal.alergi, " +
"                          pemantauan_anestesi_lokal.td, " +
"                          pemantauan_anestesi_lokal.nadi, " +
"                          pemantauan_anestesi_lokal.suhu, " +
"                          pemantauan_anestesi_lokal.jalan_nafas, " +
"                          pemantauan_anestesi_lokal.jalan_nafas_ket, " +
"                          pemantauan_anestesi_lokal.obat_anestesi, " +
"                          pemantauan_anestesi_lokal.obat_diencerkan, " +
"                          pemantauan_anestesi_lokal.jenis_pengencer, " +
"                          pemantauan_anestesi_lokal.jml_obat, " +
"                          pemantauan_anestesi_lokal.lokasi_anestesi, " +
"                          pemantauan_anestesi_lokal.jam_pemberian, " +
"                          pemantauan_anestesi_lokal.adrenalin, " +
"                          pemantauan_anestesi_lokal.dosis, " +
"                          pemantauan_anestesi_lokal.kejadian_penting, " +
"                          pemantauan_anestesi_lokal.penanganan, " +
"                          pemantauan_anestesi_lokal.kd_dokter, " +
"                          dokter.nm_dokter          " +
"                        FROM pemantauan_anestesi_lokal  " +
"                           INNER JOIN reg_periksa ON pemantauan_anestesi_lokal.no_rawat = reg_periksa.no_rawat  " +
"                           INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis " +
"                           INNER JOIN dokter ON dokter.kd_dokter = pemantauan_anestesi_lokal.kd_dokter "+
                        "WHERE pemantauan_anestesi_lokal.tanggal BETWEEN ? AND ? ORDER BY tanggal ");

            }else{
                ps=koneksi.prepareStatement(
                      "SELECT pemantauan_anestesi_lokal.no_rawat, " +
"                          pasien.no_rkm_medis, " +
"                          pasien.nm_pasien, " +
"                          IF(pasien.jk = 'L', 'Laki-Laki', 'Perempuan') AS jk, " +
"                          pasien.tgl_lahir, " +
"                          pemantauan_anestesi_lokal.tanggal, " +
"                          pemantauan_anestesi_lokal.bangsal, " +
"                          pemantauan_anestesi_lokal.diagnosa, " +
"                          pemantauan_anestesi_lokal.proc_operasi, " +
"                          pemantauan_anestesi_lokal.teknik_anestesi, " +
"                          pemantauan_anestesi_lokal.diag_pra_bedah, " +
"                          pemantauan_anestesi_lokal.diag_pasca_bedah, " +
"                          pemantauan_anestesi_lokal.bb, " +
"                          pemantauan_anestesi_lokal.tb, " +
"                          pemantauan_anestesi_lokal.alergi, " +
"                          pemantauan_anestesi_lokal.td, " +
"                          pemantauan_anestesi_lokal.nadi, " +
"                          pemantauan_anestesi_lokal.suhu, " +
"                          pemantauan_anestesi_lokal.jalan_nafas, " +
"                          pemantauan_anestesi_lokal.jalan_nafas_ket, " +
"                          pemantauan_anestesi_lokal.obat_anestesi, " +
"                          pemantauan_anestesi_lokal.obat_diencerkan, " +
"                          pemantauan_anestesi_lokal.jenis_pengencer, " +
"                          pemantauan_anestesi_lokal.jml_obat, " +
"                          pemantauan_anestesi_lokal.lokasi_anestesi, " +
"                          pemantauan_anestesi_lokal.jam_pemberian, " +
"                          pemantauan_anestesi_lokal.adrenalin, " +
"                          pemantauan_anestesi_lokal.dosis, " +
"                          pemantauan_anestesi_lokal.kejadian_penting, " +
"                          pemantauan_anestesi_lokal.penanganan, " +
"                          pemantauan_anestesi_lokal.kd_dokter, " +
"                          dokter.nm_dokter          " +
"                        FROM pemantauan_anestesi_lokal  " +
"                           INNER JOIN reg_periksa ON pemantauan_anestesi_lokal.no_rawat = reg_periksa.no_rawat  " +
"                           INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis " +
"                           INNER JOIN dokter ON dokter.kd_dokter = pemantauan_anestesi_lokal.kd_dokter "+
                                            "where pemantauan_anestesi_lokal.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ?  "+
                                            ") order by pemantauan_anestesi_lokal.tanggal ");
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
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getString("tgl_lahir"),
                        rs.getString("tanggal"),rs.getString("bangsal"),rs.getString("diagnosa"),rs.getString("proc_operasi"),rs.getString("teknik_anestesi"),
                        rs.getString("diag_pra_bedah"),rs.getString("diag_pasca_bedah"),rs.getString("bb"),rs.getString("tb"),
                        rs.getString("alergi"),rs.getString("td"),rs.getString("nadi"),rs.getString("suhu"),
                        rs.getString("jalan_nafas"),rs.getString("jalan_nafas_ket"),rs.getString("obat_anestesi"),
                        rs.getString("obat_diencerkan"),rs.getString("jenis_pengencer"),rs.getString("jml_obat"),rs.getString("lokasi_anestesi"),rs.getString("jam_pemberian"),
                        rs.getString("adrenalin"),rs.getString("dosis"),rs.getString("kejadian_penting"),rs.getString("penanganan"),rs.getString("kd_dokter"),
                        rs.getString("nm_dokter")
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
        Tanggal.setDate(new Date());
        bangsal.setText("");
        diagnosa.setText("");
        pros_operasi.setText("");
        teknik_anestesi.setText("");
        diag_pra_bedah.setText("");
        diag_pasca_bedah.setText("");
        bb.setText("");
        tb.setText("");
        cmbAlergi.setSelectedIndex(0);
        td.setText("");
        nadi.setText("");
        suhu.setText("");
        cmbNafas.setSelectedIndex(0);
        nafas_ket.setText("");
        obat_anestesi.setText("");
        cmbDiencerkan.setSelectedIndex(0);
        jns_pengencer.setText("");
        jml_obat.setText("");
        cmbAdrenalin.setSelectedIndex(0);
        Jam2.setSelectedIndex(0);
        Menit2.setSelectedIndex(0);
        Detik2.setSelectedIndex(0);
        lokasi_anestesi.setText("");
        dosis.setText("");
        kejadian_penting.setText("");
        penanganan.setText("");
        Jam1.setSelectedIndex(0);
        Jam2.setSelectedIndex(0);
        Jam3.setSelectedIndex(0);
        Menit1.setSelectedIndex(0);
        Menit2.setSelectedIndex(0);
        Menit3.setSelectedIndex(0);
        Detik1.setSelectedIndex(0);
        Detik2.setSelectedIndex(0);
        Detik3.setSelectedIndex(0);
        
        td_pantau.setText("");
        nadi_pantau.setText("");
        suhu_pantau.setText("");
        oksigen_pantau.setText("");
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            ChkKejadian.setSelected(false);
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()); 
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            
            try {
                String tglDb = tbObat.getValueAt(tbObat.getSelectedRow(), 5)
                                    .toString()
                                    .substring(0, 10);

                Date tanggal = new SimpleDateFormat("yyyy-MM-dd").parse(tglDb);
                Tanggal.setDate(tanggal);

            } catch (Exception e) {
                e.printStackTrace();
            }
            
            Jam1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(11,13));
            Menit1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(14,16));
            Detik1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(17,19));
            bangsal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            pros_operasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            teknik_anestesi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            diag_pra_bedah.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            diag_pasca_bedah.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            bb.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            tb.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            cmbAlergi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            td.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            nadi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            suhu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            cmbNafas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            nafas_ket.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            obat_anestesi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            cmbDiencerkan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            jns_pengencer.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            jml_obat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            lokasi_anestesi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            Jam2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString().substring(0,2));
            Menit2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString().substring(3,5));
            Detik2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString().substring(6,8));
            cmbAdrenalin.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            dosis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            kejadian_penting.setText(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            penanganan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            kdperawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            perawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
        }
    }
    
    private void getDataDetail() {
        if(tbObat1.getSelectedRow()!= -1){
            Jam3.setSelectedItem(tbObat1.getValueAt(tbObat1.getSelectedRow(),1).toString().substring(0,2));
            Menit3.setSelectedItem(tbObat1.getValueAt(tbObat1.getSelectedRow(),1).toString().substring(3,5));
            Detik3.setSelectedItem(tbObat1.getValueAt(tbObat1.getSelectedRow(),1).toString().substring(6,8));
            td_pantau.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),2).toString());
            nadi_pantau.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),3).toString());
            suhu_pantau.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),4).toString());
            oksigen_pantau.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),5).toString());
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "SELECT\n" +
                    "  reg_periksa.no_rkm_medis,\n" +
                    "  reg_periksa.no_rawat,\n" +
                    "  pasien.nm_pasien,\n" +
                    "  CONCAT(reg_periksa.umurdaftar, ' ', reg_periksa.sttsumur) AS umur,\n" +
                    "  pasien.tgl_lahir,\n" +
                    "  reg_periksa.tgl_registrasi,\n" +
                    "  pasien.jk," +
                    " reg_periksa.status_lanjut " +
                    "FROM reg_periksa\n" +
                    "  INNER JOIN pasien\n" +
                    "    ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis\n" +
                    "  LEFT OUTER JOIN diagnosa_pasien\n" +
                    "    ON diagnosa_pasien.no_rawat = reg_periksa.no_rawat\n" +
                    "WHERE reg_periksa.no_rawat = ?\n" +
                    "LIMIT 1");

            try {
                
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    String diagnosa1 = Sequel.cariIsi("select concat(diagnosa_pasien.kd_penyakit,' ',penyakit.nm_penyakit) from diagnosa_pasien inner join penyakit on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? limit 1",rs.getString("no_rawat"));
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Jk.setText(rs.getString("jk"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    if(Sequel.cariIsi("select reg_periksa.status_lanjut from reg_periksa where reg_periksa.no_rawat=?",rs.getString("no_rawat")).equals("Ralan")){
                        // ruang poli
                        bangsal.setText(
                            Sequel.cariIsi(
                                "SELECT poliklinik.nm_poli FROM poliklinik " +
                                "INNER JOIN reg_periksa ON reg_periksa.kd_poli = poliklinik.kd_poli " +
                                "WHERE reg_periksa.no_rawat=?",
                                rs.getString("no_rawat")
                            )
                        );
                    } else {
                        bangsal.setText(
                            Sequel.cariIsi("select nm_bangsal from bangsal "
                                    + "inner join kamar inner join kamar_inap "
                                    + "on bangsal.kd_bangsal=kamar.kd_bangsal and kamar_inap.kd_kamar=kamar.kd_kamar "
                                    + "where no_rawat=? order by tgl_masuk desc limit 1 ",rs.getString("no_rawat")));
                    }
//                    bangsal.setText(rs.getString("nm_bangsal"));
                    diagnosa.setText(diagnosa1);
                    if(Sequel.cariInteger("select count(pemantauan_anestesi_lokal.no_rawat) from pemantauan_anestesi_lokal where pemantauan_anestesi_lokal.no_rawat=? ",TNoRw.getText())>0){
                        sudah_terisi = 1;
                        ceki();
                    }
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
        BtnSimpan.setEnabled(akses.getpenilaian_pre_anestesi());
        BtnHapus.setEnabled(akses.getpenilaian_pre_anestesi());
        BtnEdit.setEnabled(akses.getpenilaian_pre_anestesi());
        BtnEdit.setEnabled(akses.getpenilaian_pre_anestesi());
//         if(akses.getjml2()>=1){
//            kdperawat.setEditable(false);
////            dpjp.setEditable(false);
//            BtnDokter.setEnabled(false);
//            kdperawat.setText(akses.getkode());
//            perawat.setText(petugas.tampil3(kdperawat.getText()));
//            if(kdperawat.getText().equals("")){
//                kdperawat.setText("");
//                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
//            }
//        }    
       
    }
      
    private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";
                
                Date now = Calendar.getInstance().getTime();

                // Mengambil nilaj JAM, MENIT, dan DETIK Sekarang
                if(ChkKejadian.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkKejadian.isSelected()==false){
                    nilai_jam =Jam1.getSelectedIndex();
                    nilai_menit =Menit1.getSelectedIndex();
                    nilai_detik =Detik1.getSelectedIndex();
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
                Jam1.setSelectedItem(jam);
                Menit1.setSelectedItem(menit);
                Detik1.setSelectedItem(detik);
            }
        };
        // Timer
        new Timer(1000, taskPerformer).start();
    }

    
    
    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from pemantauan_anestesi_lokal where no_rawat=? and tanggal=?",2,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
            JOptionPane.showMessageDialog(null,"Berhasil menghapus data..!!");
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }
    
    private void hapusdetail() {
        if(Sequel.queryu2tf("delete from pemantauan_anestesi_lokal_detail where no_rawat=? and jam_anestesi=?",2,new String[]{
            tbObat1.getValueAt(tbObat1.getSelectedRow(),0).toString(),tbObat1.getValueAt(tbObat1.getSelectedRow(),1).toString()
        })==true){
            tabMode2.removeRow(tbObat1.getSelectedRow());
            LCount.setText(""+tabMode2.getRowCount());
            TabRawat.setSelectedIndex(1);
            JOptionPane.showMessageDialog(null,"Berhasil menghapus data..!!");
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {
        if(Sequel.mengedittf("pemantauan_anestesi_lokal","no_rawat=? and tanggal=?",
                "no_rawat=?,tanggal=?,bangsal=?,diagnosa=?,proc_operasi=?,teknik_anestesi=?,diag_pra_bedah=?,diag_pasca_bedah=?,"+
                "bb=?,tb=?,alergi=?,td=?,nadi=?,suhu=?,"+
                "jalan_nafas=?,jalan_nafas_ket=?,obat_anestesi=?,obat_diencerkan=?,jenis_pengencer=?,jml_obat=?,lokasi_anestesi=?,jam_pemberian=?,adrenalin=?,dosis=?,"+
                "kejadian_penting=?,penanganan=?,kd_dokter=?",29,new String[]{
                TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam1.getSelectedItem()+":"+Menit1.getSelectedItem()+":"+Detik1.getSelectedItem(),
                bangsal.getText(),diagnosa.getText(),pros_operasi.getText(),teknik_anestesi.getText(),diag_pra_bedah.getText(),diag_pasca_bedah.getText(),
                bb.getText(),tb.getText(),cmbAlergi.getSelectedItem().toString(),
                td.getText(),nadi.getText(),suhu.getText(),
                cmbNafas.getSelectedItem().toString(),nafas_ket.getText(),obat_anestesi.getText(),cmbDiencerkan.getSelectedItem().toString(),
                jns_pengencer.getText(),jml_obat.getText(),lokasi_anestesi.getText(),Jam2.getSelectedItem()+":"+Menit2.getSelectedItem()+":"+Detik2.getSelectedItem(),
                cmbAdrenalin.getSelectedItem().toString(),dosis.getText(),
                kejadian_penting.getText(),penanganan.getText(),kdperawat.getText(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(), tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
            })==true){
//            JOptionPane.showMessageDialog(rootPane, tbObat1.getValueAt(tbObat1.getSelectedRow(),0).toString()+" "+tbObat1.getValueAt(tbObat1.getSelectedRow(),1).toString());
                Sequel.mengedittf("pemantauan_anestesi_lokal_detail","no_rawat=? and jam_anestesi=?",
                    "no_rawat=?,jam_anestesi=?,td=?,nadi=?,suhu=?,spo2=?",8,new String[]{
                    TNoRw.getText(),Jam3.getSelectedItem()+":"+Menit3.getSelectedItem()+":"+Detik3.getSelectedItem(),
                    td_pantau.getText(),nadi_pantau.getText(),suhu_pantau.getText(),oksigen_pantau.getText(),
                    tbObat1.getValueAt(tbObat1.getSelectedRow(),0).toString(), tbObat1.getValueAt(tbObat1.getSelectedRow(),1).toString()
                });
                tampil();
                terakhirrawat();
                emptTeks();
                JOptionPane.showMessageDialog(rootPane, "Data Berhasil Diubah!!!");
                TabRawat.setSelectedIndex(1);
        }
     }
    
    private void ceki() {
        try {
            ps=koneksi.prepareStatement(
                    "SELECT * " +
                    "FROM pemantauan_anestesi_lokal " +
                    "WHERE pemantauan_anestesi_lokal.no_rawat = ? " +
                    "LIMIT 1");

            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    ChkKejadian.setSelected(false);
                    bangsal.setText(rs.getString("bangsal"));
                    diagnosa.setText(rs.getString("diagnosa"));
                    pros_operasi.setText(rs.getString("proc_operasi"));
                    teknik_anestesi.setText(rs.getString("teknik_anestesi"));
                    diag_pra_bedah.setText(rs.getString("diag_pra_bedah"));
                    diag_pasca_bedah.setText(rs.getString("diag_pasca_bedah"));
                    
                    Date tanggal = rs.getDate("tanggal");
                    Tanggal.setDate(tanggal);

                    Jam1.setSelectedItem(rs.getString("tanggal").substring(11,13));
                    Menit1.setSelectedItem(rs.getString("tanggal").substring(14,16));
                    Detik1.setSelectedItem(rs.getString("tanggal").substring(17,19));
                    bb.setText(rs.getString("bb"));
                    tb.setText(rs.getString("tb"));
                    cmbAlergi.setSelectedItem(rs.getString("alergi"));
                    td.setText(rs.getString("td"));
                    nadi.setText(rs.getString("nadi"));
                    suhu.setText(rs.getString("suhu"));
                    cmbNafas.setSelectedItem(rs.getString("jalan_nafas"));
                    nafas_ket.setText(rs.getString("jalan_nafas_ket"));
                    obat_anestesi.setText(rs.getString("obat_anestesi"));
                    cmbDiencerkan.setSelectedItem(rs.getString("obat_diencerkan"));
                    jns_pengencer.setText(rs.getString("jenis_pengencer"));
                    jml_obat.setText(rs.getString("jml_obat"));
                    lokasi_anestesi.setText(rs.getString("lokasi_anestesi"));
                    Jam2.setSelectedItem(rs.getString("jam_pemberian").substring(0,2));
                    Menit2.setSelectedItem(rs.getString("jam_pemberian").substring(3,5));
                    Detik2.setSelectedItem(rs.getString("jam_pemberian").substring(6,8));
                    cmbAdrenalin.setSelectedItem(rs.getString("adrenalin"));
                    dosis.setText(rs.getString("dosis"));
                    kejadian_penting.setText(rs.getString("kejadian_penting"));
                    penanganan.setText(rs.getString("penanganan"));
                    terakhirrawat();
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
    
    public void tampildetail() {
        Valid.tabelKosong(tabMode2);
        try{
            ps=koneksi.prepareStatement(
                          "SELECT "+
                          "pemantauan_anestesi_lokal_detail.no_rawat,"+
                          "pemantauan_anestesi_lokal_detail.jam_anestesi,"+
                          "pemantauan_anestesi_lokal_detail.td,"+
                          "pemantauan_anestesi_lokal_detail.nadi,"+
                          "pemantauan_anestesi_lokal_detail.suhu,"+
                          "pemantauan_anestesi_lokal_detail.spo2 "+    
                        "FROM pemantauan_anestesi_lokal_detail "+
                        "WHERE pemantauan_anestesi_lokal_detail.no_rawat = ? ORDER BY pemantauan_anestesi_lokal_detail.jam_anestesi ");
                
            try {
                ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//                ps.setString(2,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());  
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode2.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("jam_anestesi"),rs.getString("td"),rs.getString("nadi"),rs.getString("suhu"),rs.getString("spo2")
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
    
    private void terakhirrawat(){
        if(Sequel.cariInteger("select count(pemantauan_anestesi_lokal_detail.no_rawat) from pemantauan_anestesi_lokal_detail where pemantauan_anestesi_lokal_detail.no_rawat=? ",TNoRw.getText())>0){
            String jampantau = Sequel.cariIsi("select pemantauan_anestesi_lokal_detail.jam_anestesi from pemantauan_anestesi_lokal_detail where pemantauan_anestesi_lokal_detail.no_rawat=? order by pemantauan_anestesi_lokal_detail.jam_anestesi desc limit 1",TNoRw.getText());
            jamterakhir.setText(jampantau);
            jLabel34.setVisible(true);
            jLabel36.setVisible(true);
            jamterakhir.setVisible(true);
        }
    }

}

