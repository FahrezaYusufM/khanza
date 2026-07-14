package ipsrs;


import inventory.*;
import fungsi.WarnaTable2;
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
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import simrskhanza.DlgCariBangsal;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class IPSRSMutasiBarang extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private riwayatipsrs Trackipsrs=new riwayatipsrs();
    private PreparedStatement ps,psstok;
    private ResultSet rs,rsstok;
    private int jml=0,i=0,row=0,index=0,pilihan=0;
    private String[] kodebarang,namabarang,jumlah,satuan,nobatch,nofaktur,kadaluarsa;
    private double[] harga,total,stokasal,stoktujuan; 
    private DlgCariBangsal bangsal=new DlgCariBangsal(null,false);
    private double stok_asal,stok_tujuan;
    private WarnaTable2 warna=new WarnaTable2();
    public boolean tampilkanpermintaan=false;
    private boolean sukses=false;
    private String aktifkanbatch="no",DEPOAKTIFOBAT="",hppfarmasi="",nomorpermintaan="";
    private DlgPindahGudangIPSRS pindah=new DlgPindahGudangIPSRS(null,false);

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public IPSRSMutasiBarang(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode=new DefaultTableModel(null,new Object[]{"Jml","Harga","Total","Kode Barang","Nama Barang","Satuan","Stok Asal","Stok Tujuan","No.Batch","No.Faktur","Kadaluarsa"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==8)||(colIndex==9)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                 java.lang.String.class,java.lang.Double.class,java.lang.Double.class,java.lang.String.class,
                 java.lang.String.class,java.lang.String.class,java.lang.Double.class,java.lang.Double.class,
                 java.lang.String.class,java.lang.String.class,java.lang.String.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbDokter.setModel(tabMode);

        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(40);
            }else if(i==1){
                column.setPreferredWidth(75);
            }else if(i==2){
                column.setPreferredWidth(85);
            }else if(i==3){
                column.setPreferredWidth(95);
            }else if(i==4){
                column.setPreferredWidth(300);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(70);
            }else if(i==9){
                column.setPreferredWidth(100);
            }else if(i==10){
                column.setPreferredWidth(65);
            }
        }
        warna.kolom=0;
        tbDokter.setDefaultRenderer(Object.class,warna);

        kddari.setDocument(new batasInput((byte)10).getKata(kddari));
        kdke.setDocument(new batasInput((byte)10).getKata(kdke));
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
        bangsal.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(akses.getform().equals("DlgMutasiBarang")){
                    if(bangsal.getTable().getSelectedRow()!= -1){   
                        if(pilihan==2){
                            kdke.setText(bangsal.getTable().getValueAt(bangsal.getTable().getSelectedRow(),0).toString());
                            nmke.setText(bangsal.getTable().getValueAt(bangsal.getTable().getSelectedRow(),1).toString());
                            kdke.requestFocus();
                        }else if(pilihan==1){
                            kddari.setText(bangsal.getTable().getValueAt(bangsal.getTable().getSelectedRow(),0).toString());
                            nmdari.setText(bangsal.getTable().getValueAt(bangsal.getTable().getSelectedRow(),1).toString());
                            kddari.requestFocus();
                        }                    
                        tampil();
                        if((!kdke.getText().equals(""))&&(!kddari.getText().equals(""))){
                            isCekStok();
                        }
                    }                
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

        Kd2 = new widget.TextBox();
        Popup = new javax.swing.JPopupMenu();
        ppBersihkan = new javax.swing.JMenuItem();
        ppStok = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        panelisi1 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari1 = new widget.Button();
        label11 = new widget.Label();
        BtnCari = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi3 = new widget.panelisi();
        label17 = new widget.Label();
        kddari = new widget.TextBox();
        nmdari = new widget.TextBox();
        btnDari = new widget.Button();
        btnKe = new widget.Button();
        nmke = new widget.TextBox();
        kdke = new widget.TextBox();
        label32 = new widget.Label();
        Tanggal = new widget.Tanggal();
        Keterangan = new widget.TextBox();
        label39 = new widget.Label();
        label18 = new widget.Label();

        Kd2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        Kd2.setName("Kd2"); // NOI18N
        Kd2.setPreferredSize(new java.awt.Dimension(207, 23));

        Popup.setName("Popup"); // NOI18N

        ppBersihkan.setBackground(new java.awt.Color(255, 255, 254));
        ppBersihkan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppBersihkan.setForeground(new java.awt.Color(50, 50, 50));
        ppBersihkan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppBersihkan.setText("Bersihkan Jumlah");
        ppBersihkan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppBersihkan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppBersihkan.setName("ppBersihkan"); // NOI18N
        ppBersihkan.setPreferredSize(new java.awt.Dimension(200, 25));
        ppBersihkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppBersihkanActionPerformed(evt);
            }
        });
        Popup.add(ppBersihkan);

        ppStok.setBackground(new java.awt.Color(255, 255, 254));
        ppStok.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppStok.setForeground(new java.awt.Color(50, 50, 50));
        ppStok.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppStok.setText("Tampilkan Semua Stok");
        ppStok.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppStok.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppStok.setName("ppStok"); // NOI18N
        ppStok.setPreferredSize(new java.awt.Dimension(200, 25));
        ppStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppStokActionPerformed(evt);
            }
        });
        Popup.add(ppStok);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Mutasi Gudang IPSRS ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setComponentPopupMenu(Popup);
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
        tbDokter.setComponentPopupMenu(Popup);
        tbDokter.setName("tbDokter"); // NOI18N
        tbDokter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDokterMouseClicked(evt);
            }
        });
        tbDokter.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                tbDokterPropertyChange(evt);
            }
        });
        tbDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbDokterKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbDokterKeyReleased(evt);
            }
        });
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(734, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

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
        panelisi1.add(BtnSimpan);

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(77, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(270, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi1.add(TCari);

        BtnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari1.setMnemonic('1');
        BtnCari1.setToolTipText("Alt+1");
        BtnCari1.setName("BtnCari1"); // NOI18N
        BtnCari1.setPreferredSize(new java.awt.Dimension(28, 23));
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
        panelisi1.add(BtnCari1);

        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(25, 23));
        panelisi1.add(label11);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnCari.setMnemonic('C');
        BtnCari.setText("Cari");
        BtnCari.setToolTipText("Alt+C");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(100, 30));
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

        internalFrame1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        panelisi3.setName("panelisi3"); // NOI18N
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 73));
        panelisi3.setLayout(null);

        label17.setText("Dari :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi3.add(label17);
        label17.setBounds(0, 10, 45, 23);

        kddari.setEditable(false);
        kddari.setName("kddari"); // NOI18N
        kddari.setPreferredSize(new java.awt.Dimension(80, 23));
        kddari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kddariKeyPressed(evt);
            }
        });
        panelisi3.add(kddari);
        kddari.setBounds(49, 10, 90, 23);

        nmdari.setEditable(false);
        nmdari.setName("nmdari"); // NOI18N
        nmdari.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(nmdari);
        nmdari.setBounds(141, 10, 257, 23);

        btnDari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnDari.setMnemonic('1');
        btnDari.setToolTipText("Alt+1");
        btnDari.setName("btnDari"); // NOI18N
        btnDari.setPreferredSize(new java.awt.Dimension(28, 23));
        btnDari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDariActionPerformed(evt);
            }
        });
        panelisi3.add(btnDari);
        btnDari.setBounds(400, 10, 28, 23);

        btnKe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnKe.setMnemonic('1');
        btnKe.setToolTipText("Alt+1");
        btnKe.setName("btnKe"); // NOI18N
        btnKe.setPreferredSize(new java.awt.Dimension(28, 23));
        btnKe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeActionPerformed(evt);
            }
        });
        panelisi3.add(btnKe);
        btnKe.setBounds(400, 40, 28, 23);

        nmke.setEditable(false);
        nmke.setName("nmke"); // NOI18N
        nmke.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(nmke);
        nmke.setBounds(141, 40, 257, 23);

        kdke.setEditable(false);
        kdke.setName("kdke"); // NOI18N
        kdke.setPreferredSize(new java.awt.Dimension(80, 23));
        kdke.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdkeKeyPressed(evt);
            }
        });
        panelisi3.add(kdke);
        kdke.setBounds(49, 40, 90, 23);

        label32.setText("Tanggal :");
        label32.setName("label32"); // NOI18N
        label32.setPreferredSize(new java.awt.Dimension(35, 23));
        panelisi3.add(label32);
        label32.setBounds(458, 10, 70, 23);

        Tanggal.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        panelisi3.add(Tanggal);
        Tanggal.setBounds(532, 10, 140, 23);

        Keterangan.setHighlighter(null);
        Keterangan.setName("Keterangan"); // NOI18N
        Keterangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeteranganKeyPressed(evt);
            }
        });
        panelisi3.add(Keterangan);
        Keterangan.setBounds(532, 40, 190, 23);

        label39.setText("Keterangan :");
        label39.setName("label39"); // NOI18N
        label39.setPreferredSize(new java.awt.Dimension(35, 23));
        panelisi3.add(label39);
        label39.setBounds(458, 40, 70, 23);

        label18.setText("Ke :");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi3.add(label18);
        label18.setBounds(0, 40, 45, 23);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);
        internalFrame1.getAccessibleContext().setAccessibleName("::[ Mutasi Barang IPSRS ]::");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        pindah.tampil(" order by mutasiipsrs.tanggal");
        pindah.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pindah.setLocationRelativeTo(internalFrame1);
        pindah.setAlwaysOnTop(false);
        pindah.setVisible(true);
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
            dispose();  
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){            
            dispose();              
        }else{Valid.pindah(evt,BtnSimpan,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed

    // ====== Konstanta kolom ======
    final int COL_JUMLAH    = 0;
    final int COL_HARGA     = 1;
    final int COL_TOTAL     = 2;
    final int COL_KODE      = 3;
    final int COL_STOK_ASAL = 6;
    final int COL_STOK_TUJU = 7;
    final int COL_BATCH_ID  = 8;
    final int COL_NO_FAKTUR = 9;

    // ====== Hitung baris aktif ======
    int jml = tbDokter.getRowCount();
    int aktif = 0;
    for (int i = 0; i < jml; i++) {
        if (Valid.SetAngka(String.valueOf(tabMode.getValueAt(i, COL_JUMLAH))) > 0) {
            aktif++;
        }
    }

    // ====== Validasi ======
    if (nmdari.getText().trim().equals("") || kddari.getText().trim().equals("")) {
        Valid.textKosong(kddari, "Stok Asal");
        return;
    }
    if (nmke.getText().trim().equals("") || kdke.getText().trim().equals("")) {
        Valid.textKosong(kdke, "Stok Tujuan");
        return;
    }
    if (kdke.getText().trim().equals(kddari.getText().trim())) {
        JOptionPane.showMessageDialog(null, "Dari dan Ke harus beda...!!!");
        kdke.requestFocus();
        return;
    }
    if (aktif <= 0) {
        JOptionPane.showMessageDialog(null, "Maaf, silahkan masukkan jumlah mutasi...!!!!");
        tbDokter.requestFocus();
        return;
    }
    if (Keterangan.getText().trim().equals("")) {
        Valid.textKosong(Keterangan, "Keterangan");
        return;
    }

    for (int i = 0; i < jml; i++) {
        if (Valid.SetAngka(String.valueOf(tabMode.getValueAt(i, COL_JUMLAH))) > 0) {
            String batchId = String.valueOf(tabMode.getValueAt(i, COL_BATCH_ID)).trim();
            String noFak   = String.valueOf(tabMode.getValueAt(i, COL_NO_FAKTUR)).trim();
            if (batchId.length() == 0 || noFak.length() == 0) {
                JOptionPane.showMessageDialog(null, 
                    "Batch/Faktur kosong pada baris ke-" + (i + 1));
                return;
            }
        }
    }

    int conf = JOptionPane.showConfirmDialog(
        rootPane,
        "Eeiiiiiits, udah bener belum data yang mau disimpan..??",
        "Konfirmasi",
        JOptionPane.YES_NO_OPTION
    );
    if (conf != JOptionPane.YES_OPTION) return;

    // ====== Tanggal & waktu ======
    String waktu = Valid.SetTgl(Tanggal.getSelectedItem()+"") + " " + 
                   Tanggal.getSelectedItem().toString().substring(11,19);
    String tglRwy = Valid.SetTgl(Tanggal.getSelectedItem()+"");
    String jamRwy = Tanggal.getSelectedItem().toString().substring(11,19);
    String petugas = akses.getkode(); // <-- sesuaikan

    // ====== SQL ======
    final String SQL_KURANGI_ASAL =
        "UPDATE gudangipsrs SET stok = stok - ? " +
        "WHERE kd_bangsal=? AND kode_brng=? AND batch_id=? AND no_faktur=? AND stok >= ?";

    final String SQL_TAMBAH_TUJUAN_UPDATE =
        "UPDATE gudangipsrs SET stok = stok + ? " +
        "WHERE kd_bangsal=? AND kode_brng=? AND batch_id=? AND no_faktur=?";

    final String SQL_TAMBAH_TUJUAN_INSERT =
        "INSERT INTO gudangipsrs (kode_brng,kd_bangsal,stok,no_faktur,batch_id) VALUES (?,?,?,?,?)";

    final String SQL_INSERT_MUTASI =
        "INSERT INTO mutasiipsrs (kode_brng,jml,harga,kd_bangsaldari,kd_bangsalke,tanggal,keterangan,batch_id,no_faktur) " +
        "VALUES (?,?,?,?,?,?,?,?,?)";

    final String SQL_STOK_FOR_UPDATE =
        "SELECT stok FROM gudangipsrs WHERE kd_bangsal=? AND kode_brng=? AND batch_id=? AND no_faktur=? FOR UPDATE";

    final String SQL_INSERT_RIWAYAT =
        "INSERT INTO ipsrs_riwayat_barang " +
        "(kode_brng,stok_awal,masuk,keluar,stok_akhir,posisi,tanggal,jam,petugas,status) " +
        "VALUES (?,?,?,?,?,?,?,?,?,?)";

    PreparedStatement psKurang=null, psTambahU=null, psTambahI=null, psMutasi=null, psStok=null, psRwy=null;
    ResultSet rsStok=null;

    // ====== TRANSAKSI ======
    Sequel.AutoComitFalse();
    boolean sukses = true;

    try {
        psKurang  = koneksi.prepareStatement(SQL_KURANGI_ASAL);
        psTambahU = koneksi.prepareStatement(SQL_TAMBAH_TUJUAN_UPDATE);
        psTambahI = koneksi.prepareStatement(SQL_TAMBAH_TUJUAN_INSERT);
        psMutasi  = koneksi.prepareStatement(SQL_INSERT_MUTASI);
        psStok    = koneksi.prepareStatement(SQL_STOK_FOR_UPDATE);
        psRwy     = koneksi.prepareStatement(SQL_INSERT_RIWAYAT);

        for (int i = 0; i < jml; i++) {

            double qty = Valid.SetAngka(String.valueOf(tabMode.getValueAt(i, COL_JUMLAH)));
            if (qty <= 0) continue;

            String kode    = String.valueOf(tabMode.getValueAt(i, COL_KODE));
            String batchId = String.valueOf(tabMode.getValueAt(i, COL_BATCH_ID));
            String noFak   = String.valueOf(tabMode.getValueAt(i, COL_NO_FAKTUR));
            double harga   = Valid.SetAngka(String.valueOf(tabMode.getValueAt(i, COL_HARGA)));

            // === Ambil stok awal gudang umum ===
            double stokAwal = 0;
            psStok.setString(1, kddari.getText());
            psStok.setString(2, kode);
            psStok.setString(3, batchId);
            psStok.setString(4, noFak);
            rsStok = psStok.executeQuery();
            if (rsStok.next()) stokAwal = rsStok.getDouble(1);
            if (rsStok != null) { rsStok.close(); rsStok = null; }

            // === Kurangi stok asal ===
            psKurang.setDouble(1, qty);
            psKurang.setString(2, kddari.getText());
            psKurang.setString(3, kode);
            psKurang.setString(4, batchId);
            psKurang.setString(5, noFak);
            psKurang.setDouble(6, qty);

            if (psKurang.executeUpdate() <= 0) {
                sukses = false;
                JOptionPane.showMessageDialog(null, "Stok tidak cukup / tidak ditemukan: " + kode);
                break;
            }

            // === Simpan riwayat barang keluar ===
            double stokAkhir = stokAwal - qty;

            psRwy.setString(1, kode);
            psRwy.setDouble(2, stokAwal);
            psRwy.setDouble(3, 0);
            psRwy.setDouble(4, qty);
            psRwy.setDouble(5, stokAkhir);
            psRwy.setString(6, "Stok Keluar");
            psRwy.setString(7, tglRwy);
            psRwy.setString(8, jamRwy);
            psRwy.setString(9, petugas);
            psRwy.setString(10,"Simpan");

            if (psRwy.executeUpdate() <= 0) {
                sukses = false;
                JOptionPane.showMessageDialog(null, "Gagal simpan riwayat: " + kode);
                break;
            }

            // === Tambah stok tujuan ===
            psTambahU.setDouble(1, qty);
            psTambahU.setString(2, kdke.getText());
            psTambahU.setString(3, kode);
            psTambahU.setString(4, batchId);
            psTambahU.setString(5, noFak);

            if (psTambahU.executeUpdate() <= 0) {
                psTambahI.setString(1, kode);
                psTambahI.setString(2, kdke.getText());
                psTambahI.setDouble(3, qty);
                psTambahI.setString(4, noFak);
                psTambahI.setString(5, batchId);

                if (psTambahI.executeUpdate() <= 0) {
                    sukses = false;
                    JOptionPane.showMessageDialog(null, "Gagal tambah stok tujuan: " + kode);
                    break;
                }
            }

            // === Catat mutasi ===
            psMutasi.setString(1, kode);
            psMutasi.setDouble(2, qty);
            psMutasi.setDouble(3, harga);
            psMutasi.setString(4, kddari.getText());
            psMutasi.setString(5, kdke.getText());
            psMutasi.setString(6, waktu);
            psMutasi.setString(7, Keterangan.getText());
            psMutasi.setString(8, batchId);
            psMutasi.setString(9, noFak);

            if (psMutasi.executeUpdate() <= 0) {
                sukses = false;
                JOptionPane.showMessageDialog(null, "Gagal simpan mutasi: " + kode);
                break;
            }
        }

        if (sukses) {
            Sequel.Commit();
            tampil();
            JOptionPane.showMessageDialog(null,"Proses mutasi berhasil disimpan.");
        } else {
            Sequel.RollBack();
        }

    } catch (Exception e) {
        Sequel.RollBack();
        JOptionPane.showMessageDialog(null,"Error simpan mutasi: " + e);
    } finally {
        try { if (rsStok != null) rsStok.close(); } catch (Exception e) {}
        try { if (psRwy != null) psRwy.close(); } catch (Exception e) {}
        try { if (psStok != null) psStok.close(); } catch (Exception e) {}
        try { if (psMutasi != null) psMutasi.close(); } catch (Exception e) {}
        try { if (psTambahI != null) psTambahI.close(); } catch (Exception e) {}
        try { if (psTambahU != null) psTambahU.close(); } catch (Exception e) {}
        try { if (psKurang != null) psKurang.close(); } catch (Exception e) {}
        Sequel.AutoComitTrue();
    }
        
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnKeluar,TCari);
        }
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnSimpan,BtnKeluar);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            tampil();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari1.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            kddari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbDokter.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        tampil();
}//GEN-LAST:event_BtnCari1ActionPerformed

