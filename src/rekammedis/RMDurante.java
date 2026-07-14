package rekammedis;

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
import java.awt.image.BufferedImage;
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
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;
import simrskhanza.DlgKamarInap;
import simrskhanza.DlgRujuk;

/**
 *
 * @author dosen
 */
public class RMDurante extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private PanelDurante panelDurante=new PanelDurante();
    private PanelDurante2 panelDurante2=new PanelDurante2();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,gejala1=0,gejala2=0,gejala3=0,resiko1=0,resiko2a=0,resiko2b=0,resiko2c=0,resiko2d=0,resiko2e=0,gejala=0,resiko=0;
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private String finger="";
    

    /** Creates new form DlgPemberianInfus
     * @param parent
     * @param modal */
    public RMDurante(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
//        PanelDurante panelDurante = new PanelDurante();
        panelDurante.setPreferredSize(new Dimension(200, 80));

        scrollPane7.setViewportView(panelDurante);
        
        rbX.addActionListener(e -> pilihSimbol());
        rbO.addActionListener(e -> pilihSimbol());
        rbT.addActionListener(e -> pilihSimbol());
        rbMinus.addActionListener(e -> pilihSimbol());
        rbTitik.addActionListener(e -> pilihSimbol());
        rbPanah.addActionListener(e -> pilihSimbol());
        
//        PanelDurante2 panelDurante2 = new PanelDurante2();
        panelDurante2.setPreferredSize(new Dimension(200, 80));

        scrollPane5.setViewportView(panelDurante2);
        
//        rbX.addActionListener(e -> panelDurante2.setSimbolAktif("X"));
//        rbO.addActionListener(e -> panelDurante2.setSimbolAktif("O"));
//        rbT.addActionListener(e -> panelDurante2.setSimbolAktif("T"));
//        rbMinus.addActionListener(e -> panelDurante2.setSimbolAktif("-"));
//        rbTitik.addActionListener(e -> panelDurante2.setSimbolAktif("."));
//        rbPanah.addActionListener(e -> panelDurante2.setSimbolAktif("-><-"));

//        scrollPane6.setViewportView(panelDurante);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.Rawat","No.R.M.","Nama Pasien","Tgl.Anestesi","Jam Mulai","Jam Selesai","Lama Anestesi","Maintenance","Posisi Pasien","Keluar Darah","Keluar Urin",
                "Keluar Lain","Kode Dokter","Nama Dokter","Kode Petugas","Nama Petugas","Obat","Cairan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 18; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(120);
            }else if(i==4){
                column.setPreferredWidth(100);
            }else if(i==5){
                column.setPreferredWidth(100);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(170);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(90);
            }else if(i==10){
                column.setPreferredWidth(90);
            }else if(i==11){
                column.setPreferredWidth(90);
            }else if(i==12){
                column.setPreferredWidth(100);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(100);
            }else if(i==15){
                column.setPreferredWidth(150);
            }else if(i==16){
                column.setPreferredWidth(150);
            }else if(i==17){
                column.setPreferredWidth(150);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));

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
//        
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
                KdDokter.requestFocus();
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
                    KdPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                }  
                KdPetugas.requestFocus();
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
        MnCetakDeteksiDini = new javax.swing.JMenuItem();
        buttonGroup1 = new javax.swing.ButtonGroup();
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
        jLabel10 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass7 = new widget.panelisi();
        jLabel15 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel17 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        scrollPane5 = new widget.ScrollPane();
        scrollPane7 = new widget.ScrollPane();
        jLabel11 = new widget.Label();
        Obat1 = new widget.TextBox();
        jLabel12 = new widget.Label();
        Obat2 = new widget.TextBox();
        jLabel13 = new widget.Label();
        Obat3 = new widget.TextBox();
        jLabel14 = new widget.Label();
        jLabel16 = new widget.Label();
        Obat4 = new widget.TextBox();
        jLabel18 = new widget.Label();
        Obat5 = new widget.TextBox();
        jLabel19 = new widget.Label();
        Obat6 = new widget.TextBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        maintenance = new javax.swing.JTextArea();
        jLabel20 = new widget.Label();
        jLabel21 = new widget.Label();
        cmbPosisi = new widget.ComboBox();
        jLabel22 = new widget.Label();
        cairan1 = new widget.TextBox();
        cairan2 = new widget.TextBox();
        jLabel23 = new widget.Label();
        cairan3 = new widget.TextBox();
        jLabel24 = new widget.Label();
        jLabel25 = new widget.Label();
        cairan4 = new widget.TextBox();
        jLabel26 = new widget.Label();
        cairan5 = new widget.TextBox();
        jLabel27 = new widget.Label();
        cairan6 = new widget.TextBox();
        jLabel28 = new widget.Label();
        jLabel29 = new widget.Label();
        jLabel30 = new widget.Label();
        keluar_darah = new widget.TextBox();
        jLabel31 = new widget.Label();
        keluar_urin = new widget.TextBox();
        jLabel32 = new widget.Label();
        keluar_lain = new widget.TextBox();
        jLabel33 = new widget.Label();
        jLabel34 = new widget.Label();
        jLabel35 = new widget.Label();
        rbPanah = new widget.RadioButton();
        rbX = new widget.RadioButton();
        rbO = new widget.RadioButton();
        rbT = new widget.RadioButton();
        rbMinus = new widget.RadioButton();
        rbTitik = new widget.RadioButton();
        jLabel36 = new widget.Label();
        jLabel37 = new widget.Label();
        jLabel38 = new widget.Label();
        jLabel39 = new widget.Label();
        JamMulai = new widget.ComboBox();
        MenitMulai = new widget.ComboBox();
        DetikMulai = new widget.ComboBox();
        JamMulai1 = new widget.ComboBox();
        DetikMulai1 = new widget.ComboBox();
        MenitMulai1 = new widget.ComboBox();
        JamMulai2 = new widget.ComboBox();
        DetikMulai2 = new widget.ComboBox();
        MenitMulai2 = new widget.ComboBox();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        label14 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel40 = new widget.Label();
        jSeparator1 = new javax.swing.JSeparator();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        jSeparator2 = new javax.swing.JSeparator();
        label15 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnPetugas = new widget.Button();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnCetakDeteksiDini.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakDeteksiDini.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakDeteksiDini.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakDeteksiDini.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakDeteksiDini.setText("Cetak Form Deteksi Dini");
        MnCetakDeteksiDini.setName("MnCetakDeteksiDini"); // NOI18N
        MnCetakDeteksiDini.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakDeteksiDiniActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetakDeteksiDini);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Durante Anasthesi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbObat.setAutoCreateRowSorter(true);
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
        panelGlass8.setPreferredSize(new java.awt.Dimension(55, 55));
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

        jLabel10.setText("Record :");
        jLabel10.setName("jLabel10"); // NOI18N
        jLabel10.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass8.add(jLabel10);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(95, 23));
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

        jPanel3.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        panelGlass7.setName("panelGlass7"); // NOI18N
        panelGlass7.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel15.setText("Tgl.Masuk :");
        jLabel15.setName("jLabel15"); // NOI18N
        jLabel15.setPreferredSize(new java.awt.Dimension(63, 23));
        panelGlass7.add(jLabel15);

        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "18-02-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass7.add(DTPCari1);

        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("s.d");
        jLabel17.setName("jLabel17"); // NOI18N
        jLabel17.setPreferredSize(new java.awt.Dimension(24, 23));
        panelGlass7.add(jLabel17);

        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "18-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass7.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass7.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(360, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass7.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('7');
        BtnCari.setToolTipText("Alt+7");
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
        panelGlass7.add(BtnCari);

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
        panelGlass7.add(BtnAll);

        jPanel3.add(panelGlass7, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 306));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('M');
        ChkInput.setText(".: Input Data");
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

        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(830, 1163));
        FormInput.setLayout(null);

        scrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane5.setName("scrollPane5"); // NOI18N
        FormInput.add(scrollPane5);
        scrollPane5.setBounds(990, 120, 760, 800);

        scrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane7.setName("scrollPane7"); // NOI18N
        FormInput.add(scrollPane7);
        scrollPane7.setBounds(20, 120, 760, 800);

        jLabel11.setText("1.");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(40, 970, 60, 23);

        Obat1.setHighlighter(null);
        Obat1.setName("Obat1"); // NOI18N
        FormInput.add(Obat1);
        Obat1.setBounds(110, 970, 240, 23);

        jLabel12.setText("Lama Anasthesi :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(780, 600, 100, 23);

        Obat2.setHighlighter(null);
        Obat2.setName("Obat2"); // NOI18N
        FormInput.add(Obat2);
        Obat2.setBounds(110, 1000, 240, 23);

        jLabel13.setText("2.");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(40, 1000, 60, 23);

        Obat3.setHighlighter(null);
        Obat3.setName("Obat3"); // NOI18N
        FormInput.add(Obat3);
        Obat3.setBounds(110, 1030, 240, 23);

        jLabel14.setText("3.");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(40, 1030, 60, 23);

        jLabel16.setText("4.");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(40, 1060, 60, 23);

        Obat4.setHighlighter(null);
        Obat4.setName("Obat4"); // NOI18N
        FormInput.add(Obat4);
        Obat4.setBounds(110, 1060, 240, 23);

        jLabel18.setText("5.");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(40, 1090, 60, 23);

        Obat5.setHighlighter(null);
        Obat5.setName("Obat5"); // NOI18N
        FormInput.add(Obat5);
        Obat5.setBounds(110, 1090, 240, 23);

        jLabel19.setText("6.");
        jLabel19.setName("jLabel19"); // NOI18N
        FormInput.add(jLabel19);
        jLabel19.setBounds(40, 1120, 60, 23);

        Obat6.setHighlighter(null);
        Obat6.setName("Obat6"); // NOI18N
        FormInput.add(Obat6);
        Obat6.setBounds(110, 1120, 240, 23);

        jScrollPane1.setName("jScrollPane1"); // NOI18N

        maintenance.setColumns(20);
        maintenance.setRows(5);
        maintenance.setName("maintenance"); // NOI18N
        maintenance.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                maintenanceKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(maintenance);

        FormInput.add(jScrollPane1);
        jScrollPane1.setBounds(470, 970, 300, 100);

        jLabel20.setText("Obat :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(40, 940, 60, 23);

        jLabel21.setText("Maintenance :");
        jLabel21.setName("jLabel21"); // NOI18N
        FormInput.add(jLabel21);
        jLabel21.setBounds(440, 940, 80, 23);

        cmbPosisi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Terlentang", "Tengkurap", "Litnotomy", "Miring", "Duduk" }));
        cmbPosisi.setName("cmbPosisi"); // NOI18N
        FormInput.add(cmbPosisi);
        cmbPosisi.setBounds(1020, 970, 90, 20);

        jLabel22.setText("1.");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(1130, 970, 60, 23);

        cairan1.setHighlighter(null);
        cairan1.setName("cairan1"); // NOI18N
        FormInput.add(cairan1);
        cairan1.setBounds(1200, 970, 240, 23);

        cairan2.setHighlighter(null);
        cairan2.setName("cairan2"); // NOI18N
        FormInput.add(cairan2);
        cairan2.setBounds(1200, 1000, 240, 23);

        jLabel23.setText("2.");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(1130, 1000, 60, 23);

        cairan3.setHighlighter(null);
        cairan3.setName("cairan3"); // NOI18N
        FormInput.add(cairan3);
        cairan3.setBounds(1200, 1030, 240, 23);

        jLabel24.setText("3.");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(1130, 1030, 60, 23);

        jLabel25.setText("4.");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(1130, 1060, 60, 23);

        cairan4.setHighlighter(null);
        cairan4.setName("cairan4"); // NOI18N
        FormInput.add(cairan4);
        cairan4.setBounds(1200, 1060, 240, 23);

        jLabel26.setText("5.");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(1130, 1090, 60, 23);

        cairan5.setHighlighter(null);
        cairan5.setName("cairan5"); // NOI18N
        FormInput.add(cairan5);
        cairan5.setBounds(1200, 1090, 240, 23);

        jLabel27.setText("6.");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(1130, 1120, 60, 23);

        cairan6.setHighlighter(null);
        cairan6.setName("cairan6"); // NOI18N
        FormInput.add(cairan6);
        cairan6.setBounds(1200, 1120, 240, 23);

        jLabel28.setText("Cairan Keluar :");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(1500, 940, 80, 23);

        jLabel29.setText("Cairan Masuk :");
        jLabel29.setName("jLabel29"); // NOI18N
        FormInput.add(jLabel29);
        jLabel29.setBounds(1160, 940, 80, 23);

        jLabel30.setText("cc");
        jLabel30.setName("jLabel30"); // NOI18N
        FormInput.add(jLabel30);
        jLabel30.setBounds(1650, 1030, 10, 23);

        keluar_darah.setHighlighter(null);
        keluar_darah.setName("keluar_darah"); // NOI18N
        FormInput.add(keluar_darah);
        keluar_darah.setBounds(1570, 970, 70, 23);

        jLabel31.setText("Urin :");
        jLabel31.setName("jLabel31"); // NOI18N
        FormInput.add(jLabel31);
        jLabel31.setBounds(1490, 1000, 70, 23);

        keluar_urin.setHighlighter(null);
        keluar_urin.setName("keluar_urin"); // NOI18N
        FormInput.add(keluar_urin);
        keluar_urin.setBounds(1570, 1000, 70, 23);

        jLabel32.setText("Lain- Lain :");
        jLabel32.setName("jLabel32"); // NOI18N
        FormInput.add(jLabel32);
        jLabel32.setBounds(1490, 1030, 70, 23);

        keluar_lain.setHighlighter(null);
        keluar_lain.setName("keluar_lain"); // NOI18N
        FormInput.add(keluar_lain);
        keluar_lain.setBounds(1570, 1030, 70, 23);

        jLabel33.setText("Darah :");
        jLabel33.setName("jLabel33"); // NOI18N
        FormInput.add(jLabel33);
        jLabel33.setBounds(1490, 970, 70, 23);

        jLabel34.setText("cc");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(1650, 970, 10, 23);

        jLabel35.setText("cc");
        jLabel35.setName("jLabel35"); // NOI18N
        FormInput.add(jLabel35);
        jLabel35.setBounds(1650, 1000, 10, 23);

        buttonGroup1.add(rbPanah);
        rbPanah.setText("Tekanan Darah");
        rbPanah.setName("rbPanah"); // NOI18N
        rbPanah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbPanahActionPerformed(evt);
            }
        });
        FormInput.add(rbPanah);
        rbPanah.setBounds(790, 340, 190, 17);

        buttonGroup1.add(rbX);
        rbX.setSelected(true);
        rbX.setText("Permulaan atau akhir anasthesi");
        rbX.setName("rbX"); // NOI18N
        rbX.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbXActionPerformed(evt);
            }
        });
        FormInput.add(rbX);
        rbX.setBounds(790, 220, 190, 17);

        buttonGroup1.add(rbO);
        rbO.setText("Permulaan atau akhir Operasi");
        rbO.setName("rbO"); // NOI18N
        FormInput.add(rbO);
        rbO.setBounds(790, 250, 190, 17);

        buttonGroup1.add(rbT);
        rbT.setText("In atau Extubasi");
        rbT.setName("rbT"); // NOI18N
        FormInput.add(rbT);
        rbT.setBounds(790, 280, 190, 17);

        buttonGroup1.add(rbMinus);
        rbMinus.setText("Saturasi Oksigen");
        rbMinus.setName("rbMinus"); // NOI18N
        rbMinus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbMinusActionPerformed(evt);
            }
        });
        FormInput.add(rbMinus);
        rbMinus.setBounds(790, 310, 190, 17);

        buttonGroup1.add(rbTitik);
        rbTitik.setText("Denyut Nadi");
        rbTitik.setName("rbTitik"); // NOI18N
        FormInput.add(rbTitik);
        rbTitik.setBounds(790, 370, 190, 17);

        jLabel36.setText("Posisi pasien operasi :");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(990, 940, 110, 23);

        jLabel37.setText("Waktu anasthesi :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(780, 450, 100, 23);

        jLabel38.setText("Mulai Jam :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(780, 480, 70, 23);

        jLabel39.setText("Selesai Jam :");
        jLabel39.setName("jLabel39"); // NOI18N
        FormInput.add(jLabel39);
        jLabel39.setBounds(780, 540, 80, 23);

        JamMulai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        JamMulai.setName("JamMulai"); // NOI18N
        JamMulai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamMulaiKeyPressed(evt);
            }
        });
        FormInput.add(JamMulai);
        JamMulai.setBounds(790, 500, 62, 23);

        MenitMulai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        MenitMulai.setName("MenitMulai"); // NOI18N
        MenitMulai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitMulaiKeyPressed(evt);
            }
        });
        FormInput.add(MenitMulai);
        MenitMulai.setBounds(860, 500, 62, 23);

        DetikMulai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        DetikMulai.setName("DetikMulai"); // NOI18N
        DetikMulai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikMulaiKeyPressed(evt);
            }
        });
        FormInput.add(DetikMulai);
        DetikMulai.setBounds(920, 500, 62, 23);

        JamMulai1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        JamMulai1.setName("JamMulai1"); // NOI18N
        JamMulai1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamMulai1KeyPressed(evt);
            }
        });
        FormInput.add(JamMulai1);
        JamMulai1.setBounds(790, 560, 62, 23);

        DetikMulai1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        DetikMulai1.setName("DetikMulai1"); // NOI18N
        DetikMulai1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikMulai1KeyPressed(evt);
            }
        });
        FormInput.add(DetikMulai1);
        DetikMulai1.setBounds(920, 560, 62, 23);

        MenitMulai1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        MenitMulai1.setName("MenitMulai1"); // NOI18N
        MenitMulai1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitMulai1KeyPressed(evt);
            }
        });
        FormInput.add(MenitMulai1);
        MenitMulai1.setBounds(860, 560, 62, 23);

        JamMulai2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        JamMulai2.setName("JamMulai2"); // NOI18N
        JamMulai2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamMulai2KeyPressed(evt);
            }
        });
        FormInput.add(JamMulai2);
        JamMulai2.setBounds(790, 620, 62, 23);

        DetikMulai2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        DetikMulai2.setName("DetikMulai2"); // NOI18N
        DetikMulai2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikMulai2KeyPressed(evt);
            }
        });
        FormInput.add(DetikMulai2);
        DetikMulai2.setBounds(920, 620, 62, 23);

        MenitMulai2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        MenitMulai2.setName("MenitMulai2"); // NOI18N
        MenitMulai2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitMulai2KeyPressed(evt);
            }
        });
        FormInput.add(MenitMulai2);
        MenitMulai2.setBounds(860, 620, 62, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(80, 10, 131, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(320, 10, 260, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(210, 10, 110, 23);

        label14.setText("Dokter Anestesi : ");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(0, 50, 100, 23);

        KdDokter.setEditable(false);
        KdDokter.setName("KdDokter"); // NOI18N
        KdDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdDokter);
        KdDokter.setBounds(100, 50, 90, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(190, 50, 180, 23);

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
        BtnDokter.setBounds(370, 50, 28, 23);

        jLabel40.setText("No.Rawat :");
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(0, 10, 70, 23);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 100, 750, 1);

        label11.setText("Tanggal Diperiksa : ");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(590, 10, 110, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "18-02-2026 11:16:59" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.setOpaque(false);
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(700, 10, 130, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 100, 750, 1);

        label15.setText("Perawat Anestesi : ");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label15);
        label15.setBounds(400, 50, 120, 23);

        KdPetugas.setEditable(false);
        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(520, 50, 90, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(610, 50, 180, 23);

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
        BtnPetugas.setBounds(790, 50, 28, 23);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(KdDokter,"Perujuk");
        }else{
            if(Sequel.cariRegistrasi(TNoRw.getText())>0){
                JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi.\nSilahkan hubungi bagian kasir/keuangan ..!!");
                TCari.requestFocus();
            }else{
                if(Sequel.menyimpantf("durante","?,?,?,?,?,?,?,?,?,?,?,?","data", 12,new String[]{
                    TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem().toString().substring(0,10))+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),
                    JamMulai.getSelectedItem()+":"+MenitMulai.getSelectedItem()+":"+DetikMulai.getSelectedItem(),
                    JamMulai1.getSelectedItem()+":"+MenitMulai1.getSelectedItem()+":"+DetikMulai1.getSelectedItem(),
                    JamMulai2.getSelectedItem()+":"+MenitMulai2.getSelectedItem()+":"+DetikMulai2.getSelectedItem(),
                    maintenance.getText(),cmbPosisi.getSelectedItem().toString(),
                    keluar_darah.getText(),keluar_urin.getText(),keluar_lain.getText(),
                    KdDokter.getText(),KdPetugas.getText()
                    })==true){
                        panelDurante.simpanKeDatabase(TNoRw.getText());
                        panelDurante2.simpanKeDatabase(TNoRw.getText());
                        
                        Sequel.queryu("DELETE FROM durante_obat WHERE no_rawat='" + TNoRw.getText() + "'");
                        Sequel.queryu("DELETE FROM durante_cairan WHERE no_rawat='" + TNoRw.getText() + "'");
    
                        String[] obat = {
                            Obat1.getText(),
                            Obat2.getText(),
                            Obat3.getText(),
                            Obat4.getText(),
                            Obat5.getText(),
                            Obat6.getText()
                        };

                        for (int i = 0; i < obat.length; i++) {

                            if (!obat[i].trim().equals("")) {   // hanya simpan jika tidak kosong

                                Sequel.menyimpantf(
                                    "durante_obat",
                                    "?,?,?",
                                    "Data Obat",
                                    3,
                                    new String[]{
                                        String.valueOf(i + 1),   // urutan
                                        TNoRw.getText(),
                                        obat[i]
                                    }
                                );
                            }
                        }
                        
                        String[] cairan = {
                            cairan1.getText(),
                            cairan2.getText(),
                            cairan3.getText(),
                            cairan4.getText(),
                            cairan5.getText(),
                            cairan6.getText()
                        };
                        for (int i = 0; i < cairan.length; i++) {

                            if (!cairan[i].trim().equals("")) {   // hanya simpan jika tidak kosong

                                Sequel.menyimpantf(
                                    "durante_cairan",
                                    "?,?,?",
                                    "Data Cairan",
                                    3,
                                    new String[]{
                                        String.valueOf(i + 1),   // urutan
                                        TNoRw.getText(),
                                        cairan[i]
                                    }
                                );
                            }
                        }
                        
                    emptTeks();
                    tampil();
                }
            }   
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
           //Valid.pindah(evt,Comorbid,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        ChkInput.setSelected(true);
        isForm(); 
        emptTeks();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()> -1){ 
            if(Sequel.meghapustf("deteksi_dini_corona","no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString())==true){
                tabMode.removeRow(tbObat.getSelectedRow());
                LCount.setText(""+tabMode.getRowCount());
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf silahkan pilih data terlebih dahulu..!!");
        }
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnPrint);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
        }else if(tabMode.getRowCount()!=0){
            Map<String, Object> param = new HashMap<>(); 
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            Valid.MyReportqry("rptDeteksiDiniCorona.jasper","report","::[ Deteksi Dini Pasien Corona ]::",
                    "select deteksi_dini_corona.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) asal,"+
                    "pasien.no_ktp,pasien.no_tlp,pasien.pekerjaan,pasien.tgl_lahir,deteksi_dini_corona.tanggal,deteksi_dini_corona.nip,petugas.nama,deteksi_dini_corona.gejala_demam,deteksi_dini_corona.gejala_batuk,"+
                    "deteksi_dini_corona.gejala_sesak,deteksi_dini_corona.gejala_tanggal_pertama,deteksi_dini_corona.gejala_riwayat_sakit,deteksi_dini_corona.gejala_riwayat_periksa,"+
                    "deteksi_dini_corona.faktor_riwayat_perjalanan,deteksi_dini_corona.faktor_asal_daerah,deteksi_dini_corona.faktor_tanggal_kedatangan,deteksi_dini_corona.faktor_paparan_kontakpositif,"+
                    "deteksi_dini_corona.faktor_paparan_kontakpdp,deteksi_dini_corona.faktor_paparan_faskespositif,deteksi_dini_corona.faktor_paparan_perjalananln,deteksi_dini_corona.faktor_paparan_pasarhewan,"+
                    "deteksi_dini_corona.kesimpulan,deteksi_dini_corona.tindak_lanjut from pasien inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel "+
                    "inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec "+
                    "inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab "+
                    "inner join reg_periksa on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join deteksi_dini_corona on deteksi_dini_corona.no_rawat=reg_periksa.no_rawat "+
                    "inner join petugas on deteksi_dini_corona.nip=petugas.nip "+
                    "where deteksi_dini_corona.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' "+
                    (TCari.getText().trim().equals("")?"":"and (deteksi_dini_corona.no_rawat like '%"+TCari.getText().trim()+"%' or "+
                    "pasien.no_rkm_medis like '%"+TCari.getText().trim()+"%' or pasien.nm_pasien like '%"+TCari.getText().trim()+"%' or "+
                    "pasien.no_tlp like '%"+TCari.getText().trim()+"%' or deteksi_dini_corona.kesimpulan like '%"+TCari.getText().trim()+"%' or "+
                    "deteksi_dini_corona.tindak_lanjut like '%"+TCari.getText().trim()+"%')")+" order by deteksi_dini_corona.tanggal",param);
        }
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnKeluar);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampil();
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
//        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
//            tampil();
//            TCari.setText("");
//        }else{
//            Valid.pindah(evt, BtnCari, NamaPasien);
//        }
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

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRM.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRM,"Pasien");
        }else if(KdDokter.getText().trim().equals("")||NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else{
            if(tbObat.getSelectedRow()> -1){ 
                if(Sequel.mengedittf("durante","no_rawat=?","no_rawat=?,tgl_anestesi=?,jam_mulai=?,jam_selesai=?,lama_anestesi=?,maintenance=?,posisi_pasien=?,keluar_darah=?,keluar_urin=?,keluar_lain=?,dokter_anestesi=?,petugas_anestesi=?",13,new String[]{
                        TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem().toString().substring(0,10))+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),
                        JamMulai.getSelectedItem()+":"+MenitMulai.getSelectedItem()+":"+DetikMulai.getSelectedItem(),
                        JamMulai1.getSelectedItem()+":"+MenitMulai1.getSelectedItem()+":"+DetikMulai1.getSelectedItem(),
                        JamMulai2.getSelectedItem()+":"+MenitMulai2.getSelectedItem()+":"+DetikMulai2.getSelectedItem(),
                        maintenance.getText(),cmbPosisi.getSelectedItem().toString(),
                        keluar_darah.getText(),keluar_urin.getText(),keluar_lain.getText(),
                        KdDokter.getText(),KdPetugas.getText(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
                    })==true){
                        panelDurante.simpanKeDatabase(TNoRw.getText());
                        panelDurante2.simpanKeDatabase(TNoRw.getText());
                        
                        Sequel.queryu("DELETE FROM durante_obat WHERE no_rawat='" + TNoRw.getText() + "'");
                        Sequel.queryu("DELETE FROM durante_cairan WHERE no_rawat='" + TNoRw.getText() + "'");
    
                        String[] obat = {
                            Obat1.getText(),
                            Obat2.getText(),
                            Obat3.getText(),
                            Obat4.getText(),
                            Obat5.getText(),
                            Obat6.getText()
                        };

                        for (int i = 0; i < obat.length; i++) {

                            if (!obat[i].trim().equals("")) {   // hanya simpan jika tidak kosong

                                Sequel.menyimpantf(
                                    "durante_obat",
                                    "?,?,?",
                                    "Data Obat",
                                    3,
                                    new String[]{
                                        String.valueOf(i + 1),   // urutan
                                        TNoRw.getText(),
                                        obat[i]
                                    }
                                );
                            }
                        }
                        
                        String[] cairan = {
                            cairan1.getText(),
                            cairan2.getText(),
                            cairan3.getText(),
                            cairan4.getText(),
                            cairan5.getText(),
                            cairan6.getText()
                        };
                        for (int i = 0; i < cairan.length; i++) {

                            if (!cairan[i].trim().equals("")) {   // hanya simpan jika tidak kosong

                                Sequel.menyimpantf(
                                    "durante_cairan",
                                    "?,?,?",
                                    "Data Cairan",
                                    3,
                                    new String[]{
                                        String.valueOf(i + 1),   // urutan
                                        TNoRw.getText(),
                                        cairan[i]
                                    }
                                );
                            }
                        }
                    emptTeks();
                    tampil();
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf silahkan pilih data terlebih dahulu..!!");
            }
        }
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnKeluar);
        }
    }//GEN-LAST:event_BtnEditKeyPressed

    private void MnCetakDeteksiDiniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakDeteksiDiniActionPerformed
        if(TPasien.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu pasien...!!!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            BufferedImage imgDurante = panelDurante.getImage();
            BufferedImage imgDurante2 = panelDurante2.getImage();
            Map<String, Object> param = new HashMap<>();
            param.put("gambar_durante", imgDurante);
            param.put("gambar_durante2", imgDurante2);
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            String finger1 = Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",KdPetugas.getText());
            param.put("finger1","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+NmPetugas.getText()+"\nID "+(finger.equals("")?KdPetugas.getText():finger)+"\n"+TglAsuhan.getSelectedItem()); 
            String finger2 = Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",KdDokter.getText());
            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+NmDokter.getText()+"\nID "+(finger2.equals("")?KdDokter.getText():finger2)+"\n"+TglAsuhan.getSelectedItem()); 
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            Valid.MyReportqry("rptDurante.jasper","report","::[ Form Durante Anestesi ]::",
                "SELECT  " +
                "    d.no_rawat, " +
                "    p.no_rkm_medis, " +
                "    p.nm_pasien, " +
                "    p.no_ktp, " +
                "    p.no_tlp, " +
                "    p.pekerjaan, " +
                "    p.tgl_lahir, " +
                "    d.tgl_anestesi, " +
                "    d.jam_mulai, " +
                "    d.jam_selesai, " +
                "    d.lama_anestesi, " +
                "    d.maintenance, " +
                "    d.posisi_pasien, " +
                "    d.keluar_darah, " +
                "    d.keluar_urin, " +
                "    d.keluar_lain, " +
                "    d.dokter_anestesi, " +
                "    dk.nm_dokter, " +
                "    d.petugas_anestesi, " +
                "    pt.nama, " +
                " " +
                "    MAX(CASE WHEN o.urutan = 1 THEN o.nama_obat END) AS obat1, " +
                "    MAX(CASE WHEN o.urutan = 2 THEN o.nama_obat END) AS obat2, " +
                "    MAX(CASE WHEN o.urutan = 3 THEN o.nama_obat END) AS obat3, " +
                "    MAX(CASE WHEN o.urutan = 4 THEN o.nama_obat END) AS obat4, " +
                "    MAX(CASE WHEN o.urutan = 5 THEN o.nama_obat END) AS obat5, " +
                "    MAX(CASE WHEN o.urutan = 6 THEN o.nama_obat END) AS obat6, " +
                " " +
                "    MAX(CASE WHEN c.urutan = 1 THEN c.nama_cairan END) AS cairan1, " +
                "    MAX(CASE WHEN c.urutan = 2 THEN c.nama_cairan END) AS cairan2, " +
                "    MAX(CASE WHEN c.urutan = 3 THEN c.nama_cairan END) AS cairan3, " +
                "    MAX(CASE WHEN c.urutan = 4 THEN c.nama_cairan END) AS cairan4, " +
                "    MAX(CASE WHEN c.urutan = 5 THEN c.nama_cairan END) AS cairan5, " +
                "    MAX(CASE WHEN c.urutan = 6 THEN c.nama_cairan END) AS cairan6 " +
                " " +
                "FROM durante d " +
                "JOIN reg_periksa r ON r.no_rawat = d.no_rawat " +
                "JOIN pasien p ON p.no_rkm_medis = r.no_rkm_medis " +
                "JOIN dokter dk ON dk.kd_dokter = d.dokter_anestesi " +
                "JOIN petugas pt ON pt.nip = d.petugas_anestesi " +
                " " +
                "LEFT JOIN durante_obat o ON o.no_rawat = d.no_rawat " +
                "LEFT JOIN durante_cairan c ON c.no_rawat = d.no_rawat " +
                "where d.no_rawat='"+TNoRw.getText()+"' ",param);
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_MnCetakDeteksiDiniActionPerformed

    private void maintenanceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_maintenanceKeyPressed
//        Valid.pindah(evt, bb, dilakukan);
    }//GEN-LAST:event_maintenanceKeyPressed

    private void rbXActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbXActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rbXActionPerformed

    private void JamMulaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamMulaiKeyPressed
