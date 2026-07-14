package inventory;
// [FIX] Hapus import yang tidak digunakan:
//   - com.mysql.jdbc.RowData (tidak digunakan)
//   - laporan.* (tidak digunakan)
//   - fungsi.sekuel (field Sequel tidak pernah dipakai)
//   - java.awt.event.WindowEvent, WindowListener (tidak digunakan)
//   - java.util.HashMap, Map, List, TreeMap (tidak digunakan)
//   - java.math.BigDecimal (tidak digunakan)
//   - DlgCariBangsal, DlgCariPoli (dialog tidak pernah ditampilkan di form ini)
import fungsi.koneksiDB;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import javax.swing.JOptionPane;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;
import simrskhanza.DlgKabupaten;
import simrskhanza.DlgKecamatan;
import simrskhanza.DlgKelurahan;
import simrskhanza.DlgCariCaraBayar;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InventoryStokAkhirFarmasiPerTanggal3 extends javax.swing.JDialog {
    private final validasi Valid = new validasi();
    private final Connection koneksi = koneksiDB.condb();

    // [FIX] Hanya dialog yang benar-benar digunakan (key listener aktif) yang dipertahankan.
    // DlgCariPoli, DlgCariBangsal dihapus - tidak pernah ditampilkan/dipakai di form ini.
    private DlgCariDokter dokter     = new DlgCariDokter(null, false);
    private DlgKabupaten  kabupaten  = new DlgKabupaten(null, false);
    private DlgKecamatan  kecamatan  = new DlgKecamatan(null, false);
    private DlgKelurahan  kelurahan  = new DlgKelurahan(null, false);
    private DlgCariCaraBayar penjab  = new DlgCariCaraBayar(null, false);

    // [FIX] Hapus field ps/ps2/ps3/rs/rs2 - query dikelola lokal di prosesCari()
    // [FIX] Hapus Sequel, querytambahan, querydokter, dll - tidak digunakan sama sekali
    // [FIX] Hapus ratusan counter int (stokawal2..ttlpolibaru) - dead code, tidak dipakai
    
    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public InventoryStokAkhirFarmasiPerTanggal3(java.awt.Frame parent, boolean modal) {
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
    // [FIX] Hapus 'private int i=0' - tidak digunakan, hanya menyebabkan variable shadowing
    //        pada for-loop di exportExcelFromHtml_SameAsHtml
    private Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

    /**
     * Daftar depo/lokasi farmasi: {kode kd_bangsal, label tampilan, sufiks kolom query}.
     * Dipakai untuk membangun header & baris data secara dinamis, sehingga
     * menambah/mengubah/menghapus depo cukup dilakukan di satu tempat ini saja.
     */
    private static final String[][] DEPO_FARMASI = {
        {"GD",   "Gudang Farmasi",       "gd"},
        {"AP",   "Farmasi Rajal PW",     "ap"},
        {"APK",  "Farmasi Rajal Kompre", "apk"},
        {"FRI",  "Farmasi Ranap",        "fri"},
        {"FIBS", "Farmasi IBS",          "fibs"},
        {"FIG",  "Farmasi IGD",          "fig"},
        {"FEC",  "Farmasi ECT",          "fec"},
        {"9401", "Laboratorium",         "lab"},
        {"9402", "Radiologi",            "rad"},
    };

    /** Daftar lokasi GUDANG UMUM (kd_bangsal, label, sufiks kolom). Tambah depo baru di sini. */
    private static final String[][] DEPO_UMUM = {
        {"9902", "Gudang Umum",     "gu"},
        {"9818", "Depo Non Medis",  "dnm"},
        {"9820", "MDSI",            "mdsi"},
    };

    /** DEPO aktif - di-set di prosesCari() sesuai pilihan combobox. */
    private String[][] DEPO = DEPO_FARMASI;

    /** Membuat satu sel tabel HTML (<td>) dengan perataan tertentu. */
    private static String td(String align, String value) {
        return "<td valign='middle' align='" + align + "'>" + (value == null ? "" : value) + "</td>";
    }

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
        btnCari = new widget.Button();
        BtnAll = new widget.Button();
        label9 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        Scroll = new widget.ScrollPane();
        LoadHTML = new widget.editorpane();
        PanelInput = new javax.swing.JPanel();
        labelJenis = new widget.Label();
        cmbJenis = new javax.swing.JComboBox<>();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Inventory Stok Obat Per Depo ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        labelJenis.setText("Jenis :");
        labelJenis.setName("labelJenis"); // NOI18N
        labelJenis.setPreferredSize(new java.awt.Dimension(45, 23));
        panelisi1.add(labelJenis);

        cmbJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Farmasi", "Gudang Umum" }));
        cmbJenis.setName("cmbJenis"); // NOI18N
        cmbJenis.setPreferredSize(new java.awt.Dimension(130, 23));
        panelisi1.add(cmbJenis);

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

     // Pilih mode tampilan (Farmasi / Gudang Umum) dari combobox
     boolean isUmum = (cmbJenis != null && cmbJenis.getSelectedIndex() == 1);
     DEPO = isUmum ? DEPO_UMUM : DEPO_FARMASI;
    try {
        // CSS untuk preview HTML browser
        File css = new File("file2.css");
        try (BufferedWriter bg = new BufferedWriter(new FileWriter(css))) {
            bg.write(
                ".isi td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}" +
                ".isi2 td{font: 11px tahoma;height:12px;background: #ffffff;color:#323232;}" +
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}" +
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
            );
        }

        String pilihan = (String) JOptionPane.showInputDialog(
            null,
            "Silahkan pilih output:",
            "Pilihan Cetak",
            JOptionPane.QUESTION_MESSAGE,
            null,
            new Object[]{
                "Cetak / Preview HTML",
                "Export Excel (.xls) - persis seperti HTML"
            },
            "Cetak / Preview HTML"
        );

        if (pilihan == null) return;

        switch (pilihan) {
            case "Cetak / Preview HTML": {
                File f = new File("laporanStokFarmasi.html");
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
                    bw.write(
                        LoadHTML.getText().replaceAll(
                            "<head>",
                            "<head><meta charset='UTF-8'>"
                                + "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"
                                + "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"
                                + "<tr class='isi2'>"
                                + "<td valign='top' align='center'>"
                                + "<font size='4' face='Tahoma'>" + akses.getnamars() + "</font><br>"
                                + akses.getalamatrs() + ", " + akses.getkabupatenrs() + ", " + akses.getpropinsirs() + "<br>"
                                + akses.getkontakrs() + ", E-mail : " + akses.getemailrs() + "<br><br>"
                                + "<font size='2' face='Tahoma'>INVENTORY STOK AKHIR FARMASI<br>"
                                + "PERIODE " + Tgl1.getSelectedItem() + " s.d. " + Tgl2.getSelectedItem()
                                + "<br><br></font>"
                                + "</td>"
                                + "</tr>"
                                + "</table>"
                        )
                    );
                }
                Desktop.getDesktop().browse(f.toURI());
                break;
            }

            case "Export Excel (.xls) - persis seperti HTML": {
                File xls = new File("laporanStokFarmasi_html.xls");
                exportExcelFromHtml_SameAsHtml(xls);
                Desktop.getDesktop().open(xls);
                break;
            }

            default:
                JOptionPane.showMessageDialog(null, "Pilihan tidak dikenali!");
        }

    } catch (Exception e) {
        System.out.println("Notifikasi : " + e);
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    } finally {
        this.setCursor(Cursor.getDefaultCursor());
    }
    }//GEN-LAST:event_BtnPrintActionPerformed
    
 private void exportExcelFromHtml_SameAsHtml(File outFile) throws Exception {
    String html = LoadHTML.getText();
    String lower = html.toLowerCase();

    try (BufferedWriter bw = new BufferedWriter(new FileWriter(outFile))) {

        bw.write("<html><head><meta charset='UTF-8'>");

        // Style internal agar Excel lebih patuh
        bw.write("<style>");
        bw.write("table{border-collapse:collapse;font-family:tahoma;font-size:11px;}");
        bw.write("th,td{border:1px solid #000;padding:3px;}");
        bw.write(".h{background:#FFFAFA;text-align:center;vertical-align:middle;font-weight:bold;}");
        bw.write(".c{text-align:center;vertical-align:middle;}");
        bw.write(".l{text-align:left;vertical-align:middle;}");
        bw.write("</style>");

        bw.write("</head><body>");

        // ==========================
        // SATU TABEL: HEADER + DATA
        // ==========================
        bw.write("<table style='width:100%;'>");

        // ===== HEADER RS (CENTER KE SELURUH KOLOM) =====
        bw.write("<tr>");
        bw.write("<td colspan='" + (4 + DEPO.length * 4 + 2) + "' style='border:none;text-align:center;vertical-align:middle;padding:10px 0;'>");
        bw.write("<div style='font-size:16px;font-weight:bold;'>" + safeHtml(akses.getnamars()) + "</div>");
        bw.write("<div style='font-size:11px;'>"
                + safeHtml(akses.getalamatrs()) + ", "
                + safeHtml(akses.getkabupatenrs()) + ", "
                + safeHtml(akses.getpropinsirs())
                + "</div>");
        bw.write("<div style='font-size:11px;'>"
                + safeHtml(akses.getkontakrs()) + ", E-mail : "
                + safeHtml(akses.getemailrs())
                + "</div>");
        bw.write("</td>");
        bw.write("</tr>");

        // Spacer
        bw.write("<tr><td colspan='" + (4 + DEPO.length * 4 + 2) + "' style='border:none;height:10px;'></td></tr>");

        // ===== JUDUL LAPORAN =====
        bw.write("<tr>");
        bw.write("<td colspan='" + (4 + DEPO.length * 4 + 2) + "' style='border:none;text-align:center;font-size:12px;font-weight:bold;'>");
        bw.write("INVENTORY STOK AKHIR FARMASI");
        bw.write("</td>");
        bw.write("</tr>");

        bw.write("<tr>");
        bw.write("<td colspan='" + (4 + DEPO.length * 4 + 2) + "' style='border:none;text-align:center;font-size:12px;font-weight:bold;'>");
        bw.write("PERIODE "
                + safeHtml(String.valueOf(Tgl1.getSelectedItem()))
                + " s.d. "
                + safeHtml(String.valueOf(Tgl2.getSelectedItem())));
        bw.write("</td>");
        bw.write("</tr>");

        // Spacer
        bw.write("<tr><td colspan='" + (4 + DEPO.length * 4 + 2) + "' style='border:none;height:15px;'></td></tr>");

        // ==========================
        // HEADER TABEL (PERSIS HTML)
        // ==========================

        // Header baris 1
        bw.write("<tr>");
        bw.write("<th class='h' rowspan='3'>No.</th>");
        bw.write("<th class='h' rowspan='3'>Kode Barang</th>");
        bw.write("<th class='h' rowspan='3'>Nama Barang</th>");
        bw.write("<th class='h' rowspan='3'>Harga</th>");
        bw.write("<th class='h' colspan='" + (DEPO.length * 4) + "'>Lokasi</th>");
        bw.write("<th class='h' rowspan='3'>Total Stok Akhir</th>");
        bw.write("<th class='h' rowspan='3'>Total Harga</th>");
        bw.write("</tr>");

        // Header baris 2
        bw.write("<tr>");
        for (String[] d : DEPO) {
            bw.write("<th class='h' colspan='4'>" + safeHtml(d[1]) + "</th>");
        }
        bw.write("</tr>");

        // Header baris 3
        bw.write("<tr>");
        for (int k = 0; k < DEPO.length; k++) {
            bw.write("<th class='h'>Stok Awal</th>");
            bw.write("<th class='h'>Masuk</th>");
            bw.write("<th class='h'>Keluar</th>");
            bw.write("<th class='h'>Stok Akhir</th>");
        }
        bw.write("</tr>");

        // ==========================
        // DATA (ambil dari LoadHTML)
        // ==========================
        int idx = 0;
        while (true) {
            int trStart = lower.indexOf("<tr", idx);
            if (trStart < 0) break;

            int trEnd = lower.indexOf("</tr>", trStart);
            if (trEnd < 0) break;

            String trBlock = html.substring(trStart, trEnd + 5);
            idx = trEnd + 5;

            java.util.List<String> tds = extractTdValues(trBlock);

            // Data row HTML = (4 + DEPO.length*4 + 2) kolom: 4 awal + lokasi + 2 total
            if (tds.size() < 4 + DEPO.length * 4 + 2) continue;

            // hitung ulang total stok & harga supaya numeric & konsisten
            double harga = parseIdNumber(tds.get(3));

            // Total stok = jumlah kolom 'Stok Akhir' tiap depo (indeks 4 + i*4 + 3)
            double totalStok = 0;
            for (int di = 0; di < DEPO.length; di++) {
                totalStok += parseIdNumber(tds.get(4 + di * 4 + 3));
            }
            double totalHarga = totalStok * harga;

            bw.write("<tr>");

            // No, Kode, Nama
            bw.write("<td class='c'>" + safeHtml(tds.get(0)) + "</td>");
            bw.write("<td class='l'>" + safeHtml(tds.get(1)) + "</td>");
            bw.write("<td class='l'>" + safeHtml(tds.get(2)) + "</td>");

            // Harga (boleh 2 desimal, no scientific) -> koma desimal, no grouping, no E-notation
            bw.write("<td class='c' style='mso-number-format:\"#,##0.00\";'>" + formatNoTrailingDecimal(harga) + "</td>");

            // [FIX] Ganti nama variable 'i' -> 'col' agar tidak shadow field class (meski sudah dihapus)
            // 28 kolom lokasi -> integer (tanpa "120.")
            for (int col = 4; col <= 3 + DEPO.length * 4; col++) {
                double num = parseIdNumber(tds.get(col));
                bw.write("<td class='c' style='mso-number-format:\"0\";'>" + formatNoTrailingDecimal(num) + "</td>");
            }

            // Total stok (integer)
            bw.write("<td class='c' style='mso-number-format:\"0\";'>" + formatNoTrailingDecimal(totalStok) + "</td>");

            // Total harga (rupiah) -> koma desimal, no grouping, no E-notation
            bw.write("<td class='c' style='mso-number-format:\"#,##0.00\";'>" + formatNoTrailingDecimal(totalHarga) + "</td>");

            bw.write("</tr>");
        }

        bw.write("</table>");
        bw.write("</body></html>");
    }
}


