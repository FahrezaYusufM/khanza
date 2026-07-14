/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgRujuk.java
 *
 * Created on 31 Mei 10, 20:19:56
 */

package rekammedis;

import laporan.*;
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
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;
import rekammedis.MasterCariTemplateLaporanOperasi;
import simrskhanza.DlgCariTagihanOperasi;


/**
 *
 * @author perpustakaan
 */
public final class DlgAssesmentPraInduksi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private Date date = new Date();
    private String norawatibu="",mulai="",lokasi="",finger="",finger2="";
    private MasterCariTemplateLaporanOperasi template=new MasterCariTemplateLaporanOperasi(null,false);
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public DlgAssesmentPraInduksi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No. Rawat","Nama Pasien","Kode Dokter Anestesi","Nama Dokter Anestesi",
                "Kode Petugas","Nama Petugas","Tanggal Pre Induksi",
                "Tempat","Keadaan Umum",
                "Kesadaran","TD", "Nadi","RR","Suhu",
                "Puasa","Pemeriksaan Lain", "Tambahan","Tanggal Masuk","Bangsal","Diagnosa","DPJP Ranap"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 21; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(150);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(150);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(150);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(150);
            }else if(i==12){
                column.setPreferredWidth(150);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(150);
            }else if(i==15){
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
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

//        ETT.setDocument(new batasInput((byte)2).getOnlyAngka(ETT));
//        CVL.setDocument(new batasInput((byte)2).getOnlyAngka(CVL));
//        IVL.setDocument(new batasInput((byte)2).getOnlyAngka(IVL));
//        UC.setDocument(new batasInput((byte)2).getOnlyAngka(UC));
//        VAP.setDocument(new batasInput((byte)2).getOnlyAngka(VAP));
//        IAD.setDocument(new batasInput((byte)2).getOnlyAngka(IAD));
//        PLEB.setDocument(new batasInput((byte)2).getOnlyAngka(PLEB));
//        ISK.setDocument(new batasInput((byte)2).getOnlyAngka(ISK));
//        ILO.setDocument(new batasInput((byte)2).getOnlyAngka(ILO));
//        Sputum.setDocument(new batasInput((int)200).getKata(Sputum));
//        Darah.setDocument(new batasInput((int)200).getKata(Darah));
//        Urine.setDocument(new batasInput((int)200).getKata(Urine));
//        Antibiotik.setDocument(new batasInput((int)200).getKata(Antibiotik));;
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
        
        ChkInput.setSelected(false);
        isForm();
        
        template.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(template.getTable().getSelectedRow()!= -1){  
                    bangsal.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),2).toString());
                    Diagnosa.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),3).toString());
                    Tempat.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),4).toString());