private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            tampil();
        }else{
            Valid.pindah(evt, BtnSimpan, BtnKeluar);
        }
}//GEN-LAST:event_BtnCari1KeyPressed

private void ppBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppBersihkanActionPerformed
            for(i=0;i<tbDokter.getRowCount();i++){ 
                tbDokter.setValueAt("",i,0);
                tbDokter.setValueAt(0,i,2);
            }
}//GEN-LAST:event_ppBersihkanActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(tampilkanpermintaan==true){
            tampil();
        }           
    }//GEN-LAST:event_formWindowOpened

    private void kddariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kddariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            nmdari.setText(bangsal.tampil3(kddari.getText()));  
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            nmdari.setText(bangsal.tampil3(kddari.getText())); 
            TCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            nmdari.setText(bangsal.tampil3(kddari.getText())); 
            kdke.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnDariActionPerformed(null);
        }
    }//GEN-LAST:event_kddariKeyPressed

    private void btnDariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDariActionPerformed
        pilihan=1;
        akses.setform("DlgMutasiBarang");
        bangsal.emptTeks();
        bangsal.isCek();
        bangsal.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        bangsal.setLocationRelativeTo(internalFrame1);
        bangsal.setAlwaysOnTop(false);
        bangsal.setVisible(true);
    }//GEN-LAST:event_btnDariActionPerformed

    private void btnKeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeActionPerformed
        akses.setform("DlgMutasiBarang");
        pilihan=2;
        bangsal.emptTeks();
        bangsal.isCek();
        bangsal.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        bangsal.setLocationRelativeTo(internalFrame1);
        bangsal.setAlwaysOnTop(false);
        bangsal.setVisible(true);
    }//GEN-LAST:event_btnKeActionPerformed

    private void kdkeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdkeKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select bangsal.nm_bangsal from bangsal where bangsal.kd_bangsal='"+kdke.getText()+"'", nmke);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Sequel.cariIsi("select bangsal.nm_bangsal from bangsal where bangsal.kd_bangsal='"+kdke.getText()+"'", nmke);
            kddari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            Sequel.cariIsi("select bangsal.nm_bangsal from bangsal where bangsal.kd_bangsal='"+kdke.getText()+"'", nmke);
            BtnSimpan.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnKeActionPerformed(null);
        }
    }//GEN-LAST:event_kdkeKeyPressed

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        Valid.pindah(evt,Keterangan,BtnSimpan);
    }//GEN-LAST:event_TanggalKeyPressed

    private void KeteranganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeteranganKeyPressed
        Valid.pindah(evt,Tanggal,TCari);
    }//GEN-LAST:event_KeteranganKeyPressed

    private void tbDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDokterKeyPressed
        if(tabMode.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_DELETE){
                try {
                    if(tbDokter.getSelectedColumn()==0){
                        tbDokter.setValueAt("",tbDokter.getSelectedRow(),0);
                        tbDokter.setValueAt(0,tbDokter.getSelectedRow(),6);
                        tbDokter.setValueAt(0,tbDokter.getSelectedRow(),2);
                        tbDokter.setValueAt(0,tbDokter.getSelectedRow(),7);
                    }
                } catch (Exception e) {
                } 
            }else if(evt.getKeyCode()==KeyEvent.VK_SHIFT){
                TCari.setText("");
                TCari.requestFocus();
            }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
                if(tbDokter.getSelectedColumn()==1){
                    TCari.setText("");
                    TCari.requestFocus();
                }else if(tbDokter.getSelectedColumn()==8){
                    try {
                        if(!tbDokter.getValueAt(tbDokter.getSelectedRow(),8).toString().equals("")){
                            psstok=koneksi.prepareStatement("select data_batch.no_faktur,data_batch."+hppfarmasi+" as dasar,ifnull(data_batch.tgl_kadaluarsa,'0000-00-00') as tgl_kadaluarsa from data_batch where data_batch.no_batch=? and data_batch.kode_brng=? and data_batch.sisa>0 order by data_batch.tgl_kadaluarsa limit 1");
                            try {
                                psstok.setString(1,tbDokter.getValueAt(tbDokter.getSelectedRow(),8).toString());
                                psstok.setString(2,tbDokter.getValueAt(tbDokter.getSelectedRow(),3).toString());
                                rsstok=psstok.executeQuery();
                                if(rsstok.next()){
                                    tbDokter.setValueAt(rsstok.getString("no_faktur"), tbDokter.getSelectedRow(),9);
                                    tbDokter.setValueAt(rsstok.getDouble("dasar"), tbDokter.getSelectedRow(),1);
                                    tbDokter.setValueAt(rsstok.getString("tgl_kadaluarsa"), tbDokter.getSelectedRow(),10);
                                    getData();
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            } finally{
                                if(rsstok!=null){
                                    rsstok.close();
                                }
                                if(psstok!=null){
                                    psstok.close();
                                }
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    }
                }
            }
        }
    }//GEN-LAST:event_tbDokterKeyPressed

    private void ppStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppStokActionPerformed
        for(i=0;i<tbDokter.getRowCount();i++){
            try {
                stok_asal=0;   
                if(aktifkanbatch.equals("yes")){
                    psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch=? and gudangbarang.no_faktur=?");
                    try {
                        psstok.setString(1,kddari.getText());
                        psstok.setString(2,tabMode.getValueAt(i,3).toString());
                        psstok.setString(3,tabMode.getValueAt(i,8).toString());
                        psstok.setString(4,tabMode.getValueAt(i,9).toString());
                        rsstok=psstok.executeQuery();
                        if(rsstok.next()){
                            stok_asal=rsstok.getDouble(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Note : "+e);
                    } finally{
                        if(rsstok!=null){
                            rsstok.close();
                        }
                        if(psstok!=null){
                            psstok.close();
                        }
                    }
                }else{
                    psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch='' and gudangbarang.no_faktur=''");
                    try {
                        psstok.setString(1,kddari.getText());
                        psstok.setString(2,tabMode.getValueAt(i,3).toString());
                        rsstok=psstok.executeQuery();
                        if(rsstok.next()){
                            stok_asal=rsstok.getDouble(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Note : "+e);
                    } finally{
                        if(rsstok!=null){
                            rsstok.close();
                        }
                        if(psstok!=null){
                            psstok.close();
                        }
                    }
                }
                    

                stok_tujuan=0;  
                if(aktifkanbatch.equals("yes")){
                    psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch=? and gudangbarang.no_faktur=?");
                    try {
                        psstok.setString(1,kdke.getText());
                        psstok.setString(2,tabMode.getValueAt(i,3).toString());
                        psstok.setString(3,tabMode.getValueAt(i,8).toString());
                        psstok.setString(4,tabMode.getValueAt(i,9).toString());
                        rsstok=psstok.executeQuery();
                        if(rsstok.next()){
                            stok_tujuan=rsstok.getDouble(1);
                        } 
                    } catch (Exception e) {
                        System.out.println("Note : "+e);
                    } finally{
                        if(rsstok!=null){
                            rsstok.close();
                        }
                        if(psstok!=null){
                            psstok.close();
                        }
                    }
                }else{
                    psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch='' and gudangbarang.no_faktur=''");
                    try {
                        psstok.setString(1,kdke.getText());
                        psstok.setString(2,tabMode.getValueAt(i,3).toString());
                        rsstok=psstok.executeQuery();
                        if(rsstok.next()){
                            stok_tujuan=rsstok.getDouble(1);
                        } 
                    } catch (Exception e) {
                        System.out.println("Note : "+e);
                    } finally{
                        if(rsstok!=null){
                            rsstok.close();
                        }
                        if(psstok!=null){
                            psstok.close();
                        }
                    }
                }   

                tbDokter.setValueAt(stok_asal,i,6);
                tbDokter.setValueAt(stok_tujuan,i,7);
            } catch (Exception e) {
                tbDokter.setValueAt(0,i,6);
                tbDokter.setValueAt(0,i,7);
            }
        }
    }//GEN-LAST:event_ppStokActionPerformed

    private void tbDokterPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_tbDokterPropertyChange
        if(this.isActive()==true){
            getData();
        }
    }//GEN-LAST:event_tbDokterPropertyChange

    private void tbDokterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDokterMouseClicked
        try {
            if(Valid.SetAngka(tabMode.getValueAt(tbDokter.getSelectedRow(),0).toString())>0){
                stok_asal=0;   
                if(aktifkanbatch.equals("yes")){
                    psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch=? and gudangbarang.no_faktur=?");
                    try {
                        psstok.setString(1,kddari.getText());
                        psstok.setString(2,tabMode.getValueAt(tbDokter.getSelectedRow(),3).toString());
                        psstok.setString(3,tabMode.getValueAt(tbDokter.getSelectedRow(),8).toString());
                        psstok.setString(4,tabMode.getValueAt(tbDokter.getSelectedRow(),9).toString());
                        rsstok=psstok.executeQuery();
                        if(rsstok.next()){
                            stok_asal=rsstok.getDouble(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Note : "+e);
                    } finally{
                        if(rsstok!=null){
                            rsstok.close();
                        }
                        if(psstok!=null){
                            psstok.close();
                        }
                    }
                }else{
                    psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch='' and gudangbarang.no_faktur=''");
                    try {
                        psstok.setString(1,kddari.getText());
                        psstok.setString(2,tabMode.getValueAt(tbDokter.getSelectedRow(),3).toString());
                        rsstok=psstok.executeQuery();
                        if(rsstok.next()){
                            stok_asal=rsstok.getDouble(1);
                        }
                    } catch (Exception e) {
                        System.out.println("Note : "+e);
                    } finally{
                        if(rsstok!=null){
                            rsstok.close();
                        }
                        if(psstok!=null){
                            psstok.close();
                        }
                    }
                }   

                stok_tujuan=0;  
                if(aktifkanbatch.equals("yes")){
                    psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch=? and gudangbarang.no_faktur=?");
                    try {
                        psstok.setString(1,kdke.getText());
                        psstok.setString(2,tabMode.getValueAt(tbDokter.getSelectedRow(),3).toString());
                        psstok.setString(3,tabMode.getValueAt(tbDokter.getSelectedRow(),8).toString());
                        psstok.setString(4,tabMode.getValueAt(tbDokter.getSelectedRow(),9).toString());
                        rsstok=psstok.executeQuery();
                        if(rsstok.next()){
                            stok_tujuan=rsstok.getDouble(1);
                        } 
                    } catch (Exception e) {
                        System.out.println("Note : "+e);
                    } finally{
                        if(rsstok!=null){
                            rsstok.close();
                        }
                        if(psstok!=null){
                            psstok.close();
                        }
                    }
                }else{
                    psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch='' and gudangbarang.no_faktur=''");
                    try {
                        psstok.setString(1,kdke.getText());
                        psstok.setString(2,tabMode.getValueAt(tbDokter.getSelectedRow(),3).toString());
                        rsstok=psstok.executeQuery();
                        if(rsstok.next()){
                            stok_tujuan=rsstok.getDouble(1);
                        } 
                    } catch (Exception e) {
                        System.out.println("Note : "+e);
                    } finally{
                        if(rsstok!=null){
                            rsstok.close();
                        }
                        if(psstok!=null){
                            psstok.close();
                        }
                    }
                }
                    

                tbDokter.setValueAt(stok_asal,tbDokter.getSelectedRow(),6);
                tbDokter.setValueAt(stok_tujuan,tbDokter.getSelectedRow(),7);
                if(Double.parseDouble(tbDokter.getValueAt(tbDokter.getSelectedRow(),0).toString())>stok_asal){
                    JOptionPane.showMessageDialog(null,"Eiiitsss, stok tidak mencukupi..!!");
                    tbDokter.setValueAt("",tbDokter.getSelectedRow(),0);
                    tbDokter.setValueAt(0,tbDokter.getSelectedRow(),2);
                }   
            }                        
        } catch (Exception e) {
        }
    }//GEN-LAST:event_tbDokterMouseClicked

    private void tbDokterKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDokterKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_RIGHT)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                getData();            
            }
        }
    }//GEN-LAST:event_tbDokterKeyReleased

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            IPSRSMutasiBarang dialog = new IPSRSMutasiBarang(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari;
    private widget.Button BtnCari1;
    private widget.Button BtnKeluar;
    private widget.Button BtnSimpan;
    private widget.TextBox Kd2;
    private widget.TextBox Keterangan;
    private javax.swing.JPopupMenu Popup;
    private widget.TextBox TCari;
    private widget.Tanggal Tanggal;
    private widget.Button btnDari;
    private widget.Button btnKe;
    private widget.InternalFrame internalFrame1;
    private widget.TextBox kddari;
    private widget.TextBox kdke;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label32;
    private widget.Label label39;
    private widget.TextBox nmdari;
    private widget.TextBox nmke;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private javax.swing.JMenuItem ppBersihkan;
    private javax.swing.JMenuItem ppStok;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

  // ====== KONSTAN KOLOM (hindari salah indeks) ======
private static final int COL_JUMLAH     = 0;
private static final int COL_HARGA      = 1;
private static final int COL_TOTAL      = 2;
private static final int COL_KODE       = 3;
private static final int COL_NAMA       = 4;
private static final int COL_SATUAN     = 5;
private static final int COL_STOK_ASAL  = 6;
private static final int COL_STOK_TUJU  = 7;
private static final int COL_BATCH_ID   = 8;
private static final int COL_NO_FAKTUR  = 9;
private static final int COL_TGL_MASUK  = 10;

// ====== UTIL KUNCI BARIS (kode|batch|faktur) ======
private String keyOf(Object kode, Object batch, Object faktur) {
    return (kode==null?"":kode.toString()) + "|" + (batch==null?"":batch.toString()) + "|" + (faktur==null?"":faktur.toString());
}

// ====== MAP STOK TERKINI per (kode,batch,faktur) DI GUDANG ASAL ======
private Map<String, Double> loadStokMap(String kdBangsalAsal, String filter) {
    Map<String, Double> map = new HashMap<>();
    String sql =
        "SELECT g.kode_brng, g.batch_id, g.no_faktur, g.stok " +
        "FROM gudangipsrs g " +
        "JOIN databarang db ON db.kode_brng = g.kode_brng " +
        "WHERE g.kd_bangsal=? AND g.stok>0 " +
        (filter==null || filter.trim().isEmpty() ? "" : "AND (db.kode_brng LIKE ? OR db.nama_brng LIKE ?) ");

    try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
        int p = 1;
        ps.setString(p++, kdBangsalAsal);
        if (filter != null && !filter.trim().isEmpty()) {
            String like = "%"+filter.trim()+"%";
            ps.setString(p++, like);
            ps.setString(p++, like);
        }
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String k = keyOf(rs.getString("kode_brng"), rs.getString("batch_id"), rs.getString("no_faktur"));
                map.put(k, rs.getDouble("stok"));
            }
        }
    } catch (Exception ex) {
        System.out.println("loadStokMap err: " + ex);
    }
    return map;
}

