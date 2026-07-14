package ipsrs;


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
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import keuangan.Jurnal;
import simrskhanza.DlgCariBangsal;

public class IPSRSPengeluaran extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Jurnal jur=new Jurnal();
    private Connection koneksi=koneksiDB.condb();
    private riwayatnonmedis Trackbarang=new riwayatnonmedis();
    private PreparedStatement ps;
    private ResultSet rs;
    private IPSRSCariPengeluaran form=new IPSRSCariPengeluaran(null,false);
     private DlgCariBangsal bangsal=new DlgCariBangsal(null,false);
   
    private int jml=0,i=0,row=0,index=0,pilihan=0;
    private double ttl,keluar;
    private String[] kodebarang,namabarang,satuan,jumlah,stok;
    private double[] harga,total;
    private WarnaTable2 warna=new WarnaTable2();
    public boolean tampilkanpermintaan=true;
    private boolean sukses=true;
  

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public IPSRSPengeluaran(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        Object[] judul={"Jml","Kode Barang","Nama Barang","Satuan","Stok","Harga","Total"};
        tabMode=new DefaultTableModel(null,judul){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==5)) {
                    a=true;
                }
                return a;
            }
              
            Class[] types = new Class[] {
                java.lang.String.class,java.lang.String.class,java.lang.String.class,java.lang.String.class,
                java.lang.String.class,java.lang.Double.class,java.lang.Double.class
            };
            @Override
            public Class getColumnClass(int columnIndex) {
               return types [columnIndex];
            }
        };
        tbDokter.setModel(tabMode);

        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 7; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(42);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(370);
            }else if(i==3){
                column.setPreferredWidth(100);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(100);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        warna.kolom=0;
        tbDokter.setDefaultRenderer(Object.class,warna);

        NoKeluar.setDocument(new batasInput((byte)15).getKata(NoKeluar));
        Keterangan.setDocument(new batasInput((byte)100).getKata(Keterangan));
        kdptg.setDocument(new batasInput((byte)25).getKata(kdptg));        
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
        
        form.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                autoNomor();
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
        
        form.petugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(akses.getform().equals("DlgPengeluaranIPSRS")){
                    if(form.petugas.getTable().getSelectedRow()!= -1){                   
                        kdptg.setText(form.petugas.getTable().getValueAt(form.petugas.getTable().getSelectedRow(),0).toString());
                        nmptg.setText(form.petugas.getTable().getValueAt(form.petugas.getTable().getSelectedRow(),1).toString());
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
        internalFrame1 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        panelisi1 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari1 = new widget.Button();
        BtnTambah = new widget.Button();
        label12 = new widget.Label();
        LTotal = new widget.Label();
        BtnCari = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi3 = new widget.panelisi();
        label15 = new widget.Label();
        NoKeluar = new widget.TextBox();
        label11 = new widget.Label();
        TglKeluar = new widget.Tanggal();
        label13 = new widget.Label();
        kdptg = new widget.TextBox();
        nmptg = new widget.TextBox();
        btnPetugas = new widget.Button();
        label16 = new widget.Label();
        Keterangan = new widget.TextBox();
        label17 = new widget.Label();
        kddari = new widget.TextBox();
        nmdari = new widget.TextBox();
        btnDari = new widget.Button();
        btnKe = new widget.Button();
        nmke = new widget.TextBox();
        kdke = new widget.TextBox();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Transaksi Stok Keluar Barang Non Medis dan Penunjang ( Lab & RO ) ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        tbDokter.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                tbDokterPropertyChange(evt);
            }
        });
        tbDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbDokterKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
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
        label10.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(160, 23));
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

        BtnTambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        BtnTambah.setMnemonic('3');
        BtnTambah.setToolTipText("Alt+3");
        BtnTambah.setName("BtnTambah"); // NOI18N
        BtnTambah.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahActionPerformed(evt);
            }
        });
        panelisi1.add(BtnTambah);

        label12.setText("Total :");
        label12.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(45, 23));
        panelisi1.add(label12);

        LTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LTotal.setText("0");
        LTotal.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        LTotal.setName("LTotal"); // NOI18N
        LTotal.setPreferredSize(new java.awt.Dimension(115, 23));
        panelisi1.add(LTotal);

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
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 130));
        panelisi3.setLayout(null);

        label15.setText("No.Keluar :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi3.add(label15);
        label15.setBounds(0, 10, 75, 23);

        NoKeluar.setName("NoKeluar"); // NOI18N
        NoKeluar.setPreferredSize(new java.awt.Dimension(207, 23));
        NoKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoKeluarKeyPressed(evt);
            }
        });
        panelisi3.add(NoKeluar);
        NoKeluar.setBounds(79, 10, 110, 23);

        label11.setText("Tgl.Keluar :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label11);
        label11.setBounds(0, 40, 75, 23);

        TglKeluar.setDisplayFormat("dd-MM-yyyy");
        TglKeluar.setName("TglKeluar"); // NOI18N
        TglKeluar.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                TglKeluarItemStateChanged(evt);
            }
        });
        TglKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglKeluarKeyPressed(evt);
            }
        });
        panelisi3.add(TglKeluar);
        TglKeluar.setBounds(79, 40, 110, 23);

        label13.setText("Petugas :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label13);
        label13.setBounds(220, 40, 100, 23);

        kdptg.setName("kdptg"); // NOI18N
        kdptg.setPreferredSize(new java.awt.Dimension(80, 23));
        kdptg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdptgKeyPressed(evt);
            }
        });
        panelisi3.add(kdptg);
        kdptg.setBounds(324, 40, 105, 23);

        nmptg.setEditable(false);
        nmptg.setName("nmptg"); // NOI18N
        nmptg.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(nmptg);
        nmptg.setBounds(431, 40, 300, 23);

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
        btnPetugas.setBounds(734, 40, 28, 23);

        label16.setText("Keterangan :");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi3.add(label16);
        label16.setBounds(220, 10, 100, 23);

        Keterangan.setName("Keterangan"); // NOI18N
        Keterangan.setPreferredSize(new java.awt.Dimension(207, 23));
        Keterangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeteranganKeyPressed(evt);
            }
        });
        panelisi3.add(Keterangan);
        Keterangan.setBounds(324, 10, 438, 23);

        label17.setText("Dari :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi3.add(label17);
        label17.setBounds(280, 70, 45, 23);

        kddari.setEditable(false);
        kddari.setName("kddari"); // NOI18N
        kddari.setPreferredSize(new java.awt.Dimension(80, 23));
        kddari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kddariKeyPressed(evt);
            }
        });
        panelisi3.add(kddari);
        kddari.setBounds(330, 70, 90, 23);

        nmdari.setEditable(false);
        nmdari.setName("nmdari"); // NOI18N
        nmdari.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(nmdari);
        nmdari.setBounds(420, 70, 257, 23);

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
        btnDari.setBounds(680, 70, 28, 23);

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
        btnKe.setBounds(680, 100, 28, 23);

        nmke.setEditable(false);
        nmke.setName("nmke"); // NOI18N
        nmke.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(nmke);
        nmke.setBounds(420, 100, 257, 23);

        kdke.setEditable(false);
        kdke.setName("kdke"); // NOI18N
        kdke.setPreferredSize(new java.awt.Dimension(80, 23));
        kdke.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdkeKeyPressed(evt);
            }
        });
        panelisi3.add(kdke);
        kdke.setBounds(330, 100, 90, 23);

        label18.setText("Ke :");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi3.add(label18);
        label18.setBounds(280, 100, 45, 23);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        form.emptTeks();    
        form.isCek();
        form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        form.setLocationRelativeTo(internalFrame1);
        form.setAlwaysOnTop(false);
        form.setVisible(true);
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
private static final class FifoPick {
    String batchId;
    String noFaktur;
    double qty;    // jumlah diambil dari batch ini
    double harga;  // HPP batch
}

