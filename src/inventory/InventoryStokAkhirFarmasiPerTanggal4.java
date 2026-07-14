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
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.FileOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.awt.Cursor;
import java.awt.Desktop;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

// Apache POI versi lama (HSSF / XLS)
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;


public class InventoryStokAkhirFarmasiPerTanggal4 extends javax.swing.JDialog {
    private final validasi Valid=new validasi();
    private final Connection koneksi=koneksiDB.condb();
    private DlgCariPoli poli=new DlgCariPoli(null,false);
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private DlgKabupaten kabupaten=new DlgKabupaten(null,false);
    private DlgKecamatan kecamatan=new DlgKecamatan(null,false);
    private DlgKelurahan kelurahan=new DlgKelurahan(null,false);
    private DlgCariBangsal bangsal=new DlgCariBangsal(null,false);
    private javax.swing.JEditorPane LoadHTML2 = new javax.swing.JEditorPane();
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
    public InventoryStokAkhirFarmasiPerTanggal4(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        System.out.println(">>> BUILD v9 (depo Gudang Umum) <<<");
        
        
        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML2.setContentType("text/html");
        LoadHTML2.setEditable(false);
        LoadHTML2.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
        );
        Document doc = kit.createDefaultDocument();
        LoadHTML2.setDocument(doc);
        // --- Perbaikan glitch/bayangan popup ---
        LoadHTML2.setOpaque(true);
        LoadHTML2.setBackground(java.awt.Color.WHITE);
        LoadHTML2.setDoubleBuffered(true);
        LoadHTML2.setBorder(null);
        Scroll.setViewportView(LoadHTML2); // ganti widget.editorpane dgn JEditorPane standar
        // Popup dropdown dibuat heavyweight HANYA untuk combo di form ini (bukan global)
        cmbLokasi.setLightWeightPopupEnabled(false);
        cmbDepo.setLightWeightPopupEnabled(false);
        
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
        
