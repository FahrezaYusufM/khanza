package permintaan;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import inventory.DlgPeresepanDokter;
import java.awt.Color;
import java.awt.Component;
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
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;
import keuangan.DlgCariDaftarOperasi;
import rekammedis.RMHasilRehabLatihanKerja;
import rekammedis.RMHasilRehabMatriks;
import rekammedis.RMRehabsosDaily;
import rekammedis.RMRehabsosKelompok;
import rekammedis.RMRehabsosOlahraga;
import setting.DlgCariRuangOperasi;
import simrskhanza.DlgTagihanOperasi;

/**
 *
 * @author dosen
 */
public class DlgRehabSos extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps, psJenis;
    private ResultSet rs, rsJenis;
    private int i=0;
    private String status="",bangsal="",lokasistok="",kamar="",diagnosa="",order="",kelas="",penjab="",norawatibu="",posisi="",DEPOAKTIFOBAT="",norm="",cariverif="";
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private DlgCariRuangOperasi ruangok=new DlgCariRuangOperasi(null,false);
    private DlgCariDaftarOperasi operasi=new DlgCariDaftarOperasi(null,false);
    private String finger="";
    public String Jns="",hJns="";
    
    

    /** Creates new form DlgPemberianInfus
     * @param parent
     * @param modal */
    public DlgRehabSos(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        cariData();
        MnCetakRujukanRehabSis.setVisible(false);
        jLabel12.setVisible(false);
        DTPTgl.setVisible(false);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.","No.Rawat","No. Rekam Medis","Nama Pasien","Tgl. Permintaan","Rencana Layanan","Bagian","Kode Dokter",
                "Nama Dokter","Tgl. Pelaksanaan","Jam Permintaan","Ruang Rawat","Rohani","Latihan Kerja","Terapi Rekreasi","Terapi Kelompok",
                "Activity Daily", "Terapi Olahraga","Status", "Kode Petugas","Petugas Psikologi","Posisi","Banyak Kunjungan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 23; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(105);
            }else if(i==3){
                column.setPreferredWidth(105);
            }else if(i==4){
                column.setPreferredWidth(100);
            }else if(i==5){
                column.setPreferredWidth(100);
            }else if(i==6){
                column.setPreferredWidth(200);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(100);
            }else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==11){
                column.setPreferredWidth(180);
            }else if(i==12){
                column.setPreferredWidth(80);
            }else if(i==13){
                column.setPreferredWidth(80);
            }else if(i==14){
                column.setPreferredWidth(80);
            }else if(i==15){
                column.setPreferredWidth(80);
            }else if(i==16){
                column.setPreferredWidth(80);
            }else if(i==17){
                column.setPreferredWidth(80);
            }else if(i==18){
                column.setPreferredWidth(80);
            }else if(i==19){
                column.setPreferredWidth(80);
            }else if(i==20){
                column.setPreferredWidth(100);
            }else if(i==21){
//                column.setMinWidth(0);
//                column.setMaxWidth(0);
column.setPreferredWidth(100);
            }else if(i==22){
                column.setPreferredWidth(110);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());


        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        KdDokter.setDocument(new batasInput((byte)3).getKata(KdDokter));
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
        
        dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {;}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){                    
                    KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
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
            public void windowOpened(WindowEvent e) {;}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){                    
                    kdptg.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    TPerawat.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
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
        
        ChkAccor.setSelected(false);
        isMenu();
        
        try {
            DEPOAKTIFOBAT = koneksiDB.DEPOAKTIFOBAT();
        } catch (Exception e) {
            System.out.println("E : "+e);
            DEPOAKTIFOBAT = "";
        }
    }
 
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        WindowKerohanian = new javax.swing.JDialog();
        internalFrame2 = new widget.InternalFrame();
        norawat = new widget.TextBox();
        TPasien1 = new widget.TextBox();
        noHP = new widget.TextBox();
        jLabel3 = new widget.Label();
        jLabel16 = new widget.Label();
        btnReg = new widget.Button();
        Trekammedis = new widget.TextBox();
        TKdBngsal = new widget.TextBox();
        jLabel17 = new widget.Label();
        TBangsal = new widget.TextBox();
        BtnCloseIn = new widget.Button();
        jLabel20 = new widget.Label();
        BtnSimpan1 = new widget.Button();
        BtnBatal1 = new widget.Button();
        CmbAgama = new widget.ComboBox();
        jLabel18 = new widget.Label();
        jLabel19 = new widget.Label();
        TglIsi = new widget.Tanggal();
        jLabel21 = new widget.Label();
        Tgldatang = new widget.Tanggal();
        nmPetugasRohani = new widget.TextBox();
        jLabel23 = new widget.Label();
        jLabel24 = new widget.Label();
        TglPermintaan = new widget.Tanggal();
        jLabel26 = new widget.Label();
        TglKonfirmasi = new widget.Tanggal();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnPenilaianMedis = new javax.swing.JMenuItem();
        MnCetakRujukanRehabSis = new javax.swing.JMenuItem();
        MnCetakLatker = new javax.swing.JMenuItem();
        MnCetakMatriks = new javax.swing.JMenuItem();
        MnVerifikasi = new javax.swing.JMenuItem();
        MnRekap = new javax.swing.JMenu();
        MnRekapRohani = new javax.swing.JMenuItem();
        MnRekapLatker = new javax.swing.JMenuItem();
        MnRekapRekreasi = new javax.swing.JMenuItem();
        MnRekapKelompok = new javax.swing.JMenuItem();
        MnActivityDaily = new javax.swing.JMenuItem();
        MnRekapOlahraga = new javax.swing.JMenuItem();
        MnRekapTerapi = new javax.swing.JMenu();
        MnRekapRohani1 = new javax.swing.JMenuItem();
        MnRekapLatker1 = new javax.swing.JMenuItem();
        MnRekapRekreasi1 = new javax.swing.JMenuItem();
        MnRekapKelompok1 = new javax.swing.JMenuItem();
        MnActivityDaily1 = new javax.swing.JMenuItem();
        MnRekapOlahraga1 = new javax.swing.JMenuItem();
        MnPelaksanaan = new javax.swing.JMenuItem();
        MnBatalVerifikasi = new javax.swing.JMenuItem();
        WindowVerifikasi = new javax.swing.JDialog();
        internalFrame10 = new widget.InternalFrame();
        panelBiasa5 = new widget.PanelBiasa();
        BtnSimpanBatalPindah = new widget.Button();
        BtnKeluar5 = new widget.Button();
        DTPTgl2 = new widget.Tanggal();
        jLabel28 = new widget.Label();
        jLabel29 = new widget.Label();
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
        panelGlass10 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        panelCari = new widget.panelisi();
        CariTanggal = new widget.ComboBox();
        jLabel14 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel22 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        FormInput = new widget.PanelBiasa();
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        jLabel9 = new widget.Label();
        NmDokter = new widget.TextBox();
        TPasien = new widget.TextBox();
        DTPTgl = new widget.Tanggal();
        KdDokter = new widget.TextBox();
        BtnOperator = new widget.Button();
        TNoRm = new widget.TextBox();
        jLabel11 = new widget.Label();
        rencana_layanan = new widget.TextBox();
        jLabel12 = new widget.Label();
        jLabel13 = new widget.Label();
        Bagian = new widget.ComboBox();
        jLabel15 = new widget.Label();
        DTPTgl1 = new widget.Tanggal();
        jLabel27 = new widget.Label();
        jLabel25 = new widget.Label();
        kdptg = new widget.TextBox();
        TPerawat = new widget.TextBox();
        BtnSeekPetugas = new widget.Button();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        ScrollMenu = new widget.ScrollPane();
        FormMenu = new widget.PanelBiasa();
        BtnFormPelayananRohani = new widget.Button();
        BtnHasilRehab = new widget.Button();
        BtnHasilMatriks = new widget.Button();
        BtnTerapiKelompok = new widget.Button();
        BtnEvaluasiDaily = new widget.Button();
        BtnEvaluasiDaily1 = new widget.Button();

        WindowKerohanian.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowKerohanian.setName("WindowKerohanian"); // NOI18N
        WindowKerohanian.setUndecorated(true);
        WindowKerohanian.setResizable(false);
        WindowKerohanian.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                WindowKerohanianWindowActivated(evt);
            }
        });

        internalFrame2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(215, 225, 205)), "::[ Form Pelayanan Kerohanian]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setPreferredSize(new java.awt.Dimension(720, 320));
        internalFrame2.setLayout(null);

        norawat.setHighlighter(null);
        norawat.setName("norawat"); // NOI18N
        norawat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                norawatKeyPressed(evt);
            }
        });
        internalFrame2.add(norawat);
        norawat.setBounds(100, 30, 140, 23);

        TPasien1.setEditable(false);
        TPasien1.setHighlighter(null);
        TPasien1.setName("TPasien1"); // NOI18N
        internalFrame2.add(TPasien1);
        TPasien1.setBounds(340, 30, 269, 23);

        noHP.setHighlighter(null);
        noHP.setName("noHP"); // NOI18N
        noHP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                noHPKeyPressed(evt);
            }
        });
        internalFrame2.add(noHP);
        noHP.setBounds(170, 270, 250, 23);

        jLabel3.setText("No.Rawat :");
        jLabel3.setName("jLabel3"); // NOI18N
        internalFrame2.add(jLabel3);
        jLabel3.setBounds(20, 30, 72, 23);

        jLabel16.setText("Nomor Telp/HP : ");
        jLabel16.setName("jLabel16"); // NOI18N
        internalFrame2.add(jLabel16);
        jLabel16.setBounds(20, 270, 140, 23);

        btnReg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnReg.setMnemonic('1');
        btnReg.setToolTipText("Alt+1");
        btnReg.setName("btnReg"); // NOI18N
        btnReg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegActionPerformed(evt);
            }
        });
        btnReg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnRegKeyPressed(evt);
            }
        });
        internalFrame2.add(btnReg);
        btnReg.setBounds(610, 30, 28, 23);

        Trekammedis.setEditable(false);
        Trekammedis.setHighlighter(null);
        Trekammedis.setName("Trekammedis"); // NOI18N
        internalFrame2.add(Trekammedis);
        Trekammedis.setBounds(240, 30, 100, 23);

        TKdBngsal.setEditable(false);
        TKdBngsal.setName("TKdBngsal"); // NOI18N
        TKdBngsal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TKdBngsalActionPerformed(evt);
            }
        });
        internalFrame2.add(TKdBngsal);
        TKdBngsal.setBounds(100, 60, 110, 23);

        jLabel17.setText("Agama :");
        jLabel17.setName("jLabel17"); // NOI18N
        internalFrame2.add(jLabel17);
        jLabel17.setBounds(20, 120, 72, 23);

        TBangsal.setEditable(false);
        TBangsal.setHighlighter(null);
        TBangsal.setName("TBangsal"); // NOI18N
        TBangsal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TBangsalKeyPressed(evt);
            }
        });
        internalFrame2.add(TBangsal);
        TBangsal.setBounds(210, 60, 170, 23);

        BtnCloseIn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseIn.setMnemonic('U');
        BtnCloseIn.setText("Tutup");
        BtnCloseIn.setToolTipText("Alt+U");
        BtnCloseIn.setName("BtnCloseIn"); // NOI18N
        BtnCloseIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseInActionPerformed(evt);
            }
        });
        BtnCloseIn.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCloseInKeyPressed(evt);
            }
        });
        internalFrame2.add(BtnCloseIn);
        BtnCloseIn.setBounds(560, 320, 100, 30);

        jLabel20.setText("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel20.setName("jLabel20"); // NOI18N
        internalFrame2.add(jLabel20);
        jLabel20.setBounds(0, 300, 850, 14);

        BtnSimpan1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan1.setMnemonic('S');
        BtnSimpan1.setText("Simpan");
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
        internalFrame2.add(BtnSimpan1);
        BtnSimpan1.setBounds(20, 320, 100, 30);

        BtnBatal1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal1.setMnemonic('B');
        BtnBatal1.setText("Batal");
        BtnBatal1.setToolTipText("Alt+B");
        BtnBatal1.setName("BtnBatal1"); // NOI18N
        BtnBatal1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatal1ActionPerformed(evt);
            }
        });
        BtnBatal1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatal1KeyPressed(evt);
            }
        });
        internalFrame2.add(BtnBatal1);
        BtnBatal1.setBounds(120, 320, 100, 30);

        CmbAgama.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "ISLAM", "KRISTEN", "KATOLIK", "HINDU", "BUDHA", "KONG HU CHU", "-" }));
        CmbAgama.setName("CmbAgama"); // NOI18N
        CmbAgama.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                CmbAgamaItemStateChanged(evt);
            }
        });
        CmbAgama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbAgamaKeyPressed(evt);
            }
        });
        internalFrame2.add(CmbAgama);
        CmbAgama.setBounds(100, 120, 90, 23);

        jLabel18.setText("Tanggal pengisian :");
        jLabel18.setName("jLabel18"); // NOI18N
        internalFrame2.add(jLabel18);
        jLabel18.setBounds(10, 90, 120, 23);

        jLabel19.setText("Petugas :");
        jLabel19.setName("jLabel19"); // NOI18N
        internalFrame2.add(jLabel19);
        jLabel19.setBounds(20, 60, 70, 23);

        TglIsi.setForeground(new java.awt.Color(50, 70, 50));
        TglIsi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026 14:21:44" }));
        TglIsi.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglIsi.setName("TglIsi"); // NOI18N
        TglIsi.setOpaque(false);
        TglIsi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglIsiActionPerformed(evt);
            }
        });
        TglIsi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglIsiKeyPressed(evt);
            }
        });
        internalFrame2.add(TglIsi);
        TglIsi.setBounds(140, 90, 130, 23);

        jLabel21.setText("Tanggal petugas datang :");
        jLabel21.setName("jLabel21"); // NOI18N
        internalFrame2.add(jLabel21);
        jLabel21.setBounds(30, 240, 130, 23);

        Tgldatang.setForeground(new java.awt.Color(50, 70, 50));
        Tgldatang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026 14:21:44" }));
        Tgldatang.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        Tgldatang.setName("Tgldatang"); // NOI18N
        Tgldatang.setOpaque(false);
        Tgldatang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TgldatangActionPerformed(evt);
            }
        });
        Tgldatang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TgldatangKeyPressed(evt);
            }
        });
        internalFrame2.add(Tgldatang);
        Tgldatang.setBounds(180, 240, 130, 23);

        nmPetugasRohani.setHighlighter(null);
        nmPetugasRohani.setName("nmPetugasRohani"); // NOI18N
        nmPetugasRohani.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nmPetugasRohaniKeyPressed(evt);
            }
        });
        internalFrame2.add(nmPetugasRohani);
        nmPetugasRohani.setBounds(170, 210, 250, 23);

        jLabel23.setText("Nama Petugas Kerohanian :");
        jLabel23.setName("jLabel23"); // NOI18N
        internalFrame2.add(jLabel23);
        jLabel23.setBounds(20, 210, 140, 23);

        jLabel24.setText("Tanggal permintaan pelayanan :");
        jLabel24.setName("jLabel24"); // NOI18N
        internalFrame2.add(jLabel24);
        jLabel24.setBounds(10, 150, 160, 23);

        TglPermintaan.setForeground(new java.awt.Color(50, 70, 50));
        TglPermintaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026 14:21:44" }));
        TglPermintaan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglPermintaan.setName("TglPermintaan"); // NOI18N
        TglPermintaan.setOpaque(false);
        TglPermintaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglPermintaanActionPerformed(evt);
            }
        });
        TglPermintaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPermintaanKeyPressed(evt);
            }
        });
        internalFrame2.add(TglPermintaan);
        TglPermintaan.setBounds(180, 150, 130, 23);

        jLabel26.setText("Konfirmasi petugas kerohanian :");
        jLabel26.setName("jLabel26"); // NOI18N
        internalFrame2.add(jLabel26);
        jLabel26.setBounds(10, 180, 160, 23);

        TglKonfirmasi.setForeground(new java.awt.Color(50, 70, 50));
        TglKonfirmasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026 14:21:44" }));
        TglKonfirmasi.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglKonfirmasi.setName("TglKonfirmasi"); // NOI18N
        TglKonfirmasi.setOpaque(false);
        TglKonfirmasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglKonfirmasiActionPerformed(evt);
            }
        });
        TglKonfirmasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglKonfirmasiKeyPressed(evt);
            }
        });
        internalFrame2.add(TglKonfirmasi);
        TglKonfirmasi.setBounds(180, 180, 130, 23);

        WindowKerohanian.getContentPane().add(internalFrame2, java.awt.BorderLayout.CENTER);

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianMedis.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianMedis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianMedis.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianMedis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianMedis.setText("Cetak Permintaan Rohani");
        MnPenilaianMedis.setName("MnPenilaianMedis"); // NOI18N
        MnPenilaianMedis.setPreferredSize(new java.awt.Dimension(220, 26));
        MnPenilaianMedis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianMedisActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianMedis);

        MnCetakRujukanRehabSis.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakRujukanRehabSis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakRujukanRehabSis.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakRujukanRehabSis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakRujukanRehabSis.setText("Cetak Rujukan Pelayanan Rehabilitasi Mental");
        MnCetakRujukanRehabSis.setName("MnCetakRujukanRehabSis"); // NOI18N
        MnCetakRujukanRehabSis.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakRujukanRehabSis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakRujukanRehabSisActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetakRujukanRehabSis);

        MnCetakLatker.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakLatker.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakLatker.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakLatker.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakLatker.setText("Cetak Hasil Rehabilitasi Latihan Kerja");
        MnCetakLatker.setName("MnCetakLatker"); // NOI18N
        MnCetakLatker.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakLatker.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakLatkerActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetakLatker);

        MnCetakMatriks.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakMatriks.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakMatriks.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakMatriks.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakMatriks.setText("Cetak Hasil Rehabilitasi Matriks Evaluasi Terapi Rekreasi");
        MnCetakMatriks.setName("MnCetakMatriks"); // NOI18N
        MnCetakMatriks.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakMatriks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakMatriksActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetakMatriks);

        MnVerifikasi.setBackground(new java.awt.Color(255, 255, 254));
        MnVerifikasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnVerifikasi.setForeground(new java.awt.Color(50, 50, 50));
        MnVerifikasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnVerifikasi.setText("Verifikasi Pasien");
        MnVerifikasi.setName("MnVerifikasi"); // NOI18N
        MnVerifikasi.setPreferredSize(new java.awt.Dimension(220, 26));
        MnVerifikasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnVerifikasiActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnVerifikasi);

        MnRekap.setBackground(new java.awt.Color(255, 255, 254));
        MnRekap.setForeground(new java.awt.Color(50, 50, 50));
        MnRekap.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekap.setText("Rekap Laporan Terapi");
        MnRekap.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekap.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekap.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekap.setName("MnRekap"); // NOI18N
        MnRekap.setPreferredSize(new java.awt.Dimension(200, 26));

        MnRekapRohani.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapRohani.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapRohani.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapRohani.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapRohani.setText("Rekap Pasien Terapi Rohani");
        MnRekapRohani.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapRohani.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapRohani.setName("MnRekapRohani"); // NOI18N
        MnRekapRohani.setPreferredSize(new java.awt.Dimension(170, 26));
        MnRekapRohani.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapRohaniActionPerformed(evt);
            }
        });
        MnRekap.add(MnRekapRohani);

        MnRekapLatker.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapLatker.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapLatker.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapLatker.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapLatker.setText("Rekap Pasien Terapi Latihan Kerja");
        MnRekapLatker.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapLatker.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapLatker.setName("MnRekapLatker"); // NOI18N
        MnRekapLatker.setPreferredSize(new java.awt.Dimension(170, 26));
        MnRekapLatker.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapLatkerActionPerformed(evt);
            }
        });
        MnRekap.add(MnRekapLatker);

        MnRekapRekreasi.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapRekreasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapRekreasi.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapRekreasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapRekreasi.setText("Rekap Pasien Terapi Rekreasi");
        MnRekapRekreasi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapRekreasi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapRekreasi.setName("MnRekapRekreasi"); // NOI18N
        MnRekapRekreasi.setPreferredSize(new java.awt.Dimension(170, 26));
        MnRekapRekreasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapRekreasiActionPerformed(evt);
            }
        });
        MnRekap.add(MnRekapRekreasi);

        MnRekapKelompok.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapKelompok.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapKelompok.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapKelompok.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapKelompok.setText("Rekap Pasien Terapi Kelompok");
        MnRekapKelompok.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapKelompok.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapKelompok.setName("MnRekapKelompok"); // NOI18N
        MnRekapKelompok.setPreferredSize(new java.awt.Dimension(170, 26));
        MnRekapKelompok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapKelompokActionPerformed(evt);
            }
        });
        MnRekap.add(MnRekapKelompok);

        MnActivityDaily.setBackground(new java.awt.Color(255, 255, 254));
        MnActivityDaily.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnActivityDaily.setForeground(new java.awt.Color(50, 50, 50));
        MnActivityDaily.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnActivityDaily.setText("Rekap Pasien Terapi Activity Daily");
        MnActivityDaily.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnActivityDaily.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnActivityDaily.setName("MnActivityDaily"); // NOI18N
        MnActivityDaily.setPreferredSize(new java.awt.Dimension(170, 26));
        MnActivityDaily.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnActivityDailyActionPerformed(evt);
            }
        });
        MnRekap.add(MnActivityDaily);

        MnRekapOlahraga.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapOlahraga.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapOlahraga.setText("Rekap Pasien Terapi Olahraga");
        MnRekapOlahraga.setName("MnRekapOlahraga"); // NOI18N
        MnRekapOlahraga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapOlahragaActionPerformed(evt);
            }
        });
        MnRekap.add(MnRekapOlahraga);

        jPopupMenu1.add(MnRekap);

        MnRekapTerapi.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapTerapi.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapTerapi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapTerapi.setText("Rekap Laporan Terapi Per Bagian");
        MnRekapTerapi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapTerapi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapTerapi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapTerapi.setName("MnRekapTerapi"); // NOI18N
        MnRekapTerapi.setPreferredSize(new java.awt.Dimension(200, 26));

        MnRekapRohani1.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapRohani1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapRohani1.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapRohani1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapRohani1.setText("Rekap Pasien Terapi Rohani");
        MnRekapRohani1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapRohani1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapRohani1.setName("MnRekapRohani1"); // NOI18N
        MnRekapRohani1.setPreferredSize(new java.awt.Dimension(170, 26));
        MnRekapRohani1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapRohani1ActionPerformed(evt);
            }
        });
        MnRekapTerapi.add(MnRekapRohani1);

        MnRekapLatker1.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapLatker1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapLatker1.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapLatker1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapLatker1.setText("Rekap Pasien Terapi Latihan Kerja");
        MnRekapLatker1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapLatker1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapLatker1.setName("MnRekapLatker1"); // NOI18N
        MnRekapLatker1.setPreferredSize(new java.awt.Dimension(170, 26));
        MnRekapLatker1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapLatker1ActionPerformed(evt);
            }
        });
        MnRekapTerapi.add(MnRekapLatker1);

        MnRekapRekreasi1.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapRekreasi1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapRekreasi1.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapRekreasi1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapRekreasi1.setText("Rekap Pasien Terapi Rekreasi");
        MnRekapRekreasi1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapRekreasi1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapRekreasi1.setName("MnRekapRekreasi1"); // NOI18N
        MnRekapRekreasi1.setPreferredSize(new java.awt.Dimension(170, 26));
        MnRekapRekreasi1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapRekreasi1ActionPerformed(evt);
            }
        });
        MnRekapTerapi.add(MnRekapRekreasi1);

        MnRekapKelompok1.setBackground(new java.awt.Color(255, 255, 254));
        MnRekapKelompok1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapKelompok1.setForeground(new java.awt.Color(50, 50, 50));
        MnRekapKelompok1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapKelompok1.setText("Rekap Pasien Terapi Kelompok");
        MnRekapKelompok1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnRekapKelompok1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnRekapKelompok1.setName("MnRekapKelompok1"); // NOI18N
        MnRekapKelompok1.setPreferredSize(new java.awt.Dimension(170, 26));
        MnRekapKelompok1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapKelompok1ActionPerformed(evt);
            }
        });
        MnRekapTerapi.add(MnRekapKelompok1);

        MnActivityDaily1.setBackground(new java.awt.Color(255, 255, 254));
        MnActivityDaily1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnActivityDaily1.setForeground(new java.awt.Color(50, 50, 50));
        MnActivityDaily1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnActivityDaily1.setText("Rekap Pasien Terapi Activity Daily");
        MnActivityDaily1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnActivityDaily1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnActivityDaily1.setName("MnActivityDaily1"); // NOI18N
        MnActivityDaily1.setPreferredSize(new java.awt.Dimension(170, 26));
        MnActivityDaily1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnActivityDaily1ActionPerformed(evt);
            }
        });
        MnRekapTerapi.add(MnActivityDaily1);

        MnRekapOlahraga1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekapOlahraga1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekapOlahraga1.setText("Rekap Pasien Terapi Olahraga");
        MnRekapOlahraga1.setName("MnRekapOlahraga1"); // NOI18N
        MnRekapOlahraga1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapOlahraga1ActionPerformed(evt);
            }
        });
        MnRekapTerapi.add(MnRekapOlahraga1);

        jPopupMenu1.add(MnRekapTerapi);

        MnPelaksanaan.setBackground(new java.awt.Color(255, 255, 254));
        MnPelaksanaan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPelaksanaan.setForeground(new java.awt.Color(50, 50, 50));
        MnPelaksanaan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPelaksanaan.setText("Catat Waktu Kedatangan Pasien");
        MnPelaksanaan.setName("MnPelaksanaan"); // NOI18N
        MnPelaksanaan.setPreferredSize(new java.awt.Dimension(220, 26));
        MnPelaksanaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPelaksanaanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPelaksanaan);

        MnBatalVerifikasi.setBackground(new java.awt.Color(255, 255, 254));
        MnBatalVerifikasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnBatalVerifikasi.setForeground(new java.awt.Color(50, 50, 50));
        MnBatalVerifikasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnBatalVerifikasi.setText("Batal Verifikasi Pasien");
        MnBatalVerifikasi.setName("MnBatalVerifikasi"); // NOI18N
        MnBatalVerifikasi.setPreferredSize(new java.awt.Dimension(220, 26));
        MnBatalVerifikasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnBatalVerifikasiActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnBatalVerifikasi);

        WindowVerifikasi.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowVerifikasi.setName("WindowVerifikasi"); // NOI18N
        WindowVerifikasi.setUndecorated(true);
        WindowVerifikasi.setResizable(false);

        internalFrame10.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 235, 225)), "::[ Verifikasi Permintaan Rehabilitasi Sosial ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 70, 50))); // NOI18N
        internalFrame10.setName("internalFrame10"); // NOI18N
        internalFrame10.setLayout(new java.awt.BorderLayout(1, 1));

        panelBiasa5.setName("panelBiasa5"); // NOI18N
        panelBiasa5.setLayout(null);

        BtnSimpanBatalPindah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpanBatalPindah.setMnemonic('T');
        BtnSimpanBatalPindah.setText("Simpan");
        BtnSimpanBatalPindah.setToolTipText("Alt+T");
        BtnSimpanBatalPindah.setName("BtnSimpanBatalPindah"); // NOI18N
        BtnSimpanBatalPindah.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpanBatalPindah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanBatalPindahActionPerformed(evt);
            }
        });
        panelBiasa5.add(BtnSimpanBatalPindah);
        BtnSimpanBatalPindah.setBounds(60, 60, 100, 30);

        BtnKeluar5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar5.setMnemonic('K');
        BtnKeluar5.setText("Keluar");
        BtnKeluar5.setToolTipText("Alt+K");
        BtnKeluar5.setName("BtnKeluar5"); // NOI18N
        BtnKeluar5.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluar5ActionPerformed(evt);
            }
        });
        panelBiasa5.add(BtnKeluar5);
        BtnKeluar5.setBounds(210, 60, 100, 30);

        DTPTgl2.setForeground(new java.awt.Color(50, 70, 50));
        DTPTgl2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026" }));
        DTPTgl2.setDisplayFormat("dd-MM-yyyy");
        DTPTgl2.setName("DTPTgl2"); // NOI18N
        DTPTgl2.setOpaque(false);
        DTPTgl2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPTgl2KeyPressed(evt);
            }
        });
        panelBiasa5.add(DTPTgl2);
        DTPTgl2.setBounds(240, 20, 90, 23);

        jLabel28.setText("?");
        jLabel28.setName("jLabel28"); // NOI18N
        panelBiasa5.add(jLabel28);
        jLabel28.setBounds(340, 20, 10, 23);

        jLabel29.setText("Verifikasi Data Permintaan Pasien tanggal : ");
        jLabel29.setName("jLabel29"); // NOI18N
        panelBiasa5.add(jLabel29);
        jLabel29.setBounds(20, 20, 210, 23);

        internalFrame10.add(panelBiasa5, java.awt.BorderLayout.CENTER);

        WindowVerifikasi.getContentPane().add(internalFrame10, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Permintaan Rehabilitasi Sosial ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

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
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 144));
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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(85, 23));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(120, 23));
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

        panelGlass10.setName("panelGlass10"); // NOI18N
        panelGlass10.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass10.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(685, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass10.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('2');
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
        panelGlass10.add(BtnCari);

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
        panelGlass10.add(BtnAll);

        jPanel3.add(panelGlass10, java.awt.BorderLayout.CENTER);

        panelCari.setName("panelCari"); // NOI18N
        panelCari.setPreferredSize(new java.awt.Dimension(44, 43));
        panelCari.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 2, 9));

        CariTanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tanggal Permintaan", "Tanggal Pelaksanaan" }));
        CariTanggal.setName("CariTanggal"); // NOI18N
        CariTanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CariTanggalKeyPressed(evt);
            }
        });
        panelCari.add(CariTanggal);

        jLabel14.setText(":  ");
        jLabel14.setName("jLabel14"); // NOI18N
        panelCari.add(jLabel14);

        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        DTPCari1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                DTPCari1ItemStateChanged(evt);
            }
        });
        DTPCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPCari1KeyPressed(evt);
            }
        });
        panelCari.add(DTPCari1);

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("s.d");
        jLabel22.setName("jLabel22"); // NOI18N
        jLabel22.setPreferredSize(new java.awt.Dimension(30, 23));
        panelCari.add(jLabel22);

        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        DTPCari2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPCari2KeyPressed(evt);
            }
        });
        panelCari.add(DTPCari2);

        jPanel3.add(panelCari, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 126));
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

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(190, 65));
        FormInput.setLayout(null);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 70, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(80, 10, 120, 23);

        jLabel9.setText("DPJP :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 40, 70, 23);

        NmDokter.setEditable(false);
        NmDokter.setHighlighter(null);
        NmDokter.setName("NmDokter"); // NOI18N
        FormInput.add(NmDokter);
        NmDokter.setBounds(160, 40, 190, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(200, 10, 210, 23);

        DTPTgl.setForeground(new java.awt.Color(50, 70, 50));
        DTPTgl.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026" }));
        DTPTgl.setDisplayFormat("dd-MM-yyyy");
        DTPTgl.setName("DTPTgl"); // NOI18N
        DTPTgl.setOpaque(false);
        DTPTgl.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPTglKeyPressed(evt);
            }
        });
        FormInput.add(DTPTgl);
        DTPTgl.setBounds(770, 70, 90, 23);

        KdDokter.setEditable(false);
        KdDokter.setHighlighter(null);
        KdDokter.setName("KdDokter"); // NOI18N
        FormInput.add(KdDokter);
        KdDokter.setBounds(80, 40, 80, 23);

        BtnOperator.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnOperator.setMnemonic('X');
        BtnOperator.setToolTipText("Alt+X");
        BtnOperator.setName("BtnOperator"); // NOI18N
        BtnOperator.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnOperatorActionPerformed(evt);
            }
        });
        BtnOperator.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnOperatorKeyPressed(evt);
            }
        });
        FormInput.add(BtnOperator);
        BtnOperator.setBounds(350, 40, 28, 23);

        TNoRm.setEditable(false);
        TNoRm.setHighlighter(null);
        TNoRm.setName("TNoRm"); // NOI18N
        FormInput.add(TNoRm);
        TNoRm.setBounds(410, 10, 120, 23);

        jLabel11.setText("Rencana Pelayanan Rehab Mental : ");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(360, 70, 210, 23);

        rencana_layanan.setHighlighter(null);
        rencana_layanan.setName("rencana_layanan"); // NOI18N
        rencana_layanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                rencana_layananKeyPressed(evt);
            }
        });
        FormInput.add(rencana_layanan);
        rencana_layanan.setBounds(570, 70, 60, 23);

        jLabel12.setText("Tanggal Permintaan :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(630, 70, 130, 23);

        jLabel13.setText("Bagian :   ");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(0, 70, 80, 23);

        Bagian.setName("Bagian"); // NOI18N
        Bagian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BagianKeyPressed(evt);
            }
        });
        FormInput.add(Bagian);
        Bagian.setBounds(80, 70, 270, 23);

        jLabel15.setText("kali");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(620, 70, 30, 23);

        DTPTgl1.setForeground(new java.awt.Color(50, 70, 50));
        DTPTgl1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "02-04-2026" }));
        DTPTgl1.setDisplayFormat("dd-MM-yyyy");
        DTPTgl1.setName("DTPTgl1"); // NOI18N
        DTPTgl1.setOpaque(false);
        DTPTgl1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPTgl1KeyPressed(evt);
            }
        });
        FormInput.add(DTPTgl1);
        DTPTgl1.setBounds(680, 10, 90, 23);

        jLabel27.setText("Tanggal Pelaksanaan :");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(540, 10, 130, 23);

        jLabel25.setText("Petugas Psikolog :");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(390, 40, 110, 23);

        kdptg.setName("kdptg"); // NOI18N
        kdptg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdptgKeyPressed(evt);
            }
        });
        FormInput.add(kdptg);
        kdptg.setBounds(510, 40, 100, 23);

        TPerawat.setEditable(false);
        TPerawat.setBackground(new java.awt.Color(202, 202, 202));
        TPerawat.setName("TPerawat"); // NOI18N
        FormInput.add(TPerawat);
        TPerawat.setBounds(610, 40, 230, 23);

        BtnSeekPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeekPetugas.setMnemonic('5');
        BtnSeekPetugas.setToolTipText("ALt+5");
        BtnSeekPetugas.setName("BtnSeekPetugas"); // NOI18N
        BtnSeekPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeekPetugasActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeekPetugas);
        BtnSeekPetugas.setBounds(840, 40, 28, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(215, 43));
        PanelAccor.setLayout(new java.awt.BorderLayout());

        ChkAccor.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccor.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(250, 255, 248)));
        ChkAccor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setFocusable(false);
        ChkAccor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccor.setName("ChkAccor"); // NOI18N
        ChkAccor.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccor.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorActionPerformed(evt);
            }
        });
        PanelAccor.add(ChkAccor, java.awt.BorderLayout.EAST);

        ScrollMenu.setBorder(null);
        ScrollMenu.setName("ScrollMenu"); // NOI18N
        ScrollMenu.setOpaque(true);
        ScrollMenu.setPreferredSize(new java.awt.Dimension(280, 440));

        FormMenu.setBackground(new java.awt.Color(255, 255, 255));
        FormMenu.setBorder(null);
        FormMenu.setName("FormMenu"); // NOI18N
        FormMenu.setPreferredSize(new java.awt.Dimension(280, 440));
        FormMenu.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 1, 1));

        BtnFormPelayananRohani.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnFormPelayananRohani.setText("Form Permintaan Rohani");
        BtnFormPelayananRohani.setFocusPainted(false);
        BtnFormPelayananRohani.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnFormPelayananRohani.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnFormPelayananRohani.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnFormPelayananRohani.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnFormPelayananRohani.setName("BtnFormPelayananRohani"); // NOI18N
        BtnFormPelayananRohani.setPreferredSize(new java.awt.Dimension(280, 23));
        BtnFormPelayananRohani.setRoundRect(false);
        BtnFormPelayananRohani.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnFormPelayananRohaniActionPerformed(evt);
            }
        });
        FormMenu.add(BtnFormPelayananRohani);

        BtnHasilRehab.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnHasilRehab.setText("Hasil Rehabilitasi Latihan Kerja");
        BtnHasilRehab.setFocusPainted(false);
        BtnHasilRehab.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnHasilRehab.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnHasilRehab.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnHasilRehab.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnHasilRehab.setName("BtnHasilRehab"); // NOI18N
        BtnHasilRehab.setPreferredSize(new java.awt.Dimension(280, 23));
        BtnHasilRehab.setRoundRect(false);
        BtnHasilRehab.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHasilRehabActionPerformed(evt);
            }
        });
        FormMenu.add(BtnHasilRehab);

        BtnHasilMatriks.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnHasilMatriks.setText("Hasil Rehabilitasi Matriks Evaluasi Terapi Rekreasi");
        BtnHasilMatriks.setFocusPainted(false);
        BtnHasilMatriks.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnHasilMatriks.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnHasilMatriks.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnHasilMatriks.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnHasilMatriks.setName("BtnHasilMatriks"); // NOI18N
        BtnHasilMatriks.setPreferredSize(new java.awt.Dimension(280, 23));
        BtnHasilMatriks.setRoundRect(false);
        BtnHasilMatriks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHasilMatriksActionPerformed(evt);
            }
        });
        FormMenu.add(BtnHasilMatriks);

        BtnTerapiKelompok.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnTerapiKelompok.setText("Hasil Evaluasi Terapi Kelompok");
        BtnTerapiKelompok.setFocusPainted(false);
        BtnTerapiKelompok.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnTerapiKelompok.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnTerapiKelompok.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnTerapiKelompok.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnTerapiKelompok.setName("BtnTerapiKelompok"); // NOI18N
        BtnTerapiKelompok.setPreferredSize(new java.awt.Dimension(280, 23));
        BtnTerapiKelompok.setRoundRect(false);
        BtnTerapiKelompok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTerapiKelompokActionPerformed(evt);
            }
        });
        FormMenu.add(BtnTerapiKelompok);

        BtnEvaluasiDaily.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnEvaluasiDaily.setText("Hasil Evaluasi Activity Daily Living");
        BtnEvaluasiDaily.setFocusPainted(false);
        BtnEvaluasiDaily.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnEvaluasiDaily.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnEvaluasiDaily.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnEvaluasiDaily.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnEvaluasiDaily.setName("BtnEvaluasiDaily"); // NOI18N
        BtnEvaluasiDaily.setPreferredSize(new java.awt.Dimension(280, 23));
        BtnEvaluasiDaily.setRoundRect(false);
        BtnEvaluasiDaily.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEvaluasiDailyActionPerformed(evt);
            }
        });
        FormMenu.add(BtnEvaluasiDaily);

        BtnEvaluasiDaily1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnEvaluasiDaily1.setText("Hasil Evaluasi Terapi Olahraga");
        BtnEvaluasiDaily1.setFocusPainted(false);
        BtnEvaluasiDaily1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnEvaluasiDaily1.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnEvaluasiDaily1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnEvaluasiDaily1.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnEvaluasiDaily1.setName("BtnEvaluasiDaily1"); // NOI18N
        BtnEvaluasiDaily1.setPreferredSize(new java.awt.Dimension(280, 23));
        BtnEvaluasiDaily1.setRoundRect(false);
        BtnEvaluasiDaily1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEvaluasiDaily1ActionPerformed(evt);
            }
        });
        FormMenu.add(BtnEvaluasiDaily1);

        ScrollMenu.setViewportView(FormMenu);

        PanelAccor.add(ScrollMenu, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.WEST);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
