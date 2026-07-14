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
import kepegawaian.DlgCariPetugas;
import rekammedis.MasterCariTemplateLaporanOperasi;
import simrskhanza.DlgCariTagihanOperasi;


/**
 *
 * @author perpustakaan
 */
public final class DlgLaporanOperasi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private Date date = new Date();
    private String norawatibu="",mulai="",kodeoperator="",nmoperator="",finger="";
    private MasterCariTemplateLaporanOperasi template=new MasterCariTemplateLaporanOperasi(null,false);
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public DlgLaporanOperasi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No. Rawat","Nama Pasien","Tanggal Mulai","Diagnosa Pre Operasi",
                "Diagnosa Post Operasi","Jaringan di-Eksisi / -Insisi","Selesai Operasi",
                "Permintaan PA","Laporan Operasi",
                "Tindakan Operasi","Pendarahan", "Ket Pendarahan","Implant","Ket Implant",
                "Komplikasi","Ket Komplikasi", "Tranfusi","Ket Tranfusi","Ket Permintaan PA",
                "Konsultasi",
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
        MnLaporanOperasi = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnCari1 = new widget.Button();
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
        tgl2 = new widget.Tanggal();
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
        Implant = new widget.TextBox();
        jLabel13 = new widget.Label();
        Pendarahan = new widget.TextBox();
        jLabel14 = new widget.Label();
        jLabel15 = new widget.Label();
        cmbPendarahan = new widget.ComboBox();
        scrollPane3 = new widget.ScrollPane();
        tindakanOp = new widget.TextArea();
        cmbImplant = new widget.ComboBox();
        label13 = new widget.Label();
        tglmulai = new widget.Tanggal();
        Permintaan_PA = new widget.TextBox();
        jLabel17 = new widget.Label();
        cmbKomplikasi = new widget.ComboBox();
        Komplikasi = new widget.TextBox();
        jLabel18 = new widget.Label();
        cmbTranfusi = new widget.ComboBox();
        Tranfusi = new widget.TextBox();
        jLabel19 = new widget.Label();
        cmbKonsultasi = new widget.ComboBox();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnLaporanOperasi.setBackground(new java.awt.Color(255, 255, 254));
        MnLaporanOperasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnLaporanOperasi.setForeground(new java.awt.Color(50, 50, 50));
        MnLaporanOperasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnLaporanOperasi.setText("Laporan Operasi Pasien");
        MnLaporanOperasi.setName("MnLaporanOperasi"); // NOI18N
        MnLaporanOperasi.setPreferredSize(new java.awt.Dimension(220, 26));
        MnLaporanOperasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnLaporanOperasiActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnLaporanOperasi);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Laporan Operasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        BtnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnCari1.setMnemonic('E');
        BtnCari1.setText("Cari");
        BtnCari1.setToolTipText("Alt+E");
        BtnCari1.setName("BtnCari1"); // NOI18N
        BtnCari1.setPreferredSize(new java.awt.Dimension(100, 30));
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
        panelGlass8.add(BtnCari1);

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
        TglCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "15-12-2025" }));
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

        label12.setText("Selesai :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label12);
        label12.setBounds(300, 50, 101, 23);

        tgl2.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        tgl2.setName("tgl2"); // NOI18N
        tgl2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tgl2KeyPressed(evt);
            }
        });
        FormInput.add(tgl2);
        tgl2.setBounds(410, 50, 150, 23);

        PreOp.setHighlighter(null);
        PreOp.setName("PreOp"); // NOI18N
        PreOp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PreOpKeyPressed(evt);
            }
        });
        FormInput.add(PreOp);
        PreOp.setBounds(140, 80, 256, 23);

        jLabel10.setText("Diagnosis Pre-operatif :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(-10, 80, 145, 23);

        jLabel11.setText("Diagnosis Post-operatif :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(-10, 110, 145, 23);

        PostOp.setHighlighter(null);
        PostOp.setName("PostOp"); // NOI18N
        PostOp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PostOpKeyPressed(evt);
            }
        });
        FormInput.add(PostOp);
        PostOp.setBounds(140, 110, 256, 23);

        jLabel8.setText("Jaringan di-Eksisi / -Insisi :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(-10, 140, 145, 23);

        Jaringan.setHighlighter(null);
        Jaringan.setName("Jaringan"); // NOI18N
        Jaringan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JaringanKeyPressed(evt);
            }
        });
        FormInput.add(Jaringan);
        Jaringan.setBounds(140, 140, 256, 23);

        jLabel9.setText("Dikirim Pemeriksaan PA :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(-10, 170, 145, 23);

        DikirimPA.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        DikirimPA.setName("DikirimPA"); // NOI18N
        DikirimPA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DikirimPAKeyPressed(evt);
            }
        });
        FormInput.add(DikirimPA);
        DikirimPA.setBounds(140, 170, 130, 23);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane2.setName("scrollPane2"); // NOI18N

        Laporan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Laporan.setColumns(20);
        Laporan.setRows(5);
        Laporan.setName("Laporan"); // NOI18N
        scrollPane2.setViewportView(Laporan);

        FormInput.add(scrollPane2);
        scrollPane2.setBounds(500, 80, 320, 112);

        jLabel12.setText("Laporan Operasi :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(390, 80, 101, 23);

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
        btnTemplate.setBounds(470, 110, 28, 23);

        Implant.setHighlighter(null);
        Implant.setName("Implant"); // NOI18N
        Implant.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImplantKeyPressed(evt);
            }
        });
        FormInput.add(Implant);
        Implant.setBounds(750, 280, 256, 23);

        jLabel13.setText("Pemasangan Implant : ");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(520, 280, 130, 23);

        Pendarahan.setHighlighter(null);
        Pendarahan.setName("Pendarahan"); // NOI18N
        Pendarahan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PendarahanKeyPressed(evt);
            }
        });
        FormInput.add(Pendarahan);
        Pendarahan.setBounds(240, 280, 256, 23);

        jLabel14.setText("Jumlah Pendarahan : ");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(10, 280, 130, 23);

        jLabel15.setText("Tindakan Operasi : ");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(10, 200, 130, 23);

        cmbPendarahan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        cmbPendarahan.setName("cmbPendarahan"); // NOI18N
        cmbPendarahan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbPendarahanItemStateChanged(evt);
            }
        });
        FormInput.add(cmbPendarahan);
        cmbPendarahan.setBounds(150, 280, 72, 20);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        tindakanOp.setColumns(20);
        tindakanOp.setRows(5);
        tindakanOp.setName("tindakanOp"); // NOI18N
        scrollPane3.setViewportView(tindakanOp);

        FormInput.add(scrollPane3);
        scrollPane3.setBounds(140, 200, 440, 70);

        cmbImplant.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        cmbImplant.setName("cmbImplant"); // NOI18N
        cmbImplant.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbImplantItemStateChanged(evt);
            }
        });
        FormInput.add(cmbImplant);
        cmbImplant.setBounds(660, 280, 72, 20);

        label13.setText("Mulai Operasi :  ");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label13);
        label13.setBounds(20, 50, 120, 23);

        tglmulai.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        tglmulai.setName("tglmulai"); // NOI18N
        tglmulai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tglmulaiKeyPressed(evt);
            }
        });
        FormInput.add(tglmulai);
        tglmulai.setBounds(140, 50, 150, 23);

        Permintaan_PA.setHighlighter(null);
        Permintaan_PA.setName("Permintaan_PA"); // NOI18N
        Permintaan_PA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Permintaan_PAKeyPressed(evt);
            }
        });
        FormInput.add(Permintaan_PA);
        Permintaan_PA.setBounds(286, 170, 200, 23);

        jLabel17.setText("Komplikasi : ");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(520, 310, 130, 23);

        cmbKomplikasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ada", "Tidak" }));
        cmbKomplikasi.setName("cmbKomplikasi"); // NOI18N
        cmbKomplikasi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbKomplikasiItemStateChanged(evt);
            }
        });
        FormInput.add(cmbKomplikasi);
        cmbKomplikasi.setBounds(660, 310, 72, 20);

        Komplikasi.setHighlighter(null);
        Komplikasi.setName("Komplikasi"); // NOI18N
        Komplikasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KomplikasiKeyPressed(evt);
            }
        });
        FormInput.add(Komplikasi);
        Komplikasi.setBounds(750, 310, 256, 23);

        jLabel18.setText("Jumlah Tranfusi Instra OP : ");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(30, 310, 140, 23);

        cmbTranfusi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        cmbTranfusi.setName("cmbTranfusi"); // NOI18N
        cmbTranfusi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbTranfusiItemStateChanged(evt);
            }
        });
        FormInput.add(cmbTranfusi);
        cmbTranfusi.setBounds(180, 310, 72, 20);

        Tranfusi.setHighlighter(null);
        Tranfusi.setName("Tranfusi"); // NOI18N
        Tranfusi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TranfusiKeyPressed(evt);
            }
        });
        FormInput.add(Tranfusi);
        Tranfusi.setBounds(270, 310, 256, 23);

        jLabel19.setText("Konsultasi Intra Operatif : ");
        jLabel19.setName("jLabel19"); // NOI18N
        FormInput.add(jLabel19);
        jLabel19.setBounds(590, 240, 140, 23);

        cmbKonsultasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        cmbKonsultasi.setName("cmbKonsultasi"); // NOI18N
        cmbKonsultasi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbKonsultasiItemStateChanged(evt);
            }
        });
        FormInput.add(cmbKonsultasi);
        cmbKonsultasi.setBounds(740, 240, 72, 20);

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
            mulai=Sequel.cariIsi("select concat(booking_operasi.tanggal, ' ',booking_operasi.jam_mulai) as tanggal from booking_operasi where booking_operasi.no_rawat=?",TNoRw.getText());
            if(Sequel.menyimpantf2("laporan_operasi","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","laporan operasi",19,new String[]{
                    TNoRw.getText(),mulai,PreOp.getText(),
                    PostOp.getText(),Jaringan.getText(),Valid.SetTgl(tgl2.getSelectedItem()+"")+" "+tgl2.getSelectedItem().toString().substring(11,19),
                    DikirimPA.getSelectedItem().toString(),Laporan.getText(),
                    tindakanOp.getText(),cmbPendarahan.getSelectedItem().toString(),Pendarahan.getText(),
                    cmbImplant.getSelectedItem().toString(),Implant.getText(),
                    cmbKomplikasi.getSelectedItem().toString(),Komplikasi.getText(),
                    cmbTranfusi.getSelectedItem().toString(),Tranfusi.getText(),
                    Permintaan_PA.getText(),
                    cmbKonsultasi.getSelectedItem().toString()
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
            if(Sequel.queryu2tf("delete from laporan_operasi where tanggal=? and no_rawat=?",2,new String[]{
                tbObat.getValueAt(tbObat.getSelectedRow(),2).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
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
            Sequel.mengedit("laporan_operasi","tanggal=? and no_rawat=?","no_rawat=?,diagnosa_preop=?,diagnosa_postop=?,jaringan_dieksekusi=?,selesaioperasi=?,permintaan_pa=?,laporan_operasi=?,tindakan_op=?,pendarahan_opsi=?,pendarahan=?,implant_opsi=?,implant=?,komplikasi_opsi=?,komplikasi=?,tranfusi_opsi=?,tranfusi=?,permintaan_pa_isi=?,konsultasi_opsi=?",20,new String[]{
                TNoRw.getText(),
                PreOp.getText(),PostOp.getText(),
                Jaringan.getText(),Valid.SetTgl(tgl2.getSelectedItem()+"")+" "+tgl2.getSelectedItem().toString().substring(11,19),
                DikirimPA.getSelectedItem().toString(),Laporan.getText(),
                tindakanOp.getText(),cmbPendarahan.getSelectedItem().toString(),
                Pendarahan.getText(),cmbImplant.getSelectedItem().toString(),
                Implant.getText(),
                cmbKomplikasi.getSelectedItem().toString(),Komplikasi.getText(),
                cmbTranfusi.getSelectedItem().toString(),Tranfusi.getText(),
                Permintaan_PA.getText(),
                cmbKonsultasi.getSelectedItem().toString(),
                tbObat.getValueAt(tbObat.getSelectedRow(),2).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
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

    private void PreOpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PreOpKeyPressed
        Valid.pindah(evt,tgl2,PostOp);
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

    private void ImplantKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImplantKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_ImplantKeyPressed

    private void PendarahanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PendarahanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PendarahanKeyPressed

    private void cmbPendarahanItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbPendarahanItemStateChanged
        // TODO add your handling code here:
        if(cmbPendarahan.getSelectedIndex()==0){
            Pendarahan.setEnabled(true);
        }else if(cmbPendarahan.getSelectedIndex()==1){
            Pendarahan.setText("-");
        }
    }//GEN-LAST:event_cmbPendarahanItemStateChanged

    private void cmbImplantItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbImplantItemStateChanged
        // TODO add your handling code here:
        if(cmbImplant.getSelectedIndex()==0){
            Implant.setEnabled(true);
        }else if(cmbImplant.getSelectedIndex()==1){
            Implant.setText("-");
        }
    }//GEN-LAST:event_cmbImplantItemStateChanged

    private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        DlgCariTagihanOperasi form=new DlgCariTagihanOperasi(null,false);
        //form.emptTeks();      
        form.setPasien(TNoRw.getText());
        form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        form.setLocationRelativeTo(internalFrame1);
        form.setVisible(true);
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnCari1ActionPerformed

    private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnSimpan, BtnKeluar);
        }
    }//GEN-LAST:event_BtnCari1KeyPressed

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

    private void MnLaporanOperasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnLaporanOperasiActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(!tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().equals("")){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("norawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                param.put("tanggaloperasi",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
                kodeoperator=Sequel.cariIsi("select operasi.operator1 from operasi where operasi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' and tgl_operasi='"+tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()+"'");
                nmoperator=Sequel.cariIsi("select dokter.nm_dokter from operasi inner join dokter on dokter.kd_dokter = operasi.operator1 where operasi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' and tgl_operasi='"+tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()+"'");
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",kodeoperator);
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+nmoperator+"\nID "+(finger.equals("")?kodeoperator:finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()));

                try {
                    try {
                        rs=koneksi.prepareStatement(
                            "select penilaian_pre_operasi.no_rawat, penilaian_pre_operasi.tanggal,"+
                            "penilaian_pre_operasi.kd_dokter,penilaian_pre_operasi.ringkasan_klinik,penilaian_pre_operasi.pemeriksaan_fisik,penilaian_pre_operasi.pemeriksaan_diagnostik,"+
                            "penilaian_pre_operasi.diagnosa_pre_operasi,penilaian_pre_operasi.rencana_tindakan_bedah,penilaian_pre_operasi.hal_hal_yang_perludi_persiapkan,"+
                            "penilaian_pre_operasi.terapi_pre_operasi,dokter.nm_dokter from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                            "inner join penilaian_pre_operasi on reg_periksa.no_rawat=penilaian_pre_operasi.no_rawat "+
                            "inner join dokter on penilaian_pre_operasi.kd_dokter=dokter.kd_dokter where penilaian_pre_operasi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                            "order by penilaian_pre_operasi.tanggal desc limit 1").executeQuery();
                        if(rs.next()){
                            param.put("tanggal", rs.getString("tanggal"));
                            param.put("dokter", rs.getString("nm_dokter"));
                            param.put("ringkasan_klinik", rs.getString("ringkasan_klinik"));
                            param.put("pemeriksaan_fisik", rs.getString("pemeriksaan_fisik"));
                            param.put("pemeriksaan_diagnostik", rs.getString("pemeriksaan_diagnostik"));
                            param.put("diagnosa_pre_operasi", rs.getString("diagnosa_pre_operasi"));
                            param.put("rencana_tindakan_bedah", rs.getString("rencana_tindakan_bedah"));
                            param.put("persiapan", rs.getString("hal_hal_yang_perludi_persiapkan"));
                            param.put("terapi_pre_operasi", rs.getString("terapi_pre_operasi"));

                            if(Sequel.cariIsi("select reg_periksa.status_lanjut from reg_periksa where reg_periksa.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()).equals("Ralan")){
                                // ruang poli
                                param.put("ruang",
                                    Sequel.cariIsi(
                                        "SELECT poliklinik.nm_poli FROM poliklinik " +
                                        "INNER JOIN reg_periksa ON reg_periksa.kd_poli = poliklinik.kd_poli " +
                                        "WHERE reg_periksa.no_rawat=?",
                                        rs.getString("no_rawat")
                                    )
                                );
                            } else {
                                param.put("ruang",
                                    Sequel.cariIsi("select nm_bangsal from bangsal "
                                            + "inner join kamar inner join kamar_inap "
                                            + "on bangsal.kd_bangsal=kamar.kd_bangsal and kamar_inap.kd_kamar=kamar.kd_kamar "
                                            + "where no_rawat=? order by tgl_masuk desc limit 1 ",rs.getString("no_rawat")));
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs!=null){
                            rs.close();
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Notif : "+e);
                }          
                Valid.MyReport("rptLaporanOperasi.jasper","report","::[ Laporan Operasi ]::",param);
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan pilih data, klik pada No.Rawat ..!!");
            }
        }
    }//GEN-LAST:event_MnLaporanOperasiActionPerformed

    private void tglmulaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tglmulaiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tglmulaiKeyPressed

    private void Permintaan_PAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Permintaan_PAKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Permintaan_PAKeyPressed

    private void cmbKomplikasiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbKomplikasiItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbKomplikasiItemStateChanged

    private void KomplikasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KomplikasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KomplikasiKeyPressed

    private void cmbTranfusiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbTranfusiItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTranfusiItemStateChanged

    private void TranfusiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TranfusiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TranfusiKeyPressed

    private void cmbKonsultasiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbKonsultasiItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbKonsultasiItemStateChanged

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgLaporanOperasi dialog = new DlgLaporanOperasi(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari1;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.ComboBox DikirimPA;
    private widget.PanelBiasa FormInput;
    private widget.TextBox Implant;
    private widget.TextBox Jaringan;
    private widget.TextBox Komplikasi;
    private widget.Label LCount;
    private widget.TextArea Laporan;
    private javax.swing.JMenuItem MnLaporanOperasi;
    private javax.swing.JPanel PanelInput;
    private widget.TextBox Pendarahan;
    private widget.TextBox Permintaan_PA;
    private widget.TextBox PostOp;
    private widget.TextBox PreOp;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal TglCari;
    private widget.Tanggal TglCari2;
    private widget.TextBox Tranfusi;
    private widget.Button btnTemplate;
    private widget.ComboBox cmbImplant;
    private widget.ComboBox cmbKomplikasi;
    private widget.ComboBox cmbKonsultasi;
    private widget.ComboBox cmbPendarahan;
    private widget.ComboBox cmbTranfusi;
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
    private widget.Label jLabel21;
    private widget.Label jLabel3;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.Label label12;
    private widget.Label label13;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.Table tbObat;
    private widget.Tanggal tgl2;
    private widget.Tanggal tglmulai;
    private widget.TextArea tindakanOp;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                    "SELECT " +
            "  laporan_operasi.no_rawat, " +
            "  pasien.nm_pasien, " +
            "  laporan_operasi.tanggal, " +
            "  laporan_operasi.diagnosa_preop, " +
            "  laporan_operasi.diagnosa_postop, " +
            "  laporan_operasi.jaringan_dieksekusi, " +
            "  laporan_operasi.selesaioperasi, " +
            "  laporan_operasi.permintaan_pa, " +
            "  laporan_operasi.laporan_operasi, " +
            "  laporan_operasi.tindakan_op, " +
            "  laporan_operasi.pendarahan_opsi, "+
            "  laporan_operasi.pendarahan, "+
            "  laporan_operasi.implant_opsi, "+
            "  laporan_operasi.implant, "+
            "  laporan_operasi.komplikasi_opsi, " +
            "  laporan_operasi.komplikasi, "+
            "  laporan_operasi.tranfusi_opsi, "+
            "  laporan_operasi.tranfusi, "+
            "  laporan_operasi.permintaan_pa_isi, "+
            "  laporan_operasi.konsultasi_opsi "+
            "  FROM laporan_operasi INNER JOIN reg_periksa ON reg_periksa.no_rawat = laporan_operasi.no_rawat " +
            "  INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis where laporan_operasi.no_rawat like ? and laporan_operasi.tanggal between ? and ? ");
            try {
                ps.setString(1,"%"+TCari.getText()+"%");
                ps.setString(2,Valid.SetTgl(TglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(3,Valid.SetTgl(TglCari2.getSelectedItem()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("diagnosa_preop"),
                        rs.getString("diagnosa_postop"),rs.getString("jaringan_dieksekusi"),rs.getString("selesaioperasi"),
                        rs.getString("permintaan_pa"),rs.getString("laporan_operasi"),
                        rs.getString("tindakan_op"),rs.getString("pendarahan_opsi"),rs.getString("pendarahan"),
                        rs.getString("implant_opsi"),rs.getString("implant"),
                        rs.getString("komplikasi_opsi"),rs.getString("komplikasi"),
                        rs.getString("tranfusi_opsi"),rs.getString("tranfusi"),
                        rs.getString("permintaan_pa_isi"),rs.getString("konsultasi_opsi")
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
        PreOp.setText("");
        PostOp.setText("");
        Jaringan.setText("");
        Laporan.setText("");
        tindakanOp.setText("");
        Pendarahan.setText("");
        Implant.setText("");
        DikirimPA.setSelectedIndex(0);
        cmbPendarahan.setSelectedIndex(0);
        cmbImplant.setSelectedIndex(0);
        cmbKomplikasi.setSelectedIndex(0);
        Komplikasi.setText("");
        cmbTranfusi.setSelectedIndex(0);
        Tranfusi.setText("");
        Permintaan_PA.setText("");
        cmbKonsultasi.setSelectedIndex(0);
        tgl2.setDate(new Date());
        mulai="";
    }

   

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            PreOp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            PostOp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Jaringan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
//            Valid.SetTgl(tgl,tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            Valid.SetTgl2(tgl2,tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Laporan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            DikirimPA.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            tindakanOp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            cmbPendarahan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            Pendarahan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            cmbImplant.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            Implant.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            cmbKomplikasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            Komplikasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            cmbTranfusi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            Tranfusi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            Permintaan_PA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            cmbKonsultasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            
//            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
//            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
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
    
    public void tanggal(String tanggal){
        mulai=tanggal;
//        TglCari.setSelectedItem(Valid.SetTgl(tanggal));
    }
    
    public void setNoRm(String norm,Date tgl1,Date tgl2,String nama){
        TglCari.setDate(tgl1);
        TglCari2.setDate(tgl2);
        TNoRw.setText(norm);
        TCari.setText(norm);
        TPasien.setText(nama);
        mulai=Sequel.cariIsi("select concat(booking_operasi.tanggal, ' ',booking_operasi.jam_mulai) as tanggal from booking_operasi where booking_operasi.no_rawat=?",norm);
        tampil();
    }
    
    public void setNoRm(String norm,String nama){
        TNoRw.setText(norm);
        TCari.setText(norm);
        TPasien.setText(nama);
        mulai=Sequel.cariIsi("select concat(booking_operasi.tanggal, ' ',booking_operasi.jam_mulai) as tanggal from booking_operasi where booking_operasi.no_rawat=?",norm);
        tampil();
    }
}