private double parseIdNumber(String s) {
    if (s == null) return 0.0;
    s = s.trim();
    if (s.isEmpty()) return 0.0;

    try {
        // contoh: 14.277.472,50 -> 14277472.50
        return Double.parseDouble(
            s.replace(".", "")
             .replace(",", ".")
             .replace(" ", "")
        );
    } catch (Exception e) {
        return 0.0;
    }
}

// Menghilangkan ".0" atau "120." menjadi "120"
private String formatNoTrailingDecimal(double v) {
    // Bulat murni: 120.0 -> "120"
    if (v == Math.rint(v)) {
        return String.valueOf((long) v);
    }
    // Ada desimal: 12.5 -> "12.5" (tanpa scientific)
    java.text.DecimalFormat df = new java.text.DecimalFormat("0.########");
    df.setDecimalFormatSymbols(java.text.DecimalFormatSymbols.getInstance(new java.util.Locale("id", "ID")));
    df.setGroupingUsed(false);
    return df.format(v);
}

private java.util.List<String> extractTdValues(String trHtml) {
    java.util.ArrayList<String> out = new java.util.ArrayList<>();
    String lower = trHtml.toLowerCase();
    int pos = 0;

    while (true) {
        int tdStart = lower.indexOf("<td", pos);
        if (tdStart < 0) break;

        int open = trHtml.indexOf(">", tdStart);
        if (open < 0) break;

        int close = lower.indexOf("</td>", open);
        if (close < 0) break;

        String val = trHtml.substring(open + 1, close)
                .replaceAll("(?is)<br\\s*/?>", " ")
                .replaceAll("(?is)<[^>]+>", "")
                .replace("&nbsp;", " ")
                .trim();

        out.add(val);
        pos = close + 5;
    }
    return out;
}