        cmbLokasi.addItemListener(e -> {
    if (e.getStateChange() == ItemEvent.SELECTED) {
        String lokasi = cmbLokasi.getSelectedItem().toString();

        // Depo aktif untuk Gudang Farmasi & Gudang Umum (model menyesuaikan)
        if ("Gudang Farmasi".equalsIgnoreCase(lokasi)) {
            cmbDepo.setModel(new javax.swing.DefaultComboBoxModel(new String[] {
                "Farmasi Kompre", "Farmasi Rawat Inap", "Farmasi IGD", "Farmasi PW", "Gudang Farmasi" }));
            cmbDepo.setEnabled(true);
        } else if ("Gudang Umum".equalsIgnoreCase(lokasi)) {
            cmbDepo.setModel(new javax.swing.DefaultComboBoxModel(new String[] {
                "Gudang Umum", "Depo IPSRS Non Medis", "MDSI" }));
            cmbDepo.setEnabled(true);
        } else {
            cmbDepo.setEnabled(false);
            cmbDepo.setSelectedIndex(-1); // hapus pilihan
        }
    }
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
        cmbDepo = new widget.ComboBox();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Inventory Barang Per Gudang ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        cmbLokasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Gudang Farmasi", "Gudang Umum", "Gudang Gizi" }));
        cmbLokasi.setName("cmbLokasi"); // NOI18N
        cmbLokasi.setPreferredSize(new java.awt.Dimension(150, 23));
        cmbLokasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbLokasiKeyPressed(evt);
            }
        });
        panelisi1.add(cmbLokasi);

        cmbDepo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Farmasi Kompre", "Farmasi Rawat Inap", "Farmasi IGD", "Farmasi PW", "Gudang Farmasi" }));
        cmbDepo.setName("cmbDepo"); // NOI18N
        cmbDepo.setPreferredSize(new java.awt.Dimension(150, 23));
        panelisi1.add(cmbDepo);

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

    private int countPlaceholders(String sql) {
    int n = 0;
    boolean inQuote = false;
    for (int i = 0; i < sql.length(); i++) {
        char c = sql.charAt(i);
        if (c == '\'') inQuote = !inQuote;
        if (c == '?' && !inQuote) n++;
    }
    return n;
}

    
    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
      this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

    try {
        /* =========================================================
           A. CETAK HTML (fungsi lama tetap dipakai)
           ========================================================= */
        File g = new File("file2.css");            
        BufferedWriter bg = new BufferedWriter(new FileWriter(g));
        bg.write(
            ".isi td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;"
           +"border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
            ".isi2 td{font: 11px tahoma;height:12px;background: #ffffff;color:#323232;}"+                    
            ".isi3 td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;"
           +"border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
            ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;"
           +"background: #ffffff;color:#323232;}"
        );
        bg.close();
        
        File f = new File("rl4b.html");            
        BufferedWriter bw = new BufferedWriter(new FileWriter(f));            
        bw.write(
            LoadHTML2.getText().replaceAll(
                "<head>",
                "<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                    "<tr class='isi2'>"+
                        "<td valign='top' align='center'>"+
                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                            "<font size='2' face='Tahoma'>INVENTORY STOK AKHIR "
                            +cmbLokasi.getSelectedItem().toString()+
                            "<br>PERIODE "+Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem()+
                            "<br><br></font>"+        
                        "</td>"+
                    "</tr>"+
                "</table>"
            )
        );
        bw.close();  
        Desktop.getDesktop().browse(f.toURI());

        /* =========================================================
           B. EXPORT EXCEL (HSSF / POI lama)
           ========================================================= */

        // Validasi tanggal
        if (Tgl1.getDate() == null || Tgl2.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Tanggal awal dan akhir harus dipilih!");
            return;
        }

        // Tentukan SQL sesuai pilihan lokasi (sama seperti prosesCariGudang)
        String pilihan = (cmbLokasi.getSelectedItem() == null) ? "" : cmbLokasi.getSelectedItem().toString().trim();
        String sql;
        if ("Gudang Farmasi".equalsIgnoreCase(pilihan)) {
            sql = getQueryFarmasi();
        } else if ("Gudang Gizi".equalsIgnoreCase(pilihan)) {
            sql = getQueryGizi();
        } else {
            sql = getQueryUmum();
        }

        // Parameter tanggal
        String tglAwal  = Valid.SetTgl(Tgl1.getSelectedItem().toString()) + " 00:00:00";
        String tglAkhir = Valid.SetTgl(Tgl2.getSelectedItem().toString()) + " 23:59:59";

        // Workbook XLS (POI lama)
        HSSFWorkbook wb = new HSSFWorkbook();
        HSSFSheet sheet = wb.createSheet("Stok Akhir");

        // Style Header
        HSSFFont headerFont = wb.createFont();
        headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

        HSSFCellStyle headerStyle = wb.createCellStyle();
        headerStyle.setFont(headerFont);

        // Style Angka
        HSSFCellStyle numberStyle = wb.createCellStyle();
        numberStyle.setDataFormat(wb.createDataFormat().getFormat("#,##0.00"));

        // Header kolom Excel (sesuai kartu stok)
        String[] kolom = {
            "No", "Kode Barang", "Nama Barang", "Satuan",
            "Stok Awal", "Nilai Stok Awal",
            "Masuk", "Nilai Masuk",
            "Keluar", "Nilai Keluar",
            "Stok Akhir", "Nilai Stok Akhir"
        };

        HSSFRow head = sheet.createRow(0);
        for (int i = 0; i < kolom.length; i++) {
            HSSFCell c = head.createCell((short) i);
            c.setCellValue(kolom[i]);
            c.setCellStyle(headerStyle);
        }

        // Eksekusi query + binding parameter otomatis
        PreparedStatement ps = koneksi.prepareStatement(sql);
        int totalParams = countPlaceholders(sql);

        // 4 param tanggal pertama (awal, akhir, awal2, akhir2)
        if (totalParams >= 1) ps.setString(1, tglAwal);
        if (totalParams >= 2) ps.setString(2, tglAkhir);
        if (totalParams >= 3) ps.setString(3, tglAwal);
        if (totalParams >= 4) ps.setString(4, tglAkhir);
        // Param ke-5 = kd_bangsal (Gudang Farmasi / Gudang Umum)
        if (totalParams >= 5) {
            String kdBangsalX = "GD";
            if ("Gudang Umum".equalsIgnoreCase(pilihan)) {
                kdBangsalX = "9902";
                if (cmbDepo != null && cmbDepo.getSelectedItem() != null) {
                    switch (cmbDepo.getSelectedItem().toString()) {
                        case "Gudang Umum":          kdBangsalX = "9902"; break;
                        case "Depo IPSRS Non Medis": kdBangsalX = "9818"; break;
                        case "MDSI":                 kdBangsalX = "9820"; break;
                    }
                }
            } else if ("Gudang Farmasi".equalsIgnoreCase(pilihan)) {
                kdBangsalX = "GD";
                if (cmbDepo != null && cmbDepo.getSelectedItem() != null) {
                    switch (cmbDepo.getSelectedItem().toString()) {
                        case "Farmasi Kompre":      kdBangsalX = "APK"; break;
                        case "Farmasi Rawat Inap":  kdBangsalX = "FRI"; break;
                        case "Farmasi IGD":         kdBangsalX = "FIG"; break;
                        case "Farmasi PW":          kdBangsalX = "AP";  break;
                        case "Gudang Farmasi":      kdBangsalX = "GD";  break;
                    }
                }
            }
            ps.setString(5, kdBangsalX);
        }

        ResultSet rs = ps.executeQuery();

        // tulis data ke excel
        int rowIndex = 1;
        while (rs.next()) {
            double stokAwal    = rs.getDouble("stok_awal");
            double nilaiAwal   = rs.getDouble("total_nilai_stok_awal");
            double masuk       = rs.getDouble("total_masuk");
            double nilaiMasuk  = rs.getDouble("total_nilai_masuk");
            double keluar      = rs.getDouble("total_keluar");
            double nilaiKeluar = rs.getDouble("total_nilai_keluar");
            double sisa        = rs.getDouble("total_sisa");
            double nilaiSisa   = rs.getDouble("total_nilai_sisa");

            // Filter: hanya barang yang punya stok/ transaksi
            if (stokAwal == 0 && masuk == 0 && keluar == 0 && sisa == 0) {
                continue;
            }

            HSSFRow row = sheet.createRow(rowIndex);

           row.createCell((short)0).setCellValue((double)rowIndex);
row.createCell((short)1).setCellValue(rs.getString("kode_brng"));
row.createCell((short)2).setCellValue(rs.getString("nama_brng"));
row.createCell((short)3).setCellValue(rs.getString("satuan"));

HSSFCell c4 = row.createCell((short)4);
c4.setCellValue(stokAwal);
c4.setCellStyle(numberStyle);

HSSFCell c5 = row.createCell((short)5);
c5.setCellValue(nilaiAwal);
c5.setCellStyle(numberStyle);

HSSFCell c6 = row.createCell((short)6);
c6.setCellValue(masuk);
c6.setCellStyle(numberStyle);

HSSFCell c7 = row.createCell((short)7);
c7.setCellValue(nilaiMasuk);
c7.setCellStyle(numberStyle);

HSSFCell c8 = row.createCell((short)8);
c8.setCellValue(keluar);
c8.setCellStyle(numberStyle);

HSSFCell c9 = row.createCell((short)9);
c9.setCellValue(nilaiKeluar);
c9.setCellStyle(numberStyle);

HSSFCell c10 = row.createCell((short)10);
c10.setCellValue(sisa);
c10.setCellStyle(numberStyle);

HSSFCell c11 = row.createCell((short)11);
c11.setCellValue(nilaiSisa);
c11.setCellStyle(numberStyle);

            rowIndex++;
        }

        rs.close();
        ps.close();

        // Autosize kolom
        for (int i = 0; i < kolom.length; i++) {
            sheet.autoSizeColumn((short) i);
        }

        // Simpan file XLS
        String namaFile = "INVENTORY_STOK_AKHIR_"
                + Valid.SetTgl(Tgl2.getSelectedItem().toString()) + ".xls";

        FileOutputStream out = new FileOutputStream(namaFile);
        wb.write(out);
        out.flush();
        out.close();

        JOptionPane.showMessageDialog(null, "Export Excel berhasil disimpan:\n" + namaFile);

    } catch (Exception e) {
        System.out.println("Notifikasi Print Excel : " + e);
        JOptionPane.showMessageDialog(null, "Gagal export Excel:\n" + e.getMessage());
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
    prosesCariGudang();
}//GEN-LAST:event_btnCariActionPerformed

