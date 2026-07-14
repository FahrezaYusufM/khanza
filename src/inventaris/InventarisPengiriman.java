package inventaris;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import inventory.DlgCetakKlaim;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariPetugas;
import org.json.JSONArray;
import org.json.JSONObject;

public class InventarisPengiriman extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps, psracikan, ps2;
    private ResultSet rs, rsracikan, rs2;
    private DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private Date date = new Date();
    private String now=dateFormat.format(date),rincianobat="";
    private double total=0;
    private int i;
    private final DlgCariPetugas petugas=new DlgCariPetugas(null,false);
//    private final DlgCetakKlaim klaim=new DlgCetakKlaim(null,false);
    // Lokasi RSJD Amino
    private static final double LAT_AMINO = -7.009683292984138;
    private static final double LON_AMINO = 110.46495038077207;
//    -7.009683292984138, 110.46495038077207
//-7.009683292984138, 110.46495038077207
    
//    public static String perbaikiAlamatDenganAI(String alamat) {
//        try {
//            String apiKey = "Bearer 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"; // API key dari openrouter.ai
//            String model = "openrouter/mistral-7b"; // Bisa juga pakai model lain
//            String urlString = "https://openrouter.ai/api/v1/chat/completions";
//
//            URL url = new URL(urlString);
//            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//            conn.setRequestMethod("POST");
//            conn.setDoOutput(true);
//            conn.setRequestProperty("Content-Type", "application/json");
//            conn.setRequestProperty("Authorization", apiKey);
//
//            String prompt = "Perbaiki alamat berikut agar lebih jelas untuk pencarian peta atau Google Maps: \"" + alamat + "\"";
//
//            String jsonInput = "{"
//            + "\"model\": \"" + model + "\","
//            + "\"messages\": ["
//            + "  {\"role\": \"system\", \"content\": \"Kamu adalah pembantu pencari lokasi\"},"
//            + "  {\"role\": \"user\", \"content\": \"" + prompt + "\"}"
//            + "]"
//            + "}";
//
//            try (OutputStream os = conn.getOutputStream()) {
//                byte[] input = jsonInput.getBytes("utf-8");
//                os.write(input, 0, input.length);
//            }
//
//            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
//            StringBuilder response = new StringBuilder();
//            String line;
//            while ((line = br.readLine()) != null) {
//                response.append(line.trim());
//            }
//
//            JSONObject obj = new JSONObject(response.toString());
//            String hasil = obj.getJSONArray("choices")
//                              .getJSONObject(0)
//                              .getJSONObject("message")
//                              .getString("content");
//
//            return hasil;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return alamat; // fallback pakai alamat awal
//        }
//    }


//    private double[] getKoordinatDariAlamat(String alamat) throws Exception {
//        String encodedAlamat = URLEncoder.encode(alamat, "UTF-8");
//        String urlStr = "https://nominatim.openstreetmap.org/search?q=" + encodedAlamat + "&format=json&limit=1";
//
//        URL url = new URL(urlStr);
//        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//        conn.setRequestProperty("User-Agent", "Mozilla/5.0");
//
//        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
//        StringBuilder responseStr = new StringBuilder();
//        String line;
//        while ((line = reader.readLine()) != null) {
//            responseStr.append(line);
//        }
//        reader.close();
//
//        JSONArray results = new JSONArray(responseStr.toString());
//        if (results.length() == 0) throw new Exception("Alamat tidak ditemukan.");
//
//        JSONObject result = results.getJSONObject(0);
//        double lat = result.getDouble("lat");
//        double lon = result.getDouble("lon");
//        return new double[]{lat, lon};
//    }
//
//    private double hitungJarak(double lat1, double lon1, double lat2, double lon2) {
//        final int R = 6371; // km
//        double dLat = Math.toRadians(lat2 - lat1);
//        double dLon = Math.toRadians(lon2 - lon1);
//        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
//                   Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
//                   Math.sin(dLon / 2) * Math.sin(dLon / 2);
//        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
//        return R * c;
//    }


    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public InventarisPengiriman(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        noResep.setVisible(false);

        Object[] row={"Resi","No.Rawat","No.Rekam Medis","Nama Pasien","Tanggal",
            "Nama Penerima","Alamat Penerima","No.Telp","Status","No.Resep"};
        tabMode=new DefaultTableModel(null,row){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDokter.setModel(tabMode);

        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(100);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(100);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(150);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(100);
            }
        }
        tbDokter.setDefaultRenderer(Object.class, new WarnaTable());

        Kd.setDocument(new batasInput((byte)10).getKata(Kd));
        Nm.setDocument(new batasInput((byte)50).getKata(Nm));      