//        Valid.pindah(evt,Status,KdDokter);
        
}//GEN-LAST:event_TNoRwKeyPressed

    private void DTPTglKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPTglKeyPressed
//        Valid.pindah(evt,TCari,JamMulai);
}//GEN-LAST:event_DTPTglKeyPressed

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
                if(Sequel.menyimpantf("rehabsos_permintaan","?,now(),now(),?,?,?,?,?,?,?","data", 8,new String[]{
                    TNoRw.getText(),
                    rencana_layanan.getText(),Bagian.getSelectedItem().toString(),KdDokter.getText(),posisi,Valid.SetTgl(DTPTgl1.getSelectedItem()+""),"Belum",kdptg.getText()
                    })==true){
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
//            Valid.pindah(evt,BtnOperasi,BtnBatal);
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
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            DTPTgl.requestFocus();
        }else if(TPasien.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Gagal menghapus. Pilih dulu data yang mau dihapus.\nKlik data pada table untuk memilih...!!!!");
        }else if(!(TPasien.getText().trim().equals(""))){
            if(tbObat.getSelectedRow()!= -1){
                try{
                    Sequel.queryu("delete from rehabsos_permintaan " +
                            "where no_rawat='"+TNoRw.getText()+"' " +
                            "and tgl_permintaan='"+tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()+"' "+
                            "and jam_permintaan='"+tbObat.getValueAt(tbObat.getSelectedRow(),10).toString()+"' ");
                    tampil();
                    emptTeks();
                }catch(Exception e){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih terlebih dulu data yang mau anda hapus...\n Klik data pada table untuk memilih data...!!!!");
                }
            }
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
            
            Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
            for(i=0;i<tabMode.getRowCount();i++){ 
                Sequel.menyimpan("temporary","'"+i+"','"+
                    tabMode.getValueAt(i,0).toString()+"','"+
                    tabMode.getValueAt(i,1).toString()+"','"+
                    tabMode.getValueAt(i,2).toString()+"','"+
                    tabMode.getValueAt(i,3).toString()+"','"+
                    tabMode.getValueAt(i,4).toString()+"','"+
                    tabMode.getValueAt(i,5).toString()+"','"+
                    tabMode.getValueAt(i,6).toString()+"','"+
                    tabMode.getValueAt(i,7).toString()+"','"+
                    tabMode.getValueAt(i,8).toString()+"','"+
                    tabMode.getValueAt(i,9).toString()+"','"+
                    tabMode.getValueAt(i,10).toString()+"','"+
                    tabMode.getValueAt(i,11).toString()+"','"+
                    tabMode.getValueAt(i,12).toString()+"','"+
                    tabMode.getValueAt(i,13).toString()+"','"+
                    tabMode.getValueAt(i,14).toString()+"','"+
                    tabMode.getValueAt(i,15).toString()+"','"+
                    tabMode.getValueAt(i,16).toString()+"','"+
                    tabMode.getValueAt(i,17).toString()+"','"+
                    tabMode.getValueAt(i,18).toString()+"','"+
                    tabMode.getValueAt(i,19).toString()+"','"+
                    tabMode.getValueAt(i,20).toString()+"','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Rekap Pasien Rehabilitasi Sosial");
            }
             
            Valid.MyReportqry("rptRekapRehabSos.jasper","report","::[ Laporan Pasien Terapi Rehabilitasi Sosial ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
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
//        Bagian1.setSelectedItem("-");
        tampil();
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            tampil();
            TCari.setText("");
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

private void BtnOperatorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnOperatorActionPerformed
    dokter.isCek();
    dokter.TCari.requestFocus();
    dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
    dokter.setLocationRelativeTo(internalFrame1);
    dokter.setVisible(true);
}//GEN-LAST:event_BtnOperatorActionPerformed

private void BtnOperatorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnOperatorKeyPressed
    if(evt.getKeyCode()==KeyEvent.VK_SPACE){
        BtnOperatorActionPerformed(null);
    }else{
//        Valid.pindah(evt,Status,BtnOperasi);
    }        
}//GEN-LAST:event_BtnOperatorKeyPressed

