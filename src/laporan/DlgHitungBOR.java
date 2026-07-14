/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgLhtBiaya.java
 *
 * Created on 12 Jul 10, 16:21:34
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
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import simrskhanza.DlgCariBangsal;

/**
 *
 * @author perpustakaan
 */
public final class DlgHitungBOR extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2,tabMode3,tabMode4,tabMode5;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,kamar=0,jumlahhari=0;
    private double hari, totalBed,totalTerisi,totalBor;
    private String totalBorFormat,tglAwal;
    private DlgCariBangsal ruang=new DlgCariBangsal(null,false);
    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgHitungBOR(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);
        setComboBulan();
        setComboTahun();
        label1.setVisible(false);
        label2.setVisible(false);
        cmbBulan.setVisible(false);
        cmbTahun.setVisible(false);

        tabMode=new DefaultTableModel(null,new String[]{"No","No.Rawat","Nomer RM","Nama Pasien","Kamar","Tgl.Masuk","Tgl.Keluar","Lama","Status"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        Tabel1.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        Tabel1.setPreferredScrollableViewportSize(new Dimension(500,500));
        Tabel1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = Tabel1.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(180);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(75);
            }else if(i==7){
                column.setPreferredWidth(70);
            }else if(i==8){
                column.setPreferredWidth(80);
            }
        }

        Tabel1.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new String[]{"No","No.Rawat","Nomer RM","Nama Pasien","Kamar","Tgl.Masuk","Tgl.Keluar","Lama","Status"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        Tabel2.setModel(tabMode2);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        Tabel2.setPreferredScrollableViewportSize(new Dimension(500,500));
        Tabel2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = Tabel2.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(180);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(75);
            }else if(i==7){
                column.setPreferredWidth(70);
            }else if(i==8){
                column.setPreferredWidth(80);
            }
        }

        Tabel2.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode3=new DefaultTableModel(null,new String[]{"No","No.Rawat","Nomer RM","Nama Pasien","Tgl.Masuk","Tgl.Keluar","Lama","Status"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        Tabel3.setModel(tabMode3);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        Tabel3.setPreferredScrollableViewportSize(new Dimension(500,500));
        Tabel3.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = Tabel3.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(180);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(70);
            }else if(i==7){
                column.setPreferredWidth(80);
            }
        }

        Tabel3.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode4=new DefaultTableModel(null,new String[]{"No","Ruangan","Jumlah Bed Tersedia","Jml Bed Terisi", "BOR perhari"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        Tabel4.setModel(tabMode4);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        Tabel4.setPreferredScrollableViewportSize(new Dimension(500,500));
        Tabel4.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 5; i++) {
            TableColumn column = Tabel4.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(180);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(110);
            }else if(i==4){
                column.setPreferredWidth(100);
            }
        }

        Tabel4.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode5=new DefaultTableModel(null,new String[]{"No","Ruangan","BOR tgl 1", "BOR tgl 2","BOR tgl 3","BOR tgl 4",
            "BOR tgl 5","BOR tgl 6","BOR tgl 7","BOR tgl 8","BOR tgl 9","BOR tgl 10","BOR tgl 11","BOR tgl 12","BOR tgl 13","BOR tgl 14","BOR tgl 15",
        "BOR tgl 16","BOR tgl 17","BOR tgl 18","BOR tgl 19","BOR tgl 20","BOR tgl 21","BOR tgl 22","BOR tgl 23","BOR tgl 24","BOR tgl 25",
        "BOR tgl 26","BOR tgl 27","BOR tgl 28","BOR tgl 29","BOR tgl 30","BOR tgl 31","BOR perbulan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        Tabel5.setModel(tabMode5);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        Tabel5.setPreferredScrollableViewportSize(new Dimension(500,500));
        Tabel5.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 34; i++) {
            TableColumn column = Tabel5.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(180);
            }else if(i==33){
                column.setPreferredWidth(120);
            }else {
                column.setPreferredWidth(90);
            }
        }

        Tabel5.setDefaultRenderer(Object.class, new WarnaTable());
        
        TKd.setDocument(new batasInput((byte)20).getKata(TKd));
        
        ruang.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(ruang.getTable().getSelectedRow()!= -1){   
                    Kamar.setText(ruang.getTable().getValueAt(ruang.getTable().getSelectedRow(),1).toString());  
                    Kamar.requestFocus();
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

        TKd = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        label1 = new widget.Label();
        cmbBulan = new widget.ComboBox();
        label2 = new widget.Label();
        cmbTahun = new widget.ComboBox();
        jLabel17 = new widget.Label();
        Kamar = new widget.TextBox();
        BtnSeek6 = new widget.Button();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new javax.swing.JTabbedPane();
        internalFrame2 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        Tabel1 = new widget.Table();
        internalFrame3 = new widget.InternalFrame();
        Scroll1 = new widget.ScrollPane();
        Tabel2 = new widget.Table();
        internalFrame4 = new widget.InternalFrame();
        Scroll2 = new widget.ScrollPane();
        Tabel3 = new widget.Table();
        internalFrame5 = new widget.InternalFrame();
        Scroll3 = new widget.ScrollPane();
        Tabel4 = new widget.Table();
        internalFrame6 = new widget.InternalFrame();
        Scroll4 = new widget.ScrollPane();
        Tabel5 = new widget.Table();

        TKd.setForeground(new java.awt.Color(255, 255, 255));
        TKd.setName("TKd"); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Hitung BOR ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(53, 23));
        panelGlass5.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(90, 23));
        Tgl1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Tgl1ActionPerformed(evt);
            }
        });
        panelGlass5.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(25, 23));
        panelGlass5.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass5.add(Tgl2);

        label1.setText("Bulan :");
        label1.setName("label1"); // NOI18N
        label1.setPreferredSize(new java.awt.Dimension(53, 23));
        panelGlass5.add(label1);

        cmbBulan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " " }));
        cmbBulan.setName("cmbBulan"); // NOI18N
        panelGlass5.add(cmbBulan);

        label2.setText("Tahun :");
        label2.setName("label2"); // NOI18N
        label2.setPreferredSize(new java.awt.Dimension(53, 23));
        panelGlass5.add(label2);

        cmbTahun.setName("cmbTahun"); // NOI18N
        panelGlass5.add(cmbTahun);

        jLabel17.setText("Ruang :");
        jLabel17.setName("jLabel17"); // NOI18N
        jLabel17.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(jLabel17);

        Kamar.setEditable(false);
        Kamar.setName("Kamar"); // NOI18N
        Kamar.setPreferredSize(new java.awt.Dimension(140, 23));
        panelGlass5.add(Kamar);

        BtnSeek6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek6.setMnemonic('5');
        BtnSeek6.setToolTipText("ALt+5");
        BtnSeek6.setName("BtnSeek6"); // NOI18N
        BtnSeek6.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek6ActionPerformed(evt);
            }
        });
        panelGlass5.add(BtnSeek6);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('2');
        BtnCari.setToolTipText("Alt+2");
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
        panelGlass5.add(BtnCari);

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
        panelGlass5.add(BtnAll);

        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(10, 23));
        panelGlass5.add(jLabel7);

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
        panelGlass5.add(BtnPrint);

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
        panelGlass5.add(BtnKeluar);

        internalFrame1.add(panelGlass5, java.awt.BorderLayout.PAGE_END);

        TabRawat.setBackground(new java.awt.Color(250, 255, 245));
        TabRawat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(241, 246, 236)));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        Tabel1.setName("Tabel1"); // NOI18N
        Tabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Tabel1MouseClicked(evt);
            }
        });
        Tabel1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tabel1KeyPressed(evt);
            }
        });
        Scroll.setViewportView(Tabel1);

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Berdasar Tanggal Masuk", internalFrame2);

        internalFrame3.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll1.setName("Scroll1"); // NOI18N
        Scroll1.setOpaque(true);

        Tabel2.setName("Tabel2"); // NOI18N
        Tabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Tabel2MouseClicked(evt);
            }
        });
        Tabel2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tabel2KeyPressed(evt);
            }
        });
        Scroll1.setViewportView(Tabel2);

        internalFrame3.add(Scroll1, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Berdasar Tanggal Keluar", internalFrame3);

        internalFrame4.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame4.setBorder(null);
        internalFrame4.setName("internalFrame4"); // NOI18N
        internalFrame4.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        Tabel3.setName("Tabel3"); // NOI18N
        Tabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Tabel3MouseClicked(evt);
            }
        });
        Tabel3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tabel3KeyPressed(evt);
            }
        });
        Scroll2.setViewportView(Tabel3);

        internalFrame4.add(Scroll2, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Global", internalFrame4);

        internalFrame5.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame5.setBorder(null);
        internalFrame5.setName("internalFrame5"); // NOI18N
        internalFrame5.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setOpaque(true);

        Tabel4.setName("Tabel4"); // NOI18N
        Tabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Tabel4MouseClicked(evt);
            }
        });
        Tabel4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tabel4KeyPressed(evt);
            }
        });
        Scroll3.setViewportView(Tabel4);

        internalFrame5.add(Scroll3, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Per Ruangan / Hari", internalFrame5);

        internalFrame6.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame6.setBorder(null);
        internalFrame6.setName("internalFrame6"); // NOI18N
        internalFrame6.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll4.setName("Scroll4"); // NOI18N
        Scroll4.setOpaque(true);

        Tabel5.setName("Tabel5"); // NOI18N
        Tabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Tabel5MouseClicked(evt);
            }
        });
        Tabel5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tabel5KeyPressed(evt);
            }
        });
        Scroll4.setViewportView(Tabel5);

        internalFrame6.add(Scroll4, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Per Ruangan / Bulan", internalFrame6);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(TabRawat.getSelectedIndex()==0){
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                //TCari.requestFocus();
            }else if(tabMode.getRowCount()!=0){
                
                Map<String, Object> param = new HashMap<>();         
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem()); 
                param.put("tanggal",Tgl1.getDate());   
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                for(int r=0;r<tabMode.getRowCount();r++){ 
                    if(!Tabel1.getValueAt(r,0).toString().contains(">>")){
                        Sequel.menyimpan("temporary","'"+r+"','"+
                                        tabMode.getValueAt(r,0).toString()+"','"+
                                        tabMode.getValueAt(r,1).toString()+"','"+
                                        tabMode.getValueAt(r,2).toString()+"','"+
                                        tabMode.getValueAt(r,3).toString()+"','"+
                                        tabMode.getValueAt(r,4).toString()+"','"+
                                        tabMode.getValueAt(r,5).toString()+"','"+
                                        tabMode.getValueAt(r,6).toString()+"','"+
                                        tabMode.getValueAt(r,7).toString()+"','"+
                                        tabMode.getValueAt(r,8).toString()+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Transaksi");
                    }                    
                }
                   
                Valid.MyReportqry("rptHitungBor.jasper","report","::[ Data Hitung BOR ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
            }
        }else if(TabRawat.getSelectedIndex()==1){
            if(tabMode2.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                //TCari.requestFocus();
            }else if(tabMode2.getRowCount()!=0){
                
                Map<String, Object> param = new HashMap<>();         
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem()); 
                param.put("tanggal",Tgl2.getDate());   
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                for(int r=0;r<tabMode2.getRowCount();r++){ 
                    if(!Tabel2.getValueAt(r,0).toString().contains(">>")){
                        Sequel.menyimpan("temporary","'"+r+"','"+
                                        tabMode2.getValueAt(r,0).toString()+"','"+
                                        tabMode2.getValueAt(r,1).toString()+"','"+
                                        tabMode2.getValueAt(r,2).toString()+"','"+
                                        tabMode2.getValueAt(r,3).toString()+"','"+
                                        tabMode2.getValueAt(r,4).toString()+"','"+
                                        tabMode2.getValueAt(r,5).toString()+"','"+
                                        tabMode2.getValueAt(r,6).toString()+"','"+
                                        tabMode2.getValueAt(r,7).toString()+"','"+
                                        tabMode2.getValueAt(r,8).toString()+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Transaksi");
                    }                    
                }
                   
                Valid.MyReportqry("rptHitungBor.jasper","report","::[ Data Hitung BOR ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
            }
        }else if(TabRawat.getSelectedIndex()==2){
           if(tabMode3.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                //TCari.requestFocus();
            }else if(tabMode3.getRowCount()!=0){
                
                Map<String, Object> param = new HashMap<>();         
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem()); 
                param.put("tanggal",Tgl2.getDate());   
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                for(int r=0;r<tabMode3.getRowCount();r++){ 
                    if(!Tabel3.getValueAt(r,0).toString().contains(">>")){
                        Sequel.menyimpan("temporary","'"+r+"','"+
                                        tabMode3.getValueAt(r,0).toString()+"','"+
                                        tabMode3.getValueAt(r,1).toString()+"','"+
                                        tabMode3.getValueAt(r,2).toString()+"','"+
                                        tabMode3.getValueAt(r,3).toString()+"','"+
                                        tabMode3.getValueAt(r,4).toString()+"','"+
                                        tabMode3.getValueAt(r,5).toString()+"','"+
                                        tabMode3.getValueAt(r,6).toString()+"','"+
                                        tabMode3.getValueAt(r,7).toString()+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","Transaksi");
                    }                    
                }
                   
                Valid.MyReportqry("rptHitungBor3.jasper","report","::[ Data Hitung BOR ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
            } 
//         if(tabMode3.getRowCount()>-1){
//            Map<String, Object> param = new HashMap<>();
//            param.put("namars",akses.getnamars());
//            param.put("alamatrs",akses.getalamatrs());
//            param.put("kotars",akses.getkabupatenrs());
//            param.put("propinsirs",akses.getpropinsirs());
//            param.put("kontakrs",akses.getkontakrs());
//            param.put("emailrs",akses.getemailrs());   
//            param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem()); 
//            param.put("tanggal",Tgl2.getDate()); 
//            
//            Valid.MyReportqry("rptHitungBor2.jasper","report","::[ Data Hitung BOR ]::",
//                "SELECT " +
//"    kamar_inap.no_rawat, " +
//"    reg_periksa.no_rkm_medis, " +
//"    pasien.nm_pasien, " +
//"    reg_periksa.tgl_registrasi, " +
//"    IF(kamar_inap.tgl_keluar = ' ', CURRENT_DATE() - INTERVAL 1 DAY, kamar_inap.tgl_keluar) AS tgl_keluar, " +
//"    DATEDIFF(" +
//"        IF(kamar_inap.tgl_keluar = ' ', CURRENT_DATE() - INTERVAL 1 DAY, kamar_inap.tgl_keluar)," +
//"        reg_periksa.tgl_registrasi" +
//"    ) + 1 AS lama," +
//"    kamar_inap.stts_pulang  " +
//"FROM " +
//"    kamar_inap " +
//"    INNER JOIN reg_periksa ON kamar_inap.no_rawat = reg_periksa.no_rawat " +
//"    INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis " +
//"    INNER JOIN kamar ON kamar_inap.kd_kamar = kamar.kd_kamar " +
//"    INNER JOIN bangsal ON kamar.kd_bangsal = bangsal.kd_bangsal " +
//                       "where kamar_inap.tgl_keluar between "+Tgl1.getSelectedItem()+" and "+Tgl2.getSelectedItem()+" and kamar_inap.stts_pulang != 'Pindah Kamar' group by reg_periksa.no_rawat order by kamar_inap.tgl_keluar",param);
//         }
        }else if (TabRawat.getSelectedIndex()==3){
            if(tabMode4.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf. Tidak ada data yang bisa anda print...!!!!");
            }else if(tabMode4.getRowCount()!=0){
                
                Map<String, Object> param = new HashMap<>();         
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("tanggal", Valid.SetTgl(Tgl1.getSelectedItem()+""));
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                
                Valid.MyReportqry("rptHitungBor4.jasper","report","::[ BOR Harian Per Bangsal ]::","WITH data_kamar AS (" +
                        "    SELECT" +
                        "        kamar.kd_kamar," +
                        "        kamar.kd_bangsal," +
                        "        kamar.golkamar," +
                        "        kamar.statusdata," +
                        "        CASE " +
                        "            WHEN kamar.kd_bangsal = '9301' THEN 'ARIMBI / I'" +
                        "            WHEN kamar.kd_bangsal = '9302' THEN 'BROTOJOYO / II'" +
                        "            WHEN kamar.kd_bangsal = '9303' THEN 'CITRO ANGGODO / III'" +
                        "            WHEN kamar.kd_bangsal = '9304' THEN 'DEWARUCI / IV'" +
                        "            WHEN kamar.kd_bangsal = '9305' THEN 'ENDRO TENOYO / V'" +
                        "            WHEN kamar.kd_bangsal = '9306' THEN 'GATOTKACA / VI'" +
                        "            WHEN kamar.kd_bangsal = '9307' THEN 'HUDOWO / VII'" +
                        "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%dewasa%' THEN 'JANOKO'" +
                        "            WHEN kamar.kd_bangsal = '9310' THEN 'UPIP / KRESNA'" +
                        "            WHEN kamar.kd_bangsal = '9318' THEN 'RIPD'" +
                        "            WHEN kamar.kd_bangsal = '9316' THEN 'NAPZA'" +
                        "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%hcu%' THEN 'BISMA HCU'" +
                        "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%biasa%' THEN 'BISMA KOMORBID'" +
                        "            WHEN kamar.kd_bangsal = 'B0108' AND kamar.golkamar LIKE '%dewasa%' THEN 'BISMA STABIL PRIA'" +
                        "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%dewasa%' THEN 'SRIKANDI'" +
                        "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%isolasi%' THEN 'SRIKANDI ISOLASI'" +
                        "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%forensik%' THEN 'JANOKO PSIKIATRI FORENSIK'" +
                        "            WHEN kamar.kd_bangsal = '9319' THEN 'RAMA SINTA IBU'" +
                        "            WHEN kamar.kd_bangsal = '9327' THEN 'RAMA SINTA ISOLASI'" +
                        "            WHEN kamar.kd_bangsal = '9321' THEN 'RAMA SINTA PERINATOLOGI'" +
                        "            WHEN kamar.kd_bangsal = '9317' AND (kamar.golkamar LIKE '%dewasa%' OR kamar.golkamar LIKE '%anak%') THEN 'YUDISTIRA'" +
                        "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%isolasi%' THEN 'YUDISTIRA ISOLASI'" +
                        "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%HCU%' THEN 'YUDISTIRA HCU'" +
                        "            WHEN kamar.kd_bangsal = '9326' THEN 'ICU/PICU/NICU'" +
                        "            ELSE ''" +
                        "        END AS nama_ruang," +
                        "        CASE " +
                        "            WHEN kamar.kd_bangsal = '9301' THEN 1" +
                        "            WHEN kamar.kd_bangsal = '9302' THEN 2" +
                        "            WHEN kamar.kd_bangsal = '9303' THEN 3" +
                        "            WHEN kamar.kd_bangsal = '9304' THEN 4" +
                        "            WHEN kamar.kd_bangsal = '9305' THEN 5" +
                        "            WHEN kamar.kd_bangsal = '9306' THEN 6" +
                        "            WHEN kamar.kd_bangsal = '9307' THEN 7" +
                        "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%dewasa%' THEN 8" +
                        "            WHEN kamar.kd_bangsal = '9310' THEN 9" +
                        "            WHEN kamar.kd_bangsal = '9318' THEN 10" +
                        "            WHEN kamar.kd_bangsal = '9316' THEN 11" +
                        "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%hcu%' THEN 12" +
                        "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%biasa%' THEN 13" +
                        "            WHEN kamar.kd_bangsal = 'B0108' AND kamar.golkamar LIKE '%dewasa%' THEN 14" +
                        "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%dewasa%' THEN 15" +
                        "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%isolasi%' THEN 16" +
                        "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%forensik%' THEN 17" +
                        "            WHEN kamar.kd_bangsal = '9319' THEN 18" +
                        "            WHEN kamar.kd_bangsal = '9327' THEN 19" +
                        "            WHEN kamar.kd_bangsal = '9321' THEN 20" +
                        "            WHEN kamar.kd_bangsal = '9317' AND (kamar.golkamar LIKE '%dewasa%' OR kamar.golkamar LIKE '%anak%') THEN 21 " +
                        "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%isolasi%' THEN 22 " +
                        "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%HCU%' THEN 23 " +
                        "            WHEN kamar.kd_bangsal = '9326' THEN 24 " +
                        "            ELSE 99 " +
                        "        END AS urut " +
                        "    FROM kamar), " +
                        "kamar_terisi AS (" +
                        "    SELECT DISTINCT ki.kd_kamar " +
                        "    FROM kamar_inap ki " +
                        "    WHERE ki.tgl_masuk <= '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' " +
                        "      AND (ki.tgl_keluar IS NULL OR ki.tgl_keluar = '0000-00-00' OR ki.tgl_keluar >= '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"')) " +
                        "SELECT" +
                        "    dk.nama_ruang," +
                        "    COUNT(dk.kd_kamar) AS ketersediaan, " +
                        "    COUNT(kt.kd_kamar) AS terisi, " +
                        "dk.urut, "+
                        "CASE " +
                        "        WHEN dk.urut BETWEEN 1 AND 16 THEN 'A. PSIKIATRI' " +
                        "        WHEN dk.urut = 17 THEN 'B. PSIKIATRI FORENSIK' " +
                        "        WHEN dk.urut BETWEEN 18 AND 24 THEN 'C. NON PSIKIATRI' " +
                        "        ELSE 'LAINNYA' " +
                        "    END AS kategori_ruang "+
                        "FROM data_kamar dk " +
                        "INNER JOIN bangsal b ON b.kd_bangsal = dk.kd_bangsal " +
                        "LEFT JOIN kamar_terisi kt ON kt.kd_kamar = dk.kd_kamar " +
                        "WHERE dk.statusdata = '1' " +
                        "GROUP BY dk.nama_ruang, dk.urut " +
                        "ORDER BY dk.urut;",param);
            } 
        }else if (TabRawat.getSelectedIndex()==4) {
            if(tabMode5.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf. Tidak ada data yang bisa anda print...!!!!");
            }else if(tabMode5.getRowCount()!=0){
                
                Map<String, Object> param = new HashMap<>();         
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("bulan", cmbBulan.getSelectedItem().toString());
                param.put("tahun", cmbTahun.getSelectedItem().toString());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                
                Valid.MyReportqry("rptHitungBor5.jasper","report","::[ BOR Bulanan Per Bangsal ]::","WITH RECURSIVE tanggal_bulan AS (  \n" +
"                SELECT DATE_FORMAT('"+tglAwal+"', '%Y-%m-01') AS tgl  \n" +
"                UNION ALL  \n" +
"                SELECT DATE_ADD(tgl, INTERVAL 1 DAY)  \n" +
"                FROM tanggal_bulan  \n" +
"                WHERE tgl < LAST_DAY('"+tglAwal+"')  \n" +
"            ),  \n" +
"            data_kamar AS (  \n" +
"                SELECT kamar.kd_kamar, kamar.kd_bangsal, kamar.golkamar, kamar.statusdata,  \n" +
"                    CASE  \n" +
"                        WHEN kamar.kd_bangsal = '9301' THEN 'ARIMBI / I'  \n" +
"                        WHEN kamar.kd_bangsal = '9302' THEN 'BROTOJOYO / II'  \n" +
"                        WHEN kamar.kd_bangsal = '9303' THEN 'CITRO ANGGODO / III'  \n" +
"                        WHEN kamar.kd_bangsal = '9304' THEN 'DEWARUCI / IV'  \n" +
"                        WHEN kamar.kd_bangsal = '9305' THEN 'ENDRO TENOYO / V'  \n" +
"                        WHEN kamar.kd_bangsal = '9306' THEN 'GATOTKACA / VI'  \n" +
"                        WHEN kamar.kd_bangsal = '9307' THEN 'HUDOWO / VII'  \n" +
"                        WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%dewasa%' THEN 'JANOKO'  \n" +
"                        WHEN kamar.kd_bangsal = '9310' THEN 'UPIP / KRESNA'  \n" +
"                        WHEN kamar.kd_bangsal = '9318' THEN 'RIPD'  \n" +
"                        WHEN kamar.kd_bangsal = '9316' THEN 'NAPZA'  \n" +
"                        WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%hcu%' THEN 'BISMA HCU'  \n" +
"                        WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%biasa%' THEN 'BISMA KOMORBID'  \n" +
"                        WHEN kamar.kd_bangsal = 'B0108' AND kamar.golkamar LIKE '%dewasa%' THEN 'BISMA STABIL PRIA'  \n" +
"                        WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%dewasa%' THEN 'SRIKANDI'  \n" +
"                        WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%isolasi%' THEN 'SRIKANDI ISOLASI'  \n" +
"                        WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%forensik%' THEN 'JANOKO PSIKIATRI FORENSIK'  \n" +
"                        WHEN kamar.kd_bangsal = '9319' THEN 'RAMA SINTA IBU'  \n" +
"                        WHEN kamar.kd_bangsal = '9327' THEN 'RAMA SINTA ISOLASI'  \n" +
"                        WHEN kamar.kd_bangsal = '9321' THEN 'RAMA SINTA PERINATOLOGI'  \n" +
"                        WHEN kamar.kd_bangsal = '9317' AND (kamar.golkamar LIKE '%dewasa%' OR kamar.golkamar LIKE '%anak%') THEN 'YUDISTIRA'  \n" +
"                        WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%isolasi%' THEN 'YUDISTIRA ISOLASI'  \n" +
"                        WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%HCU%' THEN 'YUDISTIRA HCU'  \n" +
"                        WHEN kamar.kd_bangsal = '9326' THEN 'ICU/PICU/NICU'  \n" +
"                        ELSE ''  \n" +
"                    END AS nama_ruang,  \n" +
"                    CASE  \n" +
"                        WHEN kamar.kd_bangsal = '9301' THEN 1  \n" +
"                        WHEN kamar.kd_bangsal = '9302' THEN 2  \n" +
"                        WHEN kamar.kd_bangsal = '9303' THEN 3  \n" +
"                        WHEN kamar.kd_bangsal = '9304' THEN 4  \n" +
"                        WHEN kamar.kd_bangsal = '9305' THEN 5  \n" +
"                        WHEN kamar.kd_bangsal = '9306' THEN 6  \n" +
"                        WHEN kamar.kd_bangsal = '9307' THEN 7  \n" +
"                        WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%dewasa%' THEN 8  \n" +
"                        WHEN kamar.kd_bangsal = '9310' THEN 9  \n" +
"                        WHEN kamar.kd_bangsal = '9318' THEN 10  \n" +
"                        WHEN kamar.kd_bangsal = '9316' THEN 11  \n" +
"                        WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%hcu%' THEN 12  \n" +
"                        WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%biasa%' THEN 13  \n" +
"                        WHEN kamar.kd_bangsal = 'B0108' AND kamar.golkamar LIKE '%dewasa%' THEN 14  \n" +
"                        WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%dewasa%' THEN 15  \n" +
"                        WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%isolasi%' THEN 16  \n" +
"                        WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%forensik%' THEN 17  \n" +
"                        WHEN kamar.kd_bangsal = '9319' THEN 18  \n" +
"                        WHEN kamar.kd_bangsal = '9327' THEN 19  \n" +
"                        WHEN kamar.kd_bangsal = '9321' THEN 20  \n" +
"                        WHEN kamar.kd_bangsal = '9317' AND (kamar.golkamar LIKE '%dewasa%' OR kamar.golkamar LIKE '%anak%') THEN 21  \n" +
"                        WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%isolasi%' THEN 22  \n" +
"                        WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%HCU%' THEN 23  \n" +
"                        WHEN kamar.kd_bangsal = '9326' THEN 24  \n" +
"                        ELSE 99  \n" +
"                    END AS urut  \n" +
"                FROM kamar  \n" +
"                WHERE kamar.statusdata='1'  \n" +
"            ),  \n" +
"\n" +
"            bor_harian AS (  \n" +
"                SELECT  \n" +
"                    tb.tgl,  \n" +
"                    dk.nama_ruang,  \n" +
"                    dk.urut,  \n" +
"                    COUNT(DISTINCT dk.kd_kamar) AS bed,  \n" +
"                    COUNT(DISTINCT ki.kd_kamar) AS terisi,  \n" +
"                    ROUND((COUNT(DISTINCT ki.kd_kamar) / COUNT(DISTINCT dk.kd_kamar)) * 100, 2) AS bor  \n" +
"                FROM tanggal_bulan tb  \n" +
"                JOIN data_kamar dk ON 1=1  \n" +
"                LEFT JOIN kamar_inap ki ON ki.kd_kamar = dk.kd_kamar  \n" +
"                   AND ki.tgl_masuk <= tb.tgl  \n" +
"                   AND (ki.tgl_keluar IS NULL OR ki.tgl_keluar = '0000-00-00' OR ki.tgl_keluar >= tb.tgl)  \n" +
"                GROUP BY tb.tgl, dk.nama_ruang, dk.urut  \n" +
"            )  \n" +
"            SELECT  \n" +
"                nama_ruang, urut,  \n" +
"                MAX(CASE WHEN DAY(tgl)=1 THEN bor END) AS bor_1,  \n" +
"                MAX(CASE WHEN DAY(tgl)=2 THEN bor END) AS bor_2,  \n" +
"                MAX(CASE WHEN DAY(tgl)=3 THEN bor END) AS bor_3,  \n" +
"                MAX(CASE WHEN DAY(tgl)=4 THEN bor END) AS bor_4,  \n" +
"                MAX(CASE WHEN DAY(tgl)=5 THEN bor END) AS bor_5,  \n" +
"                MAX(CASE WHEN DAY(tgl)=6 THEN bor END) AS bor_6,  \n" +
"                MAX(CASE WHEN DAY(tgl)=7 THEN bor END) AS bor_7,  \n" +
"                MAX(CASE WHEN DAY(tgl)=8 THEN bor END) AS bor_8,  \n" +
"                MAX(CASE WHEN DAY(tgl)=9 THEN bor END) AS bor_9,  \n" +
"                MAX(CASE WHEN DAY(tgl)=10 THEN bor END) AS bor_10,  \n" +
"                MAX(CASE WHEN DAY(tgl)=11 THEN bor END) AS bor_11,  \n" +
"                MAX(CASE WHEN DAY(tgl)=12 THEN bor END) AS bor_12,  \n" +
"                MAX(CASE WHEN DAY(tgl)=13 THEN bor END) AS bor_13,  \n" +
"                MAX(CASE WHEN DAY(tgl)=14 THEN bor END) AS bor_14,  \n" +
"                MAX(CASE WHEN DAY(tgl)=15 THEN bor END) AS bor_15,  \n" +
"                MAX(CASE WHEN DAY(tgl)=16 THEN bor END) AS bor_16,  \n" +
"                MAX(CASE WHEN DAY(tgl)=17 THEN bor END) AS bor_17,  \n" +
"                MAX(CASE WHEN DAY(tgl)=18 THEN bor END) AS bor_18,  \n" +
"                MAX(CASE WHEN DAY(tgl)=19 THEN bor END) AS bor_19,  \n" +
"                MAX(CASE WHEN DAY(tgl)=20 THEN bor END) AS bor_20,  \n" +
"                MAX(CASE WHEN DAY(tgl)=21 THEN bor END) AS bor_21,  \n" +
"                MAX(CASE WHEN DAY(tgl)=22 THEN bor END) AS bor_22,  \n" +
"                MAX(CASE WHEN DAY(tgl)=23 THEN bor END) AS bor_23,  \n" +
"                MAX(CASE WHEN DAY(tgl)=24 THEN bor END) AS bor_24,  \n" +
"                MAX(CASE WHEN DAY(tgl)=25 THEN bor END) AS bor_25,  \n" +
"                MAX(CASE WHEN DAY(tgl)=26 THEN bor END) AS bor_26,  \n" +
"                MAX(CASE WHEN DAY(tgl)=27 THEN bor END) AS bor_27,  \n" +
"                MAX(CASE WHEN DAY(tgl)=28 THEN bor END) AS bor_28,  \n" +
"                MAX(CASE WHEN DAY(tgl)=29 THEN bor END) AS bor_29,  \n" +
"                MAX(CASE WHEN DAY(tgl)=30 THEN bor END) AS bor_30,  \n" +
"                MAX(CASE WHEN DAY(tgl)=31 THEN bor END) AS bor_31,  \n" +
"                CONCAT(FORMAT(ROUND(AVG(bor),2),2), ' %') AS total_bor_bulan, \n" +
"                        CASE  \n" +
"                                WHEN urut BETWEEN 1 AND 16 THEN 'A. PSIKIATRI'  \n" +
"                                WHEN urut = 17 THEN 'B. PSIKIATRI FORENSIK'  \n" +
"                                WHEN urut BETWEEN 18 AND 24 THEN 'C. NON PSIKIATRI'  \n" +
"                                ELSE 'LAINNYA'  \n" +
"                            END AS kategori_ruang \n" +
"            FROM bor_harian  \n" +
"            GROUP BY nama_ruang, urut  \n" +
"            ORDER BY urut;",param);
            }
        }
            
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            //Valid.pindah(evt, BtnHapus, BtnAll);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnKeluar,TKd);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void Tabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Tabel1MouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_Tabel1MouseClicked

    private void Tabel1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tabel1KeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_Tabel1KeyPressed

private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
    if(TabRawat.getSelectedIndex()==0){
        tampil();
    }else if(TabRawat.getSelectedIndex()==1){
        tampil2();
    }else if(TabRawat.getSelectedIndex()==2){
        tampil3();
    }else if(TabRawat.getSelectedIndex()==3){
        tampil5();
    }else if(TabRawat.getSelectedIndex()==4){
        tampil6();
    }
}//GEN-LAST:event_BtnCariActionPerformed

private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            tampil();
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            Valid.pindah(evt, TKd, BtnPrint);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tampil();
    }//GEN-LAST:event_formWindowOpened

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==0){
            klikTab1();
        }else if(TabRawat.getSelectedIndex()==1){
            klikTab2();
        }else if(TabRawat.getSelectedIndex()==2){
            klikTab3();
        }else if(TabRawat.getSelectedIndex()==3){
            klikTab4();
        }else if(TabRawat.getSelectedIndex()==4){
            klikTab5();
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void Tabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Tabel2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_Tabel2MouseClicked

    private void Tabel2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tabel2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tabel2KeyPressed

    private void BtnSeek6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek6ActionPerformed
        ruang.isCek();
        ruang.emptTeks();
        ruang.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        ruang.setLocationRelativeTo(internalFrame1);
        ruang.setVisible(true);
    }//GEN-LAST:event_BtnSeek6ActionPerformed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        Kamar.setText("");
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
            Valid.pindah(evt, BtnCari, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void Tabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Tabel3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_Tabel3MouseClicked

    private void Tabel3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tabel3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tabel3KeyPressed

    private void Tgl1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tgl1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tgl1ActionPerformed

    private void Tabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Tabel4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_Tabel4MouseClicked

    private void Tabel4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tabel4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tabel4KeyPressed

    private void Tabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Tabel5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_Tabel5MouseClicked

    private void Tabel5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tabel5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tabel5KeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgHitungBOR dialog = new DlgHitungBOR(new javax.swing.JFrame(), true);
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
    private widget.Button BtnSeek6;
    private widget.TextBox Kamar;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll1;
    private widget.ScrollPane Scroll2;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.TextBox TKd;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Table Tabel1;
    private widget.Table Tabel2;
    private widget.Table Tabel3;
    private widget.Table Tabel4;
    private widget.Table Tabel5;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.ComboBox cmbBulan;
    private widget.ComboBox cmbTahun;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame4;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame6;
    private widget.Label jLabel17;
    private widget.Label jLabel7;
    private widget.Label label1;
    private widget.Label label11;
    private widget.Label label18;
    private widget.Label label2;
    private widget.panelisi panelGlass5;
    // End of variables declaration//GEN-END:variables

    public void tampil(){        
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode);   
            
            ps=koneksi.prepareStatement(
                       "select kamar_inap.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,concat(kamar_inap.kd_kamar,' ',bangsal.nm_bangsal) as kamar," +
                       "kamar_inap.tgl_masuk,if(kamar_inap.tgl_keluar='0000-00-00',current_date(),kamar_inap.tgl_keluar) as tgl_keluar,kamar_inap.lama,kamar_inap.stts_pulang "+
                       "from kamar_inap inner join reg_periksa inner join pasien inner join kamar inner join bangsal " +
                       "on kamar_inap.no_rawat=reg_periksa.no_rawat and reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                       "and kamar_inap.kd_kamar=kamar.kd_kamar and kamar.kd_bangsal=bangsal.kd_bangsal  " +
                       "where kamar_inap.tgl_masuk between ? and ? "+(Kamar.getText().equals("")?"":"and bangsal.nm_bangsal=?")+" order by kamar_inap.tgl_masuk");  
            
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                if(!Kamar.getText().equals("")){
                    ps.setString(3,Kamar.getText().trim());
                }
                rs=ps.executeQuery();
                i=1;  
                hari=0;
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        i,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getString("kamar"),rs.getString("tgl_masuk"),rs.getString("tgl_keluar"),
                        rs.getString("lama"),rs.getString("stts_pulang")
                    });
                    hari=hari+rs.getDouble("lama");
                    i++;
                }
                if(hari>0){
                    kamar=Sequel.cariInteger("select count(*) from kamar where statusdata='1'");
                    jumlahhari=Sequel.cariInteger("select (to_days('"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"')-to_days('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"'))")+1;
                    tabMode.addRow(new Object[]{"","","","Jumlah Hari Perawatan",":","","",hari,""});
                    tabMode.addRow(new Object[]{"","","","Jumlah Kamar",":","","",kamar,""});
                    tabMode.addRow(new Object[]{"","","","Jumlah Hari Dalam Periode",":","","",jumlahhari,""});
                    tabMode.addRow(new Object[]{"","","","Perhitungan BOR ",": ("+hari+"/("+kamar+" X "+jumlahhari+")) X 100%","","",Valid.SetAngka4((hari/(kamar*jumlahhari))*100)+" %",""});
                }                    
            } catch (Exception e) {
                System.out.println("laporan.DlgHitungBOR.tampil() : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil2(){        
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode2);   
            
            ps=koneksi.prepareStatement(
                       "select kamar_inap.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,concat(kamar_inap.kd_kamar,' ',bangsal.nm_bangsal) as kamar," +
                       "kamar_inap.tgl_masuk,if(kamar_inap.tgl_keluar='0000-00-00',current_date(),kamar_inap.tgl_keluar) as tgl_keluar,kamar_inap.lama,kamar_inap.stts_pulang "+
                       "from kamar_inap inner join reg_periksa inner join pasien inner join kamar inner join bangsal " +
                       "on kamar_inap.no_rawat=reg_periksa.no_rawat and reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                       "and kamar_inap.kd_kamar=kamar.kd_kamar and kamar.kd_bangsal=bangsal.kd_bangsal  " +
                       "where kamar_inap.tgl_keluar between ? and ? "+(Kamar.getText().equals("")?"":"and bangsal.nm_bangsal=?")+" order by kamar_inap.tgl_keluar");  
            
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                if(!Kamar.getText().equals("")){
                    ps.setString(3,Kamar.getText().trim());
                }
                rs=ps.executeQuery();
                i=1;  
                hari=0;
                while(rs.next()){
                    tabMode2.addRow(new Object[]{
                        i,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getString("kamar"),rs.getString("tgl_masuk"),rs.getString("tgl_keluar"),
                        rs.getString("lama"),rs.getString("stts_pulang")
                    });
                    hari=hari+rs.getDouble("lama");
                    i++;
                }
                if(hari>0){
                    kamar=Sequel.cariInteger("select count(*) from kamar  where statusdata='1'");
                    jumlahhari=Sequel.cariInteger("select (to_days('"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"')-to_days('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"'))")+1;
                    tabMode2.addRow(new Object[]{"","","","Jumlah Hari Perawatan",":","","",hari,""});
                    tabMode2.addRow(new Object[]{"","","","Jumlah Kamar",":","","",kamar,""});
                    tabMode2.addRow(new Object[]{"","","","Jumlah Hari Dalam Periode",":","","",jumlahhari,""});
                    tabMode2.addRow(new Object[]{"","","","Perhitungan BOR ",": ("+hari+"/("+kamar+" X "+jumlahhari+")) X 100%","","",Valid.SetAngka4((hari/(kamar*jumlahhari))*100)+" %",""});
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
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil3(){        
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode3);   
            
            ps=koneksi.prepareStatement(
                       "SELECT " +
                        "    kamar_inap.no_rawat, " +
                        "    reg_periksa.no_rkm_medis, " +
                        "    pasien.nm_pasien, " +
                        "    reg_periksa.tgl_registrasi, " +
                        "    IF(kamar_inap.tgl_keluar = ' ', CURRENT_DATE() - INTERVAL 1 DAY, kamar_inap.tgl_keluar) AS tgl_keluar, " +
                        "    DATEDIFF(" +
                        "        IF(kamar_inap.tgl_keluar = ' ', CURRENT_DATE() - INTERVAL 1 DAY, kamar_inap.tgl_keluar)," +
                        "        reg_periksa.tgl_registrasi" +
                        "    ) + 1 AS lama," +
                        "    kamar_inap.stts_pulang  " +
                        "FROM " +
                        "    kamar_inap " +
                        "    INNER JOIN reg_periksa ON kamar_inap.no_rawat = reg_periksa.no_rawat " +
                        "    INNER JOIN pasien ON reg_periksa.no_rkm_medis = pasien.no_rkm_medis " +
                        "    INNER JOIN kamar ON kamar_inap.kd_kamar = kamar.kd_kamar " +
                        "    INNER JOIN bangsal ON kamar.kd_bangsal = bangsal.kd_bangsal " +
                       "where kamar_inap.tgl_keluar between ? and ? and kamar_inap.stts_pulang != 'Pindah Kamar' group by reg_periksa.no_rawat order by kamar_inap.tgl_keluar");  
            
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                rs=ps.executeQuery();
                i=1;  
                hari=0;
                while(rs.next()){
                    tabMode3.addRow(new Object[]{
                        i,rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getString("tgl_registrasi"),rs.getString("tgl_keluar"),
                        rs.getString("lama"),rs.getString("stts_pulang")
                    });
                    hari=hari+rs.getDouble("lama");
                    i++;
                }
                if(hari>0){
                    kamar=Sequel.cariInteger("select count(*) from kamar  where statusdata='1'");
                    jumlahhari=Sequel.cariInteger("select (to_days('"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"')-to_days('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"'))")+1;
                    tabMode3.addRow(new Object[]{"","","","Jumlah Hari Perawatan",":","",hari,"",""});
                    tabMode3.addRow(new Object[]{"","","","Jumlah Kamar",":","",kamar,"",""});
                    tabMode3.addRow(new Object[]{"","","","Jumlah Hari Dalam Periode",":","",jumlahhari,"",""});
                    tabMode3.addRow(new Object[]{"","","","Perhitungan BOR ",": ("+hari+"/("+kamar+" X "+jumlahhari+")) X 100%","",Valid.SetAngka4((hari/(kamar*jumlahhari))*100)+" %","",""});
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
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    private void tampil5(){
        try{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode4);
            
            ps=koneksi.prepareStatement("WITH data_kamar AS (" +
                        "    SELECT" +
                        "        kamar.kd_kamar," +
                        "        kamar.kd_bangsal," +
                        "        kamar.golkamar," +
                        "        kamar.statusdata," +
                        "        CASE " +
                        "            WHEN kamar.kd_bangsal = '9301' THEN 'ARIMBI / I'" +
                        "            WHEN kamar.kd_bangsal = '9302' THEN 'BROTOJOYO / II'" +
                        "            WHEN kamar.kd_bangsal = '9303' THEN 'CITRO ANGGODO / III'" +
                        "            WHEN kamar.kd_bangsal = '9304' THEN 'DEWARUCI / IV'" +
                        "            WHEN kamar.kd_bangsal = '9305' THEN 'ENDRO TENOYO / V'" +
                        "            WHEN kamar.kd_bangsal = '9306' THEN 'GATOTKACA / VI'" +
                        "            WHEN kamar.kd_bangsal = '9307' THEN 'HUDOWO / VII'" +
                        "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%dewasa%' THEN 'JANOKO'" +
                        "            WHEN kamar.kd_bangsal = '9310' THEN 'UPIP / KRESNA'" +
                        "            WHEN kamar.kd_bangsal = '9318' THEN 'RIPD'" +
                        "            WHEN kamar.kd_bangsal = '9316' THEN 'NAPZA'" +
                        "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%hcu%' THEN 'BISMA HCU'" +
                        "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%biasa%' THEN 'BISMA KOMORBID'" +
                        "            WHEN kamar.kd_bangsal = 'B0108' AND kamar.golkamar LIKE '%dewasa%' THEN 'BISMA STABIL PRIA'" +
                        "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%dewasa%' THEN 'SRIKANDI'" +
                        "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%isolasi%' THEN 'SRIKANDI ISOLASI'" +
                        "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%forensik%' THEN 'JANOKO PSIKIATRI FORENSIK'" +
                        "            WHEN kamar.kd_bangsal = '9319' THEN 'RAMA SINTA IBU'" +
                        "            WHEN kamar.kd_bangsal = '9327' THEN 'RAMA SINTA ISOLASI'" +
                        "            WHEN kamar.kd_bangsal = '9321' THEN 'RAMA SINTA PERINATOLOGI'" +
                        "            WHEN kamar.kd_bangsal = '9317' AND (kamar.golkamar LIKE '%dewasa%' OR kamar.golkamar LIKE '%anak%') THEN 'YUDISTIRA'" +
                        "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%isolasi%' THEN 'YUDISTIRA ISOLASI'" +
                        "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%HCU%' THEN 'YUDISTIRA HCU'" +
                        "            WHEN kamar.kd_bangsal = '9326' THEN 'ICU/PICU/NICU'" +
                        "            ELSE ''" +
                        "        END AS nama_ruang," +
                        "        CASE " +
                        "            WHEN kamar.kd_bangsal = '9301' THEN 1" +
                        "            WHEN kamar.kd_bangsal = '9302' THEN 2" +
                        "            WHEN kamar.kd_bangsal = '9303' THEN 3" +
                        "            WHEN kamar.kd_bangsal = '9304' THEN 4" +
                        "            WHEN kamar.kd_bangsal = '9305' THEN 5" +
                        "            WHEN kamar.kd_bangsal = '9306' THEN 6" +
                        "            WHEN kamar.kd_bangsal = '9307' THEN 7" +
                        "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%dewasa%' THEN 8" +
                        "            WHEN kamar.kd_bangsal = '9310' THEN 9" +
                        "            WHEN kamar.kd_bangsal = '9318' THEN 10" +
                        "            WHEN kamar.kd_bangsal = '9316' THEN 11" +
                        "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%hcu%' THEN 12" +
                        "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%biasa%' THEN 13" +
                        "            WHEN kamar.kd_bangsal = 'B0108' AND kamar.golkamar LIKE '%dewasa%' THEN 14" +
                        "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%dewasa%' THEN 15" +
                        "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%isolasi%' THEN 16" +
                        "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%forensik%' THEN 17" +
                        "            WHEN kamar.kd_bangsal = '9319' THEN 18" +
                        "            WHEN kamar.kd_bangsal = '9327' THEN 19" +
                        "            WHEN kamar.kd_bangsal = '9321' THEN 20" +
                        "            WHEN kamar.kd_bangsal = '9317' AND (kamar.golkamar LIKE '%dewasa%' OR kamar.golkamar LIKE '%anak%') THEN 21 " +
                        "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%isolasi%' THEN 22 " +
                        "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%HCU%' THEN 23 " +
                        "            WHEN kamar.kd_bangsal = '9326' THEN 24 " +
                        "            ELSE 99 " +
                        "        END AS urut " +
                        "    FROM kamar), " +
                        "kamar_terisi AS (" +
                        "    SELECT DISTINCT ki.kd_kamar " +
                        "    FROM kamar_inap ki " +
                        "    WHERE ki.tgl_masuk <= ? " +
                        "      AND (ki.tgl_keluar IS NULL OR ki.tgl_keluar = '0000-00-00' OR ki.tgl_keluar >= ?)) " +
                        "SELECT" +
                        "    ? AS tanggal," +
                        "    dk.nama_ruang," +
                        "    COUNT(dk.kd_kamar) AS ketersediaan, " +
                        "    COUNT(kt.kd_kamar) AS terisi, " +
                        "dk.urut, "+
                        "CASE " +
                        "        WHEN dk.urut BETWEEN 1 AND 16 THEN 'A. PSIKIATRI' " +
                        "        WHEN dk.urut = 17 THEN 'B. PSIKIATRI FORENSIK' " +
                        "        WHEN dk.urut BETWEEN 18 AND 24 THEN 'C. NON PSIKIATRI' " +
                        "        ELSE 'LAINNYA' " +
                        "    END AS kategori_ruang "+
                        "FROM data_kamar dk " +
                        "INNER JOIN bangsal b ON b.kd_bangsal = dk.kd_bangsal " +
                        "LEFT JOIN kamar_terisi kt ON kt.kd_kamar = dk.kd_kamar " +
                        "WHERE dk.statusdata = '1' " +
                        "GROUP BY dk.nama_ruang, dk.urut " +
                        "ORDER BY dk.urut;");
            
            try {
                totalBed = 0;
                totalTerisi = 0;
                totalBor = 0;
    
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                rs=ps.executeQuery();
                i=1;
                while(rs.next()){
                   
                    double bor = (rs.getDouble("terisi") / (rs.getDouble("ketersediaan") * 1)) * 100;
                    String borFormat = String.format("%.2f", bor);
                    
                    tabMode4.addRow(new Object[]{
                        i,rs.getString("nama_ruang"),rs.getString("ketersediaan"),rs.getString("terisi"),borFormat+" %"
                    });
                    totalBed += rs.getInt("ketersediaan");
                    totalTerisi += rs.getInt("terisi");

                    i++;
                }

                if(totalBed > 0){
                    totalBor = ((double) totalTerisi / totalBed) * 100;
                    totalBorFormat = String.format("%.2f", totalBor);
                } else {
                    totalBorFormat = "0.00";
                }

                if(i > 1){
                    tabMode4.addRow(new Object[]{"","Jumlah ", totalBed, totalTerisi, totalBorFormat + " %"});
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
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notif : "+e);
        }
    }
    
    
    private void tampil6() {
    try {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        Valid.tabelKosong(tabMode5);

        String bulan = cmbBulan.getSelectedItem().toString(); // contoh: "04"
        String tahun = cmbTahun.getSelectedItem().toString(); // contoh: "2026"

        tglAwal = tahun + "-" + bulan + "-01";

        ps = koneksi.prepareStatement(
            "WITH RECURSIVE tanggal_bulan AS ( " +
            "    SELECT DATE_FORMAT(?, '%Y-%m-01') AS tgl " +
            "    UNION ALL " +
            "    SELECT DATE_ADD(tgl, INTERVAL 1 DAY) " +
            "    FROM tanggal_bulan " +
            "    WHERE tgl < LAST_DAY(?) " +
            "), " +
            "data_kamar AS ( " +
            "    SELECT kamar.kd_kamar, kamar.kd_bangsal, kamar.golkamar, kamar.statusdata, " +
            "        CASE " +
            "            WHEN kamar.kd_bangsal = '9301' THEN 'ARIMBI / I' " +
            "            WHEN kamar.kd_bangsal = '9302' THEN 'BROTOJOYO / II' " +
            "            WHEN kamar.kd_bangsal = '9303' THEN 'CITRO ANGGODO / III' " +
            "            WHEN kamar.kd_bangsal = '9304' THEN 'DEWARUCI / IV' " +
            "            WHEN kamar.kd_bangsal = '9305' THEN 'ENDRO TENOYO / V' " +
            "            WHEN kamar.kd_bangsal = '9306' THEN 'GATOTKACA / VI' " +
            "            WHEN kamar.kd_bangsal = '9307' THEN 'HUDOWO / VII' " +
            "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%dewasa%' THEN 'JANOKO' " +
            "            WHEN kamar.kd_bangsal = '9310' THEN 'UPIP / KRESNA' " +
            "            WHEN kamar.kd_bangsal = '9318' THEN 'RIPD' " +
            "            WHEN kamar.kd_bangsal = '9316' THEN 'NAPZA' " +
            "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%hcu%' THEN 'BISMA HCU' " +
            "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%biasa%' THEN 'BISMA KOMORBID' " +
            "            WHEN kamar.kd_bangsal = 'B0108' AND kamar.golkamar LIKE '%dewasa%' THEN 'BISMA STABIL PRIA' " +
            "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%dewasa%' THEN 'SRIKANDI' " +
            "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%isolasi%' THEN 'SRIKANDI ISOLASI' " +
            "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%forensik%' THEN 'JANOKO PSIKIATRI FORENSIK' " +
            "            WHEN kamar.kd_bangsal = '9319' THEN 'RAMA SINTA IBU' " +
            "            WHEN kamar.kd_bangsal = '9327' THEN 'RAMA SINTA ISOLASI' " +
            "            WHEN kamar.kd_bangsal = '9321' THEN 'RAMA SINTA PERINATOLOGI' " +
            "            WHEN kamar.kd_bangsal = '9317' AND (kamar.golkamar LIKE '%dewasa%' OR kamar.golkamar LIKE '%anak%') THEN 'YUDISTIRA' " +
            "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%isolasi%' THEN 'YUDISTIRA ISOLASI' " +
            "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%HCU%' THEN 'YUDISTIRA HCU' " +
            "            WHEN kamar.kd_bangsal = '9326' THEN 'ICU/PICU/NICU' " +
            "            ELSE '' " +
            "        END AS nama_ruang, " +
            "        CASE " +
            "            WHEN kamar.kd_bangsal = '9301' THEN 1 " +
            "            WHEN kamar.kd_bangsal = '9302' THEN 2 " +
            "            WHEN kamar.kd_bangsal = '9303' THEN 3 " +
            "            WHEN kamar.kd_bangsal = '9304' THEN 4 " +
            "            WHEN kamar.kd_bangsal = '9305' THEN 5 " +
            "            WHEN kamar.kd_bangsal = '9306' THEN 6 " +
            "            WHEN kamar.kd_bangsal = '9307' THEN 7 " +
            "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%dewasa%' THEN 8 " +
            "            WHEN kamar.kd_bangsal = '9310' THEN 9 " +
            "            WHEN kamar.kd_bangsal = '9318' THEN 10 " +
            "            WHEN kamar.kd_bangsal = '9316' THEN 11 " +
            "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%hcu%' THEN 12 " +
            "            WHEN kamar.kd_bangsal = '9345' AND kamar.golkamar LIKE '%biasa%' THEN 13 " +
            "            WHEN kamar.kd_bangsal = 'B0108' AND kamar.golkamar LIKE '%dewasa%' THEN 14 " +
            "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%dewasa%' THEN 15 " +
            "            WHEN kamar.kd_bangsal = '9346' AND kamar.golkamar LIKE '%isolasi%' THEN 16 " +
            "            WHEN kamar.kd_bangsal = '9309' AND kamar.golkamar LIKE '%forensik%' THEN 17 " +
            "            WHEN kamar.kd_bangsal = '9319' THEN 18 " +
            "            WHEN kamar.kd_bangsal = '9327' THEN 19 " +
            "            WHEN kamar.kd_bangsal = '9321' THEN 20 " +
            "            WHEN kamar.kd_bangsal = '9317' AND (kamar.golkamar LIKE '%dewasa%' OR kamar.golkamar LIKE '%anak%') THEN 21 " +
            "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%isolasi%' THEN 22 " +
            "            WHEN kamar.kd_bangsal = '9317' AND kamar.golkamar LIKE '%HCU%' THEN 23 " +
            "            WHEN kamar.kd_bangsal = '9326' THEN 24 " +
            "            ELSE 99 " +
            "        END AS urut " +
            "    FROM kamar " +
            "    WHERE kamar.statusdata='1' " +
            "), " +

            "bor_harian AS ( " +
            "    SELECT " +
            "        tb.tgl, " +
            "        dk.nama_ruang, " +
            "        dk.urut, " +
            "        COUNT(DISTINCT dk.kd_kamar) AS bed, " +
            "        COUNT(DISTINCT ki.kd_kamar) AS terisi, " +
            "        ROUND((COUNT(DISTINCT ki.kd_kamar) / COUNT(DISTINCT dk.kd_kamar)) * 100, 2) AS bor " +
            "    FROM tanggal_bulan tb " +
            "    JOIN data_kamar dk ON 1=1 " +
            "    LEFT JOIN kamar_inap ki ON ki.kd_kamar = dk.kd_kamar " +
            "       AND ki.tgl_masuk <= tb.tgl " +
            "       AND (ki.tgl_keluar IS NULL OR ki.tgl_keluar = '0000-00-00' OR ki.tgl_keluar >= tb.tgl) " +
            "    GROUP BY tb.tgl, dk.nama_ruang, dk.urut " +
            ") " +
            "SELECT " +
            "    nama_ruang, urut, " +
            "    MAX(CASE WHEN DAY(tgl)=1 THEN bor END) AS bor_1, " +
            "    MAX(CASE WHEN DAY(tgl)=2 THEN bor END) AS bor_2, " +
            "    MAX(CASE WHEN DAY(tgl)=3 THEN bor END) AS bor_3, " +
            "    MAX(CASE WHEN DAY(tgl)=4 THEN bor END) AS bor_4, " +
            "    MAX(CASE WHEN DAY(tgl)=5 THEN bor END) AS bor_5, " +
            "    MAX(CASE WHEN DAY(tgl)=6 THEN bor END) AS bor_6, " +
            "    MAX(CASE WHEN DAY(tgl)=7 THEN bor END) AS bor_7, " +
            "    MAX(CASE WHEN DAY(tgl)=8 THEN bor END) AS bor_8, " +
            "    MAX(CASE WHEN DAY(tgl)=9 THEN bor END) AS bor_9, " +
            "    MAX(CASE WHEN DAY(tgl)=10 THEN bor END) AS bor_10, " +
            "    MAX(CASE WHEN DAY(tgl)=11 THEN bor END) AS bor_11, " +
            "    MAX(CASE WHEN DAY(tgl)=12 THEN bor END) AS bor_12, " +
            "    MAX(CASE WHEN DAY(tgl)=13 THEN bor END) AS bor_13, " +
            "    MAX(CASE WHEN DAY(tgl)=14 THEN bor END) AS bor_14, " +
            "    MAX(CASE WHEN DAY(tgl)=15 THEN bor END) AS bor_15, " +
            "    MAX(CASE WHEN DAY(tgl)=16 THEN bor END) AS bor_16, " +
            "    MAX(CASE WHEN DAY(tgl)=17 THEN bor END) AS bor_17, " +
            "    MAX(CASE WHEN DAY(tgl)=18 THEN bor END) AS bor_18, " +
            "    MAX(CASE WHEN DAY(tgl)=19 THEN bor END) AS bor_19, " +
            "    MAX(CASE WHEN DAY(tgl)=20 THEN bor END) AS bor_20, " +
            "    MAX(CASE WHEN DAY(tgl)=21 THEN bor END) AS bor_21, " +
            "    MAX(CASE WHEN DAY(tgl)=22 THEN bor END) AS bor_22, " +
            "    MAX(CASE WHEN DAY(tgl)=23 THEN bor END) AS bor_23, " +
            "    MAX(CASE WHEN DAY(tgl)=24 THEN bor END) AS bor_24, " +
            "    MAX(CASE WHEN DAY(tgl)=25 THEN bor END) AS bor_25, " +
            "    MAX(CASE WHEN DAY(tgl)=26 THEN bor END) AS bor_26, " +
            "    MAX(CASE WHEN DAY(tgl)=27 THEN bor END) AS bor_27, " +
            "    MAX(CASE WHEN DAY(tgl)=28 THEN bor END) AS bor_28, " +
            "    MAX(CASE WHEN DAY(tgl)=29 THEN bor END) AS bor_29, " +
            "    MAX(CASE WHEN DAY(tgl)=30 THEN bor END) AS bor_30, " +
            "    MAX(CASE WHEN DAY(tgl)=31 THEN bor END) AS bor_31, " +
            "    ROUND(AVG(bor),2) AS total_bor_bulan " +
            "FROM bor_harian " +
            "GROUP BY nama_ruang, urut " +
            "ORDER BY urut;");

        try {
            ps.setString(1, tglAwal);
            ps.setString(2, tglAwal);

            rs = ps.executeQuery();
            i = 1;

            while (rs.next()) {
                tabMode5.addRow(new Object[]{
                    i,
                    rs.getString("nama_ruang"),

                    Valid.SetAngka(rs.getDouble("bor_1")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_2")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_3")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_4")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_5")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_6")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_7")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_8")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_9")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_10")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_11")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_12")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_13")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_14")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_15")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_16")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_17")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_18")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_19")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_20")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_21")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_22")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_23")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_24")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_25")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_26")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_27")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_28")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_29")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_30")) + " %",
                    Valid.SetAngka(rs.getDouble("bor_31")) + " %",

                    Valid.SetAngka(rs.getDouble("total_bor_bulan")) + " %"
                });

                i++;
            }

            } catch (Exception e) {
                System.out.println("Notif tampil6 : " + e);
            } finally {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
            }

            this.setCursor(Cursor.getDefaultCursor());

        } catch (Exception e) {
            System.out.println("Notif tampil6 outer : " + e);
        }
    }
    
    private void setComboBulan() {
        cmbBulan.removeAllItems();

        for(int i=1; i<=12; i++){
            cmbBulan.addItem(String.format("%02d", i)); // 01,02,...12
        }

        int bulanSekarang = java.time.LocalDate.now().getMonthValue(); // 1-12
        cmbBulan.setSelectedIndex(bulanSekarang - 2);
    }
    
    private void setComboTahun() {
        cmbTahun.removeAllItems();

        int tahunSekarang = java.time.LocalDate.now().getYear();

        for(int th=2024; th<=tahunSekarang; th++){
            cmbTahun.addItem(String.valueOf(th));
        }

        cmbTahun.setSelectedItem(String.valueOf(tahunSekarang));
    }
    
    private void klikTab1(){
        label11.setVisible(true);
        label18.setVisible(true);
        Tgl1.setVisible(true);
        Tgl2.setVisible(true);
        jLabel17.setVisible(true);
        Kamar.setVisible(true);
        BtnSeek6.setVisible(true);
        
        label1.setVisible(false);
        label2.setVisible(false);
        cmbBulan.setVisible(false);
        cmbTahun.setVisible(false);
        tampil();
    }
    
    private void klikTab2(){
        label11.setVisible(true);
        label18.setVisible(true);
        Tgl1.setVisible(true);
        Tgl2.setVisible(true);
        jLabel17.setVisible(true);
        Kamar.setVisible(true);
        BtnSeek6.setVisible(true);
        
        label1.setVisible(false);
        label2.setVisible(false);
        cmbBulan.setVisible(false);
        cmbTahun.setVisible(false);
        tampil2();
    }
    
    private void klikTab3(){
        label11.setVisible(true);
        label18.setVisible(true);
        Tgl1.setVisible(true);
        Tgl2.setVisible(true);
        jLabel17.setVisible(true);
        Kamar.setVisible(true);
        BtnSeek6.setVisible(true);
        
        label1.setVisible(false);
        label2.setVisible(false);
        cmbBulan.setVisible(false);
        cmbTahun.setVisible(false);
        tampil3();
    }
    
    private void klikTab4(){
        jLabel17.setVisible(false);
        Kamar.setVisible(false);
        BtnSeek6.setVisible(false);
        label18.setVisible(false);
        Tgl2.setVisible(false);
        label1.setVisible(false);
        label2.setVisible(false);
        cmbBulan.setVisible(false);
        cmbTahun.setVisible(false);
            
        label11.setVisible(true);
        Tgl1.setVisible(true);
        tampil5();
    }
    
    private void klikTab5(){
        jLabel17.setVisible(false);
        Kamar.setVisible(false);
        BtnSeek6.setVisible(false);
        label18.setVisible(false);
        Tgl2.setVisible(false);
        label11.setVisible(false);
        Tgl1.setVisible(false);
            
        label1.setVisible(true);
        label2.setVisible(true);
        cmbBulan.setVisible(true);
        cmbTahun.setVisible(true);
        tampil6();
    }

    private void getData() {
        int row=Tabel1.getSelectedRow();
        if(row!= -1){
            TKd.setText(tabMode.getValueAt(row,0).toString());
        }
    }

}
