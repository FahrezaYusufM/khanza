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
public final class DlgPhoto extends javax.swing.JDialog {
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
    public DlgPhoto(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
//        btnTemplate.setVisible(false);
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
//        tbObat.setModel(tabMode);
//
//        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
//        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
//        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
//
//        for (i = 0; i < 20; i++) {
//            TableColumn column = tbObat.getColumnModel().getColumn(i);
//            if(i==0){
//                column.setPreferredWidth(150);
//            }else if(i==1){
//                column.setPreferredWidth(100);
//            }else if(i==2){
//                column.setPreferredWidth(150);
//            }else if(i==3){
//                column.setPreferredWidth(200);
//            }else if(i==4){
//                column.setPreferredWidth(200);
//            }else if(i==5){
//                column.setPreferredWidth(150);
//            }else if(i==6){
//                column.setPreferredWidth(150);
//            }else if(i==7){
//                column.setPreferredWidth(150);
//            }else if(i==8){
//                column.setPreferredWidth(150);
//            }else if(i==9){
//                column.setPreferredWidth(150);
//            }else if(i==10){
//                column.setPreferredWidth(150);
//            }else if(i==11){
//                column.setPreferredWidth(150);
//            }else if(i==12){
//                column.setPreferredWidth(150);
//            }else if(i==13){
//                column.setPreferredWidth(150);
//            }else if(i==14){
//                column.setPreferredWidth(150);
//            }else if(i==15){
//                column.setPreferredWidth(150);
//            }else if(i==16){
//                column.setPreferredWidth(150);
//            }else if(i==17){
//                column.setPreferredWidth(150);
//            }else if(i==18){
//                column.setPreferredWidth(150);
//            }else if(i==19){
//                column.setPreferredWidth(150);
//            }else if(i==20){
//                column.setPreferredWidth(150);
//            }
//        }
//        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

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
//        TCari.setDocument(new batasInput((int)100).getKata(TCari));
//        
//        if(koneksiDB.CARICEPAT().equals("aktif")){
//            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
//                @Override
//                public void insertUpdate(DocumentEvent e) {
//                    if(TCari.getText().length()>2){
//                        tampil();
//                    }
//                }
//                @Override
//                public void removeUpdate(DocumentEvent e) {
//                    if(TCari.getText().length()>2){
//                        tampil();
//                    }
//                }
//                @Override
//                public void changedUpdate(DocumentEvent e) {
//                    if(TCari.getText().length()>2){
//                        tampil();
//                    }
//                }
//            });
//        }
//        
//        ChkInput.setSelected(false);
//        isForm();
//        
//        template.addWindowListener(new WindowListener() {
//            @Override
//            public void windowOpened(WindowEvent e) {}
//            @Override
//            public void windowClosing(WindowEvent e) {}
//            @Override
//            public void windowClosed(WindowEvent e) {
//                if(template.getTable().getSelectedRow()!= -1){  
//                    PreOp.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),2).toString());
//                    PostOp.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),3).toString());
//                    Jaringan.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),4).toString());
//                    DikirimPA.setSelectedItem(template.getTable().getValueAt(template.getTable().getSelectedRow(),5).toString());
//                    Laporan.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),6).toString());
//                    Laporan.requestFocus();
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
//        
//        petugas.addWindowListener(new WindowListener() {
//            @Override
//            public void windowOpened(WindowEvent e) {}
//            @Override
//            public void windowClosing(WindowEvent e) {}
//            @Override
//            public void windowClosed(WindowEvent e) {
//                if(petugas.getTable().getSelectedRow()!= -1){                   
//                    kd_perawat.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
//                    nm_perawat.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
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
//        
//        petugas1.addWindowListener(new WindowListener() {
//            @Override
//            public void windowOpened(WindowEvent e) {}
//            @Override
//            public void windowClosing(WindowEvent e) {}
//            @Override
//            public void windowClosed(WindowEvent e) {
//                if(petugas1.getTable().getSelectedRow()!= -1){                   
//                    kd_asisten.setText(petugas1.getTable().getValueAt(petugas1.getTable().getSelectedRow(),0).toString());
//                    nm_asisten.setText(petugas1.getTable().getValueAt(petugas1.getTable().getSelectedRow(),1).toString());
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
//        
//        dokter.addWindowListener(new WindowListener() {
//            @Override
//            public void windowOpened(WindowEvent e) {}
//            @Override
//            public void windowClosing(WindowEvent e) {}
//            @Override
//            public void windowClosed(WindowEvent e) {
//                if(dokter.getTable().getSelectedRow()!= -1){
//                    kd_dokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
//                    nm_dokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString()); 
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
        PanelInput = new javax.swing.JPanel();
        scrollPane1 = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel3 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        FormPhoto = new widget.PanelBiasa();
        FormPass3 = new widget.PanelBiasa();
        btnAmbil = new widget.Button();
        BtnRefreshPhoto1 = new widget.Button();
        BtnKeluar = new widget.Button();
        tabFoto = new widget.TabPane();
        Scroll5 = new widget.ScrollPane();
        pre = new javax.swing.JLabel();
        Scroll7 = new widget.ScrollPane();
        post = new javax.swing.JLabel();
        Scroll8 = new widget.ScrollPane();
        sm = new javax.swing.JLabel();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Foto Rawat Jalan Pasien ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setPreferredSize(new java.awt.Dimension(102, 50));

        FormInput.setBackground(new java.awt.Color(204, 255, 255));
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 30));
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
        TNoRw.setBounds(90, 10, 160, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(390, 10, 410, 23);

        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(250, 10, 140, 23);

        scrollPane1.setViewportView(FormInput);

        PanelInput.add(scrollPane1, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        FormPhoto.setBackground(new java.awt.Color(255, 255, 255));
        FormPhoto.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormPass3.add(BtnKeluar);

        FormPhoto.add(FormPass3, java.awt.BorderLayout.PAGE_END);

        tabFoto.setName("tabFoto"); // NOI18N
        tabFoto.setPreferredSize(new java.awt.Dimension(200, 700));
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

        Scroll8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll8.setName("Scroll8"); // NOI18N
        Scroll8.setOpaque(true);
        Scroll8.setPreferredSize(new java.awt.Dimension(200, 200));

        sm.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sm.setName("sm"); // NOI18N
        Scroll8.setViewportView(sm);

        tabFoto.addTab("Site Marking Operasi", Scroll8);

        FormPhoto.add(tabFoto, java.awt.BorderLayout.PAGE_START);
        tabFoto.getAccessibleContext().setAccessibleName("Pre Operasi");

        internalFrame1.add(FormPhoto, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select concat(pasien.no_rkm_medis,', ',pasien.nm_pasien) from reg_periksa inner join pasien "+
                " on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where reg_periksa.no_rawat=? ",TPasien,TNoRw.getText());
        }else{
            //            Valid.pindah(evt,TCari,kdoperator1);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void MnPenilaianMedisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianMedisActionPerformed
//        if(tbObat.getSelectedRow()>-1){
//            Map<String, Object> param = new HashMap<>();
//            param.put("namars",akses.getnamars());
//            param.put("alamatrs",akses.getalamatrs());
//            param.put("kotars",akses.getkabupatenrs());
//            param.put("propinsirs",akses.getpropinsirs());
//            param.put("kontakrs",akses.getkontakrs());
//            param.put("emailrs",akses.getemailrs());
//            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
//            param.put("logo2",Sequel.cariGambar("select setting.logo from setting"));
//            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
//            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),2).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));
//            finger2=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
//            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),4).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));
//            finger3=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
//            param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),6).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()));
//
//            Valid.MyReportqry("rptLaporanOperasiRalan.jasper","report","::[ Laporan Operasi Rawat Jalan ]::",
//                "SELECT     " +
//"              laporan_operasi_ralan.no_rawat,     " +
//"              pasien.nm_pasien,    " +
//"              reg_periksa.umurdaftar,   " +
//"              reg_periksa.sttsumur,   " +
//"              pasien.tgl_lahir,   " +
//"              pasien.no_rkm_medis,   " +
//"              pasien.jk,   " +
//"				  laporan_operasi_ralan.kd_dokter,   " +
//"				  do.nm_dokter AS dokter_operasi,    " +
//" 				  laporan_operasi_ralan.kd_asisten,   " +
//"   			  pa.nama AS nm_asisten,	    " +
//" 				  laporan_operasi_ralan.kd_perawat,   " +
//"				  petugas.nama,  				     " +
//"              laporan_operasi_ralan.tanggal,     " +
//"              laporan_operasi_ralan.diagnosa_preop,     " +
//"              laporan_operasi_ralan.diagnosa_postop,     " +
//"              laporan_operasi_ralan.jaringan_dieksekusi,   " +
//"              laporan_operasi_ralan.permintaan_pa,   " +
//"              laporan_operasi_ralan.estimasi_keluar_darah,   " +
//"              laporan_operasi_ralan.macam_operasi,   " +
//"              laporan_operasi_ralan.ket_operasi,   " +
//"              laporan_operasi_ralan.mulaioperasi,   " +
//"              laporan_operasi_ralan.selesaioperasi,   " +
//"              laporan_operasi_ralan.lamaoperasi, " +
//"				  foto_preop.photo AS photopre, " +
//"				  foto_postop.photo AS photopost   " +
//"              FROM laporan_operasi_ralan    " +
//"				  INNER JOIN reg_periksa ON reg_periksa.no_rawat = laporan_operasi_ralan.no_rawat   " +
//"				  INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis   " +
//"				  INNER JOIN dokter do ON do.kd_dokter = laporan_operasi_ralan.kd_dokter   " +
//"				  INNER JOIN petugas pa ON pa.nip = laporan_operasi_ralan.kd_asisten				     " +
//"				  INNER JOIN petugas ON petugas.nip = laporan_operasi_ralan.kd_perawat " +
//"				  LEFT JOIN foto_preop ON foto_preop.no_rawat = laporan_operasi_ralan.no_rawat " +
//"				  LEFT JOIN foto_postop ON foto_postop.no_rawat = laporan_operasi_ralan.no_rawat " +
//                "where laporan_operasi_ralan.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
//                "and laporan_operasi_ralan.tanggal='"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()+"'",param);
//        }
    }//GEN-LAST:event_MnPenilaianMedisActionPerformed

    private void btnAmbilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAmbilActionPerformed
        if(tabFoto.getSelectedIndex()==0){
            if(Sequel.cariInteger("SELECT COUNT(*) FROM foto_preop WHERE foto_preop.no_rawat =?",TNoRw.getText())>0){
                int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Sudah ada gambar pasien, Apakah Anda ingin menggantinya???","Konfirmasi",JOptionPane.YES_NO_OPTION);
                if (dialogResult == JOptionPane.YES_OPTION) {
                    Sequel.queryu("delete from antri_fotopre");
                    Sequel.queryu("insert into antri_fotopre values('"+TNoRw.getText()+"','"+TNoRM.getText()+"')");
                    Sequel.queryu("delete from foto_preop where no_rawat='"+TNoRw.getText()+"'");
                    Valid.panggilUrl("operasi/pre.php");
                } else {
                    panggilPhoto();
                }
            } else {
                Sequel.queryu("delete from antri_fotopre");
                Sequel.queryu("insert into antri_fotopre values('"+TNoRw.getText()+"','"+TNoRM.getText()+"')");
                Sequel.queryu("delete from foto_preop where no_rawat='"+TNoRw.getText()+"'");
                Valid.panggilUrl("operasi/pre.php");
            }
        }else if (tabFoto.getSelectedIndex()==1){
            if(Sequel.cariInteger("SELECT COUNT(*) FROM foto_postop WHERE foto_postop.no_rawat =?",TNoRw.getText())>0){
                int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Sudah ada gambar pasien, Apakah Anda ingin menggantinya???","Konfirmasi",JOptionPane.YES_NO_OPTION);
                if (dialogResult == JOptionPane.YES_OPTION) {
                    Sequel.queryu("delete from antri_fotopost");
                    Sequel.queryu("insert into antri_fotopost values('"+TNoRw.getText()+"','"+TNoRM.getText()+"')");
                    Sequel.queryu("delete from foto_postop where no_rawat='"+TNoRw.getText()+"'");
                    Valid.panggilUrl("operasi/post.php");
                } else {
                    panggilPhotoPost();
                }
            } else {
                Sequel.queryu("delete from antri_fotopost");
                Sequel.queryu("insert into antri_fotopost values('"+TNoRw.getText()+"','"+TNoRM.getText()+"')");
                Sequel.queryu("delete from foto_postop where no_rawat='"+TNoRw.getText()+"'");
                Valid.panggilUrl("operasi/post.php");
            }
        }else if (tabFoto.getSelectedIndex()==2){
            if(Sequel.cariInteger("SELECT COUNT(*) FROM foto_sitemarking WHERE foto_sitemarking.no_rawat =?",TNoRw.getText())>0){
                int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Sudah ada gambar pasien, Apakah Anda ingin menggantinya???","Konfirmasi",JOptionPane.YES_NO_OPTION);
                if (dialogResult == JOptionPane.YES_OPTION) {
                    Sequel.queryu("delete from antri_sitemarking");
                    Sequel.queryu("insert into antri_sitemarking values('"+TNoRw.getText()+"','"+TNoRM.getText()+"')");
                    Sequel.queryu("delete from foto_sitemarking where no_rawat='"+TNoRw.getText()+"'");
                    Valid.panggilUrl("operasi/sitemarking.php");
                } else {
                    panggilPhotoSM();
                }
            } else {
                Sequel.queryu("delete from antri_sitemarking");
                Sequel.queryu("insert into antri_sitemarking values('"+TNoRw.getText()+"','"+TNoRM.getText()+"')");
                Sequel.queryu("delete from foto_sitemarking where no_rawat='"+TNoRw.getText()+"'");
                Valid.panggilUrl("operasi/sitemarking.php");
            }
        }else {
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");   
        }
    }//GEN-LAST:event_btnAmbilActionPerformed

    private void BtnRefreshPhoto1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRefreshPhoto1ActionPerformed
        if (tabFoto.getSelectedIndex()==0){
            panggilPhoto();
        } else if (tabFoto.getSelectedIndex()==1){
            panggilPhotoPost();
        } else if (tabFoto.getSelectedIndex()==2){
            panggilPhotoSM();
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih No.Persetujuan terlebih dahulu..!!");
        }
    }//GEN-LAST:event_BtnRefreshPhoto1ActionPerformed

    private void tabFotoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabFotoMouseClicked
        if (tabFoto.getSelectedIndex()==0){
            panggilPhoto();
        } else if (tabFoto.getSelectedIndex()==1){
            panggilPhotoPost();
        } else if (tabFoto.getSelectedIndex()==2){
            panggilPhotoSM();
        }
    }//GEN-LAST:event_tabFotoMouseClicked

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRMKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgPhoto dialog = new DlgPhoto(new javax.swing.JFrame(), true);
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
    private widget.Button BtnKeluar;
    private widget.Button BtnRefreshPhoto1;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormPass3;
    private widget.PanelBiasa FormPhoto;
    private javax.swing.JMenuItem MnPenilaianMedis;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll5;
    private widget.ScrollPane Scroll7;
    private widget.ScrollPane Scroll8;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Button btnAmbil;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JLabel post;
    private javax.swing.JLabel pre;
    private widget.ScrollPane scrollPane1;
    private javax.swing.JLabel sm;
    private widget.TabPane tabFoto;
    // End of variables declaration//GEN-END:variables