//        Alamat.setDocument(new batasInput((byte)155).getKata(Alamat)); 
        Telp.setDocument(new batasInput((byte)13).getOnlyAngka(Telp));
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
        
        petugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(petugas.getTable().getSelectedRow()!= -1){ 
                    KdPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());   
                    KdPetugas.requestFocus();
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
        
        ChkInput.setSelected(false);
        isForm();   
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
        MnCetak = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        jPanel2 = new javax.swing.JPanel();
        panelisi2 = new widget.panelisi();
        label9 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        label10 = new widget.Label();
        LCount = new widget.Label();
        panelisi1 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        FormInput = new widget.PanelBiasa();
        label12 = new widget.Label();
        Kd = new widget.TextBox();
        Nm = new widget.TextBox();
        label18 = new widget.Label();
        label26 = new widget.Label();
        Telp = new widget.TextBox();
        Alamat = new widget.TextBox();
        button1 = new widget.Button();
        jLabel1 = new javax.swing.JLabel();
        label27 = new widget.Label();
        TNoRw = new widget.TextBox();
        TNoRm = new widget.TextBox();
        noResep = new widget.TextBox();
        label32 = new widget.Label();
        label28 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnSeekPetugas2 = new widget.Button();
        Kel = new widget.TextBox();
        label33 = new widget.Label();
        label34 = new widget.Label();
        Kec = new widget.TextBox();
        NmPasien = new widget.TextBox();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnCetak.setBackground(new java.awt.Color(255, 255, 254));
        MnCetak.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetak.setForeground(new java.awt.Color(50, 50, 50));
        MnCetak.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetak.setText("Pengiriman");
        MnCetak.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnCetak.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnCetak.setName("MnCetak"); // NOI18N
        MnCetak.setPreferredSize(new java.awt.Dimension(200, 28));
        MnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetak);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Pengiriman Obat ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        jPanel2.setName("jPanel2"); // NOI18N
        jPanel2.setOpaque(false);
        jPanel2.setPreferredSize(new java.awt.Dimension(816, 100));
        jPanel2.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi2.setBackground(new java.awt.Color(255, 150, 255));
        panelisi2.setName("panelisi2"); // NOI18N
        panelisi2.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        label9.setText("Key Word :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi2.add(label9);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(400, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi2.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('1');
        BtnCari.setToolTipText("Alt+1");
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
        panelisi2.add(BtnCari);

        label10.setText("Record :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi2.add(label10);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi2.add(LCount);

        jPanel2.add(panelisi2, java.awt.BorderLayout.PAGE_START);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16i.png"))); // NOI18N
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
        panelisi1.add(BtnBatal);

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
        panelisi1.add(BtnHapus);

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
        panelisi1.add(BtnEdit);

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

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(100, 30));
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

        jPanel2.add(panelisi1, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel2, java.awt.BorderLayout.PAGE_END);

        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setOpaque(true);

        tbDokter.setAutoCreateRowSorter(true);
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
        tbDokter.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbDokter.setComponentPopupMenu(jPopupMenu1);
        tbDokter.setName("tbDokter"); // NOI18N
        tbDokter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDokterMouseClicked(evt);
            }
        });
        tbDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbDokterKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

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

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(660, 107));
        FormInput.setLayout(null);

        label12.setText("Kode Pengiriman :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(75, 23));
        FormInput.add(label12);
        label12.setBounds(460, 120, 100, 23);

        Kd.setName("Kd"); // NOI18N
        Kd.setPreferredSize(new java.awt.Dimension(207, 23));
        Kd.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdKeyPressed(evt);
            }
        });
        FormInput.add(Kd);
        Kd.setBounds(570, 120, 100, 23);

        Nm.setName("Nm"); // NOI18N
        Nm.setPreferredSize(new java.awt.Dimension(207, 23));
        Nm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NmKeyPressed(evt);
            }
        });
        FormInput.add(Nm);
        Nm.setBounds(110, 40, 370, 23);

        label18.setText("Nama Penerima :");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(75, 23));
        FormInput.add(label18);
        label18.setBounds(0, 42, 100, 23);

        label26.setText("No.Telp (WA) :");
        label26.setName("label26"); // NOI18N
        label26.setPreferredSize(new java.awt.Dimension(65, 23));
        FormInput.add(label26);
        label26.setBounds(580, 10, 80, 23);

        Telp.setName("Telp"); // NOI18N
        Telp.setPreferredSize(new java.awt.Dimension(207, 23));
        Telp.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                TelpMouseMoved(evt);
            }
        });
        Telp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TelpMouseExited(evt);
            }
        });
        Telp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TelpKeyPressed(evt);
            }
        });
        FormInput.add(Telp);
        Telp.setBounds(670, 10, 140, 23);

        Alamat.setName("Alamat"); // NOI18N
        Alamat.setPreferredSize(new java.awt.Dimension(207, 23));
        Alamat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlamatKeyPressed(evt);
            }
        });
        FormInput.add(Alamat);
        Alamat.setBounds(110, 70, 230, 23);

        button1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Direct-walkway24.png"))); // NOI18N
        button1.setText("Cek Radius");
        button1.setName("button1"); // NOI18N
        button1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button1ActionPerformed(evt);
            }
        });
        FormInput.add(button1);
        button1.setBounds(740, 70, 130, 30);

        jLabel1.setName("jLabel1"); // NOI18N
        FormInput.add(jLabel1);
        jLabel1.setBounds(120, 200, 260, 30);

        label27.setText("Kurir :");
        label27.setName("label27"); // NOI18N
        label27.setPreferredSize(new java.awt.Dimension(65, 23));
        FormInput.add(label27);
        label27.setBounds(500, 40, 80, 23);

        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.setPreferredSize(new java.awt.Dimension(207, 23));
        TNoRw.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                TNoRwMouseMoved(evt);
            }
        });
        TNoRw.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TNoRwMouseExited(evt);
            }
        });
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(220, 10, 170, 23);

        TNoRm.setName("TNoRm"); // NOI18N
        TNoRm.setPreferredSize(new java.awt.Dimension(207, 23));
        TNoRm.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                TNoRmMouseMoved(evt);
            }
        });
        TNoRm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TNoRmMouseExited(evt);
            }
        });
        TNoRm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRmKeyPressed(evt);
            }
        });
        FormInput.add(TNoRm);
        TNoRm.setBounds(110, 10, 110, 23);

        noResep.setName("noResep"); // NOI18N
        noResep.setPreferredSize(new java.awt.Dimension(207, 23));
        noResep.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                noResepMouseMoved(evt);
            }
        });
        noResep.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                noResepMouseExited(evt);
            }
        });
        noResep.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                noResepKeyPressed(evt);
            }
        });
        FormInput.add(noResep);
        noResep.setBounds(680, 120, 170, 23);

        label32.setText("Kel.");
        label32.setName("label32"); // NOI18N
        label32.setPreferredSize(new java.awt.Dimension(75, 23));
        FormInput.add(label32);
        label32.setBounds(330, 70, 40, 23);

        label28.setText("Pasien :");
        label28.setName("label28"); // NOI18N
        label28.setPreferredSize(new java.awt.Dimension(65, 23));
        FormInput.add(label28);
        label28.setBounds(20, 10, 80, 23);

        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        KdPetugas.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                KdPetugasMouseMoved(evt);
            }
        });
        KdPetugas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                KdPetugasMouseExited(evt);
            }
        });
        KdPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugasKeyPressed(evt);
            }
        });
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(590, 40, 110, 23);

        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        NmPetugas.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                NmPetugasMouseMoved(evt);
            }
        });
        NmPetugas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                NmPetugasMouseExited(evt);
            }
        });
        NmPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NmPetugasKeyPressed(evt);
            }
        });
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(700, 40, 170, 23);

        BtnSeekPetugas2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeekPetugas2.setMnemonic('5');
        BtnSeekPetugas2.setToolTipText("ALt+5");
        BtnSeekPetugas2.setName("BtnSeekPetugas2"); // NOI18N
        BtnSeekPetugas2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeekPetugas2ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeekPetugas2);
        BtnSeekPetugas2.setBounds(870, 40, 28, 20);

        Kel.setName("Kel"); // NOI18N
        Kel.setPreferredSize(new java.awt.Dimension(207, 23));
        Kel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KelKeyPressed(evt);
            }
        });
        FormInput.add(Kel);
        Kel.setBounds(380, 70, 150, 23);

        label33.setText("Alamat Penerima :");
        label33.setName("label33"); // NOI18N
        label33.setPreferredSize(new java.awt.Dimension(75, 23));
        FormInput.add(label33);
        label33.setBounds(0, 72, 100, 23);

        label34.setText("Kec.");
        label34.setName("label34"); // NOI18N
        label34.setPreferredSize(new java.awt.Dimension(75, 23));
        FormInput.add(label34);
        label34.setBounds(530, 70, 40, 23);

        Kec.setName("Kec"); // NOI18N
        Kec.setPreferredSize(new java.awt.Dimension(207, 23));
        Kec.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KecKeyPressed(evt);
            }
        });
        FormInput.add(Kec);
        Kec.setBounds(580, 70, 150, 23);

        NmPasien.setName("NmPasien"); // NOI18N
        NmPasien.setPreferredSize(new java.awt.Dimension(207, 23));
        NmPasien.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                NmPasienMouseMoved(evt);
            }
        });
        NmPasien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                NmPasienMouseExited(evt);
            }
        });
        NmPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NmPasienKeyPressed(evt);
            }
        });
        FormInput.add(NmPasien);
        NmPasien.setBounds(390, 10, 170, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbDokter.requestFocus();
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

    private void tbDokterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDokterMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbDokterMouseClicked

    private void tbDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDokterKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbDokterKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(Nm.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Pilih dulu data yang akan Anda hapus dengan menklik data pada tabel...!!!");
            tbDokter.requestFocus();
        }else{
            Valid.hapusTable(tabMode,Kd,"inventaris_suplier","kode_suplier");
            tampil();
            emptTeks();
        }
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(Kd.getText().trim().equals("")){
            Valid.textKosong(Kd,"Kode Supplier");
        }else if(Nm.getText().trim().equals("")){
            Valid.textKosong(Nm,"Nama Supplier");
        }else if(Alamat.getText().trim().equals("")){
            Valid.textKosong(Alamat,"Alamat Supplier");
        }else if(Telp.getText().trim().equals("")){
            Valid.textKosong(Telp,"No.Telp");
        }else{
            Valid.editTable(tabMode,"inventaris_suplier","kode_suplier","?","kode_suplier=?,nama_suplier=?,alamat=?,kota=?,no_telp=?,nama_bank=?,rekening=?",8,new String[]{
                Kd.getText(),Nm.getText(),Alamat.getText(),Telp.getText(),tbDokter.getValueAt(tbDokter.getSelectedRow(),0).toString()
            });
            if(tabMode.getRowCount()!=0){tampil();}
            emptTeks();

        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        BtnCariActionPerformed(evt);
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
            Valid.MyReportqry("rptSuplier.jasper","report","::[ Data Suplier ]::","select inventaris_suplier.kode_suplier, inventaris_suplier.nama_suplier, "+
                    " inventaris_suplier.alamat,inventaris_suplier.kota, inventaris_suplier.no_telp,inventaris_suplier.nama_bank,inventaris_suplier.rekening from inventaris_suplier "+
                    " where inventaris_suplier.kode_suplier like '%"+TCari.getText().trim()+"%' or "+
                    " inventaris_suplier.nama_suplier like '%"+TCari.getText().trim()+"%' or "+
                    " inventaris_suplier.alamat like '%"+TCari.getText().trim()+"%' or "+
                    " inventaris_suplier.kota like '%"+TCari.getText().trim()+"%' or "+
                    " inventaris_suplier.nama_bank like '%"+TCari.getText().trim()+"%' or "+
                    " inventaris_suplier.no_telp like '%"+TCari.getText().trim()+"%' order by inventaris_suplier.kode_suplier",param);            
        }
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnEdit,BtnAll);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampil();
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
            dispose();  
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){            
            dispose();              
        }else{Valid.pindah(evt,BtnAll,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(Kd.getText().trim().equals("")){
            Valid.textKosong(Kd,"Kode Supplier");
        }else if(Nm.getText().trim().equals("")){
            Valid.textKosong(Nm,"Nama Supplier");
        }else if(Alamat.getText().trim().equals("")){
            Valid.textKosong(Alamat,"Alamat Supplier");
        }else if(Telp.getText().trim().equals("")){
            Valid.textKosong(Telp,"No.Telp");
        }else{
            if(Sequel.menyimpantf("pengiriman_obat","?,?,CONCAT(CURDATE(), ' ', CURTIME()),?,?,?,?,?","Resi",7,new String[]{
                Kd.getText(),TNoRw.getText(),Nm.getText(),Alamat.getText()+", "+Kel.getText()+", "+Kec.getText(),Telp.getText(),"Menunggu Pengiriman",noResep.getText()     
            })==true){
                tampil();
                emptTeks();
            }                
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,Telp,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        ChkInput.setSelected(true);
        isForm(); 
        emptTeks();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
  isForm();                
}//GEN-LAST:event_ChkInputActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tampil();
    }//GEN-LAST:event_formWindowOpened

    private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdKeyPressed
//        Valid.pindah(evt,NoRek,Telp,TCari);
    }//GEN-LAST:event_KdKeyPressed

    private void NmKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NmKeyPressed
        Valid.pindah(evt,Telp,Alamat);
    }//GEN-LAST:event_NmKeyPressed

    private void TelpMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TelpMouseMoved
        if(Telp.getText().equals("0")||Telp.getText().equals("0.0")){
            Telp.setText("");
        }
    }//GEN-LAST:event_TelpMouseMoved

    private void TelpMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TelpMouseExited
        if(Telp.getText().equals("")){
            Telp.setText("0");
        }
    }//GEN-LAST:event_TelpMouseExited

    private void TelpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TelpKeyPressed
        Valid.pindah(evt,Kd,Nm);
    }//GEN-LAST:event_TelpKeyPressed

    private void AlamatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlamatKeyPressed
//        Valid.pindah(evt,Nm,Kota);
    }//GEN-LAST:event_AlamatKeyPressed

    private void button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button1ActionPerformed
//        String alamat = Alamat.getText().trim();
//        if (alamat.isEmpty()) {
//            jLabel1.setText("❌ Alamat tidak boleh kosong.");
//            return;
//        }
//
//        try {
//            double[] koordinat = getKoordinatDariAlamat(alamat);
//            double jarak = hitungJarak(LAT_AMINO, LON_AMINO, koordinat[0], koordinat[1]);
//            String hasil = String.format("Jarak: %.2f km. ", jarak);
//            if (jarak > 8) {
//                hasil += "⚠️ Di luar radius 8 km.";
//            } else {
//                hasil += "✅ Masih dalam radius.";
//            }
//            jLabel1.setText(hasil);
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            jLabel1.setText("⚠️ Gagal mengecek lokasi.");
//        }
//        String alamat = Alamat.getText();
//        String kel = Kel.getText();
//        String kec = Kec.getText();
//        if(Sequel.cariInteger("select count(radius_antar.kelurahan) from radius_antar where radius_antar.kelurahan like ?","%"+Alamat.getText()+"%")==0){
//            cekAlamat(alamat);
//        } else {
//            JOptionPane.showMessageDialog(null,"✅ Alamat dalam jangkauan");
//        }
//        cekAlamat(alamat + ", Kel. " + kel + ", Kec. " + kec);
//        cekAlamat(alamat + " " + kel + " " + kec);
        cekKel();
