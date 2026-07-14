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
public final class RMHasilRehabLatihanKerja extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private StringBuilder htmlContent;
    private String finger="", posisi="";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMHasilRehabLatihanKerja(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        BtnPrint.setVisible(false);
        
        tabMode=new DefaultTableModel(null,new Object[]{
           "No.Rawat","No.RM","Nama Pasien","Terapi Ke -","Tanggal Terapi","Jam Terapi","Bangsal","Diagnosa",
            "A1","A2",
            "B1","B2","B3",
            "C1","C2","C3","C4","C5","C6","C7","C8","C9", 
            "D1","D2",
            "E1","E2",
            "Total Skor",
            "Kode Petugas", "Nama Petugas", "Bagian"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 30; i++) {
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
                column.setPreferredWidth(80);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(115);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(50);
            }else if(i==10){
                column.setPreferredWidth(50);
            }else if(i==11){
                column.setPreferredWidth(50);
            }else if(i==12){
                column.setPreferredWidth(50);
            }else if(i==13){
                column.setPreferredWidth(50);
            }else if(i==14){
                column.setPreferredWidth(50);
            }else if(i==15){
                column.setPreferredWidth(50);
            }else if(i==16){
                column.setPreferredWidth(50);
            }else if(i==17){
                column.setPreferredWidth(50);
            }else if(i==18){
                column.setPreferredWidth(50);
            }else if(i==19){
                column.setPreferredWidth(50);
            }else if(i==20){
                column.setPreferredWidth(50);
            }else if(i==21){
                column.setPreferredWidth(50);
            }else if(i==22){
                column.setPreferredWidth(50);
            }else if(i==23){
                column.setPreferredWidth(50);
            }else if(i==24){
                column.setPreferredWidth(50);
            }else if(i==25){
                column.setPreferredWidth(50);
            }else if(i==26){
                column.setPreferredWidth(80);
            }else if(i==27){
                column.setPreferredWidth(170);
            }else if(i==28){
                column.setPreferredWidth(170);
            }else if(i==28){
                column.setPreferredWidth(250);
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
        
//         petugas.addWindowListener(new WindowListener() {
//            @Override
//            public void windowOpened(WindowEvent e) {}
//            @Override
//            public void windowClosing(WindowEvent e) {}
//            @Override
//            public void windowClosed(WindowEvent e) {
//                if(petugas.getTable().getSelectedRow()!= -1){ 
//                    KdDokter.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
//                    NmDokter.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());   
//                }              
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
        Bangsal = new widget.TextBox();
        jLabel10 = new widget.Label();
        jSeparator1 = new javax.swing.JSeparator();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel22 = new widget.Label();
        jLabel30 = new widget.Label();
        a2 = new widget.ComboBox();
        jSeparator9 = new javax.swing.JSeparator();
        jSeparator10 = new javax.swing.JSeparator();
        jLabel72 = new widget.Label();
        skala1 = new widget.TextBox();
        jLabel15 = new widget.Label();
        jLabel9 = new widget.Label();
        Pendidikan = new widget.TextBox();
        jLabel11 = new widget.Label();
        Diagnosa = new widget.TextBox();
        jLabel96 = new widget.Label();
        terapi_ke = new widget.ComboBox();
        a1 = new widget.ComboBox();
        jLabel23 = new widget.Label();
        jLabel32 = new widget.Label();
        b2 = new widget.ComboBox();
        jSeparator13 = new javax.swing.JSeparator();
        jSeparator14 = new javax.swing.JSeparator();
        jLabel16 = new widget.Label();
        b1 = new widget.ComboBox();
        jLabel34 = new widget.Label();
        b3 = new widget.ComboBox();
        jLabel24 = new widget.Label();
        jLabel36 = new widget.Label();
        c2 = new widget.ComboBox();
        jLabel17 = new widget.Label();
        c1 = new widget.ComboBox();
        jLabel38 = new widget.Label();
        c3 = new widget.ComboBox();
        jLabel25 = new widget.Label();
        jLabel40 = new widget.Label();
        c4 = new widget.ComboBox();
        jLabel42 = new widget.Label();
        c6 = new widget.ComboBox();
        c5 = new widget.ComboBox();
        jLabel44 = new widget.Label();
        c7 = new widget.ComboBox();
        jLabel46 = new widget.Label();
        c8 = new widget.ComboBox();
        jSeparator21 = new javax.swing.JSeparator();
        jSeparator22 = new javax.swing.JSeparator();
        jLabel48 = new widget.Label();
        c9 = new widget.ComboBox();
        jLabel49 = new widget.Label();
        jLabel98 = new widget.Label();
        d2 = new widget.ComboBox();
        jSeparator15 = new javax.swing.JSeparator();
        jSeparator16 = new javax.swing.JSeparator();
        jLabel18 = new widget.Label();
        d1 = new widget.ComboBox();
        jLabel100 = new widget.Label();
        jLabel102 = new widget.Label();
        e2 = new widget.ComboBox();
        jSeparator17 = new javax.swing.JSeparator();
        jSeparator18 = new javax.swing.JSeparator();
        jLabel20 = new widget.Label();
        e1 = new widget.ComboBox();
        jLabel26 = new widget.Label();
        jLabel27 = new widget.Label();
        jLabel28 = new widget.Label();
        jLabel29 = new widget.Label();
        jLabel31 = new widget.Label();
        jLabel33 = new widget.Label();
        jLabel12 = new widget.Label();
        Bagian = new widget.TextBox();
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
        MnPenilaianMedis.setText("Cetak Hasil Rehabilitasi Latihan Kerja");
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Hasil Rehabilitasi Latihan Kerja ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(750, 1000));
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
        label14.setBounds(10, 70, 60, 23);

        KdDokter.setEditable(false);
        KdDokter.setName("KdDokter"); // NOI18N
        KdDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdDokter);
        KdDokter.setBounds(80, 70, 90, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(170, 70, 180, 23);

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
        BtnDokter.setBounds(350, 70, 28, 23);

        jLabel8.setText("Ruang : ");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(580, 10, 60, 23);

        Bangsal.setEditable(false);
        Bangsal.setHighlighter(null);
        Bangsal.setName("Bangsal"); // NOI18N
        FormInput.add(Bangsal);
        Bangsal.setBounds(644, 10, 190, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 100, 750, 1);

        label11.setText("Tanggal Terapi : ");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(400, 70, 90, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "22-10-2025 08:10:49" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.setOpaque(false);
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(490, 70, 130, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 100, 750, 1);

        jLabel22.setText("1 = kurang / belum dapat nilai ");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(510, 450, 180, 23);

        jLabel30.setText("2. Di Luar Lingkungan");
        jLabel30.setName("jLabel30"); // NOI18N
        FormInput.add(jLabel30);
        jLabel30.setBounds(0, 200, 150, 23);

        a2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        a2.setName("a2"); // NOI18N
        a2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                a2ItemStateChanged(evt);
            }
        });
        a2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a2ActionPerformed(evt);
            }
        });
        FormInput.add(a2);
        a2.setBounds(370, 200, 80, 20);

        jSeparator9.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator9.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator9.setName("jSeparator9"); // NOI18N
        FormInput.add(jSeparator9);
        jSeparator9.setBounds(0, 240, 750, 1);

        jSeparator10.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator10.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator10.setName("jSeparator10"); // NOI18N
        FormInput.add(jSeparator10);
        jSeparator10.setBounds(0, 240, 750, 1);

        jLabel72.setText("JUMLAH   : ");
        jLabel72.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel72.setName("jLabel72"); // NOI18N
        FormInput.add(jLabel72);
        jLabel72.setBounds(100, 930, 250, 23);

        skala1.setEditable(false);
        skala1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        skala1.setText("0");
        skala1.setName("skala1"); // NOI18N
        skala1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                skala1ActionPerformed(evt);
            }
        });
        FormInput.add(skala1);
        skala1.setBounds(360, 930, 100, 24);

        jLabel15.setText("I. PENYESUAIAN DIRI");
        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(0, 140, 140, 23);

        jLabel9.setText("Pendidikan :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 40, 70, 23);

        Pendidikan.setEditable(false);
        Pendidikan.setHighlighter(null);
        Pendidikan.setName("Pendidikan"); // NOI18N
        Pendidikan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PendidikanActionPerformed(evt);
            }
        });
        FormInput.add(Pendidikan);
        Pendidikan.setBounds(80, 40, 100, 23);

        jLabel11.setText("Diagnosa :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(190, 40, 70, 23);

        Diagnosa.setEditable(false);
        Diagnosa.setHighlighter(null);
        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DiagnosaActionPerformed(evt);
            }
        });
        FormInput.add(Diagnosa);
        Diagnosa.setBounds(270, 40, 130, 23);

        jLabel96.setText("Terapi Kelompok Ke :");
        jLabel96.setName("jLabel96"); // NOI18N
        FormInput.add(jLabel96);
        jLabel96.setBounds(0, 110, 120, 23);

        terapi_ke.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-- Pilih --", "1", "2", "3", "4", "5", "6", "7", "8", "9" }));
        terapi_ke.setName("terapi_ke"); // NOI18N
        terapi_ke.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                terapi_keItemStateChanged(evt);
            }
        });
        terapi_ke.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                terapi_keActionPerformed(evt);
            }
        });
        FormInput.add(terapi_ke);
        terapi_ke.setBounds(130, 110, 80, 20);

        a1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        a1.setName("a1"); // NOI18N
        a1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                a1ItemStateChanged(evt);
            }
        });
        a1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a1ActionPerformed(evt);
            }
        });
        FormInput.add(a1);
        a1.setBounds(370, 170, 80, 20);

        jLabel23.setText("1. Terhadap Pekerjaan  ");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(0, 270, 160, 23);

        jLabel32.setText("2. Terhadap Diri Sendiri ");
        jLabel32.setName("jLabel32"); // NOI18N
        FormInput.add(jLabel32);
        jLabel32.setBounds(0, 300, 160, 23);

        b2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        b2.setName("b2"); // NOI18N
        b2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                b2ItemStateChanged(evt);
            }
        });
        b2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b2ActionPerformed(evt);
            }
        });
        FormInput.add(b2);
        b2.setBounds(370, 300, 80, 20);

        jSeparator13.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator13.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator13.setName("jSeparator13"); // NOI18N
        FormInput.add(jSeparator13);
        jSeparator13.setBounds(0, 370, 750, 1);

        jSeparator14.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator14.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator14.setName("jSeparator14"); // NOI18N
        FormInput.add(jSeparator14);
        jSeparator14.setBounds(0, 370, 750, 1);

        jLabel16.setText("II.");
        jLabel16.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 250, 30, 23);

        b1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        b1.setName("b1"); // NOI18N
        b1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                b1ItemStateChanged(evt);
            }
        });
        b1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b1ActionPerformed(evt);
            }
        });
        FormInput.add(b1);
        b1.setBounds(370, 270, 80, 20);

        jLabel34.setText("3. Terhadap Lingkungan");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(0, 330, 160, 23);

        b3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        b3.setName("b3"); // NOI18N
        b3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                b3ItemStateChanged(evt);
            }
        });
        b3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b3ActionPerformed(evt);
            }
        });
        FormInput.add(b3);
        b3.setBounds(370, 330, 80, 20);

        jLabel24.setText("1. Inisiatif  ");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(0, 410, 100, 23);

        jLabel36.setText("2. Kreativitas");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(0, 440, 110, 23);

        c2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c2.setName("c2"); // NOI18N
        c2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c2ItemStateChanged(evt);
            }
        });
        c2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c2ActionPerformed(evt);
            }
        });
        FormInput.add(c2);
        c2.setBounds(370, 440, 80, 20);

        jLabel17.setText("III. HAL IKHWAL PEKERJAAN");
        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(0, 380, 170, 23);

        c1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c1.setName("c1"); // NOI18N
        c1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c1ItemStateChanged(evt);
            }
        });
        c1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c1ActionPerformed(evt);
            }
        });
        FormInput.add(c1);
        c1.setBounds(370, 410, 80, 20);

        jLabel38.setText("3. Kerajinan  ");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(0, 470, 110, 23);

        c3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c3.setName("c3"); // NOI18N
        c3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c3ItemStateChanged(evt);
            }
        });
        c3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c3ActionPerformed(evt);
            }
        });
        FormInput.add(c3);
        c3.setBounds(370, 470, 80, 20);

        jLabel25.setText("4. Kedisiplinan  ");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(0, 500, 120, 23);

        jLabel40.setText("5. Ketrampilan  ");
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(0, 530, 120, 23);

        c4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c4.setName("c4"); // NOI18N
        c4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c4ItemStateChanged(evt);
            }
        });
        c4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c4ActionPerformed(evt);
            }
        });
        FormInput.add(c4);
        c4.setBounds(370, 500, 80, 20);

        jLabel42.setText("6. Kwalitas ");
        jLabel42.setName("jLabel42"); // NOI18N
        FormInput.add(jLabel42);
        jLabel42.setBounds(0, 560, 100, 23);

        c6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c6.setName("c6"); // NOI18N
        c6.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c6ItemStateChanged(evt);
            }
        });
        c6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c6ActionPerformed(evt);
            }
        });
        FormInput.add(c6);
        c6.setBounds(370, 560, 80, 20);

        c5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c5.setName("c5"); // NOI18N
        c5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c5ItemStateChanged(evt);
            }
        });
        c5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c5ActionPerformed(evt);
            }
        });
        FormInput.add(c5);
        c5.setBounds(370, 530, 80, 20);

        jLabel44.setText("7. Kwantitas  ");
        jLabel44.setName("jLabel44"); // NOI18N
        FormInput.add(jLabel44);
        jLabel44.setBounds(0, 590, 110, 23);

        c7.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c7.setName("c7"); // NOI18N
        c7.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c7ItemStateChanged(evt);
            }
        });
        c7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c7ActionPerformed(evt);
            }
        });
        FormInput.add(c7);
        c7.setBounds(370, 590, 80, 20);

        jLabel46.setText("8. Prestasi ");
        jLabel46.setName("jLabel46"); // NOI18N
        FormInput.add(jLabel46);
        jLabel46.setBounds(0, 620, 100, 23);

        c8.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c8.setName("c8"); // NOI18N
        c8.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c8ItemStateChanged(evt);
            }
        });
        c8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c8ActionPerformed(evt);
            }
        });
        FormInput.add(c8);
        c8.setBounds(370, 620, 80, 20);

        jSeparator21.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator21.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator21.setName("jSeparator21"); // NOI18N
        FormInput.add(jSeparator21);
        jSeparator21.setBounds(0, 690, 750, 1);

        jSeparator22.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator22.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator22.setName("jSeparator22"); // NOI18N
        FormInput.add(jSeparator22);
        jSeparator22.setBounds(0, 690, 750, 1);

        jLabel48.setText("9. Tanggung Jawab");
        jLabel48.setName("jLabel48"); // NOI18N
        FormInput.add(jLabel48);
        jLabel48.setBounds(0, 650, 140, 23);

        c9.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        c9.setName("c9"); // NOI18N
        c9.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                c9ItemStateChanged(evt);
            }
        });
        c9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c9ActionPerformed(evt);
            }
        });
        FormInput.add(c9);
        c9.setBounds(370, 650, 80, 20);

        jLabel49.setText("1. Terhadap Diri Sendiri ");
        jLabel49.setName("jLabel49"); // NOI18N
        FormInput.add(jLabel49);
        jLabel49.setBounds(0, 730, 160, 23);

        jLabel98.setText("2. Terhadap Lingkungan");
        jLabel98.setName("jLabel98"); // NOI18N
        FormInput.add(jLabel98);
        jLabel98.setBounds(0, 760, 160, 23);

        d2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        d2.setName("d2"); // NOI18N
        d2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                d2ItemStateChanged(evt);
            }
        });
        d2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d2ActionPerformed(evt);
            }
        });
        FormInput.add(d2);
        d2.setBounds(370, 760, 80, 20);

        jSeparator15.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator15.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator15.setName("jSeparator15"); // NOI18N
        FormInput.add(jSeparator15);
        jSeparator15.setBounds(0, 800, 750, 1);

        jSeparator16.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator16.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator16.setName("jSeparator16"); // NOI18N
        FormInput.add(jSeparator16);
        jSeparator16.setBounds(0, 800, 750, 1);

        jLabel18.setText("IV. KEBERSIHAN");
        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(0, 700, 100, 23);

        d1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        d1.setName("d1"); // NOI18N
        d1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                d1ItemStateChanged(evt);
            }
        });
        d1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d1ActionPerformed(evt);
            }
        });
        FormInput.add(d1);
        d1.setBounds(370, 730, 80, 20);

        jLabel100.setText("1. Aktivitas Rekreasi   ");
        jLabel100.setName("jLabel100"); // NOI18N
        FormInput.add(jLabel100);
        jLabel100.setBounds(0, 840, 150, 23);

        jLabel102.setText(" 2. Cara Mengisi Waktu Luang   ");
        jLabel102.setName("jLabel102"); // NOI18N
        FormInput.add(jLabel102);
        jLabel102.setBounds(0, 870, 190, 23);

        e2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        e2.setName("e2"); // NOI18N
        e2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                e2ItemStateChanged(evt);
            }
        });
        e2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                e2ActionPerformed(evt);
            }
        });
        FormInput.add(e2);
        e2.setBounds(370, 870, 80, 20);

        jSeparator17.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator17.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator17.setName("jSeparator17"); // NOI18N
        FormInput.add(jSeparator17);
        jSeparator17.setBounds(0, 910, 750, 1);

        jSeparator18.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator18.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator18.setName("jSeparator18"); // NOI18N
        FormInput.add(jSeparator18);
        jSeparator18.setBounds(0, 910, 750, 1);

        jLabel20.setText("V. PENGGUNAAN WAKTU LUANG");
        jLabel20.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(0, 810, 190, 23);

        e1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4" }));
        e1.setName("e1"); // NOI18N
        e1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                e1ItemStateChanged(evt);
            }
        });
        e1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                e1ActionPerformed(evt);
            }
        });
        FormInput.add(e1);
        e1.setBounds(370, 840, 80, 20);

        jLabel26.setText("1. Dalam Lingkungan tempat kerja");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(0, 170, 210, 23);

        jLabel27.setText("NB : Cara mengisi membubuhkan angka :");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(510, 410, 210, 23);

        jLabel28.setText("4 = baik  ");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(510, 510, 80, 23);

        jLabel29.setText("0 = tidak ada");
        jLabel29.setName("jLabel29"); // NOI18N
        FormInput.add(jLabel29);
        jLabel29.setBounds(510, 430, 100, 23);

        jLabel31.setText("2 = sedang");
        jLabel31.setName("jLabel31"); // NOI18N
        FormInput.add(jLabel31);
        jLabel31.setBounds(510, 470, 90, 23);

        jLabel33.setText("3 = cukup  ");
        jLabel33.setName("jLabel33"); // NOI18N
        FormInput.add(jLabel33);
        jLabel33.setBounds(510, 490, 90, 23);

        jLabel12.setText("Bagian :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(420, 40, 60, 23);

        Bagian.setEditable(false);
        Bagian.setHighlighter(null);
        Bagian.setName("Bagian"); // NOI18N
        FormInput.add(Bagian);
        Bagian.setBounds(490, 40, 190, 23);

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

        jLabel19.setText("Tgl.Terapi :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "22-10-2025" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "22-10-2025" }));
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
            Valid.textKosong(BtnDokter,"Dokter");
        }else if(terapi_ke.getSelectedIndex()==0){
            Valid.textKosong(terapi_ke,"Terapi Kelompok ke - ");
        }else{
            if(Sequel.menyimpantf("rehabsos_hasil_latker","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat, Tanggal & Jam",27,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem().toString().substring(0,10)),TglAsuhan.getSelectedItem().toString().substring(11,19),
                terapi_ke.getSelectedItem().toString(),
                Bangsal.getText(),
                Diagnosa.getText(),
                a1.getSelectedItem().toString(),
                a2.getSelectedItem().toString(),
                b1.getSelectedItem().toString(),
                b2.getSelectedItem().toString(),
                b3.getSelectedItem().toString(),
                c1.getSelectedItem().toString(),
                c2.getSelectedItem().toString(),
                c3.getSelectedItem().toString(),
                c4.getSelectedItem().toString(),
                c5.getSelectedItem().toString(),
                c6.getSelectedItem().toString(),
                c7.getSelectedItem().toString(),
                c8.getSelectedItem().toString(),
                c9.getSelectedItem().toString(),
                d1.getSelectedItem().toString(),
                d2.getSelectedItem().toString(),
                e1.getSelectedItem().toString(),
                e2.getSelectedItem().toString(),
                skala1.getText(),
                KdDokter.getText(),
                posisi})==true){
                    JOptionPane.showMessageDialog(null,"Data Berhasil Tersimpan.....");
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
//        emptTeks();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
//            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString())){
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
                    if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString())){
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
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,form3.tanggal,"+
                        "form3.kd_dokter,form3.riwayat1,form3.skor_riwayat1,form3.riwayat2,form3.skor_riwayat2,form3.saudara,form3.skor_saudara,form3.ayah,form3.skor_ayah,"+
                        "form3.pasangan,form3.skor_pasangan,form3.om,form3.skor_om,form3.teman,form3.skor_teman,form3.lain,form3.lainnya,form3.skor_lainnya,"+
                        "form3.ibu_a,form3.ibu_b,form3.ayah_a,form3.ayah_b,form3.adik_a,form3.adik_b,form3.pasangan_a,form3.pasangan_b,form3.anak_a,form3.anak_b,"+
                        "form3.keluarga_a,form3.keluarga_b,form3.akrab_a,form3.akrab_b,form3.tetangga_a,form3.tetangga_b,form3.kerja_a,form3.kerja_b,form3.tskor_a,form3.tskor_b,form3.skala_riwayat,"+
                        "form3.status_1a,form3.status_1b,form3.status_2a,form3.status_2b,form3.status_3a,form3.status_3b,form3.status_4a,form3.status_4b,form3.status_5a,form3.status_5b,form3.status_6a,form3.status_6b,"+
                        "form3.status_7a,form3.status_7b,form3.status_8a,form3.status_8b,form3.tstatus_a,form3.tstatus_b,form3.skala_status, "+
                        "dokter.nm_dokter "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join form3 on reg_periksa.no_rawat=form3.no_rawat "+
                        "inner join dokter on form3.kd_dokter=dokter.kd_dokter where "+
                        "form3.tanggal between ? and ? order by form3.tanggal");
                }else{
                    ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,form3.tanggal,"+
                        "form3.kd_dokter,form3.riwayat1,form3.skor_riwayat1,form3.riwayat2,form3.skor_riwayat2,form3.saudara,form3.skor_saudara,form3.ayah,form3.skor_ayah,"+
                        "form3.pasangan,form3.skor_pasangan,form3.om,form3.skor_om,form3.teman,form3.skor_teman,form3.lain,form3.lainnya,form3.skor_lainnya,"+
                        "form3.ibu_a,form3.ibu_b,form3.ayah_a,form3.ayah_b,form3.adik_a,form3.adik_b,form3.pasangan_a,form3.pasangan_b,form3.anak_a,form3.anak_b,"+
                        "form3.keluarga_a,form3.keluarga_b,form3.akrab_a,form3.akrab_b,form3.tetangga_a,form3.tetangga_b,form3.kerja_a,form3.kerja_b,form3.tskor_a,form3.tskor_b,form3.skala_riwayat,"+
                        "form3.status_1a,form3.status_1b,form3.status_2a,form3.status_2b,form3.status_3a,form3.status_3b,form3.status_4a,form3.status_4b,form3.status_5a,form3.status_5b,form3.status_6a,form3.status_6b,"+
                        "form3.status_7a,form3.status_7b,form3.status_8a,form3.status_8b,form3.tstatus_a,form3.tstatus_b,form3.skala_status, "+
                        "dokter.nm_dokter "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join form3 on reg_periksa.no_rawat=form3.no_rawat "+
                        "inner join dokter on form3.kd_dokter=dokter.kd_dokter where "+
                        "form3.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "form3.kd_dokter like ? or dokter.nm_dokter like ?) order by form3.tanggal");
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
                                
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat 1</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Skor Riwayat 1</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat 2</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Skor Riwayat 2</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Saudara</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Skor Saudara</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Ayah</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Skor Ayah</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Pasangan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Skor Pasangan</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Om/Tante</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Skor Om/Tante</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Teman</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Skor Teman</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Lainnya</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Lainnya</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Skor Lainnya</b></td>"+
                                
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Ibu 30hari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Ibu Sepanjang hidup</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Ayah 30hari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Ayah Sepanjang hidup</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Adik 30hari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Adik Sepanjang hidup</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Pasangan 30hari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Pasangan Sepanjang hidup</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Anak 30hari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Anak Sepanjang hidup</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Keluarga 30hari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Keluarga Sepanjang hidup</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Teman Akrab 30hari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Teman Akrab Sepanjang hidup</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Riwayat Lainnya</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Tetangga 30hari</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAF8' align='center'><b>Tetangga Sepanjang hari</b></td>"+
                                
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
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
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
//            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
//            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString())); 
//            
//            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id inner join rehabsos_hasil_latker on rehabsos_hasil_latker.petugas = pegawai.nik where rehabsos_hasil_latker.terapi_ke = '1' and rehabsos_hasil_latker.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString())); 
////            param.put("a1_1",Sequel.cariIsi("SELECT rhk.a1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
//                for (int i = 2; i <= 10; i++) {
//                    param.put("a1_" + i, Sequel.cariIsi("SELECT rhk.a1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
//                }
            
            try {
                ps=koneksi.prepareStatement("select rehabsos_hasil_latker.petugas,petugas.nama,rehabsos_hasil_latker.tgl_terapi from rehabsos_hasil_latker inner join petugas on rehabsos_hasil_latker.petugas=petugas.nip where rehabsos_hasil_latker.no_rawat=?");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    i=1;
                    while(rs.next()){
                       if(i==1){
                           finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",rs.getString("petugas"));
                           param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama")+"\nID "+(finger.equals("")?rs.getString("petugas"):finger)+"\n"+Valid.SetTgl3(rs.getString("tgl_terapi")));
                           param.put("namapetugas",rs.getString("nama")); 
                       }
                       if(i==2){
                           finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",rs.getString("petugas"));
                           param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama")+"\nID "+(finger.equals("")?rs.getString("petugas"):finger)+"\n"+Valid.SetTgl3(rs.getString("tgl_terapi")));
                           param.put("namapetugas2",rs.getString("nama")); 
                       }
                       if(i==3){
                           finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",rs.getString("petugas"));
                           param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama")+"\nID "+(finger.equals("")?rs.getString("petugas"):finger)+"\n"+Valid.SetTgl3(rs.getString("tgl_terapi")));
                           param.put("namapetugas3",rs.getString("nama")); 
                       }
                       if(i==4){
                           finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",rs.getString("petugas"));
                           param.put("finger4","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama")+"\nID "+(finger.equals("")?rs.getString("petugas"):finger)+"\n"+Valid.SetTgl3(rs.getString("tgl_terapi")));
                           param.put("namapetugas4",rs.getString("nama")); 
                       }
                       if(i==5){
                           finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",rs.getString("petugas"));
                           param.put("finger5","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama")+"\nID "+(finger.equals("")?rs.getString("petugas"):finger)+"\n"+Valid.SetTgl3(rs.getString("tgl_terapi")));
                           param.put("namapetugas5",rs.getString("nama")); 
                       }
                       if(i==6){
                           finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",rs.getString("petugas"));
                           param.put("finger6","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama")+"\nID "+(finger.equals("")?rs.getString("petugas"):finger)+"\n"+Valid.SetTgl3(rs.getString("tgl_terapi")));
                           param.put("namapetugas6",rs.getString("nama")); 
                       }
                       i++;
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
            
            param.put("a1_1",Sequel.cariIsi("SELECT rhk.a1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("a1_" + i, Sequel.cariIsi("SELECT rhk.a1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("a2_1",Sequel.cariIsi("SELECT rhk.a2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("a2_" + i, Sequel.cariIsi("SELECT rhk.a2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("b1_1",Sequel.cariIsi("SELECT rhk.b1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("b1_" + i, Sequel.cariIsi("SELECT rhk.b1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("b2_1",Sequel.cariIsi("SELECT rhk.b2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("b2_" + i, Sequel.cariIsi("SELECT rhk.b2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("b3_1",Sequel.cariIsi("SELECT rhk.b3 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("b3_" + i, Sequel.cariIsi("SELECT rhk.b3 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c1_1",Sequel.cariIsi("SELECT rhk.c1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c1_" + i, Sequel.cariIsi("SELECT rhk.c1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c2_1",Sequel.cariIsi("SELECT rhk.c2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c2_" + i, Sequel.cariIsi("SELECT rhk.c2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c3_1",Sequel.cariIsi("SELECT rhk.c3 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c3_" + i, Sequel.cariIsi("SELECT rhk.c3 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c4_1",Sequel.cariIsi("SELECT rhk.c4 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c4_" + i, Sequel.cariIsi("SELECT rhk.c4 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c5_1",Sequel.cariIsi("SELECT rhk.c5 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c5_" + i, Sequel.cariIsi("SELECT rhk.c5 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c6_1",Sequel.cariIsi("SELECT rhk.c6 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c6_" + i, Sequel.cariIsi("SELECT rhk.c6 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c7_1",Sequel.cariIsi("SELECT rhk.c7 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c7_" + i, Sequel.cariIsi("SELECT rhk.c7 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c8_1",Sequel.cariIsi("SELECT rhk.c8 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c8_" + i, Sequel.cariIsi("SELECT rhk.c8 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("c9_1",Sequel.cariIsi("SELECT rhk.c9 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("c9_" + i, Sequel.cariIsi("SELECT rhk.c9 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("d1_1",Sequel.cariIsi("SELECT rhk.d1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("d1_" + i, Sequel.cariIsi("SELECT rhk.d1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("d2_1",Sequel.cariIsi("SELECT rhk.d2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("d2_" + i, Sequel.cariIsi("SELECT rhk.d2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("e1_1",Sequel.cariIsi("SELECT rhk.e1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("e1_" + i, Sequel.cariIsi("SELECT rhk.e1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            param.put("e2_1",Sequel.cariIsi("SELECT rhk.e2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("e2_" + i, Sequel.cariIsi("SELECT rhk.e2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
                
            param.put("total_1",Sequel.cariIsi("SELECT rhk.skor_total FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("total_" + i, Sequel.cariIsi("SELECT rhk.skor_total FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
                
            param.put("petugas_1",Sequel.cariIsi("SELECT petugas.nama FROM rehabsos_hasil_latker rhk INNER JOIN petugas ON petugas.nip = rhk.petugas WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("petugas_" + i, Sequel.cariIsi("SELECT petugas.nama FROM rehabsos_hasil_latker rhk INNER JOIN petugas ON petugas.nip = rhk.petugas WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
                
            param.put("tglterapi_1",Sequel.cariIsi("SELECT rhk.tgl_terapi FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("tglterapi_" + i, Sequel.cariIsi("SELECT rhk.tgl_terapi FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
                
            param.put("jam_1",Sequel.cariIsi("SELECT rhk.jam_terapi FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                for (int i = 2; i <= 10; i++) {
                    param.put("jam_" + i, Sequel.cariIsi("SELECT rhk.jam_terapi FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                }
            
            Valid.MyReportqry("rptCetakHasilRehabLatker.jasper","report","::[ Laporan Rehabilitasi Latker ]::",
                "SELECT rbh.no_rawat,   " +
"		rp.no_rkm_medis,   " +
"		p.nm_pasien,   " +
"		if(p.jk='L','Laki-Laki','Perempuan') as jk, " +
"		p.tgl_lahir,     " +
"		rbh.terapi_ke,   " +
"		rbh.tgl_terapi,   " +
"		rbh.jam_terapi,   " +
"		rbh.bangsal,   " +
"		rbh.diagnosa, " +
"		rehabsos_permintaan.bagian, " +
"               p.pnd, " +
"		rp.tgl_registrasi " +
"		FROM rehabsos_hasil_latker rbh   " +
"               INNER JOIN reg_periksa rp ON rp.no_rawat = rbh.no_rawat   " +
"               INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis  " +
"               INNER JOIN rehabsos_permintaan ON rehabsos_permintaan.no_rawat = rbh.no_rawat where "+
                "rbh.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                "and rbh.tgl_terapi='"+tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()+"' LIMIT 1",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void a2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_a2ActionPerformed

    private void skala1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_skala1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_skala1ActionPerformed

    private void a2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_a2ItemStateChanged
        // TODO add your handling code here:
//        if(a2.getSelectedIndex()==1){
//            skor1.setText("1");
//            skor2.setText("0");
//        }else if(a2.getSelectedIndex()==2){
//            skor1.setText("2");
//            skor2.setText("0");
//        }else if(a2.getSelectedIndex()==3){
//            skor1.setText("3");
//            skor2.setText("0");
//        }else if(a2.getSelectedIndex()==4){
//            skor1.setText("4");
//            skor2.setText("0");
//        }else if(a2.getSelectedIndex()==5){
//            skor1.setText("5");
//            skor2.setText("0");
//        }else if(a2.getSelectedIndex()==6){
//            skor1.setText("6");
//            skor2.setText("0");
//        }else if(a2.getSelectedIndex()==7){
//            skor1.setText("7");
//            skor2.setText("0");
//        }else if(a2.getSelectedIndex()==8){
//            skor1.setText("8");
//            skor2.setText("0");
//        }else if(a2.getSelectedIndex()==9){
//            skor1.setText("9");
//            skor2.setText("0");
//        }
        isTotalSkor();
    }//GEN-LAST:event_a2ItemStateChanged

    private void PendidikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PendidikanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PendidikanActionPerformed

    private void DiagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DiagnosaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DiagnosaActionPerformed

    private void terapi_keItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_terapi_keItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_terapi_keItemStateChanged

    private void terapi_keActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_terapi_keActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_terapi_keActionPerformed

    private void a1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_a1ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_a1ItemStateChanged

    private void a1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a1ActionPerformed
//        isTotalSkor();
    }//GEN-LAST:event_a1ActionPerformed

    private void b2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_b2ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_b2ItemStateChanged

    private void b2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_b2ActionPerformed

    private void b1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_b1ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_b1ItemStateChanged

    private void b1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_b1ActionPerformed

    private void b3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_b3ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_b3ItemStateChanged

    private void b3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_b3ActionPerformed

    private void c2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c2ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c2ItemStateChanged

    private void c2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c2ActionPerformed

    private void c1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c1ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c1ItemStateChanged

    private void c1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c1ActionPerformed

    private void c3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c3ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c3ItemStateChanged

    private void c3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c3ActionPerformed

    private void c4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c4ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c4ItemStateChanged

    private void c4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c4ActionPerformed

    private void c6ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c6ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c6ItemStateChanged

    private void c6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c6ActionPerformed

    private void c5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c5ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c5ItemStateChanged

    private void c5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c5ActionPerformed

    private void c7ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c7ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c7ItemStateChanged

    private void c7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c7ActionPerformed

    private void c8ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c8ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c8ItemStateChanged

    private void c8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c8ActionPerformed

    private void c9ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_c9ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_c9ItemStateChanged

    private void c9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_c9ActionPerformed

    private void d2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_d2ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_d2ItemStateChanged

    private void d2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_d2ActionPerformed

    private void d1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_d1ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_d1ItemStateChanged

    private void d1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_d1ActionPerformed

    private void e2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_e2ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_e2ItemStateChanged

    private void e2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_e2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_e2ActionPerformed

    private void e1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_e1ItemStateChanged
        isTotalSkor();
    }//GEN-LAST:event_e1ItemStateChanged

    private void e1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_e1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_e1ActionPerformed

//    private void isTotalSkorRiwayat4a(){
//        try {
//            skor10.setText((Integer.parseInt(skorIbua.getText())+Integer.parseInt(skorAyaha.getText())+Integer.parseInt(skorAdika.getText())+Integer.parseInt(skorPasangana.getText())+Integer.parseInt(skorAnaka.getText())+Integer.parseInt(skorKeluargaa.getText())+Integer.parseInt(skorTemana.getText())+Integer.parseInt(skorTetanggaa.getText())+Integer.parseInt(skorKerjaa.getText()))+"");
//        } catch (Exception e) {
//            skor10.setText("0");
//        }
//    }
//    
//    private void isTotalSkorRiwayat4b(){
//        try {
//            skor9.setText((Integer.parseInt(skorIbub.getText())+Integer.parseInt(skorAyahb.getText())+Integer.parseInt(skorAdikb.getText())+Integer.parseInt(skorPasanganb.getText())+Integer.parseInt(skorAnakb.getText())+Integer.parseInt(skorKeluargab.getText())+Integer.parseInt(skorTemanb.getText())+Integer.parseInt(skorTetanggab.getText())+Integer.parseInt(skorKerjab.getText()))+"");
//        } catch (Exception e) {
//            skor9.setText("0");
//        }
//    }
    
    private void isTotalSkor(){
        try {
            skala1.setText((Integer.parseInt(a1.getSelectedItem().toString())+Integer.parseInt(a2.getSelectedItem().toString())+
                    Integer.parseInt(b1.getSelectedItem().toString())+Integer.parseInt(b2.getSelectedItem().toString())+Integer.parseInt(b3.getSelectedItem().toString())+
                    Integer.parseInt(c1.getSelectedItem().toString())+Integer.parseInt(c2.getSelectedItem().toString())+Integer.parseInt(c3.getSelectedItem().toString())+Integer.parseInt(c4.getSelectedItem().toString())+Integer.parseInt(c5.getSelectedItem().toString())+Integer.parseInt(c6.getSelectedItem().toString())+Integer.parseInt(c7.getSelectedItem().toString())+Integer.parseInt(c8.getSelectedItem().toString())+Integer.parseInt(c9.getSelectedItem().toString())+
                    Integer.parseInt(d1.getSelectedItem().toString())+Integer.parseInt(d2.getSelectedItem().toString())+
                    Integer.parseInt(e1.getSelectedItem().toString())+Integer.parseInt(e2.getSelectedItem().toString()))+"");
        } catch (Exception e) {
            skala1.setText("0");
        }
    }
    
//    private void isTotalSkorStatusa(){
//        try {
//            skor12.setText((Integer.parseInt(skorStts1a.getText())+Integer.parseInt(skorStts2a.getText())+Integer.parseInt(skorStts3a.getText())+Integer.parseInt(skorStts4a.getText())+Integer.parseInt(skorStts5a.getText())+Integer.parseInt(skorStts6a.getText())+Integer.parseInt(skorStts7a.getText())+Integer.parseInt(skorStts8a.getText()))+"");
//        } catch (Exception e) {
//            skor12.setText("0");
//        }
//    }
//    
//    private void isTotalSkorStatusb(){
//        try {
//            skor13.setText((Integer.parseInt(skorStts1b.getText())+Integer.parseInt(skorStts2b.getText())+Integer.parseInt(skorStts3b.getText())+Integer.parseInt(skorStts4b.getText())+Integer.parseInt(skorStts5b.getText())+Integer.parseInt(skorStts6b.getText())+Integer.parseInt(skorStts7b.getText())+Integer.parseInt(skorStts8b.getText()))+"");
//        } catch (Exception e) {
//            skor13.setText("0");
//        }
//    }
//    
//    private void isTotalSkorStatus(){
//        try {
//            skor14.setText((Integer.parseInt(skorStts1a.getText())+Integer.parseInt(skorStts2a.getText())+Integer.parseInt(skorStts3a.getText())+Integer.parseInt(skorStts4a.getText())+Integer.parseInt(skorStts5a.getText())+Integer.parseInt(skorStts6a.getText())+Integer.parseInt(skorStts7a.getText())+Integer.parseInt(skorStts8a.getText())+Integer.parseInt(skorStts1b.getText())+Integer.parseInt(skorStts2b.getText())+Integer.parseInt(skorStts3b.getText())+Integer.parseInt(skorStts4b.getText())+Integer.parseInt(skorStts5b.getText())+Integer.parseInt(skorStts6b.getText())+Integer.parseInt(skorStts7b.getText())+Integer.parseInt(skorStts8b.getText()))+"");
//        } catch (Exception e) {
//            skor14.setText("0");
//        }
//    }
    
    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMHasilRehabLatihanKerja dialog = new RMHasilRehabLatihanKerja(new javax.swing.JFrame(), true);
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
    private widget.TextBox Bagian;
    private widget.TextBox Bangsal;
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
    private widget.TextBox Diagnosa;
    private widget.PanelBiasa FormInput;
    private widget.TextBox KdDokter;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private widget.TextBox NmDokter;
    private widget.TextBox Pendidikan;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal TglAsuhan;
    private widget.ComboBox a1;
    private widget.ComboBox a2;
    private widget.ComboBox b1;
    private widget.ComboBox b2;
    private widget.ComboBox b3;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.ButtonGroup buttonGroup5;
    private javax.swing.ButtonGroup buttonGroup6;
    private javax.swing.ButtonGroup buttonGroup7;
    private widget.ComboBox c1;
    private widget.ComboBox c2;
    private widget.ComboBox c3;
    private widget.ComboBox c4;
    private widget.ComboBox c5;
    private widget.ComboBox c6;
    private widget.ComboBox c7;
    private widget.ComboBox c8;
    private widget.ComboBox c9;
    private widget.ComboBox d1;
    private widget.ComboBox d2;
    private widget.ComboBox e1;
    private widget.ComboBox e2;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel10;
    private widget.Label jLabel100;
    private widget.Label jLabel102;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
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
    private widget.Label jLabel30;
    private widget.Label jLabel31;
    private widget.Label jLabel32;
    private widget.Label jLabel33;
    private widget.Label jLabel34;
    private widget.Label jLabel36;
    private widget.Label jLabel38;
    private widget.Label jLabel40;
    private widget.Label jLabel42;
    private widget.Label jLabel44;
    private widget.Label jLabel46;
    private widget.Label jLabel48;
    private widget.Label jLabel49;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel72;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private widget.Label jLabel96;
    private widget.Label jLabel98;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator13;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator15;
    private javax.swing.JSeparator jSeparator16;
    private javax.swing.JSeparator jSeparator17;
    private javax.swing.JSeparator jSeparator18;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator21;
    private javax.swing.JSeparator jSeparator22;
    private javax.swing.JSeparator jSeparator9;
    private widget.Label label11;
    private widget.Label label14;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.TextBox skala1;
    private widget.Table tbObat;
    private widget.ComboBox terapi_ke;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "SELECT rbh.no_rawat, " +
"						  rp.no_rkm_medis, " +
"						  p.nm_pasien, " +
"						  rbh.terapi_ke, " +
"						  rbh.tgl_terapi, " +
"						  rbh.jam_terapi, " +
"						  rbh.bangsal, " +
"						  rbh.diagnosa, " +
"						  rbh.a1, " +
"						  rbh.a2, " +
"						  rbh.b1, " +
"						  rbh.b2, " +
"						  rbh.b3, " +
"						  rbh.c1, " +
"						  rbh.c2, " +
"						  rbh.c3,  " +
"						  rbh.c4, " +
"						  rbh.c5, " +
"						  rbh.c6, " +
"						  rbh.c7, " +
"						  rbh.c8, " +
"						  rbh.c9, " +
"						  rbh.d1, " +
"						  rbh.d2, " +
"						  rbh.e1, " +
"						  rbh.e2, " +
"						  rbh.skor_total, " +
"						  rbh.petugas, " +
"						  petugas.nama, " +
"						  rehabsos_permintaan.bagian " +
"						  FROM rehabsos_hasil_latker rbh " +
"                    INNER JOIN reg_periksa rp ON rp.no_rawat = rbh.no_rawat " +
"                    INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
"                    INNER JOIN petugas ON petugas.nip = rbh.petugas " +
                    "INNER JOIN rehabsos_permintaan ON rehabsos_permintaan.no_rawat = rbh.no_rawat where "+
                        "rbh.tgl_terapi between ? and ? GROUP BY rbh.terapi_ke order by rbh.terapi_ke");
            }else{
                ps=koneksi.prepareStatement(
                        "SELECT rbh.no_rawat, " +
"						  rp.no_rkm_medis, " +
"						  p.nm_pasien, " +
"						  rbh.terapi_ke, " +
"						  rbh.tgl_terapi, " +
"						  rbh.jam_terapi, " +
"						  rbh.bangsal, " +
"						  rbh.diagnosa, " +
"						  rbh.a1, " +
"						  rbh.a2, " +
"						  rbh.b1, " +
"						  rbh.b2, " +
"						  rbh.b3, " +
"						  rbh.c1, " +
"						  rbh.c2, " +
"						  rbh.c3,  " +
"						  rbh.c4, " +
"						  rbh.c5, " +
"						  rbh.c6, " +
"						  rbh.c7, " +
"						  rbh.c8, " +
"						  rbh.c9, " +
"						  rbh.d1, " +
"						  rbh.d2, " +
"						  rbh.e1, " +
"						  rbh.e2, " +
"						  rbh.skor_total, " +
"						  rbh.petugas, " +
"						  petugas.nama, " +
"						  rehabsos_permintaan.bagian " +
"						  FROM rehabsos_hasil_latker rbh " +
"                    INNER JOIN reg_periksa rp ON rp.no_rawat = rbh.no_rawat " +
"                    INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
"                    INNER JOIN petugas ON petugas.nip = rbh.petugas "+
                    "INNER JOIN rehabsos_permintaan ON rehabsos_permintaan.no_rawat = rbh.no_rawat where "+
                        "rbh.tgl_terapi between ? and ? and (rp.no_rawat like ? or p.no_rkm_medis like ? or p.nm_pasien like ? or "+
                        "rbh.petugas like ? or petugas.nama like ?) GROUP BY rbh.terapi_ke order by rbh.terapi_ke");
            }
                
            try {
                if(TCari.getText().trim().equals("")){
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
                }   
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("terapi_ke"),rs.getString("tgl_terapi"),rs.getString("jam_terapi"),rs.getString("bangsal"),rs.getString("diagnosa"),
                        rs.getString("a1"),rs.getString("a2"),
                        rs.getString("b1"),rs.getString("b2"),rs.getString("b3"),
                        rs.getString("c1"),rs.getString("c2"),rs.getString("c3"),rs.getString("c4"),rs.getString("c5"),rs.getString("c6"),rs.getString("c7"),rs.getString("c8"),rs.getString("c9"),
                        rs.getString("d1"),rs.getString("d2"),
                        rs.getString("e1"),rs.getString("e2"),
                        rs.getString("skor_total"),rs.getString("petugas"),rs.getString("nama"),rs.getString("bagian")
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
        TglAsuhan.setDate(new Date());

        TabRawat.setSelectedIndex(0);

        KdDokter.setText("");
        NmDokter.setText("");
        
        terapi_ke.setSelectedIndex(0);
        a1.setSelectedIndex(0);
        a2.setSelectedIndex(0);
        b1.setSelectedIndex(0);
        b2.setSelectedIndex(0);
        b3.setSelectedIndex(0);
        c1.setSelectedIndex(0);
        c2.setSelectedIndex(0);
        c3.setSelectedIndex(0);
        c4.setSelectedIndex(0);
        c5.setSelectedIndex(0);
        c6.setSelectedIndex(0);
        c7.setSelectedIndex(0);
        c8.setSelectedIndex(0);
        c9.setSelectedIndex(0);
        d1.setSelectedIndex(0);
        d2.setSelectedIndex(0);
        e1.setSelectedIndex(0);
        e2.setSelectedIndex(0);
        
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            terapi_ke.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()); 
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()+" "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Bangsal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            a1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            a2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            b1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            b2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            b3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            c1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            c2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            c3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            c4.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            c5.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            c6.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            c7.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            c8.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            c9.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            d1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            d2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            e1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            e2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            skala1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            Bagian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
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
//                    Jk.setText(rs.getString("jk"));
                    Bangsal.setText(rs.getString("tgl_lahir"));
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
 
    public void setNoRm(String norwt,String norm,String nm_pasien,Date tgl2,String bagian,String posisi) {
        TNoRw.setText(norwt);
        TNoRM.setText(norm);
        TPasien.setText(nm_pasien);
        Bagian.setText(bagian);
        this.posisi=posisi;
        if (posisi.equals("Ralan")){
            Bangsal.setText(Sequel.cariIsi("SELECT poliklinik.nm_poli FROM reg_periksa INNER JOIN poliklinik ON poliklinik.kd_poli = reg_periksa.kd_poli WHERE reg_periksa.no_rawat = ?",norwt));
        } else {
            Bangsal.setText(Sequel.cariIsi("SELECT bangsal.nm_bangsal FROM kamar_inap INNER JOIN kamar ON kamar.kd_kamar = kamar_inap.kd_kamar INNER JOIN bangsal ON bangsal.kd_bangsal = kamar.kd_bangsal WHERE kamar_inap.no_rawat = ? AND kamar_inap.stts_pulang = '-'",norwt));
        }
        
//        String bangsal = Sequel.cariIsi(
//            "SELECT bangsal.nm_bangsal " +
//            "FROM kamar_inap " +
//            "INNER JOIN kamar ON kamar.kd_kamar = kamar_inap.kd_kamar " +
//            "INNER JOIN bangsal ON bangsal.kd_bangsal = kamar.kd_bangsal " +
//            "WHERE kamar_inap.no_rawat = ? " +
//            "AND kamar_inap.stts_pulang = '-'",
//            norwt
//        );
//
//        // JIKA TIDAK ADA RAWAT INAP → CEK RAWAT JALAN
//        if (bangsal == null || bangsal.isEmpty()) {
//            bangsal = Sequel.cariIsi(
//                "SELECT poliklinik.nm_poli " +
//                "FROM reg_periksa " +
//                "INNER JOIN poliklinik ON poliklinik.kd_poli = reg_periksa.kd_poli " +
//                "WHERE reg_periksa.no_rawat = ?",
//                norwt
//            );
//        }
//
//        Bangsal.setText(bangsal);

        Pendidikan.setText(Sequel.cariIsi("SELECT pasien.pnd FROM pasien WHERE pasien.no_rkm_medis = ?",norm));
        String diag = Sequel.cariIsi("SELECT kamar_inap.diagnosa_awal FROM kamar_inap WHERE kamar_inap.no_rawat = ? AND kamar_inap.stts_pulang = '-'",norwt);
        if (diag.isEmpty()){
            Diagnosa.setText("-");
        } else {
            Diagnosa.setText(diag);
        }
        TCari.setText(norwt);
        DTPCari2.setDate(tgl2);    
//        isRawat(); 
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
                JOptionPane.showMessageDialog(null,"User login bukan Dokter...!!");
            }
        }            
    }
    
    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from rehabsos_hasil_latker where no_rawat=? and tgl_terapi=? and terapi_ke=?",3,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),4).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()
        })==true){
            JOptionPane.showMessageDialog(null,"Data Berhasil di Hapus....");
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {
        if(Sequel.mengedittf("rehabsos_hasil_latker","no_rawat=? and tgl_terapi=? and terapi_ke=?","terapi_ke=?,petugas=?,a1=?,a2=?,b1=?,b2=?,b3=?,c1=?,c2=?,c3=?,c4=?,c5=?,c6=?,c7=?,c8=?,c9=?,d1=?,d2=?,e1=?,e2=?,skor_total=?",24,new String[]{
                terapi_ke.getSelectedItem().toString(),
                KdDokter.getText(),
                a1.getSelectedItem().toString(),
                a2.getSelectedItem().toString(),
                b1.getSelectedItem().toString(),
                b2.getSelectedItem().toString(),
                b3.getSelectedItem().toString(),
                c1.getSelectedItem().toString(),
                c2.getSelectedItem().toString(),
                c3.getSelectedItem().toString(),
                c4.getSelectedItem().toString(),
                c5.getSelectedItem().toString(),
                c6.getSelectedItem().toString(),
                c7.getSelectedItem().toString(),
                c8.getSelectedItem().toString(),
                c9.getSelectedItem().toString(),
                d1.getSelectedItem().toString(),
                d2.getSelectedItem().toString(),
                e1.getSelectedItem().toString(),
                e2.getSelectedItem().toString(),
                skala1.getText(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),
                tbObat.getValueAt(tbObat.getSelectedRow(),4).toString(),
                tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()
            })==true){
               JOptionPane.showMessageDialog(null,"Data Berhasil Diubah.....");
               tampil();
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }
}