//    public void tampil() {
//        Valid.tabelKosong(tabMode);
//        try{
//            ps=koneksi.prepareStatement(
//                    "SELECT   " +
//"              laporan_operasi_ralan.no_rawat,   " +
//"              pasien.no_rkm_medis,   " +
//"              pasien.nm_pasien,  " +
//"				  laporan_operasi_ralan.kd_dokter, " +
//"				  do.nm_dokter AS dokter_operasi,  " +
//" 				  laporan_operasi_ralan.kd_asisten, " +
//"   			  pa.nama AS nm_asisten,	  " +
//" 				  laporan_operasi_ralan.kd_perawat, " +
//"				  petugas.nama,  				   " +
//"              laporan_operasi_ralan.tanggal,   " +
//"              laporan_operasi_ralan.diagnosa_preop,   " +
//"              laporan_operasi_ralan.diagnosa_postop,   " +
//"              laporan_operasi_ralan.jaringan_dieksekusi, " +
//"              laporan_operasi_ralan.permintaan_pa, " +
//"              laporan_operasi_ralan.estimasi_keluar_darah, " +
//"              laporan_operasi_ralan.macam_operasi, " +
//"              laporan_operasi_ralan.ket_operasi, " +
//"              laporan_operasi_ralan.mulaioperasi, " +
//"              laporan_operasi_ralan.selesaioperasi, " +
//"              laporan_operasi_ralan.lamaoperasi " +
//"              FROM laporan_operasi_ralan  " +
//"				  INNER JOIN reg_periksa ON reg_periksa.no_rawat = laporan_operasi_ralan.no_rawat " +
//"				  INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis " +
//"				  INNER JOIN dokter do ON do.kd_dokter = laporan_operasi_ralan.kd_dokter " +
//"				  INNER JOIN petugas pa ON pa.nip = laporan_operasi_ralan.kd_asisten				   " +
//"				  INNER JOIN petugas ON petugas.nip = laporan_operasi_ralan.kd_perawat " +
//                    "where laporan_operasi_ralan.no_rawat = ? and laporan_operasi_ralan.tanggal between ? and ? " +
//                    (TCari.getText().equals("")?"":"and (laporan_operasi_ralan.no_rawat like ? or reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? "+
//                    "or do.nm_dokter like ? or laporan_operasi_ralan.mulaioperasi like ?)"));
//            
//            try {
//                ps.setString(1,TNoRw.getText());
//                ps.setString(2,Valid.SetTgl(TglCari.getSelectedItem()+""));
//                ps.setString(3,Valid.SetTgl(TglCari2.getSelectedItem()+""));
//                ps.setString(4,"%"+TCari.getText()+"%");
//                ps.setString(5,"%"+TCari.getText()+"%");
//                ps.setString(6,"%"+TCari.getText()+"%");
//                ps.setString(7,"%"+TCari.getText()+"%");
//                ps.setString(8,"%"+TCari.getText()+"%");
//                rs=ps.executeQuery();
//                while(rs.next()){
//                    tabMode.addRow(new String[]{
//                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
//                        rs.getString("kd_dokter"),rs.getString("dokter_operasi"),rs.getString("kd_asisten"),rs.getString("nm_asisten"),rs.getString("kd_perawat"),rs.getString("nama"),
//                        rs.getString("tanggal"),rs.getString("diagnosa_preop"),rs.getString("diagnosa_postop"),
//                        rs.getString("jaringan_dieksekusi"),rs.getString("permintaan_pa"),
//                        rs.getString("estimasi_keluar_darah"),rs.getString("macam_operasi"),rs.getString("ket_operasi"),
//                        rs.getString("mulaioperasi"),rs.getString("selesaioperasi"),rs.getString("lamaoperasi")
//                    });
//                }
//            } catch (Exception e) {
//                System.out.println("Notif : "+e);
//            } finally{
//                if(rs!=null){
//                    rs.close();
//                }
//                if(ps!=null){
//                    ps.close();
//                }
//            }
//        }catch(SQLException e){
//            System.out.println("Notifikasi : "+e);
//        }
//        int b=tabMode.getRowCount();
//        LCount.setText(""+b);
//    }