// ====== CEK SUDAH ADA DI TABEL (untuk skip duplikasi) ======
private boolean alreadyListedInTable(String kode, String batch, String faktur) {
    for (int r = 0; r < tabMode.getRowCount(); r++) {
        String k = keyOf(tabMode.getValueAt(r, COL_KODE), tabMode.getValueAt(r, COL_BATCH_ID), tabMode.getValueAt(r, COL_NO_FAKTUR));
        if (k.equals(keyOf(kode, batch, faktur))) return true;
    }
    return false;
}

// ====== TAMPIL: re-add input user + append kandidat FIFO dari gudang asal ======
private void tampil() {
     String kdAsal = kddari.getText();     // kd_bangsal asal
    String filter = TCari.getText();      // kata kunci opsional

    // 1) Ambil stok terkini per (kode,batch,faktur) dari gudang asal (untuk isi stok_asal saat re-add)
    Map<String, Double> stokMap = loadStokMap(kdAsal, filter);

    // 2) Ambil baris user (jumlah>0) agar tidak hilang saat refresh
    int rowCount = tbDokter.getRowCount();
    List<Object[]> selectedRows = new ArrayList<>();
    for (int r = 0; r < rowCount; r++) {
        double jumlah = Valid.SetAngka(String.valueOf(tbDokter.getValueAt(r, COL_JUMLAH)));
        if (jumlah > 0) {
            String kode   = String.valueOf(tbDokter.getValueAt(r, COL_KODE));
            String batch  = String.valueOf(tbDokter.getValueAt(r, COL_BATCH_ID));
            String faktur = String.valueOf(tbDokter.getValueAt(r, COL_NO_FAKTUR));
            String key    = keyOf(kode, batch, faktur);

            double stokAsal = stokMap.containsKey(key)
                    ? stokMap.get(key)
                    : Valid.SetAngka(String.valueOf(tbDokter.getValueAt(r, COL_STOK_ASAL)));

            Object[] newRow = new Object[] {
                tbDokter.getValueAt(r, COL_JUMLAH),
                tbDokter.getValueAt(r, COL_HARGA),
                tbDokter.getValueAt(r, COL_TOTAL),
                tbDokter.getValueAt(r, COL_KODE),
                tbDokter.getValueAt(r, COL_NAMA),
                tbDokter.getValueAt(r, COL_SATUAN),
                stokAsal, // stok_asal diperbarui
                tbDokter.getValueAt(r, COL_STOK_TUJU),
                tbDokter.getValueAt(r, COL_BATCH_ID),
                tbDokter.getValueAt(r, COL_NO_FAKTUR),
                tbDokter.getValueAt(r, COL_TGL_MASUK)
            };
            selectedRows.add(newRow);
        }
    }

    // 3) Kosongkan tabel dan re-add baris user
    Valid.tabelKosong(tabMode);
    for (Object[] row : selectedRows) tabMode.addRow(row);

    // 4) Ambil kandidat dari DB (FIFO by stok_batch.tanggal)
    //    FIX: join master barang pakai ipsrsbarang, bukan databarang
    //    NOTE: stok_batch dibuat LEFT JOIN agar barang tetap muncul meski belum ada record stok_batch
    String sql =
        "SELECT g.kode_brng, " +
        "       ib.nama_brng, ib.kode_sat, " +
        "       g.stok AS stok_asal, g.batch_id, g.no_faktur, " +
        "       IFNULL(sb.harga, 0) AS dasar, " +
        "       DATE_FORMAT(IFNULL(sb.tanggal,'0000-00-00'),'%Y-%m-%d') AS tgl_masuk " +
        "FROM gudangipsrs g " +
        "JOIN ipsrsbarang ib ON ib.kode_brng = g.kode_brng " +
        "LEFT JOIN stok_batch sb " +
        "       ON sb.kode_brng = g.kode_brng " +
        "      AND sb.batch_id  = g.batch_id " +
        "      AND sb.no_faktur = g.no_faktur " +
        "WHERE g.kd_bangsal = ? AND g.stok > 0 " +
        (filter == null || filter.trim().isEmpty()
            ? ""
            : "AND (g.kode_brng LIKE ? OR ib.nama_brng LIKE ?) ") +
        // FIFO: yang tidak punya tanggal batch didorong ke belakang
        "ORDER BY IFNULL(sb.tanggal,'9999-12-31') ASC, g.batch_id ASC, g.no_faktur ASC";

    try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
        int p = 1;
        ps.setString(p++, kdAsal);

        if (filter != null && !filter.trim().isEmpty()) {
            String like = "%" + filter.trim() + "%";
            ps.setString(p++, like);
            ps.setString(p++, like);
        }

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String kode   = rs.getString("kode_brng");
                String nama   = rs.getString("nama_brng");
                String sat    = rs.getString("kode_sat");
                String batch  = rs.getString("batch_id");
                String faktur = rs.getString("no_faktur");
                double harga  = rs.getDouble("dasar");
                double stok   = rs.getDouble("stok_asal");
                String tgl    = rs.getString("tgl_masuk");

                // Skip jika kombinasi sudah ada di tabel (menghindari duplikasi re-add vs kandidat)
                if (alreadyListedInTable(kode, batch, faktur)) continue;

                tabMode.addRow(new Object[] {
                    "",      // jumlah (user isi)
                    harga,   // harga
                    0.0,     // total
                    kode,    // kode
                    nama,    // nama
                    sat,     // satuan
                    stok,    // stok asal
                    0.0,     // stok tujuan (0)
                    batch,   // batch_id
                    faktur,  // no_faktur
                    tgl      // tgl_masuk (FIFO)
                });
            }
        }
    } catch (Exception ex) {
        System.out.println("Notifikasi tampil IPSRS: " + ex);
    }
}

