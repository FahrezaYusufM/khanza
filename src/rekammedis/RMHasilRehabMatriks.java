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
import java.awt.event.ItemEvent;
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
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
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
public final class RMHasilRehabMatriks extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0, skor_a1_ya=0, skor_a2_ya=0, skor_a3_ya=0, skor_a4_ya=0, skor_a5_ya=0, skor_a6_ya=0, skor_a7_ya=0, 
            skor_b1_ya=0, skor_b2_ya=0, skor_c1_ya=0, skor_c2_ya=0,
            skor_a1_tidak=0, skor_a2_tidak=0, skor_a3_tidak=0, skor_a4_tidak=0, skor_a5_tidak=0, skor_a6_tidak=0, skor_a7_tidak=0,
            skor_b1_tidak=0, skor_b2_tidak=0, skor_c1_tidak=0, skor_c2_tidak=0;
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private StringBuilder htmlContent;
    private String finger="";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMHasilRehabMatriks(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        BtnPrint.setVisible(false);
        
        tabMode=new DefaultTableModel(null,new Object[]{
           "No.Rawat","No.RM","Nama Pasien","Tanggal Terapi","Jam Terapi","Bangsal","Diagnosa",
            "A1","Ket. A1","A2","Ket.A2","A3","Ket. A3","A4","Ket. A4","A5","Ket.A5","A6","Ket. A6","A7","Ket. A7",
            "B1","Ket. B1","B2","Ket. B2",
            "C1","Ket. C1","C2","Ket. C2",
            "Jumlah Ya","Jumlah Tidak",
            "Kode Petugas","Nama Petugas"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 33; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(80);
            }else if(i==5){
                column.setPreferredWidth(150);
            }else if(i==6){
                column.setPreferredWidth(115);
            }else if(i==7){
                column.setPreferredWidth(50);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(50);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(50);
            }else if(i==12){
                column.setPreferredWidth(150);
            }else if(i==13){
                column.setPreferredWidth(50);
            }else if(i==14){
                column.setPreferredWidth(150);
            }else if(i==15){
                column.setPreferredWidth(50);
            }else if(i==16){
                column.setPreferredWidth(150);
            }else if(i==17){
                column.setPreferredWidth(50);
            }else if(i==18){
                column.setPreferredWidth(150);
            }else if(i==19){
                column.setPreferredWidth(50);
            }else if(i==20){
                column.setPreferredWidth(150);
            }else if(i==21){
                column.setPreferredWidth(50);
            }else if(i==22){
                column.setPreferredWidth(150);
            }else if(i==23){
                column.setPreferredWidth(50);
            }else if(i==24){
                column.setPreferredWidth(150);
            }else if(i==25){
                column.setPreferredWidth(50);
            }else if(i==26){
                column.setPreferredWidth(150);
            }else if(i==27){
                column.setPreferredWidth(50);
            }else if(i==28){
                column.setPreferredWidth(150);
            }else if(i==29){
                column.setPreferredWidth(80);
            }else if(i==30){
                column.setPreferredWidth(80);
            }else if(i==31){
                column.setPreferredWidth(170);
            }else if(i==32){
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
        buttonGroup8 = new javax.swing.ButtonGroup();
        buttonGroup9 = new javax.swing.ButtonGroup();
        buttonGroup10 = new javax.swing.ButtonGroup();
        buttonGroup11 = new javax.swing.ButtonGroup();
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
        jLabel30 = new widget.Label();
        jLabel72 = new widget.Label();
        jml_tidak = new widget.TextBox();
        jLabel15 = new widget.Label();
        jLabel9 = new widget.Label();
        Pendidikan = new widget.TextBox();
        jLabel11 = new widget.Label();
        Diagnosa = new widget.TextBox();
        jLabel23 = new widget.Label();
        jLabel32 = new widget.Label();
        jSeparator13 = new javax.swing.JSeparator();
        jSeparator14 = new javax.swing.JSeparator();
        jLabel34 = new widget.Label();
        jLabel36 = new widget.Label();
        jLabel17 = new widget.Label();
        jLabel38 = new widget.Label();
        jSeparator21 = new javax.swing.JSeparator();
        jSeparator22 = new javax.swing.JSeparator();
        jLabel49 = new widget.Label();
        jLabel98 = new widget.Label();
        jLabel18 = new widget.Label();
        jSeparator17 = new javax.swing.JSeparator();
        jSeparator18 = new javax.swing.JSeparator();
        jLabel26 = new widget.Label();
        radioButton1 = new widget.RadioButton();
        radioButton2 = new widget.RadioButton();
        radioButton3 = new widget.RadioButton();
        radioButton4 = new widget.RadioButton();
        radioButton5 = new widget.RadioButton();
        radioButton6 = new widget.RadioButton();
        radioButton7 = new widget.RadioButton();
        radioButton8 = new widget.RadioButton();
        radioButton9 = new widget.RadioButton();
        radioButton10 = new widget.RadioButton();
        jLabel35 = new widget.Label();
        jLabel37 = new widget.Label();
        radioButton11 = new widget.RadioButton();
        radioButton12 = new widget.RadioButton();
        radioButton13 = new widget.RadioButton();
        radioButton14 = new widget.RadioButton();
        radioButton15 = new widget.RadioButton();
        radioButton16 = new widget.RadioButton();
        radioButton17 = new widget.RadioButton();
        radioButton18 = new widget.RadioButton();
        radioButton19 = new widget.RadioButton();
        radioButton20 = new widget.RadioButton();
        radioButton21 = new widget.RadioButton();
        radioButton22 = new widget.RadioButton();
        jml_ya = new widget.TextBox();
        ket_a2 = new widget.TextBox();
        ket_a1 = new widget.TextBox();
        ket_a3 = new widget.TextBox();
        ket_a4 = new widget.TextBox();
        ket_a5 = new widget.TextBox();
        ket_a6 = new widget.TextBox();
        ket_b1 = new widget.TextBox();
        ket_a7 = new widget.TextBox();
        ket_c1 = new widget.TextBox();
        ket_b2 = new widget.TextBox();
        ket_c2 = new widget.TextBox();
        Bagian = new widget.TextBox();
        jLabel12 = new widget.Label();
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
        MnPenilaianMedis.setText("Cetak Hasil Rehabilitasi Matriks Evaluasi Terapi Rekreasi");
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Hasil Rehabilitasi Matriks Evaluasi Terapi Rekreasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(750, 650));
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
        KdDokter.setBounds(80, 70, 140, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(220, 70, 180, 23);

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
        BtnDokter.setBounds(400, 70, 28, 23);

        jLabel8.setText("Bangsal : ");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(420, 40, 60, 23);

        Bangsal.setEditable(false);
        Bangsal.setHighlighter(null);
        Bangsal.setName("Bangsal"); // NOI18N
        FormInput.add(Bangsal);
        Bangsal.setBounds(490, 40, 180, 23);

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
        label11.setBounds(450, 70, 90, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "16-09-2025 15:18:43" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.setOpaque(false);
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(540, 70, 130, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 100, 750, 1);

        jLabel30.setText("2. Kerjasama");
        jLabel30.setName("jLabel30"); // NOI18N
        FormInput.add(jLabel30);
        jLabel30.setBounds(0, 170, 110, 23);

        jLabel72.setText("JUMLAH   : ");
        jLabel72.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel72.setName("jLabel72"); // NOI18N
        FormInput.add(jLabel72);
        jLabel72.setBounds(-50, 580, 270, 23);

        jml_tidak.setEditable(false);
        jml_tidak.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jml_tidak.setText("0");
        jml_tidak.setName("jml_tidak"); // NOI18N
        jml_tidak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jml_tidakActionPerformed(evt);
            }
        });
        FormInput.add(jml_tidak);
        jml_tidak.setBounds(330, 580, 70, 24);

        jLabel15.setText("I. PENYESUAIAN DIRI");
        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(0, 110, 140, 23);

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

        jLabel23.setText("3. Keakraban");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(0, 200, 110, 23);

        jLabel32.setText("4. Rapi / tertib  ");
        jLabel32.setName("jLabel32"); // NOI18N
        FormInput.add(jLabel32);
        jLabel32.setBounds(0, 230, 120, 23);

        jSeparator13.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator13.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator13.setName("jSeparator13"); // NOI18N
        FormInput.add(jSeparator13);
        jSeparator13.setBounds(0, 350, 750, 1);

        jSeparator14.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator14.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator14.setName("jSeparator14"); // NOI18N
        FormInput.add(jSeparator14);
        jSeparator14.setBounds(0, 350, 750, 1);

        jLabel34.setText("5. Komunikasi");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(0, 260, 110, 23);

        jLabel36.setText("1. Terhadap diri sendiri ");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(0, 390, 160, 23);

        jLabel17.setText("II. KEBERSIHAN");
        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(0, 360, 110, 23);

        jLabel38.setText("2. Terhadap lingkungan");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(0, 420, 160, 23);

        jSeparator21.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator21.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator21.setName("jSeparator21"); // NOI18N
        FormInput.add(jSeparator21);
        jSeparator21.setBounds(0, 450, 750, 1);

        jSeparator22.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator22.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator22.setName("jSeparator22"); // NOI18N
        FormInput.add(jSeparator22);
        jSeparator22.setBounds(0, 450, 750, 1);

        jLabel49.setText("1. Aktivitas rekreasi  ");
        jLabel49.setName("jLabel49"); // NOI18N
        FormInput.add(jLabel49);
        jLabel49.setBounds(0, 490, 150, 23);

        jLabel98.setText("2. Cara mengisi waktu luang  ");
        jLabel98.setName("jLabel98"); // NOI18N
        FormInput.add(jLabel98);
        jLabel98.setBounds(0, 520, 190, 23);

        jLabel18.setText("III. PENGGUNAAN WAKTU LUANG");
        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(0, 460, 200, 23);

        jSeparator17.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator17.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator17.setName("jSeparator17"); // NOI18N
        FormInput.add(jSeparator17);
        jSeparator17.setBounds(0, 560, 750, 1);

        jSeparator18.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator18.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator18.setName("jSeparator18"); // NOI18N
        FormInput.add(jSeparator18);
        jSeparator18.setBounds(0, 560, 750, 1);

        jLabel26.setText("1. Rasa Kebersamaan  ");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(0, 140, 160, 23);

        buttonGroup1.add(radioButton1);
        radioButton1.setText("Ya");
        radioButton1.setName("radioButton1"); // NOI18N
        radioButton1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton1ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton1);
        radioButton1.setBounds(260, 140, 33, 17);

        buttonGroup1.add(radioButton2);
        radioButton2.setText("Tidak");
        radioButton2.setName("radioButton2"); // NOI18N
        radioButton2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton2ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton2);
        radioButton2.setBounds(340, 140, 46, 17);

        buttonGroup2.add(radioButton3);
        radioButton3.setText("Tidak");
        radioButton3.setName("radioButton3"); // NOI18N
        radioButton3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton3ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton3);
        radioButton3.setBounds(340, 170, 83, 17);

        buttonGroup2.add(radioButton4);
        radioButton4.setText("Ya");
        radioButton4.setName("radioButton4"); // NOI18N
        radioButton4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton4ItemStateChanged(evt);
            }
        });
        radioButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton4ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton4);
        radioButton4.setBounds(260, 170, 33, 17);

        buttonGroup4.add(radioButton5);
        radioButton5.setText("Ya");
        radioButton5.setName("radioButton5"); // NOI18N
        radioButton5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton5ItemStateChanged(evt);
            }
        });
        radioButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton5ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton5);
        radioButton5.setBounds(260, 230, 33, 17);

        buttonGroup4.add(radioButton6);
        radioButton6.setText("Tidak");
        radioButton6.setName("radioButton6"); // NOI18N
        radioButton6.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton6ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton6);
        radioButton6.setBounds(340, 230, 83, 17);

        buttonGroup3.add(radioButton7);
        radioButton7.setText("Tidak");
        radioButton7.setName("radioButton7"); // NOI18N
        radioButton7.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton7ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton7);
        radioButton7.setBounds(340, 200, 46, 17);

        buttonGroup3.add(radioButton8);
        radioButton8.setText("Ya");
        radioButton8.setName("radioButton8"); // NOI18N
        radioButton8.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton8ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton8);
        radioButton8.setBounds(260, 200, 33, 17);

        buttonGroup5.add(radioButton9);
        radioButton9.setText("Ya");
        radioButton9.setName("radioButton9"); // NOI18N
        radioButton9.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton9ItemStateChanged(evt);
            }
        });
        radioButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton9ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton9);
        radioButton9.setBounds(260, 260, 33, 17);

        buttonGroup5.add(radioButton10);
        radioButton10.setText("Tidak");
        radioButton10.setName("radioButton10"); // NOI18N
        radioButton10.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton10ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton10);
        radioButton10.setBounds(340, 260, 83, 17);

        jLabel35.setText("6. Memahami informasi  ");
        jLabel35.setName("jLabel35"); // NOI18N
        FormInput.add(jLabel35);
        jLabel35.setBounds(0, 290, 160, 23);

        jLabel37.setText("7. Menutup diri ");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(0, 320, 120, 23);

        buttonGroup6.add(radioButton11);
        radioButton11.setText("Ya");
        radioButton11.setName("radioButton11"); // NOI18N
        radioButton11.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton11ItemStateChanged(evt);
            }
        });
        radioButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton11ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton11);
        radioButton11.setBounds(260, 290, 33, 17);

        buttonGroup6.add(radioButton12);
        radioButton12.setText("Tidak");
        radioButton12.setName("radioButton12"); // NOI18N
        radioButton12.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton12ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton12);
        radioButton12.setBounds(340, 290, 83, 17);

        buttonGroup7.add(radioButton13);
        radioButton13.setText("Ya");
        radioButton13.setName("radioButton13"); // NOI18N
        radioButton13.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton13ItemStateChanged(evt);
            }
        });
        radioButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton13ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton13);
        radioButton13.setBounds(260, 320, 33, 17);

        buttonGroup7.add(radioButton14);
        radioButton14.setText("Tidak");
        radioButton14.setName("radioButton14"); // NOI18N
        radioButton14.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton14ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton14);
        radioButton14.setBounds(340, 320, 83, 17);

        buttonGroup8.add(radioButton15);
        radioButton15.setText("Ya");
        radioButton15.setName("radioButton15"); // NOI18N
        radioButton15.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton15ItemStateChanged(evt);
            }
        });
        radioButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton15ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton15);
        radioButton15.setBounds(260, 390, 33, 17);

        buttonGroup8.add(radioButton16);
        radioButton16.setText("Tidak");
        radioButton16.setName("radioButton16"); // NOI18N
        radioButton16.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton16ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton16);
        radioButton16.setBounds(340, 390, 83, 17);

        buttonGroup9.add(radioButton17);
        radioButton17.setText("Tidak");
        radioButton17.setName("radioButton17"); // NOI18N
        radioButton17.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton17ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton17);
        radioButton17.setBounds(340, 420, 83, 17);

        buttonGroup9.add(radioButton18);
        radioButton18.setText("Ya");
        radioButton18.setName("radioButton18"); // NOI18N
        radioButton18.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton18ItemStateChanged(evt);
            }
        });
        radioButton18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton18ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton18);
        radioButton18.setBounds(260, 420, 33, 17);

        buttonGroup10.add(radioButton19);
        radioButton19.setText("Tidak");
        radioButton19.setName("radioButton19"); // NOI18N
        radioButton19.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton19ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton19);
        radioButton19.setBounds(340, 490, 83, 17);

        buttonGroup10.add(radioButton20);
        radioButton20.setText("Ya");
        radioButton20.setName("radioButton20"); // NOI18N
        radioButton20.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton20ItemStateChanged(evt);
            }
        });
        radioButton20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton20ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton20);
        radioButton20.setBounds(260, 490, 33, 17);

        buttonGroup11.add(radioButton21);
        radioButton21.setText("Ya");
        radioButton21.setName("radioButton21"); // NOI18N
        radioButton21.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton21ItemStateChanged(evt);
            }
        });
        radioButton21.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioButton21ActionPerformed(evt);
            }
        });
        FormInput.add(radioButton21);
        radioButton21.setBounds(260, 520, 33, 17);

        buttonGroup11.add(radioButton22);
        radioButton22.setText("Tidak");
        radioButton22.setName("radioButton22"); // NOI18N
        radioButton22.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radioButton22ItemStateChanged(evt);
            }
        });
        FormInput.add(radioButton22);
        radioButton22.setBounds(340, 520, 83, 17);

        jml_ya.setEditable(false);
        jml_ya.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jml_ya.setText("0");
        jml_ya.setName("jml_ya"); // NOI18N
        jml_ya.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jml_yaActionPerformed(evt);
            }
        });
        FormInput.add(jml_ya);
        jml_ya.setBounds(240, 580, 70, 24);

        ket_a2.setName("ket_a2"); // NOI18N
        FormInput.add(ket_a2);
        ket_a2.setBounds(440, 160, 120, 24);

        ket_a1.setName("ket_a1"); // NOI18N
        FormInput.add(ket_a1);
        ket_a1.setBounds(440, 130, 120, 24);

        ket_a3.setName("ket_a3"); // NOI18N
        FormInput.add(ket_a3);
        ket_a3.setBounds(440, 190, 120, 24);

        ket_a4.setName("ket_a4"); // NOI18N
        FormInput.add(ket_a4);
        ket_a4.setBounds(440, 220, 120, 24);

        ket_a5.setName("ket_a5"); // NOI18N
        FormInput.add(ket_a5);
        ket_a5.setBounds(440, 250, 120, 24);

        ket_a6.setName("ket_a6"); // NOI18N
        FormInput.add(ket_a6);
        ket_a6.setBounds(440, 280, 120, 24);

        ket_b1.setName("ket_b1"); // NOI18N
        FormInput.add(ket_b1);
        ket_b1.setBounds(440, 380, 120, 24);

        ket_a7.setName("ket_a7"); // NOI18N
        FormInput.add(ket_a7);
        ket_a7.setBounds(440, 310, 120, 24);

        ket_c1.setName("ket_c1"); // NOI18N
        FormInput.add(ket_c1);
        ket_c1.setBounds(440, 480, 120, 24);

        ket_b2.setName("ket_b2"); // NOI18N
        FormInput.add(ket_b2);
        ket_b2.setBounds(440, 410, 120, 24);

        ket_c2.setName("ket_c2"); // NOI18N
        FormInput.add(ket_c2);
        ket_c2.setBounds(440, 510, 120, 24);

        Bagian.setEditable(false);
        Bagian.setHighlighter(null);
        Bagian.setName("Bagian"); // NOI18N
        FormInput.add(Bagian);
        Bagian.setBounds(660, 10, 190, 23);

        jLabel12.setText("Bagian :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(590, 10, 60, 23);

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
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "16-09-2025" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "16-09-2025" }));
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
        }else{
            if(Sequel.menyimpantf("rehabsos_hasil_matriks","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat, Tanggal & Jam",30,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem().toString().substring(0,10)),TglAsuhan.getSelectedItem().toString().substring(11,19),
                Bangsal.getText(),
                Diagnosa.getText(),
                getSelectedButtonText(buttonGroup1),
                ket_a1.getText(),
                getSelectedButtonText(buttonGroup2),
                ket_a2.getText(),
                getSelectedButtonText(buttonGroup3),
                ket_a3.getText(),
                getSelectedButtonText(buttonGroup4),
                ket_a4.getText(),
                getSelectedButtonText(buttonGroup5),
                ket_a5.getText(),
                getSelectedButtonText(buttonGroup6),
                ket_a6.getText(),
                getSelectedButtonText(buttonGroup7),
                ket_a7.getText(),
                getSelectedButtonText(buttonGroup8),
                ket_b1.getText(),
                getSelectedButtonText(buttonGroup9),
                ket_b2.getText(),
                getSelectedButtonText(buttonGroup10),
                ket_c1.getText(),
                getSelectedButtonText(buttonGroup11),
                ket_c2.getText(),
                jml_ya.getText(),
                jml_tidak.getText(),
                KdDokter.getText()})==true){
                    JOptionPane.showMessageDialog(null,"Data Berhasil Tersimpan.....");
                    tampil();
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
                if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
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
                    if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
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
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),31).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString())); 
            
            Valid.MyReportqry("rptCetakHasilRehabMatriks.jasper","report","::[ Laporan Hasil Rehabilitasi Matriks Evaluasi Terapi Rekreasi ]::",
                "SELECT    " +
"                    rhm.no_rawat,   " +
"						  rp.no_rkm_medis,   " +
"						  p.nm_pasien, " +
"						  p.jk, " +
"						  p.tgl_lahir,   " +
"						  rhm.tgl_terapi,   " +
"						  rhm.jam_terapi,   " +
"						  rhm.bangsal,   " +
"						  rhm.diagnosa,   " +
"						  rhm.a1,   " +
"						  rhm.ket_a1,   " +
"						  rhm.a2,   " +
"						  rhm.ket_a2,   " +
"						  rhm.a3,   " +
"						  rhm.ket_a3,   " +
"						  rhm.a4,   " +
"						  rhm.ket_a4,   " +
"						  rhm.a5,   " +
"						  rhm.ket_a5,   " +
"						  rhm.a6,   " +
"						  rhm.ket_a6,   " +
"						  rhm.a7,   " +
"						  rhm.ket_a7,   " +
"						  rhm.b1,   " +
"						  rhm.ket_b1,   " +
"						  rhm.b2,   " +
"						  rhm.ket_b2,   " +
"						  rhm.c1,   " +
"						  rhm.ket_c1,   " +
"						  rhm.c2,   " +
"						  rhm.ket_c2,   " +
"						  rhm.jumlah_ya,   " +
"						  rhm.jumlah_tidak,   " +
"						  rhm.petugas,   " +
"						  petugas.nama, " +
"						  rp.tgl_registrasi   " +
"						  FROM rehabsos_hasil_matriks rhm   " +
"                    INNER JOIN reg_periksa rp ON rp.no_rawat = rhm.no_rawat   " +
"                    INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis   " +
"                    INNER JOIN petugas ON petugas.nip = rhm.petugas where "+
                "rhm.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                "and rhm.tgl_terapi='"+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void jml_tidakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jml_tidakActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jml_tidakActionPerformed

    private void PendidikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PendidikanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PendidikanActionPerformed

    private void DiagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DiagnosaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DiagnosaActionPerformed

    private void radioButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton4ActionPerformed

    private void radioButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton5ActionPerformed

    private void radioButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton9ActionPerformed

    private void radioButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton11ActionPerformed

    private void radioButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton13ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton13ActionPerformed

    private void radioButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton15ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton15ActionPerformed

    private void radioButton18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton18ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton18ActionPerformed

    private void radioButton20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton20ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton20ActionPerformed

    private void radioButton21ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioButton21ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_radioButton21ActionPerformed

    private void jml_yaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jml_yaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jml_yaActionPerformed

    private void radioButton1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton1ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a1_ya = 1; // kalau Ya dipilih
        } else {
            skor_a1_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton1ItemStateChanged

    private void radioButton2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton2ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a1_tidak = 1; // kalau Ya dipilih
        } else {
            skor_a1_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton2ItemStateChanged

    private void radioButton4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton4ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a2_ya = 1; // kalau Ya dipilih
        } else {
            skor_a2_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton4ItemStateChanged

    private void radioButton8ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton8ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a3_ya = 1; // kalau Ya dipilih
        } else {
            skor_a3_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton8ItemStateChanged

    private void radioButton5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton5ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a4_ya = 1; // kalau Ya dipilih
        } else {
            skor_a4_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton5ItemStateChanged

    private void radioButton9ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton9ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a5_ya = 1; // kalau Ya dipilih
        } else {
            skor_a5_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton9ItemStateChanged

    private void radioButton11ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton11ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a6_ya = 1; // kalau Ya dipilih
        } else {
            skor_a6_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton11ItemStateChanged

    private void radioButton13ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton13ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a7_ya = 1; // kalau Ya dipilih
        } else {
            skor_a7_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton13ItemStateChanged

    private void radioButton15ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton15ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_b1_ya = 1; // kalau Ya dipilih
        } else {
            skor_b1_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton15ItemStateChanged

    private void radioButton18ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton18ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_b2_ya = 1; // kalau Ya dipilih
        } else {
            skor_b2_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton18ItemStateChanged

    private void radioButton20ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton20ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_c1_ya = 1; // kalau Ya dipilih
        } else {
            skor_c1_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton20ItemStateChanged

    private void radioButton21ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton21ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_c2_ya = 1; // kalau Ya dipilih
        } else {
            skor_c2_ya = 0;
        }
        isTotalSkorYa();
    }//GEN-LAST:event_radioButton21ItemStateChanged

    private void radioButton3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton3ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a2_tidak = 1; // kalau Ya dipilih
        } else {
            skor_a2_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton3ItemStateChanged

    private void radioButton7ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton7ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a3_tidak = 1; // kalau Ya dipilih
        } else {
            skor_a3_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton7ItemStateChanged

    private void radioButton6ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton6ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a4_tidak = 1; // kalau Ya dipilih
        } else {
            skor_a4_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton6ItemStateChanged

    private void radioButton10ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton10ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a5_tidak = 1; // kalau Ya dipilih
        } else {
            skor_a5_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton10ItemStateChanged

    private void radioButton12ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton12ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a6_tidak = 1; // kalau Ya dipilih
        } else {
            skor_a6_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton12ItemStateChanged

    private void radioButton14ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton14ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_a7_tidak = 1; // kalau Ya dipilih
        } else {
            skor_a7_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton14ItemStateChanged

    private void radioButton16ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton16ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_b1_tidak = 1; // kalau Ya dipilih
        } else {
            skor_b1_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton16ItemStateChanged

    private void radioButton17ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton17ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_b2_tidak = 1; // kalau Ya dipilih
        } else {
            skor_b2_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton17ItemStateChanged

    private void radioButton19ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton19ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_c1_tidak = 1; // kalau Ya dipilih
        } else {
            skor_c1_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton19ItemStateChanged

    private void radioButton22ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radioButton22ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            skor_c2_tidak = 1; // kalau Ya dipilih
        } else {
            skor_c2_tidak = 0;
        }
        isTotalSkorTidak();
    }//GEN-LAST:event_radioButton22ItemStateChanged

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
    
    private void isTotalSkorYa(){
        try {
            jml_ya.setText((skor_a1_ya+skor_a2_ya+
                    skor_a3_ya+skor_a4_ya+skor_a5_ya+
                    skor_a6_ya+skor_a7_ya+skor_b1_ya+skor_b2_ya+skor_c1_ya+skor_c2_ya)+"");
        } catch (Exception e) {
            jml_ya.setText("0");
        }
    }
    
    private void isTotalSkorTidak(){
        try {
            jml_tidak.setText((skor_a1_tidak+skor_a2_tidak+
                    skor_a3_tidak+skor_a4_tidak+skor_a5_tidak+
                    skor_a6_tidak+skor_a7_tidak+skor_b1_tidak+skor_b2_tidak+skor_c1_tidak+skor_c2_tidak)+"");
        } catch (Exception e) {
            jml_tidak.setText("0");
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
            RMHasilRehabMatriks dialog = new RMHasilRehabMatriks(new javax.swing.JFrame(), true);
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
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup10;
    private javax.swing.ButtonGroup buttonGroup11;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.ButtonGroup buttonGroup5;
    private javax.swing.ButtonGroup buttonGroup6;
    private javax.swing.ButtonGroup buttonGroup7;
    private javax.swing.ButtonGroup buttonGroup8;
    private javax.swing.ButtonGroup buttonGroup9;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel15;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel23;
    private widget.Label jLabel26;
    private widget.Label jLabel30;
    private widget.Label jLabel32;
    private widget.Label jLabel34;
    private widget.Label jLabel35;
    private widget.Label jLabel36;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel49;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel72;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private widget.Label jLabel98;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator13;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator17;
    private javax.swing.JSeparator jSeparator18;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator21;
    private javax.swing.JSeparator jSeparator22;
    private widget.TextBox jml_tidak;
    private widget.TextBox jml_ya;
    private widget.TextBox ket_a1;
    private widget.TextBox ket_a2;
    private widget.TextBox ket_a3;
    private widget.TextBox ket_a4;
    private widget.TextBox ket_a5;
    private widget.TextBox ket_a6;
    private widget.TextBox ket_a7;
    private widget.TextBox ket_b1;
    private widget.TextBox ket_b2;
    private widget.TextBox ket_c1;
    private widget.TextBox ket_c2;
    private widget.Label label11;
    private widget.Label label14;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.RadioButton radioButton1;
    private widget.RadioButton radioButton10;
    private widget.RadioButton radioButton11;
    private widget.RadioButton radioButton12;
    private widget.RadioButton radioButton13;
    private widget.RadioButton radioButton14;
    private widget.RadioButton radioButton15;
    private widget.RadioButton radioButton16;
    private widget.RadioButton radioButton17;
    private widget.RadioButton radioButton18;
    private widget.RadioButton radioButton19;
    private widget.RadioButton radioButton2;
    private widget.RadioButton radioButton20;
    private widget.RadioButton radioButton21;
    private widget.RadioButton radioButton22;
    private widget.RadioButton radioButton3;
    private widget.RadioButton radioButton4;
    private widget.RadioButton radioButton5;
    private widget.RadioButton radioButton6;
    private widget.RadioButton radioButton7;
    private widget.RadioButton radioButton8;
    private widget.RadioButton radioButton9;
    private widget.ScrollPane scrollInput;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "SELECT  " +
"                    rhm.no_rawat, " +
"						  rp.no_rkm_medis, " +
"						  p.nm_pasien, " +
"						  rhm.tgl_terapi, " +
"						  rhm.jam_terapi, " +
"						  rhm.bangsal, " +
"						  rhm.diagnosa, " +
"						  rhm.a1, " +
"						  rhm.ket_a1, " +
"						  rhm.a2, " +
"						  rhm.ket_a2, " +
"						  rhm.a3, " +
"						  rhm.ket_a3, " +
"						  rhm.a4, " +
"						  rhm.ket_a4, " +
"						  rhm.a5, " +
"						  rhm.ket_a5, " +
"						  rhm.a6, " +
"						  rhm.ket_a6, " +
"						  rhm.a7, " +
"						  rhm.ket_a7, " +
"						  rhm.b1, " +
"						  rhm.ket_b1, " +
"						  rhm.b2, " +
"						  rhm.ket_b2, " +
"						  rhm.c1, " +
"						  rhm.ket_c1, " +
"						  rhm.c2, " +
"						  rhm.ket_c2, " +
"						  rhm.jumlah_ya, " +
"						  rhm.jumlah_tidak, " +
"						  rhm.petugas, " +
"						  petugas.nama " +
"						  FROM rehabsos_hasil_matriks rhm " +
"                    INNER JOIN reg_periksa rp ON rp.no_rawat = rhm.no_rawat " +
"                    INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
"                    INNER JOIN petugas ON petugas.nip = rhm.petugas where "+
                        "rhm.tgl_terapi between ? and ? order by rhm.tgl_terapi");
            }else{
                ps=koneksi.prepareStatement(
                        "SELECT  " +
"                    rhm.no_rawat, " +
"						  rp.no_rkm_medis, " +
"						  p.nm_pasien, " +
"						  rhm.tgl_terapi, " +
"						  rhm.jam_terapi, " +
"						  rhm.bangsal, " +
"						  rhm.diagnosa, " +
"						  rhm.a1, " +
"						  rhm.ket_a1, " +
"						  rhm.a2, " +
"						  rhm.ket_a2, " +
"						  rhm.a3, " +
"						  rhm.ket_a3, " +
"						  rhm.a4, " +
"						  rhm.ket_a4, " +
"						  rhm.a5, " +
"						  rhm.ket_a5, " +
"						  rhm.a6, " +
"						  rhm.ket_a6, " +
"						  rhm.a7, " +
"						  rhm.ket_a7, " +
"						  rhm.b1, " +
"						  rhm.ket_b1, " +
"						  rhm.b2, " +
"						  rhm.ket_b2, " +
"						  rhm.c1, " +
"						  rhm.ket_c1, " +
"						  rhm.c2, " +
"						  rhm.ket_c2, " +
"						  rhm.jumlah_ya, " +
"						  rhm.jumlah_tidak, " +
"						  rhm.petugas, " +
"						  petugas.nama " +
"						  FROM rehabsos_hasil_matriks rhm " +
"                    INNER JOIN reg_periksa rp ON rp.no_rawat = rhm.no_rawat " +
"                    INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
"                    INNER JOIN petugas ON petugas.nip = rhm.petugas where "+
                        "rhm.tgl_terapi between ? and ? and (rp.no_rawat like ? or p.no_rkm_medis like ? or p.nm_pasien like ? or "+
                        "rhm.petugas like ? or petugas.nama like ?) order by rhm.tgl_terapi");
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
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_terapi"),rs.getString("jam_terapi"),rs.getString("bangsal"),rs.getString("diagnosa"),
                        rs.getString("a1"),rs.getString("ket_a1"),rs.getString("a2"),rs.getString("ket_a2"),rs.getString("a3"),rs.getString("ket_a3"),rs.getString("a4"),rs.getString("ket_a4"),rs.getString("a5"),rs.getString("ket_a5"),rs.getString("a6"),rs.getString("ket_a6"),rs.getString("a7"),rs.getString("ket_a7"),
                        rs.getString("b1"),rs.getString("ket_b1"),rs.getString("b2"),rs.getString("ket_b2"),
                        rs.getString("c1"),rs.getString("ket_c1"),rs.getString("c2"),rs.getString("ket_c2"),
                        rs.getString("jumlah_ya"),rs.getString("jumlah_tidak"),
                        rs.getString("petugas"),rs.getString("nama")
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
        
        buttonGroup1.clearSelection();
        buttonGroup2.clearSelection();
        buttonGroup3.clearSelection();
        buttonGroup4.clearSelection();
        buttonGroup5.clearSelection();
        buttonGroup6.clearSelection();
        buttonGroup7.clearSelection();
        buttonGroup8.clearSelection();
        buttonGroup9.clearSelection();
        buttonGroup10.clearSelection();
        buttonGroup11.clearSelection();
//        buttonGroup12.clearSelection();
//        buttonGroup13.clearSelection();
//        buttonGroup14.clearSelection();
//        buttonGroup15.clearSelection();
//        buttonGroup16.clearSelection();
//        buttonGroup17.clearSelection();
//        buttonGroup18.clearSelection();
//        buttonGroup19.clearSelection();
//        buttonGroup20.clearSelection();
//        buttonGroup21.clearSelection();
//        buttonGroup22.clearSelection();
        
        ket_a1.setText("");
        ket_a2.setText("");
        ket_a3.setText("");
        ket_a4.setText("");
        ket_a5.setText("");
        ket_a6.setText("");
        ket_a7.setText("");
        ket_b1.setText("");
        ket_b2.setText("");
        ket_c1.setText("");
        ket_c2.setText("");
        
        jml_ya.setText("");
        jml_tidak.setText("");
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+" "+tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Bangsal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            
            String valuea1 = tbObat.getValueAt(tbObat.getSelectedRow(), 7).toString();
            if (valuea1.equals("Ya")) {
                radioButton1.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuea1.equals("Tidak")) {
                radioButton2.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup1.clearSelection(); // kalau kosong
            }
            ket_a1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            
            String valuea2 = tbObat.getValueAt(tbObat.getSelectedRow(), 9).toString();
            if (valuea2.equals("Ya")) {
                radioButton4.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuea2.equals("Tidak")) {
                radioButton3.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup2.clearSelection(); // kalau kosong
            }
            ket_a2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            
            String valuea3 = tbObat.getValueAt(tbObat.getSelectedRow(), 11).toString();
            if (valuea3.equals("Ya")) {
                radioButton8.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuea3.equals("Tidak")) {
                radioButton7.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup3.clearSelection(); // kalau kosong
            }
            ket_a3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            
            String valuea4 = tbObat.getValueAt(tbObat.getSelectedRow(), 13).toString();
            if (valuea4.equals("Ya")) {
                radioButton5.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuea4.equals("Tidak")) {
                radioButton6.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup4.clearSelection(); // kalau kosong
            }
            ket_a4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            
            String valuea5 = tbObat.getValueAt(tbObat.getSelectedRow(), 15).toString();
            if (valuea5.equals("Ya")) {
                radioButton9.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuea5.equals("Tidak")) {
                radioButton10.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup5.clearSelection(); // kalau kosong
            }
            ket_a5.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            
            String valuea6 = tbObat.getValueAt(tbObat.getSelectedRow(), 17).toString();
            if (valuea6.equals("Ya")) {
                radioButton11.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuea6.equals("Tidak")) {
                radioButton12.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup6.clearSelection(); // kalau kosong
            }
            ket_a6.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            
            String valuea7 = tbObat.getValueAt(tbObat.getSelectedRow(), 19).toString();
            if (valuea7.equals("Ya")) {
                radioButton13.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuea7.equals("Tidak")) {
                radioButton14.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup7.clearSelection(); // kalau kosong
            }
            ket_a7.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            
            String valueb1 = tbObat.getValueAt(tbObat.getSelectedRow(), 21).toString();
            if (valueb1.equals("Ya")) {
                radioButton15.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valueb1.equals("Tidak")) {
                radioButton16.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup8.clearSelection(); // kalau kosong
            }
            ket_b1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            
            String valueb2 = tbObat.getValueAt(tbObat.getSelectedRow(), 23).toString();
            if (valueb2.equals("Ya")) {
                radioButton18.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valueb2.equals("Tidak")) {
                radioButton17.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup9.clearSelection(); // kalau kosong
            }
            ket_b2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            
            String valuec1 = tbObat.getValueAt(tbObat.getSelectedRow(), 25).toString();
            if (valuec1.equals("Ya")) {
                radioButton20.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuec1.equals("Tidak")) {
                radioButton19.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup10.clearSelection(); // kalau kosong
            }
            ket_c1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            
            String valuec2 = tbObat.getValueAt(tbObat.getSelectedRow(), 27).toString();
            if (valuec2.equals("Ya")) {
                radioButton21.setSelected(true); // misalnya radioButton1 = Ya
            } else if (valuec2.equals("Tidak")) {
                radioButton22.setSelected(true); // misalnya radioButton2 = Tidak
            } else {
                buttonGroup11.clearSelection(); // kalau kosong
            }
            ket_c2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            
            jml_ya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            jml_tidak.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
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
 
    public void setNoRm(String norwt,String norm,String nm_pasien,Date tgl2, String bagian) {
        TNoRw.setText(norwt);
        TNoRM.setText(norm);
        TPasien.setText(nm_pasien);
        Bagian.setText(bagian);
        Bangsal.setText(Sequel.cariIsi("SELECT bangsal.nm_bangsal FROM kamar_inap INNER JOIN kamar ON kamar.kd_kamar = kamar_inap.kd_kamar INNER JOIN bangsal ON bangsal.kd_bangsal = kamar.kd_bangsal WHERE kamar_inap.no_rawat = ? AND kamar_inap.stts_pulang = '-'",norwt));
        Pendidikan.setText(Sequel.cariIsi("SELECT pasien.pnd FROM pasien WHERE pasien.no_rkm_medis = ?",norm));
        Diagnosa.setText(Sequel.cariIsi("SELECT kamar_inap.diagnosa_awal FROM kamar_inap WHERE kamar_inap.no_rawat = ? AND kamar_inap.stts_pulang = '-'",norwt));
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
        if(Sequel.queryu2tf("delete from rehabsos_hasil_matriks where no_rawat=? and tgl_terapi=?",2,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()
        })==true){
            JOptionPane.showMessageDialog(null,"Data Berhasil Terhapus.....");
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }
    
    private String getSelectedButtonText(ButtonGroup group) {
        if (group.getSelection() != null) {
            for (Enumeration<AbstractButton> buttons = group.getElements(); buttons.hasMoreElements();) {
                AbstractButton button = buttons.nextElement();
                if (button.isSelected()) {
                    return button.getText(); // misalnya "Ya" atau "Tidak"
                }
            }
        }
        return "Tidak"; // kalau tidak ada yg dipilih
    }

    private void ganti() {
        if(Sequel.mengedittf("rehabsos_hasil_matriks","no_rawat=? and tgl_terapi=?","petugas=?,a1=?,ket_a1=?,a2=?,ket_a2=?,a3=?,ket_a3=?,a4=?,ket_a4=?,a5=?,ket_a5=?,a6=?,ket_a6=?,a7=?,ket_a7=?,b1=?,ket_b1=?,b2=?,ket_b2=?,c1=?,ket_c1=?,c2=?,ket_c2=?,jumlah_ya=?,jumlah_tidak=?",27,new String[]{
                KdDokter.getText(),
                getSelectedButtonText(buttonGroup1),
                ket_a1.getText(),
                getSelectedButtonText(buttonGroup2),
                ket_a2.getText(),
                getSelectedButtonText(buttonGroup3),
                ket_a3.getText(),
                getSelectedButtonText(buttonGroup4),
                ket_a4.getText(),
                getSelectedButtonText(buttonGroup5),
                ket_a5.getText(),
                getSelectedButtonText(buttonGroup6),
                ket_a6.getText(),
                getSelectedButtonText(buttonGroup7),
                ket_a7.getText(),
                getSelectedButtonText(buttonGroup8),
                ket_b1.getText(),
                getSelectedButtonText(buttonGroup9),
                ket_b2.getText(),
                getSelectedButtonText(buttonGroup10),
                ket_c1.getText(),
                getSelectedButtonText(buttonGroup11),
                ket_c2.getText(),
                jml_ya.getText(),
                jml_tidak.getText(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),
                tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()
            })==true){
               JOptionPane.showMessageDialog(null,"Data Berhasil Diubah.....");
               tampil();
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }

}