//    public void emptTeks() {
//        BtnPrint.setEnabled(false);
//        kd_dokter.setText("");
//        nm_dokter.setText("");
//        kd_asisten.setText("");
//        nm_asisten.setText("");
//        kd_perawat.setText("");
//        nm_perawat.setText("");
//        PreOp.setText("");
//        PostOp.setText("");
//        Jaringan.setText("");
//        Laporan.setText("");
//        ChkInput.setVisible(false);
//        scrollPane1.setPreferredSize(new Dimension(WIDTH,500));
//        scrollPane1.setVisible(true);      
//        ChkInput.setVisible(true);
////        tindakanOp.setText("");
//        Pendarahan.setText("");
////        Implant.setText("");
//        DikirimPA.setSelectedIndex(0);
//        macamOperasi.setText("");
//        JamMulai.setSelectedIndex(0);
//        MenitMulai.setSelectedIndex(0);
//        DetikMulai.setSelectedIndex(0);
//        JamSelesai.setSelectedIndex(0);
//        MenitSelesai.setSelectedIndex(0);
//        DetikSelesai.setSelectedIndex(0);
//        JamLama.setSelectedIndex(0);
//        MenitLama.setSelectedIndex(0);
//        DetikLama.setSelectedIndex(0);
////        cmbPendarahan.setSelectedIndex(0);
////        cmbImplant.setSelectedIndex(0);
//        DTPTgl.setDate(new Date());
//    }
//
//   
//
//    private void getData() {
//        if(tbObat.getSelectedRow()!= -1){
//            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
//            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
//            kd_dokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
//            nm_dokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
//            kd_asisten.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
//            nm_asisten.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
//            kd_perawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
//            nm_perawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
//            Valid.SetTgl(DTPTgl,tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
//            PreOp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
//            PostOp.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
//            Jaringan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
//            DikirimPA.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
//            Pendarahan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
//            macamOperasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
//            Laporan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
//            JamMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString().substring(0,2));
//            MenitMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString().substring(3,5));
//            DetikMulai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString().substring(6,8));
//            JamSelesai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString().substring(0,2));
//            MenitSelesai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString().substring(3,5));
//            DetikSelesai.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString().substring(6,8));
//            JamLama.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString().substring(0,2));
//            MenitLama.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString().substring(3,5));
//            DetikLama.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString().substring(6,8));
//        }
//    }

    private void isRawat() {
//         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw.getText()+"' ",TNoRM);
    }

    private void isPsien() {
//        Sequel.cariIsi("select operasi.tgl_operasi from operasi where operasi.no_rawat='"+TNoRw.getText()+"' ",tgl);
    }
    
    public void setNoRm(String norwt, Date tgl1, Date tgl2) {
        TNoRw.setText(norwt);
//        TCari.setText(norwt);
//        DTPCari1.setDate(tgl1);
//        DTPCari2.setDate(tgl2);
        isRawat();
        isPsien();              
//        ChkInput.setSelected(true);
//        isForm();
        norawatibu=Sequel.cariIsi("select ranap_gabung.no_rawat from ranap_gabung where ranap_gabung.no_rawat2=?",TNoRw.getText());
//        if(!norawatibu.equals("")){
//            Kamar.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",norawatibu));
//        }else{
//            Kamar.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",TNoRw.getText()));
//        }
    }
    
