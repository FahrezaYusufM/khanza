/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgRujuk.java
 *
 * Created on 31 Mei 10, 20:19:56
 */

package laporan;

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
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariPegawai;
import kepegawaian.DlgCariPetugas;
import rekammedis.MasterCariTemplateLaporanOperasi;
import simrskhanza.DlgCariTagihanOperasi;
import kepegawaian.DlgCariDokter;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.net.URL;


/**
 *
 * @author perpustakaan
 */
public final class DlgLaporanOperasiRalan extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private Date date = new Date();
    private String norawatibu="",mulai="";
    private String finger="",finger2="",finger3="";
    private MasterCariTemplateLaporanOperasi template=new MasterCariTemplateLaporanOperasi(null,false);
//    private DlgCariPegawai pegawai=new DlgCariPegawai(null,false);
//    private DlgCariPegawai pegawai1=new DlgCariPegawai(null,false);
    public  DlgCariDokter dokter=new DlgCariDokter(null,false);
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private DlgCariPetugas petugas1=new DlgCariPetugas(null,false);
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public DlgLaporanOperasiRalan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        btnTemplate.setVisible(false);
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No. Rawat","No. Rekam Medis","Nama Pasien","Kode Dokter Ahli","Nama Dokter Ahli",
                "Kode Dokter Asisten","Nama Dokter Asisten","Kode Perawat","Nama Perawat",
                "Tanggal",
                "Diagnosa Pre Operasi","Diagnosa Post Operasi","Jaringan di-Eksisi / -Insisi",
                "Permintaan PA","Pendarahan",
                "Macam Operasi","Ket. Operasi", 
                "Mulai Operasi","Selesai Operasi","Lama Operasi"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 20; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(100);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(200);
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
                column.setPreferredWidth(150);
            }else if(i==18){
                column.setPreferredWidth(150);
            }else if(i==19){
                column.setPreferredWidth(150);
            }else if(i==20){
                column.setPreferredWidth(150);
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
                    PreOp.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),2).toString());
                    PostOp.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),3).toString());
                    Jaringan.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),4).toString());
                    DikirimPA.setSelectedItem(template.getTable().getValueAt(template.getTable().getSelectedRow(),5).toString());
                    Laporan.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),6).toString());
                    Laporan.requestFocus();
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
                    kd_perawat.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    nm_perawat.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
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
        
        petugas1.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas1.getTable().getSelectedRow()!= -1){                   
                    kd_asisten.setText(petugas1.getTable().getValueAt(petugas1.getTable().getSelectedRow(),0).toString());
                    nm_asisten.setText(petugas1.getTable().getValueAt(petugas1.getTable().getSelectedRow(),1).toString());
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
                    kd_dokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    nm_dokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString()); 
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
        BtnEdit = new widget.Button();
        BtnHapus = new widget.Button();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel16 = new widget.Label();
        TglCari = new widget.Tanggal();
        jLabel21 = new widget.Label();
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
        jLabel3 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        label12 = new widget.Label();
        PreOp = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel11 = new widget.Label();
        PostOp = new widget.TextBox();
        jLabel8 = new widget.Label();
        Jaringan = new widget.TextBox();
        jLabel9 = new widget.Label();
        DikirimPA = new widget.ComboBox();
        scrollPane2 = new widget.ScrollPane();
        Laporan = new widget.TextArea();
        jLabel12 = new widget.Label();
        btnTemplate = new widget.Button();
        Pendarahan = new widget.TextBox();
        jLabel15 = new widget.Label();
        jLabel17 = new widget.Label();
        label13 = new widget.Label();
        label14 = new widget.Label();
        label15 = new widget.Label();
        label16 = new widget.Label();
        label17 = new widget.Label();
        label18 = new widget.Label();
        kd_dokter = new widget.TextBox();
        nm_dokter = new widget.TextBox();
        kd_asisten = new widget.TextBox();
        nm_asisten = new widget.TextBox();
        nm_perawat = new widget.TextBox();
        kd_perawat = new widget.TextBox();
        btnTemplate1 = new widget.Button();
        btnTemplate2 = new widget.Button();
        btnTemplate3 = new widget.Button();
        DTPTgl = new widget.Tanggal();
        JamMulai = new widget.ComboBox();
        MenitMulai = new widget.ComboBox();
        DetikMulai = new widget.ComboBox();
        JamSelesai = new widget.ComboBox();
        MenitSelesai = new widget.ComboBox();
        DetikSelesai = new widget.ComboBox();
        JamLama = new widget.ComboBox();
        MenitLama = new widget.ComboBox();
        DetikLama = new widget.ComboBox();
        scrollPane3 = new widget.ScrollPane();
        macamOperasi = new widget.TextArea();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        FormPhoto = new widget.PanelBiasa();
        FormPass3 = new widget.PanelBiasa();
        btnAmbil = new widget.Button();
        BtnRefreshPhoto1 = new widget.Button();
        tabFoto = new widget.TabPane();
        Scroll5 = new widget.ScrollPane();
        pre = new javax.swing.JLabel();
        Scroll7 = new widget.ScrollPane();
        post = new javax.swing.JLabel();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianMedis.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianMedis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianMedis.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianMedis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianMedis.setText("Cetak Laporan Operasi");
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Laporan Operasi Rawat Jalan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setEnabled(false);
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

        jLabel16.setText("Tanggal : ");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel16);

        TglCari.setDisplayFormat("dd-MM-yyyy");
        TglCari.setName("TglCari"); // NOI18N
        TglCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TglCari);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        TglCari2.setForeground(new java.awt.Color(50, 70, 50));
        TglCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "04-03-2025" }));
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
        FormInput.setPreferredSize(new java.awt.Dimension(100, 290));
        FormInput.setLayout(null);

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

        label12.setText("Nama Perawat : ");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label12);
        label12.setBounds(40, 110, 110, 23);

        PreOp.setHighlighter(null);
        PreOp.setName("PreOp"); // NOI18N
        PreOp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PreOpKeyPressed(evt);
            }
        });
        FormInput.add(PreOp);
        PreOp.setBounds(150, 170, 256, 23);

        jLabel10.setText("Diagnosis Pre-operatif :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 170, 145, 23);

        jLabel11.setText("Diagnosis Post-operatif :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 200, 145, 23);

        PostOp.setHighlighter(null);
        PostOp.setName("PostOp"); // NOI18N
        PostOp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PostOpKeyPressed(evt);
            }
        });
        FormInput.add(PostOp);
        PostOp.setBounds(150, 200, 256, 23);

        jLabel8.setText("Jaringan di-Eksisi / -Insisi :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(0, 230, 145, 23);

        Jaringan.setHighlighter(null);
        Jaringan.setName("Jaringan"); // NOI18N
        Jaringan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JaringanKeyPressed(evt);
            }
        });
        FormInput.add(Jaringan);
        Jaringan.setBounds(150, 230, 256, 23);

        jLabel9.setText("Dikirim Pemeriksaan PA :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 260, 145, 23);

        DikirimPA.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        DikirimPA.setName("DikirimPA"); // NOI18N
        DikirimPA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DikirimPAKeyPressed(evt);
            }
        });
        FormInput.add(DikirimPA);
        DikirimPA.setBounds(150, 260, 130, 23);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane2.setName("scrollPane2"); // NOI18N

        Laporan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Laporan.setColumns(20);
        Laporan.setRows(5);
        Laporan.setName("Laporan"); // NOI18N
        scrollPane2.setViewportView(Laporan);

        FormInput.add(scrollPane2);
        scrollPane2.setBounds(550, 170, 300, 112);

        jLabel12.setText("Keterangan Operasi :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(400, 170, 140, 23);

        btnTemplate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnTemplate.setMnemonic('2');
        btnTemplate.setToolTipText("Alt+2");
        btnTemplate.setName("btnTemplate"); // NOI18N
        btnTemplate.setPreferredSize(new java.awt.Dimension(28, 23));
        btnTemplate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTemplateActionPerformed(evt);
            }
        });
        FormInput.add(btnTemplate);
        btnTemplate.setBounds(510, 200, 28, 23);

        Pendarahan.setHighlighter(null);
        Pendarahan.setName("Pendarahan"); // NOI18N
        Pendarahan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PendarahanKeyPressed(evt);
            }
        });
        FormInput.add(Pendarahan);
        Pendarahan.setBounds(150, 290, 256, 23);

        jLabel15.setText("Nama Macam Operasi : ");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(20, 320, 130, 23);

        jLabel17.setText("Estimasi Keluaran Darah : ");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(20, 290, 130, 23);

        label13.setText("Jam Operasi : ");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label13);
        label13.setBounds(40, 390, 110, 23);

        label14.setText("s.d. ");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(350, 390, 30, 23);

        label15.setText("Lama Operasi Berlangsung : ");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label15);
        label15.setBounds(0, 420, 150, 23);

        label16.setText("Tanggal Operasi : ");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label16);
        label16.setBounds(40, 140, 110, 23);

        label17.setText("Nama Ahli Bedah : ");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label17);
        label17.setBounds(40, 50, 110, 23);

        label18.setText("Nama Asisten : ");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label18);
        label18.setBounds(40, 80, 110, 23);

        kd_dokter.setHighlighter(null);
        kd_dokter.setName("kd_dokter"); // NOI18N
        kd_dokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kd_dokterKeyPressed(evt);
            }
        });
        FormInput.add(kd_dokter);
        kd_dokter.setBounds(150, 50, 110, 23);

        nm_dokter.setEditable(false);
        nm_dokter.setHighlighter(null);
        nm_dokter.setName("nm_dokter"); // NOI18N
        FormInput.add(nm_dokter);
        nm_dokter.setBounds(260, 50, 220, 23);

        kd_asisten.setHighlighter(null);
        kd_asisten.setName("kd_asisten"); // NOI18N
        kd_asisten.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kd_asistenKeyPressed(evt);
            }
        });
        FormInput.add(kd_asisten);
        kd_asisten.setBounds(150, 80, 110, 23);

        nm_asisten.setEditable(false);
        nm_asisten.setHighlighter(null);
        nm_asisten.setName("nm_asisten"); // NOI18N
        FormInput.add(nm_asisten);
        nm_asisten.setBounds(260, 80, 220, 23);

        nm_perawat.setEditable(false);
        nm_perawat.setHighlighter(null);
        nm_perawat.setName("nm_perawat"); // NOI18N
        FormInput.add(nm_perawat);
        nm_perawat.setBounds(260, 110, 220, 23);

        kd_perawat.setHighlighter(null);
        kd_perawat.setName("kd_perawat"); // NOI18N
        kd_perawat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kd_perawatKeyPressed(evt);
            }
        });
        FormInput.add(kd_perawat);
        kd_perawat.setBounds(150, 110, 110, 23);

        btnTemplate1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnTemplate1.setMnemonic('2');
        btnTemplate1.setToolTipText("Alt+2");
        btnTemplate1.setName("btnTemplate1"); // NOI18N
        btnTemplate1.setPreferredSize(new java.awt.Dimension(28, 23));
        btnTemplate1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTemplate1ActionPerformed(evt);
            }
        });
        FormInput.add(btnTemplate1);
        btnTemplate1.setBounds(480, 110, 28, 23);

        btnTemplate2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnTemplate2.setMnemonic('2');
        btnTemplate2.setToolTipText("Alt+2");
        btnTemplate2.setName("btnTemplate2"); // NOI18N
        btnTemplate2.setPreferredSize(new java.awt.Dimension(28, 23));
        btnTemplate2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTemplate2ActionPerformed(evt);
            }
        });
        FormInput.add(btnTemplate2);
        btnTemplate2.setBounds(480, 50, 28, 23);

        btnTemplate3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnTemplate3.setMnemonic('2');
        btnTemplate3.setToolTipText("Alt+2");
        btnTemplate3.setName("btnTemplate3"); // NOI18N
        btnTemplate3.setPreferredSize(new java.awt.Dimension(28, 23));
        btnTemplate3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTemplate3ActionPerformed(evt);
            }
        });
        FormInput.add(btnTemplate3);
        btnTemplate3.setBounds(480, 80, 28, 23);

        DTPTgl.setForeground(new java.awt.Color(50, 70, 50));
        DTPTgl.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "04-03-2025" }));
        DTPTgl.setDisplayFormat("dd-MM-yyyy");
        DTPTgl.setName("DTPTgl"); // NOI18N
        DTPTgl.setOpaque(false);
        DTPTgl.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPTglKeyPressed(evt);
            }
        });
        FormInput.add(DTPTgl);
        DTPTgl.setBounds(150, 140, 90, 23);

        JamMulai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        JamMulai.setName("JamMulai"); // NOI18N
        JamMulai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamMulaiKeyPressed(evt);
            }
        });
        FormInput.add(JamMulai);
        JamMulai.setBounds(150, 390, 62, 23);

        MenitMulai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        MenitMulai.setName("MenitMulai"); // NOI18N
        MenitMulai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitMulaiKeyPressed(evt);
            }
        });
        FormInput.add(MenitMulai);
        MenitMulai.setBounds(220, 390, 62, 23);

        DetikMulai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        DetikMulai.setName("DetikMulai"); // NOI18N
        DetikMulai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikMulaiKeyPressed(evt);
            }
        });
        FormInput.add(DetikMulai);
        DetikMulai.setBounds(290, 390, 62, 23);

        JamSelesai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        JamSelesai.setName("JamSelesai"); // NOI18N
        JamSelesai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamSelesaiKeyPressed(evt);
            }
        });
        FormInput.add(JamSelesai);
        JamSelesai.setBounds(380, 390, 62, 23);

        MenitSelesai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        MenitSelesai.setName("MenitSelesai"); // NOI18N
        MenitSelesai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitSelesaiKeyPressed(evt);
            }
        });
        FormInput.add(MenitSelesai);
        MenitSelesai.setBounds(450, 390, 62, 23);

        DetikSelesai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        DetikSelesai.setName("DetikSelesai"); // NOI18N
        DetikSelesai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikSelesaiKeyPressed(evt);
            }
        });
        FormInput.add(DetikSelesai);
        DetikSelesai.setBounds(520, 390, 62, 23);

        JamLama.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        JamLama.setName("JamLama"); // NOI18N
        JamLama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamLamaKeyPressed(evt);
            }
        });
        FormInput.add(JamLama);
        JamLama.setBounds(150, 420, 62, 23);

        MenitLama.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        MenitLama.setName("MenitLama"); // NOI18N
        MenitLama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitLamaKeyPressed(evt);
            }
        });
        FormInput.add(MenitLama);
        MenitLama.setBounds(220, 420, 62, 23);

        DetikLama.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        DetikLama.setName("DetikLama"); // NOI18N
        DetikLama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikLamaKeyPressed(evt);
            }
        });
        FormInput.add(DetikLama);
        DetikLama.setBounds(290, 420, 62, 23);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        macamOperasi.setColumns(20);
        macamOperasi.setRows(5);
        macamOperasi.setName("macamOperasi"); // NOI18N
        scrollPane3.setViewportView(macamOperasi);

        FormInput.add(scrollPane3);
        scrollPane3.setBounds(150, 320, 430, 60);

        scrollPane1.setViewportView(FormInput);

        PanelInput.add(scrollPane1, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(430, 43));
        PanelAccor.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccor.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setSelected(true);
        ChkAccor.setFocusable(false);
        ChkAccor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccor.setName("ChkAccor"); // NOI18N
        ChkAccor.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccor.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorActionPerformed(evt);
            }
        });
        PanelAccor.add(ChkAccor, java.awt.BorderLayout.WEST);

        FormPhoto.setBackground(new java.awt.Color(255, 255, 255));
        FormPhoto.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1), "Foto Pasien : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        FormPhoto.setName("FormPhoto"); // NOI18N
        FormPhoto.setPreferredSize(new java.awt.Dimension(115, 73));
        FormPhoto.setLayout(new java.awt.BorderLayout());

        FormPass3.setBackground(new java.awt.Color(255, 255, 255));
        FormPass3.setBorder(null);
        FormPass3.setName("FormPass3"); // NOI18N
        FormPass3.setPreferredSize(new java.awt.Dimension(115, 40));

        btnAmbil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        btnAmbil.setMnemonic('U');
        btnAmbil.setText("Ambil");
        btnAmbil.setToolTipText("Alt+U");
        btnAmbil.setName("btnAmbil"); // NOI18N
        btnAmbil.setPreferredSize(new java.awt.Dimension(100, 30));
        btnAmbil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAmbilActionPerformed(evt);
            }
        });
        FormPass3.add(btnAmbil);

        BtnRefreshPhoto1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/refresh.png"))); // NOI18N
        BtnRefreshPhoto1.setMnemonic('U');
        BtnRefreshPhoto1.setText("Refresh");
        BtnRefreshPhoto1.setToolTipText("Alt+U");
        BtnRefreshPhoto1.setName("BtnRefreshPhoto1"); // NOI18N
        BtnRefreshPhoto1.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnRefreshPhoto1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRefreshPhoto1ActionPerformed(evt);
            }
        });
        FormPass3.add(BtnRefreshPhoto1);

        FormPhoto.add(FormPass3, java.awt.BorderLayout.PAGE_END);

        tabFoto.setName("tabFoto"); // NOI18N
        tabFoto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabFotoMouseClicked(evt);
            }
        });

        Scroll5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll5.setName("Scroll5"); // NOI18N
        Scroll5.setOpaque(true);
        Scroll5.setPreferredSize(new java.awt.Dimension(200, 200));

        pre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pre.setName("pre"); // NOI18N
        Scroll5.setViewportView(pre);

        tabFoto.addTab("Pre Operasi", Scroll5);

        Scroll7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll7.setName("Scroll7"); // NOI18N
        Scroll7.setOpaque(true);
        Scroll7.setPreferredSize(new java.awt.Dimension(200, 200));

        post.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        post.setName("post"); // NOI18N
        Scroll7.setViewportView(post);

        tabFoto.addTab("Post Operasi", Scroll7);

        FormPhoto.add(tabFoto, java.awt.BorderLayout.PAGE_START);
        tabFoto.getAccessibleContext().setAccessibleName("Pre Operasi");

        PanelAccor.add(FormPhoto, java.awt.BorderLayout.CENTER);
        FormPhoto.getAccessibleContext().setAccessibleName("Foto Pasien : ");

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.EAST);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        } else{
            if(Sequel.menyimpantf2("laporan_operasi_ralan","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","laporan operasi ralan",15,new String[]{
                    TNoRw.getText(),Valid.SetTgl(DTPTgl.getSelectedItem()+""),kd_dokter.getText(),kd_asisten.getText(),kd_perawat.getText(),
                    PreOp.getText(),PostOp.getText(),Jaringan.getText(),DikirimPA.getSelectedItem().toString(),Pendarahan.getText(),macamOperasi.getText(),
                    Laporan.getText(),
                    JamMulai.getSelectedItem()+":"+MenitMulai.getSelectedItem()+":"+DetikMulai.getSelectedItem(),
                    JamSelesai.getSelectedItem()+":"+MenitSelesai.getSelectedItem()+":"+DetikSelesai.getSelectedItem(),
                    JamLama.getSelectedItem()+":"+MenitLama.getSelectedItem()+":"+DetikLama.getSelectedItem()
                })==true){
                    JOptionPane.showMessageDialog(null,"Laporan berhasil disimpan...");
                    tampil();
                    emptTeks();
            }else {
                JOptionPane.showMessageDialog(null,"Gagal menyimpan laporan...");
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
            if(Sequel.queryu2tf("delete from laporan_operasi_ralan where tanggal=? and no_rawat=?",2,new String[]{
                tbObat.getValueAt(tbObat.getSelectedRow(),8).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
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
            Sequel.mengedit("laporan_operasi_ralan","tanggal=? and no_rawat=?","no_rawat=?,tanggal=?,kd_dokter=?,kd_asisten=?,kd_perawat=?,diagnosa_preop=?,diagnosa_postop=?,jaringan_dieksekusi=?,permintaan_pa=?,estimasi_keluar_darah=?,macam_operasi=?,ket_operasi=?,mulaioperasi=?,selesaioperasi=?,lamaoperasi=?",17,new String[]{
                TNoRw.getText(),Valid.SetTgl(DTPTgl.getSelectedItem()+""),kd_dokter.getText(),kd_asisten.getText(),kd_perawat.getText(),
                PreOp.getText(),PostOp.getText(),Jaringan.getText(),DikirimPA.getSelectedItem().toString(),Pendarahan.getText(),macamOperasi.getText(),
                Laporan.getText(),
                JamMulai.getSelectedItem()+":"+MenitMulai.getSelectedItem()+":"+DetikMulai.getSelectedItem(),
                JamSelesai.getSelectedItem()+":"+MenitSelesai.getSelectedItem()+":"+DetikSelesai.getSelectedItem(),
                JamLama.getSelectedItem()+":"+MenitLama.getSelectedItem()+":"+DetikLama.getSelectedItem(),
                tbObat.getValueAt(tbObat.getSelectedRow(),8).toString(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            });
//            if(tabMode.getRowCount()!=0){
//                
//            }
            tampil();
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
                BtnPrint.setEnabled(true);
                if (tabFoto.getSelectedIndex()==0){
                    panggilPhoto();
                } else if (tabFoto.getSelectedIndex()==1){
                    panggilPhotoPost();
                }
            } catch (java.lang.NullPointerException e) {
            }
        } else {
            BtnPrint.setEnabled(false);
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

    private void PreOpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PreOpKeyPressed
//        Valid.pindah(evt,tgl2,PostOp);
    }//GEN-LAST:event_PreOpKeyPressed

    private void PostOpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PostOpKeyPressed
        Valid.pindah(evt,PreOp,Jaringan);
    }//GEN-LAST:event_PostOpKeyPressed

    private void JaringanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JaringanKeyPressed
        Valid.pindah(evt,PostOp,DikirimPA);
    }//GEN-LAST:event_JaringanKeyPressed

    private void DikirimPAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DikirimPAKeyPressed
        Valid.pindah(evt,Jaringan,Laporan);
    }//GEN-LAST:event_DikirimPAKeyPressed

    private void btnTemplateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTemplateActionPerformed
        template.emptTeks();
        template.isCek();
        template.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        template.setLocationRelativeTo(internalFrame1);
        template.setVisible(true);
    }//GEN-LAST:event_btnTemplateActionPerformed

    private void PendarahanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PendarahanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PendarahanKeyPressed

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

    private void TglCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglCariKeyPressed
//        Valid.pindah(evt, Tgl1,kdmem);
    }//GEN-LAST:event_TglCariKeyPressed

    private void kd_dokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kd_dokterKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kd_dokterKeyPressed

    private void kd_asistenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kd_asistenKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kd_asistenKeyPressed

    private void kd_perawatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kd_perawatKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kd_perawatKeyPressed

    private void btnTemplate1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTemplate1ActionPerformed
        petugas.emptTeks();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_btnTemplate1ActionPerformed

    private void btnTemplate2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTemplate2ActionPerformed
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setAlwaysOnTop(false);
        dokter.setVisible(true);
    }//GEN-LAST:event_btnTemplate2ActionPerformed

    private void btnTemplate3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTemplate3ActionPerformed
        petugas1.emptTeks();
        petugas1.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas1.setLocationRelativeTo(internalFrame1);
        petugas1.setAlwaysOnTop(false);
        petugas1.setVisible(true);
    }//GEN-LAST:event_btnTemplate3ActionPerformed

    private void DTPTglKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPTglKeyPressed
        Valid.pindah(evt,TCari,JamMulai);
    }//GEN-LAST:event_DTPTglKeyPressed

    private void JamMulaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamMulaiKeyPressed
        Valid.pindah(evt,DTPTgl,MenitMulai);
    }//GEN-LAST:event_JamMulaiKeyPressed

    private void MenitMulaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitMulaiKeyPressed
        Valid.pindah(evt,JamMulai,DetikMulai);
    }//GEN-LAST:event_MenitMulaiKeyPressed

    private void DetikMulaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikMulaiKeyPressed
        Valid.pindah(evt,MenitMulai,JamSelesai);
    }//GEN-LAST:event_DetikMulaiKeyPressed

    private void JamSelesaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamSelesaiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JamSelesaiKeyPressed

    private void MenitSelesaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitSelesaiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_MenitSelesaiKeyPressed

    private void DetikSelesaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikSelesaiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DetikSelesaiKeyPressed

    private void JamLamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamLamaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JamLamaKeyPressed

    private void MenitLamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitLamaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_MenitLamaKeyPressed

    private void DetikLamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikLamaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DetikLamaKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),2).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));
            finger2=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),4).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));
            finger3=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),6).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptLaporanOperasiRalan.jasper","report","::[ Laporan Operasi Rawat Jalan ]::",
                "SELECT   " +
