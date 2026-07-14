/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgAdmin.java
 *
 * Created on 21 Jun 10, 20:53:44
 */

package keuangan;

import fungsi.WarnaTable;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author perpustakaan
 */
public class DlgRekapPerShift extends javax.swing.JDialog {
    private final DefaultTableModel tabModeRalan,tabModeRanap,tabModePemasukan,tabModePengeluaran,tabModeSemua;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement psjamshift,pspasienralan,psbilling,pspasienranap,pspemasukan,pspengeluaran,pssemua;
    private ResultSet rs,rspasien,rsbilling,rssemua;
    private String tanggal2="",
            sqlpsjamshift="select * from closing_kasir where shift like ? ",
            sqlpsbilling="select billing.nm_perawatan,billing.totalbiaya,billing.status from billing where billing.no_rawat=? ",
            sqlpspasienranap="select reg_periksa.no_rawat,nota_inap.no_nota,pasien.nm_pasien,nota_inap.tanggal,nota_inap.jam,penjab.png_jawab "+
                        "from reg_periksa inner join pasien inner join penjab inner join nota_inap "+
                        "on reg_periksa.no_rkm_medis=pasien.no_rkm_medis and reg_periksa.kd_pj=penjab.kd_pj and "+
                        "reg_periksa.no_rawat=nota_inap.no_rawat where reg_periksa.status_lanjut='Ranap' and "+
                        "reg_periksa.no_rawat not in (select piutang_pasien.no_rawat from piutang_pasien where piutang_pasien.no_rawat=reg_periksa.no_rawat) and "+
                        "concat(nota_inap.tanggal,' ',nota_inap.jam) between ? and ? order by nota_inap.no_nota",
            sqlpspasienralan="select reg_periksa.no_rawat,nota_jalan.no_nota,pasien.nm_pasien,nota_jalan.tanggal,nota_jalan.jam,dokter.nm_dokter,penjab.png_jawab "+
                        "from reg_periksa inner join pasien inner join penjab inner join dokter inner join nota_jalan "+
                        "on reg_periksa.no_rkm_medis=pasien.no_rkm_medis and reg_periksa.kd_pj=penjab.kd_pj and "+
                        "reg_periksa.kd_dokter=dokter.kd_dokter and reg_periksa.no_rawat=nota_jalan.no_rawat where reg_periksa.status_lanjut='Ralan' and "+
//                        "reg_periksa.no_rawat not in (select piutang_pasien.no_rawat from piutang_pasien where piutang_pasien.no_rawat=reg_periksa.no_rawat) and "+
                        "concat(nota_jalan.tanggal,' ',nota_jalan.jam) between ? and ? order by nota_jalan.no_nota",
//            sqlpspemasukan="select pemasukan_lain.tanggal, pemasukan_lain.keterangan, pemasukan_lain.besar, kategori_pemasukan_lain.nama_kategori, pemasukan_lain.harga "+
//                        "from pemasukan_lain inner join kategori_pemasukan_lain on pemasukan_lain.kode_kategori=kategori_pemasukan_lain.kode_kategori "+
//                        "where pemasukan_lain.tanggal between ? and ? order by pemasukan_lain.tanggal",
            sqlpspemasukan="select pemasukan_lain.tanggal_verif, pemasukan_lain.keterangan, pemasukan_lain.besar, kategori_pemasukan_lain.nama_kategori, pemasukan_lain.harga "+
                        "from pemasukan_lain inner join kategori_pemasukan_lain on pemasukan_lain.kode_kategori=kategori_pemasukan_lain.kode_kategori "+
                        "where pemasukan_lain.tanggal_verif between ? and ? order by pemasukan_lain.tanggal_verif",
            sqlpspengeluaran="select pengeluaran_harian.tanggal, pengeluaran_harian.keterangan, pengeluaran_harian.biaya,  "+
                        "kategori_pengeluaran_harian.nama_kategori from pengeluaran_harian inner join kategori_pengeluaran_harian "+
                        "on pengeluaran_harian.kode_kategori=kategori_pengeluaran_harian.kode_kategori "+
                        "where pengeluaran_harian.tanggal between ? and ? order by pengeluaran_harian.tanggal",
            sqlsemua="SELECT " +
"  CASE WHEN TIME(tagihan_sadewa.tgl_bayar) BETWEEN '07:00:00' AND '14:00:00' THEN 'PAGI' WHEN TIME(tagihan_sadewa.tgl_bayar) BETWEEN '14:00:00' AND '21:00:00' THEN 'SIANG' WHEN TIME(tagihan_sadewa.tgl_bayar) BETWEEN '21:00:00' AND '23:59:59' THEN 'MALAM' ELSE 'MALAM' END AS shift, " +
"  tagihan_sadewa.no_nota, " +
"  CONCAT(tagihan_sadewa.no_rkm_medis,' ', tagihan_sadewa.nama_pasien) AS pasien, " +
"  DATE(tagihan_sadewa.tgl_bayar) AS tanggal, " +
"  TIME(tagihan_sadewa.tgl_bayar) AS jam, " +
"  CONCAT(tagihan_sadewa.petugas, ' - ', pegawai.nama) AS Petugas, " +
"  @b_reg := IFNULL(reg_periksa.biaya_reg, 0) AS Pendaftaran, " +
"  IFNULL(penjab.png_jawab, 'TRANSAKSI NON PAS') AS Penjamin, " +
"  @akm := IFNULL(Akomodasi.BiayaAkm, 0) AS Akomodasi, " +
"  @b_lab := IFNULL(Lab.BiayaLab, 0) AS Lab, " +
"  @b_rad := IFNULL(Rad.BiayaRad, 0) AS Rad, " +
"   @ret_obat := SUM(IFNULL(detreturjual.subtotal,0)) AS ReturObat, " +
"  @b_obat := IFNULL(Obat.biayaObat, 0) + IFNULL(ObatPlg.biayaObatPlg, 0) + IFNULL(bhpLab.biayabhpLab, 0) + IFNULL(bhpRad.biayabhpRad, 0)  AS Obat1, " +
"  @b_tind := IFNULL(TindakanRalan.biayaTindakan, 0) + IFNULL(TindakanRanap.TindakanRanap, 0) AS Tindakan, " +
"  IFNULL(Diskon.JmlDiskon, 0) AS JmlDiskon, " +
"  tagihan_sadewa.jumlah_bayar AS Diterima " +
"  FROM tagihan_sadewa " +
"  INNER JOIN pegawai " +
"    ON tagihan_sadewa.petugas = pegawai.nik " +
"  LEFT OUTER JOIN reg_periksa " +
"    ON tagihan_sadewa.no_nota = reg_periksa.no_rawat " +
"  LEFT OUTER JOIN penjab " +
"    ON reg_periksa.kd_pj = penjab.kd_pj " +
"  LEFT OUTER JOIN (SELECT " +
"      SUM(rawat_jl_drpr.biaya_rawat) AS biayaTindakan, " +
"      rawat_jl_drpr.no_rawat " +
"    FROM rawat_jl_drpr " +
"    GROUP BY rawat_jl_drpr.no_rawat) TindakanRalan " +
"    ON TindakanRalan.no_rawat = tagihan_sadewa.no_nota " +
"  LEFT OUTER JOIN (SELECT " +
"      SUM(detail_pemberian_obat.total) AS biayaObat, " +
"      detail_pemberian_obat.no_rawat " +
"    FROM detail_pemberian_obat " +
"    GROUP BY detail_pemberian_obat.no_rawat) Obat " +
"    ON Obat.no_rawat = tagihan_sadewa.no_nota " +
"  LEFT OUTER JOIN (SELECT " +
"      SUM(periksa_lab.biaya) AS BiayaLab, " +
"      periksa_lab.no_rawat " +
"    FROM periksa_lab " +
"    GROUP BY periksa_lab.no_rawat) Lab " +
"    ON Lab.no_rawat = tagihan_sadewa.no_nota " +
"  LEFT OUTER JOIN (SELECT " +
"      SUM(periksa_radiologi.biaya) AS BiayaRad, " +
"      periksa_radiologi.no_rawat " +
"    FROM periksa_radiologi " +
"    GROUP BY periksa_radiologi.no_rawat) Rad " +
"    ON Rad.no_rawat = tagihan_sadewa.no_nota " +
"  LEFT OUTER JOIN (SELECT " +
"      SUM(pengurangan_biaya.besar_pengurangan) AS JmlDiskon, " +
"      pengurangan_biaya.no_rawat AS disc_norawat " +
"    FROM pengurangan_biaya " +
"    GROUP BY pengurangan_biaya.no_rawat) Diskon " +
"    ON Diskon.disc_norawat = tagihan_sadewa.no_nota " +
"  LEFT OUTER JOIN (SELECT " +
"      beri_bhp_laborat.no_rawat, " +
"      SUM(beri_bhp_laborat.total) AS biayabhpLab " +
"    FROM beri_bhp_laborat " +
"    GROUP BY beri_bhp_laborat.no_rawat) bhpLab " +
"    ON bhpLab.no_rawat = tagihan_sadewa.no_nota " +
"  LEFT OUTER JOIN (SELECT " +
"      beri_bhp_radiologi.no_rawat, " +
"      SUM(beri_bhp_radiologi.total) AS biayabhpRad " +
"    FROM beri_bhp_radiologi " +
"    GROUP BY beri_bhp_radiologi.no_rawat) bhpRad " +
"    ON bhpRad.no_rawat = Rad.no_rawat " +
"  LEFT OUTER JOIN (SELECT " +
"      resep_obat_pulang.no_rawat, " +
"      SUM(detail_pemberian_obat_pulang.total) AS biayaObatPlg " +
"    FROM detail_pemberian_obat_pulang " +
"      INNER JOIN resep_obat_pulang " +
"        ON detail_pemberian_obat_pulang.no_rawat = resep_obat_pulang.no_rawat " +
"    GROUP BY detail_pemberian_obat_pulang.no_rawat) ObatPlg " +
"    ON ObatPlg.no_rawat = tagihan_sadewa.no_nota " +
"  LEFT OUTER JOIN (SELECT " +
"      rawat_inap_drpr.no_rawat, " +
"      SUM(rawat_inap_drpr.biaya_rawat) AS TindakanRanap " +
"    FROM rawat_inap_drpr " +
"    GROUP BY rawat_inap_drpr.no_rawat) TindakanRanap " +
"    ON TindakanRanap.no_rawat = tagihan_sadewa.no_nota " +
"  LEFT OUTER JOIN (SELECT " +
"      kamar_inap.no_rawat, " +
"      SUM(kamar_inap.ttl_biaya) AS BiayaAkm " +
"    FROM kamar_inap " +
"    GROUP BY kamar_inap.no_rawat) Akomodasi " +
"    ON Akomodasi.no_rawat = tagihan_sadewa.no_nota " +
" LEFT OUTER JOIN detreturjual " +
"    ON SUBSTRING(tagihan_sadewa.no_nota, 1, LENGTH(tagihan_sadewa.no_nota) - 0) = SUBSTRING(detreturjual.no_retur_jual, 1, LENGTH(detreturjual.no_retur_jual) - 2) " +
"WHERE tagihan_sadewa.tgl_bayar BETWEEN ? AND ? " +
//"(CASE " +
//"    WHEN TIME(tagihan_sadewa.tgl_bayar) BETWEEN '07:00:00' AND '14:00:00' THEN 'PAGI' " +
//"    WHEN TIME(tagihan_sadewa.tgl_bayar) BETWEEN '14:00:00' AND '21:00:00' THEN 'SORE' " +
//"    WHEN TIME(tagihan_sadewa.tgl_bayar) BETWEEN '21:00:00' AND '23:59:59' THEN 'MALAM' " +
//"    ELSE 'MALAM' " +
//" END) like ? "+
"GROUP BY tagihan_sadewa.no_nota " +
"ORDER BY shift, tagihan_sadewa.tgl_bayar, Penjamin ASC";
    private int i;
    private double all=0,Laborat=0,Radiologi=0,Obat=0,Ralan_Dokter=0,Ralan_Dokter_Paramedis=0,Ralan_Paramedis=0,Tambahan=0,Potongan=0,Registrasi=0,Service=0,
                    ttlLaborat=0,ttlRadiologi=0,ttlObat=0,ttlRalan_Dokter=0,ttlRalan_Paramedis=0,ttlTambahan=0,ttlPotongan=0,ttlRegistrasi=0,ttlOperasi=0,
                    ttlRanap_Dokter=0,ttlRanap_Paramedis=0,ttlKamar=0,ttlHarian=0,ttlRetur_Obat=0,ttlResep_Pulang=0,ttlService=0,
                    Retur_Obat=0,Resep_Pulang=0,Harian=0,Kamar=0,Operasi=0,Ranap_Dokter=0,Ranap_Dokter_Paramedis=0,Ranap_Paramedis=0,ttlTindakan=0,ttlPendaftaran=0,ttlAkomodasi=0,ttlDiskon=0,ttlDiterima=0,totalall=0,
                    Pendaftaran=0,Akomodasi=0,
                    ReturObat=0,Obat1=0,Tindakan=0,JmlDiskon=0;
    /** Creates new form DlgAdmin
     * @param parent
     * @param modal */
    public DlgRekapPerShift(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(10,10);
        setSize(457,249);
        tabModeRalan=new DefaultTableModel(null,new Object[]{
            "Tanggal","No.Nota","Nama Pasien","Jenis Bayar","Perujuk","Registrasi","Obat+Emb+Tsl",
            "Paket Tindakan","Operasi","Laborat","Radiologi","Tambahan","Potongan","Total","Dokter"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbRalan.setModel(tabModeRalan);
        tbRalan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRalan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbRalan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(130);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(170);
            }else if(i==3){
                column.setPreferredWidth(85);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else{
                column.setPreferredWidth(85);
            }
        }

        tbRalan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeRanap=new DefaultTableModel(null,new Object[]{
            "Tanggal","No.Nota","Nama Pasien","Jenis Bayar","Perujuk","Registrasi","Tindakan","Obt+Emb+Tsl",
            "Retur Obat","Resep Pulang","Laborat","Radiologi","Potongan","Tambahan","Kamar+Service","Operasi","Harian","Total"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRanap.setModel(tabModeRanap);        
        tbRanap.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRanap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 18; i++) {
            TableColumn column = tbRanap.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(130);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(170);
            }else if(i==3){
                column.setPreferredWidth(85);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else if(i==17){
                column.setPreferredWidth(100);
            }else{
                column.setPreferredWidth(75);
            }
        }
        tbRanap.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModePemasukan=new DefaultTableModel(null,new Object[]{
            "Tanggal","Kategori","Pemasukan","Keterangan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbPemasukan.setModel(tabModePemasukan);
        tbPemasukan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPemasukan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbPemasukan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(130);
            }else if(i==1){
                column.setPreferredWidth(230);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(190);
            }
        }

        tbPemasukan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModePengeluaran=new DefaultTableModel(null,new Object[]{
            "Tanggal","Kategori","Pengeluaran","Keterangan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbPengeluaran.setModel(tabModePengeluaran);
        tbPengeluaran.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPengeluaran.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbPengeluaran.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(130);
            }else if(i==1){
                column.setPreferredWidth(230);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(190);
            }
        }

        tbPengeluaran.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeSemua=new DefaultTableModel(null, new Object[]{
            "Shift","No.Nota","Nama Pasien","Tanggal","Jam","Petugas","Pendaftaran","Penjamin",
            "Akomodasi","Laborat","Radiologi","Retur Obat","Obat","Tindakan","Jumlah Diskon","Uang Diterima","Sadewa"}){
                @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        
        tbSemua.setModel(tabModeSemua);
        tbSemua.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbSemua.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 17; i++) {
            TableColumn column = tbSemua.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(100);
            }else if(i==1){
                column.setPreferredWidth(130);
            }else if(i==2){
                column.setPreferredWidth(220);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(80);
            }else if(i==5){
                column.setPreferredWidth(220);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(80);
            }else if(i==10){
                column.setPreferredWidth(80);
            }else if(i==11){
                column.setPreferredWidth(80);
            }else if(i==12){
                column.setPreferredWidth(80);
            }else if(i==13){
                column.setPreferredWidth(80);
            }else if(i==14){
                column.setPreferredWidth(80);
            }else if(i==15){
                column.setPreferredWidth(80);
            }else if(i==16){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }

        tbSemua.setDefaultRenderer(Object.class, new WarnaTable());
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        internalFrame1 = new widget.InternalFrame();
        panelGlass5 = new widget.panelisi();
        label12 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        jLabel9 = new widget.Label();
        CmbStatus = new widget.ComboBox();
        BtnCari1 = new widget.Button();
        label19 = new widget.Label();
        BtnPrint = new widget.Button();
        button1 = new widget.Button();
        BtnKeluar = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        TabRawat = new javax.swing.JTabbedPane();
        internalFrame2 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbRalan = new widget.Table();
        internalFrame3 = new widget.InternalFrame();
        Scroll2 = new widget.ScrollPane();
        tbRanap = new widget.Table();
        internalFrame4 = new widget.InternalFrame();
        Scroll3 = new widget.ScrollPane();
        tbPemasukan = new widget.Table();
        internalFrame5 = new widget.InternalFrame();
        Scroll4 = new widget.ScrollPane();
        tbPengeluaran = new widget.Table();
        internalFrame6 = new widget.InternalFrame();
        Scroll5 = new widget.ScrollPane();
        tbSemua = new widget.Table();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Uang Pershift ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label12.setText("Tgl.Rekap :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass5.add(label12);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass5.add(Tgl1);

        jLabel9.setText("Shift :");
        jLabel9.setName("jLabel9"); // NOI18N
        jLabel9.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(jLabel9);

        CmbStatus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Pagi", "Siang", "Sore", "Malam" }));
        CmbStatus.setName("CmbStatus"); // NOI18N
        CmbStatus.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass5.add(CmbStatus);

        BtnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari1.setMnemonic('2');
        BtnCari1.setToolTipText("Alt+2");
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
        panelGlass5.add(BtnCari1);

        label19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(30, 23));
        panelGlass5.add(label19);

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

        button1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        button1.setText("Penerimaan");
        button1.setName("button1"); // NOI18N
        panelGlass5.add(button1);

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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(55, 30));
        panelGlass5.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(52, 30));
        panelGlass5.add(LCount);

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

        tbRalan.setToolTipText("");
        tbRalan.setName("tbRalan"); // NOI18N
        Scroll.setViewportView(tbRalan);

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pendapatan Ralan", internalFrame2);

        internalFrame3.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        tbRanap.setAutoCreateRowSorter(true);
        tbRanap.setToolTipText("");
        tbRanap.setName("tbRanap"); // NOI18N
        Scroll2.setViewportView(tbRanap);

        internalFrame3.add(Scroll2, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pendapatan Ranap", internalFrame3);

        internalFrame4.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame4.setBorder(null);
        internalFrame4.setName("internalFrame4"); // NOI18N
        internalFrame4.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setOpaque(true);

        tbPemasukan.setAutoCreateRowSorter(true);
        tbPemasukan.setToolTipText("");
        tbPemasukan.setName("tbPemasukan"); // NOI18N
        tbPemasukan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPemasukanMouseClicked(evt);
            }
        });
        tbPemasukan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbPemasukanKeyPressed(evt);
            }
        });
        Scroll3.setViewportView(tbPemasukan);

        internalFrame4.add(Scroll3, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pemasukan Lain-Lain", internalFrame4);

        internalFrame5.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame5.setBorder(null);
        internalFrame5.setName("internalFrame5"); // NOI18N
        internalFrame5.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll4.setName("Scroll4"); // NOI18N
        Scroll4.setOpaque(true);

        tbPengeluaran.setAutoCreateRowSorter(true);
        tbPengeluaran.setToolTipText("");
        tbPengeluaran.setName("tbPengeluaran"); // NOI18N
        tbPengeluaran.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPengeluaranMouseClicked(evt);
            }
        });
        tbPengeluaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbPengeluaranKeyPressed(evt);
            }
        });
        Scroll4.setViewportView(tbPengeluaran);

        internalFrame5.add(Scroll4, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pengeluaran Harian", internalFrame5);

        internalFrame6.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame6.setBorder(null);
        internalFrame6.setName("internalFrame6"); // NOI18N
        internalFrame6.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll5.setName("Scroll5"); // NOI18N
        Scroll5.setOpaque(true);

        tbSemua.setAutoCreateRowSorter(true);
        tbSemua.setToolTipText("");
        tbSemua.setName("tbSemua"); // NOI18N
        tbSemua.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbSemuaMouseClicked(evt);
            }
        });
        tbSemua.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbSemuaKeyPressed(evt);
            }
        });
        Scroll5.setViewportView(tbSemua);

        internalFrame6.add(Scroll5, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pendapatan Keseluruhan", internalFrame6);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();        
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
       if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,Tgl1);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(TabRawat.getSelectedIndex()==0){
           tampilralan();
        }else if(TabRawat.getSelectedIndex()==1){
           tampilranap();
        }else if(TabRawat.getSelectedIndex()==2){
           tampilpemasukan();
        }else if(TabRawat.getSelectedIndex()==3){
           tampilpengeluaran();
        }
    }//GEN-LAST:event_formWindowOpened

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==0){
           tampilralan();
        }else if(TabRawat.getSelectedIndex()==1){
           tampilranap();
        }else if(TabRawat.getSelectedIndex()==2){
           tampilpemasukan();
        }else if(TabRawat.getSelectedIndex()==3){
           tampilpengeluaran();
        }else if(TabRawat.getSelectedIndex()==4){
           tampilsemua();
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        //if(evt.getKeyCode()==KeyEvent.VK_SPACE){
        //    BtnPrintActionPerformed(null);
        //}else{
        //    Valid.pindah(evt,BtnAll,BtnKeluar);
       // }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(TabRawat.getSelectedIndex()==0){
            if(tabModeRalan.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else if(tabModeRalan.getRowCount()!=0){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                for(int r=0;r<tabModeRalan.getRowCount();r++){  
                        Sequel.menyimpan("temporary","'"+r+"','"+
                                        tabModeRalan.getValueAt(r,0).toString().replaceAll("'","`") +"','"+
                                        tabModeRalan.getValueAt(r,1).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,2).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,3).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,4).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,5).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,6).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,7).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,8).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,9).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,10).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,11).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,12).toString().replaceAll("'","`")+"','"+
                                        tabModeRalan.getValueAt(r,13).toString().replaceAll("'","`")+"','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","data");
                }
                
                Map<String, Object> param = new HashMap<>();                 
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptRekapPendapatanRalan.jasper","report","::[ Rekap Pendapatan Ralan ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
                this.setCursor(Cursor.getDefaultCursor());
            }
        }else if(TabRawat.getSelectedIndex()==1){
           if(tabModeRanap.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else if(tabModeRanap.getRowCount()!=0){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                for(int r=0;r<tabModeRanap.getRowCount();r++){  
                        Sequel.menyimpan("temporary","'"+r+"','"+
                                        tabModeRanap.getValueAt(r,0).toString().replaceAll("'","`") +"','"+
                                        tabModeRanap.getValueAt(r,1).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,2).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,3).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,4).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,5).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,6).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,7).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,8).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,9).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,10).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,11).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,12).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,13).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,14).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,15).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,16).toString().replaceAll("'","`")+"','"+
                                        tabModeRanap.getValueAt(r,17).toString().replaceAll("'","`")+"','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","data");
                }
                
                Map<String, Object> param = new HashMap<>();                 
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptRekapPendapatanRanap.jasper","report","::[ Rekap Pendapatan Ranap ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
                this.setCursor(Cursor.getDefaultCursor());
            }
        }else if(TabRawat.getSelectedIndex()==2){
           if(tabModePemasukan.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else if(tabModePemasukan.getRowCount()!=0){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                for(int r=0;r<tabModePemasukan.getRowCount();r++){  
                        Sequel.menyimpan("temporary","'"+r+"','"+
                                        tabModePemasukan.getValueAt(r,0).toString().replaceAll("'","`") +"','"+
                                        tabModePemasukan.getValueAt(r,1).toString().replaceAll("'","`")+"','"+
                                        tabModePemasukan.getValueAt(r,2).toString().replaceAll("'","`")+"','"+
                                        tabModePemasukan.getValueAt(r,3).toString().replaceAll("'","`")+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","data");
                }
                
                Map<String, Object> param = new HashMap<>();                 
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptRekapPemasukanLain.jasper","report","::[ Rekap Pemasukan Lain ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
                this.setCursor(Cursor.getDefaultCursor());
            }
        }else if(TabRawat.getSelectedIndex()==3){
           if(tabModePengeluaran.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else if(tabModePengeluaran.getRowCount()!=0){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                for(int r=0;r<tabModePengeluaran.getRowCount();r++){  
                        Sequel.menyimpan("temporary","'"+r+"','"+
                                        tabModePengeluaran.getValueAt(r,0).toString().replaceAll("'","`") +"','"+
                                        tabModePengeluaran.getValueAt(r,1).toString().replaceAll("'","`")+"','"+
                                        tabModePengeluaran.getValueAt(r,2).toString().replaceAll("'","`")+"','"+
                                        tabModePengeluaran.getValueAt(r,3).toString().replaceAll("'","`")+"','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","data");
                }
                
                Map<String, Object> param = new HashMap<>();                 
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptRekapPengeluaranHarian.jasper","report","::[ Rekap Pengeluaran Harian ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
                this.setCursor(Cursor.getDefaultCursor());
            }
        }else if(TabRawat.getSelectedIndex()==4){
           if(tabModeSemua.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else if(tabModeSemua.getRowCount()!=0){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                
                Sequel.queryu("delete from temporary where temp37='"+akses.getalamatip()+"'");
                for(int r=0;r<tabModeSemua.getRowCount();r++){  
                        Sequel.menyimpan("temporary","'"+r+"','"+
                                        tabModeSemua.getValueAt(r,0).toString().replaceAll("'","`") +"','"+
                                        tabModeSemua.getValueAt(r,1).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,2).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,3).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,4).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,5).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,6).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,7).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,8).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,9).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,10).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,11).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,12).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,13).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,14).toString().replaceAll("'","`")+"','"+
                                        tabModeSemua.getValueAt(r,15).toString().replaceAll("'","`")+"','','','','','','','','','','','','','','','','','','','','','"+akses.getalamatip()+"'","data");
                }
                
                Map<String, Object> param = new HashMap<>();                 
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                Valid.MyReportqry("rptRekapPendapatan.jasper","report","::[ Rekap Pendapatan ]::","select * from temporary where temporary.temp37='"+akses.getalamatip()+"' order by temporary.no",param);
                this.setCursor(Cursor.getDefaultCursor());
            }
        }            
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        TabRawatMouseClicked(null);
    }//GEN-LAST:event_BtnCari1ActionPerformed

    private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        /*if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            tampil();
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            Valid.pindah(evt, TKd, BtnPrint);
        }*/
    }//GEN-LAST:event_BtnCari1KeyPressed

    private void tbPemasukanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPemasukanMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbPemasukanMouseClicked

    private void tbPemasukanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPemasukanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbPemasukanKeyPressed

    private void tbPengeluaranMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPengeluaranMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbPengeluaranMouseClicked

    private void tbPengeluaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPengeluaranKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbPengeluaranKeyPressed

    private void tbSemuaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbSemuaMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbSemuaMouseClicked

    private void tbSemuaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbSemuaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbSemuaKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRekapPerShift dialog = new DlgRekapPerShift(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari1;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.ComboBox CmbStatus;
    private widget.Label LCount;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.ScrollPane Scroll5;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal Tgl1;
    private widget.Button button1;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame4;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame6;
    private widget.Label jLabel7;
    private widget.Label jLabel9;
    private widget.Label label12;
    private widget.Label label19;
    private widget.panelisi panelGlass5;
    private widget.Table tbPemasukan;
    private widget.Table tbPengeluaran;
    private widget.Table tbRalan;
    private widget.Table tbRanap;
    private widget.Table tbSemua;
    // End of variables declaration//GEN-END:variables

    private void tampilralan() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModeRalan);
        try{      
            psjamshift=koneksi.prepareStatement(sqlpsjamshift);
            try {
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModeRalan.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"","","","","","","","","","","",""
                    });
                    pspasienralan= koneksi.prepareStatement(sqlpspasienralan);
                    try {
                        pspasienralan.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pspasienralan.setString(2,tanggal2);
                        }else{
                            pspasienralan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        rspasien=pspasienralan.executeQuery();
                        all=0;ttlLaborat=0;ttlRadiologi=0;ttlObat=0;ttlRalan_Dokter=0;ttlOperasi=0;
                        ttlRalan_Paramedis=0;ttlTambahan=0;ttlPotongan=0;ttlRegistrasi=0;                
                        i=1;
                        while(rspasien.next()){
                            Operasi=0;Laborat=0;Radiologi=0;Obat=0;Ralan_Dokter=0;Ralan_Dokter_Paramedis=0;Ralan_Paramedis=0;Tambahan=0;Potongan=0;Registrasi=0;
                            psbilling=koneksi.prepareStatement(sqlpsbilling);
                            try {
                                psbilling.setString(1,rspasien.getString("no_rawat"));
                                rsbilling=psbilling.executeQuery(); 
                                while(rsbilling.next()){
                                    switch (rsbilling.getString("status")) {
                                        case "Laborat":
                                            ttlLaborat=ttlLaborat+rsbilling.getDouble("totalbiaya");
                                            Laborat=Laborat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Radiologi":
                                            ttlRadiologi=ttlRadiologi+rsbilling.getDouble("totalbiaya");
                                            Radiologi=Radiologi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Operasi":
                                            ttlOperasi=ttlOperasi+rsbilling.getDouble("totalbiaya");
                                            Operasi=Operasi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Obat":
                                            ttlObat=ttlObat+rsbilling.getDouble("totalbiaya");
                                            Obat=Obat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ralan Dokter":
                                            ttlRalan_Dokter=ttlRalan_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ralan_Dokter=Ralan_Dokter+rsbilling.getDouble("totalbiaya");
                                            break;     
                                        case "Ralan Dokter Paramedis":
                                            ttlRalan_Dokter=ttlRalan_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ralan_Dokter_Paramedis=Ralan_Dokter_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;    
                                        case "Ralan Paramedis":
                                            ttlRalan_Paramedis=ttlRalan_Paramedis+rsbilling.getDouble("totalbiaya");
                                            Ralan_Paramedis=Ralan_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Tambahan":
                                            ttlTambahan=ttlTambahan+rsbilling.getDouble("totalbiaya");
                                            Tambahan=Tambahan+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Potongan":
                                            ttlPotongan=ttlPotongan+rsbilling.getDouble("totalbiaya");
                                            Potongan=Potongan+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Registrasi":
                                            ttlRegistrasi=ttlRegistrasi+rsbilling.getDouble("totalbiaya");
                                            Registrasi=Registrasi+rsbilling.getDouble("totalbiaya");
                                            break;
                                    }                        
                                }
                                all=all+Operasi+Laborat+Radiologi+Obat+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis+Tambahan+Potongan+Registrasi;
                                tabModeRalan.addRow(new Object[]{
                                    i+". "+rspasien.getString("tanggal")+" "+rspasien.getString("jam"),rspasien.getString("no_nota"),
                                    rspasien.getString("nm_pasien"),rspasien.getString("png_jawab"),Sequel.cariIsi("select perujuk from rujuk_masuk where no_rawat=?",rspasien.getString("no_rawat")),
                                    Valid.SetAngka(Registrasi),Valid.SetAngka(Obat),Valid.SetAngka(Ralan_Dokter+Ralan_Paramedis+Ralan_Dokter_Paramedis),
                                    Valid.SetAngka(Operasi),Valid.SetAngka(Laborat),Valid.SetAngka(Radiologi),Valid.SetAngka(Tambahan),Valid.SetAngka(Potongan),
                                    Valid.SetAngka(Operasi+Laborat+Radiologi+Obat+Ralan_Dokter+Ralan_Paramedis+Ralan_Dokter_Paramedis+Tambahan+Potongan+Registrasi),
                                    rspasien.getString("nm_dokter")                        
                                });
                                i++;
                            } catch (Exception e) {
                                System.out.println("Notifikasi : "+e);
                            } finally{
                                if(rsbilling!=null){
                                    rsbilling.close();
                                }
                                if(psbilling!=null){
                                    psbilling.close();
                                }
                            } 
                        }
                        tabModeRalan.addRow(new Object[] {
                            "   >> Total",":","","","",
                            Valid.SetAngka(ttlRegistrasi),
                            Valid.SetAngka(ttlObat),
                            Valid.SetAngka(ttlRalan_Dokter+ttlRalan_Paramedis),
                            Valid.SetAngka(ttlOperasi),
                            Valid.SetAngka(ttlLaborat),
                            Valid.SetAngka(ttlRadiologi),
                            Valid.SetAngka(ttlTambahan),
                            Valid.SetAngka(ttlPotongan),
                            Valid.SetAngka(ttlOperasi+ttlLaborat+ttlRadiologi+ttlObat+ttlRalan_Dokter+ttlRalan_Paramedis+
                                    ttlTambahan+ttlPotongan+ttlRegistrasi),""
                        });
                        LCount.setText(String.valueOf(tbRalan.getRowCount() - 6));
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rspasien!=null){
                            rspasien.close();
                        }
                        if(pspasienralan!=null){
                            pspasienralan.close();
                        }
                    } 
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            }  
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());
    }
    
    private void tampilranap() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModeRanap);
        try{
            psjamshift=koneksi.prepareStatement(sqlpsjamshift);
            try{
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModeRanap.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"","","","","","","","","","","","","","","",""
                    });
                    pspasienranap=koneksi.prepareStatement(sqlpspasienranap);
                    try{
                        pspasienranap.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pspasienranap.setString(2,tanggal2);
                        }else{
                            pspasienranap.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        
                        rspasien=pspasienranap.executeQuery();
                        all=0;ttlLaborat=0;ttlRadiologi=0;ttlOperasi=0;ttlObat=0;
                        ttlRanap_Dokter=0;ttlRanap_Paramedis=0;ttlRalan_Dokter=0;
                        ttlRalan_Paramedis=0;ttlTambahan=0;ttlPotongan=0;ttlKamar=0;ttlService=0;
                        ttlRegistrasi=0;ttlHarian=0;ttlRetur_Obat=0;ttlResep_Pulang=0;
                        i=1;
                        while(rspasien.next()){
                            Ralan_Dokter=0;Laborat=0;Radiologi=0;Obat=0;Ralan_Paramedis=0;Tambahan=0;
                            Potongan=0;Registrasi=0;Retur_Obat=0;Resep_Pulang=0;Harian=0;Kamar=0;Service=0;
                            Ralan_Dokter_Paramedis=0;Operasi=0;Ranap_Dokter=0;Ranap_Dokter_Paramedis=0;
                            Ranap_Paramedis=0;
                            psbilling=koneksi.prepareStatement(sqlpsbilling);
                            try{
                                psbilling.setString(1,rspasien.getString("no_rawat"));
                                rsbilling=psbilling.executeQuery(); 
                                while(rsbilling.next()){
                                    switch (rsbilling.getString("status")) {
                                        case "Laborat":                    
                                            ttlLaborat=ttlLaborat+rsbilling.getDouble("totalbiaya");
                                            Laborat=Laborat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Radiologi":                    
                                            ttlRadiologi=ttlRadiologi+rsbilling.getDouble("totalbiaya");
                                            Radiologi=Radiologi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Operasi":                    
                                            ttlOperasi=ttlOperasi+rsbilling.getDouble("totalbiaya");
                                            Operasi=Operasi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Obat":                    
                                            ttlObat=ttlObat+rsbilling.getDouble("totalbiaya");
                                            Obat=Obat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ranap Dokter":
                                            ttlRanap_Dokter=ttlRanap_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ranap_Dokter=Ranap_Dokter+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ranap Dokter Paramedis":                    
                                            ttlRanap_Dokter=ttlRanap_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ranap_Dokter_Paramedis=Ranap_Dokter_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ranap Paramedis":                    
                                            ttlRanap_Paramedis=ttlRanap_Paramedis+rsbilling.getDouble("totalbiaya");
                                            Ranap_Paramedis=Ranap_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ralan Dokter":                    
                                            ttlRalan_Dokter=ttlRalan_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ralan_Dokter=Ralan_Dokter+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ralan Dokter Paramedis":                    
                                            ttlRalan_Dokter=ttlRalan_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ralan_Dokter_Paramedis=Ralan_Dokter_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ralan Paramedis":
                                            ttlRalan_Paramedis=ttlRalan_Paramedis+rsbilling.getDouble("totalbiaya");
                                            Ralan_Paramedis=Ralan_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Tambahan":                    
                                            ttlTambahan=ttlTambahan+rsbilling.getDouble("totalbiaya");
                                            Tambahan=Tambahan+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Potongan":                    
                                            ttlPotongan=ttlPotongan+rsbilling.getDouble("totalbiaya");
                                            Potongan=Potongan+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Kamar":                    
                                            ttlKamar=ttlKamar+rsbilling.getDouble("totalbiaya");
                                            Kamar=Kamar+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Registrasi":                    
                                            ttlRegistrasi=ttlRegistrasi+rsbilling.getDouble("totalbiaya");
                                            Registrasi=Registrasi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Harian":                    
                                            ttlHarian=ttlHarian+rsbilling.getDouble("totalbiaya");
                                            Harian=Harian+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Retur Obat":                    
                                            ttlRetur_Obat=ttlRetur_Obat+rsbilling.getDouble("totalbiaya");
                                            Retur_Obat=Retur_Obat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Resep Pulang":                    
                                            ttlResep_Pulang=ttlResep_Pulang+rsbilling.getDouble("totalbiaya");
                                            Resep_Pulang=Resep_Pulang+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Service":                    
                                            ttlService=ttlService+rsbilling.getDouble("totalbiaya");
                                            Service=Service+rsbilling.getDouble("totalbiaya");
                                            break;
                                    }                        
                                }
                                tabModeRanap.addRow(new Object[]{
                                    i+". "+rspasien.getString("tanggal")+" "+rspasien.getString("jam"),rspasien.getString("no_nota"),
                                    rspasien.getString("nm_pasien"),rspasien.getString("png_jawab"),
                                    Sequel.cariIsi("select perujuk from rujuk_masuk where no_rawat=?",rspasien.getString("no_rawat")),Valid.SetAngka(Registrasi),
                                    Valid.SetAngka(Ranap_Dokter+Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis),
                                    Valid.SetAngka(Obat),Valid.SetAngka(Retur_Obat),Valid.SetAngka(Resep_Pulang),Valid.SetAngka(Laborat),Valid.SetAngka(Radiologi),Valid.SetAngka(Potongan),
                                    Valid.SetAngka(Tambahan),Valid.SetAngka(Kamar+Service),Valid.SetAngka(Operasi),Valid.SetAngka(Harian),Valid.SetAngka(Laborat+Radiologi+Operasi+Obat+Ranap_Dokter+
                                            Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis+Tambahan+Potongan+Kamar+Registrasi+Harian+Retur_Obat+Resep_Pulang+Service)
                                });
                                all=all+Laborat+Radiologi+Operasi+Obat+Ranap_Dokter+Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis+Tambahan+Potongan+Kamar+Registrasi+Harian+Retur_Obat+Resep_Pulang+Service;
                                i++;
                            } catch (Exception e) {
                                System.out.println("Notifikasi : "+e);
                            } finally{
                                if(rsbilling!=null){
                                    rsbilling.close();
                                }
                                if(psbilling!=null){
                                    psbilling.close();
                                }
                            } 
                        }
                        tabModeRanap.addRow(new Object[]{
                            "   >> Total ",":","","","",Valid.SetAngka(ttlRegistrasi),Valid.SetAngka(ttlRanap_Dokter+ttlRanap_Paramedis+ttlRalan_Dokter+ttlRalan_Paramedis),
                            Valid.SetAngka(ttlObat),Valid.SetAngka(ttlRetur_Obat),Valid.SetAngka(ttlResep_Pulang),Valid.SetAngka(ttlLaborat),Valid.SetAngka(ttlRadiologi),Valid.SetAngka(ttlPotongan),
                            Valid.SetAngka(ttlTambahan),Valid.SetAngka(ttlKamar+ttlService),Valid.SetAngka(ttlOperasi),Valid.SetAngka(ttlHarian),Valid.SetAngka(all)
                        });
                        LCount.setText(String.valueOf(tbRanap.getRowCount() - 6));
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rspasien!=null){
                            rspasien.close();
                        }
                        if(pspasienranap!=null){
                            pspasienranap.close();
                        }
                    }  
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            } 
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());        
    }
    
    private void tampilpemasukan() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModePemasukan);
        try{
            psjamshift=koneksi.prepareStatement(sqlpsjamshift);
            try{
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModePemasukan.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"",""
                    });
                    pspemasukan=koneksi.prepareStatement(sqlpspemasukan);
                    try{
                        pspemasukan.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pspemasukan.setString(2,tanggal2);
                        }else{
                            pspemasukan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        
                        rsbilling=pspemasukan.executeQuery();
                        i=1;
                        all=0;
                        while(rsbilling.next()){
                            all=all+rsbilling.getDouble("harga");
                            tabModePemasukan.addRow(new Object[]{
                                i+". "+rsbilling.getString("tanggal_verif"),rsbilling.getString("nama_kategori"),
                                Valid.SetAngka(rsbilling.getDouble("harga")),rsbilling.getString("keterangan")
//                                i+". "+rsbilling.getString("tanggal_verif"),rsbilling.getString("nama_kategori"),
//                                Valid.SetAngka(rsbilling.getDouble("harga")),rsbilling.getString("keterangan")
                            });
                            i++;
                        }
                        tabModePemasukan.addRow(new Object[]{
                            "   >> Total ",":",Valid.SetAngka(all),""
                        }); 
                        LCount.setText(String.valueOf(tbPemasukan.getRowCount() - 6));
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rsbilling!=null){
                            rsbilling.close();
                        }
                        if(pspemasukan!=null){
                            pspemasukan.close();
                        }
                    }  
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            } 
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());        
    }   
    
    private void tampilpengeluaran() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModePengeluaran);
        try{
            psjamshift=koneksi.prepareStatement(sqlpsjamshift);
            try{
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModePengeluaran.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"",""
                    });
                    pspengeluaran=koneksi.prepareStatement(sqlpspengeluaran);
                    try{
                        pspengeluaran.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pspengeluaran.setString(2,tanggal2);
                        }else{
                            pspengeluaran.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        
                        rsbilling=pspengeluaran.executeQuery();
                        i=1;
                        all=0;
                        while(rsbilling.next()){
                            all=all+rsbilling.getDouble("biaya");
                            tabModePengeluaran.addRow(new Object[]{
                                i+". "+rsbilling.getString("tanggal"),rsbilling.getString("nama_kategori"),
                                Valid.SetAngka(rsbilling.getDouble("biaya")),rsbilling.getString("keterangan")
                            });
                            i++;
                        }
                        tabModePengeluaran.addRow(new Object[]{
                            "   >> Total ",":",Valid.SetAngka(all),""
                        });
                        LCount.setText(String.valueOf(tbPengeluaran.getRowCount() - 6));
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rsbilling!=null){
                            rsbilling.close();
                        }
                        if(pspengeluaran!=null){
                            pspengeluaran.close();
                        }
                    } 
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            } 
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());        
    }
    
    private void tampilsemua(){
//        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
//        Valid.tabelKosong(tabModeSemua);
//        try{
//           psjamshift=koneksi.prepareStatement(sqlpsjamshift);
//           try{
//               psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
//               rs=psjamshift.executeQuery();
//               while(rs.next()){
//                   tabModeSemua.addRow(new Object[]{
//                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"","","","","","","","","","","",""
//                    });
//                    pssemua= koneksi.prepareStatement(sqlsemua);
//                    
//                    try{
//                        pssemua.setString(1, Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
////                        pssemua.setString(2, Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 23:59:59");
//                        if(rs.getString("shift").equals("Malam")){
//                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
//                            pssemua.setString(2,tanggal2);
//                        }else{
//                            pssemua.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
//                        }
//                        pssemua.setString(3, CmbStatus.getSelectedItem().toString());
//
//                        rssemua=pssemua.executeQuery();
//                        tabModeSemua.setRowCount(0);
//
//                        ttlLaborat=0;ttlRadiologi=0;ttlObat=0;ttlTindakan=0;
//                        ttlPotongan=0;ttlRegistrasi=0;ttlRetur_Obat=0;
//                        ttlPendaftaran=0;ttlAkomodasi=0;ttlDiskon=0;ttlDiterima=0;
//
//                        while(rssemua.next()){
//
//                            ttlPendaftaran=ttlPendaftaran+rssemua.getDouble("Pendaftaran");
//                            ttlAkomodasi=ttlAkomodasi+rssemua.getDouble("Akomodasi");
//                            ttlLaborat=ttlLaborat+rssemua.getDouble("Lab");
//                            ttlRadiologi=ttlRadiologi+rssemua.getDouble("Rad");
//                            ttlRetur_Obat=ttlRetur_Obat+rssemua.getDouble("ReturObat");
//                            ttlObat=ttlObat+rssemua.getDouble("Obat1");
//                            ttlTindakan=ttlTindakan+rssemua.getDouble("Tindakan");
//                            ttlDiskon=ttlDiskon+rssemua.getDouble("JmlDiskon");
//                            ttlDiterima=ttlDiterima+rssemua.getDouble("Diterima");
//
//                            tabModeSemua.addRow(new Object[]{
//                            rssemua.getString("shift"),rssemua.getString("no_nota"),rssemua.getString("pasien"),rssemua.getString("tanggal"),rssemua.getString("jam"),rssemua.getString("petugas"),
//                            Valid.SetAngka(rssemua.getDouble("Pendaftaran")),rssemua.getString("Penjamin"),Valid.SetAngka(rssemua.getDouble("Akomodasi")),Valid.SetAngka(rssemua.getDouble("Lab")),
//                            Valid.SetAngka(rssemua.getDouble("Rad")),Valid.SetAngka(rssemua.getDouble("ReturObat")),Valid.SetAngka(rssemua.getDouble("Obat1")),Valid.SetAngka(rssemua.getDouble("Tindakan")),
//                            Valid.SetAngka(rssemua.getDouble("JmlDiskon")),Valid.SetAngka(rssemua.getDouble("Diterima"))
//                        });}
//                        tabModeSemua.addRow(new Object[] {
//                                        "   >> Total",":","","","","",
//                                        Valid.SetAngka(ttlPendaftaran),
//                                        "",
//                                        Valid.SetAngka(ttlAkomodasi),
//                                        Valid.SetAngka(ttlLaborat),
//                                        Valid.SetAngka(ttlRadiologi),
//                                        Valid.SetAngka(ttlRetur_Obat),
//                                        Valid.SetAngka(ttlObat),
//                                        Valid.SetAngka(ttlTindakan),
//                                        Valid.SetAngka(ttlDiskon),
//                                        Valid.SetAngka(ttlDiterima)
//                                    });
//                    }catch(Exception e){
//                        System.out.println("Error : "+e.getMessage());
//                    }
//                    
//               }
//           } catch (Exception e) {
//                System.out.println("Notifikasi : "+e);
//            } finally{
//                if(rs!=null){
//                    rs.close();
//                }
//                if(psjamshift!=null){
//                    psjamshift.close();
//                }
//            }
//        }catch(Exception e){
//            System.out.println("Notifikasi : "+e);
//        }

//BENAR
//        try{
//            pssemua=koneksi.prepareStatement(sqlsemua);
//            pssemua.setString(1, Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
//            pssemua.setString(2, Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 23:59:59");
////            pssemua.setString(3, CmbStatus.getSelectedItem().toString().replaceAll("Semua",""));
//            
//            rssemua=pssemua.executeQuery();
//            tabModeSemua.setRowCount(0);
//            
//            all=0;
//            ttlLaborat=0;ttlRadiologi=0;ttlObat=0;ttlTindakan=0;
//            ttlPotongan=0;ttlRegistrasi=0;ttlRetur_Obat=0;
//            ttlPendaftaran=0;ttlAkomodasi=0;ttlDiskon=0;ttlDiterima=0;
//            totalall=0;
//            
//            Pendaftaran=0;Akomodasi=0;Laborat=0;Radiologi=0;
//            ReturObat=0;Obat1=0;Tindakan=0;JmlDiskon=0;
//            
//            while(rssemua.next()){
//
//                ttlPendaftaran=ttlPendaftaran+rssemua.getDouble("Pendaftaran");
//                Pendaftaran=Pendaftaran+rssemua.getDouble("Pendaftaran");
//
//                ttlAkomodasi=ttlAkomodasi+rssemua.getDouble("Akomodasi");
//                Akomodasi=Akomodasi+rssemua.getDouble("Akomodasi");
//                
//                ttlLaborat=ttlLaborat+rssemua.getDouble("Lab");
//                Laborat=Laborat+rssemua.getDouble("Lab");
//                
//                ttlRadiologi=ttlRadiologi+rssemua.getDouble("Rad");
//                Radiologi=Radiologi+rssemua.getDouble("Rad");
//                
//                ttlRetur_Obat=ttlRetur_Obat+rssemua.getDouble("ReturObat");
//                ReturObat=ReturObat+rssemua.getDouble("ReturObat");
//                
//                ttlObat=ttlObat+rssemua.getDouble("Obat1");
//                Obat1=Obat1+rssemua.getDouble("Obat1");
//                
//                ttlTindakan=ttlTindakan+rssemua.getDouble("Tindakan");
//                Tindakan=Tindakan+rssemua.getDouble("Tindakan");
//                
//                ttlDiskon=ttlDiskon+rssemua.getDouble("JmlDiskon");
//                JmlDiskon=JmlDiskon+rssemua.getDouble("JmlDiskon");
//                
//                all=(rssemua.getDouble("Pendaftaran") +
//                rssemua.getDouble("Akomodasi") +
//                rssemua.getDouble("Lab") +
//                rssemua.getDouble("Rad") +
//                rssemua.getDouble("Obat1") +
//                rssemua.getDouble("Tindakan")) -
//                ((rssemua.getDouble("ReturObat") + rssemua.getDouble("JmlDiskon")));
//                totalall=totalall+all;
//                
////                ttlDiterima=ttlDiterima+all;
////                all=all+(rssemua.getDouble("Pendaftaran")+rssemua.getDouble("Rad")+rssemua.getDouble("Lab")+rssemua.getDouble("Akomodasi")+rssemua.getDouble("Tindakan")+rssemua.getDouble("Obat1"))-(rssemua.getDouble("ReturObat")+rssemua.getDouble("JmlDiskon"));
//                        
//                tabModeSemua.addRow(new Object[]{
//                rssemua.getString("shift"),rssemua.getString("no_nota"),rssemua.getString("pasien"),rssemua.getString("tanggal"),rssemua.getString("jam"),rssemua.getString("petugas"),
//                Valid.SetAngka(rssemua.getDouble("Pendaftaran")),rssemua.getString("Penjamin"),Valid.SetAngka(rssemua.getDouble("Akomodasi")),Valid.SetAngka(rssemua.getDouble("Lab")),
//                Valid.SetAngka(rssemua.getDouble("Rad")),Valid.SetAngka(rssemua.getDouble("ReturObat")),Valid.SetAngka(rssemua.getDouble("Obat1")),Valid.SetAngka(rssemua.getDouble("Tindakan")),
//                Valid.SetAngka(rssemua.getDouble("JmlDiskon")),Valid.SetAngka(all)
//            });}
//            
//            tabModeSemua.addRow(new Object[] {
//                "   >> Total",":","","","","",
//                Valid.SetAngka(ttlPendaftaran),
//                "",
//                Valid.SetAngka(ttlAkomodasi),
//                Valid.SetAngka(ttlLaborat),
//                Valid.SetAngka(ttlRadiologi),
//                Valid.SetAngka(ttlRetur_Obat),
//                Valid.SetAngka(ttlObat),
//                Valid.SetAngka(ttlTindakan),
//                Valid.SetAngka(ttlDiskon),
//                Valid.SetAngka(totalall)
//            });
//            LCount.setText(String.valueOf(tbSemua.getRowCount() - 1));
//        }catch(Exception e){
//            System.out.println("Error : "+e.getMessage());
//        }
//        this.setCursor(Cursor.getDefaultCursor()); 

        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModeSemua);
        try{
            psjamshift=koneksi.prepareStatement(sqlpsjamshift);
            try{
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModeSemua.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"","","","","","","","","","","","","",""
                    });
                    pssemua=koneksi.prepareStatement(sqlsemua);
                    try{
                        pssemua.setString(1, Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                        pssemua.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pssemua.setString(2,tanggal2);
                        }else{
                            pssemua.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        
                        rsbilling=pssemua.executeQuery();
                        i=1;
                        all=0;
                        ttlLaborat=0;ttlRadiologi=0;ttlObat=0;ttlTindakan=0;
                        ttlPotongan=0;ttlRegistrasi=0;ttlRetur_Obat=0;
                        ttlPendaftaran=0;ttlAkomodasi=0;ttlDiskon=0;ttlDiterima=0;
                        totalall=0;

                        Pendaftaran=0;Akomodasi=0;Laborat=0;Radiologi=0;
                        ReturObat=0;Obat1=0;Tindakan=0;JmlDiskon=0;
                        
                        while(rsbilling.next()){
                            ttlPendaftaran=ttlPendaftaran+rsbilling.getDouble("Pendaftaran");
                            Pendaftaran=rsbilling.getDouble("Pendaftaran");

                            ttlAkomodasi=ttlAkomodasi+rsbilling.getDouble("Akomodasi");
                            Akomodasi=rsbilling.getDouble("Akomodasi");

                            ttlLaborat=ttlLaborat+rsbilling.getDouble("Lab");
                            Laborat=rsbilling.getDouble("Lab");

                            ttlRadiologi=ttlRadiologi+rsbilling.getDouble("Rad");
                            Radiologi=rsbilling.getDouble("Rad");

                            ttlRetur_Obat=ttlRetur_Obat+rsbilling.getDouble("ReturObat");
                            ReturObat=rsbilling.getDouble("ReturObat");

                            ttlObat=ttlObat+rsbilling.getDouble("Obat1");
                            Obat1=rsbilling.getDouble("Obat1");

                            ttlTindakan=ttlTindakan+rsbilling.getDouble("Tindakan");
                            Tindakan=rsbilling.getDouble("Tindakan");

                            ttlDiskon=ttlDiskon+rsbilling.getDouble("JmlDiskon");
                            JmlDiskon=rsbilling.getDouble("JmlDiskon");
                            
                            ttlDiterima=ttlDiterima+rsbilling.getDouble("Diterima");

                            all=(rsbilling.getDouble("Pendaftaran") +
                            rsbilling.getDouble("Akomodasi") +
                            rsbilling.getDouble("Lab") +
                            rsbilling.getDouble("Rad") +
                            rsbilling.getDouble("Obat1") +
                            rsbilling.getDouble("Tindakan")) -
                            ((rsbilling.getDouble("ReturObat") + rsbilling.getDouble("JmlDiskon")));
                            if (all == 0){
                                all = rsbilling.getDouble("Diterima");
                            } else if (rsbilling.getString("Penjamin").equals("BPJS")){
                                all = rsbilling.getDouble("Diterima");
                            } 
//                            else if (all != rsbilling.getDouble("Diterima")) {
//                                all = rsbilling.getDouble("Diterima");
//                            }
                            
                            totalall=totalall+all;
                            
                            tabModeSemua.addRow(new Object[]{
                                i+". "+rsbilling.getString("shift"),rsbilling.getString("no_nota"),rsbilling.getString("pasien"),rsbilling.getString("tanggal"),rsbilling.getString("jam"),rsbilling.getString("petugas"),
                                Valid.SetAngka(Pendaftaran),rsbilling.getString("Penjamin"),Valid.SetAngka(Akomodasi),Valid.SetAngka(Laborat),
                                Valid.SetAngka(Radiologi),Valid.SetAngka(ReturObat),Valid.SetAngka(Obat1),Valid.SetAngka(Tindakan),
                                Valid.SetAngka(JmlDiskon),Valid.SetAngka(all),Valid.SetAngka(rsbilling.getDouble("Diterima"))
                            });
                            i++;
                        }
                        tabModeSemua.addRow(new Object[] {
                            "   >> Total",":","","","","",
                            Valid.SetAngka(ttlPendaftaran),
                            "",
                            Valid.SetAngka(ttlAkomodasi),
                            Valid.SetAngka(ttlLaborat),
                            Valid.SetAngka(ttlRadiologi),
                            Valid.SetAngka(ttlRetur_Obat),
                            Valid.SetAngka(ttlObat),
                            Valid.SetAngka(ttlTindakan),
                            Valid.SetAngka(ttlDiskon),
                            Valid.SetAngka(totalall),
                            Valid.SetAngka(ttlDiterima)
                        });
                        LCount.setText(String.valueOf(tbSemua.getRowCount() - 6));
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rsbilling!=null){
                            rsbilling.close();
                        }
                        if(pssemua!=null){
                            pssemua.close();
                        }
                    } 
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            } 
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());
    }

}