//        Valid.pindah(evt,DTPTgl,MenitMulai);
    }//GEN-LAST:event_JamMulaiKeyPressed

    private void MenitMulaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitMulaiKeyPressed
        Valid.pindah(evt,JamMulai,DetikMulai);
    }//GEN-LAST:event_MenitMulaiKeyPressed

    private void DetikMulaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikMulaiKeyPressed
//        Valid.pindah(evt,MenitMulai,JamSelesai);
    }//GEN-LAST:event_DetikMulaiKeyPressed

    private void JamMulai1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamMulai1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JamMulai1KeyPressed

    private void DetikMulai1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikMulai1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DetikMulai1KeyPressed

    private void MenitMulai1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitMulai1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_MenitMulai1KeyPressed

    private void JamMulai2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamMulai2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JamMulai2KeyPressed

    private void DetikMulai2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikMulai2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DetikMulai2KeyPressed

    private void MenitMulai2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitMulai2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_MenitMulai2KeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
//            isRawat();
        }else{
            Valid.pindah(evt,TCari,BtnDokter);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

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

    private void TglAsuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglAsuhanKeyPressed
        //        Valid.pindah(evt,BtnDokter,Diagnosa);
    }//GEN-LAST:event_TglAsuhanKeyPressed

    private void BtnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugasActionPerformed

    private void BtnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void rbPanahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbPanahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rbPanahActionPerformed

    private void rbMinusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbMinusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rbMinusActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMDurante dialog = new RMDurante(new javax.swing.JFrame(), true);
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
    private widget.Button BtnPetugas;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.ComboBox DetikMulai;
    private widget.ComboBox DetikMulai1;
    private widget.ComboBox DetikMulai2;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox JamMulai;
    private widget.ComboBox JamMulai1;
    private widget.ComboBox JamMulai2;
    private widget.TextBox KdDokter;
    private widget.TextBox KdPetugas;
    private widget.Label LCount;
    private widget.ComboBox MenitMulai;
    private widget.ComboBox MenitMulai1;
    private widget.ComboBox MenitMulai2;
    private javax.swing.JMenuItem MnCetakDeteksiDini;
    private widget.TextBox NmDokter;
    private widget.TextBox NmPetugas;
    private widget.TextBox Obat1;
    private widget.TextBox Obat2;
    private widget.TextBox Obat3;
    private widget.TextBox Obat4;
    private widget.TextBox Obat5;
    private widget.TextBox Obat6;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal TglAsuhan;
    private javax.swing.ButtonGroup buttonGroup1;
    private widget.TextBox cairan1;
    private widget.TextBox cairan2;
    private widget.TextBox cairan3;
    private widget.TextBox cairan4;
    private widget.TextBox cairan5;
    private widget.TextBox cairan6;
    private widget.ComboBox cmbPosisi;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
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
    private widget.Label jLabel30;
    private widget.Label jLabel31;
    private widget.Label jLabel32;
    private widget.Label jLabel33;
    private widget.Label jLabel34;
    private widget.Label jLabel35;
    private widget.Label jLabel36;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel39;
    private widget.Label jLabel40;
    private widget.Label jLabel6;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private widget.TextBox keluar_darah;
    private widget.TextBox keluar_lain;
    private widget.TextBox keluar_urin;
    private widget.Label label11;
    private widget.Label label14;
    private widget.Label label15;
    private javax.swing.JTextArea maintenance;
    private widget.panelisi panelGlass7;
    private widget.panelisi panelGlass8;
    private widget.RadioButton rbMinus;
    private widget.RadioButton rbO;
    private widget.RadioButton rbPanah;
    private widget.RadioButton rbT;
    private widget.RadioButton rbTitik;
    private widget.RadioButton rbX;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane5;
    private widget.ScrollPane scrollPane7;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {     
        Valid.tabelKosong(tabMode);
        try{    
            ps = koneksi.prepareStatement(
                "SELECT durante.no_rawat, " +
                "pasien.no_rkm_medis, " +
                "pasien.nm_pasien, " +
                "pasien.no_ktp, " +
                "pasien.no_tlp, " +
                "pasien.pekerjaan, " +
                "pasien.tgl_lahir, " +
                "durante.tgl_anestesi, " +
                "durante.jam_mulai, " +
                "durante.jam_selesai, " +
                "durante.lama_anestesi, " +
                "durante.maintenance, " +
                "durante.posisi_pasien, " +
                "durante.keluar_darah, " +
                "durante.keluar_urin, " +
                "durante.keluar_lain, " +
                "durante.dokter_anestesi, " +
                "dokter.nm_dokter, " +
                "durante.petugas_anestesi, " +
                "petugas.nama, " +
                "GROUP_CONCAT(DISTINCT durante_obat.nama_obat ORDER BY durante_obat.urutan SEPARATOR ', ') AS obat, " +
                "GROUP_CONCAT(DISTINCT durante_cairan.nama_cairan ORDER BY durante_cairan.urutan SEPARATOR ', ') AS cairan " +
                "FROM durante " +
                "INNER JOIN reg_periksa ON reg_periksa.no_rawat = durante.no_rawat " +
                "INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis " +
                "LEFT JOIN durante_obat ON durante_obat.no_rawat = durante.no_rawat " +
                "LEFT JOIN durante_cairan ON durante_cairan.no_rawat = durante.no_rawat " +
                "INNER JOIN petugas ON petugas.nip = durante.petugas_anestesi " +
                "INNER JOIN dokter ON dokter.kd_dokter = durante.dokter_anestesi " +
                "WHERE durante.tgl_anestesi BETWEEN ? AND ? " +
                (TCari.getText().trim().equals("") ?
                    "" :
                    "AND (durante.no_rawat LIKE ? OR pasien.no_rkm_medis LIKE ? OR pasien.nm_pasien LIKE ? OR pasien.no_tlp LIKE ?) "
                ) +
                "GROUP BY durante.no_rawat " +
                "ORDER BY durante.tgl_anestesi"
            );

            try {
                ps.setString(1, Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2, Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText().trim()+"%");
                    ps.setString(6,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){    
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_anestesi"),rs.getString("jam_mulai"),rs.getString("jam_selesai"),
                        rs.getString("lama_anestesi"),rs.getString("maintenance"),rs.getString("posisi_pasien"),rs.getString("keluar_darah"),rs.getString("keluar_urin"),rs.getString("keluar_lain"),
                        rs.getString("dokter_anestesi"),rs.getString("nm_dokter"),rs.getString("petugas_anestesi"),rs.getString("nm_dokter"),
                        rs.getString("obat"),
                        rs.getString("cairan")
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
        TNoRM.setText("");
        TPasien.setText("");
        TNoRw.setText("");
        TglAsuhan.setDate(new Date());
        buttonGroup1.setSelected(rbX.getModel(), true);
        JamMulai.setSelectedIndex(0);
        MenitMulai.setSelectedIndex(0);
        DetikMulai.setSelectedIndex(0);
        JamMulai1.setSelectedIndex(0);
        MenitMulai1.setSelectedIndex(0);
        DetikMulai1.setSelectedIndex(0);
        JamMulai2.setSelectedIndex(0);
        MenitMulai2.setSelectedIndex(0);
        DetikMulai2.setSelectedIndex(0);
        Obat1.setText("");
        Obat2.setText("");
        Obat3.setText("");
        Obat4.setText("");
        Obat5.setText("");
        Obat6.setText("");
        cairan1.setText("");
        cairan2.setText("");
        cairan3.setText("");
        cairan4.setText("");
        cairan5.setText("");
        cairan6.setText("");
        maintenance.setText("");
        cmbPosisi.setSelectedIndex(0);
        keluar_darah.setText("");
        keluar_urin.setText("");
        keluar_lain.setText("");
        ChkInput.setSelected(true);
        isForm(); 
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){   
            panelDurante.empt();
            panelDurante2.empt();
            panelDurante.loadDariDatabase(TNoRw.getText());
            panelDurante2.loadDariDatabase(TNoRw.getText());   
            
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),3).toString().substring(0,10)+" "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString().substring(11,19));
            JamMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString().substring(0,2));
            MenitMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString().substring(3,5));
            DetikMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString().substring(6,8));
            JamMulai1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(0,2));
            MenitMulai1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(3,5));
            DetikMulai1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(6,8));
            JamMulai2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().substring(0,2));
            MenitMulai2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().substring(3,5));
            DetikMulai2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().substring(6,8));
            maintenance.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            cmbPosisi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            keluar_darah.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            keluar_urin.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            keluar_lain.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            KdPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            NmPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            String dataObat = tbObat.getValueAt(tbObat.getSelectedRow(), 16).toString();

            // Pisahkan berdasarkan koma
            String[] obat = dataObat.split(",");

            // Trim spasi supaya bersih
            for (int i = 0; i < obat.length; i++) {
                obat[i] = obat[i].trim();
            }

            // Set ke field (maksimal 6)
            Obat1.setText(obat.length > 0 ? obat[0] : "");
            Obat2.setText(obat.length > 1 ? obat[1] : "");
            Obat3.setText(obat.length > 2 ? obat[2] : "");
            Obat4.setText(obat.length > 3 ? obat[3] : "");
            Obat5.setText(obat.length > 4 ? obat[4] : "");
            Obat6.setText(obat.length > 5 ? obat[5] : "");
            
            String dataCairan = tbObat.getValueAt(tbObat.getSelectedRow(), 17).toString();

            // Pisahkan berdasarkan koma
            String[] cairan = dataCairan.split(",");

            // Trim spasi supaya bersih
            for (int i = 0; i < cairan.length; i++) {
                cairan[i] = cairan[i].trim();
            }

            // Set ke field (maksimal 6)
            cairan1.setText(cairan.length > 0 ? cairan[0] : "");
            cairan2.setText(cairan.length > 1 ? cairan[1] : "");
            cairan3.setText(cairan.length > 2 ? cairan[2] : "");
            cairan4.setText(cairan.length > 3 ? cairan[3] : "");
            cairan5.setText(cairan.length > 4 ? cairan[4] : "");
            cairan6.setText(cairan.length > 5 ? cairan[5] : "");
        }
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,this.getHeight()-122));
            FormInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getdeteksi_corona());
        BtnHapus.setEnabled(akses.getdeteksi_corona());
        BtnEdit.setEnabled(akses.getdeteksi_corona());
        if(akses.getjml2()>=1){
//            kdptg.setEditable(false);
//            BtnPtg.setEnabled(false);
//            kdptg.setText(akses.getkode());
//            nmptg.setText(petugas.tampil3(kdptg.getText()));
        }
    }
    
    public void setNoRm(String norawat,Date tgl1){
//        NoRawat.setText(norawat);
        TCari.setText(norawat);
        try {
            ps=koneksi.prepareStatement(
                    "select pasien.no_rkm_medis,pasien.nm_pasien,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) asal,"+
                    "pasien.no_ktp,pasien.no_tlp,pasien.pekerjaan,pasien.tgl_lahir "+
                    "from pasien inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel "+
                    "inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec "+
                    "inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab "+
                    "inner join reg_periksa on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where reg_periksa.no_rawat=?");
            try {            
                ps.setString(1,norawat);
                rs=ps.executeQuery();
                while(rs.next()){
//                    NoRM.setText(rs.getString("no_rkm_medis"));
//                    NamaPasien.setText(rs.getString("nm_pasien"));
//                    NIK.setText(rs.getString("no_ktp"));
//                    NoHP.setText(rs.getString("no_tlp"));
//                    Pekerjaan.setText(rs.getString("pekerjaan"));
//                    Alamat.setText(rs.getString("asal"));
//                    TglLahir.setText(rs.getString("tgl_lahir"));
                }
            } catch (Exception ex) {
                System.out.println(ex);
            }finally{
                if(rs != null ){
                    rs.close();
                }
                
                if(ps != null ){
                    ps.close();
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        DTPCari1.setDate(tgl1);  
        isLabRad(norawat);
    }
    
    private void isLabRad(String norawat){
        try{
//            HasilRadiologi.setText("");
            ps=koneksi.prepareStatement(
                    "select hasil from hasil_radiologi where "+
                    "no_rawat=? ");
            try{
                ps.setString(1,norawat);
                rs=ps.executeQuery();
                while(rs.next()){
//                    HasilRadiologi.append(rs.getString("hasil")+"\n\n");
                }
            }catch(Exception ex){
                System.out.println(ex);
            }finally{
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
        
        try{
//            HasilLaborat.setText("");
            ps=koneksi.prepareStatement(
                    "select template_laboratorium.Pemeriksaan, detail_periksa_lab.nilai "+
                    "from detail_periksa_lab inner join template_laboratorium on detail_periksa_lab.id_template=template_laboratorium.id_template where "+
                    "detail_periksa_lab.no_rawat=?");
            try{
                ps.setString(1,norawat);
                rs=ps.executeQuery();
                while(rs.next()){
//                    HasilLaborat.append(rs.getString("Pemeriksaan")+" : "+rs.getString("nilai")+"\n");
                }
            }catch(Exception ex){
                System.out.println(ex);
            }finally{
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
    
    public JTable getTable(){
        return tbObat;
    }
    
//    private void isHitung(){
//        gejala1=0;gejala2=0;gejala3=0;resiko1=0;resiko2a=0;resiko2b=0;resiko2c=0;resiko2d=0;resiko2e=0;gejala=0;resiko=0;
//        if(A1.getSelectedItem().toString().equals("Ya")){
//            gejala1=2;
//        }
//        if(A2.getSelectedItem().toString().equals("Ya")){
//            gejala2=2;
//        }
//        if(A3.getSelectedItem().toString().equals("Ya")){
//            gejala3=1;
//        }
//        if(B1.getSelectedItem().toString().equals("Ya")){
//            resiko1=1;
//        }
//        if(B2a.getSelectedItem().toString().equals("Ya")){
//            resiko2a=2;
//        }
//        if(B2b.getSelectedItem().toString().equals("Ya")){
//            resiko2b=2;
//        }
//        if(B2c.getSelectedItem().toString().equals("Ya")){
//            resiko2c=2;
//        }
//        if(B2d.getSelectedItem().toString().equals("Ya")){
//            resiko2d=2;
//        }
//        if(B2e.getSelectedItem().toString().equals("Ya")){
//            resiko2e=2;
//        }
//        
//        gejala=gejala1+gejala2+gejala3;
//        resiko=resiko1+resiko2a+resiko2b+resiko2c+resiko2d+resiko2e;
//        if((gejala==5)&&(resiko==1)){
//            Kesimpulan.setSelectedItem("PDP");
//        }else if((gejala==2)&&(resiko>1)){
//            Kesimpulan.setSelectedItem("PDP");
//        }else if((gejala==4)&&(resiko>1)){
//            Kesimpulan.setSelectedItem("PDP");
//        }else if((gejala==2)&&(resiko==1)){
//            Kesimpulan.setSelectedItem("ODP");
//        }else if((gejala==4)&&(resiko==1)){
//            Kesimpulan.setSelectedItem("ODP");
//        }else if((gejala==0)&&(resiko>1)){
//            Kesimpulan.setSelectedItem("OTG");
//        }else{
//            Kesimpulan.setSelectedItem("Bukan ketiganya");
//        }
//    }
    
    public void setNoRm(String norwt,String norm,String nama,String namadokter,String poli,String notelp) {
        TNoRw.setText(norwt);
        TNoRM.setText(norm);
        TPasien.setText(nama);
//        Dokter.setText(namadokter);
//        Bangsal.setText(poli);
        TCari.setText(norwt);
        ChkInput.setSelected(true);
//        aktif=false;
        isForm();
    }
    
    private void pilihSimbol() {

        String simbol = "X";

        if (rbX.isSelected()) simbol = "X";
        else if (rbO.isSelected()) simbol = "O";
        else if (rbT.isSelected()) simbol = "T";
        else if (rbMinus.isSelected()) simbol = "-";
        else if (rbTitik.isSelected()) simbol = ".";
        else if (rbPanah.isSelected()) simbol = "-><-";

        panelDurante.setSimbolAktif(simbol);
        panelDurante2.setSimbolAktif(simbol);
    }
    

}