"              laporan_operasi_ralan.no_rawat,   " +
"              pasien.nm_pasien,  " +
"              reg_periksa.umurdaftar, " +
"              reg_periksa.sttsumur, " +
"              pasien.tgl_lahir, " +
"              pasien.no_rkm_medis, " +
"              pasien.jk, " +
"				  laporan_operasi_ralan.kd_dokter, " +
"				  do.nm_dokter AS dokter_operasi,  " +
" 				  laporan_operasi_ralan.kd_asisten, " +
"   			  pa.nama AS nm_asisten,	  " +
" 				  laporan_operasi_ralan.kd_perawat, " +
"				  petugas.nama,  				   " +
"              laporan_operasi_ralan.tanggal,   " +
"              laporan_operasi_ralan.diagnosa_preop,   " +
"              laporan_operasi_ralan.diagnosa_postop,   " +
"              laporan_operasi_ralan.jaringan_dieksekusi, " +
"              laporan_operasi_ralan.permintaan_pa, " +
"              laporan_operasi_ralan.estimasi_keluar_darah, " +
"              laporan_operasi_ralan.macam_operasi, " +
"              laporan_operasi_ralan.ket_operasi, " +
"              laporan_operasi_ralan.mulaioperasi, " +
"              laporan_operasi_ralan.selesaioperasi, " +
"              laporan_operasi_ralan.lamaoperasi " +
"              FROM laporan_operasi_ralan  " +
"				  INNER JOIN reg_periksa ON reg_periksa.no_rawat = laporan_operasi_ralan.no_rawat " +
"				  INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis " +
"				  INNER JOIN dokter do ON do.kd_dokter = laporan_operasi_ralan.kd_dokter " +
"				  INNER JOIN petugas pa ON pa.nip = laporan_operasi_ralan.kd_asisten				   " +
"				  INNER JOIN petugas ON petugas.nip = laporan_operasi_ralan.kd_perawat " +
                "where laporan_operasi_ralan.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                "and laporan_operasi_ralan.tanggal='"+tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()+"'",param);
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
            param.put("logo2",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),2).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));
            finger2=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),4).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));
            finger3=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),6).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptLaporanOperasiRalan.jasper","report","::[ Laporan Operasi Rawat Jalan ]::",
                "SELECT     " +