//                    DikirimPA.setSelectedItem(template.getTable().getValueAt(template.getTable().getSelectedRow(),5).toString());
                    tambahan.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),6).toString());
                    tambahan.requestFocus();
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
                    dpjpAnestesi.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    nm_dpjp.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    dpjpAnestesi.requestFocus();               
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
                    kdPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    nmPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                    kdPetugas.requestFocus();  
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
        MnPenilaianMedis = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel29 = new widget.Label();
        TglCari = new widget.Tanggal();
        jLabel30 = new widget.Label();
        TglCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll1 = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollPane1 = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        label11 = new widget.Label();
        jLabel3 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        label12 = new widget.Label();
        tgl2 = new widget.Tanggal();
        bangsal = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel11 = new widget.Label();
        Diagnosa = new widget.TextBox();
        jLabel8 = new widget.Label();
        Tempat = new widget.TextBox();
        jLabel9 = new widget.Label();
        scrollPane2 = new widget.ScrollPane();
        tambahan = new widget.TextArea();
        btnPetugas = new widget.Button();
        Kesadaran = new widget.TextBox();
        jLabel13 = new widget.Label();
        Keadaan = new widget.TextBox();
        jLabel14 = new widget.Label();
        jLabel15 = new widget.Label();
        scrollPane3 = new widget.ScrollPane();
        hasilPemeriksaan = new widget.TextArea();
        jLabel16 = new widget.Label();
        DPJPRanap = new widget.TextBox();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        nmDPJPRanap = new widget.TextBox();
        jLabel17 = new widget.Label();
        jLabel18 = new widget.Label();
        nadi = new widget.TextBox();
        jLabel19 = new widget.Label();
        jLabel20 = new widget.Label();
        jLabel21 = new widget.Label();
        rr = new widget.TextBox();
        jLabel22 = new widget.Label();
        jLabel23 = new widget.Label();
        suhu = new widget.TextBox();
        jLabel24 = new widget.Label();
        td = new widget.TextBox();
        jLabel25 = new widget.Label();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel26 = new widget.Label();
        jLabel27 = new widget.Label();
        dpjpAnestesi = new widget.TextBox();
        nm_dpjp = new widget.TextBox();
        jLabel28 = new widget.Label();
        kdPetugas = new widget.TextBox();
        nmPetugas = new widget.TextBox();
        btnDPJP = new widget.Button();
        tglMasuk = new widget.TextBox();
        JamPuasa = new widget.ComboBox();
        MenitPuasa = new widget.ComboBox();
        DetikPuasa = new widget.ComboBox();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianMedis.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianMedis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianMedis.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianMedis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianMedis.setText("Laporan Penilaian Pra Induksi");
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Assesment Pra Induksi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        jLabel29.setText("Tanggal : ");
        jLabel29.setName("jLabel29"); // NOI18N
        jLabel29.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel29);

        TglCari.setDisplayFormat("dd-MM-yyyy");
        TglCari.setName("TglCari"); // NOI18N
        TglCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TglCari);

        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setText("s.d.");
        jLabel30.setName("jLabel30"); // NOI18N
        jLabel30.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel30);

        TglCari2.setForeground(new java.awt.Color(50, 70, 50));
        TglCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "18-03-2024" }));
        TglCari2.setDisplayFormat("dd-MM-yyyy");
        TglCari2.setName("TglCari2"); // NOI18N
        TglCari2.setOpaque(false);
        TglCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(TglCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(200, 23));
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

        BtnAll1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll1.setMnemonic('3');
        BtnAll1.setToolTipText("Alt+3");
        BtnAll1.setName("BtnAll1"); // NOI18N
        BtnAll1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAll1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAll1ActionPerformed(evt);
            }
        });
        BtnAll1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAll1KeyPressed(evt);
            }
        });
        panelGlass9.add(BtnAll1);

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

        FormInput.setBackground(new java.awt.Color(204, 255, 255));
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 600));
        FormInput.setLayout(null);

        label11.setText("Tanggal Masuk :  ");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(-10, 40, 150, 23);

        jLabel3.setText("No.Rawat :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(0, 10, 81, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(84, 10, 180, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(265, 10, 535, 23);

        label12.setText("Tanggal :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label12);
        label12.setBounds(30, 150, 101, 23);

        tgl2.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        tgl2.setName("tgl2"); // NOI18N
        tgl2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tgl2KeyPressed(evt);
            }
        });
        FormInput.add(tgl2);
        tgl2.setBounds(140, 150, 150, 23);

        bangsal.setEditable(false);
        bangsal.setHighlighter(null);
        bangsal.setName("bangsal"); // NOI18N
        bangsal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                bangsalKeyPressed(evt);
            }
        });
        FormInput.add(bangsal);
        bangsal.setBounds(140, 70, 230, 23);

        jLabel10.setText("DPJP Anestesi :   ");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 120, 140, 23);

        jLabel11.setText("Diagnosa :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(380, 40, 100, 23);

        Diagnosa.setEditable(false);
        Diagnosa.setHighlighter(null);
        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        FormInput.add(Diagnosa);
        Diagnosa.setBounds(490, 40, 310, 23);

        jLabel8.setText("Tempat :     ");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(430, 150, 160, 23);

        Tempat.setHighlighter(null);
        Tempat.setName("Tempat"); // NOI18N
        Tempat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TempatKeyPressed(evt);
            }
        });
        FormInput.add(Tempat);
        Tempat.setBounds(580, 150, 280, 23);

        jLabel9.setText("Tanda Vital : ");
        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(-10, 180, 110, 23);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane2.setName("scrollPane2"); // NOI18N

        tambahan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tambahan.setColumns(20);
        tambahan.setRows(5);
        tambahan.setName("tambahan"); // NOI18N
        scrollPane2.setViewportView(tambahan);

        FormInput.add(scrollPane2);
        scrollPane2.setBounds(50, 500, 750, 70);

        btnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPetugas.setMnemonic('2');
        btnPetugas.setToolTipText("Alt+2");
        btnPetugas.setName("btnPetugas"); // NOI18N
        btnPetugas.setPreferredSize(new java.awt.Dimension(28, 23));
        btnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPetugasActionPerformed(evt);
            }
        });
        FormInput.add(btnPetugas);
        btnPetugas.setBounds(860, 120, 28, 23);

        Kesadaran.setHighlighter(null);
        Kesadaran.setName("Kesadaran"); // NOI18N
        Kesadaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesadaranKeyPressed(evt);
            }
        });
        FormInput.add(Kesadaran);
        Kesadaran.setBounds(220, 240, 380, 23);

        jLabel13.setText("Kesadaran / Glasgow Comma Scale : ");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(-20, 240, 240, 23);

        Keadaan.setHighlighter(null);
        Keadaan.setName("Keadaan"); // NOI18N
        Keadaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeadaanKeyPressed(evt);
            }
        });
        FormInput.add(Keadaan);
        Keadaan.setBounds(130, 210, 470, 23);

        jLabel14.setText("Keadaan Umum :  ");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(-20, 210, 150, 23);

        jLabel15.setText("Tahan makan dan atau minum ( Puasa ) mulai : jam ");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(0, 310, 290, 23);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        hasilPemeriksaan.setColumns(20);
        hasilPemeriksaan.setRows(5);
        hasilPemeriksaan.setName("hasilPemeriksaan"); // NOI18N
        scrollPane3.setViewportView(hasilPemeriksaan);

        FormInput.add(scrollPane3);
        scrollPane3.setBounds(50, 370, 750, 70);

        jLabel16.setText("DPJP :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(380, 70, 100, 23);

        DPJPRanap.setEditable(false);
        DPJPRanap.setHighlighter(null);
        DPJPRanap.setName("DPJPRanap"); // NOI18N
        DPJPRanap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DPJPRanapKeyPressed(evt);
            }
        });
        FormInput.add(DPJPRanap);
        DPJPRanap.setBounds(490, 70, 80, 23);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 101, 750, 3);

        jSeparator4.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator4.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator4.setName("jSeparator4"); // NOI18N
        FormInput.add(jSeparator4);
        jSeparator4.setBounds(0, 101, 750, 3);

        nmDPJPRanap.setEditable(false);
        nmDPJPRanap.setHighlighter(null);
        nmDPJPRanap.setName("nmDPJPRanap"); // NOI18N
        nmDPJPRanap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nmDPJPRanapKeyPressed(evt);
            }
        });
        FormInput.add(nmDPJPRanap);
        nmDPJPRanap.setBounds(580, 70, 220, 23);

        jLabel17.setText("x/menit");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(390, 270, 40, 23);

        jLabel18.setText("Nadi : ");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(230, 270, 60, 23);

        nadi.setHighlighter(null);
        nadi.setName("nadi"); // NOI18N
        nadi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nadiKeyPressed(evt);
            }
        });
        FormInput.add(nadi);
        nadi.setBounds(290, 270, 100, 23);

        jLabel19.setText("Keterangan Tambahan :");
        jLabel19.setName("jLabel19"); // NOI18N
        FormInput.add(jLabel19);
        jLabel19.setBounds(-20, 470, 180, 23);

        jLabel20.setText("mmHg");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(170, 270, 40, 23);

        jLabel21.setText("RR : ");
        jLabel21.setName("jLabel21"); // NOI18N
        FormInput.add(jLabel21);
        jLabel21.setBounds(440, 270, 60, 23);

        rr.setHighlighter(null);
        rr.setName("rr"); // NOI18N
        rr.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                rrKeyPressed(evt);
            }
        });
        FormInput.add(rr);
        rr.setBounds(500, 270, 100, 23);

        jLabel22.setText("x/menit");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(600, 270, 40, 23);

        jLabel23.setText("Suhu : ");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(660, 270, 60, 23);

        suhu.setHighlighter(null);
        suhu.setName("suhu"); // NOI18N
        suhu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                suhuKeyPressed(evt);
            }
        });
        FormInput.add(suhu);
        suhu.setBounds(720, 270, 100, 23);

        jLabel24.setText("C");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(820, 270, 10, 23);

        td.setHighlighter(null);
        td.setName("td"); // NOI18N
        td.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tdKeyPressed(evt);
            }
        });
        FormInput.add(td);
        td.setBounds(70, 270, 100, 23);

        jLabel25.setText("TD : ");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(-20, 270, 90, 23);

        jSeparator5.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator5.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator5.setName("jSeparator5"); // NOI18N
        FormInput.add(jSeparator5);
        jSeparator5.setBounds(0, 460, 750, 3);

        jSeparator6.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator6.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator6.setName("jSeparator6"); // NOI18N
        FormInput.add(jSeparator6);
        jSeparator6.setBounds(0, 460, 750, 3);

        jLabel26.setText("Hasil Pemeriksaan Lain : ");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(-20, 340, 180, 23);

        jLabel27.setText("Bangsal :  ");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(0, 70, 140, 23);

        dpjpAnestesi.setHighlighter(null);
        dpjpAnestesi.setName("dpjpAnestesi"); // NOI18N
        dpjpAnestesi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                dpjpAnestesiKeyPressed(evt);
            }
        });
        FormInput.add(dpjpAnestesi);
        dpjpAnestesi.setBounds(140, 120, 80, 23);

        nm_dpjp.setHighlighter(null);
        nm_dpjp.setName("nm_dpjp"); // NOI18N
        nm_dpjp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nm_dpjpKeyPressed(evt);
            }
        });
        FormInput.add(nm_dpjp);
        nm_dpjp.setBounds(220, 120, 200, 23);

        jLabel28.setText("Perawat Anestesi : ");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(440, 120, 140, 23);

        kdPetugas.setHighlighter(null);
        kdPetugas.setName("kdPetugas"); // NOI18N
        kdPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdPetugasKeyPressed(evt);
            }
        });
        FormInput.add(kdPetugas);
        kdPetugas.setBounds(580, 120, 80, 23);

        nmPetugas.setHighlighter(null);
        nmPetugas.setName("nmPetugas"); // NOI18N
        nmPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nmPetugasKeyPressed(evt);
            }
        });
        FormInput.add(nmPetugas);
        nmPetugas.setBounds(660, 120, 200, 23);

        btnDPJP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnDPJP.setMnemonic('2');
        btnDPJP.setToolTipText("Alt+2");
        btnDPJP.setName("btnDPJP"); // NOI18N
        btnDPJP.setPreferredSize(new java.awt.Dimension(28, 23));
        btnDPJP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDPJPActionPerformed(evt);
            }
        });
        FormInput.add(btnDPJP);
        btnDPJP.setBounds(420, 120, 28, 23);

        tglMasuk.setEditable(false);
        tglMasuk.setHighlighter(null);
        tglMasuk.setName("tglMasuk"); // NOI18N
        tglMasuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tglMasukKeyPressed(evt);
            }
        });
        FormInput.add(tglMasuk);
        tglMasuk.setBounds(140, 40, 120, 23);

        JamPuasa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        JamPuasa.setName("JamPuasa"); // NOI18N
        JamPuasa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamPuasaKeyPressed(evt);
            }
        });
        FormInput.add(JamPuasa);
        JamPuasa.setBounds(300, 310, 62, 23);

        MenitPuasa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        MenitPuasa.setName("MenitPuasa"); // NOI18N
        MenitPuasa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenitPuasaActionPerformed(evt);
            }
        });
        MenitPuasa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitPuasaKeyPressed(evt);
            }
        });
        FormInput.add(MenitPuasa);
        MenitPuasa.setBounds(370, 310, 62, 23);

        DetikPuasa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        DetikPuasa.setName("DetikPuasa"); // NOI18N
        DetikPuasa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikPuasaKeyPressed(evt);
            }
        });
        FormInput.add(DetikPuasa);
        DetikPuasa.setBounds(440, 310, 62, 23);

        scrollPane1.setViewportView(FormInput);

        PanelInput.add(scrollPane1, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        } else{
            
            if(Sequel.menyimpantf2("assesment_pra_induksi","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","laporan operasi",18,new String[]{
                    TNoRw.getText(),dpjpAnestesi.getText(),kdPetugas.getText(),
                    Valid.SetTgl(tgl2.getSelectedItem()+"")+" "+tgl2.getSelectedItem().toString().substring(11,19),Tempat.getText(),
                    Keadaan.getText(),Kesadaran.getText(),td.getText(),nadi.getText(),rr.getText(),suhu.getText(),
                    JamPuasa.getSelectedItem()+":"+MenitPuasa.getSelectedItem()+":"+DetikPuasa.getSelectedItem(),
                    hasilPemeriksaan.getText(),tambahan.getText(),tglMasuk.getText(),bangsal.getText(),Diagnosa.getText(),DPJPRanap.getText()
                })==true){
                    JOptionPane.showMessageDialog(null, "Data berhasil tersimpan...");
                    tampil();
                    emptTeks();
            } else {
                JOptionPane.showMessageDialog(null, "Data gagal tersimpan...");
            }  
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
//            Valid.pindah(evt,Antibiotik,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            if(Sequel.queryu2tf("delete from assesment_pra_induksi where tanggal=? and no_rawat=?",2,new String[]{
                tbObat.getValueAt(tbObat.getSelectedRow(),6).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            })==true){
                tampil();
                emptTeks();
            }else{
                JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
            }
        }            
            
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
//            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else{         
            Sequel.mengedit("assesment_pra_induksi","tanggal=? and no_rawat=?","no_rawat=?,dpjp_anestesi=?,perawat_anestesi=?,tanggal=?,tempat=?,keadaan_umum=?,kesadaran=?,td=?,nadi=?,rr=?,suhu=?,"
                    + "puasa=?,pemeriksaan_lain=?,tambahan=?",16,new String[]{
                        TNoRw.getText(),dpjpAnestesi.getText(),kdPetugas.getText(),
                        Valid.SetTgl(tgl2.getSelectedItem()+"")+" "+tgl2.getSelectedItem().toString().substring(11,19),Tempat.getText(),
                        Keadaan.getText(),Kesadaran.getText(),td.getText(),
                        nadi.getText(),rr.getText(),suhu.getText(),
                        JamPuasa.getSelectedItem()+":"+MenitPuasa.getSelectedItem()+":"+DetikPuasa.getSelectedItem(),
                        hasilPemeriksaan.getText(),tambahan.getText(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),6).toString(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            });
            if(tabMode.getRowCount()!=0){tampil();}
            emptTeks();
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
//            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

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
            Valid.pindah(evt, TCari, BtnAll1);
        }
}//GEN-LAST:event_BtnCariKeyPressed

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
//        isPsien();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select concat(pasien.no_rkm_medis,', ',pasien.nm_pasien) from reg_periksa inner join pasien "+
                " on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where reg_periksa.no_rawat=? ",TPasien,TNoRw.getText());
        }else{
            //            Valid.pindah(evt,TCari,kdoperator1);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void tgl2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tgl2KeyPressed
        //        Valid.pindah(evt,kdonloop5,PreOp);
    }//GEN-LAST:event_tgl2KeyPressed

    private void bangsalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_bangsalKeyPressed
        Valid.pindah(evt,tgl2,Diagnosa);
    }//GEN-LAST:event_bangsalKeyPressed

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        Valid.pindah(evt,bangsal,Tempat);
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void TempatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TempatKeyPressed
//        Valid.pindah(evt,PostOp,DikirimPA);
    }//GEN-LAST:event_TempatKeyPressed

    private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPetugasActionPerformed
        petugas.emptTeks();
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setVisible(true);
    }//GEN-LAST:event_btnPetugasActionPerformed

    private void KesadaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesadaranKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KesadaranKeyPressed

    private void KeadaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeadaanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KeadaanKeyPressed

    private void BtnAll1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAll1ActionPerformed
        TCari.setText("");
        tampil();
    }//GEN-LAST:event_BtnAll1ActionPerformed

    private void BtnAll1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAll1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            tampil();
        }else{
            Valid.pindah(evt, BtnCari,TCari);
        }
    }//GEN-LAST:event_BtnAll1KeyPressed

    private void DPJPRanapKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DPJPRanapKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DPJPRanapKeyPressed

    private void nmDPJPRanapKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nmDPJPRanapKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nmDPJPRanapKeyPressed

    private void nadiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nadiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nadiKeyPressed

    private void rrKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rrKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_rrKeyPressed

    private void suhuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_suhuKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_suhuKeyPressed

    private void tdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tdKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tdKeyPressed

    private void dpjpAnestesiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_dpjpAnestesiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_dpjpAnestesiKeyPressed

    private void nm_dpjpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nm_dpjpKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nm_dpjpKeyPressed

    private void kdPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdPetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kdPetugasKeyPressed

    private void nmPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nmPetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nmPetugasKeyPressed

    private void btnDPJPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDPJPActionPerformed
        // TODO add your handling code here:
        dokter.emptTeks();
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setVisible(true);
    }//GEN-LAST:event_btnDPJPActionPerformed

    private void MnPenilaianMedisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianMedisActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
