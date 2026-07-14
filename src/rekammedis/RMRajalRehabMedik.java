/*
 * Kontribusi dari MDSI AMINO HOSPITAL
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
import kepegawaian.DlgCariPetugas;
import kepegawaian.DlgCariDokter;
import laporan.DlgCariPenyakit;
import inventory.DlgCariSOAP;


/**
 *
 * @author perpustakaan
 */
public final class RMRajalRehabMedik extends javax.swing.JDialog {
    private final DefaultTableModel tabMode, tabMode2;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private DlgCariSOAP soap=new DlgCariSOAP(null,false);
    private PreparedStatement ps, ps2;
    private ResultSet rs, rs2;
    private int i=0,pilihan=0;
    private DlgCariDokter petugas=new DlgCariDokter(null,false);
    private StringBuilder htmlContent;
    private String finger="";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMRajalRehabMedik(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        jikaYa.setVisible(false);
        jLabel49.setVisible(false);
        BtnPrint.setVisible(false);
        MnPenilaianMedis1.setVisible(false);
        jLabel12.setVisible(false);
        jLabel13.setVisible(false);
        jLabel14.setVisible(false);
        jLabel35.setVisible(false);
        jLabel36.setVisible(false);
        jLabel37.setVisible(false);
        jLabel38.setVisible(false);
        jLabel39.setVisible(false);
        jLabel49.setVisible(false);
        jLabel50.setVisible(false);
        scrollPane8.setVisible(false);
        scrollPane9.setVisible(false);
        scrollPane10.setVisible(false);
        scrollPane11.setVisible(false);
        scrollPane15.setVisible(false);
        Diagnosa.setVisible(false);
        Diagnosa1.setVisible(false);
        Penunjang.setVisible(false);
        cmbSuspek.setVisible(false);
        jikaYa.setVisible(false);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Kode","Dokter Rehab","Tanggal","Siklus ke-","Kunjungan ke=","Anamnesa","Pemeriksaan Fisik & Uji Fungsi","Diagnosa Medis",
            "Diagnosa Fungsi","Pemeriksaan Penunjang","Tata Laksana KFR","Anjuran","Evaluasi","Suspek Penyakit Akibat Kerja","Keterangan","Jenis Laporan"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 21; i++) {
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
                column.setPreferredWidth(55);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(115);
            }else if(i==8){
                column.setPreferredWidth(72);
            }else if(i==9){
                column.setPreferredWidth(62);
            }else if(i==10){
                column.setPreferredWidth(85);
            }else if(i==11){
                column.setPreferredWidth(165);
            }else if(i==12){
                column.setPreferredWidth(71);
            }else if(i==13){
                column.setPreferredWidth(79);
            }else if(i==14){
                column.setPreferredWidth(103);
            }else if(i==15){
                column.setPreferredWidth(99);
            }else if(i==16){
                column.setPreferredWidth(150);
            }else if(i==17){
                column.setPreferredWidth(196);
            }else if(i==18){
                column.setPreferredWidth(185);
            }else if(i==19){
                column.setPreferredWidth(185);
            }else if(i==19){
                column.setPreferredWidth(100);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Kode","Dokter Rehab","Tanggal","Siklus ke-","Kunjungan ke=","Subjective","Objective","Assesment",
            "Goal of Treatment","Program","Edukasi","Frekuensi","Rencana","Jenis Laporan"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat1.setModel(tabMode2);
        tbObat1.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 19; i++) {
            TableColumn column = tbObat1.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(55);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(115);
            }else if(i==8){
                column.setPreferredWidth(72);
            }else if(i==9){
                column.setPreferredWidth(62);
            }else if(i==10){
                column.setPreferredWidth(85);
            }else if(i==11){
                column.setPreferredWidth(165);
            }else if(i==12){
                column.setPreferredWidth(71);
            }else if(i==13){
                column.setPreferredWidth(79);
            }else if(i==14){
                column.setPreferredWidth(103);
            }else if(i==15){
                column.setPreferredWidth(99);
            }else if(i==16){
                column.setPreferredWidth(150);
            }else if(i==17){
                column.setPreferredWidth(196);
            }else if(i==18){
                column.setPreferredWidth(100);
            }
        }
        tbObat1.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));

        KetLokalis.setDocument(new batasInput((int)3000).getKata(KetLokalis));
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
        
        petugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){
                    KdPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                    KdPetugas.requestFocus();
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
        
        soap.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {;}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(soap.getTable().getSelectedRow()!= -1){  
                    if(pilihan==1){
                        Subject.setText(soap.getTable().getValueAt(soap.getTable().getSelectedRow(),0).toString());
                        Subject.requestFocus();
                    }else if(pilihan==2){
                        Object.setText(soap.getTable().getValueAt(soap.getTable().getSelectedRow(),0).toString());
                        Object.requestFocus();
                    }else if(pilihan==3){
                        Assesmen.setText(soap.getTable().getValueAt(soap.getTable().getSelectedRow(),0).toString());
                        Assesmen.requestFocus();
                    }else if(pilihan==4){
                        Rencana.setText(soap.getTable().getValueAt(soap.getTable().getSelectedRow(),0).toString());
                        Rencana.requestFocus();
                    }else if(pilihan==5){
                        got.setText(soap.getTable().getValueAt(soap.getTable().getSelectedRow(),0).toString());
                        program.setText(soap.getTable().getValueAt(soap.getTable().getSelectedRow(),0).toString());
                        edukasi.setText(soap.getTable().getValueAt(soap.getTable().getSelectedRow(),0).toString());
                        frekuensi.setText(soap.getTable().getValueAt(soap.getTable().getSelectedRow(),0).toString());
                        got.requestFocus();
                    }     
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
        MnPenilaianMedis1 = new javax.swing.JMenuItem();
        KetLokalis = new widget.TextArea();
        WindowPilihID = new javax.swing.JDialog();
        internalFrame4 = new widget.InternalFrame();
        BtnCloseIn1 = new widget.Button();
        BtnSimpan1 = new widget.Button();
        jLabel15 = new widget.Label();
        kddokter = new widget.TextBox();
        kdSiklus1 = new widget.ComboBox();
        jPopupMenu2 = new javax.swing.JPopupMenu();
        MnPenilaianMedis2 = new javax.swing.JMenuItem();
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
        jSeparator14 = new javax.swing.JSeparator();
        jLabel34 = new widget.Label();
        jLabel48 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        label14 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel10 = new widget.Label();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        scrollPane8 = new widget.ScrollPane();
        Anamnesa = new widget.TextArea();
        jLabel35 = new widget.Label();
        scrollPane10 = new widget.ScrollPane();
        PemeriksaanFisik = new widget.TextArea();
        jLabel12 = new widget.Label();
        Diagnosa = new widget.TextBox();
        jLabel13 = new widget.Label();
        Diagnosa1 = new widget.TextBox();
        jLabel14 = new widget.Label();
        jikaYa = new widget.TextBox();
        jLabel36 = new widget.Label();
        scrollPane9 = new widget.ScrollPane();
        KFR = new widget.TextArea();
        jLabel37 = new widget.Label();
        scrollPane11 = new widget.ScrollPane();
        Anjuran = new widget.TextArea();
        jLabel38 = new widget.Label();
        scrollPane15 = new widget.ScrollPane();
        Evaluasi = new widget.TextArea();
        jLabel49 = new widget.Label();
        cmbSuspek = new widget.ComboBox();
        Penunjang = new widget.TextBox();
        jLabel50 = new widget.Label();
        kdSiklus = new widget.ComboBox();
        jLabel51 = new widget.Label();
        KunjunganKe = new widget.TextBox();
        jLabel52 = new widget.Label();
        jenisLaporan = new widget.ComboBox();
        jLabel101 = new widget.Label();
        scrollPane12 = new widget.ScrollPane();
        Subject = new widget.TextArea();
        jLabel102 = new widget.Label();
        scrollPane13 = new widget.ScrollPane();
        Object = new widget.TextArea();
        scrollPane14 = new widget.ScrollPane();
        Assesmen = new widget.TextArea();
        jLabel104 = new widget.Label();
        scrollPane16 = new widget.ScrollPane();
        Rencana = new widget.TextArea();
        jLabel105 = new widget.Label();
        btnCariSub = new widget.Button();
        btnCariObj = new widget.Button();
        btnCariProc = new widget.Button();
        btnCariAss = new widget.Button();
        jLabel106 = new widget.Label();
        jLabel39 = new widget.Label();
        jLabel40 = new widget.Label();
        jLabel41 = new widget.Label();
        jLabel42 = new widget.Label();
        scrollPane17 = new widget.ScrollPane();
        program = new widget.TextArea();
        scrollPane18 = new widget.ScrollPane();
        got = new widget.TextArea();
        frekuensi = new widget.TextBox();
        edukasi = new widget.TextBox();
        btnCariAss1 = new widget.Button();
        internalFrame5 = new widget.InternalFrame();
        Scroll1 = new widget.ScrollPane();
        tbObat1 = new widget.Table();
        panelGlass10 = new widget.panelisi();
        jLabel20 = new widget.Label();
        DTPCari3 = new widget.Tanggal();
        jLabel22 = new widget.Label();
        DTPCari4 = new widget.Tanggal();
        jLabel8 = new widget.Label();
        TCari1 = new widget.TextBox();
        BtnCari1 = new widget.Button();
        jLabel9 = new widget.Label();
        LCount1 = new widget.Label();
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
        MnPenilaianMedis.setText("Laporan Penilaian Rehab Medis");
        MnPenilaianMedis.setName("MnPenilaianMedis"); // NOI18N
        MnPenilaianMedis.setPreferredSize(new java.awt.Dimension(220, 26));
        MnPenilaianMedis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianMedisActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianMedis);

        MnPenilaianMedis1.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianMedis1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianMedis1.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianMedis1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianMedis1.setText("Cetak Satu Siklus");
        MnPenilaianMedis1.setName("MnPenilaianMedis1"); // NOI18N
        MnPenilaianMedis1.setPreferredSize(new java.awt.Dimension(220, 26));
        MnPenilaianMedis1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianMedis1ActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianMedis1);

        KetLokalis.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        KetLokalis.setColumns(20);
        KetLokalis.setRows(5);
        KetLokalis.setName("KetLokalis"); // NOI18N
        KetLokalis.setPreferredSize(new java.awt.Dimension(182, 92));
        KetLokalis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetLokalisKeyPressed(evt);
            }
        });

        WindowPilihID.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowPilihID.setName("WindowPilihID"); // NOI18N
        WindowPilihID.setUndecorated(true);
        WindowPilihID.setResizable(false);

        internalFrame4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pilih ID Siklus ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 70, 50))); // NOI18N
        internalFrame4.setName("internalFrame4"); // NOI18N
        internalFrame4.setLayout(null);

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
        internalFrame4.add(BtnCloseIn1);
        BtnCloseIn1.setBounds(330, 30, 100, 30);

        BtnSimpan1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/print.png"))); // NOI18N
        BtnSimpan1.setMnemonic('S');
        BtnSimpan1.setText("Print");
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
        BtnSimpan1.setBounds(240, 30, 100, 30);

        jLabel15.setText("No RM");
        jLabel15.setName("jLabel15"); // NOI18N
        internalFrame4.add(jLabel15);
        jLabel15.setBounds(0, 32, 77, 23);

        kddokter.setName("kddokter"); // NOI18N
        kddokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kddokterKeyPressed(evt);
            }
        });
        internalFrame4.add(kddokter);
        kddokter.setBounds(81, 32, 100, 23);

        kdSiklus1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15" }));
        kdSiklus1.setName("kdSiklus1"); // NOI18N
        kdSiklus1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kdSiklus1ActionPerformed(evt);
            }
        });
        kdSiklus1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdSiklus1KeyPressed(evt);
            }
        });
        internalFrame4.add(kdSiklus1);
        kdSiklus1.setBounds(190, 30, 40, 23);

        WindowPilihID.getContentPane().add(internalFrame4, java.awt.BorderLayout.CENTER);

        jPopupMenu2.setName("jPopupMenu2"); // NOI18N

        MnPenilaianMedis2.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianMedis2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianMedis2.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianMedis2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianMedis2.setText("Laporan Penilaian Rehab Medis");
        MnPenilaianMedis2.setName("MnPenilaianMedis2"); // NOI18N
        MnPenilaianMedis2.setPreferredSize(new java.awt.Dimension(220, 26));
        MnPenilaianMedis2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianMedis2ActionPerformed(evt);
            }
        });
        jPopupMenu2.add(MnPenilaianMedis2);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rawat Jalan Rehabilitasi Medis ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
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
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 650));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(870, 450));
        FormInput.setLayout(null);

        jSeparator14.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator14.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator14.setName("jSeparator14"); // NOI18N
        FormInput.add(jSeparator14);
        jSeparator14.setBounds(0, 861, 880, 0);

        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel34.setText("d. Frekuensi Kunjungan:");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(30, 500, 200, 23);

        jLabel48.setText("Kunjungan ke-");
        jLabel48.setName("jLabel48"); // NOI18N
        FormInput.add(jLabel48);
        jLabel48.setBounds(430, 100, 70, 23);

        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(84, 10, 131, 23);

        TPasien.setEditable(false);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(319, 10, 250, 23);

        TNoRM.setEditable(false);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(217, 10, 100, 23);

        label14.setText("Dokter :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(0, 40, 80, 23);

        KdPetugas.setEditable(false);
        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KdPetugasActionPerformed(evt);
            }
        });
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(80, 40, 100, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(186, 40, 185, 23);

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
        BtnDokter.setBounds(373, 40, 28, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 80, 23);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(415, 40, 57, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "24-11-2025 14:52:44" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.setOpaque(false);
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(476, 40, 130, 23);

        jSeparator4.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator4.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator4.setName("jSeparator4"); // NOI18N
        FormInput.add(jSeparator4);
        jSeparator4.setBounds(0, 80, 880, 3);

        jSeparator6.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator6.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator6.setName("jSeparator6"); // NOI18N
        FormInput.add(jSeparator6);
        jSeparator6.setBounds(0, 620, 880, 1);

        scrollPane8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane8.setName("scrollPane8"); // NOI18N

        Anamnesa.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Anamnesa.setColumns(20);
        Anamnesa.setRows(3);
        Anamnesa.setName("Anamnesa"); // NOI18N
        Anamnesa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AnamnesaKeyPressed(evt);
            }
        });
        scrollPane8.setViewportView(Anamnesa);

        FormInput.add(scrollPane8);
        scrollPane8.setBounds(40, 670, 330, 43);

        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel35.setText("Pemeriksaan Fisik dan Uji Fungsi :");
        jLabel35.setName("jLabel35"); // NOI18N
        FormInput.add(jLabel35);
        jLabel35.setBounds(30, 720, 170, 23);

        scrollPane10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane10.setName("scrollPane10"); // NOI18N

        PemeriksaanFisik.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        PemeriksaanFisik.setColumns(20);
        PemeriksaanFisik.setRows(3);
        PemeriksaanFisik.setName("PemeriksaanFisik"); // NOI18N
        PemeriksaanFisik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PemeriksaanFisikKeyPressed(evt);
            }
        });
        scrollPane10.setViewportView(PemeriksaanFisik);

        FormInput.add(scrollPane10);
        scrollPane10.setBounds(40, 740, 330, 43);

        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel12.setText("Diagnosa Medis :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(30, 800, 130, 23);

        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        FormInput.add(Diagnosa);
        Diagnosa.setBounds(160, 800, 210, 23);

        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel13.setText("Diagnosa Fungsi :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(30, 830, 130, 23);

        Diagnosa1.setName("Diagnosa1"); // NOI18N
        Diagnosa1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Diagnosa1KeyPressed(evt);
            }
        });
        FormInput.add(Diagnosa1);
        Diagnosa1.setBounds(160, 830, 210, 23);

        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel14.setText("Pemeriksaan  penunjang:");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(30, 860, 130, 23);

        jikaYa.setText("-");
        jikaYa.setName("jikaYa"); // NOI18N
        jikaYa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jikaYaKeyPressed(evt);
            }
        });
        FormInput.add(jikaYa);
        jikaYa.setBounds(740, 860, 110, 23);

        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel36.setText("Tata Laksana KFR : ");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(460, 650, 110, 23);

        scrollPane9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane9.setName("scrollPane9"); // NOI18N

        KFR.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        KFR.setColumns(20);
        KFR.setRows(3);
        KFR.setName("KFR"); // NOI18N
        KFR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KFRKeyPressed(evt);
            }
        });
        scrollPane9.setViewportView(KFR);

        FormInput.add(scrollPane9);
        scrollPane9.setBounds(470, 670, 330, 43);

        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel37.setText("Anjuran :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(460, 720, 70, 23);

        scrollPane11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane11.setName("scrollPane11"); // NOI18N

        Anjuran.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Anjuran.setColumns(20);
        Anjuran.setRows(3);
        Anjuran.setName("Anjuran"); // NOI18N
        Anjuran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AnjuranKeyPressed(evt);
            }
        });
        scrollPane11.setViewportView(Anjuran);

        FormInput.add(scrollPane11);
        scrollPane11.setBounds(470, 740, 330, 43);

        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel38.setText("Evaluasi :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(460, 790, 70, 23);

        scrollPane15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane15.setName("scrollPane15"); // NOI18N

        Evaluasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Evaluasi.setColumns(20);
        Evaluasi.setRows(3);
        Evaluasi.setName("Evaluasi"); // NOI18N
        Evaluasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EvaluasiKeyPressed(evt);
            }
        });
        scrollPane15.setViewportView(Evaluasi);

        FormInput.add(scrollPane15);
        scrollPane15.setBounds(470, 810, 330, 43);

        jLabel49.setText("Jika Ya :");
        jLabel49.setName("jLabel49"); // NOI18N
        FormInput.add(jLabel49);
        jLabel49.setBounds(690, 860, 50, 23);

        cmbSuspek.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbSuspek.setName("cmbSuspek"); // NOI18N
        cmbSuspek.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbSuspekItemStateChanged(evt);
            }
        });
        cmbSuspek.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbSuspekKeyPressed(evt);
            }
        });
        FormInput.add(cmbSuspek);
        cmbSuspek.setBounds(610, 860, 80, 23);

        Penunjang.setName("Penunjang"); // NOI18N
        Penunjang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenunjangKeyPressed(evt);
            }
        });
        FormInput.add(Penunjang);
        Penunjang.setBounds(160, 860, 213, 23);

        jLabel50.setText("Suspek penyakit akibat kerja");
        jLabel50.setName("jLabel50"); // NOI18N
        FormInput.add(jLabel50);
        jLabel50.setBounds(460, 860, 140, 23);

        kdSiklus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));
        kdSiklus.setName("kdSiklus"); // NOI18N
        kdSiklus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kdSiklusActionPerformed(evt);
            }
        });
        kdSiklus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdSiklusKeyPressed(evt);
            }
        });
        FormInput.add(kdSiklus);
        kdSiklus.setBounds(500, 100, 40, 23);

        jLabel51.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel51.setText("Jenis Laporan");
        jLabel51.setName("jLabel51"); // NOI18N
        FormInput.add(jLabel51);
        jLabel51.setBounds(40, 100, 80, 23);

        KunjunganKe.setName("KunjunganKe"); // NOI18N
        KunjunganKe.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KunjunganKeKeyPressed(evt);
            }
        });
        FormInput.add(KunjunganKe);
        KunjunganKe.setBounds(380, 100, 40, 23);

        jLabel52.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel52.setText("Program siklus ke-");
        jLabel52.setName("jLabel52"); // NOI18N
        FormInput.add(jLabel52);
        jLabel52.setBounds(290, 100, 120, 23);

        jenisLaporan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Assesmen", "Evaluasi" }));
        jenisLaporan.setName("jenisLaporan"); // NOI18N
        jenisLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jenisLaporanActionPerformed(evt);
            }
        });
        jenisLaporan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jenisLaporanKeyPressed(evt);
            }
        });
        FormInput.add(jenisLaporan);
        jenisLaporan.setBounds(130, 100, 100, 23);

        jLabel101.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel101.setText("Subjective :");
        jLabel101.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel101.setName("jLabel101"); // NOI18N
        FormInput.add(jLabel101);
        jLabel101.setBounds(20, 140, 210, 23);

        scrollPane12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane12.setName("scrollPane12"); // NOI18N

        Subject.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Subject.setColumns(20);
        Subject.setRows(5);
        Subject.setName("Subject"); // NOI18N
        Subject.setPreferredSize(new java.awt.Dimension(102, 52));
        Subject.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SubjectKeyPressed(evt);
            }
        });
        scrollPane12.setViewportView(Subject);

        FormInput.add(scrollPane12);
        scrollPane12.setBounds(20, 160, 766, 43);

        jLabel102.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel102.setText("Objective :");
        jLabel102.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel102.setName("jLabel102"); // NOI18N
        FormInput.add(jLabel102);
        jLabel102.setBounds(20, 210, 210, 23);

        scrollPane13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane13.setName("scrollPane13"); // NOI18N

        Object.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Object.setColumns(20);
        Object.setRows(5);
        Object.setName("Object"); // NOI18N
        Object.setPreferredSize(new java.awt.Dimension(102, 52));
        Object.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ObjectKeyPressed(evt);
            }
        });
        scrollPane13.setViewportView(Object);

        FormInput.add(scrollPane13);
        scrollPane13.setBounds(20, 230, 766, 43);

        scrollPane14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane14.setName("scrollPane14"); // NOI18N

        Assesmen.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Assesmen.setColumns(20);
        Assesmen.setRows(5);
        Assesmen.setName("Assesmen"); // NOI18N
        Assesmen.setPreferredSize(new java.awt.Dimension(102, 52));
        Assesmen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AssesmenKeyPressed(evt);
            }
        });
        scrollPane14.setViewportView(Assesmen);

        FormInput.add(scrollPane14);
        scrollPane14.setBounds(20, 300, 766, 43);

        jLabel104.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel104.setText("Rencana Tindak Lanjut (Evaluasi/Rujuk/Selesai)*");
        jLabel104.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel104.setName("jLabel104"); // NOI18N
        FormInput.add(jLabel104);
        jLabel104.setBounds(20, 540, 290, 23);

        scrollPane16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane16.setName("scrollPane16"); // NOI18N

        Rencana.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Rencana.setColumns(20);
        Rencana.setRows(5);
        Rencana.setName("Rencana"); // NOI18N
        Rencana.setPreferredSize(new java.awt.Dimension(102, 52));
        Rencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaKeyPressed(evt);
            }
        });
        scrollPane16.setViewportView(Rencana);

        FormInput.add(scrollPane16);
        scrollPane16.setBounds(20, 560, 766, 43);

        jLabel105.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel105.setText("Assesment :");
        jLabel105.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel105.setName("jLabel105"); // NOI18N
        FormInput.add(jLabel105);
        jLabel105.setBounds(20, 280, 210, 23);

        btnCariSub.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnCariSub.setMnemonic('2');
        btnCariSub.setToolTipText("ALt+2");
        btnCariSub.setName("btnCariSub"); // NOI18N
        btnCariSub.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariSubActionPerformed(evt);
            }
        });
        btnCariSub.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariSubKeyPressed(evt);
            }
        });
        FormInput.add(btnCariSub);
        btnCariSub.setBounds(790, 160, 28, 23);

        btnCariObj.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnCariObj.setMnemonic('2');
        btnCariObj.setToolTipText("ALt+2");
        btnCariObj.setName("btnCariObj"); // NOI18N
        btnCariObj.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariObjActionPerformed(evt);
            }
        });
        btnCariObj.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariObjKeyPressed(evt);
            }
        });
        FormInput.add(btnCariObj);
        btnCariObj.setBounds(790, 230, 28, 23);

        btnCariProc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnCariProc.setMnemonic('2');
        btnCariProc.setToolTipText("ALt+2");
        btnCariProc.setName("btnCariProc"); // NOI18N
        btnCariProc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariProcActionPerformed(evt);
            }
        });
        btnCariProc.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariProcKeyPressed(evt);
            }
        });
        FormInput.add(btnCariProc);
        btnCariProc.setBounds(790, 560, 28, 23);

        btnCariAss.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnCariAss.setMnemonic('2');
        btnCariAss.setToolTipText("ALt+2");
        btnCariAss.setName("btnCariAss"); // NOI18N
        btnCariAss.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariAssActionPerformed(evt);
            }
        });
        btnCariAss.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariAssKeyPressed(evt);
            }
        });
        FormInput.add(btnCariAss);
        btnCariAss.setBounds(790, 300, 28, 23);

        jLabel106.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel106.setText("Planning :");
        jLabel106.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel106.setName("jLabel106"); // NOI18N
        FormInput.add(jLabel106);
        jLabel106.setBounds(20, 350, 290, 23);

        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel39.setText("Anamnesa :");
        jLabel39.setName("jLabel39"); // NOI18N
        FormInput.add(jLabel39);
        jLabel39.setBounds(30, 650, 70, 23);

        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel40.setText("a. Goal of Treatment:");
        jLabel40.setFont(new java.awt.Font("Tahoma", 2, 11)); // NOI18N
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(30, 370, 120, 23);

        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel41.setText("b. Tindakan/Program Rehabilitasi Medik:");
        jLabel41.setName("jLabel41"); // NOI18N
        FormInput.add(jLabel41);
        jLabel41.setBounds(30, 420, 200, 23);

        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel42.setText("c. Edukasi:");
        jLabel42.setName("jLabel42"); // NOI18N
        FormInput.add(jLabel42);
        jLabel42.setBounds(30, 470, 200, 23);

        scrollPane17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane17.setName("scrollPane17"); // NOI18N

        program.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        program.setColumns(20);
        program.setRows(5);
        program.setName("program"); // NOI18N
        program.setPreferredSize(new java.awt.Dimension(102, 52));
        program.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                programKeyPressed(evt);
            }
        });
        scrollPane17.setViewportView(program);

        FormInput.add(scrollPane17);
        scrollPane17.setBounds(230, 420, 560, 40);

        scrollPane18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane18.setName("scrollPane18"); // NOI18N

        got.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        got.setColumns(20);
        got.setRows(5);
        got.setName("got"); // NOI18N
        got.setPreferredSize(new java.awt.Dimension(102, 52));
        got.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                gotKeyPressed(evt);
            }
        });
        scrollPane18.setViewportView(got);

        FormInput.add(scrollPane18);
        scrollPane18.setBounds(140, 370, 650, 40);

        frekuensi.setName("frekuensi"); // NOI18N
        frekuensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                frekuensiKeyPressed(evt);
            }
        });
        FormInput.add(frekuensi);
        frekuensi.setBounds(160, 500, 630, 23);

        edukasi.setName("edukasi"); // NOI18N
        edukasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                edukasiKeyPressed(evt);
            }
        });
        FormInput.add(edukasi);
        edukasi.setBounds(100, 470, 690, 23);

        btnCariAss1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnCariAss1.setMnemonic('2');
        btnCariAss1.setToolTipText("ALt+2");
        btnCariAss1.setName("btnCariAss1"); // NOI18N
        btnCariAss1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariAss1ActionPerformed(evt);
            }
        });
        btnCariAss1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariAss1KeyPressed(evt);
            }
        });
        FormInput.add(btnCariAss1);
        btnCariAss1.setBounds(790, 370, 28, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Penilaian", internalFrame2);

        internalFrame5.setBorder(null);
        internalFrame5.setName("internalFrame5"); // NOI18N
        internalFrame5.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll1.setName("Scroll1"); // NOI18N
        Scroll1.setOpaque(true);
        Scroll1.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat1.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat1.setComponentPopupMenu(jPopupMenu2);
        tbObat1.setName("tbObat1"); // NOI18N
        tbObat1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObat1MouseClicked(evt);
            }
        });
        tbObat1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObat1KeyPressed(evt);
            }
        });
        Scroll1.setViewportView(tbObat1);

        internalFrame5.add(Scroll1, java.awt.BorderLayout.CENTER);

        panelGlass10.setName("panelGlass10"); // NOI18N
        panelGlass10.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel20.setText("Tgl.Asuhan :");
        jLabel20.setName("jLabel20"); // NOI18N
        jLabel20.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass10.add(jLabel20);

        DTPCari3.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "25-11-2025" }));
        DTPCari3.setDisplayFormat("dd-MM-yyyy");
        DTPCari3.setName("DTPCari3"); // NOI18N
        DTPCari3.setOpaque(false);
        DTPCari3.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass10.add(DTPCari3);

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("s.d.");
        jLabel22.setName("jLabel22"); // NOI18N
        jLabel22.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass10.add(jLabel22);

        DTPCari4.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "25-11-2025" }));
        DTPCari4.setDisplayFormat("dd-MM-yyyy");
        DTPCari4.setName("DTPCari4"); // NOI18N
        DTPCari4.setOpaque(false);
        DTPCari4.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass10.add(DTPCari4);

        jLabel8.setText("Key Word :");
        jLabel8.setName("jLabel8"); // NOI18N
        jLabel8.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass10.add(jLabel8);

        TCari1.setName("TCari1"); // NOI18N
        TCari1.setPreferredSize(new java.awt.Dimension(195, 23));
        TCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCari1KeyPressed(evt);
            }
        });
        panelGlass10.add(TCari1);

        BtnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari1.setMnemonic('3');
        BtnCari1.setToolTipText("Alt+3");
        BtnCari1.setName("BtnCari1"); // NOI18N
        BtnCari1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari1ActionPerformed(evt);
            }
        });
        BtnCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCari1KeyPressed(evt);
            }
        });
        panelGlass10.add(BtnCari1);

        jLabel9.setText("Record :");
        jLabel9.setName("jLabel9"); // NOI18N
        jLabel9.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass10.add(jLabel9);

        LCount1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount1.setText("0");
        LCount1.setName("LCount1"); // NOI18N
        LCount1.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass10.add(LCount1);

        internalFrame5.add(panelGlass10, java.awt.BorderLayout.PAGE_END);

        TabRawat.addTab("Data Penilaian", internalFrame5);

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
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "24-11-2025" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "24-11-2025" }));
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

        TabRawat.addTab("Data Penilaian Lama", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");            
        }else{
            if(Sequel.menyimpantf("penilaian_rehabilitasi_medis_baru","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",15,new String[]{
                    TNoRw.getText(),TNoRM.getText(),KdPetugas.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),
                    KunjunganKe.getText(),kdSiklus.getSelectedItem().toString(),Subject.getText(),Object.getText(),Assesmen.getText(),got.getText(),program.getText(),edukasi.getText(),
                    frekuensi.getText(),Rencana.getText(),jenisLaporan.getSelectedItem().toString()
                })==true){
                    emptTeks();
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
//            Valid.pindah(evt,Kesimpulanpsikolog,BtnBatal);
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
        if(tbObat1.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(KdPetugas.getText().equals(tbObat1.getValueAt(tbObat1.getSelectedRow(),5).toString())){
                    hapus();
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh psikolog yang bersangkutan..!!");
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
        }else if(NmPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
//        }else if(Ciriyangmenyolok.getText().trim().equals("")){
//            Valid.textKosong(Ciriyangmenyolok,"CIRI YANG MENYOLOK");
        }else{
            if(tbObat1.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbObat1.getValueAt(tbObat1.getSelectedRow(),5).toString())){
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
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_psikologi.tanggal,"+
                        "penilaian_psikologi.nip,penilaian_psikologi.anamnesis,penilaian_psikologi.dikirim_dari,penilaian_psikologi.tujuan_pemeriksaan,penilaian_psikologi.ket_anamnesis,penilaian_psikologi.rupa,penilaian_psikologi.bentuk_tubuh,penilaian_psikologi.tindakan,"+
                        "penilaian_psikologi.pakaian,penilaian_psikologi.ekspresi,penilaian_psikologi.berbicara,penilaian_psikologi.penggunaan_kata,penilaian_psikologi.ciri_menyolok,penilaian_psikologi.hasil_psikotes,penilaian_psikologi.kepribadian,penilaian_psikologi.psikodinamika,penilaian_psikologi.kesimpulan_psikolog,petugas.nama "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_psikologi on reg_periksa.no_rawat=penilaian_psikologi.no_rawat "+
                        "inner join petugas on penilaian_psikologi.nip=petugas.nip where "+
                        "penilaian_psikologi.tanggal between ? and ? order by penilaian_psikologi.tanggal");
                }else{
                    ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_psikologi.tanggal,"+
                        "penilaian_psikologi.nip,penilaian_psikologi.anamnesis,penilaian_psikologi.dikirim_dari,penilaian_psikologi.tujuan_pemeriksaan,penilaian_psikologi.ket_anamnesis,penilaian_psikologi.rupa,penilaian_psikologi.bentuk_tubuh,penilaian_psikologi.tindakan,"+
                        "penilaian_psikologi.pakaian,penilaian_psikologi.ekspresi,penilaian_psikologi.berbicara,penilaian_psikologi.penggunaan_kata,penilaian_psikologi.ciri_menyolok,penilaian_psikologi.hasil_psikotes,penilaian_psikologi.kepribadian,penilaian_psikologi.psikodinamika,penilaian_psikologi.kesimpulan_psikolog,petugas.nama "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_psikologi on reg_periksa.no_rawat=penilaian_psikologi.no_rawat "+
                        "inner join petugas on penilaian_psikologi.nip=petugas.nip where "+
                        "penilaian_psikologi.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_psikologi.nip like ? or petugas.nama like ?) order by penilaian_psikologi.tanggal");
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
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='105px'><b>No.Rawat</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>No.RM</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Pasien</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Tgl.Lahir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='55px'><b>J.K.</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='80px'><b>NIP</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Dokter</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='115px'><b>Tanggal</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='72px'><b>Dikirim Dari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='62px'><b>Tujuan Pemeriksaan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='85px'><b>Informasi</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='165px'><b>Keterangan Informasi</b></td>"+
			    "<td valign='middle' bgcolor='#FFFAF8' align='center' width='71px'><b>Rupa</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='79px'><b>Bentuk Tubuh</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='103px'><b>Tindakan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='99px'><b>Pakaian</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Penyampaian/Ekspresi</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='196px'><b>Berbicara</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='185px'><b>Penggunaan Kata</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Ciri Yang Menyolok</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Hasil Psikotes</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Kepribadian</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Psikodinamika</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Kesimpulan Psikolog</b></td>"+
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
                               "<td valign='top'>"+rs.getString("nip")+"</td>"+
                               "<td valign='top'>"+rs.getString("nama")+"</td>"+
                               "<td valign='top'>"+rs.getString("tanggal")+"</td>"+
                               "<td valign='top'>"+rs.getString("dikirim_dari")+"</td>"+
                               "<td valign='top'>"+rs.getString("tujuan_pemeriksaan")+"</td>"+
                               "<td valign='top'>"+rs.getString("anamnesis")+"</td>"+
                               "<td valign='top'>"+rs.getString("ket_anamnesis")+"</td>"+
                               "<td valign='top'>"+rs.getString("rupa")+"</td>"+
                               "<td valign='top'>"+rs.getString("bentuk_tubuh")+"</td>"+
                               "<td valign='top'>"+rs.getString("tindakan")+"</td>"+
                               "<td valign='top'>"+rs.getString("pakaian")+"</td>"+
                               "<td valign='top'>"+rs.getString("ekspresi")+"</td>"+
                               "<td valign='top'>"+rs.getString("berbicara")+"</td>"+
                               "<td valign='top'>"+rs.getString("penggunaan_kata")+"</td>"+
                               "<td valign='top'>"+rs.getString("ciri_menyolok")+"</td>"+
                               "<td valign='top'>"+rs.getString("hasil_psikotes")+"</td>"+
                               "<td valign='top'>"+rs.getString("kepribadian")+"</td>"+
                               "<td valign='top'>"+rs.getString("psikodinamika")+"</td>"+
                               "<td valign='top'>"+rs.getString("kesimpulan_psikolog")+"</td>"+
                            "</tr>");
                    }
                    LoadHTML.setText(
                        "<html>"+
                          "<table width='2900' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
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

                    File f = new File("DataPenilaianPsikolog.html");            
                    BufferedWriter bw = new BufferedWriter(new FileWriter(f));            
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='2900px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA PENILAIAN PSIKOLOG<br><br></font>"+        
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
//        tampil();
        if(TabRawat.getSelectedIndex()==2){
            tampil();
        } else if(TabRawat.getSelectedIndex()==1){
            tampilbaru();
        }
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
//        tampil();
        if(TabRawat.getSelectedIndex()==2){
            tampil();
        } else if(TabRawat.getSelectedIndex()==1){
            tampilbaru();
        }
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            if(TabRawat.getSelectedIndex()==2){
                tampil();
            } else if(TabRawat.getSelectedIndex()==1){
                tampilbaru();
            }
//            tampil();
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
//        if(tabMode.getRowCount()!=0){
//            try {
//                getData();
//            } catch (java.lang.NullPointerException e) {
//            }
//            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
//                TabRawat.setSelectedIndex(0);
//            }
//        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
//        if(tabMode.getRowCount()!=0){
//            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
//                try {
//                    getData();
//                } catch (java.lang.NullPointerException e) {
//                }
//            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
//                try {
//                    getData();
//                    TabRawat.setSelectedIndex(0);
//                } catch (java.lang.NullPointerException e) {
//                }
//            }
//        }
}//GEN-LAST:event_tbObatKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==2){
            tampil();
        } else if(TabRawat.getSelectedIndex()==1){
            tampilbaru();
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void KetLokalisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetLokalisKeyPressed
//        Valid.pindah2(evt,Ciriyangmenyolok,Hasilpsikotes);
    }//GEN-LAST:event_KetLokalisKeyPressed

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
            param.put("lokalis",Sequel.cariGambar("select lokalis from gambar")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString())); 
            
            Valid.MyReportqry("rptCetakFormRehabMedis.jasper","report","::[ Laporan Rehabilitasi Medis Rawat Jalan ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_rehabilitasi_medis.tanggal,\n" +
                        "penilaian_rehabilitasi_medis.kd_dokter,penilaian_rehabilitasi_medis.siklus,penilaian_rehabilitasi_medis.kd_siklus,penilaian_rehabilitasi_medis.anamnesa,penilaian_rehabilitasi_medis.pemeriksaan_fisik,penilaian_rehabilitasi_medis.diagnosa_med,penilaian_rehabilitasi_medis.diagnosa_fung,penilaian_rehabilitasi_medis.penunjang,penilaian_rehabilitasi_medis.laksana_kfr,\n" +
                        "penilaian_rehabilitasi_medis.anjuran,penilaian_rehabilitasi_medis.evaluasi,penilaian_rehabilitasi_medis.suspek,penilaian_rehabilitasi_medis.ket_suspek,penilaian_rehabilitasi_medis.jenis,dokter.nm_dokter \n" +
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
                        "inner join penilaian_rehabilitasi_medis on reg_periksa.no_rawat=penilaian_rehabilitasi_medis.no_rawat \n" +
                        "inner join dokter on penilaian_rehabilitasi_medis.kd_dokter=dokter.kd_dokter where penilaian_rehabilitasi_medis.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{
            Valid.pindah(evt,TCari,BtnDokter);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
//        Valid.pindah(evt,Kesimpulanpsikolog,TglAsuhan);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void TglAsuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglAsuhanKeyPressed
//        Valid.pindah(evt,BtnDokter,Informasi);
    }//GEN-LAST:event_TglAsuhanKeyPressed

    private void AnamnesaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AnamnesaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AnamnesaKeyPressed

    private void PemeriksaanFisikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PemeriksaanFisikKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PemeriksaanFisikKeyPressed

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        //        Valid.pindah(evt,DTPTgl,Catatan);
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void Diagnosa1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Diagnosa1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Diagnosa1KeyPressed

    private void jikaYaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jikaYaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jikaYaKeyPressed

    private void KFRKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KFRKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KFRKeyPressed

    private void AnjuranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AnjuranKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AnjuranKeyPressed

    private void EvaluasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EvaluasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_EvaluasiKeyPressed

    private void cmbSuspekKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbSuspekKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbSuspekKeyPressed

    private void PenunjangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenunjangKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PenunjangKeyPressed

    private void cmbSuspekItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbSuspekItemStateChanged
        if (cmbSuspek.getSelectedIndex()==0) {
            jikaYa.setEditable(false);
            jLabel49.setVisible(false);
            jikaYa.setVisible(false);
        }else {
//            jikaYa.setText("-");
            jikaYa.setEditable(true);
            jLabel49.setVisible(true);
            jikaYa.setVisible(true);
        }
    }//GEN-LAST:event_cmbSuspekItemStateChanged

    private void KdPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KdPetugasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugasActionPerformed

    private void kdSiklusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kdSiklusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kdSiklusActionPerformed

    private void kdSiklusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdSiklusKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kdSiklusKeyPressed

    private void BtnCloseIn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseIn1ActionPerformed
        WindowPilihID.dispose();
    }//GEN-LAST:event_BtnCloseIn1ActionPerformed

    private void BtnCloseIn1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCloseIn1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCloseIn1KeyPressed

    private void BtnSimpan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpan1ActionPerformed
        if(kddokter.getText().trim().equals("")){
            Valid.textKosong(kddokter,"No RM");
        }else{
            if (tbObat.getSelectedRow()!= -1) {
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());          
                param.put("kodesiklus",kdSiklus1.getSelectedItem().toString());          
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                param.put("lokalis",Sequel.cariGambar("select lokalis from gambar")); 
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString())); 

                Valid.MyReportqry("rptCetakFormRehabMedisAll.jasper","report","::[ Laporan Rehabilitasi Medis Rawat Jalan ]::",
                            "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_rehabilitasi_medis.tanggal,\n" +
                            "penilaian_rehabilitasi_medis.kd_dokter,penilaian_rehabilitasi_medis.siklus,penilaian_rehabilitasi_medis.kd_siklus,penilaian_rehabilitasi_medis.anamnesa,penilaian_rehabilitasi_medis.pemeriksaan_fisik,penilaian_rehabilitasi_medis.diagnosa_med,penilaian_rehabilitasi_medis.diagnosa_fung,penilaian_rehabilitasi_medis.penunjang,penilaian_rehabilitasi_medis.laksana_kfr,\n" +
                            "penilaian_rehabilitasi_medis.anjuran,penilaian_rehabilitasi_medis.evaluasi,penilaian_rehabilitasi_medis.suspek,penilaian_rehabilitasi_medis.ket_suspek,dokter.nm_dokter \n" +
                            "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
                            "inner join penilaian_rehabilitasi_medis on reg_periksa.no_rawat=penilaian_rehabilitasi_medis.no_rawat \n" +
                            "inner join dokter on penilaian_rehabilitasi_medis.kd_dokter=dokter.kd_dokter where penilaian_rehabilitasi_medis.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' and penilaian_rehabilitasi_medis.kd_siklus='"+kdSiklus1.getSelectedItem().toString()+"'" ,param);


                WindowPilihID.dispose();
            }
            
        }
    }//GEN-LAST:event_BtnSimpan1ActionPerformed

    private void BtnSimpan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpan1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnSimpan1KeyPressed

    private void kddokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kddokterKeyPressed