private java.util.List<FifoPick> getFifoPicks(String kdGudangAsal, String kodeBrg, double qtyNeed) throws SQLException {
    java.util.List<FifoPick> out = new java.util.ArrayList<>();
    final String SQL =
        "SELECT g.batch_id, g.no_faktur, g.stok, COALESCE(sb.harga,0) AS harga, " +
        "       COALESCE(sb.tanggal,'1970-01-01') AS tgl_datang " +
        "FROM gudangipsrs g " +
        "LEFT JOIN stok_batch sb ON sb.kode_brng=g.kode_brng AND sb.batch_id=g.batch_id AND sb.no_faktur=g.no_faktur " +
        "WHERE g.kd_bangsal=? AND g.kode_brng=? AND g.stok>0 " +
        "ORDER BY tgl_datang ASC, g.no_faktur ASC";

    try (PreparedStatement ps = koneksi.prepareStatement(SQL)) {
        ps.setString(1, kdGudangAsal);
        ps.setString(2, kodeBrg);
        try (ResultSet rs = ps.executeQuery()) {
            double remain = qtyNeed;
            while (rs.next() && remain > 0) {
                double stok  = rs.getDouble("stok");
                double ambil = Math.min(stok, remain);
                FifoPick p = new FifoPick();
                p.batchId  = rs.getString("batch_id");
                p.noFaktur = rs.getString("no_faktur");
                p.qty      = ambil;
                p.harga    = rs.getDouble("harga");
                out.add(p);
                remain -= ambil;
            }
        }
    }
    return out;
}
// ===== IPSRS LEDGER WRITER FINAL (posisi ENUM, status ENUM) =====
private void logIpsrsLedger(
        String kodeBrg,
        double masuk,          // qty masuk (0 jika keluar)
        double keluar,         // qty keluar (0 jika masuk)
        String tglSql,         // yyyy-MM-dd
        String jamHhmmss,      // HH:mm:ss
        String petugas,        // nip / user
        boolean isHapus        // true = transaksi hapus/void, false = simpan normal
) throws SQLException {

    // 1️⃣ hitung stok_akhir dari gudangipsrs (setelah perubahan stok)
    double stokAkhir = 0.0;
    try (PreparedStatement ps = koneksi.prepareStatement(
            "SELECT COALESCE(SUM(stok),0) FROM gudangipsrs WHERE kode_brng=?")) {
        ps.setString(1, kodeBrg);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) stokAkhir = rs.getDouble(1);
        }
    }

    // 2️⃣ stok_awal = stok_akhir + keluar - masuk
    double stokAwal = stokAkhir + keluar - masuk;

    // 3️⃣ posisi tetap ENUM 'Stok Keluar'
    // 4️⃣ status ENUM: 'Simpan' saat transaksi normal, 'Hapus' saat rollback
    final String SQL_INS =
        "INSERT INTO ipsrs_riwayat_barang " +
        "(kode_brng, stok_awal, masuk, keluar, stok_akhir, posisi, tanggal, jam, petugas, status) " +
        "VALUES (?,?,?,?,?,?,?,?,?,?)";

    try (PreparedStatement psIns = koneksi.prepareStatement(SQL_INS)) {
        psIns.setString(1,  kodeBrg);
        psIns.setDouble(2,  stokAwal);
        psIns.setDouble(3,  masuk);
        psIns.setDouble(4,  keluar);
        psIns.setDouble(5,  stokAkhir);
        psIns.setString(6,  "Stok Keluar");          // ENUM posisi
        psIns.setString(7,  tglSql);
        psIns.setString(8,  jamHhmmss);
        psIns.setString(9,  petugas);
        psIns.setString(10, isHapus ? "Hapus" : "Simpan"); // ENUM status
        psIns.executeUpdate();
    }
}

