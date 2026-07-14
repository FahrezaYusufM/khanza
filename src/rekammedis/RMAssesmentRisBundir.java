/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


package rekammedis;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Component;
import java.awt.Container;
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
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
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
import widget.PanelJudul;


/**
 *
 * @author perpustakaan
 */
public final class RMAssesmentRisBundir extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;    
//    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private String finger="";
    private StringBuilder htmlContent;
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMAssesmentRisBundir(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
//            Untuk Tabel Head My Note
            "No.Rawat","No.R.M.","Nama Pasien","Tgl.Lahir","JK","Tanggal","karena percobaan bundir","Komitmen untuk keselamatan","Rencana Bunuh Diri","Rencana yang mematikan (letalitas rencana)",
            "Riwayat percobaan bunuh diri (tidak dibatasi waktu)","Risiko Kabur","Ide Bunuh Diri","Gejala putusasa","Pikiran Kematian Saat ini","Penilaian Pemeriksa","Kunci Skoring","NIP","Petugas",
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(160);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(25);
            }else if(i==5){
                column.setPreferredWidth(115);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(70);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(70);
            }else if(i==10){
                column.setPreferredWidth(80);
            }else if(i==11){
                column.setPreferredWidth(70);
            }else if(i==12){
                column.setPreferredWidth(160);
            }else if(i==13){
                column.setPreferredWidth(160);
            }
        }
//        Untuk Menampilkan di Tabel My Note
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        KdPetugas.setDocument(new batasInput((byte)20).getKata(KdPetugas));
        NmPetugas.setDocument(new batasInput((byte)50).getKata(NmPetugas));
//        textBox1.setDocument(new batasInput((int)100).getKata(textBox1));
//        FaktorPencegahan.setDocument(new batasInput((int)500).getKata(FaktorPencegahan));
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
        