//        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
//            TDokter.setText(billing.dokter.tampil3(kddokter.getText()));
//        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
//            btnCariDokterActionPerformed(null);
//        }
    }//GEN-LAST:event_kddokterKeyPressed

    private void kdSiklus1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kdSiklus1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kdSiklus1ActionPerformed

    private void kdSiklus1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdSiklus1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kdSiklus1KeyPressed

    private void MnPenilaianMedis1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianMedis1ActionPerformed
        if (tbObat.getSelectedRow()!=-1) {
            WindowPilihID.setSize(630,80);
            WindowPilihID.setLocationRelativeTo(internalFrame1);
            WindowPilihID.setVisible(true);
            kddokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
        }else{
            JOptionPane.showMessageDialog(null,"Pilih dulu datanya");
        }
    }//GEN-LAST:event_MnPenilaianMedis1ActionPerformed

    private void KunjunganKeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KunjunganKeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KunjunganKeKeyPressed

    private void jenisLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jenisLaporanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jenisLaporanActionPerformed

    private void jenisLaporanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jenisLaporanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jenisLaporanKeyPressed

    private void SubjectKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SubjectKeyPressed
        //        Valid.pindah2(evt,PernahKonseling,Keluhan);
    }//GEN-LAST:event_SubjectKeyPressed

    private void ObjectKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ObjectKeyPressed
        Valid.pindah2(evt,Subject,Assesmen);
    }//GEN-LAST:event_ObjectKeyPressed

    private void AssesmenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AssesmenKeyPressed
        Valid.pindah(evt,Object,BtnSimpan);
    }//GEN-LAST:event_AssesmenKeyPressed

    private void RencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_RencanaKeyPressed

    private void btnCariSubActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariSubActionPerformed
        pilihan = 1;
        soap.setNoRm(TNoRw.getText(),"keluhan");
        soap.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        soap.setLocationRelativeTo(internalFrame1);
        soap.setVisible(true);
    }//GEN-LAST:event_btnCariSubActionPerformed

    private void btnCariSubKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariSubKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCariSubKeyPressed

    private void btnCariObjActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariObjActionPerformed
        pilihan = 2;
        soap.setNoRm(TNoRw.getText(),"pemeriksaan");
        soap.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        soap.setLocationRelativeTo(internalFrame1);
        soap.setVisible(true);
    }//GEN-LAST:event_btnCariObjActionPerformed

    private void btnCariObjKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariObjKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCariObjKeyPressed

    private void btnCariProcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariProcActionPerformed
        pilihan = 4;
        soap.setNoRm(TNoRw.getText(),"evaluasi");
        soap.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        soap.setLocationRelativeTo(internalFrame1);
        soap.setVisible(true);
    }//GEN-LAST:event_btnCariProcActionPerformed

    private void btnCariProcKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariProcKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCariProcKeyPressed

    private void btnCariAssActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariAssActionPerformed
        pilihan = 3;
        soap.setNoRm(TNoRw.getText(),"penilaian");
        soap.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        soap.setLocationRelativeTo(internalFrame1);
        soap.setVisible(true);
    }//GEN-LAST:event_btnCariAssActionPerformed

    private void btnCariAssKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariAssKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCariAssKeyPressed

    private void programKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_programKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_programKeyPressed

    private void gotKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_gotKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_gotKeyPressed

    private void frekuensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_frekuensiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_frekuensiKeyPressed

    private void edukasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_edukasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_edukasiKeyPressed

    private void tbObat1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObat1MouseClicked
        if(tabMode2.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
            if((evt.getClickCount()==2)&&(tbObat1.getSelectedColumn()==0)){
                TabRawat.setSelectedIndex(0);
            }
        }
    }//GEN-LAST:event_tbObat1MouseClicked

    private void tbObat1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObat1KeyPressed
        if(tabMode2.getRowCount()!=0){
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
    }//GEN-LAST:event_tbObat1KeyPressed

    private void TCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCari1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TCari1KeyPressed

    private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        tampilbaru();
    }//GEN-LAST:event_BtnCari1ActionPerformed

    private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCari1KeyPressed

    private void MnPenilaianMedis2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianMedis2ActionPerformed
        if(tbObat1.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());          
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            param.put("lokalis",Sequel.cariGambar("select lokalis from gambar")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat1.getValueAt(tbObat1.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat1.getValueAt(tbObat1.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat1.getValueAt(tbObat1.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat1.getValueAt(tbObat1.getSelectedRow(),7).toString())); 
            
            Valid.MyReportqry("rptCetakFormRehabMedisBaru.jasper","report","::[ Laporan Rehabilitasi Medis Rawat Jalan ]::",
                        "select reg_periksa.no_rawat,\n" +
"								pasien.no_rkm_medis,\n" +
"								pasien.nm_pasien,\n" +
"								if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"								pasien.tgl_lahir,\n" +
"								penilaian_rehabilitasi_medis_baru.tanggal,\n" +
"                        penilaian_rehabilitasi_medis_baru.kd_dokter,\n" +
"								penilaian_rehabilitasi_medis_baru.siklus,\n" +
"								penilaian_rehabilitasi_medis_baru.kd_siklus,\n" +
"								penilaian_rehabilitasi_medis_baru.subject,\n" +
"								penilaian_rehabilitasi_medis_baru.object,\n" +
"								penilaian_rehabilitasi_medis_baru.assesment,\n" +
"								penilaian_rehabilitasi_medis_baru.got,\n" +
"								penilaian_rehabilitasi_medis_baru.program,\n" +
"								penilaian_rehabilitasi_medis_baru.edukasi,\n" +
"                        penilaian_rehabilitasi_medis_baru.frekuensi,\n" +
"								penilaian_rehabilitasi_medis_baru.rencana,\n" +
"								penilaian_rehabilitasi_medis_baru.jenis,\n" +
"								dokter.nm_dokter \n" +
"                        from reg_periksa \n" +
"								inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"                        inner join penilaian_rehabilitasi_medis_baru on reg_periksa.no_rawat=penilaian_rehabilitasi_medis_baru.no_rawat \n" +
"                        inner join dokter on penilaian_rehabilitasi_medis_baru.kd_dokter=dokter.kd_dokter where penilaian_rehabilitasi_medis_baru.no_rawat='"+tbObat1.getValueAt(tbObat1.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedis2ActionPerformed

    private void btnCariAss1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariAss1ActionPerformed
        pilihan = 5;
        soap.setNoRm(TNoRw.getText(),"rtl");
        soap.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        soap.setLocationRelativeTo(internalFrame1);
        soap.setVisible(true);
    }//GEN-LAST:event_btnCariAss1ActionPerformed

    private void btnCariAss1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariAss1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCariAss1KeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMRajalRehabMedik dialog = new RMRajalRehabMedik(new javax.swing.JFrame(), true);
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
    private widget.TextArea Anamnesa;
    private widget.TextArea Anjuran;
    private widget.TextArea Assesmen;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnCari1;
    private widget.Button BtnCloseIn1;
    private widget.Button BtnDokter;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpan1;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.Tanggal DTPCari3;
    private widget.Tanggal DTPCari4;
    private widget.TextBox Diagnosa;
    private widget.TextBox Diagnosa1;
    private widget.TextArea Evaluasi;
    private widget.PanelBiasa FormInput;
    private widget.TextArea KFR;
    private widget.TextBox KdPetugas;
    private widget.TextArea KetLokalis;
    private widget.TextBox KunjunganKe;
    private widget.Label LCount;
    private widget.Label LCount1;
    private widget.editorpane LoadHTML;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private javax.swing.JMenuItem MnPenilaianMedis1;
    private javax.swing.JMenuItem MnPenilaianMedis2;
    private widget.TextBox NmPetugas;
    private widget.TextArea Object;
    private widget.TextArea PemeriksaanFisik;
    private widget.TextBox Penunjang;
    private widget.TextArea Rencana;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll1;
    private widget.TextArea Subject;
    private widget.TextBox TCari;
    private widget.TextBox TCari1;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal TglAsuhan;
    private javax.swing.JDialog WindowPilihID;
    private widget.Button btnCariAss;
    private widget.Button btnCariAss1;
    private widget.Button btnCariObj;
    private widget.Button btnCariProc;
    private widget.Button btnCariSub;
    private widget.ComboBox cmbSuspek;
    private widget.TextBox edukasi;
    private widget.TextBox frekuensi;
    private widget.TextArea got;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame4;
    private widget.InternalFrame internalFrame5;
    private widget.Label jLabel10;
    private widget.Label jLabel101;
    private widget.Label jLabel102;
    private widget.Label jLabel104;
    private widget.Label jLabel105;
    private widget.Label jLabel106;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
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
    private widget.Label jLabel49;
    private widget.Label jLabel50;
    private widget.Label jLabel51;
    private widget.Label jLabel52;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JPopupMenu jPopupMenu2;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator6;
    private widget.ComboBox jenisLaporan;
    private widget.TextBox jikaYa;
    private widget.ComboBox kdSiklus;
    private widget.ComboBox kdSiklus1;
    private widget.TextBox kddokter;
    private widget.Label label11;
    private widget.Label label14;
    private widget.panelisi panelGlass10;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.TextArea program;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane10;
    private widget.ScrollPane scrollPane11;
    private widget.ScrollPane scrollPane12;
    private widget.ScrollPane scrollPane13;
    private widget.ScrollPane scrollPane14;
    private widget.ScrollPane scrollPane15;
    private widget.ScrollPane scrollPane16;
    private widget.ScrollPane scrollPane17;
    private widget.ScrollPane scrollPane18;
    private widget.ScrollPane scrollPane8;
    private widget.ScrollPane scrollPane9;
    private widget.Table tbObat;
    private widget.Table tbObat1;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_rehabilitasi_medis.tanggal,"+
                        "penilaian_rehabilitasi_medis.kd_dokter,penilaian_rehabilitasi_medis.siklus,penilaian_rehabilitasi_medis.kd_siklus,penilaian_rehabilitasi_medis.anamnesa,penilaian_rehabilitasi_medis.pemeriksaan_fisik,penilaian_rehabilitasi_medis.diagnosa_med,penilaian_rehabilitasi_medis.diagnosa_fung,penilaian_rehabilitasi_medis.penunjang,penilaian_rehabilitasi_medis.laksana_kfr,"+
                        "penilaian_rehabilitasi_medis.anjuran,penilaian_rehabilitasi_medis.evaluasi,penilaian_rehabilitasi_medis.suspek,penilaian_rehabilitasi_medis.ket_suspek,penilaian_rehabilitasi_medis.jenis,dokter.nm_dokter "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_rehabilitasi_medis on reg_periksa.no_rawat=penilaian_rehabilitasi_medis.no_rawat "+
                        "inner join dokter on penilaian_rehabilitasi_medis.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_rehabilitasi_medis.tanggal between ? and ? order by penilaian_rehabilitasi_medis.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                       "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_rehabilitasi_medis.tanggal,"+
                        "penilaian_rehabilitasi_medis.kd_dokter,penilaian_rehabilitasi_medis.siklus,penilaian_rehabilitasi_medis.kd_siklus,penilaian_rehabilitasi_medis.anamnesa,penilaian_rehabilitasi_medis.pemeriksaan_fisik,penilaian_rehabilitasi_medis.diagnosa_med,penilaian_rehabilitasi_medis.diagnosa_fung,penilaian_rehabilitasi_medis.penunjang,penilaian_rehabilitasi_medis.laksana_kfr,"+
                        "penilaian_rehabilitasi_medis.anjuran,penilaian_rehabilitasi_medis.evaluasi,penilaian_rehabilitasi_medis.suspek,penilaian_rehabilitasi_medis.ket_suspek,penilaian_rehabilitasi_medis.jenis,dokter.nm_dokter "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_rehabilitasi_medis on reg_periksa.no_rawat=penilaian_rehabilitasi_medis.no_rawat "+
                        "inner join dokter on penilaian_rehabilitasi_medis.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_rehabilitasi_medis.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_rehabilitasi_medis.kd_dokter like ? or dokter.nm_dokter like ? or penilaian_rehabilitasi_medis.kd_siklus like ?) order by penilaian_rehabilitasi_medis.tanggal");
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
                    ps.setString(8,"%"+TCari.getText()+"%");
                }   
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),rs.getString("tanggal"),
                        rs.getString("siklus"),rs.getString("kd_siklus"),rs.getString("anamnesa"),rs.getString("pemeriksaan_fisik"),rs.getString("diagnosa_med"),rs.getString("diagnosa_fung"),rs.getString("penunjang"),rs.getString("laksana_kfr"),
                        rs.getString("anjuran"),rs.getString("evaluasi"),rs.getString("suspek"),rs.getString("ket_suspek"),rs.getString("jenis")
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
    
    public void tampilbaru() {
        Valid.tabelKosong(tabMode2);
        try{
            if(TCari1.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,\n" +
"								pasien.no_rkm_medis,\n" +
"								pasien.nm_pasien,\n" +
"								if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"								pasien.tgl_lahir,\n" +
"								penilaian_rehabilitasi_medis_baru.tanggal,\n" +
"                        penilaian_rehabilitasi_medis_baru.kd_dokter,\n" +
"								penilaian_rehabilitasi_medis_baru.siklus,\n" +
"								penilaian_rehabilitasi_medis_baru.kd_siklus,\n" +
"								penilaian_rehabilitasi_medis_baru.subject,\n" +
"								penilaian_rehabilitasi_medis_baru.object,\n" +
"								penilaian_rehabilitasi_medis_baru.assesment,\n" +
"								penilaian_rehabilitasi_medis_baru.got,\n" +
"								penilaian_rehabilitasi_medis_baru.program,\n" +
"								penilaian_rehabilitasi_medis_baru.edukasi,\n" +
"                        penilaian_rehabilitasi_medis_baru.frekuensi,\n" +
"								penilaian_rehabilitasi_medis_baru.rencana,\n" +
"								penilaian_rehabilitasi_medis_baru.jenis,\n" +
"								dokter.nm_dokter \n" +
"                        from reg_periksa \n" +
"								inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"                        inner join penilaian_rehabilitasi_medis_baru on reg_periksa.no_rawat=penilaian_rehabilitasi_medis_baru.no_rawat \n" +
"                        inner join dokter on penilaian_rehabilitasi_medis_baru.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_rehabilitasi_medis_baru.tanggal between ? and ? order by penilaian_rehabilitasi_medis_baru.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                       "select reg_periksa.no_rawat,\n" +
"								pasien.no_rkm_medis,\n" +
"								pasien.nm_pasien,\n" +
"								if(pasien.jk='L','Laki-Laki','Perempuan') as jk,\n" +
"								pasien.tgl_lahir,\n" +
"								penilaian_rehabilitasi_medis_baru.tanggal,\n" +
"                        penilaian_rehabilitasi_medis_baru.kd_dokter,\n" +
"								penilaian_rehabilitasi_medis_baru.siklus,\n" +
"								penilaian_rehabilitasi_medis_baru.kd_siklus,\n" +
"								penilaian_rehabilitasi_medis_baru.subject,\n" +
"								penilaian_rehabilitasi_medis_baru.object,\n" +
"								penilaian_rehabilitasi_medis_baru.assesment,\n" +
"								penilaian_rehabilitasi_medis_baru.got,\n" +
"								penilaian_rehabilitasi_medis_baru.program,\n" +
"								penilaian_rehabilitasi_medis_baru.edukasi,\n" +
"                        penilaian_rehabilitasi_medis_baru.frekuensi,\n" +
"								penilaian_rehabilitasi_medis_baru.rencana,\n" +
"								penilaian_rehabilitasi_medis_baru.jenis,\n" +
"								dokter.nm_dokter \n" +
"                        from reg_periksa \n" +
"								inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
"                        inner join penilaian_rehabilitasi_medis_baru on reg_periksa.no_rawat=penilaian_rehabilitasi_medis_baru.no_rawat \n" +
"                        inner join dokter on penilaian_rehabilitasi_medis_baru.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_rehabilitasi_medis_baru.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_rehabilitasi_medis_baru.kd_dokter like ? or dokter.nm_dokter like ? or penilaian_rehabilitasi_medis_baru.kd_siklus like ?) order by penilaian_rehabilitasi_medis_baru.tanggal");
            }
                
            try {
                if(TCari1.getText().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari3.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari4.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari3.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari4.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari1.getText()+"%");
                    ps.setString(4,"%"+TCari1.getText()+"%");
                    ps.setString(5,"%"+TCari1.getText()+"%");
                    ps.setString(6,"%"+TCari1.getText()+"%");
                    ps.setString(7,"%"+TCari1.getText()+"%");
                    ps.setString(8,"%"+TCari1.getText()+"%");
                }   
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode2.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),rs.getString("tanggal"),
                        rs.getString("siklus"),rs.getString("kd_siklus"),rs.getString("subject"),rs.getString("object"),rs.getString("assesment"),rs.getString("got"),rs.getString("program"),rs.getString("edukasi"),
                        rs.getString("frekuensi"),rs.getString("rencana"),rs.getString("jenis")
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
        LCount1.setText(""+tabMode2.getRowCount());
    }

    public void emptTeks() {
        KunjunganKe.setText("");
        kdSiklus.setSelectedItem(0);
        Subject.setText("");
        Object.setText("");
        Assesmen.setText("");
        got.setText("");
        program.setText("");
        edukasi.setText("");
        frekuensi.setText("");
        Rencana.setText("");
//        Anamnesa.setText("");
//        PemeriksaanFisik.setText("");
//        Diagnosa.setText("");
//        Diagnosa.setText("");
//        Penunjang.setText("");
//        KFR.setText("");
//        Anjuran.setText("");
//        Evaluasi.setText("");
//        cmbSuspek.setSelectedItem(0);
//        jikaYa.setText("");
        TglAsuhan.setDate(new Date());
        TabRawat.setSelectedIndex(0);
        jenisLaporan.setSelectedIndex(0);
//        TujuanPemeriksaan.requestFocus();
    } 

    private void getData() {
        if(tbObat1.getSelectedRow()!= -1){
            
            TNoRw.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),1).toString());
            TPasien.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),2).toString()); 
            KdPetugas.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),5).toString()); 
            NmPetugas.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),6).toString()); 
            
            KunjunganKe.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),8).toString());
            kdSiklus.setSelectedItem(tbObat1.getValueAt(tbObat1.getSelectedRow(),9).toString());
            
            Subject.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),10).toString());
            Object.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),11).toString());
            Assesmen.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),12).toString());
            got.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),13).toString());
            program.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),14).toString());
            edukasi.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),15).toString());
            frekuensi.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),16).toString());
            Rencana.setText(tbObat1.getValueAt(tbObat1.getSelectedRow(),17).toString());
