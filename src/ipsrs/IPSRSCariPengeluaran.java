package ipsrs;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import keuangan.Jurnal;
import kepegawaian.DlgCariPetugas;

public class IPSRSCariPengeluaran extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    public  DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    public  IPSRSBarang barang=new IPSRSBarang(null,false);
    private riwayatnonmedis Trackbarang=new riwayatnonmedis();
    private PreparedStatement ps,ps2,psdetailpengeluaran;
    private Jurnal jur=new Jurnal();
    private ResultSet rs,rs2;
    private double tagihan=0,ttltagihan=0,total=0;
    private int i=0;
    private boolean sukses=false;

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public IPSRSCariPengeluaran(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode=new DefaultTableModel(null,new Object[]{"Tgl.Keluar","No.Keluar","Keterangan","Petugas","Dari","Ke","Barang","Satuan","Jml","Harga(Rp)","Total(Rp)"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDokter.setModel(tabMode);

        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(70);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(180);
            }else if(i==4){
                column.setPreferredWidth(260);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(40);
            }else if(i==7){
                column.setPreferredWidth(90);
            }else if(i==8){
                column.setPreferredWidth(100);
            }else if(i==9){
                column.setPreferredWidth(100);
            }else if(i==10){
                column.setPreferredWidth(100);
            }
        }
        tbDokter.setDefaultRenderer(Object.class, new WarnaTable());

        tabMode2=new DefaultTableModel(null,new Object[]{
                "No.Keluar","Tanggal","NIP","Petugas","Keterangan","Kode Barang",
                "Nama Barang","Satuan","Jml","Harga(Rp)","Total(Rp)"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
             Class[] types = new Class[] {
                java.lang.String.class,java.lang.String.class,java.lang.String.class,
                java.lang.String.class,java.lang.String.class,java.lang.String.class,
                java.lang.String.class,java.lang.String.class,java.lang.Double.class,
                java.lang.Double.class,java.lang.Double.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbDokter2.setModel(tabMode2);

        tbDokter2.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbDokter2.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(100);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(90);
            }else if(i==3){
                column.setPreferredWidth(160);
            }else if(i==4){
                column.setPreferredWidth(130);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(160);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(30);
            }else if(i==9){
                column.setPreferredWidth(90);
            }else if(i==10){
                column.setPreferredWidth(105);
            }
        }
        tbDokter2.setDefaultRenderer(Object.class, new WarnaTable());
        
        NoKeluar.setDocument(new batasInput((byte)15).getKata(NoKeluar));
        kdptg.setDocument(new batasInput((byte)25).getKata(kdptg));
        kdbar.setDocument(new batasInput((byte)15).getKata(kdbar));
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));          
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TabRawat.getSelectedIndex()==0){
                        if(TCari.getText().length()>2){
                            tampil();
                        }
                    }else if(TabRawat.getSelectedIndex()==1){
                        if(TCari.getText().length()>2){
                            tampil2();
                        }
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TabRawat.getSelectedIndex()==0){
                        if(TCari.getText().length()>2){
                            tampil();
                        }
                    }else if(TabRawat.getSelectedIndex()==1){
                        if(TCari.getText().length()>2){
                            tampil2();
                        }
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TabRawat.getSelectedIndex()==0){
                        if(TCari.getText().length()>2){
                            tampil();
                        }
                    }else if(TabRawat.getSelectedIndex()==1){
                        if(TCari.getText().length()>2){
                            tampil2();
                        }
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
                if(akses.getform().equals("DlgCariPengeluaranIpsrs")){
                    if(petugas.getTable().getSelectedRow()!= -1){                   
                        kdptg.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                        nmptg.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                    }            
                    kdptg.requestFocus();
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
        
        barang.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(akses.getform().equals("DlgCariPengeluaranIpsrs")){
                    if(barang.getTable().getSelectedRow()!= -1){                   
                        kdbar.setText(barang.getTable().getValueAt(barang.getTable().getSelectedRow(),0).toString());                    
                        nmbar.setText(barang.getTable().getValueAt(barang.getTable().getSelectedRow(),1).toString());
                    }   
                    kdbar.requestFocus();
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
        
        barang.getTable().addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyPressed(KeyEvent e) {
                if(akses.getform().equals("DlgCariPengeluaranIpsrs")){
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        barang.dispose();
                    }                
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {}
        }); 
        
        barang.jenis.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(akses.getform().equals("DlgCariPembelianIpsrs")){
                    if(barang.jenis.getTable().getSelectedRow()!= -1){                   
                        kdjenis.setText(barang.jenis.getTable().getValueAt(barang.jenis.getTable().getSelectedRow(),0).toString());                    
                        nmjenis.setText(barang.jenis.getTable().getValueAt(barang.jenis.getTable().getSelectedRow(),1).toString());
                    }   
                    kdjenis.requestFocus();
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
        ppHapus = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        jPanel1 = new javax.swing.JPanel();
        panelisi1 = new widget.panelisi();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        label9 = new widget.Label();
        LTotal = new widget.Label();
        BtnAll = new widget.Button();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi4 = new widget.panelisi();
        kdbar = new widget.TextBox();
        nmbar = new widget.TextBox();
        btnBarang = new widget.Button();
        label17 = new widget.Label();
        btnJenis = new widget.Button();
        nmjenis = new widget.TextBox();
        kdjenis = new widget.TextBox();
        label7 = new widget.Label();
        panelisi3 = new widget.panelisi();
        label15 = new widget.Label();
        NoKeluar = new widget.TextBox();
        label11 = new widget.Label();
        TglBeli1 = new widget.Tanggal();
        label13 = new widget.Label();
        kdptg = new widget.TextBox();
        nmptg = new widget.TextBox();
        btnPetugas = new widget.Button();
        label12 = new widget.Label();
        TglBeli2 = new widget.Tanggal();
        TabRawat = new javax.swing.JTabbedPane();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        scrollPane2 = new widget.ScrollPane();
        tbDokter2 = new widget.Table();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        ppHapus.setBackground(new java.awt.Color(255, 255, 254));
        ppHapus.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppHapus.setForeground(new java.awt.Color(50, 50, 50));
        ppHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppHapus.setText("Hapus Data Stok Keluar");
        ppHapus.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppHapus.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppHapus.setName("ppHapus"); // NOI18N
        ppHapus.setPreferredSize(new java.awt.Dimension(200, 25));
        ppHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppHapusActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppHapus);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Cari Stok Keluar Barang Non Medis dan Penunjang ( Lab & RO ) ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(816, 100));
        jPanel1.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(170, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi1.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('5');
        BtnCari.setToolTipText("Alt+5");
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
        panelisi1.add(BtnCari);

        label9.setText("Total :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(45, 30));
        panelisi1.add(label9);

        LTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LTotal.setText("0");
        LTotal.setName("LTotal"); // NOI18N
        LTotal.setPreferredSize(new java.awt.Dimension(120, 30));
        panelisi1.add(LTotal);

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
        panelisi1.add(BtnAll);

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
        panelisi1.add(BtnPrint);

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
        panelisi1.add(BtnKeluar);

        jPanel1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        panelisi4.setName("panelisi4"); // NOI18N
        panelisi4.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi4.setLayout(null);

        kdbar.setName("kdbar"); // NOI18N
        kdbar.setPreferredSize(new java.awt.Dimension(80, 23));
        kdbar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdbarKeyPressed(evt);
            }
        });
        panelisi4.add(kdbar);
        kdbar.setBounds(389, 10, 110, 23);

        nmbar.setEditable(false);
        nmbar.setName("nmbar"); // NOI18N
        nmbar.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi4.add(nmbar);
        nmbar.setBounds(501, 10, 230, 23);

        btnBarang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnBarang.setMnemonic('4');
        btnBarang.setToolTipText("Alt+4");
        btnBarang.setName("btnBarang"); // NOI18N
        btnBarang.setPreferredSize(new java.awt.Dimension(28, 23));
        btnBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBarangActionPerformed(evt);
            }
        });
        panelisi4.add(btnBarang);
        btnBarang.setBounds(734, 10, 28, 23);

        label17.setText("Barang :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi4.add(label17);
        label17.setBounds(325, 10, 60, 23);

        btnJenis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnJenis.setMnemonic('1');
        btnJenis.setToolTipText("Alt+1");
        btnJenis.setName("btnJenis"); // NOI18N
        btnJenis.setPreferredSize(new java.awt.Dimension(28, 23));
        btnJenis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnJenisActionPerformed(evt);
            }
        });
        panelisi4.add(btnJenis);
        btnJenis.setBounds(290, 10, 25, 23);

        nmjenis.setEditable(false);
        nmjenis.setName("nmjenis"); // NOI18N
        nmjenis.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi4.add(nmjenis);
        nmjenis.setBounds(108, 10, 180, 23);

        kdjenis.setName("kdjenis"); // NOI18N
        kdjenis.setPreferredSize(new java.awt.Dimension(207, 23));
        kdjenis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdjenisKeyPressed(evt);
            }
        });
        panelisi4.add(kdjenis);
        kdjenis.setBounds(45, 10, 61, 23);

        label7.setText("Jenis :");
        label7.setName("label7"); // NOI18N
        panelisi4.add(label7);
        label7.setBounds(0, 10, 42, 23);

        jPanel1.add(panelisi4, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel1, java.awt.BorderLayout.PAGE_END);

        panelisi3.setName("panelisi3"); // NOI18N
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 73));
        panelisi3.setLayout(null);

        label15.setText("No.Keluar :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi3.add(label15);
        label15.setBounds(0, 10, 80, 23);

        NoKeluar.setName("NoKeluar"); // NOI18N
        NoKeluar.setPreferredSize(new java.awt.Dimension(207, 23));
        NoKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoKeluarKeyPressed(evt);
            }
        });
        panelisi3.add(NoKeluar);
        NoKeluar.setBounds(84, 10, 219, 23);

        label11.setText("Tgl.Keluar :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label11);
        label11.setBounds(0, 40, 80, 23);

        TglBeli1.setDisplayFormat("dd-MM-yyyy");
        TglBeli1.setName("TglBeli1"); // NOI18N
        TglBeli1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglBeli1KeyPressed(evt);
            }
        });
        panelisi3.add(TglBeli1);
        TglBeli1.setBounds(84, 40, 95, 23);

        label13.setText("Petugas :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label13);
        label13.setBounds(305, 10, 80, 23);

        kdptg.setName("kdptg"); // NOI18N
        kdptg.setPreferredSize(new java.awt.Dimension(80, 23));
        kdptg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdptgKeyPressed(evt);
            }
        });
        panelisi3.add(kdptg);
        kdptg.setBounds(389, 10, 80, 23);

        nmptg.setEditable(false);
        nmptg.setName("nmptg"); // NOI18N
        nmptg.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(nmptg);
        nmptg.setBounds(471, 10, 260, 23);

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
        panelisi3.add(btnPetugas);
        btnPetugas.setBounds(734, 10, 28, 23);

        label12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label12.setText("s.d.");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label12);
        label12.setBounds(179, 40, 27, 23);

        TglBeli2.setDisplayFormat("dd-MM-yyyy");
        TglBeli2.setName("TglBeli2"); // NOI18N
        TglBeli2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglBeli2KeyPressed(evt);
            }
        });
        panelisi3.add(TglBeli2);
        TglBeli2.setBounds(208, 40, 95, 23);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        TabRawat.setBackground(new java.awt.Color(255, 255, 253));
        TabRawat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane1.setComponentPopupMenu(jPopupMenu1);
        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setOpaque(true);

        tbDokter.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbDokter.setComponentPopupMenu(jPopupMenu1);
        tbDokter.setName("tbDokter"); // NOI18N
        scrollPane1.setViewportView(tbDokter);

        TabRawat.addTab("Stok Keluar", scrollPane1);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane2.setComponentPopupMenu(jPopupMenu1);
        scrollPane2.setName("scrollPane2"); // NOI18N
        scrollPane2.setOpaque(true);

        tbDokter2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbDokter2.setComponentPopupMenu(jPopupMenu1);
        tbDokter2.setName("tbDokter2"); // NOI18N
        scrollPane2.setViewportView(tbDokter2);

        TabRawat.addTab("Detail Stok Keluar", scrollPane2);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
            dispose();  
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){            
            dispose();              
        }else{Valid.pindah(evt,BtnPrint,kdbar);}
}//GEN-LAST:event_BtnKeluarKeyPressed
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPetugasActionPerformed
        akses.setform("DlgCariPengeluaranIpsrs");
        petugas.emptTeks();
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_btnPetugasActionPerformed

    private void TglBeli1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglBeli1KeyPressed
        Valid.pindah(evt,NoKeluar,TglBeli2);
    }//GEN-LAST:event_TglBeli1KeyPressed

    private void btnBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBarangActionPerformed
        akses.setform("DlgCariPengeluaranIpsrs");
        barang.emptTeks();
        barang.isCek();
        barang.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        barang.setLocationRelativeTo(internalFrame1);
        barang.setAlwaysOnTop(false);
        barang.setVisible(true);
    }//GEN-LAST:event_btnBarangActionPerformed

    private void NoKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoKeluarKeyPressed
        Valid.pindah(evt, BtnKeluar, TglBeli1);
    }//GEN-LAST:event_NoKeluarKeyPressed

    private void kdptgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdptgKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            nmptg.setText(petugas.tampil3(kdptg.getText()));     
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            nmptg.setText(petugas.tampil3(kdptg.getText()));
            TglBeli2.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            nmptg.setText(petugas.tampil3(kdptg.getText()));
            kdbar.requestFocus();       
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnPetugasActionPerformed(null);
        }
    }//GEN-LAST:event_kdptgKeyPressed

    private void kdbarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdbarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select ipsrsbarang.nama_brng from ipsrsbarang where ipsrsbarang.kode_brng=?", nmbar,kdbar.getText());
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){            
            Sequel.cariIsi("select ipsrsbarang.nama_brng from ipsrsbarang where ipsrsbarang.kode_brng=?", nmbar,kdbar.getText());
            kdjenis.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){            
            Sequel.cariIsi("select ipsrsbarang.nama_brng from ipsrsbarang where ipsrsbarang.kode_brng=?", nmbar,kdbar.getText());
            TCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnBarangActionPerformed(null);
        }
    }//GEN-LAST:event_kdbarKeyPressed

    private void TglBeli2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglBeli2KeyPressed
        Valid.pindah(evt, TglBeli1, kdptg);
    }//GEN-LAST:event_TglBeli2KeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbDokter.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        if(TabRawat.getSelectedIndex()==0){
            tampil();
        }else if(TabRawat.getSelectedIndex()==1){
            tampil2();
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
        NoKeluar.setText("");
        kdbar.setText("");
        nmbar.setText("");
        kdjenis.setText("");
        nmjenis.setText("");
        kdptg.setText("");
        nmptg.setText("");
        if(TabRawat.getSelectedIndex()==0){
            tampil();
        }else if(TabRawat.getSelectedIndex()==1){
            tampil2();
        }
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(TabRawat.getSelectedIndex()==0){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                TCari.requestFocus();
            }else if(tabMode.getRowCount()!=0){
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                int row=tabMode.getRowCount();
                for(i=0;i<row;i++){  
                    Sequel.menyimpan("temporary","'"+i+"','"+
                                    tabMode.getValueAt(i,0).toString()+"','"+
                                    tabMode.getValueAt(i,1).toString()+"','"+
                                    tabMode.getValueAt(i,2).toString()+"','"+
                                    tabMode.getValueAt(i,3).toString()+"','"+
                                    tabMode.getValueAt(i,4).toString()+"','"+
                                    tabMode.getValueAt(i,5).toString()+"','"+
                                    tabMode.getValueAt(i,6).toString()+"','"+
                                    tabMode.getValueAt(i,8).toString()+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Transaksi Pengeluaran"); 
                }
                i++;
                Sequel.menyimpan("temporary","'"+i+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Transaksi Pembelian"); 
                i++;
                Sequel.menyimpan("temporary","'"+i+"','Jml.Total :','','','','','','','"+LTotal.getText()+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Transaksi Pembelian"); 
                
                Map<String, Object> param = new HashMap<>();    
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());   
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptPengeluaranIpsrs.jasper","report","::[ Transaksi Pengeluaran Barang ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
            }
            this.setCursor(Cursor.getDefaultCursor());
        }else if(TabRawat.getSelectedIndex()==1){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            if(tabMode2.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                TCari.requestFocus();
            }else if(tabMode2.getRowCount()!=0){
                Map<String, Object> param = new HashMap<>();    
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());   
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptPengeluaranIpsrs2.jasper","report","::[ Transaksi Pengeluaran Barang ]::",
                    "select ipsrspengeluaran.no_keluar,ipsrspengeluaran.tanggal,ipsrspengeluaran.nip,"+
                    "ipsrspengeluaran.keterangan,petugas.nama,ipsrsdetailpengeluaran.kode_brng,"+
                    "ipsrsbarang.nama_brng,kodesatuan.satuan,ipsrsdetailpengeluaran.jumlah,"+
                    "ipsrsdetailpengeluaran.harga,ipsrsdetailpengeluaran.total from ipsrspengeluaran "+
                    "inner join ipsrsdetailpengeluaran on ipsrspengeluaran.no_keluar=ipsrsdetailpengeluaran.no_keluar "+
                    "inner join petugas on ipsrspengeluaran.nip=petugas.nip "+
                    "inner join ipsrsbarang on ipsrsdetailpengeluaran.kode_brng=ipsrsbarang.kode_brng "+
                    "inner join kodesatuan on ipsrsdetailpengeluaran.kode_sat=kodesatuan.kode_sat "+
                    "where ipsrspengeluaran.tanggal between '"+Valid.SetTgl(TglBeli1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(TglBeli2.getSelectedItem()+"")+"' and ipsrspengeluaran.no_keluar like '%"+NoKeluar.getText()+"%' and petugas.nama like '%"+nmptg.getText()+"%'  and ipsrsbarang.jenis like '%"+kdjenis.getText()+"%' and ipsrsbarang.nama_brng like '%"+nmbar.getText()+"%' and "+
                    "(ipsrspengeluaran.no_keluar like '%"+TCari.getText()+"%' or ipsrspengeluaran.keterangan like '%"+TCari.getText()+"%' or ipsrspengeluaran.nip like '%"+TCari.getText()+"%' or petugas.nama like '%"+TCari.getText()+"%' or ipsrsbarang.jenis like '%"+TCari.getText()+"%' or ipsrsdetailpengeluaran.kode_brng like '%"+TCari.getText()+"%' or "+
                    "ipsrsbarang.nama_brng like '%"+TCari.getText()+"%' or ipsrsdetailpengeluaran.kode_sat like '%"+TCari.getText()+"%' or kodesatuan.satuan like '%"+TCari.getText()+"%') order by ipsrspengeluaran.tanggal,ipsrspengeluaran.no_keluar ",param);
            }
            this.setCursor(Cursor.getDefaultCursor());
        }
            
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAll,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private String getCurrentUserCode() {
    try {
        // jika class akses tersedia & sudah diinisialisasi
        return akses.getkode();
    } catch (Throwable t) {
        return "SYSTEM";
    }
}

// ====== Helper: tulis ledger IPSRS (posisi ENUM 'Stok Keluar', status ENUM 'Simpan'/'Hapus') ======
private void logIpsrsLedger(
        String kodeBrg,
        double masuk,          // 0 saat keluar; qty saat void/hapus
        double keluar,         // qty saat keluar; 0 saat void/hapus
        String tglSql,         // "yyyy-MM-dd"
        String jamHhmmss,      // "HH:mm:ss"
        String petugas,        // nip / user
        boolean isHapus        // true = status 'Hapus', false = 'Simpan'
) throws SQLException {

    // 1) stok_akhir global barang di semua gudang
    double stokAkhir = 0.0;
    try (PreparedStatement ps = koneksi.prepareStatement(
            "SELECT COALESCE(SUM(stok),0) FROM gudangipsrs WHERE kode_brng=?")) {
        ps.setString(1, kodeBrg);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) stokAkhir = rs.getDouble(1);
        }
    }

    // 2) stok_awal = stok_akhir + keluar - masuk (rekonstruksi sebelum pergerakan)
    double stokAwal = stokAkhir + keluar - masuk;

    // 3) insert ledger
    final String SQL_INS =
        "INSERT INTO ipsrs_riwayat_barang " +
        "(kode_brng,stok_awal,masuk,keluar,stok_akhir,posisi,tanggal,jam,petugas,status) " +
        "VALUES (?,?,?,?,?,?,?,?,?,?)";

    try (PreparedStatement ins = koneksi.prepareStatement(SQL_INS)) {
        ins.setString(1,  kodeBrg);
        ins.setDouble(2,  stokAwal);
        ins.setDouble(3,  masuk);
        ins.setDouble(4,  keluar);
        ins.setDouble(5,  stokAkhir);
        ins.setString(6,  "Stok Keluar");               // ENUM posisi
        ins.setString(7,  tglSql);
        ins.setString(8,  jamHhmmss);
        ins.setString(9,  petugas);
        ins.setString(10, isHapus ? "Hapus" : "Simpan"); // ENUM status
        ins.executeUpdate();
    }
}

    
private void ppHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppHapusActionPerformed
    int sel = tbDokter.getSelectedRow();
    if (sel < 0) return;

    String noKeluar = String.valueOf(tbDokter.getValueAt(sel, 1)).trim();
    if (noKeluar.isEmpty()) {
        Valid.textKosong(TCari, "No Keluar");
        return;
    }

    if (JOptionPane.showConfirmDialog(
            rootPane, "Batalkan transaksi " + noKeluar + " ?", 
            "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        koneksi.setAutoCommit(false);

        // --- ambil gudang asal & tanggal header (pakai utk ledger) ---
        String kdDari = null, tglHeader = null;
        try (PreparedStatement ps = koneksi.prepareStatement(
                "SELECT dari, tanggal FROM ipsrspengeluaran WHERE no_keluar=?")) {
            ps.setString(1, noKeluar);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    kdDari    = rs.getString("dari");
                    tglHeader = rs.getString("tanggal"); // pastikan format yyyy-MM-dd
                }
            }
        }
        if (kdDari == null || kdDari.trim().isEmpty()) {
            koneksi.rollback(); koneksi.setAutoCommit(true);
            JOptionPane.showMessageDialog(null, "Gudang asal tidak ditemukan untuk " + noKeluar);
            return;
        }
        if (tglHeader == null || tglHeader.length() < 10) {
            // fallback ke hari ini jika format tidak valid
            tglHeader = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        }

        // total jurnal pembalik
        double totalJurnal = 0.0;
        try (PreparedStatement ps = koneksi.prepareStatement(
                "SELECT COALESCE(SUM(total),0) FROM ipsrsdetailpengeluaran WHERE no_keluar=?")) {
            ps.setString(1, noKeluar);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) totalJurnal = rs.getDouble(1);
            }
        }

        final String SQL_MAP = 
            "SELECT kode_brng, kd_bangsal, batch_id, no_faktur, qty, urut " +
            "FROM ipsrs_pengeluaran_batchlog WHERE no_keluar=? ORDER BY kode_brng, urut";

        final String SQL_UP_STOKBATCH =
            "UPDATE stok_batch SET sisa = sisa + ? " +
            "WHERE kode_brng=? AND batch_id=? AND no_faktur=? AND (sisa + ?) <= jumlah";

        final String SQL_UP_GDG =
            "UPDATE gudangipsrs SET stok = stok + ? " +
            "WHERE kd_bangsal=? AND kode_brng=? AND batch_id=? AND no_faktur=?";

        final String SQL_INS_GDG =
            "INSERT INTO gudangipsrs (kode_brng,kd_bangsal,stok,batch_id,no_faktur) VALUES (?,?,?,?,?)";

        final String SQL_FALLBACK_DETAIL =
            "SELECT kode_brng, SUM(jumlah) AS qty FROM ipsrsdetailpengeluaran " +
            "WHERE no_keluar=? GROUP BY kode_brng";

        String jamNow  = new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
        String petugas = akses.getkode();  
       
        boolean sukses = true;
        int processedBatchRows = 0;

        // --- proses batchlog (FIFO rollback + ledger) ---
        try (PreparedStatement psMap = koneksi.prepareStatement(SQL_MAP);
             PreparedStatement upSB  = koneksi.prepareStatement(SQL_UP_STOKBATCH);
             PreparedStatement upGDG = koneksi.prepareStatement(SQL_UP_GDG);
             PreparedStatement inGDG = koneksi.prepareStatement(SQL_INS_GDG)) {

            psMap.setString(1, noKeluar);
            try (ResultSet rl = psMap.executeQuery()) {
                while (rl.next()) {
                    processedBatchRows++;

                    String kode  = rl.getString("kode_brng");
                    String batch = rl.getString("batch_id");
                    String fakt  = rl.getString("no_faktur");
                    double qty   = rl.getDouble("qty");   // keluar saat simpan → tambah saat void

                    // stok_batch: kembalikan sisa
                    upSB.setDouble(1, qty);
                    upSB.setString(2, kode);
                    upSB.setString(3, batch);
                    upSB.setString(4, fakt);
                    upSB.setDouble(5, qty);
                    int affSB = upSB.executeUpdate();
                    if (affSB <= 0) {
                        sukses = false;
                        JOptionPane.showMessageDialog(null,
                            "Gagal restore stok_batch untuk " + kode + " (" + batch + "/" + fakt + ")");
                        break;
                    }

                    // gudangipsrs: update / insert
                    upGDG.setDouble(1, qty);
                    upGDG.setString(2, kdDari);
                    upGDG.setString(3, kode);
                    upGDG.setString(4, batch);
                    upGDG.setString(5, fakt);
                    int affGDG = upGDG.executeUpdate();
                    if (affGDG <= 0) {
                        try (PreparedStatement in = koneksi.prepareStatement(SQL_INS_GDG)) {
                            in.setString(1, kode);
                            in.setString(2, kdDari);
                            in.setDouble(3, qty);
                            in.setString(4, batch);
                            in.setString(5, fakt);
                            in.executeUpdate();
                        }
                    }

                    // ledger: MASUK (status=Hapus), tanggal = tanggal header
                    logIpsrsLedger(kode, qty, 0.0, tglHeader, jamNow, petugas, true);
                }
            }
        }

        // --- Fallback: jika TIDAK ADA batchlog (processedBatchRows = 0) ---
        if (sukses && processedBatchRows == 0) {
            int fallbackRows = 0;

            try (PreparedStatement psDet = koneksi.prepareStatement(SQL_FALLBACK_DETAIL)) {
                psDet.setString(1, noKeluar);
                try (ResultSet rsd = psDet.executeQuery()) {
                    while (rsd.next()) {
                        fallbackRows++;
                        String kode = rsd.getString("kode_brng");
                        double qty  = rsd.getDouble("qty");

                        // Pulihkan stok agregat gudang (tanpa batch_id/no_faktur)
                        // Jika tabel gudangipsrs mewajibkan batch_id/no_faktur NOT NULL,
                        // pakai string kosong "" sebagai nilai default konsisten.
                        // UPDATE
                        int aff = 0;
                        try (PreparedStatement up = koneksi.prepareStatement(
                                "UPDATE gudangipsrs SET stok = stok + ? " +
                                "WHERE kd_bangsal=? AND kode_brng=? AND (batch_id='' OR batch_id IS NULL) AND (no_faktur='' OR no_faktur IS NULL)")) {
                            up.setDouble(1, qty);
                            up.setString(2, kdDari);
                            up.setString(3, kode);
                            aff = up.executeUpdate();
                        }
                        if (aff <= 0) {
                            // INSERT baris agregat
                            try (PreparedStatement in = koneksi.prepareStatement(
                                    "INSERT INTO gudangipsrs (kode_brng,kd_bangsal,stok,batch_id,no_faktur) VALUES (?,?,?,?,?)")) {
                                in.setString(1, kode);
                                in.setString(2, kdDari);
                                in.setDouble(3, qty);
                                in.setString(4, "");  // atau NULL bila kolom nullable
                                in.setString(5, "");
                                in.executeUpdate();
                            }
                        }

                        // Ledger MASUK (status=Hapus), tanggal = tanggal header
                        logIpsrsLedger(kode, qty, 0.0, tglHeader, jamNow, petugas, true);
                    }
                }
            }

            // opsional: log untukmu
            System.out.println("[VOID IPSRS] batchlog=0; fallback detail rows = " + fallbackRows);
        } else {
            System.out.println("[VOID IPSRS] processed batch rows = " + processedBatchRows);
        }

        if (!sukses) { koneksi.rollback(); koneksi.setAutoCommit(true); return; }

        // --- Jurnal pembalik (tampjurnal) ---
        try (Statement st = koneksi.createStatement()) {
            st.executeUpdate("DELETE FROM tampjurnal");
        }
        String akunPersediaan = "", akunKontra = "";
        try (Statement st = koneksi.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT Stok_Keluar_Ipsrs, Kontra_Stok_Keluar_Ipsrs FROM set_akun LIMIT 1")) {
            if (rs.next()) { akunPersediaan = rs.getString(1); akunKontra = rs.getString(2); }
        }
        try (PreparedStatement insTJ = koneksi.prepareStatement(
                "INSERT INTO tampjurnal (kd_rek, nm_rek, debet, kredit) VALUES (?,?,?,?)")) {
            // DR Persediaan (pembalik)
            insTJ.setString(1, akunPersediaan);
            insTJ.setString(2, "PERSEDIAAN BARANG IPSRS");
            insTJ.setString(3, "0");
            insTJ.setString(4, String.valueOf(totalJurnal));
            insTJ.executeUpdate();
            // CR Kas/Biaya (pembalik)
            insTJ.setString(1, akunKontra);
            insTJ.setString(2, "KAS / BIAYA");
            insTJ.setString(3, String.valueOf(totalJurnal));
            insTJ.setString(4, "0");
            insTJ.executeUpdate();
        }

        // --- Hapus mapping + detail + header ---
        try (PreparedStatement d1 = koneksi.prepareStatement(
                 "DELETE FROM ipsrs_pengeluaran_batchlog WHERE no_keluar=?");
             PreparedStatement d2 = koneksi.prepareStatement(
                 "DELETE FROM ipsrsdetailpengeluaran WHERE no_keluar=?");
             PreparedStatement d3 = koneksi.prepareStatement(
                 "DELETE FROM ipsrspengeluaran WHERE no_keluar=?")) {
            d1.setString(1, noKeluar); d1.executeUpdate();
            d2.setString(1, noKeluar); d2.executeUpdate();
            d3.setString(1, noKeluar); d3.executeUpdate();
        }

        koneksi.commit();
        koneksi.setAutoCommit(true);

        tampil();
        JOptionPane.showMessageDialog(null, "Transaksi " + noKeluar + " berhasil dibatalkan & stok dipulihkan.");

    } catch (Exception e) {
        e.printStackTrace();
        try { koneksi.rollback(); } catch (Exception ig) {}
        try { koneksi.setAutoCommit(true); } catch (Exception ig) {}
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat pembatalan:\n" + e.getMessage());
    }
}//GEN-LAST:event_ppHapusActionPerformed

    private void btnJenisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJenisActionPerformed
        akses.setform("DlgCariPembelianIpsrs");
        barang.jenis.isCek();
        barang.jenis.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        barang.jenis.setLocationRelativeTo(internalFrame1);
        barang.jenis.setVisible(true);
    }//GEN-LAST:event_btnJenisActionPerformed

    private void kdjenisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdjenisKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select nm_jenis from ipsrsjenisbarang where kd_jenis=?", nmjenis,kdjenis.getText());
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            kdbar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            TCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnJenisActionPerformed(null);
        }
    }//GEN-LAST:event_kdjenisKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==0){
            tampil();
        }else if(TabRawat.getSelectedIndex()==1){
            tampil2();
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            IPSRSCariPengeluaran dialog = new IPSRSCariPengeluaran(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Label LTotal;
    private widget.TextBox NoKeluar;
    private widget.TextBox TCari;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal TglBeli1;
    private widget.Tanggal TglBeli2;
    private widget.Button btnBarang;
    private widget.Button btnJenis;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.TextBox kdbar;
    private widget.TextBox kdjenis;
    private widget.TextBox kdptg;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label15;
    private widget.Label label17;
    private widget.Label label7;
    private widget.Label label9;
    private widget.TextBox nmbar;
    private widget.TextBox nmjenis;
    private widget.TextBox nmptg;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private widget.panelisi panelisi4;
    private javax.swing.JMenuItem ppHapus;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.Table tbDokter;
    private widget.Table tbDokter2;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
      Valid.tabelKosong(tabMode);
    PreparedStatement ps = null, ps2 = null;
    ResultSet rs = null, rs2 = null;

    try {
        // Header: tarik 1 baris per dokumen (no_keluar) + nama petugas + nama gudang dari/ke
        String sqlHeader =
            "SELECT p.tanggal, p.no_keluar, p.keterangan, p.nip, pt.nama AS nama_petugas, " +
            "       p.dari, p.ke, bd.nm_bangsal AS nm_dari, bk.nm_bangsal AS nm_ke " +
            "FROM ipsrspengeluaran p " +
            "INNER JOIN petugas pt ON p.nip = pt.nip " +
            "LEFT JOIN bangsal bd ON bd.kd_bangsal = p.dari " +
            "LEFT JOIN bangsal bk ON bk.kd_bangsal = p.ke " +
            "WHERE p.tanggal BETWEEN ? AND ? " +
            "  AND p.no_keluar LIKE ? " +
            "  AND pt.nama LIKE ? " +
            "  AND (p.no_keluar LIKE ? OR p.keterangan LIKE ? OR p.nip LIKE ? OR pt.nama LIKE ?) " +
            "ORDER BY p.tanggal, p.no_keluar";

        ps = koneksi.prepareStatement(sqlHeader);
        ps.setString(1, Valid.SetTgl(TglBeli1.getSelectedItem() + ""));
        ps.setString(2, Valid.SetTgl(TglBeli2.getSelectedItem() + ""));
        ps.setString(3, "%" + NoKeluar.getText().trim() + "%");
        ps.setString(4, "%" + nmptg.getText().trim() + "%");

        String kw = "%" + TCari.getText().trim() + "%";
        ps.setString(5, kw);
        ps.setString(6, kw);
        ps.setString(7, kw);
        ps.setString(8, kw);

        rs = ps.executeQuery();

        ttltagihan = 0.0;

        while (rs.next()) {
            String tgl = rs.getString("tanggal");
            String no  = rs.getString("no_keluar");
            String ket = rs.getString("keterangan");
            String nip = rs.getString("nip");
            String npt = rs.getString("nama_petugas");
            String kdDari = rs.getString("dari");
            String kdKe   = rs.getString("ke");
            String nmDari = rs.getString("nm_dari") == null ? "" : rs.getString("nm_dari");
            String nmKe   = rs.getString("nm_ke")   == null ? "" : rs.getString("nm_ke");

            // Baris header dokumen (barang/satuan/jml/harga/total dikosongkan)
            tabMode.addRow(new Object[] {
                tgl, no, ket, nip + ", " + npt,
                kdDari + (nmDari.isEmpty() ? "" : " - " + nmDari),
                kdKe   + (nmKe.isEmpty()   ? "" : " - " + nmKe),
                "Stok Keluar :", "", "", "", ""
            });

            // Detail: per barang
            String sqlDetail =
                "SELECT d.kode_brng, b.nama_brng, d.kode_sat, ks.satuan, d.jumlah, d.harga, d.total " +
                "FROM ipsrsdetailpengeluaran d " +
                "INNER JOIN ipsrsbarang b ON d.kode_brng = b.kode_brng " +
                "LEFT JOIN kodesatuan ks ON d.kode_sat = ks.kode_sat " +
                "WHERE d.no_keluar = ? " +
                "  AND (d.kode_brng LIKE ? OR b.nama_brng LIKE ? OR d.kode_sat LIKE ? OR ks.satuan LIKE ?) " +
                "ORDER BY d.kode_brng";

            ps2 = koneksi.prepareStatement(sqlDetail);
            ps2.setString(1, no);
            ps2.setString(2, kw);
            ps2.setString(3, kw);
            ps2.setString(4, kw);
            ps2.setString(5, kw);

            rs2 = ps2.executeQuery();

            int noUrut = 1;
            double totalDokumen = 0.0;

            while (rs2.next()) {
                String kode = rs2.getString("kode_brng");
                String nama = rs2.getString("nama_brng");
                String ksat = rs2.getString("kode_sat");
                String sat  = rs2.getString("satuan");
                double jml  = rs2.getDouble("jumlah");
                double hrg  = rs2.getDouble("harga");
                double tot  = rs2.getDouble("total");

                totalDokumen += tot;
                ttltagihan   += tot;

                tabMode.addRow(new Object[] {
                    "", "", "", "", "", "",
                    noUrut + ". " + kode + ", " + nama,
                    ksat + (sat == null ? "" : ", " + sat),
                    Valid.SetAngka(jml),
                    Valid.SetAngka(hrg),
                    Valid.SetAngka(tot)
                });
                noUrut++;
            }

            // baris subtotal dokumen
            tabMode.addRow(new Object[] {
                "", "", "", "", "", "",
                "Total", "", "", "", Valid.SetAngka(totalDokumen)
            });

            // tutup rs2/ps2 iterasi ini
            if (rs2 != null) { rs2.close(); rs2 = null; }
            if (ps2 != null) { ps2.close(); ps2 = null; }
        }

        LTotal.setText("" + Valid.SetAngka(ttltagihan));

    } catch (Exception e) {
        System.out.println("Notif tampil cari pengeluaran : " + e);
    } finally {
        try { if (rs  != null) rs.close(); } catch (Exception ig) {}
        try { if (ps  != null) ps.close(); } catch (Exception ig) {}
        try { if (rs2 != null) rs2.close(); } catch (Exception ig) {}
        try { if (ps2 != null) ps2.close(); } catch (Exception ig) {}
    }
    }

    public void emptTeks() {
        kdbar.setText("");
        nmbar.setText("");
        kdbar.requestFocus();        
    }
    
    public void isCek(){
        BtnPrint.setEnabled(akses.getipsrs_stok_keluar());
    }
    
    private void tampil2(){
        Valid.tabelKosong(tabMode2);
        try {
            ps=koneksi.prepareStatement(
                    "select ipsrspengeluaran.no_keluar,ipsrspengeluaran.tanggal,ipsrspengeluaran.nip,"+
                    "ipsrspengeluaran.keterangan,petugas.nama,ipsrsdetailpengeluaran.kode_brng,"+
                    "ipsrsbarang.nama_brng,kodesatuan.satuan,ipsrsdetailpengeluaran.jumlah,"+
                    "ipsrsdetailpengeluaran.harga,ipsrsdetailpengeluaran.total from ipsrspengeluaran "+
                    "inner join ipsrsdetailpengeluaran on ipsrspengeluaran.no_keluar=ipsrsdetailpengeluaran.no_keluar "+
                    "inner join petugas on ipsrspengeluaran.nip=petugas.nip "+
                    "inner join ipsrsbarang on ipsrsdetailpengeluaran.kode_brng=ipsrsbarang.kode_brng "+
                    "inner join kodesatuan on ipsrsdetailpengeluaran.kode_sat=kodesatuan.kode_sat "+
                    "where ipsrspengeluaran.tanggal between ? and ? and ipsrspengeluaran.no_keluar like ? and petugas.nama like ?  and ipsrsbarang.jenis like ? and ipsrsbarang.nama_brng like ? and "+
                    "(ipsrspengeluaran.no_keluar like ? or ipsrspengeluaran.keterangan like ? or ipsrspengeluaran.nip like ? or petugas.nama like ? or ipsrsbarang.jenis like ? or "+
                    "ipsrsdetailpengeluaran.kode_brng like ? or ipsrsbarang.nama_brng like ? or ipsrsdetailpengeluaran.kode_sat like ? or kodesatuan.satuan like ?) "+
                    " order by ipsrspengeluaran.tanggal,ipsrspengeluaran.no_keluar ");
            try {
                ps.setString(1,Valid.SetTgl(TglBeli1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(TglBeli2.getSelectedItem()+""));
                ps.setString(3,"%"+NoKeluar.getText()+"%");
                ps.setString(4,"%"+nmptg.getText()+"%");
                ps.setString(5,"%"+kdjenis.getText()+"%");
                ps.setString(6,"%"+nmbar.getText()+"%");
                ps.setString(7,"%"+TCari.getText()+"%");
                ps.setString(8,"%"+TCari.getText()+"%");
                ps.setString(9,"%"+TCari.getText()+"%");
                ps.setString(10,"%"+TCari.getText()+"%");
                ps.setString(11,"%"+TCari.getText()+"%");
                ps.setString(12,"%"+TCari.getText()+"%");
                ps.setString(13,"%"+TCari.getText()+"%");
                ps.setString(14,"%"+TCari.getText()+"%");
                ps.setString(15,"%"+TCari.getText()+"%");
                rs=ps.executeQuery();
                ttltagihan=0;
                while(rs.next()){
                    ttltagihan=ttltagihan+rs.getDouble("total");
                    tabMode2.addRow(new Object[]{
                        rs.getString("no_keluar"),rs.getString("tanggal"),rs.getString("nip"),
                        rs.getString("nama"),rs.getString("keterangan"),rs.getString("kode_brng"),
                        rs.getString("nama_brng"),rs.getString("satuan"),rs.getDouble("jumlah"),
                        rs.getDouble("harga"),rs.getDouble("total")
                    });
                }
                LTotal.setText(""+Valid.SetAngka(ttltagihan));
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

   

    private static class SString {

        public SString() {
        }
    }
    
}