//        petugas.addWindowListener(new WindowListener() {
//            @Override
//            public void windowOpened(WindowEvent e) {}
//            @Override
//            public void windowClosing(WindowEvent e) {}
//            @Override
//            public void windowClosed(WindowEvent e) {
//                if(petugas.getTable().getSelectedRow()!= -1){                   
//                    KdPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
//                    NmPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
//                }  
//                KdPetugas.requestFocus();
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
        
        dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {;}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){                   
                    KdPetugas.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmPetugas.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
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
        
        ChkInput.setSelected(false);
        isForm();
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

        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnPenilaianTambahanMelarikanDiri = new javax.swing.JMenuItem();
        JK = new widget.TextBox();
        LoadHTML = new widget.editorpane();
        P1 = new javax.swing.ButtonGroup();
        P2 = new javax.swing.ButtonGroup();
        P3 = new javax.swing.ButtonGroup();
        P4 = new javax.swing.ButtonGroup();
        P5 = new javax.swing.ButtonGroup();
        N6 = new javax.swing.ButtonGroup();
        G5 = new javax.swing.ButtonGroup();
        G9 = new javax.swing.ButtonGroup();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        Tanggal = new widget.Tanggal();
        TNoRM = new widget.TextBox();
        jLabel16 = new widget.Label();
        Jam = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Detik = new widget.ComboBox();
        ChkKejadian = new widget.CekBox();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel57 = new widget.Label();
        jLabel220 = new widget.Label();
        radioButton1 = new widget.RadioButton();
        radioButton2 = new widget.RadioButton();
        jLabel253 = new widget.Label();
        jLabel60 = new widget.Label();
        radioButton8 = new widget.RadioButton();
        radioButton9 = new widget.RadioButton();
        jLabel257 = new widget.Label();
        radioButton15 = new widget.RadioButton();
        radioButton16 = new widget.RadioButton();
        radioButton22 = new widget.RadioButton();
        radioButton23 = new widget.RadioButton();
        jLabel264 = new widget.Label();
        jLabel266 = new widget.Label();
        radioButton29 = new widget.RadioButton();
        radioButton30 = new widget.RadioButton();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator7 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnPetugas = new widget.Button();
        label14 = new widget.Label();
        jLabel64 = new widget.Label();
        radioButton3 = new widget.RadioButton();
        radioButton4 = new widget.RadioButton();
        radioButton5 = new widget.RadioButton();
        radioButton10 = new widget.RadioButton();
        radioButton17 = new widget.RadioButton();
        radioButton24 = new widget.RadioButton();
        radioButton31 = new widget.RadioButton();
        jLabel267 = new widget.Label();
        radioButton32 = new widget.RadioButton();
        radioButton33 = new widget.RadioButton();
        radioButton34 = new widget.RadioButton();
        jLabel268 = new widget.Label();
        radioButton35 = new widget.RadioButton();
        radioButton36 = new widget.RadioButton();
        radioButton37 = new widget.RadioButton();
        jLabel269 = new widget.Label();
        radioButton38 = new widget.RadioButton();
        radioButton39 = new widget.RadioButton();
        radioButton40 = new widget.RadioButton();
        jLabel270 = new widget.Label();
        jLabel271 = new widget.Label();
        jLabel272 = new widget.Label();
        jLabel273 = new widget.Label();
        radioButton41 = new widget.RadioButton();
        radioButton42 = new widget.RadioButton();
        radioButton43 = new widget.RadioButton();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianTambahanMelarikanDiri.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianTambahanMelarikanDiri.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianTambahanMelarikanDiri.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianTambahanMelarikanDiri.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianTambahanMelarikanDiri.setText("Cetak");
        MnPenilaianTambahanMelarikanDiri.setName("MnPenilaianTambahanMelarikanDiri"); // NOI18N
        MnPenilaianTambahanMelarikanDiri.setPreferredSize(new java.awt.Dimension(305, 26));
        MnPenilaianTambahanMelarikanDiri.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianTambahanMelarikanDiriActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianTambahanMelarikanDiri);

        JK.setHighlighter(null);
        JK.setName("JK"); // NOI18N

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Assesmen Khusus Risiko Bunuh Diti dan Melukai Diri Sendiri ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setMaximumSize(new java.awt.Dimension(32767, 12767));
        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 402));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.setPreferredScrollableViewportSize(new java.awt.Dimension(450, 500));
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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass8.add(LCount);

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
        jLabel19.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "05-02-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "05-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(310, 23));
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
        panelGlass9.add(BtnAll);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 456));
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

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 500));

        FormInput.setBackground(new java.awt.Color(250, 255, 245));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 1000));
        FormInput.setLayout(null);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 80, 23);

        TNoRw.setEditable(false);
        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TNoRwActionPerformed(evt);
            }
        });
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(84, 10, 136, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        TPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasienKeyPressed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(336, 10, 285, 23);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "05-02-2026" }));
        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.setOpaque(false);
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        FormInput.add(Tanggal);
        Tanggal.setBounds(84, 40, 90, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(222, 10, 112, 23);

        jLabel16.setText("Tanggal :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setVerifyInputWhenFocusTarget(false);
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 40, 80, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam"); // NOI18N
        Jam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamKeyPressed(evt);
            }
        });
        FormInput.add(Jam);
        Jam.setBounds(178, 40, 62, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit.setName("Menit"); // NOI18N
        Menit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitKeyPressed(evt);
            }
        });
        FormInput.add(Menit);
        Menit.setBounds(243, 40, 62, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik.setName("Detik"); // NOI18N
        Detik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikKeyPressed(evt);
            }
        });
        FormInput.add(Detik);
        Detik.setBounds(308, 40, 62, 23);

        ChkKejadian.setBorder(null);
        ChkKejadian.setSelected(true);
        ChkKejadian.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setName("ChkKejadian"); // NOI18N
        FormInput.add(ChkKejadian);
        ChkKejadian.setBounds(373, 40, 23, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(625, 10, 60, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(689, 10, 100, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 70, 810, 1);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 70, 810, 1);

        jLabel57.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel57.setText("ASSESMEN KHUSUS RISIKO BUNUH DIRI dan MELUKAI DIRI SENDIRI");
        jLabel57.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel57.setName("jLabel57"); // NOI18N
        FormInput.add(jLabel57);
        jLabel57.setBounds(0, 100, 810, 50);

        jLabel220.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel220.setText("1. Komitmen untuk keselamatan");
        jLabel220.setName("jLabel220"); // NOI18N
        FormInput.add(jLabel220);
        jLabel220.setBounds(40, 230, 180, 23);

        P2.add(radioButton1);
        radioButton1.setText("[2] Risiko Tinggi");
        radioButton1.setToolTipText("Menolak membuat komitmen / tidak mampu membuat komitmen karena ketidakmampuannya menilai");
        radioButton1.setName("radioButton1"); // NOI18N
        radioButton1.setPreferredSize(new java.awt.Dimension(44, 16));
        radioButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton1ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton1);
        radioButton1.setBounds(50, 260, 100, 16);

        P2.add(radioButton2);
        radioButton2.setText("[1] Risiko Sedang");
        radioButton2.setToolTipText("Mampu membuat komitmen tapi ragu-ragu dalam membuatnya");
        radioButton2.setName("radioButton2"); // NOI18N
        radioButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton2ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton2);
        radioButton2.setBounds(50, 290, 110, 17);

        jLabel253.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel253.setText("2. Rencana Bunuh Diri");
        jLabel253.setName("jLabel253"); // NOI18N
        FormInput.add(jLabel253);
        jLabel253.setBounds(40, 360, 250, 23);

        jLabel60.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel60.setText("Apakah  pengobatan yang sekarang diakibatkan karena percobaan bunuh diri? ");
        jLabel60.setName("jLabel60"); // NOI18N
        FormInput.add(jLabel60);
        jLabel60.setBounds(20, 140, 400, 23);

        P3.add(radioButton8);
        radioButton8.setText("[2] Risiko Tinggi");
        radioButton8.setToolTipText("Merencanakan secara aktual ide bunuh diri dan sudah mengungkapkan metode/cara bunuh diri");
        radioButton8.setName("radioButton8"); // NOI18N
        radioButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton8ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton8);
        radioButton8.setBounds(50, 390, 100, 17);

        radioButton9.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        P3.add(radioButton9);
        radioButton9.setText("[0] Tidak Ada Risiko");
        radioButton9.setToolTipText("tidak ada rencana");
        radioButton9.setName("radioButton9"); // NOI18N
        radioButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton9ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton9);
        radioButton9.setBounds(50, 450, 130, 17);

        jLabel257.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel257.setText("3. Rencana yang mematikan (letalitas rencana)");
        jLabel257.setName("jLabel257"); // NOI18N
        FormInput.add(jLabel257);
        jLabel257.setBounds(40, 480, 300, 20);

        P4.add(radioButton15);
        radioButton15.setText("[2] Risiko Tinggi");
        radioButton15.setToolTipText("letalitas rencana yang tinggi");
        radioButton15.setName("radioButton15"); // NOI18N
        radioButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton15ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton15);
        radioButton15.setBounds(50, 510, 100, 17);

        P4.add(radioButton16);
        radioButton16.setText("[0] Tidak Ada Risiko");
        radioButton16.setToolTipText("latelitas rencana yang rendah");
        radioButton16.setName("radioButton16"); // NOI18N
        radioButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton16ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton16);
        radioButton16.setBounds(50, 570, 130, 17);

        P5.add(radioButton22);
        radioButton22.setText("[2] Risiko Tinggi");
        radioButton22.setToolTipText("riwayat percobaan dengan latalitas tinggi");
        radioButton22.setName("radioButton22"); // NOI18N
        radioButton22.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton22ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton22);
        radioButton22.setBounds(50, 630, 110, 17);

        P5.add(radioButton23);
        radioButton23.setText("[0] Tidak Ada Risiko");
        radioButton23.setToolTipText("tidak ada riwayat percobaan");
        radioButton23.setName("radioButton23"); // NOI18N
        radioButton23.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton23ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton23);
        radioButton23.setBounds(50, 690, 120, 17);

        jLabel264.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel264.setText("4. Riwayat percobaan bunuh diri (tidak dibatasi waktu)");
        jLabel264.setName("jLabel264"); // NOI18N
        FormInput.add(jLabel264);
        jLabel264.setBounds(40, 600, 320, 23);

        jLabel266.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel266.setText("5. Risiko Kabur");
        jLabel266.setName("jLabel266"); // NOI18N
        FormInput.add(jLabel266);
        jLabel266.setBounds(40, 720, 600, 23);

        N6.add(radioButton29);
        radioButton29.setText("[2] Risiko Tinggi");
        radioButton29.setToolTipText("risiko kabur tinggi");
        radioButton29.setName("radioButton29"); // NOI18N
        radioButton29.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton29ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton29);
        radioButton29.setBounds(50, 750, 110, 17);

        N6.add(radioButton30);
        radioButton30.setText("[0] Tidak Ada Risiko");
        radioButton30.setToolTipText("tidak ada risiko kabur");
        radioButton30.setName("radioButton30"); // NOI18N
        radioButton30.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton30ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton30);
        radioButton30.setBounds(50, 810, 120, 17);

        jSeparator5.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator5.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator5.setName("jSeparator5"); // NOI18N
        FormInput.add(jSeparator5);
        jSeparator5.setBounds(0, 70, 810, 1);

        jSeparator6.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator6.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator6.setName("jSeparator6"); // NOI18N
        FormInput.add(jSeparator6);
        jSeparator6.setBounds(0, 70, 810, 1);

        jSeparator7.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator7.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator7.setName("jSeparator7"); // NOI18N
        FormInput.add(jSeparator7);
        jSeparator7.setBounds(0, 110, 810, 0);

        jSeparator8.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator8.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator8.setName("jSeparator8"); // NOI18N
        FormInput.add(jSeparator8);
        jSeparator8.setBounds(0, 110, 810, 0);

        KdPetugas.setEditable(false);
        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugasKeyPressed(evt);
            }
        });
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(460, 40, 100, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(560, 40, 213, 23);

        BtnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas.setMnemonic('2');
        BtnPetugas.setToolTipText("Alt+2");
        BtnPetugas.setName("BtnPetugas"); // NOI18N
        BtnPetugas.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasActionPerformed(evt);
            }
        });
        BtnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugas);
        BtnPetugas.setBounds(780, 40, 28, 23);

        label14.setText("Petugas :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(410, 40, 50, 23);

        jLabel64.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel64.setText("I. Faktor Kunci");
        jLabel64.setName("jLabel64"); // NOI18N
        FormInput.add(jLabel64);
        jLabel64.setBounds(20, 210, 80, 23);

        P1.add(radioButton3);
        radioButton3.setText("Tidak");
        radioButton3.setToolTipText("Definisi tidak dipenuhi");
        radioButton3.setName("radioButton3"); // NOI18N
        radioButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton3ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton3);
        radioButton3.setBounds(30, 170, 50, 17);

        P1.add(radioButton4);
        radioButton4.setText("Ya");
        radioButton4.setToolTipText("Patologis diragukan mungkin suatu ujung ekstrim dari batasan normal");
        radioButton4.setName("radioButton4"); // NOI18N
        radioButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton4ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton4);
        radioButton4.setBounds(100, 170, 33, 17);

        P2.add(radioButton5);
        radioButton5.setText("[0] Tidak Ada Risiko");
        radioButton5.setToolTipText("mampu membuat komitmen untuk keselamatan dengan jelas");
        radioButton5.setName("radioButton5"); // NOI18N
        radioButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton5ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton5);
        radioButton5.setBounds(50, 320, 120, 17);

        radioButton10.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        P3.add(radioButton10);
        radioButton10.setText("[1] Risiko Sedang");
        radioButton10.setToolTipText("merencanakan secara aktual ide bunu diri tetapi belum ada rencana bunuh diri");
        radioButton10.setName("radioButton10"); // NOI18N
        radioButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton10ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton10);
        radioButton10.setBounds(50, 420, 110, 17);

        P4.add(radioButton17);
        radioButton17.setText("[1] Risiko Sedang");
        radioButton17.setToolTipText("latelitas rencana yang sedang");
        radioButton17.setName("radioButton17"); // NOI18N
        radioButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton17ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton17);
        radioButton17.setBounds(50, 540, 110, 17);

        P5.add(radioButton24);
        radioButton24.setText("[1] Risiko Sedang");
        radioButton24.setToolTipText("riwayat percobaan dengan letalitas sedang");
        radioButton24.setName("radioButton24"); // NOI18N
        radioButton24.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton24ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton24);
        radioButton24.setBounds(50, 660, 120, 17);

        N6.add(radioButton31);
        radioButton31.setText("[1] Risiko Sedang");
        radioButton31.setToolTipText("risiko kabur rendah");
        radioButton31.setName("radioButton31"); // NOI18N
        radioButton31.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton31ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton31);
        radioButton31.setBounds(50, 780, 110, 17);

        jLabel267.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel267.setText("6. Ide Bunuh Diri");
        jLabel267.setName("jLabel267"); // NOI18N
        FormInput.add(jLabel267);
        jLabel267.setBounds(390, 230, 600, 23);

        G5.add(radioButton32);
        radioButton32.setText("[2] Risiko Tinggi");
        radioButton32.setToolTipText("pikiran bunuh diri terus menerus");
        radioButton32.setName("radioButton32"); // NOI18N
        radioButton32.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton32ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton32);
        radioButton32.setBounds(400, 260, 110, 17);

        G5.add(radioButton33);
        radioButton33.setText("[0] Tidak Ada Risiko");
        radioButton33.setToolTipText("tidak pikiran bunuh diri");
        radioButton33.setName("radioButton33"); // NOI18N
        radioButton33.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton33ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton33);
        radioButton33.setBounds(400, 320, 120, 17);

        G5.add(radioButton34);
        radioButton34.setText("[1] Risiko Sedang");
        radioButton34.setToolTipText("pikiran bunuh diri sesekali atau singkat");
        radioButton34.setName("radioButton34"); // NOI18N
        radioButton34.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton34ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton34);
        radioButton34.setBounds(400, 290, 110, 17);

        jLabel268.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel268.setText("7. Gejala putusasa, tdk berdaya, anhedona, rasa bersalah/malu, kemerahan,impulsifitas");
        jLabel268.setName("jLabel268"); // NOI18N
        FormInput.add(jLabel268);
        jLabel268.setBounds(390, 360, 600, 23);

        buttonGroup1.add(radioButton35);
        radioButton35.setText("[2] Risiko Tinggi");
        radioButton35.setToolTipText("terdapat 5-6 gejala");
        radioButton35.setName("radioButton35"); // NOI18N
        radioButton35.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton35ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton35);
        radioButton35.setBounds(400, 390, 110, 17);

        buttonGroup1.add(radioButton36);
        radioButton36.setText("[0] Tidak Ada Risiko");
        radioButton36.setToolTipText("terdapat 0-2 gejala");
        radioButton36.setName("radioButton36"); // NOI18N
        radioButton36.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton36ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton36);
        radioButton36.setBounds(400, 450, 120, 17);

        buttonGroup1.add(radioButton37);
        radioButton37.setText("[1] Risiko Sedang");
        radioButton37.setToolTipText("terdapat 3-4 gejala");
        radioButton37.setName("radioButton37"); // NOI18N
        radioButton37.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton37ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton37);
        radioButton37.setBounds(400, 420, 110, 17);

        jLabel269.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel269.setText("risiko tinggo jika skor 0 - 3");
        jLabel269.setName("jLabel269"); // NOI18N
        FormInput.add(jLabel269);
        jLabel269.setBounds(40, 900, 150, 23);

        G9.add(radioButton38);
        radioButton38.setText("[2] Risiko Tinggi");
        radioButton38.setToolTipText("terus menerus");
        radioButton38.setName("radioButton38"); // NOI18N
        radioButton38.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton38ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton38);
        radioButton38.setBounds(400, 510, 110, 17);

        G9.add(radioButton39);
        radioButton39.setText("[0] Tidak Ada Risiko");
        radioButton39.setToolTipText("jarang");
        radioButton39.setName("radioButton39"); // NOI18N
        radioButton39.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton39ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton39);
        radioButton39.setBounds(400, 570, 120, 17);

        G9.add(radioButton40);
        radioButton40.setText("[1] Risiko Sedang");
        radioButton40.setToolTipText("sering");
        radioButton40.setName("radioButton40"); // NOI18N
        radioButton40.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton40ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton40);
        radioButton40.setBounds(400, 540, 110, 17);

        jLabel270.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel270.setText("9. Penilaian Pemeriksa Terhadap Validitas Jawaban Pasien");
        jLabel270.setName("jLabel270"); // NOI18N
        FormInput.add(jLabel270);
        jLabel270.setBounds(390, 600, 600, 23);

        jLabel271.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel271.setText("8. Pikiran Kematian Saat ini (bervantasi yang berlebihan, selalu berbicara tentang kematian)");
        jLabel271.setName("jLabel271"); // NOI18N
        FormInput.add(jLabel271);
        jLabel271.setBounds(390, 480, 600, 23);

        jLabel272.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel272.setText("risiko tinggo jika skor 10+");
        jLabel272.setName("jLabel272"); // NOI18N
        FormInput.add(jLabel272);
        jLabel272.setBounds(40, 860, 150, 23);

        jLabel273.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel273.setText("risiko tinggo jika skor 4 - 9");
        jLabel273.setName("jLabel273"); // NOI18N
        FormInput.add(jLabel273);
        jLabel273.setBounds(40, 880, 150, 23);

        buttonGroup2.add(radioButton41);
        radioButton41.setText("[3] Isyaran risiko bunuh diri");
        radioButton41.setToolTipText("sering");
        radioButton41.setName("radioButton41"); // NOI18N
        radioButton41.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton41ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton41);
        radioButton41.setBounds(400, 670, 160, 17);

        buttonGroup2.add(radioButton42);
        radioButton42.setText("<html>[4] Jawaban tidak dapat dipercaya tetapi beberapa isyarat <br> menunjukan prilaku risiko bunuh diri ditemukan</html>");
        radioButton42.setToolTipText("terus menerus");
        radioButton42.setName("radioButton42"); // NOI18N
        radioButton42.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton42ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton42);
        radioButton42.setBounds(400, 620, 370, 50);

        buttonGroup2.add(radioButton43);
        radioButton43.setText("[0] Jawaban pasien dapat dipercaya");
        radioButton43.setToolTipText("jarang");
        radioButton43.setName("radioButton43"); // NOI18N
        radioButton43.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton43ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton43);
        radioButton43.setBounds(400, 700, 220, 17);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        String dP1="0";
        String dP2="0";
        String dP3="0";
        String dNi="0";
        String dN4="0";
        String dN5="0";
        String dN6="0";
        String dN7="0";
        String dN8="0";
        String dN9="0";
        
        if(radioButton3.isSelected()){
            dP1 = "0";
        } 
        else if (radioButton4.isSelected()){
            dP1 = "1";
        } 
        
        if(radioButton1.isSelected()){
            dP2 = "2";
        } 
        else if (radioButton2.isSelected()){
            dP2 = "1";
        } else if (radioButton5.isSelected()){
            dP2 = "0";
        }
        
        if(radioButton8.isSelected()){
            dP3 = "2";
        } 
        else if (radioButton10.isSelected()){
            dP3 = "1";
        }else if (radioButton9.isSelected()){
            dP3 = "0";
        } 
        
        if(radioButton15.isSelected()){
            dNi = "2";
        } 
        else if (radioButton17.isSelected()){
            dNi = "1";
        } else if (radioButton16.isSelected()){
            dNi = "0";
        }        
        
        if(radioButton22.isSelected()){
            dN4 = "2";
        } 
        else if (radioButton24.isSelected()){
            dN4 = "1";
        } else if (radioButton23.isSelected()){
            dN4 = "0";
        }
        
        if(radioButton29.isSelected()){
            dN5 = "2";
        } 
        else if (radioButton31.isSelected()){
            dN5 = "1";
        } else if (radioButton30.isSelected()){
            dN5 = "0";
        }

        if(radioButton32.isSelected()){
            dN6 = "2";
        } 
        else if (radioButton34.isSelected()){
            dN6 = "1";
        } else if (radioButton33.isSelected()){
            dN6 = "0";
        }
        
        if(radioButton35.isSelected()){
            dN7 = "2";
        } 
        else if (radioButton37.isSelected()){
            dN7 = "1";
        } else if (radioButton36.isSelected()){
            dN7 = "0";
        }
        
        if(radioButton38.isSelected()){
            dN8 = "2";
        } 
        else if (radioButton40.isSelected()){
            dN8 = "1";
        } else if (radioButton39.isSelected()){
            dN8 = "0";
        }
        
        if(radioButton42.isSelected()){
            dN9 = "4";
        } 
        else if (radioButton41.isSelected()){
            dN9 = "3";
        } else if (radioButton43.isSelected()){
            dN9 = "0";
        }
        
         if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(KdPetugas.getText().trim().equals("")||NmPetugas.getText().trim().equals("")){
            Valid.textKosong(KdPetugas,"Petugas");
        }else{
//            System.out.println(dP1+dP2+dP3+KdPetugas.getText());
//            JOptionPane.showMessageDialog(null,"a"+dP1 + "b"+dP2 + "c"+dP3 +"d"+dNi+"e"+dN4+"f"+dN5+"g"+dN6+"h"+dN7+"i"+dN8);
            if(Sequel.menyimpantf("assesmen_bundir","?,?,?,?,?,?,?,?,?,?,?,?,?","Data",13,new String[]{
                TNoRw.getText(),
                Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
//                Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem().toString(),
                KdPetugas.getText(),
                dP1,dP2,dP3,dNi,dN4,dN5,dN6,dN7,dN8,dN9,
               
            })==true)
            {
                tampil();
                emptTeks();
                JOptionPane.showMessageDialog(null,"Berhasil Menyimpan Data");
            }  
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,NmPetugas,BtnBatal);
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
                if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString())){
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
            Valid.textKosong(TNoRw,"pasien");
        }else if(KdPetugas.getText().trim().equals("")||NmPetugas.getText().trim().equals("")){
            Valid.textKosong(KdPetugas,"Pokter");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString())){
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
//        dokter.dispose();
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
                htmlContent = new StringBuilder();
                htmlContent.append(                             
                    "<tr class='isi'>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>No.Rawat</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>No.R.M.</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Nama Pasien</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Tgl.Lahir</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>JK</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Tanggal</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>P1</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>P1 Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>P2</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>P2 Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>P3</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>P3 Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>NI</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>NI Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>N4</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>N4 Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>N6</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>N6 Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>G5</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>G5 Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>G9</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>G9 Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Total Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Total Score</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>KdDokter</b></td>"+
                        "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Dokter</b></td>"+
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
                        "</tr>");
                }
                LoadHTML.setText(
                    "<html>"+
                      "<table width='4400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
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

                File f = new File("DataPenilaianTambahanBerisikoMelarikanDiri.html");            
                BufferedWriter bw = new BufferedWriter(new FileWriter(f));            
                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                            "<table width='4400px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                "<tr class='isi2'>"+
                                    "<td valign='top' align='center'>"+
                                        "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                        akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                        akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                        "<font size='2' face='Tahoma'>DATA PENILAIAN TAMBAHAN BERISIKO MELARIKAN DIRI<br><br></font>"+        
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
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void MnPenilaianTambahanMelarikanDiriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianTambahanMelarikanDiriActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),18).toString()+"\nID "+
                    (finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),17).toString():finger)+"\n"+Tanggal.getSelectedItem());
            Valid.MyReportqry("rptCetakResbun.jasper","report","::[ Formulir Penilaian PANSS REMISI ]::",
                    "SELECT assesmen_bundir.*, pegawai.nama, pasien.no_rkm_medis, pasien.nm_pasien, pasien.tgl_lahir, pasien.jk, reg_periksa.tgl_registrasi \n" +
                    "from assesmen_bundir \n" +
                    "inner join reg_periksa on assesmen_bundir.no_rawat=reg_periksa.no_rawat \n" +
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
                    "inner join pegawai on assesmen_bundir.nik=pegawai.nik "+
                    "where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
//            "where penilaian_ranap_panss_remisi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
//                "and penilaian_ranap_panss_remisi.tanggal='"+tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()+"'",param);
            
        }
    }//GEN-LAST:event_MnPenilaianTambahanMelarikanDiriActionPerformed

    private void radioButton30ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton30ActionPerformed
        
    }//GEN-LAST:event_radioButton30ActionPerformed

    private void radioButton29ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton29ActionPerformed
        // TODO add your handling code here:
      
    }//GEN-LAST:event_radioButton29ActionPerformed

    private void radioButton23ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton23ActionPerformed
        // TODO add your handling code here:
       
    }//GEN-LAST:event_radioButton23ActionPerformed

    private void radioButton22ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton22ActionPerformed
        // TODO add your handling code here:
       
    }//GEN-LAST:event_radioButton22ActionPerformed

    private void radioButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton16ActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_radioButton16ActionPerformed

    private void radioButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton15ActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_radioButton15ActionPerformed

    private void radioButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton9ActionPerformed
        // TODO add your handling code here:
       
    }//GEN-LAST:event_radioButton9ActionPerformed

    private void radioButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton8ActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_radioButton8ActionPerformed

    private void radioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton2ActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_radioButton2ActionPerformed

    private void radioButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton1ActionPerformed
        // if radio button kepilih
       
    }//GEN-LAST:event_radioButton1ActionPerformed

    private void DetikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikKeyPressed
        Valid.pindah(evt,Menit,BtnPetugas);
    }//GEN-LAST:event_DetikKeyPressed

    private void MenitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitKeyPressed
        Valid.pindah(evt,Jam,Detik);
    }//GEN-LAST:event_MenitKeyPressed

    private void JamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamKeyPressed
        Valid.pindah(evt,Tanggal,Menit);
    }//GEN-LAST:event_JamKeyPressed

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
        // Valid.pindah(evt, TNm, BtnSimpan);
    }//GEN-LAST:event_TNoRMKeyPressed

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        Valid.pindah(evt,TCari,Jam);
    }//GEN-LAST:event_TanggalKeyPressed

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasienKeyPressed
        Valid.pindah(evt,TCari,BtnSimpan);
    }//GEN-LAST:event_TPasienKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
            isPsien();
        }else{
            Valid.pindah(evt,TCari,Tanggal);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void KdPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugasKeyPressed

    private void BtnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasActionPerformed
//        petugas.isCek();
//        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
//        petugas.setLocationRelativeTo(internalFrame1);
//        petugas.setAlwaysOnTop(false);
//        petugas.setVisible(true);
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setAlwaysOnTop(false);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnPetugasActionPerformed

    private void BtnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void radioButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton3ActionPerformed

    private void radioButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton4ActionPerformed

    private void radioButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton5ActionPerformed

    private void radioButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton10ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton10ActionPerformed

    private void radioButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton17ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton17ActionPerformed

    private void radioButton24ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton24ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton24ActionPerformed

    private void radioButton31ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton31ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton31ActionPerformed

    private void radioButton32ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton32ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton32ActionPerformed

    private void radioButton33ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton33ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton33ActionPerformed

    private void radioButton34ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton34ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton34ActionPerformed

    private void radioButton35ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton35ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton35ActionPerformed

    private void radioButton36ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton36ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton36ActionPerformed

    private void radioButton37ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton37ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton37ActionPerformed

    private void radioButton38ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton38ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton38ActionPerformed

    private void radioButton39ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton39ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton39ActionPerformed

    private void radioButton40ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton40ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton40ActionPerformed

    private void radioButton41ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton41ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton41ActionPerformed

    private void radioButton42ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton42ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton42ActionPerformed

    private void radioButton43ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton43ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton43ActionPerformed

    private void TNoRwActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TNoRwActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRwActionPerformed

//    private void total() {
//        try {
//            textBox9.setText((Integer.parseInt(textBox1.getText()))+(Integer.parseInt(textBox2.getText()))+(Integer.parseInt(textBox3.getText()))+(Integer.parseInt(textBox4.getText()))+(Integer.parseInt(textBox5.getText()))+(Integer.parseInt(textBox6.getText()))+(Integer.parseInt(textBox7.getText()))+(Integer.parseInt(textBox8.getText()))+"");
//        } catch (Exception e) {
//            textBox9.setText("0");
//        }
////    int s1=Integer.parseInt(textBox1.getText());
////        int s2=Integer.parseInt(textBox2.getText());
////        int s3=Integer.parseInt(textBox3.getText());
////        int s4=Integer.parseInt(textBox4.getText());
////        int s5=Integer.parseInt(textBox5.getText());
////        int s6=Integer.parseInt(textBox6.getText());
////        int s7=Integer.parseInt(textBox7.getText());
////        int s8=Integer.parseInt(textBox8.getText());
////        
////        int totals = s1 + s2 + s3 + s4 + s5 + s6 + s7 + s8;
////        
////        int ddd=18;
//        
//}
    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMAssesmentRisBundir dialog = new RMAssesmentRisBundir(new javax.swing.JFrame(), true);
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
    private widget.Button BtnPetugas;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.CekBox ChkKejadian;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.ComboBox Detik;
    private widget.PanelBiasa FormInput;
    private javax.swing.ButtonGroup G5;
    private javax.swing.ButtonGroup G9;
    private widget.TextBox JK;
    private widget.ComboBox Jam;
    private widget.TextBox KdPetugas;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.ComboBox Menit;
    private javax.swing.JMenuItem MnPenilaianTambahanMelarikanDiri;
    private javax.swing.ButtonGroup N6;
    private widget.TextBox NmPetugas;
    private javax.swing.ButtonGroup P1;
    private javax.swing.ButtonGroup P2;
    private javax.swing.ButtonGroup P3;
    private javax.swing.ButtonGroup P4;
    private javax.swing.ButtonGroup P5;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal Tanggal;
    private widget.TextBox TglLahir;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel16;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel220;
    private widget.Label jLabel253;
    private widget.Label jLabel257;
    private widget.Label jLabel264;
    private widget.Label jLabel266;
    private widget.Label jLabel267;
    private widget.Label jLabel268;
    private widget.Label jLabel269;
    private widget.Label jLabel270;
    private widget.Label jLabel271;
    private widget.Label jLabel272;
    private widget.Label jLabel273;
    private widget.Label jLabel4;
    private widget.Label jLabel57;
    private widget.Label jLabel6;
    private widget.Label jLabel60;
    private widget.Label jLabel64;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private widget.Label label14;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.RadioButton radioButton1;
    private widget.RadioButton radioButton10;
    private widget.RadioButton radioButton15;
    private widget.RadioButton radioButton16;
    private widget.RadioButton radioButton17;
    private widget.RadioButton radioButton2;
    private widget.RadioButton radioButton22;
    private widget.RadioButton radioButton23;
    private widget.RadioButton radioButton24;
    private widget.RadioButton radioButton29;
    private widget.RadioButton radioButton3;
    private widget.RadioButton radioButton30;
    private widget.RadioButton radioButton31;
    private widget.RadioButton radioButton32;
    private widget.RadioButton radioButton33;
    private widget.RadioButton radioButton34;
    private widget.RadioButton radioButton35;
    private widget.RadioButton radioButton36;
    private widget.RadioButton radioButton37;
    private widget.RadioButton radioButton38;
    private widget.RadioButton radioButton39;
    private widget.RadioButton radioButton4;
    private widget.RadioButton radioButton40;
    private widget.RadioButton radioButton41;
    private widget.RadioButton radioButton42;
    private widget.RadioButton radioButton43;
    private widget.RadioButton radioButton5;
    private widget.RadioButton radioButton8;
    private widget.RadioButton radioButton9;
    private widget.ScrollPane scrollInput;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables
    
    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().toString().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "SELECT assesmen_bundir.*, pegawai.nama, pasien.no_rkm_medis, pasien.nm_pasien, pasien.tgl_lahir, pasien.jk " +
"from assesmen_bundir " +
"inner join reg_periksa on assesmen_bundir.no_rawat=reg_periksa.no_rawat " +
"inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
"inner join pegawai on assesmen_bundir.nik=pegawai.nik where "+
                    "assesmen_bundir.tanggal between ? and ? order by assesmen_bundir.tanggal");
                }else{
                ps=koneksi.prepareStatement(
                    "SELECT assesmen_bundir.*, pegawai.nama,pasien.no_rkm_medis, pasien.nm_pasien, pasien.tgl_lahir, pasien.jk " +
"from assesmen_bundir " +
"inner join reg_periksa on assesmen_bundir.no_rawat=reg_periksa.no_rawat " +
"inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
"inner join pegawai on assesmen_bundir.nik=pegawai.nik where "+
                    "assesmen_bundir.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or assesmen_bundir.nik like ? or pegawai.nik like ?) "+
                    "order by assesmen_bundir.tanggal ");
            }
                
            try {
                if(TCari.getText().toString().trim().equals("")){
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
                    // 1. Hitung total skornya dulu
    int totalSkor = rs.getInt("karena_percobaan_bundir") +
                        rs.getInt("komit_keselamatan") +
                        rs.getInt("ren_bundir") +
                        rs.getInt("rencata_mematikan") +
                        rs.getInt("riw_percobaan_bundir") +
                        rs.getInt("risiko_kabur") +
                        rs.getInt("ide_bunuh_diri") +
                        rs.getInt("gejala_putus_asa") +
                        rs.getInt("pikiran_kematian") +
                        rs.getInt("pen_pemeriksa");
                    // ... tambahkan semua kolom skor lainnya ...

    // 2. Tentukan kategori berdasarkan rentang
    String tampilanSkor = "0"; // Default jika 0 atau di luar jangkauan
    
    if (totalSkor <= 3) {
        tampilanSkor = "Risiko Rendah";
    } else if (totalSkor >= 4 && totalSkor <= 9) {
        tampilanSkor = "Risiko Sedang";
    } else if (totalSkor > 10) {
        tampilanSkor = "Risiko Tinggi";
    }
                    
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getString("tgl_lahir"),rs.getString("jk"),rs.getString("tanggal"),
                        
                        rs.getString("karena_percobaan_bundir"),
                        rs.getString("komit_keselamatan"),
                        rs.getString("ren_bundir"),
                        rs.getString("rencata_mematikan"),
                        rs.getString("riw_percobaan_bundir"),
                        rs.getString("risiko_kabur"),
                        rs.getString("ide_bunuh_diri"),
                        rs.getString("gejala_putus_asa"),
                        rs.getString("pikiran_kematian"),
                        rs.getString("pen_pemeriksa"),
                        tampilanSkor,
                        rs.getString("nik"),rs.getString("nama")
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
        }catch(SQLException e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }
    
    
    public void emptTeks() {
        ButtonGroup[] semuaGroup = {P1, P2, P3, P4, P5,N6,G5,G9, buttonGroup1,buttonGroup2};
            for (ButtonGroup g : semuaGroup) {
                g.clearSelection();
            }
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            JK.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            
            Jam.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(11,13));
            Menit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(14,16));
            Detik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(17,19));
            Valid.SetTgl(Tanggal,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            
//            KdPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
//            NmPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            
//            if(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().contains("Ya")){
//                radioButton4.setSelected(true);
//            }
//            else if (tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().contains("Tidak")){
//                radioButton3.setSelected(true);
//            }
//            if(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString().contains("Ya")){
//                radioButton8.setSelected(true);
//            }
//            else if (tbObat.getValueAt(tbObat.getSelectedRow(),7).toString().contains("Tidak")){
//                radioButton9.setSelected(true);
//            }
//            if(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString().contains("Ya")){
//                radioButton15.setSelected(true);
//            }
//            else if (tbObat.getValueAt(tbObat.getSelectedRow(),8).toString().contains("Tidak")){
//                radioButton16.setSelected(true);
//            }
//            if(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().contains("Ya")){
//                radioButton22.setSelected(true);
//            }
//            else if (tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().contains("Tidak")){
//                radioButton23.setSelected(true);
//            }
//            if(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString().contains("Ya")){
//                radioButton29.setSelected(true);
//            }
//            else if (tbObat.getValueAt(tbObat.getSelectedRow(),10).toString().contains("Tidak")){
//                radioButton30.setSelected(true);
//            }
            
//            textBox1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
//            textBox2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
//            textBox3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
//            textBox4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
//            textBox5.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
//            textBox6.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
//            textBox7.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
//            textBox8.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
//            textBox9.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
        }
    }
    private void isRawat() {
         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw.getText()+"' ",TNoRM);
    }

    private void isPsien() {
        try {
            ps=koneksi.prepareStatement("select pasien.nm_pasien,pasien.jk,pasien.tgl_lahir as lahir from pasien where pasien.no_rkm_medis=?");
            try {
                ps.setString(1,TNoRM.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TPasien.setText(rs.getString("nm_pasien"));
                    JK.setText(rs.getString("jk"));
                    TglLahir.setText(rs.getString("lahir"));
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }finally {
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
    
    public void setNoRm(String norwt, Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        Sequel.cariIsi("select reg_periksa.tgl_registrasi from reg_periksa where reg_periksa.no_rawat='"+norwt+"'", DTPCari1);
        DTPCari2.setDate(tgl2);
        isRawat();
        isPsien();
        ChkInput.setSelected(true);
        isForm();
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            if(internalFrame1.getHeight()>628){
                ChkInput.setVisible(false);
                PanelInput.setPreferredSize(new Dimension(WIDTH,340));
                FormInput.setVisible(true);      
                ChkInput.setVisible(true);
            }else{
                ChkInput.setVisible(false);
                PanelInput.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-190));
                FormInput.setVisible(true);      
                ChkInput.setVisible(true);
            }
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenilaian_tambahan_bunuh_diri());
        BtnHapus.setEnabled(akses.getpenilaian_tambahan_bunuh_diri());
        BtnEdit.setEnabled(akses.getpenilaian_tambahan_bunuh_diri());
        BtnPrint.setEnabled(akses.getpenilaian_tambahan_bunuh_diri()); 
        if(akses.getjml2()>=1){
            KdPetugas.setEditable(false);
            KdPetugas.setText(akses.getkode());
            NmPetugas.setText(dokter.tampil3(KdPetugas.getText()));
            if(NmPetugas.getText().equals("")){
                KdPetugas.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
        }            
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
                    nilai_jam =Jam.getSelectedIndex();
                    nilai_menit =Menit.getSelectedIndex();
                    nilai_detik =Detik.getSelectedIndex();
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
                Jam.setSelectedItem(jam);
                Menit.setSelectedItem(menit);
                Detik.setSelectedItem(detik);
            }
        };
        // Timer
        new Timer(1000, taskPerformer).start();
    }

    private void ganti() {
        String dP1="0";
        String dP2="0";
        String dP3="0";
        String dNi="0";
        String dN4="0";
        String dN5="0";
        String dN6="0";
        String dN7="0";
        String dN8="0";
        String dN9="0";
        
        if(radioButton3.isSelected()){
            dP1 = "0";
        } 
        else if (radioButton4.isSelected()){
            dP1 = "1";
        } 
        
        if(radioButton1.isSelected()){
            dP2 = "2";
        } 
        else if (radioButton2.isSelected()){
            dP2 = "1";
        } else if (radioButton5.isSelected()){
            dP2 = "0";
        }
        
        if(radioButton8.isSelected()){
            dP3 = "2";
        } 
        else if (radioButton10.isSelected()){
            dP3 = "1";
        }else if (radioButton9.isSelected()){
            dP3 = "0";
        } 
        
        if(radioButton15.isSelected()){
            dNi = "2";
        } 
        else if (radioButton17.isSelected()){
            dNi = "1";
        } else if (radioButton16.isSelected()){
            dNi = "0";
        }        
        
        if(radioButton22.isSelected()){
            dN4 = "2";
        } 
        else if (radioButton24.isSelected()){
            dN4 = "1";
        } else if (radioButton23.isSelected()){
            dN4 = "0";
        }
        
        if(radioButton29.isSelected()){
            dN5 = "2";
        } 
        else if (radioButton31.isSelected()){
            dN5 = "1";
        } else if (radioButton30.isSelected()){
            dN5 = "0";
        }

        if(radioButton32.isSelected()){
            dN6 = "2";
        } 
        else if (radioButton34.isSelected()){
            dN6 = "1";
        } else if (radioButton33.isSelected()){
            dN6 = "0";
        }
        
        if(radioButton35.isSelected()){
            dN7 = "2";
        } 
        else if (radioButton37.isSelected()){
            dN7 = "1";
        } else if (radioButton36.isSelected()){
            dN7 = "0";
        }
        
        if(radioButton38.isSelected()){
            dN8 = "2";
        } 
        else if (radioButton40.isSelected()){
            dN8 = "1";
        } else if (radioButton39.isSelected()){
            dN8 = "0";
        }
        
        if(radioButton42.isSelected()){
            dN9 = "4";
        } 
        else if (radioButton41.isSelected()){
            dN9 = "3";
        } else if (radioButton43.isSelected()){
            dN9 = "0";
        }
        
//         if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
//            Valid.textKosong(TNoRw,"pasien");
//        }else if(KdPetugas.getText().trim().equals("")||NmPetugas.getText().trim().equals("")){
//            Valid.textKosong(KdPetugas,"Petugas");
//        }else{
////            System.out.println(dP1+dP2+dP3+KdPetugas.getText());
////            JOptionPane.showMessageDialog(null,"a"+dP1 + "b"+dP2 + "c"+dP3 +"d"+dNi+"e"+dN4+"f"+dN5+"g"+dN6+"h"+dN7+"i"+dN8);
//            if(Sequel.menyimpantf("assesmen_bundir","?,?,?,?,?,?,?,?,?,?,?,?","Data",12,new String[]{
//                TNoRw.getText(),
//                Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
////                Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem().toString(),
//                KdPetugas.getText(),
//                dP1,dP2,dP3,dNi,dN4,dN5,dN6,dN7,dN8,
//       JOptionPane.showMessageDialog(null, Tanggal.getSelectedItem()+""+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem());
       System.out.println(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
        if(Sequel.mengedittf("assesmen_bundir",
                "tanggal=?","no_rawat=?,tanggal=?,nik=?,karena_percobaan_bundir=?,komit_keselamatan=?,ren_bundir=?,rencata_mematikan=?,riw_percobaan_bundir=?,risiko_kabur=?,ide_bunuh_diri=?,gejala_putus_asa=?,pikiran_kematian=?,pen_pemeriksa=?",14,new String[]{
                    
                TNoRw.getText(),
                Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),

                KdPetugas.getText(),
                dP1,dP2,dP3,dNi,dN4,dN5,dN6,dN7,dN8,dN9,
                tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
                
            })==true){
            tampil();
            emptTeks();
            JOptionPane.showMessageDialog(null,"Berhasil Mengubah Data");
//            TabRawat.setSelectedIndex(1);
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from assesmen_bundir where tanggal=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            emptTeks();
            LCount.setText(""+tabMode.getRowCount());
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }
    
    void setParams(String norwt,String norm,String nama,String tglhr) {
        TNoRw.setText(norwt);
        TNoRM.setText(norm);
        TPasien.setText(nama);
        TCari.setText(norwt);
        TglLahir.setText(tglhr);
        ChkInput.setSelected(true);
        isForm();
    }
}