//            Anamnesa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
//            PemeriksaanFisik.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
//            Diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
//            Diagnosa1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
//            Penunjang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
//            KFR.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
//            Anjuran.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
//            Evaluasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
//            cmbSuspek.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
//            jikaYa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            
            jenisLaporan.setSelectedItem(tbObat1.getValueAt(tbObat1.getSelectedRow(),18).toString());
            
            Valid.SetTgl2(TglAsuhan,tbObat1.getValueAt(tbObat1.getSelectedRow(),7).toString());
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien, if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "where reg_periksa.no_rawat=?  ");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    
                }
            } catch (Exception e) {
                System.out.println("Notif israwat: "+e);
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
    
    private void isPasien() {
        try {
            ps2=koneksi.prepareStatement(
                    "select pemeriksaan_ralan.penilaian,"+
                    "pemeriksaan_ralan.instruksi,pemeriksaan_ralan.evaluasi,pemeriksaan_ralan.rtl,pemeriksaan_ralan.keluhan,pemeriksaan_ralan.pemeriksaan "+
                    "from pemeriksaan_ralan "+
                    "where pemeriksaan_ralan.no_rawat=? and pemeriksaan_ralan.nip=? ");
            try {
                ps2.setString(1,TNoRw.getText());
                ps2.setString(2,KdPetugas.getText());
                rs2=ps2.executeQuery();
                if(rs2.next()){
                    KFR.setText(rs2.getString("rtl"));
                    Anjuran.setText(rs2.getString("instruksi"));
                    Evaluasi.setText(rs2.getString("evaluasi"));
                    Anamnesa.setText(rs2.getString("keluhan"));
                    PemeriksaanFisik.setText(rs2.getString("pemeriksaan"));
                    Diagnosa.setText(rs2.getString("penilaian"));
                    Diagnosa1.setText(rs2.getString("penilaian"));
                }
            } catch (Exception e) {
                System.out.println("Notif ispasien : "+e);
            } finally{
                if(rs2!=null){
                    rs2.close();
                }
                if(ps2!=null){
                    ps2.close();
                }
            }
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }
 
    public void setNoRm(String norwt,Date tgl2,String norm) {
        TNoRw.setText(norwt);
        TCari.setText(norm);
        DTPCari2.setDate(tgl2);    
        isRawat(); 
        isPasien();
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenyakit());
        BtnHapus.setEnabled(akses.getpenyakit());
        BtnEdit.setEnabled(akses.getpenyakit());
        BtnEdit.setEnabled(akses.getpenyakit());
        if(akses.getjml2()>=1){
            KdPetugas.setEditable(false);
            BtnDokter.setEnabled(false);
            KdPetugas.setText(akses.getkode());
            NmPetugas.setText(petugas.tampil3(KdPetugas.getText()));
            if(NmPetugas.getText().equals("")){
                KdPetugas.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan dokter...!!");
            }
        }            
    }
    
    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from penilaian_rehabilitasi_medis_baru where no_rawat=?",1,new String[]{
            tbObat1.getValueAt(tbObat1.getSelectedRow(),0).toString()
        })==true){
            tabMode2.removeRow(tbObat1.getSelectedRow());
            LCount1.setText(""+tabMode2.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {
        if(Sequel.mengedittf("penilaian_rehabilitasi_medis_baru","no_rawat=?","no_rawat=?,no_rkm_medis=?,kd_dokter=?,tanggal=?,siklus=?,kd_siklus=?,subject=?,object=?,assesment=?,got=?,program=?,edukasi=?,frekuensi=?,rencana=?,jenis=?",16,new String[]{
                TNoRw.getText(),TNoRM.getText(),KdPetugas.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KunjunganKe.getText(),kdSiklus.getSelectedItem().toString(),Subject.getText(),Object.getText(),
                Assesmen.getText(),got.getText(),program.getText(),edukasi.getText(),frekuensi.getText(),Rencana.getText(),jenisLaporan.getSelectedItem().toString(),
                tbObat1.getValueAt(tbObat1.getSelectedRow(),0).toString()
            })==true){
               tampilbaru();
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }
}