private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
  isForm();                
}//GEN-LAST:event_ChkInputActionPerformed

    private void DTPCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPCari1KeyPressed

    }//GEN-LAST:event_DTPCari1KeyPressed

    private void DTPCari2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPCari2KeyPressed
//        R2.setSelected(true);
    }//GEN-LAST:event_DTPCari2KeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(KdDokter,"Operator");
        }else{
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.mengedittf("rehabsos_permintaan","no_rawat=? and tgl_permintaan=? and jam_permintaan=?",
                        "tgl_pelaksanaan=?,rencana_layanan=?,bagian=?,dokter_perujuk=?,petugas_psikolog=?",8,new String[]{
                        Valid.SetTgl(DTPTgl1.getSelectedItem()+""),
                            rencana_layanan.getText(),Bagian.getSelectedItem().toString(),KdDokter.getText(),kdptg.getText(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),1).toString(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),4).toString(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),10).toString()
                     })==true){
                        emptTeks();
                        tampil();
                }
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

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tampil();
    }//GEN-LAST:event_formWindowOpened

    private void DTPCari1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPCari1ItemStateChanged
//        R2.setSelected(true);
    }//GEN-LAST:event_DTPCari1ItemStateChanged

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        isMenu();
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void rencana_layananKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rencana_layananKeyPressed
        //        Valid.pindah(evt,tgl2,PostOp);
    }//GEN-LAST:event_rencana_layananKeyPressed

    private void BagianKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BagianKeyPressed