private void btnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            btnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, Tgl2, BtnPrint);
        }
}//GEN-LAST:event_btnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        prosesCariGudang();
    }//GEN-LAST:event_formWindowOpened

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        prosesCariGudang();
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{

        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void cmbLokasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbLokasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbLokasiKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            InventoryStokAkhirFarmasiPerTanggal4 dialog = new InventoryStokAkhirFarmasiPerTanggal4(new javax.swing.JFrame(), true);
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
    private widget.ComboBox cmbDepo;
    private widget.ComboBox cmbLokasi;
    private widget.InternalFrame internalFrame1;
    private widget.Label label11;
    private widget.Label label18;
    private widget.Label label19;
    private widget.Label label9;
    private widget.panelisi panelisi1;
    // End of variables declaration//GEN-END:variables

    
    
   private void prosesCariGudang() {
    // Validasi tanggal
    if (Tgl1.getDate() == null || Tgl2.getDate() == null) {
        JOptionPane.showMessageDialog(null, "Tanggal awal dan akhir harus dipilih!");
        return;
    }

    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

    String pilihan = (cmbLokasi.getSelectedItem() == null) ? "" : cmbLokasi.getSelectedItem().toString().trim();
    String sql;
    boolean isFarmasi = "Gudang Farmasi".equalsIgnoreCase(pilihan);
    boolean isUmum    = "Gudang Umum".equalsIgnoreCase(pilihan);
    boolean usesBangsal = isFarmasi || isUmum;

    switch (pilihan.toLowerCase()) {
        case "gudang farmasi":
            sql = getQueryFarmasi(); // Punya 5 placeholder (4 tanggal + 1 kd_bangsal)
            break;
        case "gudang gizi":
            sql = getQueryGizi();    // Punya 4 placeholder (tanpa depo)
            break;
        case "gudang umum":
        default:
            sql = getQueryUmum();    // Punya 4 placeholder (tanpa depo)
            break;
    }

    // Formatter angka
    DecimalFormatSymbols symbols = new DecimalFormatSymbols();
    symbols.setGroupingSeparator('.'); // pemisah ribuan
    symbols.setDecimalSeparator(',');  // pemisah desimal
    DecimalFormat dfUang = new DecimalFormat("#,##0.00", symbols);
    DecimalFormat dfQty  = new DecimalFormat("#,##0.##", symbols);

    StringBuilder html = new StringBuilder(2048);
    // Header tabel (mengikuti format kamu sebelumnya)
    html.append(
        "<tr class='isi'>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='2%'  rowspan='2'>No.</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='5%'  rowspan='2'>Kode Barang</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%' rowspan='2'>Nama Barang</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%' rowspan='2'>Satuan</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%' colspan='8'>Stok Awal</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%' colspan='8'>Masuk</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%' colspan='8'>Keluar</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%' colspan='8'>Stok Akhir</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%' rowspan='2'>Jenis Barang</td>"+
        "</tr><tr class='isi'>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>Jumlah</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>Total</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>Jumlah</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>Total</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>Jumlah</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>Total</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>Jumlah</td>"+
        "<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>Total</td>"+
        "</tr>"
    );

    String tglAwal  = Valid.SetTgl(Tgl1.getSelectedItem().toString()) + " 00:00:00";
    String tglAkhir = Valid.SetTgl(Tgl2.getSelectedItem().toString()) + " 23:59:59";

    // Tentukan kd_bangsal Farmasi: default GD, atau map dari cmbDepo
    String kdBangsal = null;
    if (isFarmasi) {
        kdBangsal = "GD"; // default gudang utama
        if (cmbDepo != null && cmbDepo.isEnabled() && cmbDepo.getSelectedItem() != null) {
            String depoText = cmbDepo.getSelectedItem().toString();
            // Mapping teks combo -> kode depo
            switch (depoText) {
                case "Farmasi Kompre":      kdBangsal = "APK"; break; // Apotek Komprehensif
                case "Farmasi Rawat Inap":  kdBangsal = "FRI"; break; // Farmasi Ranap
                case "Farmasi IGD":         kdBangsal = "FIG"; break; // Farmasi IGD
                case "Farmasi PW":          kdBangsal = "AP";  break; // Apotek PW
                case "Gudang Farmasi":      kdBangsal = "GD";  break; // fallback
            }
        }
        // Info baris judul tambahan (opsional)
        html.append("<tr class='isi'><td colspan='33' align='left'><b>Lokasi: Gudang Farmasi (")
            .append(kdBangsal)
            .append(" - ")
        .append(cmbDepo.getSelectedItem().toString())
        .append(")</b></td></tr>");
    } else if (isUmum) {
        kdBangsal = "9902"; // default Gudang Umum
        if (cmbDepo != null && cmbDepo.isEnabled() && cmbDepo.getSelectedItem() != null) {
            switch (cmbDepo.getSelectedItem().toString()) {
                case "Gudang Umum":          kdBangsal = "9902"; break; // Gudang Umum
                case "Depo IPSRS Non Medis": kdBangsal = "9818"; break; // Depo IPSRS Non Medis
                case "MDSI":                 kdBangsal = "9820"; break; // MDSI
            }
        }
        html.append("<tr class='isi'><td colspan='33' align='left'><b>Lokasi: ")
            .append(cmbDepo.getSelectedItem()==null?"Gudang Umum":cmbDepo.getSelectedItem().toString())
            .append(" (").append(kdBangsal).append(")</b></td></tr>");
    }

    final String fKdBangsal = kdBangsal;
    new javax.swing.SwingWorker<String, Void>() {
        @Override
        protected String doInBackground() {
        try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
        // Urutan parameter konsisten:
        // 1-2 : tanggal (untuk CTE harga dalam periode & riwayat)
        // 3-4 : tanggal (untuk fallback harga sebelum periode & CTE lain)
        ps.setString(1, tglAwal);
        ps.setString(2, tglAkhir);
        ps.setString(3, tglAwal);
        ps.setString(4, tglAkhir);

        // Param #5 = kd_bangsal (Gudang Farmasi & Gudang Umum)
        if (usesBangsal) {
            ps.setString(5, fKdBangsal);
        }

        try (ResultSet rs = ps.executeQuery()) {
            int no = 1;
            while (rs.next()) {
                double stokAwal    = rs.getDouble("stok_awal");
                double nilaiAwal   = rs.getDouble("total_nilai_stok_awal");
                double masuk       = rs.getDouble("total_masuk");
                double nilaiMasuk  = rs.getDouble("total_nilai_masuk");
                double keluar      = rs.getDouble("total_keluar");
                double nilaiKeluar = rs.getDouble("total_nilai_keluar");
                double sisa        = rs.getDouble("total_sisa");
                double nilaiSisa   = rs.getDouble("total_nilai_sisa");

                html.append("<tr class='isi'>");
                html.append("<td align='center'>").append(no).append("</td>");
                html.append("<td>").append(rs.getString("kode_brng")).append("</td>");
                html.append("<td>").append(rs.getString("nama_brng")).append("</td>");
                html.append("<td align='center'>").append(rs.getString("satuan")==null?"":rs.getString("satuan")).append("</td>");

                html.append("<td align='center' colspan='4'>").append(dfQty.format(stokAwal)).append("</td>");
                html.append("<td align='right'  colspan='4'>").append(dfUang.format(nilaiAwal)).append("</td>");

                html.append("<td align='center' colspan='4'>").append(dfQty.format(masuk)).append("</td>");
                html.append("<td align='right'  colspan='4'>").append(dfUang.format(nilaiMasuk)).append("</td>");

                html.append("<td align='center' colspan='4'>").append(dfQty.format(keluar)).append("</td>");
                html.append("<td align='right'  colspan='4'>").append(dfUang.format(nilaiKeluar)).append("</td>");

                html.append("<td align='center' colspan='4'>").append(dfQty.format(sisa)).append("</td>");
                html.append("<td align='right'  colspan='4'>").append(dfUang.format(nilaiSisa)).append("</td>");

                // Kolom "Jenis Barang" – isi "-" jika tidak ada field khusus
                html.append("<td align='center'>-</td>");
                html.append("</tr>");

                no++;
            }
        }
        } catch (Exception e) {
            return "__ERROR__" + e.getMessage();
        }
        return html.toString();
        }
        @Override
        protected void done() {
            String body = "";
            try {
                String res = get();
                if (res != null && res.startsWith("__ERROR__")) {
                    System.out.println("Error kartu stok FIFO: " + res.substring(9));
                    JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + res.substring(9));
                } else if (res != null) {
                    body = res;
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + ex.getMessage());
            } finally {
                LoadHTML2.setText("<html><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"
                        + body + "</table></html>");
                InventoryStokAkhirFarmasiPerTanggal4.this.setCursor(Cursor.getDefaultCursor());
            }
        }
    }.execute();
}