// ====== LISTENER VALIDASI JUMLAH & HITUNG TOTAL ======
private void setupMutasiTableBehavior() {
    tabMode.addTableModelListener(e -> {
        if (e.getType() != javax.swing.event.TableModelEvent.UPDATE) return;
        int col = e.getColumn();
        int row = e.getFirstRow();
        if (row < 0) return;

        // Hanya aksi saat kolom JUMLAH diubah
        if (col == COL_JUMLAH) {
            try {
                double qty    = Valid.SetAngka(String.valueOf(tabMode.getValueAt(row, COL_JUMLAH)));
                double harga  = Valid.SetAngka(String.valueOf(tabMode.getValueAt(row, COL_HARGA)));
                double stokAs = Valid.SetAngka(String.valueOf(tabMode.getValueAt(row, COL_STOK_ASAL)));

                if (qty < 0) qty = 0; // guard negatif
                // Validasi per baris: qty <= stok batch ini
                if (qty > stokAs + 1e-9) {
                    // reset input yang melampaui stok
                    tabMode.setValueAt("", row, COL_JUMLAH);
                    tabMode.setValueAt(0.0, row, COL_TOTAL);
                    JOptionPane.showMessageDialog(null, "Stok tidak mencukupi untuk batch ini.");
                    return;
                }

                // (Tambahan robust) Validasi total permintaan untuk batch yg sama di seluruh tabel
                String kode   = String.valueOf(tabMode.getValueAt(row, COL_KODE));
                String batch  = String.valueOf(tabMode.getValueAt(row, COL_BATCH_ID));
                String faktur = String.valueOf(tabMode.getValueAt(row, COL_NO_FAKTUR));
                double demand = 0.0;
                for (int r = 0; r < tabMode.getRowCount(); r++) {
                    String kodeR   = String.valueOf(tabMode.getValueAt(r, COL_KODE));
                    String batchR  = String.valueOf(tabMode.getValueAt(r, COL_BATCH_ID));
                    String fakturR = String.valueOf(tabMode.getValueAt(r, COL_NO_FAKTUR));
                    if (kode.equals(kodeR) && batch.equals(batchR) && faktur.equals(fakturR)) {
                        demand += Valid.SetAngka(String.valueOf(tabMode.getValueAt(r, COL_JUMLAH)));
                    }
                }
               if (qty > stokAs + 1e-9) {
    tabMode.setValueAt("", row, COL_JUMLAH);
    tabMode.setValueAt(0.0, row, COL_TOTAL);
    JOptionPane.showMessageDialog(null, "Stok batch tidak mencukupi (" + stokAs + ").");
    return;
}

                // Hitung total baris
                tabMode.setValueAt(qty * harga, row, COL_TOTAL);

            } catch (Exception ex) {
                System.out.println("Listener qty err: " + ex);
            }
        }
    });
}

