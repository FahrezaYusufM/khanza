package inventory;
import laporan.*;
import fungsi.koneksiDB;
import fungsi.validasi;
import fungsi.akses;
import fungsi.sekuel;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import javax.swing.JOptionPane;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;
import simrskhanza.DlgCariBangsal;
import simrskhanza.DlgCariPoli;
import simrskhanza.DlgKabupaten;
import simrskhanza.DlgKecamatan;
import simrskhanza.DlgKelurahan;
import simrskhanza.DlgCariCaraBayar;

public class CariTindakanDokter extends javax.swing.JDialog {
    private final validasi Valid=new validasi();
    private final Connection koneksi=koneksiDB.condb();
    private DlgCariPoli poli=new DlgCariPoli(null,false);
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private DlgKabupaten kabupaten=new DlgKabupaten(null,false);
    private DlgKecamatan kecamatan=new DlgKecamatan(null,false);
    private DlgKelurahan kelurahan=new DlgKelurahan(null,false);
    private DlgCariBangsal bangsal=new DlgCariBangsal(null,false);
    private DlgCariCaraBayar penjab=new DlgCariCaraBayar(null,false);
    private sekuel Sequel = new sekuel();
    private PreparedStatement ps,ps2,ps3;
    private ResultSet rs,rs2;
    private String querytambahan,querydokter,querypoli,querycarabayar,tambahanquery,querylokasi,queryigd;
    private StringBuilder htmlContent;
    private int totalStok=0,tharga=0,
            stokawal2=0,stokakhir2=0,
            stokawal3=0,stokakhir3=0,
            stokawal4=0,stokakhir4=0,
            stokawal=0,masuk=0,keluar=0,stokakhir=0,
 masuk2=0,keluar2=0,
 masuk3=0,keluar3=0,
 masuk4=0,keluar4=0,
            thk1l=0,thk1p=0,th14l=0,th14p=0,th59l=0,th59p=0,th1014l=0,th1014p=0,
                th1519l=0,th1519p=0,th2044l=0,th2044p=0,th4554l=0,th4554p=0,th5559l=0,th5559p=0,
                th6069l=0,th6069p=0,thl70l=0,thl70p=0,hr830l=0,hr830p=0,totall=0,totalp=0,totallp=0,
                registrasibaru=0,registrasilama=0,polilama=0,polibaru=0,
                ttlhr07l=0,ttlhr07p=0,ttlthk1l=0,ttlthk1p=0,ttlth14l=0,ttlth14p=0,ttlth59l=0,ttlth59p=0,ttlth1014l=0,ttlth1014p=0,
                harga=0,stok=0,ttlth2044l=0,ttlth2044p=0,ttlth4554l=0,ttlth4554p=0,ttlth5559l=0,ttlth5559p=0,
                ttlth6069l=0,ttlth6069p=0,ttlthl70l=0,ttlthl70p=0,ttlhr830l=0,ttlhr830p=0,ttltotall=0,ttltotalp=0,ttltotallp=0,
                ttlregistrasibaru=0,ttlregistrasilama=0,ttlpolilama=0,ttlpolibaru=0;
    
    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public CariTindakanDokter(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        
        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
        );
        Document doc = kit.createDefaultDocument();
        LoadHTML.setDocument(doc);
        
        dokter.getTable().addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()==KeyEvent.VK_SPACE){
                    dokter.dispose();
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {}
        });
        
        penjab.getTable().addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()==KeyEvent.VK_SPACE){
                    penjab.dispose();
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {}
        });
        
        kabupaten.getTable().addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()==KeyEvent.VK_SPACE){
                    kabupaten.dispose();
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {}
        });
        
        kecamatan.getTable().addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()==KeyEvent.VK_SPACE){
                    kecamatan.dispose();
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {}
        });
        
        kelurahan.getTable().addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()==KeyEvent.VK_SPACE){
                    kelurahan.dispose();
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {}
        });
        