//    private void isForm(){
//        if(ChkInput.isSelected()==true){
//            ChkInput.setVisible(false);
//            scrollPane1.setPreferredSize(new Dimension(WIDTH,500));
//            scrollPane1.setVisible(true);      
//            ChkInput.setVisible(true);
//        }else if(ChkInput.isSelected()==false){           
//            ChkInput.setVisible(false);            
//            scrollPane1.setPreferredSize(new Dimension(WIDTH,10));
//            scrollPane1.setVisible(false);      
//            ChkInput.setVisible(true);
//        }
//    }
    
    public void isCek(){
//        BtnSimpan.setEnabled(akses.getpenilaian_pre_operasi());
//        BtnHapus.setEnabled(akses.getpenilaian_pre_operasi());
//        BtnEdit.setEnabled(akses.getpenilaian_pre_operasi());
//        BtnPrint.setEnabled(akses.getdata_HAIs());
    }
    
    public void tanggal(String tanggal){
        mulai=tanggal;
//        TglCari.setSelectedItem(Valid.SetTgl(tanggal));
    }
    
    public void setNoRm(String norw,String norm,String nama){
        TNoRw.setText(norw);
        TNoRM.setText(norm);
        TPasien.setText(nama);
//        tampil();
//        isForm();
//        tampil2();
//        kdoperator1.setText(KodeOperator);
//        nmoperator1.setText(NamaOperator);
    }

    private void panggilPhoto() {
        pre.setText("");
        pre.setIcon(null);
        try {
                    ps=koneksi.prepareStatement("select foto_preop.photo from foto_preop where foto_preop.no_rawat=?");
                    try {
                        ps.setString(1,TNoRw.getText());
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
                            pre.setText("<html><body><center><br><br><font face='tahoma' size='4' color='#434343'>Kosong</font></center></body></html>");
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
    
    private void panggilPhotoPost() {
        post.setText("");
        post.setIcon(null);
//        if(FormPhoto.isVisible()==true){
            try {
                ps=koneksi.prepareStatement("select foto_postop.photo from foto_postop where foto_postop.no_rawat=?");
                try {
                    ps.setString(1,TNoRw.getText());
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
                        post.setText("<html><body><center><br><br><font face='tahoma' size='4' color='#434343'>Kosong</font></center></body></html>");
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
    
    private void panggilPhotoSM() {
        sm.setText("");
        sm.setIcon(null);
//        if(FormPhoto.isVisible()==true){
            try {
                ps=koneksi.prepareStatement("select foto_sitemarking.photo from foto_sitemarking where foto_sitemarking.no_rawat=?");
                try {
                    ps.setString(1,TNoRw.getText());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        String photo = rs.getString("photo");
                        if(photo == null || photo.trim().isEmpty() || photo.equals("-")){
                            sm.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Belum Ada Tanda Tangan</font></center></body></html>");
                        }else{
                            String imageUrl = "http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/operasi/"+photo+"";
                            System.out.println("🔍 URL Gambar: " + imageUrl);

                            // Cek apakah URL bisa diakses
                                URL url = new URL(imageUrl);
                                BufferedImage img = ImageIO.read(url);

                                if (img != null) {
                                    // Resize gambar sesuai ukuran JLabel (450x550)
                                    Image dimg = img.getScaledInstance(sm.getWidth(), sm.getHeight(), Image.SCALE_SMOOTH);
                                    ImageIcon imageIcon = new ImageIcon(dimg);

                                    // Set gambar ke JLabel
                                    sm.setIcon(imageIcon);
                                    sm.setText(""); // Hapus teks agar hanya gambar yang tampil
                                } else {
                                    System.out.println("⚠ Gambar tidak ditemukan atau tidak bisa dimuat.");
                                }
                        }  
                    }else{
                        sm.setText("<html><body><center><br><br><font face='tahoma' size='4' color='#434343'>Kosong</font></center></body></html>");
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
   
    public void tampil(){
        if (tabFoto.getSelectedIndex()==0){
            panggilPhoto();
        } else if (tabFoto.getSelectedIndex()==1){
            panggilPhotoPost();
        }else if (tabFoto.getSelectedIndex()==2){
            panggilPhotoSM();
        }
    }
}