private String safeHtml(String s) {
    if (s == null) return "";
    return s.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
}




    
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
        try {
            prosesCari();
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(InventoryStokAkhirFarmasiPerTanggal3.class.getName()).log(Level.SEVERE, null, ex);
        }
}//GEN-LAST:event_btnCariActionPerformed

private void btnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            btnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, Tgl2, BtnPrint);
        }
}//GEN-LAST:event_btnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        try {
            prosesCari();
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(InventoryStokAkhirFarmasiPerTanggal3.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_formWindowOpened

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        try {
            prosesCari();
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(InventoryStokAkhirFarmasiPerTanggal3.class.getName()).log(Level.SEVERE, null, ex);
        }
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
            InventoryStokAkhirFarmasiPerTanggal3 dialog = new InventoryStokAkhirFarmasiPerTanggal3(new javax.swing.JFrame(), true);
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
    private javax.swing.JComboBox<String> cmbJenis;
    private widget.Label labelJenis;
    private widget.InternalFrame internalFrame1;
    private widget.Label label11;
    private widget.Label label18;
    private widget.Label label9;
    private widget.panelisi panelisi1;
    // End of variables declaration//GEN-END:variables

    private void prosesCari() throws java.sql.SQLException {
    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

    // Pilih mode tampilan (Farmasi / Gudang Umum) dari combobox
    boolean isUmum = (cmbJenis != null && cmbJenis.getSelectedIndex() == 1);
    DEPO = isUmum ? DEPO_UMUM : DEPO_FARMASI;

    StringBuilder htmlContent = new StringBuilder();

    // Format angka Indonesia
    DecimalFormatSymbols symbols = new DecimalFormatSymbols();
    symbols.setGroupingSeparator('.');
    symbols.setDecimalSeparator(',');

    DecimalFormat dfHarga = new DecimalFormat("#,##0.00", symbols);
    DecimalFormat dfStok  = new DecimalFormat("#,##0.##", symbols);

    PreparedStatement psLocal = null;

    try {
        htmlContent.setLength(0);

        // [FIX BUG KRITIS] Tag <table> pembuka sebelumnya tidak ada sama sekali!
        // Tanpa ini, <tr> dan <td> tidak akan dirender oleh HTMLEditorKit,
        // dan LoadHTML.getText() tidak akan menghasilkan tabel yang valid untuk cetak/export.
        // Struktur HTML lengkap: <html><head></head><body><table>...</table></body></html>
        htmlContent.append("<html><head></head><body>");
        htmlContent.append("<table width='100%' border='0' cellpadding='2' cellspacing='0'>");

        // ===== Header tabel (dibuat dinamis dari daftar DEPO) =====
        htmlContent.append("<tr class='isi'>")
            .append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='3%' rowspan='3'>No.</td>")
            .append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='8%' rowspan='3'>Kode Barang</td>")
            .append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%' rowspan='3'>Nama Barang</td>")
            .append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='7%' rowspan='3'>Harga</td>")
            .append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60%' colspan='" + (DEPO.length * 4) + "'>Lokasi</td>")
            .append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='5%' rowspan='3'>Total Stok Akhir</td>")
            .append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%' rowspan='3'>Total Harga</td>")
            .append("</tr>");

        // Header baris 2: nama tiap depo (masing-masing memayungi 4 sub-kolom)
        htmlContent.append("<tr class='isi'>");
        for (String[] d : DEPO) {
            htmlContent.append("<td valign='middle' bgcolor='#FFFAFA' align='center' colspan='4'>")
                       .append(d[1]).append("</td>");
        }
        htmlContent.append("</tr>");

        // Header baris 3: sub-kolom Stok Awal / Masuk / Keluar / Stok Akhir per depo
        htmlContent.append("<tr class='isi'>");
        for (int k = 0; k < DEPO.length; k++) {
            htmlContent.append("<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Awal</td>")
                       .append("<td valign='middle' bgcolor='#FFFAFA' align='center'>Masuk</td>")
                       .append("<td valign='middle' bgcolor='#FFFAFA' align='center'>Keluar</td>")
                       .append("<td valign='middle' bgcolor='#FFFAFA' align='center'>Stok Akhir</td>");
        }
        htmlContent.append("</tr>");

        String startDate = Valid.SetTgl(Tgl1.getSelectedItem().toString());
        String endDate   = Valid.SetTgl(Tgl2.getSelectedItem().toString());

        String sql = isUmum ? getQueryUmumPerBangsal() : getQueryPerBangsalOneShot_HBeli();
        psLocal = koneksi.prepareStatement(sql);

        int p = 1;
        if (isUmum) {
            psLocal.setString(p++, endDate);   // 1: keys - s.d. akhir periode (tanggal <= endDate)
            psLocal.setString(p++, startDate); // 2: mov  - awal periode
            psLocal.setString(p++, endDate);   // 3: mov  - akhir periode
            psLocal.setString(p++, startDate); // 4: opn  - saldo awal (tanggal < startDate)
        } else {
            psLocal.setString(p++, endDate);   // 1: base    - item-depo s.d. akhir periode (tanggal <= endDate)
            psLocal.setString(p++, startDate); // 2: rank_in - awal periode
            psLocal.setString(p++, endDate);   // 3: rank_in - akhir periode
            psLocal.setString(p++, startDate); // 4: sb      - saldo terakhir SEBELUM periode (tanggal < startDate)
            psLocal.setString(p++, startDate); // 5: mov     - awal periode
            psLocal.setString(p++, endDate);   // 6: mov     - akhir periode
        }

        int no = 1;

        try (ResultSet rs = psLocal.executeQuery()) {
            while (rs.next()) {
                String kodeBrng = rs.getString("kode_brng");
                String namaBrng = rs.getString("nama_brng");
                double harga    = rs.getDouble("h_beli"); // Harga dari databarang.h_beli

                // Kolom tetap: No, Kode, Nama, Harga
                htmlContent.append("<tr class='isi'>")
                           .append(td("center", String.valueOf(no++)))
                           .append(td("left",   kodeBrng))
                           .append(td("left",   namaBrng))
                           .append(td("center", dfHarga.format(harga)));

                // 4 kolom (Stok Awal / Masuk / Keluar / Stok Akhir) untuk tiap depo,
                // sekaligus akumulasi total stok akhir lintas depo.
                double totalStok = 0;
                for (String[] d : DEPO) {
                    String suf    = d[2];
                    double awal   = rs.getDouble("stok_awal_" + suf);
                    double masuk  = rs.getDouble("masuk_"     + suf);
                    double keluar = rs.getDouble("keluar_"    + suf);
                    double akhir  = rs.getDouble("sisa_"      + suf);
                    totalStok += akhir;

                    htmlContent.append(td("center", dfStok.format(awal)))
                               .append(td("center", dfStok.format(masuk)))
                               .append(td("center", dfStok.format(keluar)))
                               .append(td("center", dfStok.format(akhir)));
                }

                double totalHarga = totalStok * harga;

                htmlContent.append(td("center", dfStok.format(totalStok)))
                           .append(td("center", dfHarga.format(totalHarga)))
                           .append("</tr>");
            }
        }

        // [FIX] Tutup tabel, body, dan html dengan benar
        htmlContent.append("</table></body></html>");
        LoadHTML.setText(htmlContent.toString());

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    } finally {
        if (psLocal != null) try { psLocal.close(); } catch (SQLException ex) { ex.printStackTrace(); }
        this.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    }
}

// Metode untuk mendapatkan query yang benar per bangsal
private String getQueryPerBangsalOneShot_HBeli() {
    // [PERBAIKAN] stok_awal/stok_akhir/masuk/keluar dihitung PER BATCH (no_batch, no_faktur)
    //   lalu DIJUMLAHKAN per (kd_bangsal, kode_brng). Ini menangani item dengan banyak batch
    //   (stok awal = jumlah saldo awal tiap batch, dst.).
    //   Filter 'batch valid' (bb) versi lama DIHAPUS karena keliru membuang batch yang punya
    //   baris Penerimaan ber-status 'Hapus' padahal batch itu membawa saldo nyata.
    //   Stok akhir diambil dari nilai DB (baris pergerakan terakhir, termasuk Hapus); keluar = awal+masuk-akhir. JOIN memakai <=> (null-safe) agar batch/
    //   faktur NULL tetap tergabung benar. CTE + ROW_NUMBER() (MariaDB 10.2+), tanpa ubah skema.
    return ""
        + "WITH batches AS (\n"
        + "  SELECT DISTINCT kd_bangsal, kode_brng, no_batch, no_faktur\n"
        + "  FROM riwayat_barang_medis\n"
        + "  WHERE status='Simpan' AND kd_bangsal IN ('GD','AP','APK','FIG','FIBS','FRI','FEC','9401','9402') AND tanggal <= ? AND no_batch IS NOT NULL AND no_batch <> ''\n"
        + "),\n"
        + "rank_in AS (\n"
        + "  SELECT kd_bangsal, kode_brng, no_batch, no_faktur, status, stok_awal, stok_akhir,\n"
        + "         ROW_NUMBER() OVER (PARTITION BY kd_bangsal, kode_brng, no_batch, no_faktur ORDER BY (CASE WHEN status='Simpan' THEN 0 ELSE 1 END) ASC, CONCAT(tanggal,' ',COALESCE(jam,'00:00:00')) ASC)  AS rn_first,\n"
        + "         ROW_NUMBER() OVER (PARTITION BY kd_bangsal, kode_brng, no_batch, no_faktur ORDER BY CONCAT(tanggal,' ',COALESCE(jam,'00:00:00')) DESC, (CASE WHEN status='Hapus' THEN 1 ELSE 0 END) ASC) AS rn_last\n"
        + "  FROM riwayat_barang_medis\n"
        + "  WHERE status IN ('Simpan','Hapus') AND kd_bangsal IN ('GD','AP','APK','FIG','FIBS','FRI','FEC','9401','9402') AND tanggal BETWEEN ? AND ? AND no_batch IS NOT NULL AND no_batch <> ''\n"
        + "),\n"
        + "saldo AS (\n"
        + "  SELECT kd_bangsal, kode_brng, no_batch, no_faktur,\n"
        + "         MAX(CASE WHEN rn_first=1 THEN stok_awal  END) AS stok_awal_awal,\n"
        + "         MAX(CASE WHEN rn_last =1 THEN stok_akhir END) AS stok_akhir_akhir\n"
        + "  FROM rank_in GROUP BY kd_bangsal, kode_brng, no_batch, no_faktur\n"
        + "),\n"
        + "sb AS (\n"
        + "  SELECT kd_bangsal, kode_brng, no_batch, no_faktur, GREATEST(COALESCE(stok_akhir,0),0) AS stok_akhir_sblm FROM (\n"
        + "    SELECT kd_bangsal, kode_brng, no_batch, no_faktur, stok_akhir,\n"
        + "           ROW_NUMBER() OVER (PARTITION BY kd_bangsal, kode_brng, no_batch, no_faktur ORDER BY CONCAT(tanggal,' ',COALESCE(jam,'00:00:00')) DESC, (CASE WHEN status='Hapus' THEN 1 ELSE 0 END) ASC) AS rn\n"
        + "    FROM riwayat_barang_medis\n"
        + "    WHERE status IN ('Simpan','Hapus') AND kd_bangsal IN ('GD','AP','APK','FIG','FIBS','FRI','FEC','9401','9402') AND tanggal < ? AND no_batch IS NOT NULL AND no_batch <> ''\n"
        + "  ) z WHERE z.rn = 1\n"
        + "),\n"
        + "mov AS (\n"
        + "  SELECT kd_bangsal, kode_brng, no_batch, no_faktur,\n"
        + "         SUM(CASE WHEN status='Simpan' AND posisi <> 'Opname' THEN masuk ELSE 0 END)\n"
        + "         - SUM(CASE WHEN status='Hapus' THEN keluar ELSE 0 END)\n"
        + "         + SUM(CASE WHEN status='Simpan' AND posisi='Opname' AND (stok_akhir - stok_awal) > 0 THEN (stok_akhir - stok_awal) ELSE 0 END) AS total_masuk,\n"
        + "         SUM(CASE WHEN status='Simpan' AND posisi <> 'Opname' THEN keluar ELSE 0 END)\n"
        + "         - SUM(CASE WHEN status='Hapus' THEN masuk ELSE 0 END)\n"
        + "         + SUM(CASE WHEN status='Simpan' AND posisi='Opname' AND (stok_awal - stok_akhir) > 0 THEN (stok_awal - stok_akhir) ELSE 0 END) AS total_keluar\n"
        + "  FROM riwayat_barang_medis\n"
        + "  WHERE status IN ('Simpan','Hapus') AND kd_bangsal IN ('GD','AP','APK','FIG','FIBS','FRI','FEC','9401','9402') AND tanggal BETWEEN ? AND ? AND no_batch IS NOT NULL AND no_batch <> ''\n"
        + "  GROUP BY kd_bangsal, kode_brng, no_batch, no_faktur\n"
        + "),\n"
        + "detail AS (\n"
        + "  SELECT b.kd_bangsal, b.kode_brng,\n"
        + "         COALESCE(s.stok_awal_awal, sb.stok_akhir_sblm, 0) AS stok_awal,\n"
        + "         COALESCE(m.total_masuk, 0)  AS total_masuk,\n"
        + "         (COALESCE(s.stok_awal_awal, sb.stok_akhir_sblm, 0) + COALESCE(m.total_masuk,0) - COALESCE(s.stok_akhir_akhir, COALESCE(s.stok_awal_awal, sb.stok_akhir_sblm, 0) + COALESCE(m.total_masuk,0) - COALESCE(m.total_keluar,0))) AS total_keluar,\n"
        + "         COALESCE(s.stok_akhir_akhir, COALESCE(s.stok_awal_awal, sb.stok_akhir_sblm, 0) + COALESCE(m.total_masuk,0) - COALESCE(m.total_keluar,0)) AS total_sisa\n"
        + "  FROM batches b\n"
        + "  LEFT JOIN saldo s ON s.kd_bangsal=b.kd_bangsal AND s.kode_brng=b.kode_brng AND s.no_batch <=> b.no_batch AND s.no_faktur <=> b.no_faktur\n"
        + "  LEFT JOIN sb      ON sb.kd_bangsal=b.kd_bangsal AND sb.kode_brng=b.kode_brng AND sb.no_batch <=> b.no_batch AND sb.no_faktur <=> b.no_faktur\n"
        + "  LEFT JOIN mov m   ON m.kd_bangsal=b.kd_bangsal AND m.kode_brng=b.kode_brng AND m.no_batch <=> b.no_batch AND m.no_faktur <=> b.no_faktur\n"
        + "  WHERE COALESCE(s.stok_awal_awal, sb.stok_akhir_sblm, 0) <> 0\n"
        + "     OR COALESCE(m.total_masuk, 0)  <> 0\n"
        + "     OR COALESCE(m.total_keluar, 0) <> 0\n"
        + "     OR COALESCE(s.stok_akhir_akhir, COALESCE(s.stok_awal_awal, sb.stok_akhir_sblm, 0) + COALESCE(m.total_masuk,0) - COALESCE(m.total_keluar,0)) <> 0\n"
        + "),\n"
        + "perbangsal AS (\n"
        + "  SELECT kd_bangsal, kode_brng,\n"
        + "         SUM(stok_awal)    AS stok_awal,\n"
        + "         SUM(total_masuk)  AS total_masuk,\n"
        + "         SUM(total_keluar) AS total_keluar,\n"
        + "         SUM(GREATEST(total_sisa, 0))   AS total_sisa\n"
        + "  FROM detail GROUP BY kd_bangsal, kode_brng\n"
        + ")\n"
        + "SELECT\n"
        + "  db.kode_brng,\n"
        + "  db.nama_brng,\n"
        + "  db.h_beli,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='GD' THEN x.stok_awal    ELSE 0 END) AS stok_awal_gd,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='GD' THEN x.total_masuk  ELSE 0 END) AS masuk_gd,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='GD' THEN x.total_keluar ELSE 0 END) AS keluar_gd,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='GD' THEN x.total_sisa   ELSE 0 END) AS sisa_gd,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='AP' THEN x.stok_awal    ELSE 0 END) AS stok_awal_ap,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='AP' THEN x.total_masuk  ELSE 0 END) AS masuk_ap,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='AP' THEN x.total_keluar ELSE 0 END) AS keluar_ap,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='AP' THEN x.total_sisa   ELSE 0 END) AS sisa_ap,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='APK' THEN x.stok_awal    ELSE 0 END) AS stok_awal_apk,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='APK' THEN x.total_masuk  ELSE 0 END) AS masuk_apk,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='APK' THEN x.total_keluar ELSE 0 END) AS keluar_apk,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='APK' THEN x.total_sisa   ELSE 0 END) AS sisa_apk,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FRI' THEN x.stok_awal    ELSE 0 END) AS stok_awal_fri,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FRI' THEN x.total_masuk  ELSE 0 END) AS masuk_fri,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FRI' THEN x.total_keluar ELSE 0 END) AS keluar_fri,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FRI' THEN x.total_sisa   ELSE 0 END) AS sisa_fri,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FIBS' THEN x.stok_awal    ELSE 0 END) AS stok_awal_fibs,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FIBS' THEN x.total_masuk  ELSE 0 END) AS masuk_fibs,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FIBS' THEN x.total_keluar ELSE 0 END) AS keluar_fibs,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FIBS' THEN x.total_sisa   ELSE 0 END) AS sisa_fibs,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FIG' THEN x.stok_awal    ELSE 0 END) AS stok_awal_fig,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FIG' THEN x.total_masuk  ELSE 0 END) AS masuk_fig,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FIG' THEN x.total_keluar ELSE 0 END) AS keluar_fig,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FIG' THEN x.total_sisa   ELSE 0 END) AS sisa_fig,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FEC' THEN x.stok_awal    ELSE 0 END) AS stok_awal_fec,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FEC' THEN x.total_masuk  ELSE 0 END) AS masuk_fec,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FEC' THEN x.total_keluar ELSE 0 END) AS keluar_fec,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='FEC' THEN x.total_sisa   ELSE 0 END) AS sisa_fec,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9401' THEN x.stok_awal    ELSE 0 END) AS stok_awal_lab,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9401' THEN x.total_masuk  ELSE 0 END) AS masuk_lab,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9401' THEN x.total_keluar ELSE 0 END) AS keluar_lab,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9401' THEN x.total_sisa   ELSE 0 END) AS sisa_lab,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9402' THEN x.stok_awal    ELSE 0 END) AS stok_awal_rad,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9402' THEN x.total_masuk  ELSE 0 END) AS masuk_rad,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9402' THEN x.total_keluar ELSE 0 END) AS keluar_rad,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9402' THEN x.total_sisa   ELSE 0 END) AS sisa_rad,\n"
        + "  SUM(x.total_sisa) AS total_sisa_all\n"
        + "FROM databarang db\n"
        + "JOIN perbangsal x ON x.kode_brng = db.kode_brng\n"
        + "GROUP BY db.kode_brng, db.nama_brng, db.h_beli\n"
        + "HAVING SUM(x.total_sisa) > 0\n"
        + "ORDER BY db.nama_brng";
}

    
    // Query GUDANG UMUM + depo (9902/9818/9820) dari ipsrs_riwayat_barang_test.
    // Saldo KUMULATIF: stok_awal = akumulasi (masuk-keluar) SEBELUM periode; masuk/keluar = SUM dalam periode.
    private String getQueryUmumPerBangsal() {
        return ""
        + "WITH kk AS (\n"
        + "  SELECT DISTINCT kd_bangsal, kode_brng\n"
        + "  FROM ipsrs_riwayat_barang_test\n"
        + "  WHERE status='SIMPAN' AND kd_bangsal IN ('9902','9818','9820') AND tanggal <= ?\n"
        + "),\n"
        + "mov AS (\n"
        + "  SELECT kd_bangsal, kode_brng, SUM(masuk) AS total_masuk, SUM(keluar) AS total_keluar\n"
        + "  FROM ipsrs_riwayat_barang_test\n"
        + "  WHERE status='SIMPAN' AND kd_bangsal IN ('9902','9818','9820') AND tanggal BETWEEN ? AND ?\n"
        + "  GROUP BY kd_bangsal, kode_brng\n"
        + "),\n"
        + "opn AS (\n"
        + "  SELECT kd_bangsal, kode_brng, SUM(masuk) - SUM(keluar) AS stok_awal\n"
        + "  FROM ipsrs_riwayat_barang_test\n"
        + "  WHERE status='SIMPAN' AND kd_bangsal IN ('9902','9818','9820') AND tanggal < ?\n"
        + "  GROUP BY kd_bangsal, kode_brng\n"
        + "),\n"
        + "perbangsal AS (\n"
        + "  SELECT k.kd_bangsal, k.kode_brng,\n"
        + "         COALESCE(o.stok_awal,0) AS stok_awal,\n"
        + "         COALESCE(m.total_masuk,0) AS total_masuk,\n"
        + "         COALESCE(m.total_keluar,0) AS total_keluar,\n"
        + "         COALESCE(o.stok_awal,0) + COALESCE(m.total_masuk,0) - COALESCE(m.total_keluar,0) AS total_sisa\n"
        + "  FROM kk k\n"
        + "  LEFT JOIN mov m ON m.kd_bangsal=k.kd_bangsal AND m.kode_brng=k.kode_brng\n"
        + "  LEFT JOIN opn o ON o.kd_bangsal=k.kd_bangsal AND o.kode_brng=k.kode_brng\n"
        + ")\n"
        + "SELECT\n"
        + "  db.kode_brng,\n"
        + "  MAX(db.nama_brng) AS nama_brng,\n"
        + "  MAX(COALESCE(hb.h_beli,0)) AS h_beli,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9902' THEN x.stok_awal    ELSE 0 END) AS stok_awal_gu,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9902' THEN x.total_masuk  ELSE 0 END) AS masuk_gu,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9902' THEN x.total_keluar ELSE 0 END) AS keluar_gu,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9902' THEN x.total_sisa   ELSE 0 END) AS sisa_gu,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9818' THEN x.stok_awal    ELSE 0 END) AS stok_awal_dnm,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9818' THEN x.total_masuk  ELSE 0 END) AS masuk_dnm,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9818' THEN x.total_keluar ELSE 0 END) AS keluar_dnm,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9818' THEN x.total_sisa   ELSE 0 END) AS sisa_dnm,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9820' THEN x.stok_awal    ELSE 0 END) AS stok_awal_mdsi,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9820' THEN x.total_masuk  ELSE 0 END) AS masuk_mdsi,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9820' THEN x.total_keluar ELSE 0 END) AS keluar_mdsi,\n"
        + "  SUM(CASE WHEN x.kd_bangsal='9820' THEN x.total_sisa   ELSE 0 END) AS sisa_mdsi,\n"
        + "  SUM(x.total_sisa) AS total_sisa_all\n"
        + "FROM ipsrsbarang db\n"
        + "JOIN perbangsal x ON x.kode_brng = db.kode_brng\n"
        + "LEFT JOIN (\n"
        + "  SELECT s1.kode_brng, s1.harga AS h_beli\n"
        + "  FROM stok_batch s1\n"
        + "  JOIN (SELECT kode_brng, MAX(batch_id) AS mx FROM stok_batch GROUP BY kode_brng) t\n"
        + "    ON t.kode_brng=s1.kode_brng AND t.mx=s1.batch_id\n"
        + ") hb ON hb.kode_brng = db.kode_brng\n"
        + "GROUP BY db.kode_brng\n"
        + "HAVING SUM(x.total_sisa) <> 0\n"
        + "ORDER BY MAX(db.nama_brng)";
    }

    public void isCek(){
        BtnPrint.setEnabled(akses.getdemografi_umur_kunjungan());
    }

    
}
