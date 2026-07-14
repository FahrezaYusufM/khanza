/*
 * By Mas Elkhanza
 */


package rekammedis;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Color;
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
import widget.TextBox;


/**
 *
 * @author perpustakaan
 */
public final class RMRehabsosDaily extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private StringBuilder htmlContent;
    private String finger="";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMRehabsosDaily(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        BtnPrint.setVisible(false);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Tanggal",
            "Cukur","Keterangan","Keramas","Keterangan","Potong Kuku","Keterangan","Gigi dan Mulut","Keterangan","Kerapihan baju","Keterangan",
            "Membersihkan Lingkungan","Keterangan","Merapikan Lingkungan","Keterangan","Rasa Kebersamaan","Keterangan","Kerjasama","Keterangan",
            "Keakraban","Keterangan","Rapi/tertip","Keterangan","Komunikasi","Keterangan","Paham Instruksi","Keterangan",
            "Menutup diri","Keterangan","NIP","Nama Petugas"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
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
            }else{
                column.setPreferredWidth(140);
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
        
        petugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){                   
                    KdDokter.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmDokter.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                }  
//                NIP.requestFocus();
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
        buttonGroup11 = new javax.swing.ButtonGroup();
        buttonGroup12 = new javax.swing.ButtonGroup();
        buttonGroup13 = new javax.swing.ButtonGroup();
        buttonGroup14 = new javax.swing.ButtonGroup();
        buttonGroup15 = new javax.swing.ButtonGroup();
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
        jLabel109 = new widget.Label();
        jSeparator7 = new javax.swing.JSeparator();
        jLabel117 = new widget.Label();
        jLabel118 = new widget.Label();
        jLabel110 = new widget.Label();
        jLabel119 = new widget.Label();
        jLabel120 = new widget.Label();
        jLabel111 = new widget.Label();
        jLabel122 = new widget.Label();
        jLabel123 = new widget.Label();
        jLabel124 = new widget.Label();
        jLabel112 = new widget.Label();
        jLabel125 = new widget.Label();
        jLabel126 = new widget.Label();
        jLabel127 = new widget.Label();
        labelTidak = new widget.Label();
        jLabel121 = new widget.Label();
        kuku = new widget.ComboBox();
        cukur = new widget.ComboBox();
        keramas = new widget.ComboBox();
        gigi = new widget.ComboBox();
        baju = new widget.ComboBox();
        bersihLingkungan = new widget.ComboBox();
        rapiLingkungan = new widget.ComboBox();
        kebersamaan = new widget.ComboBox();
        rapi = new widget.ComboBox();
        menutup = new widget.ComboBox();
        komunikasi = new widget.ComboBox();
        akrab = new widget.ComboBox();
        kerjasama = new widget.ComboBox();
        paham = new widget.ComboBox();
        jLabel113 = new widget.Label();
        jLabel128 = new widget.Label();
        jLabel131 = new widget.Label();
        ketKeramas = new widget.TextBox();
        ketCukur = new widget.TextBox();
        ketGigi = new widget.TextBox();
        ketKuku = new widget.TextBox();
        ketBaju = new widget.TextBox();
        ketRapiLingkungan = new widget.TextBox();
        ketBersihLingkungan = new widget.TextBox();
        ketKerjasama = new widget.TextBox();
        ketKebersamaan = new widget.TextBox();
        ketRapi = new widget.TextBox();
        ketKeakraban = new widget.TextBox();
        ketPaham = new widget.TextBox();
        ketKomunikasi = new widget.TextBox();
        ketMenutup = new widget.TextBox();
        txtya = new widget.Label();
        labelYa = new widget.Label();
        labelTidak1 = new widget.Label();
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
        MnPenilaianMedis.setText("Hasil Matriks Evaluasi ADL");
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Matriks Evaluasi Activity Daily Live ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(750, 690));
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

        label14.setText("Petugas :");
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
        label11.setBounds(538, 40, 52, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "15-12-2025 08:31:35" }));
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

        jLabel109.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel109.setText("1. Terhadap diri sendiri :");
        jLabel109.setName("jLabel109"); // NOI18N
        FormInput.add(jLabel109);
        jLabel109.setBounds(30, 110, 190, 23);

        jSeparator7.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator7.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator7.setName("jSeparator7"); // NOI18N
        FormInput.add(jSeparator7);
        jSeparator7.setBounds(60, 630, 750, 1);

        jLabel117.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel117.setText("a. Cukur");
        jLabel117.setName("jLabel117"); // NOI18N
        FormInput.add(jLabel117);
        jLabel117.setBounds(60, 130, 140, 23);

        jLabel118.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel118.setText("b. Keramas");
        jLabel118.setName("jLabel118"); // NOI18N
        FormInput.add(jLabel118);
        jLabel118.setBounds(60, 160, 190, 23);

        jLabel110.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel110.setText("d. Gigi dan mulut ");
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(60, 220, 190, 23);

        jLabel119.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel119.setText("c. Potong kuku");
        jLabel119.setName("jLabel119"); // NOI18N
        FormInput.add(jLabel119);
        jLabel119.setBounds(60, 190, 190, 23);

        jLabel120.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel120.setText("e. Kerapihan baju");
        jLabel120.setName("jLabel120"); // NOI18N
        FormInput.add(jLabel120);
        jLabel120.setBounds(60, 250, 190, 23);

        jLabel111.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel111.setText("b. Merapikan lingkungan");
        jLabel111.setName("jLabel111"); // NOI18N
        FormInput.add(jLabel111);
        jLabel111.setBounds(60, 350, 170, 23);

        jLabel122.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel122.setText("a. Membersihkan lingkungan");
        jLabel122.setName("jLabel122"); // NOI18N
        FormInput.add(jLabel122);
        jLabel122.setBounds(60, 320, 170, 23);

        jLabel123.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel123.setText("II. PENYESUAIAN DIRI ");
        jLabel123.setName("jLabel123"); // NOI18N
        FormInput.add(jLabel123);
        jLabel123.setBounds(20, 390, 170, 23);

        jLabel124.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel124.setText("1. Rasa kebersamaan");
        jLabel124.setName("jLabel124"); // NOI18N
        FormInput.add(jLabel124);
        jLabel124.setBounds(40, 420, 170, 23);

        jLabel112.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel112.setText("3. Keakraban");
        jLabel112.setName("jLabel112"); // NOI18N
        FormInput.add(jLabel112);
        jLabel112.setBounds(40, 480, 170, 23);

        jLabel125.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel125.setText("2. Kerjasama");
        jLabel125.setName("jLabel125"); // NOI18N
        FormInput.add(jLabel125);
        jLabel125.setBounds(40, 450, 170, 23);

        jLabel126.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel126.setText("4. Rapi/ tertib");
        jLabel126.setName("jLabel126"); // NOI18N
        FormInput.add(jLabel126);
        jLabel126.setBounds(40, 510, 170, 23);

        jLabel127.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel127.setText("2. Terhadap lingkungan : ");
        jLabel127.setName("jLabel127"); // NOI18N
        FormInput.add(jLabel127);
        jLabel127.setBounds(40, 290, 190, 23);

        labelTidak.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        labelTidak.setText("Jumlah tidak :");
        labelTidak.setName("labelTidak"); // NOI18N
        FormInput.add(labelTidak);
        labelTidak.setBounds(290, 660, 80, 20);

        jLabel121.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel121.setText("I. KEBERSIHAN");
        jLabel121.setName("jLabel121"); // NOI18N
        FormInput.add(jLabel121);
        jLabel121.setBounds(20, 90, 130, 23);

        kuku.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        kuku.setName("kuku"); // NOI18N
        kuku.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                kukuItemStateChanged(evt);
            }
        });
        FormInput.add(kuku);
        kuku.setBounds(260, 190, 70, 20);

        cukur.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cukur.setName("cukur"); // NOI18N
        cukur.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cukurItemStateChanged(evt);
            }
        });
        FormInput.add(cukur);
        cukur.setBounds(260, 130, 70, 20);

        keramas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        keramas.setName("keramas"); // NOI18N
        keramas.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                keramasItemStateChanged(evt);
            }
        });
        FormInput.add(keramas);
        keramas.setBounds(260, 160, 70, 20);

        gigi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        gigi.setName("gigi"); // NOI18N
        gigi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                gigiItemStateChanged(evt);
            }
        });
        FormInput.add(gigi);
        gigi.setBounds(260, 220, 70, 20);

        baju.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        baju.setName("baju"); // NOI18N
        baju.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                bajuItemStateChanged(evt);
            }
        });
        FormInput.add(baju);
        baju.setBounds(260, 250, 70, 20);

        bersihLingkungan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        bersihLingkungan.setName("bersihLingkungan"); // NOI18N
        bersihLingkungan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                bersihLingkunganItemStateChanged(evt);
            }
        });
        FormInput.add(bersihLingkungan);
        bersihLingkungan.setBounds(260, 320, 70, 20);

        rapiLingkungan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        rapiLingkungan.setName("rapiLingkungan"); // NOI18N
        rapiLingkungan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                rapiLingkunganItemStateChanged(evt);
            }
        });
        FormInput.add(rapiLingkungan);
        rapiLingkungan.setBounds(260, 350, 70, 20);

        kebersamaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        kebersamaan.setName("kebersamaan"); // NOI18N
        kebersamaan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                kebersamaanItemStateChanged(evt);
            }
        });
        FormInput.add(kebersamaan);
        kebersamaan.setBounds(260, 420, 70, 20);

        rapi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        rapi.setName("rapi"); // NOI18N
        rapi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                rapiItemStateChanged(evt);
            }
        });
        FormInput.add(rapi);
        rapi.setBounds(260, 510, 70, 20);

        menutup.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        menutup.setName("menutup"); // NOI18N
        menutup.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                menutupItemStateChanged(evt);
            }
        });
        FormInput.add(menutup);
        menutup.setBounds(260, 600, 70, 20);

        komunikasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        komunikasi.setName("komunikasi"); // NOI18N
        komunikasi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                komunikasiItemStateChanged(evt);
            }
        });
        FormInput.add(komunikasi);
        komunikasi.setBounds(260, 540, 70, 20);

        akrab.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        akrab.setName("akrab"); // NOI18N
        akrab.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                akrabItemStateChanged(evt);
            }
        });
        FormInput.add(akrab);
        akrab.setBounds(260, 480, 70, 20);

        kerjasama.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        kerjasama.setName("kerjasama"); // NOI18N
        kerjasama.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                kerjasamaItemStateChanged(evt);
            }
        });
        FormInput.add(kerjasama);
        kerjasama.setBounds(260, 450, 70, 20);

        paham.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        paham.setName("paham"); // NOI18N
        paham.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                pahamItemStateChanged(evt);
            }
        });
        FormInput.add(paham);
        paham.setBounds(260, 570, 70, 20);

        jLabel113.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel113.setText("6. Memahami instruksi");
        jLabel113.setName("jLabel113"); // NOI18N
        FormInput.add(jLabel113);
        jLabel113.setBounds(40, 570, 170, 23);

        jLabel128.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel128.setText("5. Komunikasi");
        jLabel128.setName("jLabel128"); // NOI18N
        FormInput.add(jLabel128);
        jLabel128.setBounds(40, 540, 170, 23);

        jLabel131.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel131.setText("7. Menutup diri");
        jLabel131.setName("jLabel131"); // NOI18N
        FormInput.add(jLabel131);
        jLabel131.setBounds(40, 600, 170, 23);

        ketKeramas.setName("ketKeramas"); // NOI18N
        ketKeramas.setPreferredSize(new java.awt.Dimension(64, 20));
        ketKeramas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketKeramasActionPerformed(evt);
            }
        });
        FormInput.add(ketKeramas);
        ketKeramas.setBounds(350, 160, 260, 24);

        ketCukur.setName("ketCukur"); // NOI18N
        ketCukur.setPreferredSize(new java.awt.Dimension(64, 20));
        ketCukur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketCukurActionPerformed(evt);
            }
        });
        FormInput.add(ketCukur);
        ketCukur.setBounds(350, 130, 260, 24);

        ketGigi.setName("ketGigi"); // NOI18N
        ketGigi.setPreferredSize(new java.awt.Dimension(64, 20));
        ketGigi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketGigiActionPerformed(evt);
            }
        });
        FormInput.add(ketGigi);
        ketGigi.setBounds(350, 220, 260, 24);

        ketKuku.setName("ketKuku"); // NOI18N
        ketKuku.setPreferredSize(new java.awt.Dimension(64, 20));
        ketKuku.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketKukuActionPerformed(evt);
            }
        });
        FormInput.add(ketKuku);
        ketKuku.setBounds(350, 190, 260, 24);

        ketBaju.setName("ketBaju"); // NOI18N
        ketBaju.setPreferredSize(new java.awt.Dimension(64, 20));
        ketBaju.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketBajuActionPerformed(evt);
            }
        });
        FormInput.add(ketBaju);
        ketBaju.setBounds(350, 250, 260, 24);

        ketRapiLingkungan.setName("ketRapiLingkungan"); // NOI18N
        ketRapiLingkungan.setPreferredSize(new java.awt.Dimension(64, 23));
        ketRapiLingkungan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketRapiLingkunganActionPerformed(evt);
            }
        });
        FormInput.add(ketRapiLingkungan);
        ketRapiLingkungan.setBounds(350, 350, 260, 24);

        ketBersihLingkungan.setName("ketBersihLingkungan"); // NOI18N
        ketBersihLingkungan.setPreferredSize(new java.awt.Dimension(64, 23));
        ketBersihLingkungan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketBersihLingkunganActionPerformed(evt);
            }
        });
        FormInput.add(ketBersihLingkungan);
        ketBersihLingkungan.setBounds(350, 320, 260, 24);

        ketKerjasama.setName("ketKerjasama"); // NOI18N
        ketKerjasama.setPreferredSize(new java.awt.Dimension(64, 23));
        ketKerjasama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketKerjasamaActionPerformed(evt);
            }
        });
        FormInput.add(ketKerjasama);
        ketKerjasama.setBounds(350, 450, 260, 24);

        ketKebersamaan.setName("ketKebersamaan"); // NOI18N
        ketKebersamaan.setPreferredSize(new java.awt.Dimension(64, 23));
        ketKebersamaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketKebersamaanActionPerformed(evt);
            }
        });
        FormInput.add(ketKebersamaan);
        ketKebersamaan.setBounds(350, 420, 260, 24);

        ketRapi.setName("ketRapi"); // NOI18N
        ketRapi.setPreferredSize(new java.awt.Dimension(64, 23));
        ketRapi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketRapiActionPerformed(evt);
            }
        });
        FormInput.add(ketRapi);
        ketRapi.setBounds(350, 510, 260, 24);

        ketKeakraban.setName("ketKeakraban"); // NOI18N
        ketKeakraban.setPreferredSize(new java.awt.Dimension(64, 23));
        ketKeakraban.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketKeakrabanActionPerformed(evt);
            }
        });
        FormInput.add(ketKeakraban);
        ketKeakraban.setBounds(350, 480, 260, 24);

        ketPaham.setName("ketPaham"); // NOI18N
        ketPaham.setPreferredSize(new java.awt.Dimension(64, 23));
        ketPaham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketPahamActionPerformed(evt);
            }
        });
        FormInput.add(ketPaham);
        ketPaham.setBounds(350, 570, 260, 24);

        ketKomunikasi.setName("ketKomunikasi"); // NOI18N
        ketKomunikasi.setPreferredSize(new java.awt.Dimension(64, 23));
        ketKomunikasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketKomunikasiActionPerformed(evt);
            }
        });
        FormInput.add(ketKomunikasi);
        ketKomunikasi.setBounds(350, 540, 260, 24);

        ketMenutup.setName("ketMenutup"); // NOI18N
        ketMenutup.setPreferredSize(new java.awt.Dimension(64, 23));
        ketMenutup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ketMenutupActionPerformed(evt);
            }
        });
        FormInput.add(ketMenutup);
        ketMenutup.setBounds(350, 600, 260, 24);

        txtya.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtya.setText("Jumlah ya :");
        txtya.setName("txtya"); // NOI18N
        FormInput.add(txtya);
        txtya.setBounds(160, 660, 60, 23);

        labelYa.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        labelYa.setName("labelYa"); // NOI18N
        FormInput.add(labelYa);
        labelYa.setBounds(220, 660, 40, 23);

        labelTidak1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        labelTidak1.setName("labelTidak1"); // NOI18N
        FormInput.add(labelTidak1);
        labelTidak1.setBounds(370, 660, 40, 20);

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
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "15-12-2025" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "15-12-2025" }));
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
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Petugas");
        }else{
            if(Sequel.menyimpantf(
                "rehabsos_daily",
                "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?",
                "No.Rawat, Tanggal & Jam",
                31,new String[] {
                    TNoRw.getText(),
                    Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),
                    cukur.getSelectedItem().toString(),
                    keramas.getSelectedItem().toString(),
                    kuku.getSelectedItem().toString(),
                    gigi.getSelectedItem().toString(),
                    baju.getSelectedItem().toString(),
                    bersihLingkungan.getSelectedItem().toString(),
                    rapiLingkungan.getSelectedItem().toString(),
                    kebersamaan.getSelectedItem().toString(),
                    kerjasama.getSelectedItem().toString(),
                    akrab.getSelectedItem().toString(),
                    rapi.getSelectedItem().toString(),
                    komunikasi.getSelectedItem().toString(),
                    paham.getSelectedItem().toString(),
                    menutup.getSelectedItem().toString(),
                    ketCukur.getText(),ketKeramas.getText(),ketKuku.getText(),ketGigi.getText(),ketBaju.getText(),ketBersihLingkungan.getText(),
                    ketRapiLingkungan.getText(),ketKebersamaan.getText(),ketKerjasama.getText(),ketKeakraban.getText(),ketRapi.getText(),ketKomunikasi.getText(),
                    ketPaham.getText(),ketMenutup.getText(),
                    KdDokter.getText()
                })==true){
                    emptTeks();
                    JOptionPane.showMessageDialog(rootPane, "Berhasil disimpan!");
                }

        }
    
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,ketCukur,BtnBatal);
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
                if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString())){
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
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString())){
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
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_pre_operasi.tanggal,"+
                        "penilaian_pre_operasi.kd_dokter,penilaian_pre_operasi.ringkasan_klinik,penilaian_pre_operasi.pemeriksaan_fisik,penilaian_pre_operasi.pemeriksaan_diagnostik,"+
                        "penilaian_pre_operasi.diagnosa_pre_operasi,penilaian_pre_operasi.rencana_tindakan_bedah,penilaian_pre_operasi.hal_hal_yang_perludi_persiapkan,"+
                        "penilaian_pre_operasi.terapi_pre_operasi,dokter.nm_dokter from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_pre_operasi on reg_periksa.no_rawat=penilaian_pre_operasi.no_rawat "+
                        "inner join dokter on penilaian_pre_operasi.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_pre_operasi.tanggal between ? and ? order by penilaian_pre_operasi.tanggal");
                }else{
                    ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,penilaian_pre_operasi.tanggal,"+
                        "penilaian_pre_operasi.kd_dokter,penilaian_pre_operasi.ringkasan_klinik,penilaian_pre_operasi.pemeriksaan_fisik,penilaian_pre_operasi.pemeriksaan_diagnostik,"+
                        "penilaian_pre_operasi.diagnosa_pre_operasi,penilaian_pre_operasi.rencana_tindakan_bedah,penilaian_pre_operasi.hal_hal_yang_perludi_persiapkan,"+
                        "penilaian_pre_operasi.terapi_pre_operasi,dokter.nm_dokter from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join penilaian_pre_operasi on reg_periksa.no_rawat=penilaian_pre_operasi.no_rawat "+
                        "inner join dokter on penilaian_pre_operasi.kd_dokter=dokter.kd_dokter where "+
                        "penilaian_pre_operasi.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_pre_operasi.kd_dokter like ? or dokter.nm_dokter like ?) order by penilaian_pre_operasi.tanggal");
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
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='300px'><b>Ringkasan Klinik</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='300px'><b>Pemeriksaan Fisik</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='300px'><b>Pemeriksaan Diagnostik</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='300px'><b>Diagnosa Pre Operasi</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='300px'><b>Rencana Tindakan Bedah</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='300px'><b>Hal-hal Yang Perlu Dipersiapkan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='300px'><b>Terapi Pre Operasi</b></td>"+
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
                               "<td valign='top'>"+rs.getString("ringkasan_klinik")+"</td>"+
                               "<td valign='top'>"+rs.getString("pemeriksaan_fisik")+"</td>"+
                               "<td valign='top'>"+rs.getString("pemeriksaan_diagnostik")+"</td>"+
                               "<td valign='top'>"+rs.getString("diagnosa_pre_operasi")+"</td>"+
                               "<td valign='top'>"+rs.getString("rencana_tindakan_bedah")+"</td>"+
                               "<td valign='top'>"+rs.getString("hal_hal_yang_perludi_persiapkan")+"</td>"+
                               "<td valign='top'>"+rs.getString("terapi_pre_operasi")+"</td>"+
                            "</tr>");
                    }
                    LoadHTML.setText(
                        "<html>"+
                          "<table width='2890px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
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
                                "<table width='2890px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA PENILAIAN PRE OPERASI<br><br></font>"+        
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
                    isRawat();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                    isRawat();
                    TabRawat.setSelectedIndex(0);
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        petugas.emptTeks();
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setVisible(true);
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
        //Valid.pindah(evt,Edukasi,Anamnesis);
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
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())); 
            
            Valid.MyReportqry("rptCetakHasilRehabsosADL.jasper","report","::[ Hasil Rehabsos ADL ]::",
                "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,\n" +
                "rehabsos_daily.*, petugas.nama from reg_periksa \n" +
                "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
                "inner join rehabsos_daily on reg_periksa.no_rawat=rehabsos_daily.no_rawat\n" +
                "inner join petugas on petugas.nip=rehabsos_daily.nip where rehabsos_daily.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                "and rehabsos_daily.tanggal='"+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void cukurItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cukurItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_cukurItemStateChanged

    private void bersihLingkunganItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_bersihLingkunganItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_bersihLingkunganItemStateChanged

    private void rapiLingkunganItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_rapiLingkunganItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_rapiLingkunganItemStateChanged

    private void kebersamaanItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_kebersamaanItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_kebersamaanItemStateChanged

    private void rapiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_rapiItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_rapiItemStateChanged

    private void menutupItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_menutupItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_menutupItemStateChanged

    private void komunikasiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_komunikasiItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_komunikasiItemStateChanged

    private void akrabItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_akrabItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_akrabItemStateChanged

    private void kerjasamaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_kerjasamaItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_kerjasamaItemStateChanged

    private void pahamItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_pahamItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_pahamItemStateChanged

    private void bajuItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_bajuItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_bajuItemStateChanged

    private void gigiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_gigiItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_gigiItemStateChanged

    private void keramasItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_keramasItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_keramasItemStateChanged

    private void kukuItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_kukuItemStateChanged
        totalSkor2();
    }//GEN-LAST:event_kukuItemStateChanged

    private void ketKeramasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketKeramasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketKeramasActionPerformed

    private void ketCukurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketCukurActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketCukurActionPerformed

    private void ketGigiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketGigiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketGigiActionPerformed

    private void ketKukuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketKukuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketKukuActionPerformed

    private void ketBajuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketBajuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketBajuActionPerformed

    private void ketRapiLingkunganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketRapiLingkunganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketRapiLingkunganActionPerformed

    private void ketBersihLingkunganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketBersihLingkunganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketBersihLingkunganActionPerformed

    private void ketKerjasamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketKerjasamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketKerjasamaActionPerformed

    private void ketKebersamaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketKebersamaanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketKebersamaanActionPerformed

    private void ketRapiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketRapiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketRapiActionPerformed

    private void ketKeakrabanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketKeakrabanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketKeakrabanActionPerformed

    private void ketPahamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketPahamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketPahamActionPerformed

    private void ketKomunikasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketKomunikasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketKomunikasiActionPerformed

    private void ketMenutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ketMenutupActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketMenutupActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMRehabsosDaily dialog = new RMRehabsosDaily(new javax.swing.JFrame(), true);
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
    private widget.ComboBox akrab;
    private widget.ComboBox baju;
    private widget.ComboBox bersihLingkungan;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup10;
    private javax.swing.ButtonGroup buttonGroup11;
    private javax.swing.ButtonGroup buttonGroup12;
    private javax.swing.ButtonGroup buttonGroup13;
    private javax.swing.ButtonGroup buttonGroup14;
    private javax.swing.ButtonGroup buttonGroup15;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.ButtonGroup buttonGroup5;
    private javax.swing.ButtonGroup buttonGroup6;
    private javax.swing.ButtonGroup buttonGroup7;
    private javax.swing.ButtonGroup buttonGroup8;
    private javax.swing.ButtonGroup buttonGroup9;
    private widget.ComboBox cukur;
    private widget.ComboBox gigi;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel10;
    private widget.Label jLabel109;
    private widget.Label jLabel11;
    private widget.Label jLabel110;
    private widget.Label jLabel111;
    private widget.Label jLabel112;
    private widget.Label jLabel113;
    private widget.Label jLabel117;
    private widget.Label jLabel118;
    private widget.Label jLabel119;
    private widget.Label jLabel120;
    private widget.Label jLabel121;
    private widget.Label jLabel122;
    private widget.Label jLabel123;
    private widget.Label jLabel124;
    private widget.Label jLabel125;
    private widget.Label jLabel126;
    private widget.Label jLabel127;
    private widget.Label jLabel128;
    private widget.Label jLabel131;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator7;
    private widget.ComboBox kebersamaan;
    private widget.ComboBox keramas;
    private widget.ComboBox kerjasama;
    private widget.TextBox ketBaju;
    private widget.TextBox ketBersihLingkungan;
    private widget.TextBox ketCukur;
    private widget.TextBox ketGigi;
    private widget.TextBox ketKeakraban;
    private widget.TextBox ketKebersamaan;
    private widget.TextBox ketKeramas;
    private widget.TextBox ketKerjasama;
    private widget.TextBox ketKomunikasi;
    private widget.TextBox ketKuku;
    private widget.TextBox ketMenutup;
    private widget.TextBox ketPaham;
    private widget.TextBox ketRapi;
    private widget.TextBox ketRapiLingkungan;
    private widget.ComboBox komunikasi;
    private widget.ComboBox kuku;
    private widget.Label label11;
    private widget.Label label14;
    private widget.Label labelTidak;
    private widget.Label labelTidak1;
    private widget.Label labelYa;
    private widget.ComboBox menutup;
    private widget.ComboBox paham;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ComboBox rapi;
    private widget.ComboBox rapiLingkungan;
    private widget.ScrollPane scrollInput;
    private widget.Table tbObat;
    private widget.Label txtya;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "SELECT reg_periksa.no_rawat, pasien.no_rkm_medis, pasien.nm_pasien, " +
                        "IF(pasien.jk='L','Laki-Laki','Perempuan') AS jk, pasien.tgl_lahir, " +
                        "rehabsos_daily.*, petugas.nama " +
                        "FROM reg_periksa " +
                        "INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis " +
                        "INNER JOIN rehabsos_daily ON reg_periksa.no_rawat = rehabsos_daily.no_rawat " +
                        "INNER JOIN petugas ON rehabsos_daily.nip = petugas.nip " +
                        "WHERE rehabsos_daily.tanggal BETWEEN ? AND ? " +
                        "ORDER BY rehabsos_daily.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "SELECT reg_periksa.no_rawat, pasien.no_rkm_medis, pasien.nm_pasien, " +
                        "IF(pasien.jk='L','Laki-Laki','Perempuan') AS jk, pasien.tgl_lahir, " +
                        "rehabsos_daily.*, petugas.nama " +
                        "FROM reg_periksa " +
                        "INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis " +
                        "INNER JOIN rehabsos_daily ON reg_periksa.no_rawat = rehabsos_daily.no_rawat " +
                        "INNER JOIN petugas ON rehabsos_daily.nip = petugas.nip " +
                        "where "+
                        "rehabsos_daily.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "rehabsos_daily.nip like ? or petugas.nama like ?) order by rehabsos_daily.tanggal");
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
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk"),
                        rs.getString("tanggal"),rs.getString("cukur"), rs.getString("ket_cukur"),rs.getString("keramas"),rs.getString("ket_keramas"),rs.getString("kuku"),
                        rs.getString("ket_kuku"),rs.getString("gigi"),rs.getString("ket_gigi"),rs.getString("baju"),rs.getString("ket_baju"),rs.getString("bersih_lingkungan"),rs.getString("ket_bersihlingkungan"),
                        rs.getString("rapi_lingkungan"),rs.getString("ket_rapilingkungan"),rs.getString("kebersamaan"),rs.getString("ket_kebersamaan"),rs.getString("kerjasama"),rs.getString("ket_kerjasama"),
                        rs.getString("keakraban"),rs.getString("ket_keakraban"),rs.getString("rapi"),rs.getString("ket_rapi"),rs.getString("komunikasi"),rs.getString("ket_komunikasi"),rs.getString("paham"),
                        rs.getString("ket_paham"),rs.getString("menutup"),rs.getString("ket_menutup"),
                        rs.getString("nip"), rs.getString("nama")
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
        cukur.setSelectedIndex(0);
        keramas.setSelectedIndex(0);
        kuku.setSelectedIndex(0);
        gigi.setSelectedIndex(0);
        baju.setSelectedIndex(0);
        bersihLingkungan.setSelectedIndex(0);
        rapiLingkungan.setSelectedIndex(0);
        kebersamaan.setSelectedIndex(0);
        kerjasama.setSelectedIndex(0);
        akrab.setSelectedIndex(0);
        rapi.setSelectedIndex(0);
        komunikasi.setSelectedIndex(0);
        paham.setSelectedIndex(0);
        menutup.setSelectedIndex(0);
        
        ketCukur.setText("");
        ketKeramas.setText("");
        ketKuku.setText("");
        ketGigi.setText("");
        ketBaju.setText("");
        ketBersihLingkungan.setText("");
        ketRapiLingkungan.setText("");
        ketKebersamaan.setText("");
        ketKerjasama.setText("");
        ketKeakraban.setText("");
        ketRapi.setText("");
        ketKomunikasi.setText("");
        ketPaham.setText("");
        ketMenutup.setText("");
        
        
        TglAsuhan.setDate(new Date());
        TabRawat.setSelectedIndex(0);
        
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()); 
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            cukur.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            keramas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            kuku.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            gigi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            baju.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            bersihLingkungan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            rapiLingkungan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            kebersamaan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            kerjasama.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            akrab.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            rapi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            komunikasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            paham.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            menutup.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            
            
            ketCukur.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            ketKeramas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            ketKuku.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            ketGigi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            ketBaju.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            ketBersihLingkungan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            ketRapiLingkungan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            ketKebersamaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            ketKerjasama.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            ketKeakraban.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            ketRapi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            ketKomunikasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            ketPaham.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            ketMenutup.setText(tbObat.getValueAt(tbObat.getSelectedRow(),33).toString());