//        isForm();
    }
    private Dimension screen=Toolkit.getDefaultToolkit().getScreenSize();
    private int i=0;

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Kd2 = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        panelisi1 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        label19 = new widget.Label();
        cmbLokasi = new widget.ComboBox();
        btnCari = new widget.Button();
        BtnAll = new widget.Button();
        label9 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        Scroll = new widget.ScrollPane();
        LoadHTML = new widget.editorpane();
        PanelInput = new javax.swing.JPanel();

        Kd2.setName("Kd2"); // NOI18N
        Kd2.setPreferredSize(new java.awt.Dimension(207, 23));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Cari Tindakan Dokter ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(55, 23));
        panelisi1.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(100, 23));
        panelisi1.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(30, 23));
        panelisi1.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(100, 23));
        panelisi1.add(Tgl2);

        label19.setText("Lokasi :");
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi1.add(label19);

        cmbLokasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "UMUM", "JIWA" }));
        cmbLokasi.setName("cmbLokasi"); // NOI18N
        cmbLokasi.setPreferredSize(new java.awt.Dimension(150, 23));
        panelisi1.add(cmbLokasi);

        btnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        btnCari.setMnemonic('2');
        btnCari.setToolTipText("Alt+2");
        btnCari.setName("btnCari"); // NOI18N
        btnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });
        btnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariKeyPressed(evt);
            }
        });
        panelisi1.add(btnCari);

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
        panelisi1.add(BtnAll);

        label9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(100, 30));
        panelisi1.add(label9);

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

        internalFrame1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N
        Scroll.setViewportView(LoadHTML);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        PanelInput.setBackground(new java.awt.Color(255, 255, 255));
        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));
        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            File g = new File("file2.css");            
            BufferedWriter bg = new BufferedWriter(new FileWriter(g));
            bg.write(
                    ".isi td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi2 td{font: 11px tahoma;height:12px;background: #ffffff;color:#323232;}"+                    
                    ".isi3 td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
            );
            bg.close();
            
            File f = new File("rl4b.html");            
            BufferedWriter bw = new BufferedWriter(new FileWriter(f));            
            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
 "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
     "<tr class='isi2'>"+
         "<td valign='top' align='center'>"+
             "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
             akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
             akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
             "<font size='2' face='Tahoma'>INVENTORY STOK AKHIR "+ cmbLokasi.getSelectedItem().toString() +"<br>PERIODE "+Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem()+"<br><br></font>"+        
         "</td>"+
    "</tr>"+
 "</table>")
            );
            bw.close();  
            Desktop.getDesktop().browse(f.toURI());
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }     
        
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,Tgl2,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,Tgl1);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
    prosesCari();
}//GEN-LAST:event_btnCariActionPerformed