/* =======================
   Query: GUDANG FARMASI
   - pengeluaran: riwayat_barang_medis (keluar)
   - stok_awal/masuk/sisa: stok_batch
   - barang: databarang (+ kodesatuan)
   Tambahkan filter kd_bangsal di CTE jika perlu.
   ======================= */
    private String getQueryFarmasi() {
        return ""
        + "/* GUDANG FARMASI - per batch, saldo kumulatif (group kode_brng+no_batch, filter @kd_bangsal) */\n"
        + "SELECT \n"
        + "  agg.kode_brng,\n"
        + "  MAX(db.nama_brng)            AS nama_brng,\n"
        + "  MAX(COALESCE(ks.satuan,'-')) AS satuan,\n"
        + "  SUM(agg.stok_awal)           AS stok_awal,\n"
        + "  SUM(agg.nilai_stok_awal)     AS total_nilai_stok_awal,\n"
        + "  SUM(agg.total_masuk)         AS total_masuk,\n"
        + "  SUM(agg.nilai_masuk)         AS total_nilai_masuk,\n"
        + "  SUM(agg.total_keluar)        AS total_keluar,\n"
        + "  SUM(agg.nilai_keluar)        AS total_nilai_keluar,\n"
        + "  SUM(agg.total_sisa)          AS total_sisa,\n"
        + "  SUM(agg.nilai_sisa)          AS total_nilai_sisa\n"
        + "FROM (\n"
        + "  SELECT @awal:=? AS awal, @akhir:=? AS akhir, @awal2:=? AS awal2, @akhir2:=? AS akhir2, @kd_bangsal:=? AS kd_bangsal\n"
        + ") p\n"
        + "JOIN (\n"
        + "  SELECT \n"
        + "    bb.kode_brng,\n"
        + "    bb.no_batch,\n"
        + "    COALESCE(ob.stok_awal_qty, 0) AS stok_awal,\n"
        + "    COALESCE(mp.total_masuk, 0)  AS total_masuk,\n"
        + "    COALESCE(mp.total_keluar, 0) AS total_keluar,\n"
        + "    COALESCE(ob.stok_awal_qty,0) + COALESCE(mp.total_masuk,0) - COALESCE(mp.total_keluar,0) AS total_sisa,\n"
        + "    COALESCE(pr2.harga_ref, 0) AS harga_ref,\n"
        + "    COALESCE(ob.stok_awal_qty,0) * COALESCE(pr2.harga_ref,0) AS nilai_stok_awal,\n"
        + "    COALESCE(mp.total_masuk,0)  * COALESCE(pr2.harga_ref,0) AS nilai_masuk,\n"
        + "    COALESCE(mp.total_keluar,0) * COALESCE(pr2.harga_ref,0) AS nilai_keluar,\n"
        + "    (COALESCE(ob.stok_awal_qty,0) + COALESCE(mp.total_masuk,0) - COALESCE(mp.total_keluar,0)) * COALESCE(pr2.harga_ref,0) AS nilai_sisa\n"
        + "  FROM (\n"
        + "    SELECT DISTINCT r.kode_brng, r.no_batch\n"
        + "    FROM riwayat_barang_medis r\n"
        + "    WHERE r.kd_bangsal = @kd_bangsal\n"
        + "      AND r.status = 'SIMPAN'\n"
        + "      AND r.tanggal <= @akhir\n"
        + "      AND r.no_batch IS NOT NULL AND r.no_batch <> ''\n"
        + "  ) bb\n"
        + "  LEFT JOIN (\n"
        + "    SELECT d1.kode_brng, d1.no_batch, d1.ralan AS harga_ref\n"
        + "    FROM data_batch d1\n"
        + "    JOIN (\n"
        + "      SELECT kode_brng, no_batch,\n"
        + "             MAX(CONCAT(DATE_FORMAT(tgl_beli,'%Y-%m-%d'),'|', LPAD(COALESCE(no_faktur,''),20,'0'))) AS last_key\n"
        + "      FROM data_batch\n"
        + "      GROUP BY kode_brng, no_batch\n"
        + "    ) dk ON dk.kode_brng = d1.kode_brng AND dk.no_batch = d1.no_batch\n"
        + "        AND CONCAT(DATE_FORMAT(d1.tgl_beli,'%Y-%m-%d'),'|', LPAD(COALESCE(d1.no_faktur,''),20,'0')) = dk.last_key\n"
        + "  ) pr2 ON pr2.kode_brng = bb.kode_brng AND pr2.no_batch = bb.no_batch\n"
        + "  LEFT JOIN (\n"
        + "    SELECT r.kode_brng, r.no_batch,\n"
        + "           SUM(r.masuk)  AS total_masuk,\n"
        + "           SUM(r.keluar) AS total_keluar\n"
        + "    FROM riwayat_barang_medis r\n"
        + "    WHERE r.kd_bangsal = @kd_bangsal\n"
        + "      AND r.status = 'SIMPAN'\n"
        + "      AND r.tanggal BETWEEN @awal AND @akhir\n"
        + "    GROUP BY r.kode_brng, r.no_batch\n"
        + "  ) mp ON mp.kode_brng = bb.kode_brng AND mp.no_batch = bb.no_batch\n"
        + "  LEFT JOIN (\n"
        + "    SELECT r.kode_brng, r.no_batch,\n"
        + "           SUM(r.masuk) - SUM(r.keluar) AS stok_awal_qty\n"
        + "    FROM riwayat_barang_medis r\n"
        + "    WHERE r.kd_bangsal = @kd_bangsal\n"
        + "      AND r.status = 'SIMPAN'\n"
        + "      AND r.tanggal < @awal\n"
        + "    GROUP BY r.kode_brng, r.no_batch\n"
        + "  ) ob ON ob.kode_brng = bb.kode_brng AND ob.no_batch = bb.no_batch\n"
        + "  WHERE (\n"
        + "        COALESCE(ob.stok_awal_qty,0) <> 0\n"
        + "     OR COALESCE(mp.total_masuk, 0)  <> 0\n"
        + "     OR COALESCE(mp.total_keluar, 0) <> 0\n"
        + "  )\n"
        + ") agg\n"
        + "JOIN databarang db       ON db.kode_brng = agg.kode_brng\n"
        + "LEFT JOIN kodesatuan ks  ON ks.kode_sat  = db.kode_sat\n"
        + "GROUP BY agg.kode_brng\n"
        + "ORDER BY MAX(db.nama_brng)\n";
    }