// ====== PANGGIL SEKALI SETUP LISTENER (mis. di constructor/form load) ======
// setupMutasiTableBehavior();

    
//    public void tampil(String nopermintaan) {
//        Valid.tabelKosong(tabMode);
//        try{
//            kdke.setText(Sequel.cariIsi("select permintaan_medis.kd_bangsal from permintaan_medis where permintaan_medis.no_permintaan=?", nopermintaan));
//            nmke.setText(Sequel.cariIsi("select bangsal.nm_bangsal from bangsal where bangsal.kd_bangsal=?",kdke.getText()));
//            kddari.setText(Sequel.cariIsi("select permintaan_medis.kd_bangsaltujuan from permintaan_medis where permintaan_medis.no_permintaan=?", nopermintaan));
//            nmdari.setText(Sequel.cariIsi("select bangsal.nm_bangsal from bangsal where bangsal.kd_bangsal=?",kddari.getText()));
//            Keterangan.setText("Permintaan No. "+nopermintaan);
//            nomorpermintaan=nopermintaan;
//            ps=koneksi.prepareStatement(
//                "select databarang.kode_brng, databarang.nama_brng,detail_permintaan_medis.kode_sat,detail_permintaan_medis.jumlah,"+
//                "databarang."+hppfarmasi+" as dasar,(detail_permintaan_medis.jumlah*databarang."+hppfarmasi+") as total,ifnull(databarang.expire,'0000-00-00') as expire "+
//                "from databarang inner join detail_permintaan_medis "+
//                "on detail_permintaan_medis.kode_brng=databarang.kode_brng "+
//                "where detail_permintaan_medis.no_permintaan=? order by databarang.nama_brng");
//            try {
//                ps.setString(1,nopermintaan);
//                rs=ps.executeQuery();
//                while(rs.next()){            
//                    if(aktifkanbatch.equals("yes")){
//                        psstok=koneksi.prepareStatement(
//                                "select ifnull(gudangbarang.stok,'0'),data_batch."+hppfarmasi+" as dasar,gudangbarang.no_batch,gudangbarang.no_faktur,ifnull(data_batch.tgl_kadaluarsa,'0000-00-00') as tgl_kadaluarsa "+
//                                "from gudangbarang inner join data_batch on gudangbarang.kode_brng=data_batch.kode_brng "+
//                                "where gudangbarang.stok>0 and gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and "+
//                                "gudangbarang.no_batch<>'' and gudangbarang.no_faktur<>''"+
//                                "order by data_batch.tgl_kadaluarsa desc limit 1");
//                        try {
//                            psstok.setString(1,kddari.getText());
//                            psstok.setString(2,rs.getString("kode_brng"));
//                            rsstok=psstok.executeQuery();
//                            if(rsstok.next()){
//                                tabMode.addRow(new Object[]{
//                                    rs.getString("jumlah"),rsstok.getDouble("dasar"),rs.getDouble("total"),rs.getString("kode_brng"),rs.getString("nama_brng"),
//                                    rs.getString("kode_sat"),rsstok.getDouble(1),0,rsstok.getString("no_batch"),rsstok.getString("no_faktur"),rsstok.getString("tgl_kadaluarsa")
//                                });
//                            }else{
//                                JOptionPane.showMessageDialog(null,"No.Batch & No.Faktur untuk Obat/BHP "+rs.getString("kode_brng")+" "+rs.getString("nama_brng")+" tidak ditemukan.. !!");
//                            } 
//                        } catch (Exception e) {
//                            System.out.println("Note : "+e);
//                        } finally{
//                            if(rsstok!=null){
//                                rsstok.close();
//                            }
//                            if(psstok!=null){
//                                psstok.close();
//                            }
//                        }
//                    }else{
//                        psstok=koneksi.prepareStatement(
//                                "select ifnull(gudangbarang.stok,'0') from gudangbarang "+
//                                "where gudangbarang.stok>0 and gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and "+
//                                "gudangbarang.no_batch='' and gudangbarang.no_faktur=''");
//                        try {
//                            psstok.setString(1,kddari.getText());
//                            psstok.setString(2,rs.getString("kode_brng"));
//                            rsstok=psstok.executeQuery();
//                            if(rsstok.next()){
//                                tabMode.addRow(new Object[]{rs.getString("jumlah"),rs.getDouble("dasar"),rs.getDouble("total"),rs.getString("kode_brng"),rs.getString("nama_brng"),rs.getString("kode_sat"),rsstok.getDouble(1),0,"","",rs.getString("expire")});
//                            }else{
//                                tabMode.addRow(new Object[]{"",rs.getDouble("dasar"),rs.getDouble("total"),rs.getString("kode_brng"),rs.getString("nama_brng"),rs.getString("kode_sat"),0,0,"","",rs.getString("expire")});
//                            } 
//                        } catch (Exception e) {
//                            System.out.println("Note : "+e);
//                        } finally{
//                            if(rsstok!=null){
//                                rsstok.close();
//                            }
//                            if(psstok!=null){
//                                psstok.close();
//                            }
//                        }
//                    }
//                } 
//            } catch (Exception e) {
//                System.out.println("Note : "+e);
//            } finally{
//                if(rs!=null){
//                    rs.close();
//                }
//                if(ps!=null){
//                    ps.close();
//                }
//            } 
//            isCekStok2();
//        }catch(Exception e){
//            System.out.println("Notifikasi : "+e);
//        }
//    }

    public void isCek(){
         BtnSimpan.setEnabled(akses.getipsrsmutasi());
        btnDari.setEnabled(true);
    }

  private void getData() {
    int row = tbDokter.getSelectedRow();
    if (row < 0) return;

    Object valJumlah = tabMode.getValueAt(row, 0);
    if (valJumlah == null) return;
    String sJumlah = valJumlah.toString().trim();
    if (sJumlah.length() == 0) return;

    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        // --- Ambil nilai input dengan parser aman ---
        double jumlah = Valid.SetAngka(sJumlah);
        double harga  = Valid.SetAngka(String.valueOf(tabMode.getValueAt(row, 1)));
        String kode   = String.valueOf(tabMode.getValueAt(row, 3));
        String batch  = String.valueOf(tabMode.getValueAt(row, 8)); // batch_id
        String faktur = String.valueOf(tabMode.getValueAt(row, 9));

        // Hitung total baris
        tabMode.setValueAt(jumlah * harga, row, 2);

        // --- Ambil stok asal dari gudangipsrs (per batch) ---
        double stok_asal = 0.0;
        String sqlAsal =
            "SELECT IFNULL(stok,0) AS stok " +
            "FROM gudangipsrs " +
            "WHERE kd_bangsal = ? AND kode_brng = ? AND batch_id = ? AND no_faktur = ?";

        ps = koneksi.prepareStatement(sqlAsal);
        ps.setString(1, kddari.getText());
        ps.setString(2, kode);
        ps.setString(3, batch);
        ps.setString(4, faktur);
        rs = ps.executeQuery();
        if (rs.next()) stok_asal = rs.getDouble("stok");
        try { if (rs != null) rs.close(); } catch (Exception ig) {}
        try { if (ps != null) ps.close(); } catch (Exception ig) {}

        // --- Ambil stok tujuan dari gudangipsrs (per batch) ---
        double stok_tujuan = 0.0;
        String sqlTujuan =
            "SELECT IFNULL(stok,0) AS stok " +
            "FROM gudangipsrs " +
            "WHERE kd_bangsal = ? AND kode_brng = ? AND batch_id = ? AND no_faktur = ?";

        ps = koneksi.prepareStatement(sqlTujuan);
        ps.setString(1, kdke.getText());
        ps.setString(2, kode);
        ps.setString(3, batch);
        ps.setString(4, faktur);
        rs = ps.executeQuery();
        if (rs.next()) stok_tujuan = rs.getDouble("stok");
        // tutup
        try { if (rs != null) rs.close(); } catch (Exception ig) {}
        try { if (ps != null) ps.close(); } catch (Exception ig) {}

        // --- Tulis ke tabel UI ---
        tabMode.setValueAt(stok_asal,  row, 6);
        tabMode.setValueAt(stok_tujuan, row, 7);

        // --- Validasi stok (per baris / per batch) ---
        if (jumlah > stok_asal + 1e-9) {
            JOptionPane.showMessageDialog(null, "Stok batch tidak mencukupi. Stok: " + stok_asal);
            tabMode.setValueAt("", row, 0);        // reset jumlah
            tabMode.setValueAt(0.0, row, 2);       // reset total
            return;
        }

    } catch (Exception e) {
        // fallback aman kalau ada error parsing / SQL
        tabMode.setValueAt("",  tbDokter.getSelectedRow(), 0);
        tabMode.setValueAt(0.0, tbDokter.getSelectedRow(), 2);
        tabMode.setValueAt(0.0, tbDokter.getSelectedRow(), 6);
        tabMode.setValueAt(0.0, tbDokter.getSelectedRow(), 7);
        System.out.println("getData() IPSRS err: " + e);
    } finally {
        try { if (rs != null) rs.close(); } catch (Exception ig) {}
        try { if (ps != null) ps.close(); } catch (Exception ig) {}
    }
}


   public void isCekStok() {
    PreparedStatement psAsal = null;
    PreparedStatement psTuju = null;
    ResultSet rs = null;

    final int COL_JUMLAH    = 0;
    final int COL_KODE      = 3;
    final int COL_STOK_ASAL = 6;
    final int COL_STOK_TUJU = 7;
    final int COL_BATCH_ID  = 8;
    final int COL_NO_FAKTUR = 9;

    try {
        // Siapkan statement sekali saja (hemat overhead)
        String sqlAsal =
            "SELECT IFNULL(stok,0) AS stok " +
            "FROM gudangipsrs " +
            "WHERE kd_bangsal=? AND kode_brng=? AND batch_id=? AND no_faktur=?";
        String sqlTuju =
            "SELECT IFNULL(stok,0) AS stok " +
            "FROM gudangipsrs " +
            "WHERE kd_bangsal=? AND kode_brng=? AND batch_id=? AND no_faktur=?";

        psAsal = koneksi.prepareStatement(sqlAsal);
        psTuju = koneksi.prepareStatement(sqlTuju);

        int rows = tbDokter.getRowCount();
        for (int i = 0; i < rows; i++) {
            // cek jumlah
            Object oJumlah = tabMode.getValueAt(i, COL_JUMLAH);
            if (oJumlah == null) continue;
            String sJumlah = oJumlah.toString().trim();
            if (sJumlah.length() == 0) continue;

            double qty = Valid.SetAngka(sJumlah);
            if (qty <= 0) continue;

            // ambil identitas baris
            String kode   = String.valueOf(tabMode.getValueAt(i, COL_KODE));
            String batch  = String.valueOf(tabMode.getValueAt(i, COL_BATCH_ID));  // batch_id
            String faktur = String.valueOf(tabMode.getValueAt(i, COL_NO_FAKTUR));

            // --- stok asal (per lokasi, per batch) ---
            double stok_asal = 0.0;
            try {
                psAsal.setString(1, kddari.getText());
                psAsal.setString(2, kode);
                psAsal.setString(3, batch);
                psAsal.setString(4, faktur);
                rs = psAsal.executeQuery();
                if (rs.next()) stok_asal = rs.getDouble("stok");
            } finally {
                try { if (rs != null) rs.close(); } catch (Exception ig) {}
                rs = null;
            }

            // --- stok tujuan (per lokasi, per batch) ---
            double stok_tujuan = 0.0;
            try {
                psTuju.setString(1, kdke.getText());
                psTuju.setString(2, kode);
                psTuju.setString(3, batch);
                psTuju.setString(4, faktur);
                rs = psTuju.executeQuery();
                if (rs.next()) stok_tujuan = rs.getDouble("stok");
            } finally {
                try { if (rs != null) rs.close(); } catch (Exception ig) {}
                rs = null;
            }

            // tulis ke tabel
            tabMode.setValueAt(new Double(stok_asal),  i, COL_STOK_ASAL);
            tabMode.setValueAt(new Double(stok_tujuan), i, COL_STOK_TUJU);

            // validasi per baris/batch
            if (qty > stok_asal + 1e-9) {
                JOptionPane.showMessageDialog(null,
                    "Stok batch tidak mencukupi. Stok: " + stok_asal);
                tabMode.setValueAt("", i, COL_JUMLAH); // reset jumlah
            }
        }

    } catch (Exception ex) {
        // fallback: jangan biarkan crash, nol-kan kolom stok
        int rows = tbDokter.getRowCount();
        for (int i = 0; i < rows; i++) {
            try { tabMode.setValueAt(new Double(0.0), i, COL_STOK_ASAL); } catch (Exception ignore) {}
            try { tabMode.setValueAt(new Double(0.0), i, COL_STOK_TUJU); } catch (Exception ignore) {}
        }
        System.out.println("isCekStok() IPSRS err: " + ex);

    } finally {
        try { if (rs != null) rs.close(); } catch (Exception ig) {}
        try { if (psAsal != null) psAsal.close(); } catch (Exception ig) {}
        try { if (psTuju != null) psTuju.close(); } catch (Exception ig) {}
    }
}

    
//    public void isCekStok2(){
//        for(i=0;i<tbDokter.getRowCount();i++){
//            if(Valid.SetAngka(tabMode.getValueAt(i,0).toString())>0){
//                try {
//                    stok_asal=0;   
//                    if(aktifkanbatch.equals("yes")){
//                        psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch=? and gudangbarang.no_faktur=?");
//                    }else{
//                        psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch='' and gudangbarang.no_faktur=''");
//                    }
//                        
//                    try {
//                        if(aktifkanbatch.equals("yes")){
//                            psstok.setString(1,kddari.getText());
//                            psstok.setString(2,tabMode.getValueAt(i,3).toString());
//                            psstok.setString(3,tabMode.getValueAt(i,8).toString());
//                            psstok.setString(4,tabMode.getValueAt(i,9).toString());
//                        }else{
//                            psstok.setString(1,kddari.getText());
//                            psstok.setString(2,tabMode.getValueAt(i,3).toString());
//                        }
//                            
//                        rsstok=psstok.executeQuery();
//                        if(rsstok.next()){
//                            stok_asal=rsstok.getDouble(1);
//                        }
//                    } catch (Exception e) {
//                        System.out.println("Note : "+e);
//                    } finally{
//                        if(rsstok!=null){
//                            rsstok.close();
//                        }
//                        if(psstok!=null){
//                            psstok.close();
//                        }
//                    }
//
//                    stok_tujuan=0;  
//                    if(aktifkanbatch.equals("yes")){
//                        psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch=? and gudangbarang.no_faktur=?");
//                    }else{
//                        psstok=koneksi.prepareStatement("select ifnull(gudangbarang.stok,'0') from gudangbarang where gudangbarang.kd_bangsal=? and gudangbarang.kode_brng=? and gudangbarang.no_batch='' and gudangbarang.no_faktur=''");
//                    }
//                    try {
//                        if(aktifkanbatch.equals("yes")){
//                            psstok.setString(1,kdke.getText());
//                            psstok.setString(2,tabMode.getValueAt(i,3).toString());
//                            psstok.setString(3,tabMode.getValueAt(i,8).toString());
//                            psstok.setString(4,tabMode.getValueAt(i,9).toString());
//                        }else{
//                            psstok.setString(1,kdke.getText());
//                            psstok.setString(2,tabMode.getValueAt(i,3).toString());
//                        }
//                            
//                        rsstok=psstok.executeQuery();
//                        if(rsstok.next()){
//                            stok_tujuan=rsstok.getDouble(1);
//                        } 
//                    } catch (Exception e) {
//                        System.out.println("Note : "+e);
//                    } finally{
//                        if(rsstok!=null){
//                            rsstok.close();
//                        }
//                        if(psstok!=null){
//                            psstok.close();
//                        }
//                    }
//
//                    tbDokter.setValueAt(stok_asal,i,6);
//                    tbDokter.setValueAt(stok_tujuan,i,7);
//                    if(Double.parseDouble(tbDokter.getValueAt(i,0).toString())>stok_asal){
//                        JOptionPane.showMessageDialog(null,"Eiiitsss, stok tidak mencukupi..!!");
//                        tbDokter.setValueAt("",i,0);
//                    }else{
//                        tbDokter.setValueAt((Double.parseDouble(tabMode.getValueAt(i,0).toString())*Double.parseDouble(tabMode.getValueAt(i,1).toString())),i,2);
//                    }
//                } catch (Exception e) {
//                    tbDokter.setValueAt(0,i,6);
//                    tbDokter.setValueAt(0,i,7);
//                }
//            }
//        }
//    }

   
}