//            param.put("tglmasuk",tglMasuk.getText());
//            param.put("dpjpRanap",Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            param.put("dpjp",Sequel.cariIsi("select dokter.nm_dokter from dokter where dokter.kd_dokter=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()));
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),2).toString():finger)+"\n"+tgl2.getSelectedItem()); 
            finger2=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"\nID "+(finger2.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),4).toString():finger2)+"\n"+tgl2.getSelectedItem()); 
            Valid.MyReportqry("rptAssPraInduksi.jasper","report","::[ Assesment Pra Induksi ]::",
                    "SELECT " +
                "  assesment_pra_induksi.no_rawat, " +
                "  pasien.nm_pasien, " +            
                "  assesment_pra_induksi.dpjp_anestesi, " +
                "  dokter.nm_dokter, "+
                "  assesment_pra_induksi.perawat_anestesi, " +
                "  petugas.nama, "+
                "  assesment_pra_induksi.tanggal, " +
                "  assesment_pra_induksi.tempat, " +
                "  assesment_pra_induksi.keadaan_umum, " +
                "  assesment_pra_induksi.kesadaran, " +
                "  assesment_pra_induksi.td, " +
                "  assesment_pra_induksi.nadi, " +
                "  assesment_pra_induksi.rr, " +
                "  assesment_pra_induksi.suhu, " +
                "  assesment_pra_induksi.puasa, " +
                "  assesment_pra_induksi.pemeriksaan_lain, " +
                "  assesment_pra_induksi.tambahan, " +
                "  assesment_pra_induksi.tgl_masuk, " +
                "  assesment_pra_induksi.bangsal, " +
                "  assesment_pra_induksi.diagnosa, " +
                "  assesment_pra_induksi.dpjp_ranap " +
                "FROM assesment_pra_induksi INNER JOIN reg_periksa ON reg_periksa.no_rawat = assesment_pra_induksi.no_rawat  " +
                "INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis  " +
                "INNER JOIN dokter ON dokter.kd_dokter = assesment_pra_induksi.dpjp_anestesi  " +
                "INNER JOIN petugas ON petugas.nip = assesment_pra_induksi.perawat_anestesi "+
//                    "where assesment_pra_induksi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' ",param);
            "where assesment_pra_induksi.tanggal='"+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"' and assesment_pra_induksi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' ",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void TglCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglCariKeyPressed
        //        Valid.pindah(evt, Tgl1,kdmem);
    }//GEN-LAST:event_TglCariKeyPressed

    private void tglMasukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tglMasukKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tglMasukKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
    }//GEN-LAST:event_BtnBatalKeyPressed

    private void JamPuasaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamPuasaKeyPressed
        //        Valid.pindah(evt,DTPTgl,MenitMulai);
    }//GEN-LAST:event_JamPuasaKeyPressed

    private void MenitPuasaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenitPuasaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MenitPuasaActionPerformed

    private void MenitPuasaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitPuasaKeyPressed
        Valid.pindah(evt,JamPuasa,DetikPuasa);
    }//GEN-LAST:event_MenitPuasaKeyPressed

    private void DetikPuasaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikPuasaKeyPressed
        //        Valid.pindah(evt,MenitMulai,JamSelesai);
    }//GEN-LAST:event_DetikPuasaKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgAssesmentPraInduksi dialog = new DlgAssesmentPraInduksi(new javax.swing.JFrame(), true);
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
    private widget.Button BtnAll1;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.TextBox DPJPRanap;
    private widget.ComboBox DetikPuasa;
    private widget.TextBox Diagnosa;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox JamPuasa;
    private widget.TextBox Keadaan;
    private widget.TextBox Kesadaran;
    private widget.Label LCount;
    private widget.ComboBox MenitPuasa;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TextBox Tempat;
    private widget.Tanggal TglCari;
    private widget.Tanggal TglCari2;
    private widget.TextBox bangsal;
    private widget.Button btnDPJP;
    private widget.Button btnPetugas;
    private widget.TextBox dpjpAnestesi;
    private widget.TextArea hasilPemeriksaan;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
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
    private widget.Label jLabel30;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private widget.TextBox kdPetugas;
    private widget.Label label11;
    private widget.Label label12;
    private widget.TextBox nadi;
    private widget.TextBox nmDPJPRanap;
    private widget.TextBox nmPetugas;
    private widget.TextBox nm_dpjp;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.TextBox rr;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.TextBox suhu;
    private widget.TextArea tambahan;
    private widget.Table tbObat;
    private widget.TextBox td;
    private widget.Tanggal tgl2;
    private widget.TextBox tglMasuk;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                    "SELECT " +
                "  assesment_pra_induksi.no_rawat, " +
                "  pasien.nm_pasien, " +            
                "  assesment_pra_induksi.dpjp_anestesi, " +
                "  dokter.nm_dokter, "+
                "  assesment_pra_induksi.perawat_anestesi, " +
                "  petugas.nama, "+
                "  assesment_pra_induksi.tanggal, " +
                "  assesment_pra_induksi.tempat, " +
                "  assesment_pra_induksi.keadaan_umum, " +
                "  assesment_pra_induksi.kesadaran, " +
                "  assesment_pra_induksi.td, " +
                "  assesment_pra_induksi.nadi, " +
                "  assesment_pra_induksi.rr, " +
                "  assesment_pra_induksi.suhu, " +
                "  assesment_pra_induksi.puasa, " +
                "  assesment_pra_induksi.pemeriksaan_lain, " +
                "  assesment_pra_induksi.tambahan, " +
                "  assesment_pra_induksi.tgl_masuk, " +
                "  assesment_pra_induksi.bangsal, " +
                "  assesment_pra_induksi.diagnosa, " +
                "  assesment_pra_induksi.dpjp_ranap " +
                "FROM assesment_pra_induksi INNER JOIN reg_periksa ON reg_periksa.no_rawat = assesment_pra_induksi.no_rawat  " +
                "INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis  " +
                "INNER JOIN dokter ON dokter.kd_dokter = assesment_pra_induksi.dpjp_anestesi  " +
                "INNER JOIN petugas ON petugas.nip = assesment_pra_induksi.perawat_anestesi " +
                "where assesment_pra_induksi.no_rawat like ? and assesment_pra_induksi.tanggal between ? and ? ");
            try {
                ps.setString(1,"%"+TCari.getText()+"%");
                ps.setString(2,Valid.SetTgl(TglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(3,Valid.SetTgl(TglCari2.getSelectedItem()+"")+" 23:59:59");
//                ps.setString(3,"%"+Valid.SetTgl(TglCari2.getSelectedItem()+"")+"%");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("dpjp_anestesi"),rs.getString("nm_dokter"),
                        rs.getString("perawat_anestesi"),rs.getString("nama"),rs.getString("tanggal"),
                        rs.getString("tempat"),rs.getString("keadaan_umum"),
                        rs.getString("kesadaran"),rs.getString("td"),rs.getString("nadi"),
                        rs.getString("rr"),rs.getString("suhu"),
                        rs.getString("puasa"),rs.getString("pemeriksaan_lain"),
                        rs.getString("tambahan"),
                        rs.getString("tgl_masuk"),
                        rs.getString("bangsal"),
                        rs.getString("diagnosa"),
                        rs.getString("dpjp_ranap")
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
        int b=tabMode.getRowCount();
        LCount.setText(""+b);
    }

    public void emptTeks() {
        tgl2.requestFocus();
        dpjpAnestesi.setText("");
        nm_dpjp.setText("");
        kdPetugas.setText("");
        nmPetugas.setText("");
        Tempat.setText("");
        Keadaan.setText("");
        Kesadaran.setText("");
        td.setText("");
        nadi.setText("");
        rr.setText("");
        suhu.setText("");
        JamPuasa.setSelectedItem("00");
        MenitPuasa.setSelectedItem("00");
        DetikPuasa.setSelectedItem("00");
        hasilPemeriksaan.setText("");
        tambahan.setText("");
        tgl2.setDate(new Date());
    }

   

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
//            String bngsl = (Sequel.cariIsi("SELECT status_lanjut FROM reg_periksa where no_rawat=? ",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
//            if (bngsl.equals("Ranap")){
//                Sequel.cariIsi("select nm_bangsal from bangsal inner join kamar inner join kamar_inap on bangsal.kd_bangsal=kamar.kd_bangsal "+
//                    " and kamar_inap.kd_kamar=kamar.kd_kamar where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1 ",bangsal,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//                Sequel.cariIsi("SELECT IFNULL(CONCAT(diagnosa_pasien.kd_penyakit,' ', penyakit.nm_penyakit), '-') AS diagnosa FROM "
//                + "diagnosa_pasien INNER JOIN penyakit ON penyakit.kd_penyakit = diagnosa_pasien.kd_penyakit "
//                + "where diagnosa_pasien.no_rawat=? and diagnosa_pasien.status = 'Ranap' and diagnosa_pasien.prioritas = '1' ",Diagnosa,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//                Sequel.cariIsi2("select dpjp_ranap.kd_dokter, dokter.nm_dokter from dpjp_ranap inner join dokter "+
//                    "on dpjp_ranap.kd_dokter=dokter.kd_dokter where dpjp_ranap.no_rawat=? order by dpjp_ranap.no_rawat asc limit 1 ",DPJPRanap,nmDPJPRanap,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//            } else if (bngsl.equals("Ralan")){
//                Sequel.cariIsi("SELECT poliklinik.nm_poli from reg_periksa inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli "
//                + "where reg_periksa.no_rawat=? ",bangsal,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//                Sequel.cariIsi("SELECT IFNULL(CONCAT(diagnosa_pasien.kd_penyakit,' ', penyakit.nm_penyakit), '-') AS diagnosa FROM "
//                + "diagnosa_pasien INNER JOIN penyakit ON penyakit.kd_penyakit = diagnosa_pasien.kd_penyakit "
//                + "where diagnosa_pasien.no_rawat=? and diagnosa_pasien.status = 'Ralan' and diagnosa_pasien.prioritas = '1' ",Diagnosa,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//                Sequel.cariIsi2("select reg_periksa.kd_dokter, dokter.nm_dokter from reg_periksa inner join dokter "+
//                    "on reg_periksa.kd_dokter=dokter.kd_dokter where reg_periksa.no_rawat=? order by reg_periksa.no_rawat asc limit 1 ",DPJPRanap,nmDPJPRanap,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//            }
            
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            dpjpAnestesi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            nm_dpjp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            kdPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            nmPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Valid.SetTgl2(tgl2,tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Tempat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            Keadaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            Kesadaran.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            td.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            nadi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            rr.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            suhu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());

            JamPuasa.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString().substring(0,2));
            MenitPuasa.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString().substring(3,5));
            DetikPuasa.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString().substring(6,8));
            
            hasilPemeriksaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            tambahan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            tglMasuk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            bangsal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            Diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            DPJPRanap.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            String nm_dpjp = (Sequel.cariIsi("SELECT nm_dokter FROM dokter where kd_dokter=? ",tbObat.getValueAt(tbObat.getSelectedRow(),20).toString()));
            nmDPJPRanap.setText(nm_dpjp);
        }
    }

    private void isRawat() {
//         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw.getText()+"' ",TNoRM);
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,reg_periksa.status_lanjut,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TglCari.setDate(rs.getDate("tgl_registrasi"));
                    tglMasuk.setText(rs.getString("tgl_registrasi"));
                    if (rs.getString("status_lanjut").equals("Ranap")){
                        Sequel.cariIsi2("select dpjp_ranap.kd_dokter, dokter.nm_dokter from dpjp_ranap inner join dokter "+
                            "on dpjp_ranap.kd_dokter=dokter.kd_dokter where dpjp_ranap.no_rawat=? order by dpjp_ranap.no_rawat asc limit 1 ",DPJPRanap,nmDPJPRanap,TNoRw.getText());
                    } else if (rs.getString("status_lanjut").equals("Ralan")){
                        Sequel.cariIsi2("select reg_periksa.kd_dokter, dokter.nm_dokter from reg_periksa inner join dokter "+
                            "on reg_periksa.kd_dokter=dokter.kd_dokter where reg_periksa.no_rawat=? order by reg_periksa.no_rawat asc limit 1 ",DPJPRanap,nmDPJPRanap,TNoRw.getText());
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

    private void isPsien() {
//        Sequel.cariIsi("select operasi.tgl_operasi from operasi where operasi.no_rawat='"+TNoRw.getText()+"' ",tgl);
    }
    
    public void setNoRm(String norwt, Date tgl1, Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
//        DTPCari1.setDate(tgl1);
//        DTPCari2.setDate(tgl2);
        isRawat();
        isPsien();              
        ChkInput.setSelected(true);
        isForm();
        norawatibu=Sequel.cariIsi("select ranap_gabung.no_rawat from ranap_gabung where ranap_gabung.no_rawat2=?",TNoRw.getText());
//        if(!norawatibu.equals("")){
//            Kamar.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",norawatibu));
//        }else{
//            Kamar.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",TNoRw.getText()));
//        }
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            scrollPane1.setPreferredSize(new Dimension(WIDTH,360));
            scrollPane1.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            scrollPane1.setPreferredSize(new Dimension(WIDTH,10));
            scrollPane1.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenilaian_pre_operasi());
        BtnHapus.setEnabled(akses.getpenilaian_pre_operasi());
        BtnEdit.setEnabled(akses.getpenilaian_pre_operasi());
//        BtnPrint.setEnabled(akses.getdata_HAIs());
    }
    
//    public void tanggal(String tanggal){
//        mulai=tanggal;
//        tglMasuk.setText(tanggal);
//    }
    
    public void setNoRm(String norm,String nama,String lokpas,String diagnosa){
        TNoRw.setText(norm);
        TCari.setText(norm);
        TPasien.setText(nama);
        bangsal.setText(lokpas);
        Diagnosa.setText(diagnosa);

        Sequel.cariIsi("select tgl_registrasi from reg_periksa where no_rawat=? ",tglMasuk,norm);
        // Mengonversi string menjadi objek tanggal
        try{
            Date tanggal = new SimpleDateFormat("yyyy-MM-dd").parse(tglMasuk.getText());

            // Mengatur tanggal pada komponen TglCari
            TglCari.setDate(tanggal);
        }catch (ParseException e){
            e.printStackTrace();
        }
        
        String bngsl = (Sequel.cariIsi("SELECT status_lanjut FROM reg_periksa where no_rawat=? ",norm));
            if (bngsl.equals("Ranap")){
                Sequel.cariIsi2("select dpjp_ranap.kd_dokter, dokter.nm_dokter from dpjp_ranap inner join dokter "+
                    "on dpjp_ranap.kd_dokter=dokter.kd_dokter where dpjp_ranap.no_rawat=? order by dpjp_ranap.no_rawat asc limit 1 ",DPJPRanap,nmDPJPRanap,norm);
            } else if (bngsl.equals("Ralan")){
                Sequel.cariIsi2("select reg_periksa.kd_dokter, dokter.nm_dokter from reg_periksa inner join dokter "+
                    "on reg_periksa.kd_dokter=dokter.kd_dokter where reg_periksa.no_rawat=? order by reg_periksa.no_rawat asc limit 1 ",DPJPRanap,nmDPJPRanap,norm);
            }

        tampil();
    }

   
}