//            txtTotal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
//            Kesimpulan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
//            textProblem.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
//            Keterangan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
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
        BtnSimpan.setEnabled(akses.gethasil_rehabsos());
        BtnHapus.setEnabled(akses.gethasil_rehabsos());
        BtnEdit.setEnabled(akses.gethasil_rehabsos());
        BtnEdit.setEnabled(akses.gethasil_rehabsos());
        if(akses.getjml2()>=1){
            KdDokter.setEditable(false);
            BtnDokter.setEnabled(false);
            KdDokter.setText(akses.getkode());
            NmDokter.setText(petugas.tampil3(KdDokter.getText()));
            if(NmDokter.getText().equals("")){
                KdDokter.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
        }            
    }
    
    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from rehabsos_daily where no_rawat=? and tanggal=?",2,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {
        if(Sequel.mengedittf("rehabsos_daily","no_rawat=? and tanggal=?","no_rawat=?,tanggal=?,cukur=?,keramas=?,kuku=?,gigi=?,baju=?,bersih_lingkungan=?,"+
                "rapi_lingkungan=?,kebersamaan=?,kerjasama=?,keakraban=?,rapi=?,komunikasi=?,paham=?,menutup=?,ket_cukur=?,ket_keramas=?,ket_kuku=?,ket_gigi=?,"+
                "ket_baju=?,ket_bersihlingkungan=?,ket_rapilingkungan=?,ket_kebersamaan=?,ket_kerjasama=?,ket_keakraban=?,ket_rapi=?,ket_komunikasi=?,ket_paham=?,"+
                "ket_menutup=?",32,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),
                cukur.getSelectedItem().toString(),
                keramas.getSelectedItem().toString(),
                kuku.getSelectedItem().toString(),
                gigi.getSelectedItem().toString(),
                baju.getSelectedItem().toString(),
                bersihLingkungan.getSelectedItem().toString(),
                rapiLingkungan.getSelectedItem().toString(),
                kebersamaan.getSelectedItem().toString(),
                kerjasama.getSelectedItem().toString(),
                akrab.getSelectedItem().toString(),
                rapi.getSelectedItem().toString(),
                komunikasi.getSelectedItem().toString(),
                paham.getSelectedItem().toString(),
                menutup.getSelectedItem().toString(),
                ketCukur.getText(),ketKeramas.getText(),ketKuku.getText(),ketGigi.getText(),ketBaju.getText(),ketBersihLingkungan.getText(),
                ketRapiLingkungan.getText(),ketKebersamaan.getText(),ketKerjasama.getText(),ketKeakraban.getText(),ketRapi.getText(),ketKomunikasi.getText(),
                ketPaham.getText(),ketMenutup.getText(),
                
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
            })==true){
               tampil();
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }
    
    private void totalSkor2(){
        widget.ComboBox[] comboBoxes = new widget.ComboBox[] {
            cukur,
            keramas,
            kuku,
            gigi,
            baju,
            bersihLingkungan,
            rapiLingkungan,
            kebersamaan,
            kerjasama,
            akrab,
            rapi,
            komunikasi,
            paham,
            menutup,
        };

        int jumlahYa = 0;
        int jumlahTidak = 0;

        for (widget.ComboBox combo : comboBoxes) {
            if (combo.getSelectedItem() != null) {
                String value = combo.getSelectedItem().toString();
                if ("Ya".equalsIgnoreCase(value)) {
                    jumlahYa++;
                } else if ("Tidak".equalsIgnoreCase(value)) {
                    jumlahTidak++;
                }
            }
        }

        labelYa.setText(String.valueOf(jumlahYa));
        labelTidak1.setText(String.valueOf(jumlahTidak));
    }
    
    
    
   
}