// ==== Simpan Detail + FIFO + Mapping + Ledger ====
private static final class DetailResult {
    boolean sukses; double totalPengeluaran;
    DetailResult(boolean s, double t){ sukses=s; totalPengeluaran=t; }
}

private DetailResult simpanDetailPengeluaran(String noKeluar, String kdGudangAsal, String tglSql, String petugasNip) {
    final int COL_JUMLAH = 0, COL_KODE = 1, COL_SAT = 3;

    final String SQL_SUM_STOK_GUDANG =
        "SELECT COALESCE(SUM(stok),0) FROM gudangipsrs WHERE kd_bangsal=? AND kode_brng=?";

    final String SQL_UPD_GDG_MIN =
        "UPDATE gudangipsrs SET stok = stok - ? " +
        "WHERE kd_bangsal=? AND kode_brng=? AND batch_id=? AND no_faktur=? AND stok >= ?";

    final String SQL_UPD_STOKBATCH_MIN =
        "UPDATE stok_batch SET sisa = sisa - ? " +
        "WHERE kode_brng=? AND batch_id=? AND no_faktur=? AND sisa >= ?";

    final String SQL_INS_DTL =
        "INSERT INTO ipsrsdetailpengeluaran (no_keluar, kode_brng, kode_sat, jumlah, harga, total) VALUES (?,?,?,?,?,?)";

    final String SQL_INS_MAP =
        "INSERT INTO ipsrs_pengeluaran_batchlog (no_keluar,kode_brng,kd_bangsal,batch_id,no_faktur,qty,harga,urut) VALUES (?,?,?,?,?,?,?,?)";

    PreparedStatement psSum=null, psUpdGdg=null, psUpdBatch=null, psDtl=null, psMap=null;
    ResultSet rsSum=null;

    boolean ok = true;
    double totalPengeluaran = 0.0;

    try {
        psSum     = koneksi.prepareStatement(SQL_SUM_STOK_GUDANG);
        psUpdGdg  = koneksi.prepareStatement(SQL_UPD_GDG_MIN);
        psUpdBatch= koneksi.prepareStatement(SQL_UPD_STOKBATCH_MIN);
        psDtl     = koneksi.prepareStatement(SQL_INS_DTL);
        psMap     = koneksi.prepareStatement(SQL_INS_MAP);

        for (int r=0; r<tbDokter.getRowCount() && ok; r++) {
            double qtyReq = Valid.SetAngka(String.valueOf(tbDokter.getValueAt(r, COL_JUMLAH)));
            String kode   = (tbDokter.getValueAt(r, COL_KODE)==null)?"":tbDokter.getValueAt(r, COL_KODE).toString().trim();
            String sat    = (tbDokter.getValueAt(r, COL_SAT )==null)?"":tbDokter.getValueAt(r, COL_SAT ).toString().trim();
            if (kode.isEmpty() || qtyReq<=0) continue;

            // cek stok total di gudang asal
            psSum.setString(1, kdGudangAsal);
            psSum.setString(2, kode);
            rsSum = psSum.executeQuery();
            double stokGudang = 0;
            if (rsSum.next()) stokGudang = rsSum.getDouble(1);
            rsSum.close(); rsSum=null;

            if (qtyReq > stokGudang) {
                ok=false;
                JOptionPane.showMessageDialog(null,"Stok tidak cukup untuk "+kode+" (minta "+qtyReq+", stok "+stokGudang+")");
                break;
            }

            // alokasi FIFO
            java.util.List<FifoPick> picks = getFifoPicks(kdGudangAsal, kode, qtyReq);
            double totQty=0, totNilai=0; int urut=1;
            for (FifoPick p: picks) { totQty += p.qty; totNilai += p.qty*p.harga; }
            if (totQty < qtyReq) { ok=false; JOptionPane.showMessageDialog(null,"Stok batch FIFO kurang untuk "+kode); break; }
            double avgHarga = (totQty>0)? (totNilai/totQty) : 0.0;
            double totalDtl = totNilai;

            // kurangi gudang + stok_batch per pick + catat mapping
            for (FifoPick p: picks) {
                // gudang asal
                psUpdGdg.setDouble(1, p.qty);
                psUpdGdg.setString(2, kdGudangAsal);
                psUpdGdg.setString(3, kode);
                psUpdGdg.setString(4, p.batchId);
                psUpdGdg.setString(5, p.noFaktur);
                psUpdGdg.setDouble(6, p.qty);
                if (psUpdGdg.executeUpdate()<=0){ ok=false; JOptionPane.showMessageDialog(null,"Gagal kurangi gudang: "+kode); break; }

                // ledger global stok_batch
                psUpdBatch.setDouble(1, p.qty);
                psUpdBatch.setString(2, kode);
                psUpdBatch.setString(3, p.batchId);
                psUpdBatch.setString(4, p.noFaktur);
                psUpdBatch.setDouble(5, p.qty);
                if (psUpdBatch.executeUpdate()<=0){ ok=false; JOptionPane.showMessageDialog(null,"Gagal kurangi stok_batch: "+kode); break; }

                // mapping per-batch
                psMap.setString(1, noKeluar);
                psMap.setString(2, kode);
                psMap.setString(3, kdGudangAsal);
                psMap.setString(4, p.batchId);
                psMap.setString(5, p.noFaktur);
                psMap.setDouble(6, p.qty);   // POSITIF: qty keluar
                psMap.setDouble(7, p.harga);
                psMap.setInt(8, urut++);
                psMap.executeUpdate();
            }
            if (!ok) break;

            // simpan detail agregat
            psDtl.setString(1, noKeluar);
            psDtl.setString(2, kode);
            psDtl.setString(3, sat);
            psDtl.setDouble(4, qtyReq);
            psDtl.setDouble(5, avgHarga);
            psDtl.setDouble(6, totalDtl);
            if (psDtl.executeUpdate()<=0){ ok=false; JOptionPane.showMessageDialog(null,"Gagal simpan detail: "+kode); break; }

            // ledger IPSRS (posisi ENUM 'Stok Keluar')
           String jamNow = new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
logIpsrsLedger(
    kode,          // kode barang
    0.0,           // masuk = 0
    qtyReq,        // keluar = jumlah barang keluar
    tglSql,        // yyyy-MM-dd
    jamNow,        // HH:mm:ss
    kdptg.getText(),  // petugas
    false          // false = status 'Simpan'
);

            totalPengeluaran += totalDtl;
        }

    } catch (Exception ex) {
        System.out.println("simpanDetailPengeluaran(): "+ex);
        ok=false;
    } finally {
        try { if (rsSum!=null) rsSum.close(); } catch (Exception ig){}
        try { if (psMap!=null) psMap.close(); } catch (Exception ig){}
        try { if (psDtl!=null) psDtl.close(); } catch (Exception ig){}
        try { if (psUpdBatch!=null) psUpdBatch.close(); } catch (Exception ig){}
        try { if (psUpdGdg!=null) psUpdGdg.close(); } catch (Exception ig){}
        try { if (psSum!=null) psSum.close(); } catch (Exception ig){}
    }

    return new DetailResult(ok, totalPengeluaran);
}
    
    
    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
    if (NoKeluar.getText().trim().equals("")) { Valid.textKosong(NoKeluar, "No.Keluar"); return; }
    if (Keterangan.getText().trim().equals("")) { Valid.textKosong(Keterangan, "Keterangan"); return; }
    if (nmptg.getText().trim().equals("")) { Valid.textKosong(kdptg, "Petugas"); return; }
    if (kddari.getText().trim().equals("")) { Valid.textKosong(kddari, "Gudang Asal"); return; }
    if (kdke.getText().trim().equals("")) { Valid.textKosong(kdke, "Tujuan"); return; }

    boolean adaQty=false;
    for (int r=0;r<tbDokter.getRowCount();r++){
        if (Valid.SetAngka(String.valueOf(tbDokter.getValueAt(r,0)))>0){ adaQty=true; break; }
    }
    if (!adaQty){ JOptionPane.showMessageDialog(null,"Masukkan jumlah pengeluaran."); return; }

    if (JOptionPane.showConfirmDialog(rootPane,"Simpan pengeluaran?","Konfirmasi",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;

    String noKeluar = NoKeluar.getText().trim();
    String tglSql   = Valid.SetTgl(String.valueOf(TglKeluar.getSelectedItem())); // yyyy-MM-dd (tanpa jam)
    String nip      = kdptg.getText().trim();
    String ket      = Keterangan.getText().trim();
    String dari     = kddari.getText().trim();
    String ke       = kdke.getText().trim();

    final String SQL_INS_HDR =
        "INSERT INTO ipsrspengeluaran (no_keluar, tanggal, nip, keterangan, dari, ke) VALUES (?,?,?,?,?,?)";

    PreparedStatement psHdr = null;

    Sequel.AutoComitFalse();
    boolean sukses = true;
    double ttlPengeluaran = 0.0;

    try {
        // header
        psHdr = koneksi.prepareStatement(SQL_INS_HDR);
        psHdr.setString(1, noKeluar);
        psHdr.setString(2, tglSql);
        psHdr.setString(3, nip);
        psHdr.setString(4, ket);
        psHdr.setString(5, dari);
        psHdr.setString(6, ke);
        if (psHdr.executeUpdate()<=0) throw new SQLException("Gagal simpan header!");

        // detail + mapping + ledger
        DetailResult dr = simpanDetailPengeluaran(noKeluar, dari, tglSql, nip);
        sukses = dr.sukses;
        ttlPengeluaran = dr.totalPengeluaran;

        // jurnal
        if (sukses) {
            Sequel.queryu("DELETE FROM tampjurnal");
            Sequel.menyimpan("tampjurnal", "?,?,?,?", 4, new String[]{
                Sequel.cariIsi("SELECT Stok_Keluar_Ipsrs FROM set_akun"),
                "PERSEDIAAN BARANG IPSRS", String.valueOf(ttlPengeluaran), "0"
            });
            Sequel.menyimpan("tampjurnal", "?,?,?,?", 4, new String[]{
                Sequel.cariIsi("SELECT Kontra_Stok_Keluar_Ipsrs FROM set_akun"),
                "KAS / BIAYA", "0", String.valueOf(ttlPengeluaran)
            });
            sukses = jur.simpanJurnal(noKeluar, "U", "PENGGUNAAN BARANG IPSRS oleh " + akses.getkode());
        }

        if (sukses) {
            Sequel.Commit();
            JOptionPane.showMessageDialog(null,"Data pengeluaran berhasil disimpan.");
            for (int r=0;r<tbDokter.getRowCount();r++){ tbDokter.setValueAt("",r,0); tbDokter.setValueAt(0,r,6); }
            getData();
        } else {
            Sequel.RollBack();
            JOptionPane.showMessageDialog(null,"Terjadi kesalahan. Transaksi dibatalkan.");
        }

    } catch (Exception ex) {
        Sequel.RollBack();
        JOptionPane.showMessageDialog(null,"Error simpan: "+ex.getMessage());
    } finally {
        try { if (psHdr!=null) psHdr.close(); } catch (Exception ig){}
        Sequel.AutoComitTrue();
        autoNomor();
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
            kdptg.requestFocus();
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
                tbDokter.setValueAt("0",i,6);
            }
}//GEN-LAST:event_ppBersihkanActionPerformed

private void tbDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDokterKeyPressed
        if(tbDokter.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_ENTER){    
                getData();
                TCari.setText("");
                TCari.requestFocus();
            }else if(evt.getKeyCode()==KeyEvent.VK_DELETE){
                i=tbDokter.getSelectedRow();
                if(i!= -1){
                    tbDokter.setValueAt("", i,0);
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SHIFT){
                TCari.setText("");
                TCari.requestFocus();
            }else if(evt.getKeyCode()==KeyEvent.VK_RIGHT){
                getData();
            }
        }
}//GEN-LAST:event_tbDokterKeyPressed