/* =======================
   Query: GUDANG UMUM
   - pengeluaran: ipsrsdetailpengeluaran
   - stok_awal/masuk/sisa: stok_batch
   - barang: ipsrsbarang (+ kodesatuan)
   ======================= */
    private String getQueryUmum() {
        return ""
        + "/* GUDANG UMUM - SUMBER OPERASIONAL: masuk=stok_batch+mutasi, keluar=pengeluaran+mutasi, stok awal dari riwayat */\n"
        + "SELECT \n"
        + "  agg.kode_brng,\n"
        + "  MAX(db.nama_brng)            AS nama_brng,\n"
        + "  MAX(COALESCE(ks.satuan,'-')) AS satuan,\n"
        + "  SUM(agg.stok_awal)           AS stok_awal,\n"
        + "  SUM(agg.nilai_stok_awal)     AS total_nilai_stok_awal,\n"
        + "  SUM(agg.total_masuk)         AS total_masuk,\n"
        + "  SUM(agg.nilai_masuk)         AS total_nilai_masuk,\n"
        + "  SUM(agg.total_keluar)        AS total_keluar,\n"
        + "  SUM(agg.nilai_keluar)        AS total_nilai_keluar,\n"
        + "  SUM(agg.total_sisa)          AS total_sisa,\n"
        + "  SUM(agg.nilai_sisa)          AS total_nilai_sisa\n"
        + "FROM (\n"
        + "  SELECT @awal:=? AS awal, @akhir:=? AS akhir, @awal2:=? AS awal2, @akhir2:=? AS akhir2, @kd_bangsal:=? AS kd_bangsal\n"
        + ") p\n"
        + "JOIN (\n"
        + "  SELECT\n"
        + "    base.kode_brng,\n"
        + "    COALESCE(ob.stok_awal_qty,0) AS stok_awal,\n"
        + "    COALESCE(mp.qty_masuk,0)     AS total_masuk,\n"
        + "    COALESCE(kp.qty_keluar,0)    AS total_keluar,\n"
        + "    COALESCE(ob.stok_awal_qty,0) + COALESCE(mp.qty_masuk,0) - COALESCE(kp.qty_keluar,0) AS total_sisa,\n"
        + "    COALESCE(ob.stok_awal_qty,0) * COALESCE(hr.harga_ref,0) AS nilai_stok_awal,\n"
        + "    COALESCE(mp.nilai_masuk,0)   AS nilai_masuk,\n"
        + "    COALESCE(kp.nilai_keluar,0)  AS nilai_keluar,\n"
        + "    (COALESCE(ob.stok_awal_qty,0) + COALESCE(mp.qty_masuk,0) - COALESCE(kp.qty_keluar,0)) * COALESCE(hr.harga_ref,0) AS nilai_sisa\n"
        + "  FROM (\n"
        + "    SELECT kode_brng FROM (\n"
        + "      SELECT kode_brng FROM stok_batch WHERE @kd_bangsal = '9902' AND tanggal BETWEEN @awal AND @akhir\n"
        + "      UNION SELECT kode_brng FROM mutasiipsrs WHERE (kd_bangsalke = @kd_bangsal OR kd_bangsaldari = @kd_bangsal) AND tanggal BETWEEN @awal AND @akhir\n"
        + "      UNION SELECT d.kode_brng FROM ipsrsdetailpengeluaran d JOIN ipsrspengeluaran h ON h.no_keluar = d.no_keluar WHERE h.tanggal BETWEEN DATE(@awal) AND DATE(@akhir) AND h.dari = @kd_bangsal\n"
        + "      UNION SELECT kode_brng FROM ipsrs_riwayat_barang_test WHERE kd_bangsal = @kd_bangsal AND status = 'SIMPAN' AND tanggal < @awal\n"
        + "    ) uu GROUP BY kode_brng\n"
        + "  ) base\n"
        + "  LEFT JOIN (\n"
        + "    SELECT r.kode_brng, SUM(r.masuk) - SUM(r.keluar) AS stok_awal_qty\n"
        + "    FROM ipsrs_riwayat_barang_test r\n"
        + "    WHERE r.kd_bangsal = @kd_bangsal AND r.status = 'SIMPAN' AND r.tanggal < @awal\n"
        + "    GROUP BY r.kode_brng\n"
        + "  ) ob ON ob.kode_brng = base.kode_brng\n"
        + "  LEFT JOIN (\n"
        + "    SELECT z.kode_brng, SUM(z.qty) AS qty_masuk, SUM(z.nilai) AS nilai_masuk\n"
        + "    FROM (\n"
        + "      SELECT sb.kode_brng, sb.jumlah AS qty, sb.jumlah * sb.harga AS nilai\n"
        + "      FROM stok_batch sb\n"
        + "      WHERE @kd_bangsal = '9902' AND sb.tanggal BETWEEN @awal AND @akhir\n"
        + "      UNION ALL\n"
        + "      SELECT m.kode_brng, m.jml AS qty, m.jml * m.harga AS nilai\n"
        + "      FROM mutasiipsrs m\n"
        + "      WHERE m.kd_bangsalke = @kd_bangsal AND m.tanggal BETWEEN @awal AND @akhir\n"
        + "    ) z GROUP BY z.kode_brng\n"
        + "  ) mp ON mp.kode_brng = base.kode_brng\n"
        + "  LEFT JOIN (\n"
        + "    SELECT z.kode_brng, SUM(z.qty) AS qty_keluar, SUM(z.nilai) AS nilai_keluar\n"
        + "    FROM (\n"
        + "      SELECT d.kode_brng, d.jumlah AS qty, d.jumlah * d.harga AS nilai\n"
        + "      FROM ipsrsdetailpengeluaran d\n"
        + "      JOIN ipsrspengeluaran h ON h.no_keluar = d.no_keluar\n"
        + "      WHERE h.tanggal BETWEEN DATE(@awal) AND DATE(@akhir) AND h.dari = @kd_bangsal\n"
        + "      UNION ALL\n"
        + "      SELECT m.kode_brng, m.jml AS qty, m.jml * m.harga AS nilai\n"
        + "      FROM mutasiipsrs m\n"
        + "      WHERE m.kd_bangsaldari = @kd_bangsal AND m.tanggal BETWEEN @awal AND @akhir\n"
        + "    ) z GROUP BY z.kode_brng\n"
        + "  ) kp ON kp.kode_brng = base.kode_brng\n"
        + "  LEFT JOIN (\n"
        + "    SELECT s1.kode_brng, s1.harga AS harga_ref\n"
        + "    FROM stok_batch s1\n"
        + "    JOIN (\n"
        + "      SELECT kode_brng, MAX(CONCAT(DATE_FORMAT(tanggal,'%Y-%m-%d %H:%i:%s'),'|', LPAD(COALESCE(batch_id,0),10,'0'))) AS last_key\n"
        + "      FROM stok_batch\n"
        + "      WHERE tanggal <= @akhir\n"
        + "      GROUP BY kode_brng\n"
        + "    ) dk ON dk.kode_brng = s1.kode_brng\n"
        + "        AND CONCAT(DATE_FORMAT(s1.tanggal,'%Y-%m-%d %H:%i:%s'),'|', LPAD(COALESCE(s1.batch_id,0),10,'0')) = dk.last_key\n"
        + "  ) hr ON hr.kode_brng = base.kode_brng\n"
        + "  WHERE (\n"
        + "        COALESCE(ob.stok_awal_qty,0) <> 0\n"
        + "     OR COALESCE(mp.qty_masuk,0)     <> 0\n"
        + "     OR COALESCE(kp.qty_keluar,0)    <> 0\n"
        + "  )\n"
        + ") agg\n"
        + "JOIN ipsrsbarang db      ON db.kode_brng = agg.kode_brng\n"
        + "LEFT JOIN kodesatuan ks  ON ks.kode_sat  = db.kode_sat\n"
        + "GROUP BY agg.kode_brng\n"
        + "ORDER BY MAX(db.nama_brng)\n";
    }