//        cekAlamat(alamat + kel + kec + ", Semarang, Indonesia");
//        cekAlamat(alamat);
//        String alamat = Alamat.getText();
//        double[] koordinat = getKoordinat(alamat);
//
//        if (koordinat == null) {
//            String alamatAI = perbaikiAlamatDenganAI(alamat);
//            koordinat = getKoordinat(alamatAI);
//        }
//
//        if (koordinat != null) {
//            double jarak = hitungJarak(LAT_AMINO, LON_AMINO, koordinat[0], koordinat[1]);
//            // tampilkan hasil
//        }

    }//GEN-LAST:event_button1ActionPerformed

    private void TNoRwMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TNoRwMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRwMouseMoved

    private void TNoRwMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TNoRwMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRwMouseExited

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRwKeyPressed

    private void TNoRmMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TNoRmMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRmMouseMoved

    private void TNoRmMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TNoRmMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRmMouseExited

    private void TNoRmKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRmKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRmKeyPressed

    private void MnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakActionPerformed
        Sequel.queryu("delete from temporary_resep where temp37='"+akses.getalamatip()+"'");
            try {
                i=0;
                ps=koneksi.prepareStatement(
                    "select databarang.nama_brng,aturan_pakai.aturan,detail_pemberian_obat.jml,kodesatuan.satuan "+
                    "from resep_obat inner join reg_periksa inner join "+
                    "aturan_pakai inner join databarang inner join detail_pemberian_obat "+
                    "inner join kodesatuan on resep_obat.no_rawat=reg_periksa.no_rawat  "+
                    "and databarang.kode_brng=aturan_pakai.kode_brng and "+
                    "detail_pemberian_obat.kode_brng=databarang.kode_brng " +
                    "and resep_obat.no_rawat=aturan_pakai.no_rawat and "+
                    "resep_obat.tgl_perawatan=aturan_pakai.tgl_perawatan and " +
                    "resep_obat.jam=aturan_pakai.jam and resep_obat.no_rawat=detail_pemberian_obat.no_rawat "+
                    "and resep_obat.tgl_perawatan=detail_pemberian_obat.tgl_perawatan and " +
                    "resep_obat.jam=detail_pemberian_obat.jam and kodesatuan.kode_sat=databarang.kode_sat "+
                    "where resep_obat.no_resep=? and aturan_pakai.aturan<>''");
                try {
                    ps.setString(1,tbDokter.getValueAt(tbDokter.getSelectedRow(),9).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        Sequel.menyimpan("temporary_resep","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?",38,new String[]{
                            ""+i,rs.getString("nama_brng"),rs.getString("aturan"),rs.getString("jml"),rs.getString("satuan"),"","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","",akses.getalamatip()
                        });
                        i++;
                    }
                } catch (Exception e) {
                    System.out.println("Notif 1 : "+e);
                } finally{
                    if(rs!=null){
                        rs.close();
                    }
                    if(ps!=null){
                        ps.close();
                    }
                }
                
                psracikan=koneksi.prepareStatement(
                    "select obat_racikan.no_racik,obat_racikan.nama_racik,obat_racikan.tgl_perawatan,obat_racikan.jam," +
                    "obat_racikan.no_rawat,obat_racikan.aturan_pakai,obat_racikan.jml_dr,metode_racik.nm_racik " +
                    "from resep_obat inner join reg_periksa inner join " +
                    "obat_racikan inner join metode_racik on resep_obat.no_rawat=reg_periksa.no_rawat " +
                    "and obat_racikan.kd_racik=metode_racik.kd_racik " +
                    "and resep_obat.no_rawat=obat_racikan.no_rawat and " +
                    "resep_obat.tgl_perawatan=obat_racikan.tgl_perawatan and " +
                    "resep_obat.jam=obat_racikan.jam and resep_obat.no_rawat=obat_racikan.no_rawat "+
                    "where resep_obat.no_resep=?");
                try {
                    psracikan.setString(1,tbDokter.getValueAt(tbDokter.getSelectedRow(),9).toString());
                    rsracikan=psracikan.executeQuery();
                    while(rsracikan.next()){
                        rincianobat="";
                        ps2=koneksi.prepareStatement(
                            "select databarang.nama_brng,detail_pemberian_obat.jml from "+
                            "detail_pemberian_obat inner join databarang inner join detail_obat_racikan "+
                            "on detail_pemberian_obat.kode_brng=databarang.kode_brng and "+
                            "detail_pemberian_obat.kode_brng=detail_obat_racikan.kode_brng and "+
                            "detail_pemberian_obat.tgl_perawatan=detail_obat_racikan.tgl_perawatan and "+
                            "detail_pemberian_obat.jam=detail_obat_racikan.jam and "+
                            "detail_pemberian_obat.no_rawat=detail_obat_racikan.no_rawat "+
                            "where detail_pemberian_obat.tgl_perawatan=? and detail_pemberian_obat.jam=? and "+
                            "detail_pemberian_obat.no_rawat=? and detail_obat_racikan.no_racik=? order by databarang.kode_brng");
                        try {
                            ps2.setString(1,rsracikan.getString("tgl_perawatan"));
                            ps2.setString(2,rsracikan.getString("jam"));
                            ps2.setString(3,rsracikan.getString("no_rawat"));
                            ps2.setString(4,rsracikan.getString("no_racik"));
                            rs2=ps2.executeQuery();
                            total=0;
                            while(rs2.next()){
                                rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+","+rincianobat;
                            }                                
                        } catch (Exception e) {
                            System.out.println("Notifikasi Detail Racikan : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        rincianobat = rincianobat.substring(0,rincianobat.length() - 1);
                        
                        Sequel.menyimpan("temporary_resep","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?",38,new String[]{
                            ""+i,rsracikan.getString("nama_racik")+" ("+rincianobat+")",rsracikan.getString("aturan_pakai"),rsracikan.getString("jml_dr"),rsracikan.getString("nm_racik"),"","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","",akses.getalamatip()
                        });
                        i++;
                    }
                } catch (Exception e) {
                    System.out.println("Notif Racikan : "+e);
                } finally{
                    if(rsracikan!=null){
                        rsracikan.close();
                    }
                    if(psracikan!=null){
                        psracikan.close();
                    }
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }
        if(tbDokter.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());          
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            param.put("pasien",tbDokter.getValueAt(tbDokter.getSelectedRow(),3).toString()); 
            param.put("penerima",tbDokter.getValueAt(tbDokter.getSelectedRow(),5).toString()); 
            param.put("alamat",tbDokter.getValueAt(tbDokter.getSelectedRow(),6).toString()); 
            param.put("telp",tbDokter.getValueAt(tbDokter.getSelectedRow(),7).toString()); 
            param.put("resi",tbDokter.getValueAt(tbDokter.getSelectedRow(),0).toString()); 
//            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
//            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString())); 
//            Sequel.mengedit("resep_obat","no_resep='"+noresep+"'","tgl_perawatan='"+Valid.SetTgl(DTPTgl.getSelectedItem()+"")+"',jam='"+cmbJam.getSelectedItem()+":"+cmbMnt.getSelectedItem()+":"+cmbDtk.getSelectedItem()+"'");
            
            Valid.MyReportqry("rptResiObat.jasper","report","::[ Resi Pengiriman ]::",
                "select * from temporary_resep where temporary_resep.temp37='"+akses.getalamatip()+"' order by temporary_resep.no",param);
        }
    }//GEN-LAST:event_MnCetakActionPerformed

    private void noResepMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_noResepMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_noResepMouseMoved

    private void noResepMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_noResepMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_noResepMouseExited

    private void noResepKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_noResepKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_noResepKeyPressed

    private void KdPetugasMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_KdPetugasMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugasMouseMoved

    private void KdPetugasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_KdPetugasMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugasMouseExited

    private void KdPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugasKeyPressed

    private void NmPetugasMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NmPetugasMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_NmPetugasMouseMoved

    private void NmPetugasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NmPetugasMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_NmPetugasMouseExited

    private void NmPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NmPetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NmPetugasKeyPressed

    private void BtnSeekPetugas2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeekPetugas2ActionPerformed
//        akses.setform("DlgRawatJalan");
        petugas.emptTeks();
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(true);
        petugas.setVisible(true);   
//klaim.setSize(internalFrame1.getWidth() - 40, internalFrame1.getHeight() - 40);
//                                    klaim.setLocationRelativeTo(internalFrame1);
//                                    klaim.cetak(rs.getString("no_sep"));
//                                    klaim.tampil();
//                                    klaim.setVisible(true);
//        JOptionPane.showMessageDialog(null, "Cek");
    }//GEN-LAST:event_BtnSeekPetugas2ActionPerformed

    private void KelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KelKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KelKeyPressed

    private void KecKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KecKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KecKeyPressed

    private void NmPasienMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NmPasienMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_NmPasienMouseMoved

    private void NmPasienMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NmPasienMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_NmPasienMouseExited

    private void NmPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NmPasienKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NmPasienKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            InventarisPengiriman dialog = new InventarisPengiriman(new javax.swing.JFrame(), true);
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
    private widget.TextBox Alamat;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSeekPetugas2;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.PanelBiasa FormInput;
    private widget.TextBox Kd;
    private widget.TextBox KdPetugas;
    private widget.TextBox Kec;
    private widget.TextBox Kel;
    private widget.Label LCount;
    private javax.swing.JMenuItem MnCetak;
    private widget.TextBox Nm;
    private widget.TextBox NmPasien;
    private widget.TextBox NmPetugas;
    private javax.swing.JPanel PanelInput;
    private widget.TextBox TCari;
    private widget.TextBox TNoRm;
    private widget.TextBox TNoRw;
    private widget.TextBox Telp;
    private widget.Button button1;
    private widget.InternalFrame internalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.Label label10;
    private widget.Label label12;
    private widget.Label label18;
    private widget.Label label26;
    private widget.Label label27;
    private widget.Label label28;
    private widget.Label label32;
    private widget.Label label33;
    private widget.Label label34;
    private widget.Label label9;
    private widget.TextBox noResep;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi2;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement("SELECT pengiriman_obat.resi, " +
            "pengiriman_obat.no_rawat, " +
            "reg_periksa.no_rkm_medis, " +
            "pasien.nm_pasien, " +
            "pengiriman_obat.tanggal, " +
            "pengiriman_obat.nama_penerima, " +
            "pengiriman_obat.alamat_penerima, " +
            "pengiriman_obat.no_telp, " +
            "pengiriman_obat.status, " +
            "pengiriman_obat.no_resep " +
            " FROM pengiriman_obat " +
            " INNER JOIN reg_periksa ON reg_periksa.no_rawat = pengiriman_obat.no_rawat " +
            " INNER JOIN pasien ON pasien.no_rkm_medis = reg_periksa.no_rkm_medis where pengiriman_obat.no_rawat like ?");
            try {
                ps.setString(1,"%"+TCari.getText().trim()+"%");
//                ps.setString(2,"%"+TCari.getText().trim()+"%");
//                ps.setString(3,"%"+TCari.getText().trim()+"%");
//                ps.setString(4,"%"+TCari.getText().trim()+"%");
//                ps.setString(5,"%"+TCari.getText().trim()+"%");
//                ps.setString(6,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),
                        rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8),
                        rs.getString(9),rs.getString(10)
                    });
                }
            } catch (Exception e) {
                System.out.println(e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    public void emptTeks() {
        Kd.setText("");
        Nm.setText("");
        Alamat.setText("");
//        Kota.setText("");
        Telp.setText("0");
//        Bank.setText("");
//        NoRek.setText("");
        
        Kd.requestFocus();
        Valid.autoNomer("pengiriman_obat","APO",5,Kd);
    }

    private void getData() {
        if(tbDokter.getSelectedRow()!= -1){
            Kd.setText(tabMode.getValueAt(tbDokter.getSelectedRow(),0).toString());
            TNoRm.setText(tabMode.getValueAt(tbDokter.getSelectedRow(),2).toString());
            TNoRw.setText(tabMode.getValueAt(tbDokter.getSelectedRow(),1).toString());
            Nm.setText(tabMode.getValueAt(tbDokter.getSelectedRow(),5).toString());
            Alamat.setText(tabMode.getValueAt(tbDokter.getSelectedRow(),6).toString());
            Telp.setText(tabMode.getValueAt(tbDokter.getSelectedRow(),7).toString());
            NmPasien.setText(tabMode.getValueAt(tbDokter.getSelectedRow(),3).toString());
        }
    }

    public JTable getTable(){
        return tbDokter;
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getsuplier_inventaris());
        BtnHapus.setEnabled(akses.getsuplier_inventaris());
        BtnEdit.setEnabled(akses.getsuplier_inventaris());
        BtnPrint.setEnabled(akses.getsuplier_inventaris());
    }
    
    public void setNoRm(String norwt, String norm, String noresep, String nmpasien) {
        TNoRw.setText(norwt);
        TNoRm.setText(norm);
        TCari.setText(norwt);
        noResep.setText(noresep);
        NmPasien.setText(nmpasien);
//        DTPCari2.setDate(tgl2);    
//        isRawat(); 
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,128));
            FormInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }  
    
    
    public static double[] getKoordinat(String alamat) {
        try {
            String apiKey = "f3b35109e19846deb1ff1056bab819b7"; // Ganti dengan API key milikmu
            String urlString = "https://api.opencagedata.com/geocode/v1/json?q=" +
                    java.net.URLEncoder.encode(alamat, "UTF-8") +
                    "&key=" + apiKey +"&limit=1&no_annotations=1";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                System.err.println("Gagal mengakses API. Kode: " + responseCode);
                return null;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                json.append(line);
            }
            br.close();

            JSONObject obj = new JSONObject(json.toString());

            if (obj.getJSONArray("results").length() == 0) {
                System.err.println("Alamat tidak ditemukan.");
                return null;
            }

            JSONObject location = obj.getJSONArray("results").getJSONObject(0).getJSONObject("geometry");
            double lat = location.getDouble("lat");
            double lng = location.getDouble("lng");

            return new double[]{lat, lng};

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static double hitungJarak(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Radius bumi (km)
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c; // Hasil dalam kilometer
    }

    public void cekAlamat(String alamatUser) {
        double[] koordinatUser = getKoordinat(alamatUser);

        if (koordinatUser != null) {
            double jarak = hitungJarak(LAT_AMINO, LON_AMINO, koordinatUser[0], koordinatUser[1]);
            if (jarak <= 8) {
                JOptionPane.showMessageDialog(null, "✅ Alamat dalam jangkauan (" + String.format("%.2f", jarak) + " km)");
            } else {
                JOptionPane.showMessageDialog(null, "⚠️ Alamat di luar jangkauan (" + String.format("%.2f", jarak) + " km)");
            }
        } else {
            cekKel();
        }
    }
    
    private void cekKel() {
        if(Sequel.cariInteger("count(radius_antar.kelurahan) from radius_antar where radius_antar.kelurahan LIKE ?","%"+Kel.getText()+"%")==0){
            JOptionPane.showMessageDialog(null,"⚠️ Alamat di luar jangkauan");
        }else{
            JOptionPane.showMessageDialog(null,"✅ Alamat dalam jangkauan");
        }
    }
 
}