private void NoKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoKeluarKeyPressed
        Valid.pindah(evt, BtnSimpan, Keterangan);
}//GEN-LAST:event_NoKeluarKeyPressed

private void TglKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglKeluarKeyPressed
        Valid.pindah(evt,Keterangan,kdptg);
}//GEN-LAST:event_TglKeluarKeyPressed

private void kdptgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdptgKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            nmptg.setText(form.petugas.tampil3(kdptg.getText()));          
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            nmptg.setText(form.petugas.tampil3(kdptg.getText()));
            TglKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            nmptg.setText(form.petugas.tampil3(kdptg.getText()));
            BtnSimpan.requestFocus();  
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnPetugasActionPerformed(null);
        }
}//GEN-LAST:event_kdptgKeyPressed

private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPetugasActionPerformed
        akses.setform("DlgPengeluaranIPSRS");
        form.petugas.emptTeks();
        form.petugas.isCek();
        form.petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        form.petugas.setLocationRelativeTo(internalFrame1);
        form.petugas.setAlwaysOnTop(false);
        form.petugas.setVisible(true);
}//GEN-LAST:event_btnPetugasActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(tampilkanpermintaan==true){
            tampil();
        }            
    }//GEN-LAST:event_formWindowOpened

    private void KeteranganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeteranganKeyPressed
        Valid.pindah(evt, NoKeluar,TglKeluar);
    }//GEN-LAST:event_KeteranganKeyPressed

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        akses.setform("DlgPembelianIPSRS");
        IPSRSBarang barang=new IPSRSBarang(null,false);
        barang.emptTeks();
        barang.isCek();
        barang.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        barang.setLocationRelativeTo(internalFrame1);
        barang.setAlwaysOnTop(false);
        barang.setVisible(true);
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnTambahActionPerformed

    private void TglKeluarItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_TglKeluarItemStateChanged
        try {
            autoNomor();
        } catch (Exception e) {
        }        
    }//GEN-LAST:event_TglKeluarItemStateChanged

    private void tbDokterPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_tbDokterPropertyChange
        if(this.isVisible()==true){
              getData();
        }
    }//GEN-LAST:event_tbDokterPropertyChange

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

    private void getStok(){
        
    }
    
    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            IPSRSPengeluaran dialog = new IPSRSPengeluaran(new javax.swing.JFrame(), true);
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
    private widget.Button BtnTambah;
    private widget.TextBox Kd2;
    private widget.TextBox Keterangan;
    private widget.Label LTotal;
    private widget.TextBox NoKeluar;
    private javax.swing.JPopupMenu Popup;
    private widget.TextBox TCari;
    private widget.Tanggal TglKeluar;
    private widget.Button btnDari;
    private widget.Button btnKe;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.TextBox kddari;
    private widget.TextBox kdke;
    private widget.TextBox kdptg;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.Label label18;
    private widget.TextBox nmdari;
    private widget.TextBox nmke;
    private widget.TextBox nmptg;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private javax.swing.JMenuItem ppBersihkan;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
       // Kolom
    final int COL_JUMLAH = 0, COL_KODE = 1, COL_NAMA = 2, COL_SAT = 3, COL_STOK = 4, COL_HARGA = 5, COL_TOTAL = 6;

    // Simpan input user yang sudah ada (biar gak hilang saat refresh)
    java.util.Map<String, Object[]> edited = new java.util.LinkedHashMap<>();
    for (int r = 0; r < tbDokter.getRowCount(); r++) {
        Object okode = tbDokter.getValueAt(r, COL_KODE);
        if (okode == null) continue;
        String kode = String.valueOf(okode).trim();
        if (kode.isEmpty()) continue;

        String nama = tbDokter.getValueAt(r, COL_NAMA) == null ? "" : String.valueOf(tbDokter.getValueAt(r, COL_NAMA));
        String sat  = tbDokter.getValueAt(r, COL_SAT)  == null ? "" : String.valueOf(tbDokter.getValueAt(r, COL_SAT));
        double qty  = 0, hrg = 0;
        try { qty = Valid.SetAngka(String.valueOf(tbDokter.getValueAt(r, COL_JUMLAH))); } catch (Exception ig) {}
        try { hrg = Valid.SetAngka(String.valueOf(tbDokter.getValueAt(r, COL_HARGA))); } catch (Exception ig) {}
        if (qty > 0 || (tbDokter.getValueAt(r, COL_JUMLAH) != null && !String.valueOf(tbDokter.getValueAt(r, COL_JUMLAH)).trim().isEmpty())) {
            edited.put(kode, new Object[]{ qty, kode, nama, sat, null, hrg, null });
        }
    }

    // Validasi kode gudang
    if (kddari == null || kddari.getText() == null || kddari.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(rootPane, "Kode gudang (kddari) wajib diisi.");
        return;
    }
    String kdGudang = kddari.getText().trim();
    String kw = (TCari == null || TCari.getText() == null) ? "" : TCari.getText().trim();

    Valid.tabelKosong(tabMode);

    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
        // Pakai kode gudang saja (tanpa cek nama gudang)
        String sql =
            "SELECT g.kode_brng, b.nama_brng, b.kode_sat, b.jenis, b.harga, " +
            "       SUM(g.stok) AS stok_total " +
            "FROM gudangipsrs g " +
            "JOIN ipsrsbarang b ON b.kode_brng = g.kode_brng " +
            "WHERE g.stok > 0 " +
            "  AND g.kd_bangsal = ? " +
            // jika perlu aktifkan status:
            // "  AND b.status = 1 " +
            "  AND (g.kode_brng LIKE ? OR b.nama_brng LIKE ? OR b.jenis LIKE ?) " +
            "GROUP BY g.kode_brng, b.nama_brng, b.kode_sat, b.jenis, b.harga " +
            "ORDER BY b.nama_brng ASC";

        ps = koneksi.prepareStatement(sql);
        ps.setString(1, kdGudang);
        String like = "%" + kw + "%";
        ps.setString(2, like); // kode_brng
        ps.setString(3, like); // nama_brng
        ps.setString(4, like); // jenis

        rs = ps.executeQuery();
        while (rs.next()) {
            String kode  = rs.getString("kode_brng");
            String nama  = rs.getString("nama_brng");
            String sat   = rs.getString("kode_sat");
            double stok  = rs.getDouble("stok_total");
            double harga = rs.getDouble("harga");

            double qty = 0.0;
            if (edited.containsKey(kode)) {
                Object[] prev = edited.get(kode);
                try { qty = Valid.SetAngka(String.valueOf(prev[0])); } catch (Exception ig) { qty = 0; }
                try {
                    double hPrev = Valid.SetAngka(String.valueOf(prev[5]));
                    if (hPrev > 0) harga = hPrev;
                } catch (Exception ig) {}
            }

            double total = qty * harga;

            tabMode.addRow(new Object[]{
                (qty > 0 ? (Math.floor(qty)==qty ? String.valueOf((long)qty) : String.valueOf(qty)) : ""),
                kode, nama, sat, stok, harga, total
            });
        }

        // Tambahkan baris yang user isi tapi stok tidak ada di gudang (biar terlihat)
        for (java.util.Map.Entry<String, Object[]> e : edited.entrySet()) {
            String kode = e.getKey();
            boolean ada = false;
            for (int r = 0; r < tabMode.getRowCount(); r++) {
                if (kode.equals(String.valueOf(tabMode.getValueAt(r, COL_KODE)))) { ada = true; break; }
            }
            if (ada) continue;

            Object[] prev = e.getValue();
            String nama = prev[2] == null ? "" : String.valueOf(prev[2]);
            String sat  = prev[3] == null ? "" : String.valueOf(prev[3]);
            double qty  = 0, hrg = 0;
            try { qty = Valid.SetAngka(String.valueOf(prev[0])); } catch (Exception ig) {}
            try { hrg = Valid.SetAngka(String.valueOf(prev[5])); } catch (Exception ig) {}
            double total = qty * hrg;

            tabMode.addRow(new Object[]{
                (qty > 0 ? (Math.floor(qty)==qty ? String.valueOf((long)qty) : String.valueOf(qty)) : ""),
                kode, nama, sat, 0.0, hrg, total
            });
        }

    } catch (Exception ex) {
        System.out.println("tampil() pengeluaran IPSRS err: " + ex);
    } finally {
        try { if (rs != null) rs.close(); } catch (Exception ig) {}
        try { if (ps != null) ps.close(); } catch (Exception ig) {}
    }
  }
    
    public void isCek(){
        autoNomor();
        TCari.requestFocus();
        if(akses.getjml2()>=1){
            kdptg.setEditable(false);
            btnPetugas.setEnabled(false);
            kdptg.setText(akses.getkode());
            BtnSimpan.setEnabled(akses.getipsrs_stok_keluar());
            BtnTambah.setEnabled(akses.getipsrs_barang());
            nmptg.setText(form.petugas.tampil3(kdptg.getText()));
        }        
    }

    private void getData(){
        row=tbDokter.getSelectedRow();
        if(row!= -1){  
            if(!tbDokter.getValueAt(row,0).toString().equals("")){
                try {
                    tbDokter.setValueAt(Double.parseDouble(tbDokter.getValueAt(row,5).toString())*Double.parseDouble(tbDokter.getValueAt(row,0).toString()),row,6);   
                } catch (Exception e) {
                    tbDokter.setValueAt("",row,0);
                    tbDokter.setValueAt(0,row,6);
                }
                if(Double.parseDouble(tbDokter.getValueAt(row,0).toString())>Double.parseDouble(tbDokter.getValueAt(row,4).toString())){
                    JOptionPane.showMessageDialog(rootPane,"Maaf stok tidak mencukupi..!!");
                    tbDokter.setValueAt("",row,0);
                }
            }else{
                tbDokter.setValueAt(0,row,6);   
            }   
        }
        
        isHitung();
    }

    private void autoNomor() {
        Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(ipsrspengeluaran.no_keluar,3),signed)),0) from ipsrspengeluaran where ipsrspengeluaran.tanggal='"+Valid.SetTgl(TglKeluar.getSelectedItem()+"")+"' ",
                "SKNM"+TglKeluar.getSelectedItem().toString().substring(8,10)+TglKeluar.getSelectedItem().toString().substring(3,5)+TglKeluar.getSelectedItem().toString().substring(0,2),3,NoKeluar); 
    }

    public void tampil(String nopermintaan,String keterangan) {
        Valid.tabelKosong(tabMode);        
        try{
            Keterangan.setText(keterangan);
            ps=koneksi.prepareStatement("select ipsrsbarang.kode_brng, concat(ipsrsbarang.nama_brng,' (',ipsrsbarang.jenis,')'),"+
                    " ipsrsbarang.kode_sat,ipsrsbarang.stok,ipsrsbarang.harga,detail_permintaan_non_medis.jumlah "+
                    " from ipsrsbarang inner join detail_permintaan_non_medis "+
                    " on ipsrsbarang.kode_brng=detail_permintaan_non_medis.kode_brng "+
                    " where detail_permintaan_non_medis.no_permintaan=? order by ipsrsbarang.nama_brng");
            
            try{  
                ps.setString(1,nopermintaan);
                rs=ps.executeQuery();
                while(rs.next()){
                    if(rs.getDouble("jumlah")>rs.getDouble("stok")){
                        JOptionPane.showMessageDialog(null,"Stok tidak mencukupi...!");
                        tabMode.addRow(new Object[]{
                            "",rs.getString(1),rs.getString(2),rs.getString(3),
                            rs.getString(4),rs.getDouble(5),(rs.getDouble("jumlah")*rs.getDouble("harga"))
                        });
                    }else{
                        tabMode.addRow(new Object[]{
                            rs.getString("jumlah"),rs.getString(1),rs.getString(2),rs.getString(3),
                            rs.getString(4),rs.getDouble(5),(rs.getDouble("jumlah")*rs.getDouble("harga"))
                        });
                    }
                        
                } 
            }catch(Exception e){
                System.out.println(e);
            }finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }  
            isHitung();
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }        
    }
    
    private void isHitung(){
        ttl=0;
        jml=tbDokter.getRowCount();
        for(i=0;i<jml;i++){    
            keluar=0;
            try {
                keluar=Double.parseDouble(tbDokter.getValueAt(i,6).toString());
            }catch (Exception e) {
                keluar=0;                 
            }
            ttl=ttl+keluar;
        }
        LTotal.setText(Valid.SetAngka(ttl));ttl=0;
        jml=tbDokter.getRowCount();
        for(i=0;i<jml;i++){    
            keluar=0;
            try {
                keluar=Double.parseDouble(tbDokter.getValueAt(i,6).toString());
            }catch (Exception e) {
                keluar=0;                 
            }
            ttl=ttl+keluar;
        }
        LTotal.setText(Valid.SetAngka(ttl));
    }
    
    public void isCekStok() {
  for (int i = 0; i < tbDokter.getRowCount(); i++) {
        try {
            String strJml = tbDokter.getValueAt(i, 0).toString().trim();
            if (!strJml.equals("")) {
                double jmlKeluar = Valid.SetAngka(strJml);
                if (jmlKeluar > 0) {

                    // --- ambil stok dari gudangipsrs (global stok) ---
                    double stokAsal = 0;
                    PreparedStatement psStok = null;
                    ResultSet rsStok = null;
                    try {
                        psStok = koneksi.prepareStatement(
                            "SELECT IFNULL(SUM(stok),0) AS stok " +
                            "FROM gudangipsrs " +
                            "WHERE kd_bangsal = ? AND kode_brng = ?"
                        );
                        psStok.setString(1, kddari.getText());                    // gudang asal
                        psStok.setString(2, tbDokter.getValueAt(i, 1).toString()); // kode_barang
                        rsStok = psStok.executeQuery();
                        if (rsStok.next()) {
                            stokAsal = rsStok.getDouble("stok");
                        }
                    } catch (Exception e) {
                        System.out.println("isCekStok() IPSRS err (stok query): " + e);
                    } finally {
                        if (rsStok != null) {
                            try { rsStok.close(); } catch (Exception ex) {}
                        }
                        if (psStok != null) {
                            try { psStok.close(); } catch (Exception ex) {}
                        }
                    }

                    // tampilkan stok di kolom 4
                    tbDokter.setValueAt(stokAsal, i, 4);

                    // validasi stok
                    if (jmlKeluar > stokAsal) {
                        JOptionPane.showMessageDialog(null,
                            "Eiiitsss, stok tidak mencukupi untuk barang:\n" +
                            tbDokter.getValueAt(i, 1).toString() + " - " +
                            tbDokter.getValueAt(i, 2).toString() +
                            "\nStok tersedia : " + stokAsal +
                            "\nDiminta      : " + jmlKeluar
                        );
                        // reset jumlah & total
                        tbDokter.setValueAt("", i, 0);
                        tbDokter.setValueAt(0,  i, 6);
                    } else {
                        // hitung total = jumlah * harga
                        double harga = Valid.SetAngka(tbDokter.getValueAt(i, 5).toString());
                        tbDokter.setValueAt(jmlKeluar * harga, i, 6);
                    }
                }
            }
        } catch (Exception ex) {
            System.out.println("isCekStok() IPSRS err: " + ex);
            // kalau error, jangan sampai crash tabel
            tbDokter.setValueAt("", i, 0);
            tbDokter.setValueAt(0,  i, 4);
            tbDokter.setValueAt(0,  i, 6);
        }
    }
}
}