//        Valid.pindah(evt,DetikSelesai,BtnOperator);
    }//GEN-LAST:event_BagianKeyPressed

    private void BtnHasilRehabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHasilRehabActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
            TCari.requestFocus();
        }else{            
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.cariRegistrasi(TNoRw.getText())>0){
                    JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi..!!");
                }else{
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    akses.setstatus(true);
                    RMHasilRehabLatihanKerja form=new RMHasilRehabLatihanKerja(null,false);
                    form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    form.setLocationRelativeTo(internalFrame1);
//                    kamarinap.emptTeks();
                    form.isCek();
                    form.setNoRm(TNoRw.getText(),TPasien.getText(),TNoRm.getText(),DTPCari2.getDate(),tbObat.getValueAt(tbObat.getSelectedRow(),6).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
                    form.setVisible(true);
                    this.setCursor(Cursor.getDefaultCursor());
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data...!!!!");
            }
        }
    }//GEN-LAST:event_BtnHasilRehabActionPerformed

    private void BtnHasilMatriksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHasilMatriksActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
            TCari.requestFocus();
        }else{            
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.cariRegistrasi(TNoRw.getText())>0){
                    JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi..!!");
                }else{
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    akses.setstatus(true);
                    RMHasilRehabMatriks form=new RMHasilRehabMatriks(null,false);
                    form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    form.setLocationRelativeTo(internalFrame1);
//                    kamarinap.emptTeks();
                    form.isCek();
                    form.setNoRm(TNoRw.getText(),TPasien.getText(),TNoRm.getText(),DTPCari2.getDate(),tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
                    form.setVisible(true);
                    this.setCursor(Cursor.getDefaultCursor());
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data...!!!!");
            }
        }
    }//GEN-LAST:event_BtnHasilMatriksActionPerformed

    private void BtnTerapiKelompokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTerapiKelompokActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
            TCari.requestFocus();
        }else{            
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.cariRegistrasi(TNoRw.getText())>0){
                    JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi..!!");
                }else{
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    akses.setstatus(true);
                    RMRehabsosKelompok form=new RMRehabsosKelompok(null,false);
                    form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    form.setLocationRelativeTo(internalFrame1);
                    form.isCek();
                    form.setNoRm(TNoRw.getText(),DTPTgl.getDate());
                    form.setVisible(true);
                    this.setCursor(Cursor.getDefaultCursor());
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data...!!!!");
            }
        }           
    }//GEN-LAST:event_BtnTerapiKelompokActionPerformed

    private void DTPCari3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPCari3ItemStateChanged