private void btnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            btnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, Tgl2, BtnPrint);
        }
}//GEN-LAST:event_btnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        prosesCari();
    }//GEN-LAST:event_formWindowOpened

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        prosesCari();
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{

        }
    }//GEN-LAST:event_BtnAllKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            CariTindakanDokter dialog = new CariTindakanDokter(new javax.swing.JFrame(), true);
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
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.TextBox Kd2;
    private widget.editorpane LoadHTML;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.Button btnCari;
    private widget.ComboBox cmbLokasi;
    private widget.InternalFrame internalFrame1;
    private widget.Label label11;
    private widget.Label label18;
    private widget.Label label19;
    private widget.Label label9;
    private widget.panelisi panelisi1;
    // End of variables declaration//GEN-END:variables

    private void prosesCari() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        StringBuilder htmlContent = new StringBuilder();
        DecimalFormat ds = new DecimalFormat("#.##");
        
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.'); // Pemisah ribuan
        symbols.setDecimalSeparator(',');  // Pemisah desimal
        DecimalFormat df = new DecimalFormat("#,##0.00", symbols);

        try {
            htmlContent = new StringBuilder();

            String startDate = Valid.SetTgl(Tgl1.getSelectedItem().toString());
            String endDate = Valid.SetTgl(Tgl2.getSelectedItem().toString());
            
            if (cmbLokasi.getSelectedItem() == "UMUM"){
                htmlContent.append(      
                    "<tr class='isi'>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='2%' >No.</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='5%' >Kode Dokter</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%' >Nama Dokter</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Total Harga</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Total Harga</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' >Total Harga</td>"+
                    "</tr>"
                );
                String query = 
                    "SELECT    " +
"                    dr.kd_dokter,   " +
"                    dr.nm_dokter,   " +
"                    (SELECT CONCAT(jns_perawatan.kd_jenis_prw, ' - ', jns_perawatan.nm_perawatan) as nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'BR0006') AS nm_tindakan1,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'BR0006' THEN 1 ELSE 0 END), 0) AS BR0006,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'BR0006' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaBR0006,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'BR0006' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'BR0006' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalBR0006,   " +
"                       " +
"                    (SELECT concat(jns_perawatan.kd_jenis_prw, ' - ', jns_perawatan.nm_perawatan) as nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'BR006') AS nm_tindakan2,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'BR006' THEN 1 ELSE 0 END), 0) AS BR006,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'BR006' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaBR006,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'BR006' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'BR006' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalBR006,   " +
"                       " +
"                    (SELECT concat(jns_perawatan.kd_jenis_prw, ' - ', jns_perawatan.nm_perawatan) as nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'TM0012') AS nm_tindakan3,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TM0012' THEN 1 ELSE 0 END), 0) AS TM0012,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TM0012' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaTM0012,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TM0012' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TM0012' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalTM0012,   " +
"                       " +
"                    'IGD' AS lokasi   " +
"                           " +
"                    FROM    " +
"                        dokter dr   " +
"                        LEFT JOIN rawat_jl_drpr rj    " +
"                            ON rj.kd_dokter = dr.kd_dokter    " +
"                            AND rj.tgl_perawatan BETWEEN ? AND ? " +
"                        LEFT JOIN jns_perawatan jp    " +
"                            ON rj.kd_jenis_prw = jp.kd_jenis_prw    " +
"                       " +
"                    WHERE    " +
"                        dr.kd_dokter IN (   " +
"                            'D0000015', 'D0000016', 'D0000028', 'D0000043',    " +
"                            'D0000041', 'D0000042', 'D0000045', 'D0000044',    " +
"                            'D0000046', 'D0000067', 'D0000065', 'D0000064',    " +
"                            'D0000070', 'D0000027', 'D0000035'   " +
"                        )   " +
"                    GROUP BY dr.kd_dokter, dr.nm_dokter   " +
"                       " +
"                    UNION ALL    " +
"                       " +
"                    SELECT    " +
"                    dr.kd_dokter,   " +
"                    dr.nm_dokter,   " +
"                    (SELECT concat(jns_perawatan.kd_jenis_prw, ' - ', jns_perawatan.nm_perawatan) as nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'IGD001') AS nm_tindakan1,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'IGD001' THEN 1 ELSE 0 END), 0) AS IGD001,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'IGD001' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaIGD001,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'IGD001' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'IGD001' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalIGD001,   " +
"                       " +
"                    (SELECT concat(jns_perawatan.kd_jenis_prw, ' - ', jns_perawatan.nm_perawatan) as nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'IGD003') AS nm_tindakan2,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'IGD003' THEN 1 ELSE 0 END), 0) AS IGD003,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'IGD003' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaIGD003,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'IGD003' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'IGD003' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalIGD003,   " +
"                       " +
"                    (SELECT concat(jns_perawatan.kd_jenis_prw, ' - ', jns_perawatan.nm_perawatan) as nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'MD0011') AS nm_tindakan3,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'MD0011' THEN 1 ELSE 0 END), 0) AS MD0011,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'MD0011' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaMD0011,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'MD0011' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'MD0011' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalMD0011,   " +
"                       " +
"                    'RAWAT JALAN' AS lokasi   " +
"                       " +
"                    FROM    " +
"                        dokter dr   " +
"                        LEFT JOIN rawat_jl_drpr rj    " +
"                            ON rj.kd_dokter = dr.kd_dokter    " +
"                            AND rj.tgl_perawatan BETWEEN ? AND ?  " +
"                        LEFT JOIN jns_perawatan jp    " +
"                            ON rj.kd_jenis_prw = jp.kd_jenis_prw    " +
"                       " +
"                    WHERE    " +
"                        dr.kd_dokter IN (   " +
"                            'D0000015', 'D0000016', 'D0000028', 'D0000043',    " +
"                            'D0000041', 'D0000042', 'D0000045', 'D0000044',    " +
"                            'D0000046', 'D0000067', 'D0000065', 'D0000064',    " +
"                            'D0000070', 'D0000027', 'D0000035'   " +
"                        )   " +
"                    GROUP BY dr.kd_dokter, dr.nm_dokter   " +
"                       " +
"                    UNION ALL   " +
"                       " +
"                    SELECT    " +
"                    dr.kd_dokter,   " +
"                    dr.nm_dokter,   " +
"                    (SELECT concat(jns_perawatan_inap.kd_jenis_prw, ' - ', jns_perawatan_inap.nm_perawatan) as nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'ADM013') AS nm_tindakan1,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'ADM013' THEN 1 ELSE 0 END), 0) AS ADM013,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'ADM013' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaADM013,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'ADM013' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'ADM013' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalADM013,   " +
"                       " +
"                    (SELECT concat(jns_perawatan_inap.kd_jenis_prw, ' - ', jns_perawatan_inap.nm_perawatan) as nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'TN2086') AS nm_tindakan2,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TN2086' THEN 1 ELSE 0 END), 0) AS TN2086,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TN2086' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaTN2086,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TN2086' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TN2086' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalTN2086,   " +
"                       " +
"                    (SELECT concat(jns_perawatan_inap.kd_jenis_prw, ' - ', jns_perawatan_inap.nm_perawatan) as nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'VS0002') AS nm_tindakan3,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'VS0002' THEN 1 ELSE 0 END), 0) AS VS0002,   " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'VS0002' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaVS0002,   " +
"                    COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'VS0002' THEN 1 ELSE 0 END), 0) *    " +
"                    COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'VS0002' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalVS0002,   " +
"                       " +
"                    'RAWAT INAP' AS lokasi   " +
"                       " +
"                    FROM    " +
"                        dokter dr   " +
"                        LEFT JOIN rawat_inap_drpr rj    " +
"                            ON rj.kd_dokter = dr.kd_dokter    " +
"                            AND rj.tgl_perawatan BETWEEN ? AND ? " +
"                        LEFT JOIN jns_perawatan_inap jp    " +
"                            ON rj.kd_jenis_prw = jp.kd_jenis_prw    " +
"                       " +
"                    WHERE    " +
"                        dr.kd_dokter IN (   " +
"                            'D0000015', 'D0000016', 'D0000028', 'D0000043',    " +
"                            'D0000041', 'D0000042', 'D0000045', 'D0000044',    " +
"                            'D0000046', 'D0000067', 'D0000065', 'D0000064',    " +
"                            'D0000070', 'D0000027', 'D0000035'   " +
"                        )   " +
"                    GROUP BY dr.kd_dokter, dr.nm_dokter; ";

                ps = koneksi.prepareStatement(query);
                for (int i = 1; i <= 6; i++) {
                    ps.setString(i, startDate);
                    ps.setString(++i, endDate);
                }

                rs = ps.executeQuery();

                int i = 1;
                String lastGolongan = "";
                boolean isFirstRow = true; // Flag untuk menandai baris pertama

                while (rs.next()) {  
                    String currentGolongan = rs.getString("lokasi");
                    String currentTindakan1 = rs.getString("nm_tindakan1");
                    String currentTindakan2 = rs.getString("nm_tindakan2");
                    String currentTindakan3 = rs.getString("nm_tindakan3");

                    // Jika ini adalah baris pertama atau golongan berubah, tampilkan golongan terlebih dahulu
                    if (isFirstRow || !currentGolongan.equals(lastGolongan)) {
                        htmlContent.append("<tr class='isi' bgcolor='#FAAFB9'>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>"+ currentGolongan +"</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan1 + "</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan2 + "</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan3 + "</b></td>");
                        htmlContent.append("<td colspan='4'></td>");
                        htmlContent.append("</tr>");

                        lastGolongan = currentGolongan;
                        isFirstRow = false; // Hanya berlaku untuk baris pertama
                    }

                    // Menampilkan data dokter
                    htmlContent.append("<tr class='isi'>");
                    htmlContent.append("<td valign='middle' align='center'>" + i + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("kd_dokter") + "</td>");
                    htmlContent.append("<td valign='middle' align='left'>" + rs.getString("nm_dokter") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("BR0006") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("hargaBR0006") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("totalBR0006") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("BR006") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("hargaBR006") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("totalBR006") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("TM0012") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("hargaTM0012") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("totalTM0012") + "</td>");
                    htmlContent.append("</tr>");

                    i++;
                }


            } else if (cmbLokasi.getSelectedItem() == "JIWA"){
                htmlContent.append(      
                    "<tr class='isi'>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='2%' >No.</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='5%' >Kode Dokter</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%' >Nama Dokter</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Harga</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Harga</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Harga</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Harga</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Harga</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Harga</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Harga Tindakan</td>"+
                        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='4%' >Total Harga</td>"+
                    "</tr>"
                );
                String query = 
                    "SELECT    " +
                    "dr.kd_dokter,   " +
                    "dr.nm_dokter,   " +
                    "(SELECT jns_perawatan.nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'ADM011') AS nm_tindakan1,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'ADM011' THEN 1 ELSE 0 END), 0) AS jml_tindakan1,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'ADM011' THEN jp.total_byrdrpr ELSE 0 END), 0) AS harga_tindakan1,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'ADM011' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'ADM011' THEN jp.total_byrdrpr ELSE 0 END), 0) AS ttl_harga1,   " +
                    "   " +
                    "(SELECT jns_perawatan.nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'ADM017') AS nm_tindakan2,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'ADM017' THEN 1 ELSE 0 END), 0) AS jml_tindakan2,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'ADM017' THEN jp.total_byrdrpr ELSE 0 END), 0) AS harga_tindakan2,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'ADM017' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'ADM017' THEN jp.total_byrdrpr ELSE 0 END), 0) AS ttl_harga2,   " +
                    "   " +
                    "(SELECT jns_perawatan.nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'MD0018') AS nm_tindakan3,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'MD0018' THEN 1 ELSE 0 END), 0) AS jml_tindakan3,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'MD0018' THEN jp.total_byrdrpr ELSE 0 END), 0) AS harga_tindakan3,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'MD0018' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'MD0018' THEN jp.total_byrdrpr ELSE 0 END), 0) AS ttl_harga3,   " +
                    " " +
                    "   " +
                    "(SELECT jns_perawatan.nm_perawatan FROM jns_perawatan WHERE jns_perawatan.kd_jenis_prw = 'TM0010') AS nm_tindakan4,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TM0010' THEN 1 ELSE 0 END), 0) AS jml_tindakan4,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TM0010' THEN jp.total_byrdrpr ELSE 0 END), 0) AS harga_tindakan4,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TM0010' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TM0010' THEN jp.total_byrdrpr ELSE 0 END), 0) AS ttl_harga4,  " +
                    "   " +
                    "'' AS nm_tindakan5,   " +
                    "'' AS jml_tindakan5, " +
                    "'' AS harga_tindakan5,    " +
                    "'' AS ttl_harga5,    " +
                    "   " +
                    "'' AS nm_tindakan6,   " +
                    "'' AS jml_tindakan6, " +
                    "'' AS harga_tindakan6,    " +
                    "'' AS ttl_harga6,  " +
                    " " +
                    "'' AS nm_tindakan7,   " +
                    "'' AS jml_tindakan7, " +
                    "'' AS harga_tindakan7,    " +
                    "'' AS ttl_harga7,   " +
                    "   " +
                    "'RAJAL' AS lokasi   " +
                    "   " +
                    "FROM    " +
                    "    dokter dr   " +
                    "    LEFT JOIN rawat_jl_drpr rj    " +
                    "        ON rj.kd_dokter = dr.kd_dokter    " +
                    "        AND rj.tgl_perawatan BETWEEN ? AND ? " +
                    "    LEFT JOIN jns_perawatan jp    " +
                    "        ON rj.kd_jenis_prw = jp.kd_jenis_prw    " +
                    "   " +
                    "WHERE    " +
                    "    dr.nm_dokter LIKE '%sp.kj%' " +
                    "GROUP BY dr.kd_dokter, dr.nm_dokter   " +
                    "   " +
                    "UNION ALL   " +
                    "   " +
                    "SELECT    " +
                    "dr.kd_dokter,   " +
                    "dr.nm_dokter,   " +
                    "(SELECT jns_perawatan_inap.nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'TM0026') AS nm_tindakan1,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TM0026' THEN 1 ELSE 0 END), 0) AS TM0026,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TM0026' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaTM0026,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TM0026' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TM0026' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalTM0026,   " +
                    "   " +
                    "(SELECT jns_perawatan_inap.nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'TN1383') AS nm_tindakan2,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TN1383' THEN 1 ELSE 0 END), 0) AS TN1383,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TN1383' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaTN1383,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TN1383' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TN1383' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalTN1383,   " +
                    "   " +
                    "(SELECT jns_perawatan_inap.nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'TN2060') AS nm_tindakan3,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TN2060' THEN 1 ELSE 0 END), 0) AS TN2060,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TN2060' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaTN2060,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TN2060' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TN2060' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalTN2060,   " +
                    " " +
                    "(SELECT jns_perawatan_inap.nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'TN2086') AS nm_tindakan1,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TN2086' THEN 1 ELSE 0 END), 0) AS TN2086,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TN2086' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaTN2086,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'TN2086' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'TN2086' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalTN2086,   " +
                    "   " +
                    "(SELECT jns_perawatan_inap.nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'VDM004') AS nm_tindakan2,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'VDM004' THEN 1 ELSE 0 END), 0) AS VDM004,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'VDM004' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaVDM004,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'VDM004' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'VDM004' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalVDM004,   " +
                    "   " +
                    "(SELECT jns_perawatan_inap.nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'VS0001') AS nm_tindakan3,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'VS0001' THEN 1 ELSE 0 END), 0) AS VS0001,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'VS0001' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaVS0001,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'VS0001' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'VS0001' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalVS0001,  " +
                    " " +
                    "(SELECT jns_perawatan_inap.nm_perawatan FROM jns_perawatan_inap WHERE jns_perawatan_inap.kd_jenis_prw = 'VS0006') AS nm_tindakan3,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'VS0006' THEN 1 ELSE 0 END), 0) AS VS0006,   " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'VS0006' THEN jp.total_byrdrpr ELSE 0 END), 0) AS hargaVS0006,   " +
                    "COALESCE(SUM(CASE WHEN rj.kd_jenis_prw = 'VS0006' THEN 1 ELSE 0 END), 0) *    " +
                    "COALESCE(MAX(CASE WHEN jp.kd_jenis_prw = 'VS0006' THEN jp.total_byrdrpr ELSE 0 END), 0) AS totalVS0006,  " +
                    "   " +
                    "'RANAP' AS lokasi   " +
                    "   " +
                    "FROM    " +
                    "    dokter dr   " +
                    "    LEFT JOIN rawat_inap_drpr rj    " +
                    "        ON rj.kd_dokter = dr.kd_dokter    " +
                    "        AND rj.tgl_perawatan BETWEEN ? AND ? " +
                    "    LEFT JOIN jns_perawatan_inap jp    " +
                    "        ON rj.kd_jenis_prw = jp.kd_jenis_prw    " +
                    "   " +
                    "WHERE    " +
                    "    dr.nm_dokter LIKE '%sp.kj%' " +
                    "GROUP BY dr.kd_dokter, dr.nm_dokter; ";

                ps = koneksi.prepareStatement(query);
                for (int i = 1; i <= 4; i++) {
                    ps.setString(i, startDate);
                    ps.setString(++i, endDate);
                }

                rs = ps.executeQuery();

                int i = 1;
                String lastGolongan = ""; 
                boolean isFirstRow = true;
                
                while (rs.next()) {  
                    String currentGolongan = rs.getString("lokasi");
                    String currentTindakan1 = rs.getString("nm_tindakan1");
                    String currentTindakan2 = rs.getString("nm_tindakan2");
                    String currentTindakan3 = rs.getString("nm_tindakan3");
                    String currentTindakan4 = rs.getString("nm_tindakan4");
                    String currentTindakan5 = rs.getString("nm_tindakan5");
                    String currentTindakan6 = rs.getString("nm_tindakan6");
                    String currentTindakan7 = rs.getString("nm_tindakan7");

                    // Jika ini adalah baris pertama atau golongan berubah, tampilkan golongan terlebih dahulu
                    if (isFirstRow || !currentGolongan.equals(lastGolongan)) {
                        htmlContent.append("<tr class='isi' bgcolor='#FAAFB9'>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>"+ currentGolongan +"</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan1 + "</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan2 + "</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan3 + "</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan4 + "</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan5 + "</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan6 + "</b></td>");
                        htmlContent.append("<td valign='middle' align='center' bgcolor='#FAAFB9' colspan='3'><b>" + currentTindakan7 + "</b></td>");
                        htmlContent.append("<td colspan='4'></td>");
                        htmlContent.append("</tr>");

                        lastGolongan = currentGolongan;
                        isFirstRow = false; // Hanya berlaku untuk baris pertama
                    }
                    
                    // Menampilkan data dokter
                    htmlContent.append("<tr class='isi'>");
                    htmlContent.append("<td valign='middle' align='center'>" + i + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("kd_dokter") + "</td>");
                    htmlContent.append("<td valign='middle' align='left'>" + rs.getString("nm_dokter") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("jml_tindakan1") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("harga_tindakan1") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("ttl_harga1") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("jml_tindakan2") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("harga_tindakan2") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("ttl_harga2") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("jml_tindakan3") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("harga_tindakan3") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("ttl_harga3") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("jml_tindakan4") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("harga_tindakan4") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("ttl_harga4") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("jml_tindakan5") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("harga_tindakan5") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("ttl_harga5") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("jml_tindakan6") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("harga_tindakan6") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("ttl_harga6") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("jml_tindakan7") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("harga_tindakan7") + "</td>");
                    htmlContent.append("<td valign='middle' align='center'>" + rs.getString("ttl_harga7") + "</td>");
                    htmlContent.append("</tr>");

                    i++;
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        LoadHTML.setText("<html><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>" +
        htmlContent.toString() + "</table></html>");

        this.setCursor(Cursor.getDefaultCursor());
    }

//    private void prosesCari() {
//        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
//        try {
//            htmlContent = new StringBuilder();
//
//                htmlContent.append(      
//                    "<tr class='isi'>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center' width='2%' rowspan='3'>No.</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%' rowspan='3'>Nama Obat</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%' rowspan='3'>Harga</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center' width='55%' colspan='16'>Lokasi</td>"+
//                    "</tr>"+  
//                    "<tr class='isi'>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Farmasi Rajal</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Farmasi Ranap</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Farmasi IBS</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Farmasi IGD</td>"+
//                    "</tr>"+
//                    "<tr class='isi'>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Awal</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Mutasi Masuk</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Mutasi Keluar</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Akhir</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Awal</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Mutasi Masuk</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Mutasi Keluar</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Akhir</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Awal</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Mutasi Masuk</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Mutasi Keluar</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Akhir</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Awal</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Mutasi Masuk</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Mutasi Keluar</td>"+
// "<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Akhir</td>"+
//                    "</tr>"
//                );
//
//                // Ambil tanggal dari komponen UI dan konversi ke string format SQL
//                String startDate = Valid.SetTgl(Tgl1.getSelectedItem().toString());
//                String endDate = Valid.SetTgl(Tgl2.getSelectedItem().toString());
//
//                ps = koneksi.prepareStatement("SELECT " +
//                       "riwayat_barang_medis.kode_brng, " +
//                       "databarang.nama_brng, " +
//                       "databarang.utama " +
//                       "FROM riwayat_barang_medis " +
//                       "INNER JOIN databarang ON riwayat_barang_medis.kode_brng = databarang.kode_brng " +
//                       "WHERE riwayat_barang_medis.tanggal BETWEEN '" + startDate + "' AND '" + endDate + "' " +
//                       "GROUP BY riwayat_barang_medis.kode_brng, databarang.nama_brng, databarang.utama " +
//                       "ORDER BY riwayat_barang_medis.kode_brng ASC");
//                try {
//                    rs=ps.executeQuery();
//                    i=1;
//                    while(rs.next()){
// stokawal=0;stokakhir=0;
// stokawal2=0;stokakhir2=0;
// stokawal3=0;stokakhir3=0;
// stokawal4=0;stokakhir4=0;
// masuk=0;keluar=0;
// masuk2=0;keluar2=0;
// masuk3=0;keluar3=0;
// masuk4=0;keluar4=0;
//
// stokawal=Sequel.cariInteger(
//         "SELECT rbm.stok_awal  " +
//         "     FROM riwayat_barang_medis rbm  " +
//         "     WHERE rbm.kd_bangsal = 'AP'   " +
//         "     AND rbm.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND rbm.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// masuk=Sequel.cariInteger(
//         "SELECT SUM(riwayat_barang_medis.masuk)  " +
//         "     FROM riwayat_barang_medis  " +
//         "     WHERE riwayat_barang_medis.kd_bangsal = 'AP'   " +
//         "     AND riwayat_barang_medis.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND riwayat_barang_medis.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// keluar=Sequel.cariInteger(
//         "SELECT SUM(riwayat_barang_medis.keluar)  " +
//         "     FROM riwayat_barang_medis  " +
//         "     WHERE riwayat_barang_medis.kd_bangsal = 'AP'   " +
//         "     AND riwayat_barang_medis.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND riwayat_barang_medis.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// stokakhir=Sequel.cariInteger(
//         "SELECT rbm.stok_akhir  " +
//         "     FROM riwayat_barang_medis rbm  " +
//         "     WHERE rbm.kd_bangsal = 'AP'   " +
//         "     AND rbm.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND rbm.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// stokawal2=Sequel.cariInteger(
//         "SELECT rbm.stok_awal  " +
//         "     FROM riwayat_barang_medis rbm  " +
//         "     WHERE rbm.kd_bangsal = 'FRI'   " +
//         "     AND rbm.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND rbm.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// masuk2=Sequel.cariInteger(
//         "SELECT SUM(riwayat_barang_medis.masuk)  " +
//         "     FROM riwayat_barang_medis  " +
//         "     WHERE riwayat_barang_medis.kd_bangsal = 'FRI'   " +
//         "     AND riwayat_barang_medis.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND riwayat_barang_medis.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// keluar2=Sequel.cariInteger(
//         "SELECT SUM(riwayat_barang_medis.keluar)  " +
//         "     FROM riwayat_barang_medis  " +
//         "     WHERE riwayat_barang_medis.kd_bangsal = 'FRI'   " +
//         "     AND riwayat_barang_medis.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND riwayat_barang_medis.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// stokakhir2=Sequel.cariInteger(
//         "SELECT rbm.stok_akhir  " +
//         "     FROM riwayat_barang_medis rbm  " +
//         "     WHERE rbm.kd_bangsal = 'FRI'   " +
//         "     AND rbm.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND rbm.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// stokawal3=Sequel.cariInteger(
//         "SELECT rbm.stok_awal  " +
//         "     FROM riwayat_barang_medis rbm  " +
//         "     WHERE rbm.kd_bangsal = 'FIBS'   " +
//         "     AND rbm.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND rbm.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// masuk3=Sequel.cariInteger(
//         "SELECT SUM(riwayat_barang_medis.masuk)  " +
//         "     FROM riwayat_barang_medis  " +
//         "     WHERE riwayat_barang_medis.kd_bangsal = 'FIBS'   " +
//         "     AND riwayat_barang_medis.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND riwayat_barang_medis.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// keluar3=Sequel.cariInteger(
//         "SELECT SUM(riwayat_barang_medis.keluar)  " +
//         "     FROM riwayat_barang_medis  " +
//         "     WHERE riwayat_barang_medis.kd_bangsal = 'FIBS'   " +
//         "     AND riwayat_barang_medis.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND riwayat_barang_medis.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// stokakhir3=Sequel.cariInteger(
//         "SELECT rbm.stok_akhir  " +
//         "     FROM riwayat_barang_medis rbm  " +
//         "     WHERE rbm.kd_bangsal = 'FIBS'   " +
//         "     AND rbm.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND rbm.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// stokawal4=Sequel.cariInteger(
//         "SELECT rbm.stok_awal  " +
//         "     FROM riwayat_barang_medis rbm  " +
//         "     WHERE rbm.kd_bangsal = 'FIG'   " +
//         "     AND rbm.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND rbm.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// masuk4=Sequel.cariInteger(
//         "SELECT SUM(riwayat_barang_medis.masuk)  " +
//         "     FROM riwayat_barang_medis  " +
//         "     WHERE riwayat_barang_medis.kd_bangsal = 'FIG'   " +
//         "     AND riwayat_barang_medis.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND riwayat_barang_medis.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// keluar4=Sequel.cariInteger(
//         "SELECT SUM(riwayat_barang_medis.keluar)  " +
//         "     FROM riwayat_barang_medis  " +
//         "     WHERE riwayat_barang_medis.kd_bangsal = 'FIG'   " +
//         "     AND riwayat_barang_medis.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND riwayat_barang_medis.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// stokakhir4=Sequel.cariInteger(
//         "SELECT rbm.stok_akhir  " +
//         "     FROM riwayat_barang_medis rbm  " +
//         "     WHERE rbm.kd_bangsal = 'FIG'   " +
//         "     AND rbm.kode_brng = '"+rs.getString("kode_brng")+"'  " +
//         "     AND rbm.tanggal BETWEEN '"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+"' "+
//         "and '"+Valid.SetTgl(Tgl2.getSelectedItem()+"")+"' ");
// 
// htmlContent.append(
//     "<tr class='isi'>"+
//         "<td valign='middle' align='center'>"+i+"</td>"+
//         "<td valign='middle' align='left'>"+rs.getString("nama_brng")+"</td>"+
//         "<td valign='middle' align='center'>"+rs.getString("utama")+"</td>"+
//         "<td valign='middle' align='center'>"+stokawal+"</td>"+
//         "<td valign='middle' align='center'>"+masuk+"</td>"+
//         "<td valign='middle' align='center'>"+keluar+"</td>"+
//         "<td valign='middle' align='center'>"+stokakhir+"</td>"+
//         "<td valign='middle' align='center'>"+stokawal2+"</td>"+
//         "<td valign='middle' align='center'>"+masuk2+"</td>"+
//         "<td valign='middle' align='center'>"+keluar2+"</td>"+
//         "<td valign='middle' align='center'>"+stokakhir2+"</td>"+
//         "<td valign='middle' align='center'>"+stokawal3+"</td>"+
//         "<td valign='middle' align='center'>"+masuk3+"</td>"+
//         "<td valign='middle' align='center'>"+keluar3+"</td>"+
//         "<td valign='middle' align='center'>"+stokakhir3+"</td>"+
//         "<td valign='middle' align='center'>"+stokawal4+"</td>"+
//         "<td valign='middle' align='center'>"+masuk4+"</td>"+
//         "<td valign='middle' align='center'>"+keluar4+"</td>"+
//         "<td valign='middle' align='center'>"+stokakhir4+"</td>"+
//     "</tr>"
// );
// i++;
//                    }
//                } catch (Exception e) {
//                    System.out.println("Notif : "+e);
//                } finally{
//                    if(rs!=null){
// rs.close();
//                    }
//                    if(ps!=null){
// ps.close();
//                    }
//                } 
////            }
//            
//            LoadHTML.setText(
//                    "<html>"+
//                      "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
//                       htmlContent.toString()+
//                      "</table>"+
//                    "</html>");
//        } catch (Exception e) {
//            System.out.println("laporan.DlgRL4A.prosesCari() 5 : "+e);
//        } 
//        this.setCursor(Cursor.getDefaultCursor());
//        
//    }
    
    public void isCek(){
        BtnPrint.setEnabled(akses.getdemografi_umur_kunjungan());
    }
    
//    private void isForm(){
//        if(ChkInput.isSelected()==true){
//            ChkInput.setVisible(false);
//            PanelInput.setPreferredSize(new Dimension(WIDTH,126));
//            FormInput.setVisible(true);      
//            ChkInput.setVisible(true);
//        }else if(ChkInput.isSelected()==false){           
//            ChkInput.setVisible(false);            
//            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
//            FormInput.setVisible(false);      
//            ChkInput.setVisible(true);
//        }
//    }
}