/* =======================
   Query: GUDANG GIZI
   - pengeluaran: dapurdetailpengeluaran
   - stok_awal/masuk/sisa: gizi_batch
   - barang: dapurbarang (+ kodesatuan)
   ======================= */
    private String getQueryGizi() {
        return ""
        + "WITH params AS (\n"
        + "  SELECT ? AS awal, ? AS akhir, ? AS awal2, ? AS akhir2\n"
        + "),\n"
        + "/* Harga referensi dari gizi_batch.harga */\n"
        + "harga_pref AS (\n"
        + "  SELECT base.kode_brng,\n"
        + "         COALESCE(h_periode.harga, h_before.harga) AS harga_ref\n"
        + "  FROM (SELECT DISTINCT gb.kode_brng FROM gizi_batch gb) base\n"
        + "  LEFT JOIN params p ON 1=1\n"
        + "  LEFT JOIN (\n"
        + "    SELECT gb1.kode_brng, gb1.harga\n"
        + "    FROM gizi_batch gb1\n"
        + "    JOIN (\n"
        + "      SELECT kode_brng,\n"
        + "             MAX(CONCAT(tanggal,'|',LPAD(COALESCE(CAST(batch_id AS CHAR),''),10,'0'))) AS last_key\n"
        + "      FROM gizi_batch, params p\n"
        + "      WHERE tanggal BETWEEN p.awal AND p.akhir\n"
        + "      GROUP BY kode_brng\n"
        + "    ) k ON k.kode_brng = gb1.kode_brng\n"
        + "         AND CONCAT(gb1.tanggal,'|',LPAD(COALESCE(CAST(gb1.batch_id AS CHAR),''),10,'0')) = k.last_key\n"
        + "  ) h_periode ON h_periode.kode_brng = base.kode_brng\n"
        + "  LEFT JOIN (\n"
        + "    SELECT gb2.kode_brng, gb2.harga\n"
        + "    FROM gizi_batch gb2\n"
        + "    JOIN (\n"
        + "      SELECT kode_brng,\n"
        + "             MAX(CONCAT(tanggal,'|',LPAD(COALESCE(CAST(batch_id AS CHAR),''),10,'0'))) AS last_key\n"
        + "      FROM gizi_batch, params p\n"
        + "      WHERE tanggal < p.awal\n"
        + "      GROUP BY kode_brng\n"
        + "    ) k2 ON k2.kode_brng = gb2.kode_brng\n"
        + "          AND CONCAT(gb2.tanggal,'|',LPAD(COALESCE(CAST(gb2.batch_id AS CHAR),''),10,'0')) = k2.last_key\n"
        + "  ) h_before ON h_before.kode_brng = base.kode_brng\n"
        + "),\n"
        + "/* Agregasi masuk/keluar dalam periode (Opname ikut dihitung) */\n"
        + "mov_period AS (\n"
        + "  SELECT r.kode_brng,\n"
        + "         SUM(r.masuk)  AS total_masuk,\n"
        + "         SUM(r.keluar) AS total_keluar\n"
        + "  FROM dapur_riwayat_barang r, params p\n"
        + "  WHERE r.tanggal BETWEEN p.awal AND p.akhir\n"
        + "  GROUP BY r.kode_brng\n"
        + "),\n"
        + "/* Saldo awal = akumulasi (masuk-keluar) sebelum periode */\n"
        + "open_before AS (\n"
        + "  SELECT r.kode_brng,\n"
        + "         SUM(r.masuk) - SUM(r.keluar) AS stok_awal_qty\n"
        + "  FROM dapur_riwayat_barang r, params p\n"
        + "  WHERE r.tanggal < p.awal\n"
        + "  GROUP BY r.kode_brng\n"
        + ")\n"
        + "SELECT\n"
        + "  b.kode_brng,\n"
        + "  b.nama_brng,\n"
        + "  COALESCE(ks.satuan,'-') AS satuan,\n"
        + "  COALESCE(ob.stok_awal_qty,0) AS stok_awal,\n"
        + "  COALESCE(ob.stok_awal_qty,0) * COALESCE(hp.harga_ref,0) AS total_nilai_stok_awal,\n"
        + "  COALESCE(mp.total_masuk,0) AS total_masuk,\n"
        + "  COALESCE(mp.total_masuk,0) * COALESCE(hp.harga_ref,0) AS total_nilai_masuk,\n"
        + "  COALESCE(mp.total_keluar,0) AS total_keluar,\n"
        + "  COALESCE(mp.total_keluar,0) * COALESCE(hp.harga_ref,0) AS total_nilai_keluar,\n"
        + "  (COALESCE(ob.stok_awal_qty,0) + COALESCE(mp.total_masuk,0) - COALESCE(mp.total_keluar,0)) AS total_sisa,\n"
        + "  (COALESCE(ob.stok_awal_qty,0) + COALESCE(mp.total_masuk,0) - COALESCE(mp.total_keluar,0)) * COALESCE(hp.harga_ref,0) AS total_nilai_sisa\n"
        + "FROM dapurbarang b\n"
        + "LEFT JOIN kodesatuan ks   ON ks.kode_sat = b.kode_sat\n"
        + "LEFT JOIN mov_period    mp  ON mp.kode_brng  = b.kode_brng\n"
        + "LEFT JOIN open_before   ob  ON ob.kode_brng  = b.kode_brng\n"
        + "LEFT JOIN harga_pref    hp  ON hp.kode_brng  = b.kode_brng\n"
        + "WHERE b.status = '1'\n"
        + "AND (\n"
        + "   COALESCE(ob.stok_awal_qty,0) <> 0\n"
        + "   OR COALESCE(mp.total_masuk,0) <> 0\n"
        + "   OR COALESCE(mp.total_keluar,0) <> 0\n"
        + ")\n"
        + "ORDER BY b.nama_brng\n";
    }





    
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

    private String getLastExecutedQuery() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
