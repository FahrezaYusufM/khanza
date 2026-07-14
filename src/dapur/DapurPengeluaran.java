package dapur;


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
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import keuangan.Jurnal;

public class DapurPengeluaran extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Jurnal jur=new Jurnal();
    private Connection koneksi=koneksiDB.condb();
    private riwayatdapur Trackbarang=new riwayatdapur();
    private PreparedStatement ps;
    private ResultSet rs;
    private DapurCariPengeluaran form=new DapurCariPengeluaran(null,false);
    private int jml_sisa,jml=0,i=0,row=0,index=0;
    private double ttl,keluar,inputan_keluar;
    private String[] kodebarang,namabarang,satuan,jumlah,stok;
    private String nmbrg;
    private double[] harga,total;
    private WarnaTable2 warna=new WarnaTable2();
    public boolean tampilkanpermintaan=true;
    private boolean sukses=true;

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public DapurPengeluaran(java.awt.Frame parent, boolean modal) {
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
                if(akses.getform().equals("DlgPengeluaranDapur")){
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
        label14 = new widget.Label();
        JamKeluar = new widget.Tanggal();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Transaksi Stok Keluar Barang Dapur Kering & Basah ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 98));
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

        label14.setText("Jam.Keluar :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label14);
        label14.setBounds(0, 70, 75, 23);

        JamKeluar.setDisplayFormat("hh:mm:ss");
        JamKeluar.setName("JamKeluar"); // NOI18N
        JamKeluar.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                JamKeluarItemStateChanged(evt);
            }
        });
        JamKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamKeluarKeyPressed(evt);
            }
        });
        panelisi3.add(JamKeluar);
        JamKeluar.setBounds(80, 70, 110, 23);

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
    private void cek_stok(){
       jml=tbDokter.getRowCount();
       for(i=0;i<jml;i++){
        inputan_keluar= Double.parseDouble(tbDokter.getValueAt(i,0).toString());
        try{
            ps=koneksi.prepareStatement("SELECT SUM(sisa) AS jml,dapurbarang.nama_brng FROM dapurbarang INNER JOIN gizi_batch ON dapurbarang.kode_brng = gizi_batch.kode_brng WHERE gizi_batch.kode_brng=?");
            ps.setString(1, tbDokter.getValueAt(i,1).toString());
            rs=ps.executeQuery();
            while(rs.next()){
                 jml_sisa=rs.getInt("jml");
                 nmbrg=rs.getString("nama_brng");
            }
            }catch(SQLException e){
                System.out.println("Error GetSisaStok : "+e.getMessage());
                sukses=false;
            }
         if(jml_sisa<inputan_keluar){
             JOptionPane.showMessageDialog(null, "Jumlah barang "+nmbrg+" tidak mencukupi,\n Silahkan CEK stok dahulu....!!");
            sukses=false;
         }
        }
    }
    
    private void kurangi(){
        double hasil,hsl_stok, sisaBarang;
        inputan_keluar= Double.parseDouble(tbDokter.getValueAt(i,0).toString());        
        try{
            ps=koneksi.prepareStatement("SELECT batch_id, sisa FROM gizi_batch WHERE kode_brng=? AND sisa>0 ORDER BY tanggal ASC LIMIT 1");
            ps.setString(1, tbDokter.getValueAt(i, 1).toString());
            rs=ps.executeQuery();
            while(rs.next() && inputan_keluar>0){
                sisaBarang = rs.getDouble("sisa");
                int id = rs.getInt("batch_id");
                if(inputan_keluar> sisaBarang){
                    hsl_stok=inputan_keluar;
                    do{    
                        try{
                                ps=koneksi.prepareStatement("SELECT batch_id, sisa FROM gizi_batch WHERE kode_brng=? AND sisa>0 ORDER BY tanggal ASC");
                                ps.setString(1, tbDokter.getValueAt(i, 1).toString());
                                rs=ps.executeQuery();
                            while(rs.next()){
                                double sisaBarang2 = rs.getDouble("sisa");
                                int id2 = rs.getInt("batch_id");
                                hasil = Math.min(hsl_stok,sisaBarang2);
                                ps=koneksi.prepareStatement("update gizi_batch set sisa=sisa-? where batch_id=?");
                                ps.setString(1, Double.toString(hasil));
                                ps.setString(2, String.valueOf(id2));
                                ps.executeUpdate();
                                hsl_stok = hsl_stok - hasil;
                                }
                        }catch(Exception e){
                            System.out.println("GetData Batch : "+e.getMessage());
                        }
                    }while(hsl_stok>0);
                    sukses=true;
                }else{
                       hasil = Math.min(inputan_keluar,sisaBarang);
                       ps=koneksi.prepareStatement("update gizi_batch set sisa=sisa-? where batch_id like ?");
                       ps.setString(1, Double.toString(hasil));
                       ps.setString(2, Integer.toString(id));
                    int up=ps.executeUpdate();
//                        if (up==1){
//                            System.out.println("Updated");
//                        }else{
//                            System.out.println("Not Updated");
//                        }
                    }
            }
            }catch(Exception e){
                System.out.println("Error Pengeluaran : "+e.getMessage());
                sukses=false;
            }  
    }
    
    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if (NoKeluar.getText().trim().equals("")) {
        Valid.textKosong(NoKeluar, "No.Faktur");
    } else if (Keterangan.getText().trim().equals("")) {
        Valid.textKosong(Keterangan, "Keterangan");
    } else if (nmptg.getText().trim().equals("")) {
        Valid.textKosong(kdptg, "Petugas");
    } else if (tbDokter.getRowCount() == 0) {
        JOptionPane.showMessageDialog(null, "Maaf, data sudah habis...!!!!");
        TCari.requestFocus();
    } else if (ttl <= 0) {
        JOptionPane.showMessageDialog(null, "Maaf, Silahkan masukkan pengeluaran...!!!!");
        tbDokter.requestFocus();
    } else {
        int reply = JOptionPane.showConfirmDialog(
            rootPane,
            "Eeiiiiiits, udah bener belum data yang mau disimpan..??",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );
        if (reply == JOptionPane.YES_OPTION) {
            Sequel.AutoComitFalse();
            boolean sukses = true;

            // simpan header pengeluaran dapur (gizi)
            if (Sequel.menyimpantf2(
                    "dapurpengeluaran", "?,?,?,?,?", "No.Keluar", 5,
                    new String[]{
                        NoKeluar.getText(),
                        Valid.SetTgl(TglKeluar.getSelectedItem() + ""),
                        kdptg.getText(),
                        Keterangan.getText(),
                        JamKeluar.getSelectedItem().toString()
                    }
            )) {
                int jml = tbDokter.getRowCount();
                for (int i = 0; i < jml; i++) {
                    double jumlahKeluar = Valid.SetAngka(String.valueOf(tbDokter.getValueAt(i, 0)));
                    String kodeBarang  = String.valueOf(tbDokter.getValueAt(i, 1));

                    if (jumlahKeluar > 0) {
                        // 1) CEK STOK: FIFO (gizi_batch) & stok total (dapurbarang)
                        double totalFIFO = 0D;
                        double stokTotal = 0D;
                        try (
                            java.sql.PreparedStatement psFifo = koneksi.prepareStatement(
                                "SELECT IFNULL(SUM(sisa),0) FROM gizi_batch WHERE kode_brng=?"
                            );
                            java.sql.PreparedStatement psTot  = koneksi.prepareStatement(
                                "SELECT IFNULL(stok,0) FROM dapurbarang WHERE kode_brng=?"
                            )
                        ) {
                            psFifo.setString(1, kodeBarang);
                            try (java.sql.ResultSet rs = psFifo.executeQuery()) {
                                if (rs.next()) totalFIFO = rs.getDouble(1);
                            }
                            psTot.setString(1, kodeBarang);
                            try (java.sql.ResultSet rs = psTot.executeQuery()) {
                                if (rs.next()) stokTotal = rs.getDouble(1);
                            }
                        } catch (Exception e) {
                            System.out.println("Error cek stok gizi: " + e.getMessage());
                        }

                        if (jumlahKeluar > totalFIFO || jumlahKeluar > stokTotal) {
                            sukses = false;
                            JOptionPane.showMessageDialog(
                                null,
                                "Stok barang tidak mencukupi!\n" +
                                "Kode Barang : " + kodeBarang + "\n" +
                                "Diminta     : " + jumlahKeluar + "\n" +
                                "FIFO (gizi) : " + totalFIFO + "\n" +
                                "Stok total  : " + stokTotal,
                                "Stok Tidak Cukup",
                                JOptionPane.WARNING_MESSAGE
                            );
                            break; // hentikan proses detail
                        }

                        // 2) SIMPAN DETAIL PENGELUARAN
                        boolean okDetail = Sequel.menyimpantf2(
                            "dapurdetailpengeluaran", "?,?,?,?,?,?", "Transaksi Pengeluaran", 6,
                            new String[]{
                                NoKeluar.getText(),
                                kodeBarang,
                                String.valueOf(tbDokter.getValueAt(i, 3)),
                                String.valueOf(tbDokter.getValueAt(i, 0)), // jumlah
                                String.valueOf(tbDokter.getValueAt(i, 5)), // harga
                                String.valueOf(tbDokter.getValueAt(i, 6))  // subtotal/total
                            }
                        );
                        if (!okDetail) {
                            sukses = false;
                            break;
                        }

                        // 3) CATAT RIWAYAT & KURANGI STOK TOTAL
                        Trackbarang.catatRiwayat(
                        kodeBarang, 0, jumlahKeluar,
                        "Stok Keluar",
                        akses.getkode(),
                        "Simpan"
                         );

                        Sequel.mengedit(
                            "dapurbarang",
                            "kode_brng=?",
                            "stok=stok-?",
                            2,
                            new String[]{ String.valueOf(jumlahKeluar), kodeBarang }
                        );

                      // 4) KURANGI DARI gizi_batch SECARA FIFO
double sisaKeluar = jumlahKeluar;

String sqlAmbilBatch =
    // Kalau ADA kolom tanggal, ubah ke: ORDER BY tgl_masuk ASC
    "SELECT batch_id, sisa " +
    "FROM gizi_batch " +
    "WHERE kode_brng = ? AND sisa > 0 " +
    "ORDER BY batch_id ASC";   // FIFO by incrementing batch_id

try (PreparedStatement psBatch = koneksi.prepareStatement(sqlAmbilBatch)) {
    psBatch.setString(1, kodeBarang);
    try (ResultSet rsBatch = psBatch.executeQuery()) {
        while (rsBatch.next() && sisaKeluar > 0D) {
            int    batchId = rsBatch.getInt("batch_id");
            double sisa    = rsBatch.getDouble("sisa");
            double pakai   = Math.min(sisaKeluar, sisa);

            // update sisa per batch_id
            Sequel.queryu2(
                "UPDATE gizi_batch SET sisa = sisa - ? WHERE batch_id = ?",
                2,
                new String[]{ String.valueOf(pakai), String.valueOf(batchId) }
            );

            sisaKeluar -= pakai;
        }
    }
    if (sisaKeluar > 0D) {
        throw new RuntimeException("FIFO gizi_batch tidak mencukupi untuk " + kodeBarang);
    }
} catch (Exception e) {
    System.out.println("Error FIFO gizi_batch: " + e.getMessage());
    sukses = false;
    break;
}

                    }
                }
            } else {
                sukses = false;
            }

            // 5) JURNAL
            if (sukses) {
                Sequel.queryu("DELETE FROM tampjurnal");
                Sequel.menyimpan(
                    "tampjurnal", "?,?,?,?", 4,
                    new String[]{
                        Sequel.cariIsi("SELECT Stok_Keluar_Dapur FROM set_akun"),
                        "PERSEDIAAN BARANG",
                        String.valueOf(ttl),
                        "0"
                    }
                );
                Sequel.menyimpan(
                    "tampjurnal", "?,?,?,?", 4,
                    new String[]{
                        Sequel.cariIsi("SELECT Kontra_Stok_Keluar_Dapur FROM set_akun"),
                        "KAS DI TANGAN",
                        "0",
                        String.valueOf(ttl)
                    }
                );
                sukses = jur.simpanJurnal(
                    NoKeluar.getText(),
                    "U",
                    "PENGGUNAAN BARANG DAPUR (GIZI) OLEH " + akses.getkode()
                );
            }

            // 6) COMMIT/ROLLBACK + BERESKAN UI
            if (sukses) {
                Sequel.Commit();
                JOptionPane.showMessageDialog(
                    null,
                    "Data pengeluaran berhasil disimpan.",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE
                );
                int jml = tbDokter.getRowCount();
                for (int i = 0; i < jml; i++) {
                    tbDokter.setValueAt("", i, 0); // jumlah
                    tbDokter.setValueAt(0,  i, 6); // subtotal/total
                }
                getData();
            } else {
                JOptionPane.showMessageDialog(
                    null,
                    "Terjadi kesalahan saat pemrosesan data, transaksi dibatalkan.\n" +
                    "Periksa kembali data sebelum melanjutkan menyimpan..!!"
                );
                Sequel.RollBack();
            }

            Sequel.AutoComitTrue();
            JOptionPane.showMessageDialog(null, "Selesai..!!");
            autoNomor();
        }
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
        akses.setform("DlgPengeluaranDapur");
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
        akses.setform("DlgPembelianDapur");
        DapurBarang barang=new DapurBarang(null,false);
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

    private void JamKeluarItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_JamKeluarItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_JamKeluarItemStateChanged

    private void JamKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamKeluarKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JamKeluarKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DapurPengeluaran dialog = new DapurPengeluaran(new javax.swing.JFrame(), true);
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
    private widget.Tanggal JamKeluar;
    private widget.TextBox Kd2;
    private widget.TextBox Keterangan;
    private widget.Label LTotal;
    private widget.TextBox NoKeluar;
    private javax.swing.JPopupMenu Popup;
    private widget.TextBox TCari;
    private widget.Tanggal TglKeluar;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.TextBox kdptg;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label16;
    private widget.TextBox nmptg;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private javax.swing.JMenuItem ppBersihkan;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        row=tbDokter.getRowCount();
        jml=0;
        for(i=0;i<row;i++){
            if(!tbDokter.getValueAt(i,0).toString().equals("")){
                jml++;
            }
        }
        
        kodebarang=new String[jml];
        namabarang=new String[jml];
        satuan=new String[jml];
        jumlah=new String[jml];
        stok=new String[jml];
        harga=new double[jml];
        total=new double[jml];
        index=0;        
        for(i=0;i<row;i++){
            if(!tbDokter.getValueAt(i,0).toString().equals("")){
                jumlah[index]=tbDokter.getValueAt(i,0).toString();
                kodebarang[index]=tbDokter.getValueAt(i,1).toString();
                namabarang[index]=tbDokter.getValueAt(i,2).toString();
                satuan[index]=tbDokter.getValueAt(i,3).toString();
                stok[index]=tbDokter.getValueAt(i,4).toString();
                harga[index]=Double.parseDouble(tbDokter.getValueAt(i,5).toString());
                total[index]=Double.parseDouble(tbDokter.getValueAt(i,6).toString());
                index++;
            }
        }
        Valid.tabelKosong(tabMode);
        for(i=0;i<jml;i++){
            tabMode.addRow(new Object[]{jumlah[i],kodebarang[i],namabarang[i],satuan[i],stok[i],harga[i],total[i]});
        }
        try{
            ps=koneksi.prepareStatement(
                    "select dapurbarang.kode_brng, concat(dapurbarang.nama_brng,' (',dapurbarang.jenis,')'),dapurbarang.kode_sat,stok, "+
                    " dapurbarang.harga from dapurbarang where dapurbarang.status='1' and "+
                    " (dapurbarang.kode_brng like ? or dapurbarang.nama_brng like ? or dapurbarang.jenis like ?) order by dapurbarang.nama_brng");
            
            try{  
                ps.setString(1,"%"+TCari.getText().trim()+"%");
                ps.setString(2,"%"+TCari.getText().trim()+"%");
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{"",rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getDouble(5),0});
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
        }catch(SQLException e){
            System.out.println("Notifikasi : "+e);
        }        
    }
    
    public void isCek(){
        autoNomor();
        TCari.requestFocus();
        if(akses.getjml2()>=1){
            kdptg.setEditable(false);
            btnPetugas.setEnabled(false);
            kdptg.setText(akses.getkode());
            BtnSimpan.setEnabled(akses.getdapur_stok_keluar());
            BtnTambah.setEnabled(akses.getdapur_barang());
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
        Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(dapurpengeluaran.no_keluar,3),signed)),0) from dapurpengeluaran where dapurpengeluaran.tanggal='"+Valid.SetTgl(TglKeluar.getSelectedItem()+"")+"' ",
                "SKD"+TglKeluar.getSelectedItem().toString().substring(8,10)+TglKeluar.getSelectedItem().toString().substring(3,5)+TglKeluar.getSelectedItem().toString().substring(0,2),3,NoKeluar); 
    }

    public void tampil(String nopermintaan,String keterangan) {
        Valid.tabelKosong(tabMode);        
        try{
            Keterangan.setText(keterangan);
            ps=koneksi.prepareStatement("select dapurbarang.kode_brng, concat(dapurbarang.nama_brng,' (',dapurbarang.jenis,')'),"+
                    " dapurbarang.kode_sat,dapurbarang.stok, dapurbarang.harga,detail_permintaan_dapur.jumlah "+
                    " from dapurbarang inner join detail_permintaan_dapur "+
                    " on dapurbarang.kode_brng=detail_permintaan_dapur.kode_brng "+
                    " where detail_permintaan_dapur.no_permintaan=? order by dapurbarang.nama_brng");
            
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
}