"              laporan_operasi_ralan.no_rawat,     " +
"              pasien.nm_pasien,    " +
"              reg_periksa.umurdaftar,   " +
"              reg_periksa.sttsumur,   " +
"              pasien.tgl_lahir,   " +
"              pasien.no_rkm_medis,   " +
"              pasien.jk,   " +
"				  laporan_operasi_ralan.kd_dokter,   " +
"				  do.nm_dokter AS dokter_operasi,    " +
" 				  laporan_operasi_ralan.kd_asisten,   " +
"   			  pa.nama AS nm_asisten,	    " +
" 				  laporan_operasi_ralan.kd_perawat,   " +
"				  petugas.nama,  				     " +
"              laporan_operasi_ralan.tanggal,     " +
"              laporan_operasi_ralan.diagnosa_preop,     " +
"              laporan_operasi_ralan.diagnosa_postop,     " +
"              laporan_operasi_ralan.jaringan_dieksekusi,   " +
"              laporan_operasi_ralan.permintaan_pa,   " +
"              laporan_operasi_ralan.estimasi_keluar_darah,   " +
"              laporan_operasi_ralan.macam_operasi,   " +
"              laporan_operasi_ralan.ket_operasi,   " +
"              laporan_operasi_ralan.mulaioperasi,   " +
"              laporan_operasi_ralan.selesaioperasi,   " +
"              laporan_operasi_ralan.lamaoperasi, " +
"				  foto_preop.photo AS photopre, " +
"				  foto_postop.photo AS photopost   " +
"              FROM laporan_operasi_ralan    " +
"				  INNER JOIN reg_periksa ON reg_periksa.no_rawat = laporan_operasi_ralan.no_rawat   " +
"				  INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis   " +
"				  INNER JOIN dokter do ON do.kd_dokter = laporan_operasi_ralan.kd_dokter   " +
"				  INNER JOIN petugas pa ON pa.nip = laporan_operasi_ralan.kd_asisten				     " +
"				  INNER JOIN petugas ON petugas.nip = laporan_operasi_ralan.kd_perawat " +
"				  LEFT JOIN foto_preop ON foto_preop.no_rawat = laporan_operasi_ralan.no_rawat " +
"				  LEFT JOIN foto_postop ON foto_postop.no_rawat = laporan_operasi_ralan.no_rawat " +
                "where laporan_operasi_ralan.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                "and laporan_operasi_ralan.tanggal='"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isPhoto();
            panggilPhoto();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Silahkan pilih No.Persetujuan..!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void btnAmbilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAmbilActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            TCari.requestFocus();
        }else{
            if(tabFoto.getSelectedIndex()==0){
                if(Sequel.cariInteger("SELECT COUNT(*) FROM foto_preop WHERE foto_preop.no_rawat =?",TNoRw.getText())>0){
                    int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Sudah ada gambar pasien, Apakah Anda ingin menggantinya???","Konfirmasi",JOptionPane.YES_NO_OPTION);
                    if (dialogResult == JOptionPane.YES_OPTION) {
                        Sequel.queryu("delete from antri_fotopre");
                        Sequel.queryu("insert into antri_fotopre values('"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"','"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"')");
                        Sequel.queryu("delete from foto_preop where no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'");
                        Valid.panggilUrl("operasi/pre.php");
                    } else {
                        panggilPhoto();
                    }
                } else {
                    Sequel.queryu("delete from antri_fotopre");
                    Sequel.queryu("insert into antri_fotopre values('"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"','"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"')");
                    Sequel.queryu("delete from foto_preop where no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'");
                    Valid.panggilUrl("operasi/pre.php");
                }
            }else if (tabFoto.getSelectedIndex()==1){
                if(Sequel.cariInteger("SELECT COUNT(*) FROM foto_postop WHERE foto_postop.no_rawat =?",TNoRw.getText())>0){
                    int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Sudah ada gambar pasien, Apakah Anda ingin menggantinya???","Konfirmasi",JOptionPane.YES_NO_OPTION);
                    if (dialogResult == JOptionPane.YES_OPTION) {
                        Sequel.queryu("delete from antri_fotopost");
                        Sequel.queryu("insert into antri_fotopost values('"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"','"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"')");
                        Sequel.queryu("delete from foto_postop where no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'");
                        Valid.panggilUrl("operasi/post.php");
                    } else {
                        panggilPhotoPost();
                    }
                } else {
                    Sequel.queryu("delete from antri_fotopost");
                    Sequel.queryu("insert into antri_fotopost values('"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"','"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"')");
                    Sequel.queryu("delete from foto_postop where no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'");
                    Valid.panggilUrl("operasi/post.php");
                }
            }else {
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");   
            }
        }
    }//GEN-LAST:event_btnAmbilActionPerformed

    private void BtnRefreshPhoto1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRefreshPhoto1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if (tabFoto.getSelectedIndex()==0){
                panggilPhoto();
            } else if (tabFoto.getSelectedIndex()==1){
                panggilPhotoPost();
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih No.Persetujuan terlebih dahulu..!!");
        }
    }//GEN-LAST:event_BtnRefreshPhoto1ActionPerformed

    private void tabFotoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabFotoMouseClicked
        if (tabFoto.getSelectedIndex()==0){
            panggilPhoto();
        } else if (tabFoto.getSelectedIndex()==1){
            panggilPhotoPost();
        }
    }//GEN-LAST:event_tabFotoMouseClicked

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgLaporanOperasiRalan dialog = new DlgLaporanOperasiRalan(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnRefreshPhoto1;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkAccor;
    private widget.CekBox ChkInput;
    private widget.Tanggal DTPTgl;
    private widget.ComboBox DetikLama;
    private widget.ComboBox DetikMulai;
    private widget.ComboBox DetikSelesai;
    private widget.ComboBox DikirimPA;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormPass3;
    private widget.PanelBiasa FormPhoto;
    private widget.ComboBox JamLama;
    private widget.ComboBox JamMulai;
    private widget.ComboBox JamSelesai;
    private widget.TextBox Jaringan;
    private widget.Label LCount;
    private widget.TextArea Laporan;
    private widget.ComboBox MenitLama;
    private widget.ComboBox MenitMulai;
    private widget.ComboBox MenitSelesai;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private widget.PanelBiasa PanelAccor;
    private javax.swing.JPanel PanelInput;
    private widget.TextBox Pendarahan;
    private widget.TextBox PostOp;
    private widget.TextBox PreOp;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll5;
    private widget.ScrollPane Scroll7;
    private widget.TextBox TCari;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal TglCari;
    private widget.Tanggal TglCari2;
    private widget.Button btnAmbil;
    private widget.Button btnTemplate;
    private widget.Button btnTemplate1;
    private widget.Button btnTemplate2;
    private widget.Button btnTemplate3;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel21;
    private widget.Label jLabel3;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.TextBox kd_asisten;
    private widget.TextBox kd_dokter;
    private widget.TextBox kd_perawat;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.Label label18;
    private widget.TextArea macamOperasi;
    private widget.TextBox nm_asisten;
    private widget.TextBox nm_dokter;
    private widget.TextBox nm_perawat;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private javax.swing.JLabel post;
    private javax.swing.JLabel pre;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.TabPane tabFoto;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                    "SELECT   " +
"              laporan_operasi_ralan.no_rawat,   " +
"              pasien.no_rkm_medis,   " +
"              pasien.nm_pasien,  " +
"				  laporan_operasi_ralan.kd_dokter, " +
"				  do.nm_dokter AS dokter_operasi,  " +
" 				  laporan_operasi_ralan.kd_asisten, " +
"   			  pa.nama AS nm_asisten,	  " +
" 				  laporan_operasi_ralan.kd_perawat, " +
"				  petugas.nama,  				   " +
"              laporan_operasi_ralan.tanggal,   " +
"              laporan_operasi_ralan.diagnosa_preop,   " +
"              laporan_operasi_ralan.diagnosa_postop,   " +
"              laporan_operasi_ralan.jaringan_dieksekusi, " +
"              laporan_operasi_ralan.permintaan_pa, " +
"              laporan_operasi_ralan.estimasi_keluar_darah, " +
"              laporan_operasi_ralan.macam_operasi, " +
"              laporan_operasi_ralan.ket_operasi, " +
"              laporan_operasi_ralan.mulaioperasi, " +
"              laporan_operasi_ralan.selesaioperasi, " +
"              laporan_operasi_ralan.lamaoperasi " +
"              FROM laporan_operasi_ralan  " +
"				  INNER JOIN reg_periksa ON reg_periksa.no_rawat = laporan_operasi_ralan.no_rawat " +
"				  INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis " +
"				  INNER JOIN dokter do ON do.kd_dokter = laporan_operasi_ralan.kd_dokter " +
"				  INNER JOIN petugas pa ON pa.nip = laporan_operasi_ralan.kd_asisten				   " +
"				  INNER JOIN petugas ON petugas.nip = laporan_operasi_ralan.kd_perawat " +
                    "where laporan_operasi_ralan.no_rawat = ? and laporan_operasi_ralan.tanggal between ? and ? " +
                    (TCari.getText().equals("")?"":"and (laporan_operasi_ralan.no_rawat like ? or reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? "+
                    "or do.nm_dokter like ? or laporan_operasi_ralan.mulaioperasi like ?)"));
            
            try {
                ps.setString(1,TNoRw.getText());
                ps.setString(2,Valid.SetTgl(TglCari.getSelectedItem()+""));
                ps.setString(3,Valid.SetTgl(TglCari2.getSelectedItem()+""));
                ps.setString(4,"%"+TCari.getText()+"%");
                ps.setString(5,"%"+TCari.getText()+"%");
                ps.setString(6,"%"+TCari.getText()+"%");
                ps.setString(7,"%"+TCari.getText()+"%");
                ps.setString(8,"%"+TCari.getText()+"%");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getString("kd_dokter"),rs.getString("dokter_operasi"),rs.getString("kd_asisten"),rs.getString("nm_asisten"),rs.getString("kd_perawat"),rs.getString("nama"),
                        rs.getString("tanggal"),rs.getString("diagnosa_preop"),rs.getString("diagnosa_postop"),
                        rs.getString("jaringan_dieksekusi"),rs.getString("permintaan_pa"),
                        rs.getString("estimasi_keluar_darah"),rs.getString("macam_operasi"),rs.getString("ket_operasi"),
                        rs.getString("mulaioperasi"),rs.getString("selesaioperasi"),rs.getString("lamaoperasi")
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
        BtnPrint.setEnabled(false);
        kd_dokter.setText("");
        nm_dokter.setText("");
        kd_asisten.setText("");
        nm_asisten.setText("");
        kd_perawat.setText("");
        nm_perawat.setText("");
        PreOp.setText("");
        PostOp.setText("");
        Jaringan.setText("");
        Laporan.setText("");
        ChkInput.setVisible(false);
        scrollPane1.setPreferredSize(new Dimension(WIDTH,500));
        scrollPane1.setVisible(true);      
        ChkInput.setVisible(true);
//        tindakanOp.setText("");
        Pendarahan.setText("");
//        Implant.setText("");
        DikirimPA.setSelectedIndex(0);
        macamOperasi.setText("");
        JamMulai.setSelectedIndex(0);
        MenitMulai.setSelectedIndex(0);
        DetikMulai.setSelectedIndex(0);
        JamSelesai.setSelectedIndex(0);
        MenitSelesai.setSelectedIndex(0);
        DetikSelesai.setSelectedIndex(0);
        JamLama.setSelectedIndex(0);
        MenitLama.setSelectedIndex(0);
        DetikLama.setSelectedIndex(0);
//        cmbPendarahan.setSelectedIndex(0);
//        cmbImplant.setSelectedIndex(0);
        DTPTgl.setDate(new Date());
    }

   

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            kd_dokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            nm_dokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            kd_asisten.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            nm_asisten.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            kd_perawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            nm_perawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            Valid.SetTgl(DTPTgl,tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            PreOp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            PostOp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            Jaringan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            DikirimPA.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            Pendarahan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            macamOperasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            Laporan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            JamMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString().substring(0,2));
            MenitMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString().substring(3,5));
            DetikMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString().substring(6,8));
            JamSelesai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString().substring(0,2));
            MenitSelesai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString().substring(3,5));
            DetikSelesai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString().substring(6,8));
            JamLama.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString().substring(0,2));
            MenitLama.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString().substring(3,5));
            DetikLama.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString().substring(6,8));
        }
    }

    private void isRawat() {
//         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw.getText()+"' ",TNoRM);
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
            scrollPane1.setPreferredSize(new Dimension(WIDTH,500));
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
        if(akses.getjml2()>=1){
            kd_dokter.setEditable(false);
//            btnTemplate2.setEnabled(false);
            kd_dokter.setText(akses.getkode());
            nm_dokter.setText(dokter.tampil3(kd_dokter.getText()));
            if(nm_dokter.getText().equals("")){
                kd_dokter.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan Dokter...!!");
            }
        }
    }
    
    public void tanggal(String tanggal){
        mulai=tanggal;
//        TglCari.setSelectedItem(Valid.SetTgl(tanggal));
    }
    
    public void setNoRm(String norm,String nama){
        TNoRw.setText(norm);
        TCari.setText(norm);
        TPasien.setText(nama);
        tampil();
        isForm();
//        tampil2();
//        kdoperator1.setText(KodeOperator);
//        nmoperator1.setText(NamaOperator);
    }
    
    private void isPhoto(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(430,HEIGHT));
            FormPhoto.setVisible(true);  
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){    
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormPhoto.setVisible(false);  
            ChkAccor.setVisible(true);
        }
    }

    private void panggilPhoto() {
        pre.setText("");
        pre.setIcon(null);
        if(FormPhoto.isVisible()==true){
            try {
                    ps=koneksi.prepareStatement("select foto_preop.photo from foto_preop where foto_preop.no_rawat=?");
                    try {
                        ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                        rs=ps.executeQuery();
                        if(rs.next()){
                            String photo = rs.getString("photo");
                            if(photo == null || photo.trim().isEmpty() || photo.equals("-")){
                                pre.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Belum Ada Tanda Tangan</font></center></body></html>");
                            }else{
                                String imageUrl = "http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/operasi/"+photo+"";
                                System.out.println("🔍 URL Gambar: " + imageUrl);

                                // Cek apakah URL bisa diakses
                                    URL url = new URL(imageUrl);
                                    BufferedImage img = ImageIO.read(url);

                                    if (img != null) {
                                        // Resize gambar sesuai ukuran JLabel (450x550)
                                        Image dimg = img.getScaledInstance(pre.getWidth(), pre.getHeight(), Image.SCALE_SMOOTH);
                                        ImageIcon imageIcon = new ImageIcon(dimg);

                                        // Set gambar ke JLabel
                                        pre.setIcon(imageIcon);
                                        pre.setText(""); // Hapus teks agar hanya gambar yang tampil
                                    } else {
                                        System.out.println("⚠ Gambar tidak ditemukan atau tidak bisa dimuat.");
                                    }
                            }  
                        }else{
                            pre.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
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
    }
    
    private void panggilPhotoPost() {
        post.setText("");
        post.setIcon(null);
        if(FormPhoto.isVisible()==true){
            try {
                ps=koneksi.prepareStatement("select foto_postop.photo from foto_postop where foto_postop.no_rawat=?");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        String photo = rs.getString("photo");
                        if(photo == null || photo.trim().isEmpty() || photo.equals("-")){
                            post.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Belum Ada Tanda Tangan</font></center></body></html>");
                        }else{
                            String imageUrl = "http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/operasi/"+photo+"";
                            System.out.println("🔍 URL Gambar: " + imageUrl);

                            // Cek apakah URL bisa diakses
                                URL url = new URL(imageUrl);
                                BufferedImage img = ImageIO.read(url);

                                if (img != null) {
                                    // Resize gambar sesuai ukuran JLabel (450x550)
                                    Image dimg = img.getScaledInstance(post.getWidth(), post.getHeight(), Image.SCALE_SMOOTH);
                                    ImageIcon imageIcon = new ImageIcon(dimg);

                                    // Set gambar ke JLabel
                                    post.setIcon(imageIcon);
                                    post.setText(""); // Hapus teks agar hanya gambar yang tampil
                                } else {
                                    System.out.println("⚠ Gambar tidak ditemukan atau tidak bisa dimuat.");
                                }
                        }  
                    }else{
                        post.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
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
    }
   
}