//       R3.setSelected(true);
    }//GEN-LAST:event_DTPCari3ItemStateChanged

    private void BtnFormPelayananRohaniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFormPelayananRohaniActionPerformed
         if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
            TCari.requestFocus();
        }else{            
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.cariRegistrasi(TNoRw.getText())>0){
                    JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi..!!");
                }else{
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    akses.setstatus(true);
                    WindowKerohanian.setSize(720, 380);
                    WindowKerohanian.setLocationRelativeTo(internalFrame1);
                    WindowKerohanian.setVisible(true);
                    norawat.setText(TNoRw.getText());
                    Trekammedis.setText(TPasien.getText());
                    TPasien1.setText(TNoRm.getText());
                    
                    if(akses.getjml2()>=1){
                        TKdBngsal.setEditable(false);
                        TKdBngsal.setText(akses.getkode());
                        TBangsal.setText(petugas.tampil3(TKdBngsal.getText()));
                        if(TKdBngsal.getText().equals("")){
                            TBangsal.setText("");
                            JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
                        }
                    }               
                    
                    String agama = Sequel.cariIsi("select agama from pasien where no_rkm_medis = ?", TPasien.getText());
                    CmbAgama.setSelectedItem(agama);
                    System.out.println("agama: "+agama);
                    this.setCursor(Cursor.getDefaultCursor());
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data...!!!!");
            }
        }  
    }//GEN-LAST:event_BtnFormPelayananRohaniActionPerformed

    private void WindowKerohanianWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_WindowKerohanianWindowActivated
        akses.setstatus(false);
    }//GEN-LAST:event_WindowKerohanianWindowActivated

    private void TglIsiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglIsiKeyPressed
        //Valid.pindah(evt,Edukasi,Anamnesis);
    }//GEN-LAST:event_TglIsiKeyPressed

    private void CmbAgamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbAgamaKeyPressed
//        Valid.pindah(evt,nmPetugasRohani,CmbBln);
    }//GEN-LAST:event_CmbAgamaKeyPressed

    private void CmbAgamaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_CmbAgamaItemStateChanged
        
    }//GEN-LAST:event_CmbAgamaItemStateChanged

    private void BtnBatal1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatal1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnCloseIn);}
    }//GEN-LAST:event_BtnBatal1KeyPressed

    private void BtnBatal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatal1ActionPerformed
        if(norawat.isEditable()==true){
            emptTeks();
        }else if(norawat.isEditable()==false){
            emptTeks();
            WindowKerohanian.dispose();
        }
    }//GEN-LAST:event_BtnBatal1ActionPerformed

    private void BtnSimpan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpan1KeyPressed
//        Valid.pindah(evt,cmbDtk,BtnBatal);
    }//GEN-LAST:event_BtnSimpan1KeyPressed

    private void BtnSimpan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpan1ActionPerformed
        if(TPasien.getText().trim().equals("")){
            Valid.textKosong(norawat,"pasien");
        }else if(TKdBngsal.getText().trim().equals("")){
            Valid.textKosong(noHP,"Petugas Rohani");
        }else{
            if(Sequel.cariRegistrasi(TNoRw.getText())>0){
                JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi.\nSilahkan hubungi bagian kasir/keuangan ..!!");
                TCari.requestFocus();
            }else{
                if(Sequel.menyimpantf("rehabsos_pelayanankerohanian","?,?,?,?,?,?,?,?,?,?","data",10,new String[]{
                    norawat.getText(),Valid.SetTgl(TglIsi.getSelectedItem()+"")+" "+TglIsi.getSelectedItem().toString().substring(11,19),
                    CmbAgama.getSelectedItem().toString(),Valid.SetTgl(TglPermintaan.getSelectedItem()+"")+" "+TglPermintaan.getSelectedItem().toString().substring(11,19),
                    Valid.SetTgl(TglKonfirmasi.getSelectedItem()+"")+" "+TglKonfirmasi.getSelectedItem().toString().substring(11,19),
                    nmPetugasRohani.getText(),Valid.SetTgl(Tgldatang.getSelectedItem()+"")+" "+Tgldatang.getSelectedItem().toString().substring(11,19),
                    noHP.getText(),TKdBngsal.getText(),TBangsal.getText()
                    })==true){
                    JOptionPane.showMessageDialog(rootPane,"Data berhasil disimpan.\nTerima kasih!");
                    WindowKerohanian.dispose();
                }
            }   
        }
    }//GEN-LAST:event_BtnSimpan1ActionPerformed

    private void BtnCloseInKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCloseInKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            WindowKerohanian.dispose();
        }else{Valid.pindah(evt, BtnBatal, norawat);}
    }//GEN-LAST:event_BtnCloseInKeyPressed

    private void BtnCloseInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseInActionPerformed
        WindowKerohanian.dispose();
    }//GEN-LAST:event_BtnCloseInActionPerformed

    private void TBangsalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TBangsalKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TBangsalKeyPressed

    private void TKdBngsalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TKdBngsalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TKdBngsalActionPerformed

    private void noHPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_noHPKeyPressed
//        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
//            i=1;
//            isKmr();
//        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
//            CmbAgama.requestFocus();
//            isKmr();
//        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
//            norawat.requestFocus();
//            isKmr();
//        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
//            btnKamarActionPerformed(null);
//        }
    }//GEN-LAST:event_noHPKeyPressed

    private void norawatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_norawatKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",Trekammedis,norawat.getText());
            Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",TPasien,Trekammedis.getText());
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnRegActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCloseIn,noHP);
        }
    }//GEN-LAST:event_norawatKeyPressed

    private void TglIsiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglIsiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglIsiActionPerformed

    private void TgldatangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TgldatangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TgldatangActionPerformed

    private void TgldatangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TgldatangKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TgldatangKeyPressed

    private void nmPetugasRohaniKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nmPetugasRohaniKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nmPetugasRohaniKeyPressed

    private void btnRegKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnRegKeyPressed
        Valid.pindah(evt,norawat,noHP);
    }//GEN-LAST:event_btnRegKeyPressed

    private void btnRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegActionPerformed
        //        akses.setform("DlgKamarInap");
        //        reg.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        //        reg.setLocationRelativeTo(internalFrame1);
        //        reg.setVisible(true);
    }//GEN-LAST:event_btnRegActionPerformed

    private void TglPermintaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglPermintaanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPermintaanActionPerformed

    private void TglPermintaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPermintaanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPermintaanKeyPressed

    private void TglKonfirmasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglKonfirmasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglKonfirmasiActionPerformed

    private void TglKonfirmasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglKonfirmasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglKonfirmasiKeyPressed

    private void BtnEvaluasiDailyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEvaluasiDailyActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
            TCari.requestFocus();
        }else{            
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.cariRegistrasi(TNoRw.getText())>0){
                    JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi..!!");
                }else{
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    akses.setstatus(true);
                    RMRehabsosDaily form=new RMRehabsosDaily(null,false);
                    form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    form.setLocationRelativeTo(internalFrame1);
                    form.isCek();
                    form.setNoRm(TNoRw.getText(),DTPTgl.getDate());
                    form.setVisible(true);
                    this.setCursor(Cursor.getDefaultCursor());
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data...!!!!");
            }
        } 
    }//GEN-LAST:event_BtnEvaluasiDailyActionPerformed

    private void BtnEvaluasiDaily1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEvaluasiDaily1ActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
            TCari.requestFocus();
        }else{            
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.cariRegistrasi(TNoRw.getText())>0){
                    JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi..!!");
                }else{
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    akses.setstatus(true);
                    RMRehabsosOlahraga form=new RMRehabsosOlahraga(null,false);
                    form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    form.setLocationRelativeTo(internalFrame1);
                    form.isCek();
                    form.setNoRm(TNoRw.getText(),DTPTgl.getDate());
                    form.setVisible(true);
                    this.setCursor(Cursor.getDefaultCursor());
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data...!!!!");
            }
        } 
    }//GEN-LAST:event_BtnEvaluasiDaily1ActionPerformed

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
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),6).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()));

            Valid.MyReportqry("rptPermintaanRohani.jasper","report","::[ Form Permintaan Pelayanan Kerohanian ]::",
                "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,pasien.alamat,\n" +
                "pasien.no_tlp,rehabsos_pelayanankerohanian.* from reg_periksa \n" +
                "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis \n" +
                "inner join rehabsos_pelayanankerohanian on reg_periksa.no_rawat=rehabsos_pelayanankerohanian.no_rawat where rehabsos_pelayanankerohanian.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void MnCetakRujukanRehabSisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakRujukanRehabSisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MnCetakRujukanRehabSisActionPerformed

    private void DTPTgl1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPTgl1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPTgl1KeyPressed

    private void CariTanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CariTanggalKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_CariTanggalKeyPressed

    private void MnCetakLatkerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakLatkerActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            //            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            //            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),6).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()));
            //
            //            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id inner join rehabsos_hasil_latker on rehabsos_hasil_latker.petugas = pegawai.nik where rehabsos_hasil_latker.terapi_ke = '1' and rehabsos_hasil_latker.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            //            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),6).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()));
            ////            param.put("a1_1",Sequel.cariIsi("SELECT rhk.a1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            //                for (int i = 2; i <= 10; i++) {
                //                    param.put("a1_" + i, Sequel.cariIsi("SELECT rhk.a1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
                //                }

            try {
                ps=koneksi.prepareStatement("select rehabsos_hasil_latker.petugas,petugas.nama,rehabsos_hasil_latker.tgl_terapi from rehabsos_hasil_latker inner join petugas on rehabsos_hasil_latker.petugas=petugas.nip where rehabsos_hasil_latker.no_rawat=?");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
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

            param.put("a1_1",Sequel.cariIsi("SELECT rhk.a1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("a1_" + i, Sequel.cariIsi("SELECT rhk.a1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("a2_1",Sequel.cariIsi("SELECT rhk.a2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("a2_" + i, Sequel.cariIsi("SELECT rhk.a2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("b1_1",Sequel.cariIsi("SELECT rhk.b1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("b1_" + i, Sequel.cariIsi("SELECT rhk.b1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("b2_1",Sequel.cariIsi("SELECT rhk.b2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("b2_" + i, Sequel.cariIsi("SELECT rhk.b2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("b3_1",Sequel.cariIsi("SELECT rhk.b3 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("b3_" + i, Sequel.cariIsi("SELECT rhk.b3 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c1_1",Sequel.cariIsi("SELECT rhk.c1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c1_" + i, Sequel.cariIsi("SELECT rhk.c1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c2_1",Sequel.cariIsi("SELECT rhk.c2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c2_" + i, Sequel.cariIsi("SELECT rhk.c2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c3_1",Sequel.cariIsi("SELECT rhk.c3 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c3_" + i, Sequel.cariIsi("SELECT rhk.c3 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c4_1",Sequel.cariIsi("SELECT rhk.c4 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c4_" + i, Sequel.cariIsi("SELECT rhk.c4 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c5_1",Sequel.cariIsi("SELECT rhk.c5 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c5_" + i, Sequel.cariIsi("SELECT rhk.c5 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c6_1",Sequel.cariIsi("SELECT rhk.c6 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c6_" + i, Sequel.cariIsi("SELECT rhk.c6 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c7_1",Sequel.cariIsi("SELECT rhk.c7 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c7_" + i, Sequel.cariIsi("SELECT rhk.c7 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c8_1",Sequel.cariIsi("SELECT rhk.c8 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c8_" + i, Sequel.cariIsi("SELECT rhk.c8 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("c9_1",Sequel.cariIsi("SELECT rhk.c9 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("c9_" + i, Sequel.cariIsi("SELECT rhk.c9 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("d1_1",Sequel.cariIsi("SELECT rhk.d1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("d1_" + i, Sequel.cariIsi("SELECT rhk.d1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("d2_1",Sequel.cariIsi("SELECT rhk.d2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("d2_" + i, Sequel.cariIsi("SELECT rhk.d2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("e1_1",Sequel.cariIsi("SELECT rhk.e1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("e1_" + i, Sequel.cariIsi("SELECT rhk.e1 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("e2_1",Sequel.cariIsi("SELECT rhk.e2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("e2_" + i, Sequel.cariIsi("SELECT rhk.e2 FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("total_1",Sequel.cariIsi("SELECT rhk.skor_total FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("total_" + i, Sequel.cariIsi("SELECT rhk.skor_total FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("petugas_1",Sequel.cariIsi("SELECT petugas.nama FROM rehabsos_hasil_latker rhk INNER JOIN petugas ON petugas.nip = rhk.petugas WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("petugas_" + i, Sequel.cariIsi("SELECT petugas.nama FROM rehabsos_hasil_latker rhk INNER JOIN petugas ON petugas.nip = rhk.petugas WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("tglterapi_1",Sequel.cariIsi("SELECT rhk.tgl_terapi FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("tglterapi_" + i, Sequel.cariIsi("SELECT rhk.tgl_terapi FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            }

            param.put("jam_1",Sequel.cariIsi("SELECT rhk.jam_terapi FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = '1' and rhk.no_rawat = ?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
            for (int i = 2; i <= 10; i++) {
                param.put("jam_" + i, Sequel.cariIsi("SELECT rhk.jam_terapi FROM rehabsos_hasil_latker rhk WHERE rhk.terapi_ke = " + i + " and rhk.no_rawat = ?", tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()));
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
                "rbh.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"' "+
                " LIMIT 1",param);
        }
    }//GEN-LAST:event_MnCetakLatkerActionPerformed

    private void MnCetakMatriksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakMatriksActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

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
                "rhm.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"' ",param);
        }
    }//GEN-LAST:event_MnCetakMatriksActionPerformed

    private void MnVerifikasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnVerifikasiActionPerformed
//        if(tbObat.getSelectedRow()!= -1){
//            if(Sequel.mengedittf("rehabsos_permintaan","no_rawat=? and tgl_permintaan=? and jam_permintaan=?",
//                    "stts_verif=?",4,new String[]{
//                    "Sudah",
//                    tbObat.getValueAt(tbObat.getSelectedRow(),1).toString(),
//                    tbObat.getValueAt(tbObat.getSelectedRow(),3).toString(),
//                    tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()
//                 })==true){
//                    JOptionPane.showMessageDialog(rootPane, "Pasien Berhasil Terverifikasi");
//                    emptTeks();
//                    tampil();
//            }
//        }
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(rootPane,"Pilih dulu data Pasien...");
        } else if (TNoRw.getText().trim().equals("")){
            JOptionPane.showMessageDialog(rootPane,"Pilih dulu data Pasien...");
        } else{
            WindowVerifikasi.setSize(418, 141);
            WindowVerifikasi.setLocationRelativeTo(internalFrame1);
            WindowVerifikasi.setVisible(true);
            DTPTgl2.setDate(DTPTgl1.getDate());
        }
    }//GEN-LAST:event_MnVerifikasiActionPerformed

    private void kdptgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdptgKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            TPerawat.setText(petugas.tampil3(kdptg.getText()));
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnSeekPetugasActionPerformed(null);
        }else{
            Valid.pindah(evt,TNoRw,BtnSeekPetugas);
        }
    }//GEN-LAST:event_kdptgKeyPressed

    private void BtnSeekPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeekPetugasActionPerformed
        akses.setform("DlgRawatJalan");
        petugas.emptTeks();
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnSeekPetugasActionPerformed

    private void BtnSimpanBatalPindahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanBatalPindahActionPerformed
        int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Yakin Ingin Verifikasi Permintaan RehabSos Pasien ???","Konfirmasi",JOptionPane.YES_NO_OPTION);
        if (dialogResult == JOptionPane.YES_OPTION) {
            if(tbObat.getSelectedRow()>-1){
                if(Sequel.mengedittf("rehabsos_permintaan","no_rawat=? and tgl_permintaan=? and jam_permintaan=?",
                        "tgl_pelaksanaan=?, stts_verif=?",5,new String[]{
                        Valid.SetTgl(DTPTgl2.getSelectedItem()+""),
                        "Sudah",
                        tbObat.getValueAt(tbObat.getSelectedRow(),1).toString(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),4).toString(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),10).toString()
                     })==true){
                        WindowVerifikasi.dispose();
                        JOptionPane.showMessageDialog(rootPane, "Pasien Berhasil Terverifikasi");
                        emptTeks();
                        tampil();
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Data Gagal di Ubah...");
                    WindowVerifikasi.dispose();
                    tampil();
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Klik dulu data di tabel..."); 
                WindowVerifikasi.dispose();
                tampil();
            }
        } else {
           WindowVerifikasi.dispose();
           tampil();
        }
    }//GEN-LAST:event_BtnSimpanBatalPindahActionPerformed

    private void BtnKeluar5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluar5ActionPerformed
        // TODO add your handling code here:
        WindowVerifikasi.dispose();
    }//GEN-LAST:event_BtnKeluar5ActionPerformed

    private void DTPTgl2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPTgl2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPTgl2KeyPressed

    private void MnRekapRohaniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapRohaniActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiRohani.jasper","report","::[ Rekap Pasien Terapi Rohani ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapRohaniActionPerformed

    private void MnRekapLatkerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapLatkerActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiLatker.jasper","report","::[ Rekap Pasien Terapi Latihan Kerja ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapLatkerActionPerformed

    private void MnRekapRekreasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapRekreasiActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiRekreasi.jasper","report","::[ Rekap Pasien Terapi Rekreasi ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapRekreasiActionPerformed

    private void MnRekapKelompokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapKelompokActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiKelompok.jasper","report","::[ Rekap Pasien Terapi Kelompok ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapKelompokActionPerformed

    private void MnActivityDailyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnActivityDailyActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiDaily.jasper","report","::[ Rekap Pasien Terapi Daily Activity ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnActivityDailyActionPerformed

    private void MnRekapOlahragaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapOlahragaActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiOlahraga.jasper","report","::[ Rekap Pasien Terapi Olahraga ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapOlahragaActionPerformed

    private void MnRekapRohani1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapRohani1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiRohani.jasper","report","::[ Rekap Pasien Terapi Rohani ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.bagian like '%"+ tbObat.getValueAt(tbObat.getSelectedRow(),6).toString() +"%' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapRohani1ActionPerformed

    private void MnRekapLatker1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapLatker1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiLatker.jasper","report","::[ Rekap Pasien Terapi Latihan Kerja ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.bagian like '%"+ tbObat.getValueAt(tbObat.getSelectedRow(),6).toString() +"%' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapLatker1ActionPerformed

    private void MnRekapRekreasi1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapRekreasi1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiRekreasi.jasper","report","::[ Rekap Pasien Terapi Rekreasi ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.bagian like '%"+ tbObat.getValueAt(tbObat.getSelectedRow(),6).toString() +"%' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapRekreasi1ActionPerformed

    private void MnRekapKelompok1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapKelompok1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiKelompok.jasper","report","::[ Rekap Pasien Terapi Kelompok ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.bagian like '%"+ tbObat.getValueAt(tbObat.getSelectedRow(),6).toString() +"%' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapKelompok1ActionPerformed

    private void MnActivityDaily1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnActivityDaily1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiDaily.jasper","report","::[ Rekap Pasien Terapi Daily ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.bagian like '%"+ tbObat.getValueAt(tbObat.getSelectedRow(),6).toString() +"%' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnActivityDaily1ActionPerformed

    private void MnRekapOlahraga1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapOlahraga1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String tgl1 = Valid.SetTgl(DTPCari1.getSelectedItem()+"");
            String tgl2 = Valid.SetTgl(DTPCari2.getSelectedItem()+"");
            
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            String kd_petugas = Sequel.cariIsi("select rehabsos_hasil_matriks.petugas from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            String nm_petugas = Sequel.cariIsi("select petugas.nama from rehabsos_hasil_matriks inner join petugas on petugas.nip=rehabsos_hasil_matriks.petugas where rehabsos_hasil_matriks.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kd_petugas);
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nm_petugas+"\nID "+(finger.equals("")?kd_petugas:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));

            Valid.MyReportqry("rptRekapTerapiOlahraga.jasper","report","::[ Rekap Pasien Terapi Olahraga ]::",
                "SELECT  " +
                "    p.nm_pasien, " +
                "    p.no_rkm_medis, " +
                "    rb.bagian, " +
                "    (SELECT COUNT(*) FROM rehabsos_pelayanankerohanian WHERE no_rawat = rb.no_rawat) AS rohani, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_latker WHERE no_rawat = rb.no_rawat) AS latker, " +
                "    (SELECT COUNT(*) FROM rehabsos_hasil_matriks WHERE no_rawat = rb.no_rawat) AS rekreasi, " +
                "    (SELECT COUNT(*) FROM rehabsos_kelompok WHERE no_rawat = rb.no_rawat) AS kelompok, " +
                "    (SELECT COUNT(*) FROM rehabsos_daily WHERE no_rawat = rb.no_rawat) AS daily, " +
                "    (SELECT COUNT(*) FROM rehabsos_olahraga WHERE no_rawat = rb.no_rawat) AS olahraga " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk "+
                "WHERE rb.stts_verif = 'Sudah' AND rb.bagian like '%"+ tbObat.getValueAt(tbObat.getSelectedRow(),6).toString() +"%' AND rb.tgl_pelaksanaan BETWEEN '" + tgl1 + "' AND '" + tgl2 + "' ",param);
        }
    }//GEN-LAST:event_MnRekapOlahraga1ActionPerformed

    private void MnPelaksanaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPelaksanaanActionPerformed
        int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Yakin Ingin Simpan Waktu Terapi Pasien ???","Konfirmasi",JOptionPane.YES_NO_OPTION);
        if (dialogResult == JOptionPane.YES_OPTION) {
            if(tbObat.getSelectedRow()>-1){
                if(Sequel.menyimpantf("rehabsos_waktu","?,CURDATE()","data",1,new String[]{
                    tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()
                })==true){
                    JOptionPane.showMessageDialog(rootPane,"Data waktu pelaksanaan terapi berhasil disimpan.\nTerima kasih!");
                    tampil();
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Data Gagal di Simpan!");
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Klik dulu data di tabel..."); 
            }
        }
    }//GEN-LAST:event_MnPelaksanaanActionPerformed

    private void MnBatalVerifikasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnBatalVerifikasiActionPerformed
        int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Yakin Ingin Batal Verifikasi Pasien ???","Konfirmasi",JOptionPane.YES_NO_OPTION);
        if (dialogResult == JOptionPane.YES_OPTION) {
            if(tbObat.getSelectedRow()>-1){
                if(Sequel.mengedittf("rehabsos_permintaan","no_rawat=? and tgl_permintaan=? and jam_permintaan=?",
                        "stts_verif=?",4,new String[]{
                        "Belum",
                        tbObat.getValueAt(tbObat.getSelectedRow(),1).toString(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),4).toString(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),10).toString()
                     })==true){
                        JOptionPane.showMessageDialog(rootPane,"Batal Verifikasi Pasien berhasil.\nTerima kasih!");
                        tampil();
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Batal Verifikasi Gagal!");
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Klik dulu data di tabel..."); 
            }
        }
    }//GEN-LAST:event_MnBatalVerifikasiActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRehabSos dialog = new DlgRehabSos(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }
    
    private class CustomTableCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            try{
            // Set background color for even rows
//            int rows = tbSEP.getSelectedRow();
            if (tbObat.getValueAt(row,18).toString().equals("Belum")) {
                cellComponent.setBackground(Color.WHITE);
                cellComponent.setForeground(Color.black);   
            } else {
                cellComponent.setBackground(Color.darkGray);
                cellComponent.setForeground(Color.white); 
            }
            
            }catch(Exception e){
                System.out.println("Error Render :"+e.getMessage());
            }
            return cellComponent;
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.ComboBox Bagian;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnBatal1;
    private widget.Button BtnCari;
    private widget.Button BtnCloseIn;
    private widget.Button BtnEdit;
    private widget.Button BtnEvaluasiDaily;
    private widget.Button BtnEvaluasiDaily1;
    private widget.Button BtnFormPelayananRohani;
    private widget.Button BtnHapus;
    private widget.Button BtnHasilMatriks;
    private widget.Button BtnHasilRehab;
    private widget.Button BtnKeluar;
    private widget.Button BtnKeluar5;
    private widget.Button BtnOperator;
    private widget.Button BtnPrint;
    private widget.Button BtnSeekPetugas;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpan1;
    private widget.Button BtnSimpanBatalPindah;
    private widget.Button BtnTerapiKelompok;
    private widget.ComboBox CariTanggal;
    private widget.CekBox ChkAccor;
    private widget.CekBox ChkInput;
    private widget.ComboBox CmbAgama;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.Tanggal DTPTgl;
    private widget.Tanggal DTPTgl1;
    private widget.Tanggal DTPTgl2;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormMenu;
    private widget.TextBox KdDokter;
    private widget.Label LCount;
    private javax.swing.JMenuItem MnActivityDaily;
    private javax.swing.JMenuItem MnActivityDaily1;
    private javax.swing.JMenuItem MnBatalVerifikasi;
    private javax.swing.JMenuItem MnCetakLatker;
    private javax.swing.JMenuItem MnCetakMatriks;
    private javax.swing.JMenuItem MnCetakRujukanRehabSis;
    private javax.swing.JMenuItem MnPelaksanaan;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private javax.swing.JMenu MnRekap;
    private javax.swing.JMenuItem MnRekapKelompok;
    private javax.swing.JMenuItem MnRekapKelompok1;
    private javax.swing.JMenuItem MnRekapLatker;
    private javax.swing.JMenuItem MnRekapLatker1;
    private javax.swing.JMenuItem MnRekapOlahraga;
    private javax.swing.JMenuItem MnRekapOlahraga1;
    private javax.swing.JMenuItem MnRekapRekreasi;
    private javax.swing.JMenuItem MnRekapRekreasi1;
    private javax.swing.JMenuItem MnRekapRohani;
    private javax.swing.JMenuItem MnRekapRohani1;
    private javax.swing.JMenu MnRekapTerapi;
    private javax.swing.JMenuItem MnVerifikasi;
    private widget.TextBox NmDokter;
    private widget.PanelBiasa PanelAccor;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollMenu;
    private widget.TextBox TBangsal;
    private widget.TextBox TCari;
    private widget.TextBox TKdBngsal;
    private widget.TextBox TNoRm;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TextBox TPasien1;
    private widget.TextBox TPerawat;
    private widget.Tanggal TglIsi;
    private widget.Tanggal TglKonfirmasi;
    private widget.Tanggal TglPermintaan;
    private widget.Tanggal Tgldatang;
    private widget.TextBox Trekammedis;
    private javax.swing.JDialog WindowKerohanian;
    private javax.swing.JDialog WindowVerifikasi;
    private widget.Button btnReg;
    private javax.swing.ButtonGroup buttonGroup1;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame10;
    private widget.InternalFrame internalFrame2;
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
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.TextBox kdptg;
    private widget.TextBox nmPetugasRohani;
    private widget.TextBox noHP;
    private widget.TextBox norawat;
    private widget.PanelBiasa panelBiasa5;
    private widget.panelisi panelCari;
    private widget.panelisi panelGlass10;
    private widget.panelisi panelGlass8;
    private widget.TextBox rencana_layanan;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void cariData(){
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
            try {
                ps=koneksi.prepareStatement("SELECT nm_terapi FROM master_terapi");
                rs=ps.executeQuery();
                
                while (rs.next()) {
                    model.addElement(rs.getString("nm_terapi"));
                }
                rs.close();
                ps.close();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            Bagian.setModel(model);
//            Bagian1.setModel(model);
    }
    
    public void tampil() {     
        Valid.tabelKosong(tabMode);
        try {
            String tanggal;
            if (CariTanggal.getSelectedIndex() == 0) {
                tanggal = "rb.tgl_permintaan";
            } else {
                tanggal = "rb.tgl_pelaksanaan";
            }

            String sqlBase = 
                "SELECT rb.no_rawat, p.no_rkm_medis, p.nm_pasien, rb.tgl_permintaan, rb.rencana_layanan, rb.bagian, " +
                "rb.dokter_perujuk, d.nm_dokter, rb.tgl_pelaksanaan, rb.jam_permintaan, rp.status_lanjut, rb.stts_verif, rb.petugas_psikolog, ptg.nama, rb.posisi " +
                "FROM rehabsos_permintaan rb " +
                "INNER JOIN reg_periksa rp ON rp.no_rawat = rb.no_rawat " +
                "INNER JOIN pasien p ON p.no_rkm_medis = rp.no_rkm_medis " +
                "INNER JOIN petugas ptg ON ptg.nip = rb.petugas_psikolog " +
                "INNER JOIN dokter d ON d.kd_dokter = rb.dokter_perujuk ";

            if (TCari.getText().equals("")) {
                sqlBase += "WHERE " + tanggal + " BETWEEN ? AND ? AND rb.stts_verif like ? ";
            } else {
                sqlBase += "WHERE " + tanggal + " BETWEEN ? AND ? AND rb.stts_verif like ? " +
                           "AND (rb.bagian LIKE ? OR rb.no_rawat LIKE ? OR p.no_rkm_medis LIKE ? OR p.nm_pasien LIKE ? OR d.nm_dokter LIKE ? OR rp.status_lanjut LIKE ?)";
            }

            try (PreparedStatement ps = koneksi.prepareStatement(sqlBase)) {
                if (TCari.getText().equals("")) {
                    ps.setString(1, Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(2, Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(3, "%"+cariverif+"%");
                } else {
                    ps.setString(1, Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(2, Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(3, "%"+cariverif+"%");
//                    ps.setString(3, posisi);
                    ps.setString(4, "%"+TCari.getText()+"%");
                    ps.setString(5, "%"+TCari.getText()+"%");
                    ps.setString(6, "%"+TCari.getText()+"%");
                    ps.setString(7, "%"+TCari.getText()+"%");
                    ps.setString(8, "%"+TCari.getText()+"%");
                    ps.setString(9, "%"+TCari.getText()+"%");
                }
                i=1;
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String lokasi = "";  // ← deklarasi di luar IF

                        if (rs.getString("status_lanjut").equals("ralan")){
                            lokasi = Sequel.cariIsi(
                                "SELECT poliklinik.nm_poli FROM reg_periksa " +
                                "INNER JOIN poliklinik ON poliklinik.kd_poli = reg_periksa.kd_poli " +
                                "WHERE reg_periksa.no_rawat = ?",
                                rs.getString("no_rawat")
                            );
                        } else {
                            lokasi = Sequel.cariIsi(
                                "SELECT bangsal.nm_bangsal FROM kamar_inap " +
                                "INNER JOIN kamar ON kamar.kd_kamar = kamar_inap.kd_kamar " +
                                "INNER JOIN bangsal ON bangsal.kd_bangsal = kamar.kd_bangsal " +
                                "WHERE kamar_inap.no_rawat = ? ORDER BY kamar_inap.tgl_masuk DESC LIMIT 1",
                                rs.getString("no_rawat")
                            );
                        }
                        String rohani = Sequel.cariIsi("SELECT COUNT(*) AS total FROM rehabsos_pelayanankerohanian WHERE no_rawat = ?",rs.getString("no_rawat"));
                        String latker = Sequel.cariIsi("SELECT COUNT(*) AS total FROM rehabsos_hasil_latker WHERE no_rawat = ?",rs.getString("no_rawat"));
                        String rekreasi = Sequel.cariIsi("SELECT COUNT(*) AS total FROM rehabsos_hasil_matriks WHERE no_rawat = ?",rs.getString("no_rawat"));
                        String kelompok = Sequel.cariIsi("SELECT COUNT(*) AS total FROM rehabsos_kelompok WHERE no_rawat = ?",rs.getString("no_rawat"));
                        String daily = Sequel.cariIsi("SELECT COUNT(*) AS total FROM rehabsos_daily WHERE no_rawat = ?",rs.getString("no_rawat"));
                        String olahraga = Sequel.cariIsi("SELECT COUNT(*) AS total FROM rehabsos_olahraga WHERE no_rawat = ?",rs.getString("no_rawat"));
                        String kunj_pasien = Sequel.cariIsi("SELECT COUNT(*) AS total FROM rehabsos_waktu WHERE no_rawat = ?",rs.getString("no_rawat"));
                        
                        tabMode.addRow(new String[]{
                            i+".",
                            rs.getString("no_rawat"),
                            rs.getString("no_rkm_medis"),
                            rs.getString("nm_pasien"),
                            rs.getString("tgl_permintaan"),
                            rs.getString("rencana_layanan"),
                            rs.getString("bagian"),
                            rs.getString("dokter_perujuk"),
                            rs.getString("nm_dokter"),
                            rs.getString("tgl_pelaksanaan"),
                            rs.getString("jam_permintaan"),
                            lokasi,
                            rohani,
                            latker,
                            rekreasi,
                            kelompok,
                            daily,
                            olahraga,
                            rs.getString("stts_verif"),
                            rs.getString("petugas_psikolog"),
                            rs.getString("nama"),
                            rs.getString("posisi"),
                            kunj_pasien
                        });
                        
                    i++;
                    }
                    
        
                    if (cariverif.contains("Sudah")){
                        MnVerifikasi.setVisible(false);
                        MnBatalVerifikasi.setVisible(true);
                    } else {
                        MnVerifikasi.setVisible(true);
                        MnBatalVerifikasi.setVisible(false);
                    }

                }
            }
        } catch (SQLException e) {
            System.out.println("Notifikasi : " + e);
        }

        int b = tabMode.getRowCount();
        LCount.setText("" + b);
    }



    public void emptTeks() {
        KdDokter.setText("");
        NmDokter.setText("");
        kdptg.setText("");
        TPerawat.setText("");
        rencana_layanan.setText("");
        Bagian.setSelectedIndex(0);
//        Bagian1.setSelectedIndex(0);
//        KdOperasi.setText("");
//        NmOperasi.setText("");
//        KdRuangOperasi.setText("");
//        NmRuangOperasi.setText("");
//        JamMulai.setSelectedItem("00");
//        MenitMulai.setSelectedItem("00");
//        DetikMulai.setSelectedItem("00");
//        JamSelesai.setSelectedItem("00");
//        MenitSelesai.setSelectedItem("00");
//        DetikSelesai.setSelectedItem("00");
        DTPTgl.setDate(new Date());
        DTPTgl.requestFocus();
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TNoRm.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Valid.SetTgl(DTPTgl,tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            rencana_layanan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Bagian.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            Valid.SetTgl(DTPTgl1,tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            kdptg.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            TPerawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
        }
    }
    
    public void setNoRm(String norwt,String norm,String nama,String lokasi,String posisi) {
        TNoRw.setText(norwt);
        TPasien.setText(nama);
        TNoRm.setText(norm);
        this.posisi=posisi;
//        jLabel10.setText(posisi);
        if (posisi.equals("Ralan")){
            BtnHasilMatriks.setVisible(false);
            BtnTerapiKelompok.setVisible(false);
            BtnEvaluasiDaily.setVisible(false);
            BtnFormPelayananRohani.setVisible(false);
            BtnEvaluasiDaily1.setVisible(false);
            ChkAccor.setSelected(true);
        }
        TCari.setText(norwt);
        ChkInput.setSelected(true);
        isForm();
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,126));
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
        BtnSimpan.setEnabled(akses.getrehabsos());
        BtnHapus.setEnabled(akses.getrehabsos());
        BtnPrint.setEnabled(akses.getrehabsos());
        BtnEdit.setEnabled(akses.getrehabsos());
        
        BtnFormPelayananRohani.setEnabled(akses.gethasil_rehabsos());
//        BtnHasilRehab.setEnabled(akses.gethasil_rehabsos());
        BtnHasilMatriks.setEnabled(akses.gethasil_rehabsos());
        BtnTerapiKelompok.setEnabled(akses.gethasil_rehabsos());
        BtnEvaluasiDaily.setEnabled(akses.gethasil_rehabsos());
        BtnEvaluasiDaily1.setEnabled(akses.gethasil_rehabsos());
    }

    public void isMenu(){
        cariverif = "Sudah";
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(300,HEIGHT));
            FormMenu.setVisible(true); 
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){  
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormMenu.setVisible(false);    
            ChkAccor.setVisible(true);
        }
    }

    public void isKamarInap(){
        ChkInput.setVisible(false);
        PanelAccor.setVisible(false);
        cariverif = "";
        kdptg.setText("-");
        TPerawat.setText("-");
//        MnVerifikasi.setVisible(false);
//        tbObat.getColumnModel().getColumn(11).setMinWidth(0);
//        tbObat.getColumnModel().getColumn(11).setMaxWidth(0);
//        tbObat.getColumnModel().getColumn(11).setWidth(0);
        tbObat.getColumnModel().getColumn(12).setMinWidth(0);
        tbObat.getColumnModel().getColumn(12).setMaxWidth(0);
        tbObat.getColumnModel().getColumn(12).setWidth(0);
        tbObat.getColumnModel().getColumn(13).setMinWidth(0);
        tbObat.getColumnModel().getColumn(13).setMaxWidth(0);
        tbObat.getColumnModel().getColumn(13).setWidth(0);
        tbObat.getColumnModel().getColumn(14).setMinWidth(0);
        tbObat.getColumnModel().getColumn(14).setMaxWidth(0);
        tbObat.getColumnModel().getColumn(14).setWidth(0);
        tbObat.getColumnModel().getColumn(15).setMinWidth(0);
        tbObat.getColumnModel().getColumn(15).setMaxWidth(0);
        tbObat.getColumnModel().getColumn(15).setWidth(0);
        tbObat.getColumnModel().getColumn(16).setMinWidth(0);
        tbObat.getColumnModel().getColumn(16).setMaxWidth(0);
        tbObat.getColumnModel().getColumn(16).setWidth(0);
        tbObat.getColumnModel().getColumn(17).setWidth(0);
        tbObat.getColumnModel().getColumn(17).setMinWidth(0);
        tbObat.getColumnModel().getColumn(17).setMaxWidth(0);
        tbObat.setDefaultRenderer(Object.class, new CustomTableCellRenderer());
    }
}
