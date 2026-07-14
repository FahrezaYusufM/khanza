/*
 MDSI AMINO HOSPITAL
 */

/*
 * DlgLhtBiaya.java
 *
 * Created on 12 Jul 10, 16:21:34
 */

package rekammedis;

import fungsi.WarnaTable;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.Timer;
import javax.swing.event.HyperlinkEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariPetugas;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import simrskhanza.DlgCariPasien;

/**
 *
 * @author windiarto
 */
public final class RMAsesmenBundle extends javax.swing.JDialog {    
    private validasi Valid=new validasi();    
    private final sekuel Sequel=new sekuel();
    private final DefaultTableModel tabModeISK,tabModeIDO,tabModeVAP,tabModeIADP,tabModePhleb;
    private PreparedStatement ps;
    private ResultSet rs;
    private Connection koneksi=koneksiDB.condb();
    private int i=0,urut=0,w=0,s=0,urutdpjp=0;
    private double biayaperawatan=0;
    private StringBuilder htmlContent;
    private HttpClient http = new HttpClient();
    private GetMethod get;
    private DlgCariPasien pasien=new DlgCariPasien(null,true);
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private DlgCariPetugas auditor=new DlgCariPetugas(null,false);
    private DlgCariPetugas pjr=new DlgCariPetugas(null,false);
    private String finger="";

    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public RMAsesmenBundle(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        BtnPrint.setVisible(false);
        this.setLocation(8,1);
        setSize(885,674);
        jam();
        
        tabModeISK=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","Tanggal","Kd.Petugas","Nama Petugas","Bundle","Pemasangan Urine Kateter",
                "Ket. Lain","Hand Hygiene","Ket. Lain","Teknik Aseptik Pemasangan Kateter","Ket. Lain",
                "Pengambilan Sample","Ket. Lain","Pemeliharaan Kateter","Ket. Lain",
                "Kosongkan Kateter ","Ket. Lain","Posisi Kateter ","Ket. Lain","Perbaikan Kateter","Ket. Lain",
                "Melepas Kateter Segera","Ket. Lain","Kode Auditor","Nama Auditor","Kode PJ Ruang","Nama PJR"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbISK.setModel(tabModeISK);
        
        tbISK.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbISK.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 28; i++) {
            TableColumn column = tbISK.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(106);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(120);
            }else if(i==4){
                column.setPreferredWidth(170);
            }else if(i==5){
                column.setPreferredWidth(70);
            }else if(i==6){
                column.setPreferredWidth(170);
            }else if(i==7){
                column.setPreferredWidth(170);
            }else if(i==8){
                column.setPreferredWidth(170);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbISK.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeIDO=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","Tanggal","Kd.Petugas","Nama Petugas","Bundle","Menghindari Pencukuran Rambut",
                "Ket. Lain","Memberikan Antibiotik Profilaksis","Ket. Lain","Menjaga Kadar Gula Darah","Ket. Lain",
                "Kadar Gula Darah","Mandi dengan Antiseptik","Ket. Lain","Penutupan Luka","Ket. Lain","Merawat Luka dengan NaCl","Ket. Lain","Nutrisi Sesuai Kebutuhan","Ket. Lain",
                "Memberikan Pendidikan Kesehatan","Ket. Lain","Cuci tangan bedah","Ket. Lain","Alat Steril","Ket. Lain","Antiseptik Skin Prep","Ket. Lain",
                "Membatasi Personil","Ket. Lain","Kode Auditor","Nama Auditor","Kode PJ Ruang","Nama PJR"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIDO.setModel(tabModeIDO);
        
        tbIDO.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIDO.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 35; i++) {
            TableColumn column = tbIDO.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(106);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(120);
            }else if(i==4){
                column.setPreferredWidth(170);
            }else if(i==5){
                column.setPreferredWidth(70);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbIDO.setDefaultRenderer(Object.class, new WarnaTable());

        
        tabModeVAP=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","Tanggal","Kd.Petugas","Nama Petugas","Bundle","Hand Hygiene",
                "Ket. Lain","Posisi Tempat Tidur","Ket. Lain","Oral Hygiene","Ket. Lain",
                "Suctioning","Ket. Lain","Gunakan APD","Ket. Lain","Suction Kateter Sekali Pakai","Ket. Lain",
                "Tidak Sering Mengganti Tubing","Ket. Lain","Ganti Tubing bila kotor","Ket. Lain",
                "Kajian penggunaan obat&dosis","Ket. Lain","Kajian rutin respon pasien","Ket. Lain","Pemberian Prophylaxis","Ket. Lain","Berikan DVT Prophylaxis","Ket. Lain",
                "Kode Auditor","Nama Auditor","Kode PJ Ruang","Nama PJR"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbVAP.setModel(tabModeVAP);
        
        tbVAP.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbVAP.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 34; i++) {
            TableColumn column = tbVAP.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(106);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(120);
            }else if(i==4){
                column.setPreferredWidth(170);
            }else if(i==5){
                column.setPreferredWidth(70);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbVAP.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeIADP=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","Tanggal","Kd.Petugas","Nama Petugas","Bundle","Hand Hygiene",
                "Ket. Lain","Pemasangan Alat IV sentral","Ket. Lain","Penutup area pasien","Ket. Lain",
                "Sarung tangan baru","Ket. Lain","Skin antiseptik","Ket. Lain","Resiko & Manfaat Kateter","Ket. Lain",
                "Hindari vena femoralis","Ket. Lain","Hindari vena subclavia","Ket. Lain",
                "Panduan ultra sound","Ket. Lain","CVC","Ket. Lain","Segera Lepas Kateter","Ket. Lain","Observasi Rutin","Ket. Lain",
                "Kode Auditor","Nama Auditor","Kode PJ Ruang","Nama PJR"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIADP.setModel(tabModeIADP);
        
        tbIADP.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIADP.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 34; i++) {
            TableColumn column = tbIADP.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(106);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(120);
            }else if(i==4){
                column.setPreferredWidth(170);
            }else if(i==5){
                column.setPreferredWidth(70);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbIADP.setDefaultRenderer(Object.class, new WarnaTable());
       
        tabModePhleb=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","Tanggal","Kd.Petugas","Nama Petugas","Bundle","Hand Hygiene",
                "Ket. Lain","APD Sarung Tangan","Ket. Lain","Tehnik pemasangan aseptik","Ket. Lain",
                "Pemilihan lokasi insersi","Ket. Lain","Monitoring infeksi","Ket. Lain","Ganti lokasi/72 jam","Ket. Lain",
                "Kode Auditor","Nama Auditor","Kode PJ Ruang","Nama PJR"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPhleb.setModel(tabModePhleb);
        
        tbPhleb.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPhleb.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 22; i++) {
            TableColumn column = tbPhleb.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(106);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(120);
            }else if(i==4){
                column.setPreferredWidth(170);
            }else if(i==5){
                column.setPreferredWidth(70);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbPhleb.setDefaultRenderer(Object.class, new WarnaTable());
        
//        NoRM.setDocument(new batasInput((byte)20).getKata(NoRM));
//        NoRawat.setDocument(new batasInput((byte)20).getKata(NoRawat));
        

        ChkInputISK.setSelected(true);
        isForm();
        ChkInputIDO.setSelected(true);
        isForm1();
        ChkInputVAP.setSelected(true);
        isForm2();
        ChkInputIADP.setSelected(true);
        isForm3();
        ChkInputPhleb.setSelected(true);
        isForm4();
        
        pasien.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(pasien.getTable().getSelectedRow()!= -1){   
                }    
//                NoRM.requestFocus();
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
        
        pasien.getTable().addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()==KeyEvent.VK_SPACE){
                    pasien.dispose();
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {}
        });
        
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
                    KdPetugas1.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmPetugas1.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());   
                    KdPetugas2.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmPetugas2.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());   
                    KdPetugas3.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmPetugas3.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());   
                    KdPetugas4.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmPetugas4.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());   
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
        
        auditor.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(auditor.getTable().getSelectedRow()!= -1){ 
                    KdAuditor.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),0).toString());   
                    NmAuditor.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),1).toString());   
                    KdAuditor1.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),0).toString());   
                    NmAuditor1.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),1).toString());   
                    KdAuditor2.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),0).toString());   
                    NmAuditor2.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),1).toString());   
                    KdAuditor3.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),0).toString());   
                    NmAuditor3.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),1).toString());   
                    KdAuditor4.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),0).toString());   
                    NmAuditor4.setText(auditor.getTable().getValueAt(auditor.getTable().getSelectedRow(),1).toString());   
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
        
        pjr.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(pjr.getTable().getSelectedRow()!= -1){ 
                    KdPJR.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),0).toString());   
                    NmPJR.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),1).toString());   
                    KdPJR1.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),0).toString());   
                    NmPJR1.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),1).toString());   
                    KdPJR2.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),0).toString());   
                    NmPJR2.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),1).toString());   
                    KdPJR3.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),0).toString());   
                    NmPJR3.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),1).toString());   
                    KdPJR4.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),0).toString());   
                    NmPJR4.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),1).toString());   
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
        
        HTMLEditorKit kit = new HTMLEditorKit();
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}.isi a{text-decoration:none;color:#8b9b95;padding:0 0 0 0px;font-family: Tahoma;font-size: 8.5px;border: white;}");
        Document doc = kit.createDefaultDocument();
//        isMenu();
    }    

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        Pekerjaan = new widget.TextBox();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnCetakISK = new javax.swing.JMenuItem();
        jPopupMenu2 = new javax.swing.JPopupMenu();
        MnCetakIDO = new javax.swing.JMenuItem();
        jPopupMenu3 = new javax.swing.JPopupMenu();
        MnCetakVAP = new javax.swing.JMenuItem();
        jPopupMenu4 = new javax.swing.JPopupMenu();
        MnCetakIADP = new javax.swing.JMenuItem();
        jPopupMenu5 = new javax.swing.JPopupMenu();
        MnCetakPhleb = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new javax.swing.JTabbedPane();
        ISK = new widget.InternalFrame();
        internalFrame7 = new widget.InternalFrame();
        PanelInput6 = new javax.swing.JPanel();
        scrollInput5 = new widget.ScrollPane();
        FormInput8 = new widget.PanelBiasa();
        jLabel275 = new widget.Label();
        LainUrine = new widget.TextBox();
        jLabel276 = new widget.Label();
        jLabel277 = new widget.Label();
        LainHand = new widget.TextBox();
        jLabel278 = new widget.Label();
        jLabel279 = new widget.Label();
        LainAseptik = new widget.TextBox();
        jLabel280 = new widget.Label();
        jLabel281 = new widget.Label();
        LainPengambilan = new widget.TextBox();
        jLabel282 = new widget.Label();
        jLabel283 = new widget.Label();
        LainPemeliharaan = new widget.TextBox();
        jLabel284 = new widget.Label();
        jLabel285 = new widget.Label();
        LainLantai = new widget.TextBox();
        jLabel286 = new widget.Label();
        FormInput9 = new widget.panelisi();
        jLabel5 = new widget.Label();
        TNoRw1 = new widget.TextBox();
        TNoRM1 = new widget.TextBox();
        TPasien1 = new widget.TextBox();
        jLabel9 = new widget.Label();
        TglLahir1 = new widget.TextBox();
        label14 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnPetugas = new widget.Button();
        ChkKejadian = new widget.CekBox();
        Detik = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Jam = new widget.ComboBox();
        Tanggal = new widget.Tanggal();
        label12 = new widget.Label();
        cmbUrine = new widget.ComboBox();
        cmbHand = new widget.ComboBox();
        cmbPengambilan = new widget.ComboBox();
        cmbAseptik = new widget.ComboBox();
        cmbPemeliharaan = new widget.ComboBox();
        cmbLantai = new widget.ComboBox();
        cmbRendah = new widget.ComboBox();
        cmbRusak = new widget.ComboBox();
        jLabel287 = new widget.Label();
        jLabel288 = new widget.Label();
        LainRendah = new widget.TextBox();
        jLabel289 = new widget.Label();
        jLabel290 = new widget.Label();
        LainRusak = new widget.TextBox();
        jLabel291 = new widget.Label();
        cmbMelepas = new widget.ComboBox();
        jLabel292 = new widget.Label();
        LainMelepas = new widget.TextBox();
        KdAuditor = new widget.TextBox();
        NmAuditor = new widget.TextBox();
        BtnAuditor = new widget.Button();
        jLabel293 = new widget.Label();
        jLabel294 = new widget.Label();
        KdPJR = new widget.TextBox();
        NmPJR = new widget.TextBox();
        BtnPJR = new widget.Button();
        ChkInputISK = new widget.CekBox();
        ScrollISK = new widget.ScrollPane();
        tbISK = new widget.Table();
        IDO = new widget.InternalFrame();
        internalFrame8 = new widget.InternalFrame();
        PanelInput7 = new javax.swing.JPanel();
        scrollInput6 = new widget.ScrollPane();
        FormInput10 = new widget.PanelBiasa();
        FormInput11 = new widget.panelisi();
        jLabel10 = new widget.Label();
        TNoRw2 = new widget.TextBox();
        TNoRM2 = new widget.TextBox();
        TPasien2 = new widget.TextBox();
        jLabel11 = new widget.Label();
        TglLahir2 = new widget.TextBox();
        label15 = new widget.Label();
        KdPetugas1 = new widget.TextBox();
        NmPetugas1 = new widget.TextBox();
        BtnPetugas1 = new widget.Button();
        label21 = new widget.Label();
        Tanggal1 = new widget.Tanggal();
        Jam1 = new widget.ComboBox();
        Menit1 = new widget.ComboBox();
        Detik1 = new widget.ComboBox();
        ChkKejadian1 = new widget.CekBox();
        jLabel313 = new widget.Label();
        LainIBS = new widget.TextBox();
        jLabel314 = new widget.Label();
        jLabel315 = new widget.Label();
        LainGula = new widget.TextBox();
        jLabel316 = new widget.Label();
        jLabel317 = new widget.Label();
        KadarGula = new widget.TextBox();
        jLabel319 = new widget.Label();
        LainMandi = new widget.TextBox();
        jLabel320 = new widget.Label();
        jLabel321 = new widget.Label();
        jLabel295 = new widget.Label();
        jLabel296 = new widget.Label();
        LainRambut = new widget.TextBox();
        jLabel297 = new widget.Label();
        cmbCuci = new widget.ComboBox();
        cmbIBS = new widget.ComboBox();
        cmbMandi = new widget.ComboBox();
        cmbGula = new widget.ComboBox();
        jLabel298 = new widget.Label();
        cmbRambut = new widget.ComboBox();
        jLabel299 = new widget.Label();
        LainCuci = new widget.TextBox();
        jLabel318 = new widget.Label();
        LainSteril = new widget.TextBox();
        jLabel359 = new widget.Label();
        cmbSteril = new widget.ComboBox();
        jLabel360 = new widget.Label();
        LainSkin = new widget.TextBox();
        jLabel361 = new widget.Label();
        cmbSkin = new widget.ComboBox();
        jLabel362 = new widget.Label();
        LainPersonil = new widget.TextBox();
        jLabel363 = new widget.Label();
        cmbPersonil = new widget.ComboBox();
        jLabel364 = new widget.Label();
        LainLuka = new widget.TextBox();
        jLabel365 = new widget.Label();
        cmbLuka = new widget.ComboBox();
        jLabel300 = new widget.Label();
        jLabel366 = new widget.Label();
        LainNacl = new widget.TextBox();
        jLabel367 = new widget.Label();
        cmbNacl = new widget.ComboBox();
        jLabel368 = new widget.Label();
        LainNutrisi = new widget.TextBox();
        jLabel369 = new widget.Label();
        cmbNutrisi = new widget.ComboBox();
        jLabel370 = new widget.Label();
        LainPendidikan = new widget.TextBox();
        jLabel371 = new widget.Label();
        cmbPendidikan = new widget.ComboBox();
        jLabel301 = new widget.Label();
        KdAuditor1 = new widget.TextBox();
        NmAuditor1 = new widget.TextBox();
        BtnAuditor1 = new widget.Button();
        jLabel302 = new widget.Label();
        KdPJR1 = new widget.TextBox();
        NmPJR1 = new widget.TextBox();
        BtnPJR1 = new widget.Button();
        ChkInputIDO = new widget.CekBox();
        ScrollDO = new widget.ScrollPane();
        tbIDO = new widget.Table();
        VAP = new widget.InternalFrame();
        internalFrame9 = new widget.InternalFrame();
        PanelInput8 = new javax.swing.JPanel();
        scrollInput7 = new widget.ScrollPane();
        FormInput12 = new widget.PanelBiasa();
        FormInput13 = new widget.panelisi();
        jLabel12 = new widget.Label();
        TNoRw3 = new widget.TextBox();
        TNoRM3 = new widget.TextBox();
        TPasien3 = new widget.TextBox();
        jLabel13 = new widget.Label();
        TglLahir3 = new widget.TextBox();
        label16 = new widget.Label();
        KdPetugas2 = new widget.TextBox();
        NmPetugas2 = new widget.TextBox();
        BtnPetugas2 = new widget.Button();
        label22 = new widget.Label();
        Tanggal2 = new widget.Tanggal();
        Jam2 = new widget.ComboBox();
        Menit2 = new widget.ComboBox();
        Detik2 = new widget.ComboBox();
        ChkKejadian2 = new widget.CekBox();
        jLabel303 = new widget.Label();
        cmbHand1 = new widget.ComboBox();
        jLabel304 = new widget.Label();
        LainHand1 = new widget.TextBox();
        jLabel305 = new widget.Label();
        cmbBed = new widget.ComboBox();
        jLabel306 = new widget.Label();
        LainBed = new widget.TextBox();
        jLabel307 = new widget.Label();
        cmbOral = new widget.ComboBox();
        jLabel308 = new widget.Label();
        LainOral = new widget.TextBox();
        jLabel309 = new widget.Label();
        cmbSuction = new widget.ComboBox();
        jLabel310 = new widget.Label();
        LainSuction = new widget.TextBox();
        jLabel311 = new widget.Label();
        cmbKateter = new widget.ComboBox();
        jLabel312 = new widget.Label();
        LainKateter = new widget.TextBox();
        jLabel322 = new widget.Label();
        cmbSelang = new widget.ComboBox();
        jLabel372 = new widget.Label();
        LainSelang = new widget.TextBox();
        jLabel373 = new widget.Label();
        cmbTubing = new widget.ComboBox();
        jLabel374 = new widget.Label();
        LainTubing = new widget.TextBox();
        jLabel375 = new widget.Label();
        cmbKajian = new widget.ComboBox();
        jLabel376 = new widget.Label();
        LainKajian = new widget.TextBox();
        jLabel377 = new widget.Label();
        jLabel378 = new widget.Label();
        cmbAPD = new widget.ComboBox();
        jLabel379 = new widget.Label();
        LainAPD = new widget.TextBox();
        jLabel380 = new widget.Label();
        jLabel381 = new widget.Label();
        cmbRutin = new widget.ComboBox();
        jLabel382 = new widget.Label();
        LainRutin = new widget.TextBox();
        jLabel383 = new widget.Label();
        cmbPeptic = new widget.ComboBox();
        jLabel384 = new widget.Label();
        LainPeptic = new widget.TextBox();
        jLabel386 = new widget.Label();
        cmbDVT = new widget.ComboBox();
        jLabel387 = new widget.Label();
        LainDVT = new widget.TextBox();
        jLabel385 = new widget.Label();
        KdAuditor2 = new widget.TextBox();
        NmAuditor2 = new widget.TextBox();
        BtnAuditor2 = new widget.Button();
        jLabel388 = new widget.Label();
        KdPJR2 = new widget.TextBox();
        NmPJR2 = new widget.TextBox();
        BtnPJR2 = new widget.Button();
        ChkInputVAP = new widget.CekBox();
        ScrollVAP = new widget.ScrollPane();
        tbVAP = new widget.Table();
        IDAP = new widget.InternalFrame();
        internalFrame5 = new widget.InternalFrame();
        PanelInput4 = new javax.swing.JPanel();
        scrollInput3 = new widget.ScrollPane();
        FormInput4 = new widget.PanelBiasa();
        FormInput5 = new widget.panelisi();
        jLabel14 = new widget.Label();
        TNoRw4 = new widget.TextBox();
        TNoRM4 = new widget.TextBox();
        TPasien4 = new widget.TextBox();
        jLabel17 = new widget.Label();
        TglLahir4 = new widget.TextBox();
        label17 = new widget.Label();
        KdPetugas3 = new widget.TextBox();
        NmPetugas3 = new widget.TextBox();
        BtnPetugas3 = new widget.Button();
        label23 = new widget.Label();
        Tanggal3 = new widget.Tanggal();
        Jam3 = new widget.ComboBox();
        Menit3 = new widget.ComboBox();
        Detik3 = new widget.ComboBox();
        ChkKejadian3 = new widget.CekBox();
        jLabel389 = new widget.Label();
        cmbHand2 = new widget.ComboBox();
        jLabel390 = new widget.Label();
        LainHand2 = new widget.TextBox();
        jLabel391 = new widget.Label();
        jLabel392 = new widget.Label();
        cmbInvasif1 = new widget.ComboBox();
        jLabel393 = new widget.Label();
        LainInvasif1 = new widget.TextBox();
        jLabel394 = new widget.Label();
        cmbInvasif2 = new widget.ComboBox();
        jLabel395 = new widget.Label();
        LainInvasif2 = new widget.TextBox();
        jLabel396 = new widget.Label();
        cmbInvasif3 = new widget.ComboBox();
        jLabel397 = new widget.Label();
        LainInvasif3 = new widget.TextBox();
        jLabel398 = new widget.Label();
        cmbAntis = new widget.ComboBox();
        jLabel399 = new widget.Label();
        LainAntis = new widget.TextBox();
        jLabel400 = new widget.Label();
        jLabel401 = new widget.Label();
        cmbInsersi1 = new widget.ComboBox();
        jLabel402 = new widget.Label();
        LainInsersi1 = new widget.TextBox();
        jLabel403 = new widget.Label();
        cmbInsersi2 = new widget.ComboBox();
        jLabel404 = new widget.Label();
        LainInsersi2 = new widget.TextBox();
        jLabel405 = new widget.Label();
        cmbInsersi3 = new widget.ComboBox();
        jLabel406 = new widget.Label();
        LainInsersi3 = new widget.TextBox();
        jLabel407 = new widget.Label();
        cmbInsersi4 = new widget.ComboBox();
        jLabel408 = new widget.Label();
        LainInsersi4 = new widget.TextBox();
        jLabel409 = new widget.Label();
        cmbInsersi5 = new widget.ComboBox();
        jLabel410 = new widget.Label();
        LainInsersi5 = new widget.TextBox();
        jLabel411 = new widget.Label();
        cmbInsersi6 = new widget.ComboBox();
        jLabel412 = new widget.Label();
        LainInsersi6 = new widget.TextBox();
        jLabel413 = new widget.Label();
        cmbObser = new widget.ComboBox();
        jLabel414 = new widget.Label();
        LainObser = new widget.TextBox();
        jLabel421 = new widget.Label();
        KdAuditor3 = new widget.TextBox();
        NmAuditor3 = new widget.TextBox();
        BtnAuditor3 = new widget.Button();
        jLabel422 = new widget.Label();
        KdPJR3 = new widget.TextBox();
        NmPJR3 = new widget.TextBox();
        BtnPJR3 = new widget.Button();
        ChkInputIADP = new widget.CekBox();
        ScrollIADP = new widget.ScrollPane();
        tbIADP = new widget.Table();
        Phlebitis = new widget.InternalFrame();
        internalFrame6 = new widget.InternalFrame();
        PanelInput5 = new javax.swing.JPanel();
        scrollInput4 = new widget.ScrollPane();
        FormInput6 = new widget.PanelBiasa();
        FormInput7 = new widget.panelisi();
        jLabel20 = new widget.Label();
        TNoRw5 = new widget.TextBox();
        TNoRM5 = new widget.TextBox();
        TPasien5 = new widget.TextBox();
        jLabel22 = new widget.Label();
        TglLahir5 = new widget.TextBox();
        label19 = new widget.Label();
        KdPetugas4 = new widget.TextBox();
        NmPetugas4 = new widget.TextBox();
        BtnPetugas4 = new widget.Button();
        label24 = new widget.Label();
        Tanggal4 = new widget.Tanggal();
        Jam4 = new widget.ComboBox();
        Menit4 = new widget.ComboBox();
        Detik4 = new widget.ComboBox();
        ChkKejadian4 = new widget.CekBox();
        jLabel347 = new widget.Label();
        jLabel348 = new widget.Label();
        jLabel349 = new widget.Label();
        LainSarung = new widget.TextBox();
        jLabel350 = new widget.Label();
        jLabel351 = new widget.Label();
        LainTehnik = new widget.TextBox();
        jLabel352 = new widget.Label();
        cmbTehnik = new widget.ComboBox();
        cmbHand3 = new widget.ComboBox();
        LainHand3 = new widget.TextBox();
        cmbSarung = new widget.ComboBox();
        jLabel415 = new widget.Label();
        jLabel416 = new widget.Label();
        jLabel417 = new widget.Label();
        LainInfeksi = new widget.TextBox();
        jLabel418 = new widget.Label();
        jLabel419 = new widget.Label();
        LainIV = new widget.TextBox();
        jLabel420 = new widget.Label();
        cmbIV = new widget.ComboBox();
        cmbPemilihan = new widget.ComboBox();
        LainPemilihan = new widget.TextBox();
        cmbInfeksi = new widget.ComboBox();
        jLabel423 = new widget.Label();
        KdAuditor4 = new widget.TextBox();
        NmAuditor4 = new widget.TextBox();
        BtnAuditor4 = new widget.Button();
        jLabel424 = new widget.Label();
        KdPJR4 = new widget.TextBox();
        NmPJR4 = new widget.TextBox();
        BtnPJR4 = new widget.Button();
        ChkInputPhleb = new widget.CekBox();
        ScrollPhleb = new widget.ScrollPane();
        tbPhleb = new widget.Table();
        PanelInput = new javax.swing.JPanel();
        panelGlass13 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnCari = new widget.Button();
        jLabel15 = new widget.Label();
        LCount2 = new widget.Label();
        BtnKeluar3 = new widget.Button();

        Pekerjaan.setEditable(false);
        Pekerjaan.setName("Pekerjaan"); // NOI18N
        Pekerjaan.setPreferredSize(new java.awt.Dimension(100, 23));

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnCetakISK.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakISK.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakISK.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakISK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakISK.setText("Laporan ISK");
        MnCetakISK.setName("MnCetakISK"); // NOI18N
        MnCetakISK.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakISK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakISKActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetakISK);

        jPopupMenu2.setName("jPopupMenu2"); // NOI18N

        MnCetakIDO.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakIDO.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakIDO.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakIDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakIDO.setText("Laporan IDO");
        MnCetakIDO.setName("MnCetakIDO"); // NOI18N
        MnCetakIDO.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakIDO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakIDOActionPerformed(evt);
            }
        });
        jPopupMenu2.add(MnCetakIDO);

        jPopupMenu3.setName("jPopupMenu3"); // NOI18N

        MnCetakVAP.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakVAP.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakVAP.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakVAP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakVAP.setText("Laporan VAP");
        MnCetakVAP.setName("MnCetakVAP"); // NOI18N
        MnCetakVAP.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakVAP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakVAPActionPerformed(evt);
            }
        });
        jPopupMenu3.add(MnCetakVAP);

        jPopupMenu4.setName("jPopupMenu4"); // NOI18N

        MnCetakIADP.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakIADP.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakIADP.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakIADP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakIADP.setText("Laporan IADP");
        MnCetakIADP.setName("MnCetakIADP"); // NOI18N
        MnCetakIADP.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakIADP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakIADPActionPerformed(evt);
            }
        });
        jPopupMenu4.add(MnCetakIADP);

        jPopupMenu5.setName("jPopupMenu5"); // NOI18N

        MnCetakPhleb.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakPhleb.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakPhleb.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakPhleb.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakPhleb.setText("Laporan Phlebitis");
        MnCetakPhleb.setName("MnCetakPhleb"); // NOI18N
        MnCetakPhleb.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakPhleb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakPhlebActionPerformed(evt);
            }
        });
        jPopupMenu5.add(MnCetakPhleb);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Assesmen Bundle HAIs ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat.setBackground(new java.awt.Color(255, 255, 254));
        TabRawat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(241, 246, 236)));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        ISK.setBackground(new java.awt.Color(235, 255, 235));
        ISK.setBorder(null);
        ISK.setName("Bundle ISK"); // NOI18N
        ISK.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame7.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Monitoring Kepatuhan Bundle ISK ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame7.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame7.setName("internalFrame7"); // NOI18N
        internalFrame7.setPreferredSize(new java.awt.Dimension(202, 300));
        internalFrame7.setLayout(new java.awt.BorderLayout(1, 1));

        PanelInput6.setName("PanelInput6"); // NOI18N
        PanelInput6.setOpaque(false);
        PanelInput6.setPreferredSize(new java.awt.Dimension(192, 456));
        PanelInput6.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput5.setName("scrollInput5"); // NOI18N
        scrollInput5.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput8.setBackground(new java.awt.Color(250, 255, 245));
        FormInput8.setBorder(null);
        FormInput8.setName("FormInput8"); // NOI18N
        FormInput8.setPreferredSize(new java.awt.Dimension(100, 554));
        FormInput8.setLayout(null);

        jLabel275.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel275.setText("Lainnya :");
        jLabel275.setName("jLabel275"); // NOI18N
        FormInput8.add(jLabel275);
        jLabel275.setBounds(40, 130, 60, 20);

        LainUrine.setFocusTraversalPolicyProvider(true);
        LainUrine.setName("LainUrine"); // NOI18N
        LainUrine.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainUrineActionPerformed(evt);
            }
        });
        FormInput8.add(LainUrine);
        LainUrine.setBounds(90, 130, 200, 23);

        jLabel276.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel276.setText("1. Pemasangan urine kateter digunakan hanya sesuai indikasi");
        jLabel276.setName("jLabel276"); // NOI18N
        FormInput8.add(jLabel276);
        jLabel276.setBounds(20, 80, 300, 20);

        jLabel277.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel277.setText("2. Hand Hygiene Pada 5 Moment");
        jLabel277.setName("jLabel277"); // NOI18N
        FormInput8.add(jLabel277);
        jLabel277.setBounds(20, 170, 290, 20);

        LainHand.setFocusTraversalPolicyProvider(true);
        LainHand.setName("LainHand"); // NOI18N
        LainHand.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainHandActionPerformed(evt);
            }
        });
        FormInput8.add(LainHand);
        LainHand.setBounds(90, 220, 200, 23);

        jLabel278.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel278.setText("Lainnya :");
        jLabel278.setName("jLabel278"); // NOI18N
        FormInput8.add(jLabel278);
        jLabel278.setBounds(40, 220, 60, 20);

        jLabel279.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel279.setText("Lainnya :");
        jLabel279.setName("jLabel279"); // NOI18N
        FormInput8.add(jLabel279);
        jLabel279.setBounds(40, 310, 60, 20);

        LainAseptik.setFocusTraversalPolicyProvider(true);
        LainAseptik.setName("LainAseptik"); // NOI18N
        LainAseptik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainAseptikActionPerformed(evt);
            }
        });
        FormInput8.add(LainAseptik);
        LainAseptik.setBounds(90, 310, 200, 23);

        jLabel280.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel280.setText("3. Tehnik aseptik dan steril saat pemasangan kateter");
        jLabel280.setName("jLabel280"); // NOI18N
        FormInput8.add(jLabel280);
        jLabel280.setBounds(20, 260, 320, 20);

        jLabel281.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel281.setText("4. Pengambikan sample menggunakan sarung tangan steril dengan teknik aseptik");
        jLabel281.setName("jLabel281"); // NOI18N
        FormInput8.add(jLabel281);
        jLabel281.setBounds(20, 350, 400, 20);

        LainPengambilan.setFocusTraversalPolicyProvider(true);
        LainPengambilan.setName("LainPengambilan"); // NOI18N
        LainPengambilan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainPengambilanActionPerformed(evt);
            }
        });
        FormInput8.add(LainPengambilan);
        LainPengambilan.setBounds(90, 400, 200, 23);

        jLabel282.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel282.setText("Lainnya :");
        jLabel282.setName("jLabel282"); // NOI18N
        FormInput8.add(jLabel282);
        jLabel282.setBounds(40, 400, 60, 20);

        jLabel283.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel283.setText("Lainnya :");
        jLabel283.setName("jLabel283"); // NOI18N
        FormInput8.add(jLabel283);
        jLabel283.setBounds(40, 490, 60, 20);

        LainPemeliharaan.setFocusTraversalPolicyProvider(true);
        LainPemeliharaan.setName("LainPemeliharaan"); // NOI18N
        LainPemeliharaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainPemeliharaanActionPerformed(evt);
            }
        });
        FormInput8.add(LainPemeliharaan);
        LainPemeliharaan.setBounds(90, 490, 200, 23);

        jLabel284.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel284.setText("NAMA AUDITOR");
        jLabel284.setName("jLabel284"); // NOI18N
        FormInput8.add(jLabel284);
        jLabel284.setBounds(440, 430, 110, 20);

        jLabel285.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel285.setText("6. Hindari letakkan di lantai, kosongkan urine bag secara teratur");
        jLabel285.setName("jLabel285"); // NOI18N
        FormInput8.add(jLabel285);
        jLabel285.setBounds(440, 80, 340, 20);

        LainLantai.setFocusTraversalPolicyProvider(true);
        LainLantai.setName("LainLantai"); // NOI18N
        LainLantai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainLantaiActionPerformed(evt);
            }
        });
        FormInput8.add(LainLantai);
        LainLantai.setBounds(510, 130, 200, 23);

        jLabel286.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel286.setText("Lainnya :");
        jLabel286.setName("jLabel286"); // NOI18N
        FormInput8.add(jLabel286);
        jLabel286.setBounds(460, 130, 60, 20);

        FormInput9.setName("FormInput9"); // NOI18N
        FormInput9.setPreferredSize(new java.awt.Dimension(100, 100));
        FormInput9.setLayout(null);

        jLabel5.setText("No.Rawat :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput9.add(jLabel5);
        jLabel5.setBounds(0, 10, 80, 23);

        TNoRw1.setEditable(false);
        TNoRw1.setHighlighter(null);
        TNoRw1.setName("TNoRw1"); // NOI18N
        TNoRw1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRw1KeyPressed(evt);
            }
        });
        FormInput9.add(TNoRw1);
        TNoRw1.setBounds(84, 10, 136, 23);

        TNoRM1.setEditable(false);
        TNoRM1.setHighlighter(null);
        TNoRM1.setName("TNoRM1"); // NOI18N
        TNoRM1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRM1KeyPressed(evt);
            }
        });
        FormInput9.add(TNoRM1);
        TNoRM1.setBounds(222, 10, 112, 23);

        TPasien1.setEditable(false);
        TPasien1.setHighlighter(null);
        TPasien1.setName("TPasien1"); // NOI18N
        TPasien1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasien1KeyPressed(evt);
            }
        });
        FormInput9.add(TPasien1);
        TPasien1.setBounds(336, 10, 285, 23);

        jLabel9.setText("Tgl.Lahir :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput9.add(jLabel9);
        jLabel9.setBounds(625, 10, 60, 23);

        TglLahir1.setHighlighter(null);
        TglLahir1.setName("TglLahir1"); // NOI18N
        FormInput9.add(TglLahir1);
        TglLahir1.setBounds(689, 10, 100, 23);

        label14.setText("Petugas :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput9.add(label14);
        label14.setBounds(10, 40, 70, 23);

        KdPetugas.setEditable(false);
        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KdPetugasActionPerformed(evt);
            }
        });
        KdPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugasKeyPressed(evt);
            }
        });
        FormInput9.add(KdPetugas);
        KdPetugas.setBounds(84, 40, 100, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput9.add(NmPetugas);
        NmPetugas.setBounds(186, 40, 180, 23);

        BtnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas.setMnemonic('2');
        BtnPetugas.setToolTipText("Alt+2");
        BtnPetugas.setName("BtnPetugas"); // NOI18N
        BtnPetugas.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasActionPerformed(evt);
            }
        });
        BtnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasKeyPressed(evt);
            }
        });
        FormInput9.add(BtnPetugas);
        BtnPetugas.setBounds(366, 40, 28, 23);

        ChkKejadian.setBorder(null);
        ChkKejadian.setSelected(true);
        ChkKejadian.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setName("ChkKejadian"); // NOI18N
        FormInput9.add(ChkKejadian);
        ChkKejadian.setBounds(750, 40, 23, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik.setName("Detik"); // NOI18N
        Detik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikKeyPressed(evt);
            }
        });
        FormInput9.add(Detik);
        Detik.setBounds(690, 40, 62, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit.setName("Menit"); // NOI18N
        Menit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitKeyPressed(evt);
            }
        });
        FormInput9.add(Menit);
        Menit.setBounds(620, 40, 62, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam"); // NOI18N
        Jam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JamActionPerformed(evt);
            }
        });
        Jam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamKeyPressed(evt);
            }
        });
        FormInput9.add(Jam);
        Jam.setBounds(560, 40, 62, 23);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "24-02-2025" }));
        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.setOpaque(false);
        Tanggal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TanggalActionPerformed(evt);
            }
        });
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        FormInput9.add(Tanggal);
        Tanggal.setBounds(460, 40, 90, 23);

        label12.setText("Tanggal :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput9.add(label12);
        label12.setBounds(400, 40, 52, 23);

        FormInput8.add(FormInput9);
        FormInput9.setBounds(0, 0, 1060, 70);

        cmbUrine.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbUrine.setName("cmbUrine"); // NOI18N
        cmbUrine.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbUrine);
        cmbUrine.setBounds(40, 100, 80, 24);

        cmbHand.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbHand.setName("cmbHand"); // NOI18N
        cmbHand.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbHand);
        cmbHand.setBounds(40, 190, 80, 24);

        cmbPengambilan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbPengambilan.setName("cmbPengambilan"); // NOI18N
        cmbPengambilan.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbPengambilan);
        cmbPengambilan.setBounds(40, 370, 80, 24);

        cmbAseptik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbAseptik.setName("cmbAseptik"); // NOI18N
        cmbAseptik.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbAseptik);
        cmbAseptik.setBounds(40, 280, 80, 24);

        cmbPemeliharaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbPemeliharaan.setName("cmbPemeliharaan"); // NOI18N
        cmbPemeliharaan.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbPemeliharaan);
        cmbPemeliharaan.setBounds(40, 460, 80, 24);

        cmbLantai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbLantai.setName("cmbLantai"); // NOI18N
        cmbLantai.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbLantai);
        cmbLantai.setBounds(460, 100, 80, 24);

        cmbRendah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya", " " }));
        cmbRendah.setName("cmbRendah"); // NOI18N
        cmbRendah.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbRendah);
        cmbRendah.setBounds(460, 190, 80, 24);

        cmbRusak.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya", " " }));
        cmbRusak.setName("cmbRusak"); // NOI18N
        cmbRusak.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbRusak);
        cmbRusak.setBounds(460, 280, 80, 24);

        jLabel287.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel287.setText("7. Menjaga posisi lebih rendah dari pada kandung kemih, hindari irigasi rutin, perawatan meatus");
        jLabel287.setName("jLabel287"); // NOI18N
        FormInput8.add(jLabel287);
        jLabel287.setBounds(440, 170, 460, 20);

        jLabel288.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel288.setText("Lainnya :");
        jLabel288.setName("jLabel288"); // NOI18N
        FormInput8.add(jLabel288);
        jLabel288.setBounds(460, 220, 60, 20);

        LainRendah.setFocusTraversalPolicyProvider(true);
        LainRendah.setName("LainRendah"); // NOI18N
        LainRendah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainRendahActionPerformed(evt);
            }
        });
        FormInput8.add(LainRendah);
        LainRendah.setBounds(510, 220, 200, 23);

        jLabel289.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel289.setText("8. Jika kateter rusak atau bocor lakukan perbaikan dgn teknik aseptik");
        jLabel289.setName("jLabel289"); // NOI18N
        FormInput8.add(jLabel289);
        jLabel289.setBounds(440, 260, 460, 20);

        jLabel290.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel290.setText("Lainnya :");
        jLabel290.setName("jLabel290"); // NOI18N
        FormInput8.add(jLabel290);
        jLabel290.setBounds(460, 310, 60, 20);

        LainRusak.setFocusTraversalPolicyProvider(true);
        LainRusak.setName("LainRusak"); // NOI18N
        LainRusak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainRusakActionPerformed(evt);
            }
        });
        FormInput8.add(LainRusak);
        LainRusak.setBounds(510, 310, 200, 23);

        jLabel291.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel291.setText("9. Melepas kateter segera setelah tidak indikasi/setelah bladder training");
        jLabel291.setName("jLabel291"); // NOI18N
        FormInput8.add(jLabel291);
        jLabel291.setBounds(440, 350, 460, 20);

        cmbMelepas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbMelepas.setName("cmbMelepas"); // NOI18N
        cmbMelepas.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbMelepas);
        cmbMelepas.setBounds(460, 370, 80, 24);

        jLabel292.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel292.setText("Lainnya :");
        jLabel292.setName("jLabel292"); // NOI18N
        FormInput8.add(jLabel292);
        jLabel292.setBounds(460, 400, 60, 20);

        LainMelepas.setFocusTraversalPolicyProvider(true);
        LainMelepas.setName("LainMelepas"); // NOI18N
        LainMelepas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainMelepasActionPerformed(evt);
            }
        });
        FormInput8.add(LainMelepas);
        LainMelepas.setBounds(510, 400, 200, 23);

        KdAuditor.setEditable(false);
        KdAuditor.setName("KdAuditor"); // NOI18N
        KdAuditor.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditorKeyPressed(evt);
            }
        });
        FormInput8.add(KdAuditor);
        KdAuditor.setBounds(450, 450, 100, 23);

        NmAuditor.setEditable(false);
        NmAuditor.setName("NmAuditor"); // NOI18N
        NmAuditor.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput8.add(NmAuditor);
        NmAuditor.setBounds(550, 450, 210, 23);

        BtnAuditor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAuditor.setMnemonic('2');
        BtnAuditor.setToolTipText("Alt+2");
        BtnAuditor.setName("BtnAuditor"); // NOI18N
        BtnAuditor.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAuditor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAuditorActionPerformed(evt);
            }
        });
        BtnAuditor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAuditorKeyPressed(evt);
            }
        });
        FormInput8.add(BtnAuditor);
        BtnAuditor.setBounds(760, 450, 28, 23);

        jLabel293.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel293.setText("5. Pemeliharaan  kateter dengan mempertahankan kesterilan drainase tertutup");
        jLabel293.setName("jLabel293"); // NOI18N
        FormInput8.add(jLabel293);
        jLabel293.setBounds(20, 440, 390, 20);

        jLabel294.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel294.setText("NAMA PJ RUANGAN");
        jLabel294.setName("jLabel294"); // NOI18N
        FormInput8.add(jLabel294);
        jLabel294.setBounds(440, 480, 110, 20);

        KdPJR.setEditable(false);
        KdPJR.setName("KdPJR"); // NOI18N
        KdPJR.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJRKeyPressed(evt);
            }
        });
        FormInput8.add(KdPJR);
        KdPJR.setBounds(450, 500, 100, 23);

        NmPJR.setEditable(false);
        NmPJR.setName("NmPJR"); // NOI18N
        NmPJR.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput8.add(NmPJR);
        NmPJR.setBounds(550, 500, 210, 23);

        BtnPJR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPJR.setMnemonic('2');
        BtnPJR.setToolTipText("Alt+2");
        BtnPJR.setName("BtnPJR"); // NOI18N
        BtnPJR.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPJR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPJRActionPerformed(evt);
            }
        });
        BtnPJR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPJRKeyPressed(evt);
            }
        });
        FormInput8.add(BtnPJR);
        BtnPJR.setBounds(760, 500, 28, 23);

        scrollInput5.setViewportView(FormInput8);

        PanelInput6.add(scrollInput5, java.awt.BorderLayout.CENTER);

        ChkInputISK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputISK.setMnemonic('M');
        ChkInputISK.setText(".: Input Data");
        ChkInputISK.setBorderPainted(true);
        ChkInputISK.setBorderPaintedFlat(true);
        ChkInputISK.setFocusable(false);
        ChkInputISK.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInputISK.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInputISK.setName("ChkInputISK"); // NOI18N
        ChkInputISK.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInputISK.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputISK.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputISK.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputISK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputISKActionPerformed(evt);
            }
        });
        PanelInput6.add(ChkInputISK, java.awt.BorderLayout.PAGE_END);

        internalFrame7.add(PanelInput6, java.awt.BorderLayout.PAGE_START);

        ScrollISK.setName("ScrollISK"); // NOI18N
        ScrollISK.setOpaque(true);

        tbISK.setAutoCreateRowSorter(true);
        tbISK.setComponentPopupMenu(jPopupMenu1);
        tbISK.setName("tbISK"); // NOI18N
        tbISK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbISKMouseClicked(evt);
            }
        });
        tbISK.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbISKKeyPressed(evt);
            }
        });
        ScrollISK.setViewportView(tbISK);

        internalFrame7.add(ScrollISK, java.awt.BorderLayout.CENTER);

        ISK.add(internalFrame7, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Bundle ISK", ISK);

        IDO.setBackground(new java.awt.Color(235, 255, 235));
        IDO.setBorder(null);
        IDO.setName("Bundle IDO"); // NOI18N
        IDO.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame8.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Monitoring Kepatuhan Bundle IDO ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame8.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame8.setName("internalFrame8"); // NOI18N
        internalFrame8.setLayout(new java.awt.BorderLayout(1, 1));

        PanelInput7.setName("PanelInput7"); // NOI18N
        PanelInput7.setOpaque(false);
        PanelInput7.setPreferredSize(new java.awt.Dimension(192, 456));
        PanelInput7.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput6.setName("scrollInput6"); // NOI18N
        scrollInput6.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput10.setBackground(new java.awt.Color(250, 255, 245));
        FormInput10.setBorder(null);
        FormInput10.setName("FormInput10"); // NOI18N
        FormInput10.setPreferredSize(new java.awt.Dimension(100, 860));
        FormInput10.setLayout(null);

        FormInput11.setName("FormInput11"); // NOI18N
        FormInput11.setPreferredSize(new java.awt.Dimension(100, 100));
        FormInput11.setLayout(null);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput11.add(jLabel10);
        jLabel10.setBounds(0, 10, 80, 23);

        TNoRw2.setEditable(false);
        TNoRw2.setHighlighter(null);
        TNoRw2.setName("TNoRw2"); // NOI18N
        TNoRw2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRw2KeyPressed(evt);
            }
        });
        FormInput11.add(TNoRw2);
        TNoRw2.setBounds(84, 10, 136, 23);

        TNoRM2.setEditable(false);
        TNoRM2.setHighlighter(null);
        TNoRM2.setName("TNoRM2"); // NOI18N
        TNoRM2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRM2KeyPressed(evt);
            }
        });
        FormInput11.add(TNoRM2);
        TNoRM2.setBounds(222, 10, 112, 23);

        TPasien2.setEditable(false);
        TPasien2.setHighlighter(null);
        TPasien2.setName("TPasien2"); // NOI18N
        TPasien2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasien2KeyPressed(evt);
            }
        });
        FormInput11.add(TPasien2);
        TPasien2.setBounds(336, 10, 285, 23);

        jLabel11.setText("Tgl.Lahir :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput11.add(jLabel11);
        jLabel11.setBounds(625, 10, 60, 23);

        TglLahir2.setHighlighter(null);
        TglLahir2.setName("TglLahir2"); // NOI18N
        FormInput11.add(TglLahir2);
        TglLahir2.setBounds(689, 10, 100, 23);

        label15.setText("Petugas :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput11.add(label15);
        label15.setBounds(10, 40, 70, 23);

        KdPetugas1.setEditable(false);
        KdPetugas1.setName("KdPetugas1"); // NOI18N
        KdPetugas1.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugas1KeyPressed(evt);
            }
        });
        FormInput11.add(KdPetugas1);
        KdPetugas1.setBounds(84, 40, 100, 23);

        NmPetugas1.setEditable(false);
        NmPetugas1.setName("NmPetugas1"); // NOI18N
        NmPetugas1.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput11.add(NmPetugas1);
        NmPetugas1.setBounds(186, 40, 180, 23);

        BtnPetugas1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas1.setMnemonic('2');
        BtnPetugas1.setToolTipText("Alt+2");
        BtnPetugas1.setName("BtnPetugas1"); // NOI18N
        BtnPetugas1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugas1ActionPerformed(evt);
            }
        });
        BtnPetugas1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugas1KeyPressed(evt);
            }
        });
        FormInput11.add(BtnPetugas1);
        BtnPetugas1.setBounds(366, 40, 28, 23);

        label21.setText("Tanggal :");
        label21.setName("label21"); // NOI18N
        label21.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput11.add(label21);
        label21.setBounds(400, 40, 52, 23);

        Tanggal1.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "24-02-2025" }));
        Tanggal1.setDisplayFormat("dd-MM-yyyy");
        Tanggal1.setName("Tanggal1"); // NOI18N
        Tanggal1.setOpaque(false);
        Tanggal1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Tanggal1ActionPerformed(evt);
            }
        });
        Tanggal1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal1KeyPressed(evt);
            }
        });
        FormInput11.add(Tanggal1);
        Tanggal1.setBounds(460, 40, 90, 23);

        Jam1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam1.setName("Jam1"); // NOI18N
        Jam1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jam1ActionPerformed(evt);
            }
        });
        Jam1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Jam1KeyPressed(evt);
            }
        });
        FormInput11.add(Jam1);
        Jam1.setBounds(560, 40, 62, 23);

        Menit1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit1.setName("Menit1"); // NOI18N
        Menit1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menit1KeyPressed(evt);
            }
        });
        FormInput11.add(Menit1);
        Menit1.setBounds(620, 40, 62, 23);

        Detik1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik1.setName("Detik1"); // NOI18N
        Detik1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Detik1KeyPressed(evt);
            }
        });
        FormInput11.add(Detik1);
        Detik1.setBounds(690, 40, 62, 23);

        ChkKejadian1.setBorder(null);
        ChkKejadian1.setSelected(true);
        ChkKejadian1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian1.setName("ChkKejadian1"); // NOI18N
        FormInput11.add(ChkKejadian1);
        ChkKejadian1.setBounds(750, 40, 23, 23);

        FormInput10.add(FormInput11);
        FormInput11.setBounds(0, 0, 1060, 80);

        jLabel313.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel313.setText("2. Memberikan antibiotik profilaksis di IBS");
        jLabel313.setName("jLabel313"); // NOI18N
        FormInput10.add(jLabel313);
        jLabel313.setBounds(20, 190, 290, 20);

        LainIBS.setFocusTraversalPolicyProvider(true);
        LainIBS.setName("LainIBS"); // NOI18N
        LainIBS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainIBSActionPerformed(evt);
            }
        });
        FormInput10.add(LainIBS);
        LainIBS.setBounds(90, 240, 200, 23);

        jLabel314.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel314.setText("Lainnya :");
        jLabel314.setName("jLabel314"); // NOI18N
        FormInput10.add(jLabel314);
        jLabel314.setBounds(40, 240, 60, 20);

        jLabel315.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel315.setText("3. Menjaga kadar gula darah normal");
        jLabel315.setName("jLabel315"); // NOI18N
        FormInput10.add(jLabel315);
        jLabel315.setBounds(20, 270, 320, 20);

        LainGula.setFocusTraversalPolicyProvider(true);
        LainGula.setName("LainGula"); // NOI18N
        LainGula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainGulaActionPerformed(evt);
            }
        });
        FormInput10.add(LainGula);
        LainGula.setBounds(90, 320, 200, 23);

        jLabel316.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel316.setText("Lainnya :");
        jLabel316.setName("jLabel316"); // NOI18N
        FormInput10.add(jLabel316);
        jLabel316.setBounds(40, 320, 60, 20);

        jLabel317.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel317.setText("4. Kadar Gula Darah Pasien");
        jLabel317.setName("jLabel317"); // NOI18N
        FormInput10.add(jLabel317);
        jLabel317.setBounds(20, 350, 300, 20);

        KadarGula.setFocusTraversalPolicyProvider(true);
        KadarGula.setName("KadarGula"); // NOI18N
        KadarGula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KadarGulaActionPerformed(evt);
            }
        });
        FormInput10.add(KadarGula);
        KadarGula.setBounds(40, 370, 60, 23);

        jLabel319.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel319.setText("5. Mandi sore dan pagi hari dengan cairan antiseptic");
        jLabel319.setName("jLabel319"); // NOI18N
        FormInput10.add(jLabel319);
        jLabel319.setBounds(20, 400, 330, 20);

        LainMandi.setFocusTraversalPolicyProvider(true);
        LainMandi.setName("LainMandi"); // NOI18N
        LainMandi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainMandiActionPerformed(evt);
            }
        });
        FormInput10.add(LainMandi);
        LainMandi.setBounds(90, 450, 200, 23);

        jLabel320.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel320.setText("Lainnya :");
        jLabel320.setName("jLabel320"); // NOI18N
        FormInput10.add(jLabel320);
        jLabel320.setBounds(40, 450, 60, 20);

        jLabel321.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel321.setText("1. Melakukan Cuci tangan bedah");
        jLabel321.setName("jLabel321"); // NOI18N
        FormInput10.add(jLabel321);
        jLabel321.setBounds(420, 110, 340, 20);

        jLabel295.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel295.setText("BUNDLE POST OPERASI");
        jLabel295.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel295.setName("jLabel295"); // NOI18N
        FormInput10.add(jLabel295);
        jLabel295.setBounds(20, 490, 340, 20);

        jLabel296.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel296.setText("Lainnya :");
        jLabel296.setName("jLabel296"); // NOI18N
        FormInput10.add(jLabel296);
        jLabel296.setBounds(40, 160, 60, 20);

        LainRambut.setFocusTraversalPolicyProvider(true);
        LainRambut.setName("LainRambut"); // NOI18N
        LainRambut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainRambutActionPerformed(evt);
            }
        });
        FormInput10.add(LainRambut);
        LainRambut.setBounds(90, 160, 200, 23);

        jLabel297.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel297.setText("1. Menghindari pencukuran rambut/sesuai kebutuhan dengan clipper");
        jLabel297.setName("jLabel297"); // NOI18N
        FormInput10.add(jLabel297);
        jLabel297.setBounds(20, 110, 340, 20);

        cmbCuci.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbCuci.setName("cmbCuci"); // NOI18N
        cmbCuci.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbCuci);
        cmbCuci.setBounds(440, 130, 80, 24);

        cmbIBS.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbIBS.setName("cmbIBS"); // NOI18N
        cmbIBS.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbIBS);
        cmbIBS.setBounds(40, 210, 80, 24);

        cmbMandi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbMandi.setName("cmbMandi"); // NOI18N
        cmbMandi.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbMandi);
        cmbMandi.setBounds(40, 420, 80, 24);

        cmbGula.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbGula.setName("cmbGula"); // NOI18N
        cmbGula.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbGula);
        cmbGula.setBounds(40, 290, 80, 24);

        jLabel298.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel298.setText("BUNDLE PRE OPERASI");
        jLabel298.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel298.setName("jLabel298"); // NOI18N
        FormInput10.add(jLabel298);
        jLabel298.setBounds(20, 90, 340, 20);

        cmbRambut.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbRambut.setName("cmbRambut"); // NOI18N
        cmbRambut.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbRambut);
        cmbRambut.setBounds(40, 130, 80, 24);

        jLabel299.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel299.setText("Lainnya :");
        jLabel299.setName("jLabel299"); // NOI18N
        FormInput10.add(jLabel299);
        jLabel299.setBounds(440, 160, 60, 20);

        LainCuci.setFocusTraversalPolicyProvider(true);
        LainCuci.setName("LainCuci"); // NOI18N
        LainCuci.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainCuciActionPerformed(evt);
            }
        });
        FormInput10.add(LainCuci);
        LainCuci.setBounds(490, 160, 200, 23);

        jLabel318.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel318.setText("2. Alat yang digunakan dalam kondisi steril");
        jLabel318.setName("jLabel318"); // NOI18N
        FormInput10.add(jLabel318);
        jLabel318.setBounds(420, 190, 290, 20);

        LainSteril.setFocusTraversalPolicyProvider(true);
        LainSteril.setName("LainSteril"); // NOI18N
        LainSteril.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainSterilActionPerformed(evt);
            }
        });
        FormInput10.add(LainSteril);
        LainSteril.setBounds(490, 240, 200, 23);

        jLabel359.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel359.setText("Lainnya :");
        jLabel359.setName("jLabel359"); // NOI18N
        FormInput10.add(jLabel359);
        jLabel359.setBounds(440, 240, 60, 20);

        cmbSteril.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbSteril.setName("cmbSteril"); // NOI18N
        cmbSteril.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbSteril);
        cmbSteril.setBounds(440, 210, 80, 24);

        jLabel360.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel360.setText("3. Memberikan antiseptic skin prep");
        jLabel360.setName("jLabel360"); // NOI18N
        FormInput10.add(jLabel360);
        jLabel360.setBounds(420, 270, 290, 20);

        LainSkin.setFocusTraversalPolicyProvider(true);
        LainSkin.setName("LainSkin"); // NOI18N
        LainSkin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainSkinActionPerformed(evt);
            }
        });
        FormInput10.add(LainSkin);
        LainSkin.setBounds(490, 320, 200, 23);

        jLabel361.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel361.setText("Lainnya :");
        jLabel361.setName("jLabel361"); // NOI18N
        FormInput10.add(jLabel361);
        jLabel361.setBounds(440, 320, 60, 20);

        cmbSkin.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbSkin.setName("cmbSkin"); // NOI18N
        cmbSkin.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbSkin);
        cmbSkin.setBounds(440, 290, 80, 24);

        jLabel362.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel362.setText("4. Membatasi jumlah personil yang masuki di kamar bedah");
        jLabel362.setName("jLabel362"); // NOI18N
        FormInput10.add(jLabel362);
        jLabel362.setBounds(430, 350, 290, 20);

        LainPersonil.setFocusTraversalPolicyProvider(true);
        LainPersonil.setName("LainPersonil"); // NOI18N
        LainPersonil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainPersonilActionPerformed(evt);
            }
        });
        FormInput10.add(LainPersonil);
        LainPersonil.setBounds(490, 400, 200, 23);

        jLabel363.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel363.setText("Lainnya :");
        jLabel363.setName("jLabel363"); // NOI18N
        FormInput10.add(jLabel363);
        jLabel363.setBounds(440, 400, 60, 20);

        cmbPersonil.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbPersonil.setName("cmbPersonil"); // NOI18N
        cmbPersonil.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbPersonil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbPersonilActionPerformed(evt);
            }
        });
        FormInput10.add(cmbPersonil);
        cmbPersonil.setBounds(440, 370, 80, 24);

        jLabel364.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel364.setText("1. Luka ditutup 24-48 jam, kecuali rembes/infeksi");
        jLabel364.setName("jLabel364"); // NOI18N
        FormInput10.add(jLabel364);
        jLabel364.setBounds(20, 510, 290, 20);

        LainLuka.setFocusTraversalPolicyProvider(true);
        LainLuka.setName("LainLuka"); // NOI18N
        LainLuka.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainLukaActionPerformed(evt);
            }
        });
        FormInput10.add(LainLuka);
        LainLuka.setBounds(90, 560, 200, 23);

        jLabel365.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel365.setText("Lainnya :");
        jLabel365.setName("jLabel365"); // NOI18N
        FormInput10.add(jLabel365);
        jLabel365.setBounds(40, 560, 60, 20);

        cmbLuka.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbLuka.setName("cmbLuka"); // NOI18N
        cmbLuka.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbLuka.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbLukaActionPerformed(evt);
            }
        });
        FormInput10.add(cmbLuka);
        cmbLuka.setBounds(40, 530, 80, 24);

        jLabel300.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel300.setText("BUNDLE INTRA OPERASI");
        jLabel300.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel300.setName("jLabel300"); // NOI18N
        FormInput10.add(jLabel300);
        jLabel300.setBounds(420, 90, 340, 20);

        jLabel366.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel366.setText("2. Merawat luka dengan steril menggunakan NaCl 0,9%");
        jLabel366.setName("jLabel366"); // NOI18N
        FormInput10.add(jLabel366);
        jLabel366.setBounds(20, 590, 290, 20);

        LainNacl.setFocusTraversalPolicyProvider(true);
        LainNacl.setName("LainNacl"); // NOI18N
        LainNacl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainNaclActionPerformed(evt);
            }
        });
        FormInput10.add(LainNacl);
        LainNacl.setBounds(90, 640, 200, 23);

        jLabel367.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel367.setText("Lainnya :");
        jLabel367.setName("jLabel367"); // NOI18N
        FormInput10.add(jLabel367);
        jLabel367.setBounds(40, 640, 60, 20);

        cmbNacl.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbNacl.setName("cmbNacl"); // NOI18N
        cmbNacl.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbNacl);
        cmbNacl.setBounds(40, 610, 80, 24);

        jLabel368.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel368.setText("3. Memberikan nutrisi/cairan sesuai kebutuhan");
        jLabel368.setName("jLabel368"); // NOI18N
        FormInput10.add(jLabel368);
        jLabel368.setBounds(20, 670, 290, 20);

        LainNutrisi.setFocusTraversalPolicyProvider(true);
        LainNutrisi.setName("LainNutrisi"); // NOI18N
        LainNutrisi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainNutrisiActionPerformed(evt);
            }
        });
        FormInput10.add(LainNutrisi);
        LainNutrisi.setBounds(90, 720, 200, 23);

        jLabel369.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel369.setText("Lainnya :");
        jLabel369.setName("jLabel369"); // NOI18N
        FormInput10.add(jLabel369);
        jLabel369.setBounds(40, 720, 60, 20);

        cmbNutrisi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbNutrisi.setName("cmbNutrisi"); // NOI18N
        cmbNutrisi.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbNutrisi);
        cmbNutrisi.setBounds(40, 690, 80, 24);

        jLabel370.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel370.setText("4. Memberikan pendidikan kesehatan kepada pasien");
        jLabel370.setName("jLabel370"); // NOI18N
        FormInput10.add(jLabel370);
        jLabel370.setBounds(20, 750, 290, 20);

        LainPendidikan.setFocusTraversalPolicyProvider(true);
        LainPendidikan.setName("LainPendidikan"); // NOI18N
        LainPendidikan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainPendidikanActionPerformed(evt);
            }
        });
        FormInput10.add(LainPendidikan);
        LainPendidikan.setBounds(90, 800, 200, 23);

        jLabel371.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel371.setText("Lainnya :");
        jLabel371.setName("jLabel371"); // NOI18N
        FormInput10.add(jLabel371);
        jLabel371.setBounds(40, 800, 60, 20);

        cmbPendidikan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbPendidikan.setName("cmbPendidikan"); // NOI18N
        cmbPendidikan.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput10.add(cmbPendidikan);
        cmbPendidikan.setBounds(40, 770, 80, 24);

        jLabel301.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel301.setText("NAMA AUDITOR");
        jLabel301.setName("jLabel301"); // NOI18N
        FormInput10.add(jLabel301);
        jLabel301.setBounds(430, 440, 110, 20);

        KdAuditor1.setEditable(false);
        KdAuditor1.setName("KdAuditor1"); // NOI18N
        KdAuditor1.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditor1KeyPressed(evt);
            }
        });
        FormInput10.add(KdAuditor1);
        KdAuditor1.setBounds(440, 460, 100, 23);

        NmAuditor1.setEditable(false);
        NmAuditor1.setName("NmAuditor1"); // NOI18N
        NmAuditor1.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput10.add(NmAuditor1);
        NmAuditor1.setBounds(540, 460, 210, 23);

        BtnAuditor1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAuditor1.setMnemonic('2');
        BtnAuditor1.setToolTipText("Alt+2");
        BtnAuditor1.setName("BtnAuditor1"); // NOI18N
        BtnAuditor1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAuditor1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAuditor1ActionPerformed(evt);
            }
        });
        BtnAuditor1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAuditor1KeyPressed(evt);
            }
        });
        FormInput10.add(BtnAuditor1);
        BtnAuditor1.setBounds(750, 460, 28, 23);

        jLabel302.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel302.setText("NAMA PJ RUANGAN");
        jLabel302.setName("jLabel302"); // NOI18N
        FormInput10.add(jLabel302);
        jLabel302.setBounds(430, 490, 110, 20);

        KdPJR1.setEditable(false);
        KdPJR1.setName("KdPJR1"); // NOI18N
        KdPJR1.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR1KeyPressed(evt);
            }
        });
        FormInput10.add(KdPJR1);
        KdPJR1.setBounds(440, 510, 100, 23);

        NmPJR1.setEditable(false);
        NmPJR1.setName("NmPJR1"); // NOI18N
        NmPJR1.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput10.add(NmPJR1);
        NmPJR1.setBounds(540, 510, 210, 23);

        BtnPJR1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPJR1.setMnemonic('2');
        BtnPJR1.setToolTipText("Alt+2");
        BtnPJR1.setName("BtnPJR1"); // NOI18N
        BtnPJR1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPJR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPJR1ActionPerformed(evt);
            }
        });
        BtnPJR1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPJR1KeyPressed(evt);
            }
        });
        FormInput10.add(BtnPJR1);
        BtnPJR1.setBounds(750, 510, 28, 23);

        scrollInput6.setViewportView(FormInput10);

        PanelInput7.add(scrollInput6, java.awt.BorderLayout.CENTER);

        ChkInputIDO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputIDO.setMnemonic('M');
        ChkInputIDO.setText(".: Input Data");
        ChkInputIDO.setBorderPainted(true);
        ChkInputIDO.setBorderPaintedFlat(true);
        ChkInputIDO.setFocusable(false);
        ChkInputIDO.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInputIDO.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInputIDO.setName("ChkInputIDO"); // NOI18N
        ChkInputIDO.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInputIDO.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputIDO.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputIDO.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputIDO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputIDOActionPerformed(evt);
            }
        });
        PanelInput7.add(ChkInputIDO, java.awt.BorderLayout.PAGE_END);

        internalFrame8.add(PanelInput7, java.awt.BorderLayout.PAGE_START);

        ScrollDO.setName("ScrollDO"); // NOI18N
        ScrollDO.setOpaque(true);

        tbIDO.setAutoCreateRowSorter(true);
        tbIDO.setComponentPopupMenu(jPopupMenu2);
        tbIDO.setName("tbIDO"); // NOI18N
        tbIDO.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbIDOMouseClicked(evt);
            }
        });
        tbIDO.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbIDOKeyPressed(evt);
            }
        });
        ScrollDO.setViewportView(tbIDO);

        internalFrame8.add(ScrollDO, java.awt.BorderLayout.CENTER);

        IDO.add(internalFrame8, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Bundle IDO", IDO);

        VAP.setBackground(new java.awt.Color(235, 255, 235));
        VAP.setBorder(null);
        VAP.setName("Bundle VAP"); // NOI18N
        VAP.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame9.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Monitoring Kepatuhan Bundle VAP ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame9.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame9.setName("internalFrame9"); // NOI18N
        internalFrame9.setLayout(new java.awt.BorderLayout(1, 1));

        PanelInput8.setName("PanelInput8"); // NOI18N
        PanelInput8.setOpaque(false);
        PanelInput8.setPreferredSize(new java.awt.Dimension(192, 456));
        PanelInput8.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput7.setName("scrollInput7"); // NOI18N
        scrollInput7.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput12.setBackground(new java.awt.Color(250, 255, 245));
        FormInput12.setBorder(null);
        FormInput12.setName("FormInput12"); // NOI18N
        FormInput12.setPreferredSize(new java.awt.Dimension(100, 790));
        FormInput12.setLayout(null);

        FormInput13.setName("FormInput13"); // NOI18N
        FormInput13.setPreferredSize(new java.awt.Dimension(100, 100));
        FormInput13.setLayout(null);

        jLabel12.setText("No.Rawat :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput13.add(jLabel12);
        jLabel12.setBounds(0, 10, 80, 23);

        TNoRw3.setEditable(false);
        TNoRw3.setHighlighter(null);
        TNoRw3.setName("TNoRw3"); // NOI18N
        TNoRw3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRw3KeyPressed(evt);
            }
        });
        FormInput13.add(TNoRw3);
        TNoRw3.setBounds(84, 10, 136, 23);

        TNoRM3.setEditable(false);
        TNoRM3.setHighlighter(null);
        TNoRM3.setName("TNoRM3"); // NOI18N
        TNoRM3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRM3KeyPressed(evt);
            }
        });
        FormInput13.add(TNoRM3);
        TNoRM3.setBounds(222, 10, 112, 23);

        TPasien3.setEditable(false);
        TPasien3.setHighlighter(null);
        TPasien3.setName("TPasien3"); // NOI18N
        TPasien3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasien3KeyPressed(evt);
            }
        });
        FormInput13.add(TPasien3);
        TPasien3.setBounds(336, 10, 285, 23);

        jLabel13.setText("Tgl.Lahir :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput13.add(jLabel13);
        jLabel13.setBounds(625, 10, 60, 23);

        TglLahir3.setHighlighter(null);
        TglLahir3.setName("TglLahir3"); // NOI18N
        FormInput13.add(TglLahir3);
        TglLahir3.setBounds(689, 10, 100, 23);

        label16.setText("Petugas :");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput13.add(label16);
        label16.setBounds(10, 40, 70, 23);

        KdPetugas2.setEditable(false);
        KdPetugas2.setName("KdPetugas2"); // NOI18N
        KdPetugas2.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugas2KeyPressed(evt);
            }
        });
        FormInput13.add(KdPetugas2);
        KdPetugas2.setBounds(84, 40, 100, 23);

        NmPetugas2.setEditable(false);
        NmPetugas2.setName("NmPetugas2"); // NOI18N
        NmPetugas2.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput13.add(NmPetugas2);
        NmPetugas2.setBounds(186, 40, 180, 23);

        BtnPetugas2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas2.setMnemonic('2');
        BtnPetugas2.setToolTipText("Alt+2");
        BtnPetugas2.setName("BtnPetugas2"); // NOI18N
        BtnPetugas2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugas2ActionPerformed(evt);
            }
        });
        BtnPetugas2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugas2KeyPressed(evt);
            }
        });
        FormInput13.add(BtnPetugas2);
        BtnPetugas2.setBounds(366, 40, 28, 23);

        label22.setText("Tanggal :");
        label22.setName("label22"); // NOI18N
        label22.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput13.add(label22);
        label22.setBounds(400, 40, 52, 23);

        Tanggal2.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "24-02-2025" }));
        Tanggal2.setDisplayFormat("dd-MM-yyyy");
        Tanggal2.setName("Tanggal2"); // NOI18N
        Tanggal2.setOpaque(false);
        Tanggal2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Tanggal2ActionPerformed(evt);
            }
        });
        Tanggal2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal2KeyPressed(evt);
            }
        });
        FormInput13.add(Tanggal2);
        Tanggal2.setBounds(460, 40, 90, 23);

        Jam2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam2.setName("Jam2"); // NOI18N
        Jam2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jam2ActionPerformed(evt);
            }
        });
        Jam2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Jam2KeyPressed(evt);
            }
        });
        FormInput13.add(Jam2);
        Jam2.setBounds(560, 40, 62, 23);

        Menit2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit2.setName("Menit2"); // NOI18N
        Menit2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menit2KeyPressed(evt);
            }
        });
        FormInput13.add(Menit2);
        Menit2.setBounds(620, 40, 62, 23);

        Detik2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik2.setName("Detik2"); // NOI18N
        Detik2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Detik2KeyPressed(evt);
            }
        });
        FormInput13.add(Detik2);
        Detik2.setBounds(690, 40, 62, 23);

        ChkKejadian2.setBorder(null);
        ChkKejadian2.setSelected(true);
        ChkKejadian2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian2.setName("ChkKejadian2"); // NOI18N
        FormInput13.add(ChkKejadian2);
        ChkKejadian2.setBounds(750, 40, 23, 23);

        FormInput12.add(FormInput13);
        FormInput13.setBounds(0, 0, 1060, 70);

        jLabel303.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel303.setText("1. Hand hygiene Pada 5 Moment");
        jLabel303.setName("jLabel303"); // NOI18N
        FormInput12.add(jLabel303);
        jLabel303.setBounds(20, 90, 290, 20);

        cmbHand1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbHand1.setName("cmbHand1"); // NOI18N
        cmbHand1.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbHand1);
        cmbHand1.setBounds(40, 110, 80, 24);

        jLabel304.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel304.setText("Lainnya :");
        jLabel304.setName("jLabel304"); // NOI18N
        FormInput12.add(jLabel304);
        jLabel304.setBounds(40, 140, 60, 20);

        LainHand1.setFocusTraversalPolicyProvider(true);
        LainHand1.setName("LainHand1"); // NOI18N
        LainHand1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainHand1ActionPerformed(evt);
            }
        });
        FormInput12.add(LainHand1);
        LainHand1.setBounds(90, 140, 200, 23);

        jLabel305.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel305.setText("2. Posisikan tempat tidur 30-45 bila tidak ada kontraindikasi");
        jLabel305.setName("jLabel305"); // NOI18N
        FormInput12.add(jLabel305);
        jLabel305.setBounds(20, 170, 290, 20);

        cmbBed.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbBed.setName("cmbBed"); // NOI18N
        cmbBed.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbBed);
        cmbBed.setBounds(40, 190, 80, 24);

        jLabel306.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel306.setText("Lainnya :");
        jLabel306.setName("jLabel306"); // NOI18N
        FormInput12.add(jLabel306);
        jLabel306.setBounds(40, 220, 60, 20);

        LainBed.setFocusTraversalPolicyProvider(true);
        LainBed.setName("LainBed"); // NOI18N
        LainBed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainBedActionPerformed(evt);
            }
        });
        FormInput12.add(LainBed);
        LainBed.setBounds(90, 220, 200, 23);

        jLabel307.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel307.setText("3. Oral Hygiene setiap 2-4 jam dengan antispetik & gosok gigi setiap 12 jam");
        jLabel307.setName("jLabel307"); // NOI18N
        FormInput12.add(jLabel307);
        jLabel307.setBounds(20, 250, 370, 20);

        cmbOral.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbOral.setName("cmbOral"); // NOI18N
        cmbOral.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbOral);
        cmbOral.setBounds(40, 270, 80, 24);

        jLabel308.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel308.setText("Lainnya :");
        jLabel308.setName("jLabel308"); // NOI18N
        FormInput12.add(jLabel308);
        jLabel308.setBounds(40, 300, 60, 20);

        LainOral.setFocusTraversalPolicyProvider(true);
        LainOral.setName("LainOral"); // NOI18N
        LainOral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainOralActionPerformed(evt);
            }
        });
        FormInput12.add(LainOral);
        LainOral.setBounds(90, 300, 200, 23);

        jLabel309.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel309.setText("1. Suctioning bila dibutuhkan");
        jLabel309.setName("jLabel309"); // NOI18N
        FormInput12.add(jLabel309);
        jLabel309.setBounds(30, 360, 290, 20);

        cmbSuction.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbSuction.setName("cmbSuction"); // NOI18N
        cmbSuction.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbSuction);
        cmbSuction.setBounds(50, 380, 80, 24);

        jLabel310.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel310.setText("Lainnya :");
        jLabel310.setName("jLabel310"); // NOI18N
        FormInput12.add(jLabel310);
        jLabel310.setBounds(50, 410, 60, 20);

        LainSuction.setFocusTraversalPolicyProvider(true);
        LainSuction.setName("LainSuction"); // NOI18N
        LainSuction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainSuctionActionPerformed(evt);
            }
        });
        FormInput12.add(LainSuction);
        LainSuction.setBounds(100, 410, 200, 23);

        jLabel311.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel311.setText("3. Gunakan kateter suction sekali pakai");
        jLabel311.setName("jLabel311"); // NOI18N
        FormInput12.add(jLabel311);
        jLabel311.setBounds(30, 520, 290, 20);

        cmbKateter.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbKateter.setName("cmbKateter"); // NOI18N
        cmbKateter.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbKateter);
        cmbKateter.setBounds(50, 540, 80, 24);

        jLabel312.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel312.setText("Lainnya :");
        jLabel312.setName("jLabel312"); // NOI18N
        FormInput12.add(jLabel312);
        jLabel312.setBounds(50, 570, 60, 20);

        LainKateter.setFocusTraversalPolicyProvider(true);
        LainKateter.setName("LainKateter"); // NOI18N
        LainKateter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainKateterActionPerformed(evt);
            }
        });
        FormInput12.add(LainKateter);
        LainKateter.setBounds(100, 570, 200, 23);

        jLabel322.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel322.setText("4. Tidak sering membuka selang/tubing ventilator");
        jLabel322.setName("jLabel322"); // NOI18N
        FormInput12.add(jLabel322);
        jLabel322.setBounds(30, 600, 290, 20);

        cmbSelang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbSelang.setName("cmbSelang"); // NOI18N
        cmbSelang.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbSelang);
        cmbSelang.setBounds(50, 620, 80, 24);

        jLabel372.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel372.setText("Lainnya :");
        jLabel372.setName("jLabel372"); // NOI18N
        FormInput12.add(jLabel372);
        jLabel372.setBounds(50, 650, 60, 20);

        LainSelang.setFocusTraversalPolicyProvider(true);
        LainSelang.setName("LainSelang"); // NOI18N
        LainSelang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainSelangActionPerformed(evt);
            }
        });
        FormInput12.add(LainSelang);
        LainSelang.setBounds(100, 650, 200, 23);

        jLabel373.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel373.setText("5. Tubing ventilator diganti bila kotor");
        jLabel373.setName("jLabel373"); // NOI18N
        FormInput12.add(jLabel373);
        jLabel373.setBounds(30, 680, 290, 20);

        cmbTubing.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbTubing.setName("cmbTubing"); // NOI18N
        cmbTubing.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbTubing);
        cmbTubing.setBounds(50, 700, 80, 24);

        jLabel374.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel374.setText("Lainnya :");
        jLabel374.setName("jLabel374"); // NOI18N
        FormInput12.add(jLabel374);
        jLabel374.setBounds(50, 730, 60, 20);

        LainTubing.setFocusTraversalPolicyProvider(true);
        LainTubing.setName("LainTubing"); // NOI18N
        LainTubing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainTubingActionPerformed(evt);
            }
        });
        FormInput12.add(LainTubing);
        LainTubing.setBounds(100, 730, 200, 23);

        jLabel375.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel375.setText("1. Kajian penggunaan obat sedasi dan dosis obat tsb");
        jLabel375.setName("jLabel375"); // NOI18N
        FormInput12.add(jLabel375);
        jLabel375.setBounds(440, 100, 290, 20);

        cmbKajian.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbKajian.setName("cmbKajian"); // NOI18N
        cmbKajian.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbKajian);
        cmbKajian.setBounds(460, 120, 80, 24);

        jLabel376.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel376.setText("Lainnya :");
        jLabel376.setName("jLabel376"); // NOI18N
        FormInput12.add(jLabel376);
        jLabel376.setBounds(460, 150, 60, 20);

        LainKajian.setFocusTraversalPolicyProvider(true);
        LainKajian.setName("LainKajian"); // NOI18N
        LainKajian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainKajianActionPerformed(evt);
            }
        });
        FormInput12.add(LainKajian);
        LainKajian.setBounds(510, 150, 200, 23);

        jLabel377.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel377.setText("5. KAJIAN HARIAN \"SEDASI DAN EXTUBASI\"");
        jLabel377.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel377.setName("jLabel377"); // NOI18N
        FormInput12.add(jLabel377);
        jLabel377.setBounds(430, 80, 340, 20);

        jLabel378.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel378.setText("2. Gunakan APD");
        jLabel378.setName("jLabel378"); // NOI18N
        FormInput12.add(jLabel378);
        jLabel378.setBounds(30, 440, 290, 20);

        cmbAPD.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbAPD.setName("cmbAPD"); // NOI18N
        cmbAPD.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbAPD);
        cmbAPD.setBounds(50, 460, 80, 24);

        jLabel379.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel379.setText("Lainnya :");
        jLabel379.setName("jLabel379"); // NOI18N
        FormInput12.add(jLabel379);
        jLabel379.setBounds(50, 490, 60, 20);

        LainAPD.setFocusTraversalPolicyProvider(true);
        LainAPD.setName("LainAPD"); // NOI18N
        LainAPD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainAPDActionPerformed(evt);
            }
        });
        FormInput12.add(LainAPD);
        LainAPD.setBounds(100, 490, 200, 23);

        jLabel380.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel380.setText("4. MANAJEMEN SEKRESI DAN TRAKEAL");
        jLabel380.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel380.setName("jLabel380"); // NOI18N
        FormInput12.add(jLabel380);
        jLabel380.setBounds(20, 340, 340, 20);

        jLabel381.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel381.setText("2. Kajian rutin akan respon pasien terhadap obat tsb");
        jLabel381.setName("jLabel381"); // NOI18N
        FormInput12.add(jLabel381);
        jLabel381.setBounds(440, 180, 290, 20);

        cmbRutin.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbRutin.setName("cmbRutin"); // NOI18N
        cmbRutin.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbRutin);
        cmbRutin.setBounds(460, 200, 80, 24);

        jLabel382.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel382.setText("Lainnya :");
        jLabel382.setName("jLabel382"); // NOI18N
        FormInput12.add(jLabel382);
        jLabel382.setBounds(460, 230, 60, 20);

        LainRutin.setFocusTraversalPolicyProvider(true);
        LainRutin.setName("LainRutin"); // NOI18N
        LainRutin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainRutinActionPerformed(evt);
            }
        });
        FormInput12.add(LainRutin);
        LainRutin.setBounds(510, 230, 200, 23);

        jLabel383.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel383.setText("6. Peptic uler disease Prophylaxis diberikan pada pasien-pasien dengan resiko tinggi");
        jLabel383.setName("jLabel383"); // NOI18N
        FormInput12.add(jLabel383);
        jLabel383.setBounds(430, 270, 410, 20);

        cmbPeptic.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbPeptic.setName("cmbPeptic"); // NOI18N
        cmbPeptic.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbPeptic);
        cmbPeptic.setBounds(450, 290, 80, 24);

        jLabel384.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel384.setText("Lainnya :");
        jLabel384.setName("jLabel384"); // NOI18N
        FormInput12.add(jLabel384);
        jLabel384.setBounds(450, 320, 60, 20);

        LainPeptic.setFocusTraversalPolicyProvider(true);
        LainPeptic.setName("LainPeptic"); // NOI18N
        LainPeptic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainPepticActionPerformed(evt);
            }
        });
        FormInput12.add(LainPeptic);
        LainPeptic.setBounds(500, 320, 200, 23);

        jLabel386.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel386.setText("7. Berikan DVT Prophylaxis");
        jLabel386.setName("jLabel386"); // NOI18N
        FormInput12.add(jLabel386);
        jLabel386.setBounds(430, 350, 290, 20);

        cmbDVT.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbDVT.setName("cmbDVT"); // NOI18N
        cmbDVT.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbDVT);
        cmbDVT.setBounds(450, 370, 80, 24);

        jLabel387.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel387.setText("Lainnya :");
        jLabel387.setName("jLabel387"); // NOI18N
        FormInput12.add(jLabel387);
        jLabel387.setBounds(450, 400, 60, 20);

        LainDVT.setFocusTraversalPolicyProvider(true);
        LainDVT.setName("LainDVT"); // NOI18N
        LainDVT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainDVTActionPerformed(evt);
            }
        });
        FormInput12.add(LainDVT);
        LainDVT.setBounds(500, 400, 200, 23);

        jLabel385.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel385.setText("NAMA AUDITOR");
        jLabel385.setName("jLabel385"); // NOI18N
        FormInput12.add(jLabel385);
        jLabel385.setBounds(430, 440, 110, 20);

        KdAuditor2.setEditable(false);
        KdAuditor2.setName("KdAuditor2"); // NOI18N
        KdAuditor2.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditor2KeyPressed(evt);
            }
        });
        FormInput12.add(KdAuditor2);
        KdAuditor2.setBounds(440, 460, 100, 23);

        NmAuditor2.setEditable(false);
        NmAuditor2.setName("NmAuditor2"); // NOI18N
        NmAuditor2.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput12.add(NmAuditor2);
        NmAuditor2.setBounds(540, 460, 210, 23);

        BtnAuditor2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAuditor2.setMnemonic('2');
        BtnAuditor2.setToolTipText("Alt+2");
        BtnAuditor2.setName("BtnAuditor2"); // NOI18N
        BtnAuditor2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAuditor2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAuditor2ActionPerformed(evt);
            }
        });
        BtnAuditor2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAuditor2KeyPressed(evt);
            }
        });
        FormInput12.add(BtnAuditor2);
        BtnAuditor2.setBounds(750, 460, 28, 23);

        jLabel388.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel388.setText("NAMA PJ RUANGAN");
        jLabel388.setName("jLabel388"); // NOI18N
        FormInput12.add(jLabel388);
        jLabel388.setBounds(430, 490, 110, 20);

        KdPJR2.setEditable(false);
        KdPJR2.setName("KdPJR2"); // NOI18N
        KdPJR2.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR2KeyPressed(evt);
            }
        });
        FormInput12.add(KdPJR2);
        KdPJR2.setBounds(440, 510, 100, 23);

        NmPJR2.setEditable(false);
        NmPJR2.setName("NmPJR2"); // NOI18N
        NmPJR2.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput12.add(NmPJR2);
        NmPJR2.setBounds(540, 510, 210, 23);

        BtnPJR2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPJR2.setMnemonic('2');
        BtnPJR2.setToolTipText("Alt+2");
        BtnPJR2.setName("BtnPJR2"); // NOI18N
        BtnPJR2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPJR2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPJR2ActionPerformed(evt);
            }
        });
        BtnPJR2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPJR2KeyPressed(evt);
            }
        });
        FormInput12.add(BtnPJR2);
        BtnPJR2.setBounds(750, 510, 28, 23);

        scrollInput7.setViewportView(FormInput12);

        PanelInput8.add(scrollInput7, java.awt.BorderLayout.CENTER);

        ChkInputVAP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputVAP.setMnemonic('M');
        ChkInputVAP.setText(".: Input Data");
        ChkInputVAP.setBorderPainted(true);
        ChkInputVAP.setBorderPaintedFlat(true);
        ChkInputVAP.setFocusable(false);
        ChkInputVAP.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInputVAP.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInputVAP.setName("ChkInputVAP"); // NOI18N
        ChkInputVAP.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInputVAP.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputVAP.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputVAP.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputVAP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputVAPActionPerformed(evt);
            }
        });
        PanelInput8.add(ChkInputVAP, java.awt.BorderLayout.PAGE_END);

        internalFrame9.add(PanelInput8, java.awt.BorderLayout.PAGE_START);

        ScrollVAP.setName("ScrollVAP"); // NOI18N
        ScrollVAP.setOpaque(true);

        tbVAP.setAutoCreateRowSorter(true);
        tbVAP.setComponentPopupMenu(jPopupMenu3);
        tbVAP.setName("tbVAP"); // NOI18N
        tbVAP.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbVAPMouseClicked(evt);
            }
        });
        tbVAP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbVAPKeyPressed(evt);
            }
        });
        ScrollVAP.setViewportView(tbVAP);

        internalFrame9.add(ScrollVAP, java.awt.BorderLayout.CENTER);

        VAP.add(internalFrame9, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Bundle VAP", VAP);

        IDAP.setBackground(new java.awt.Color(235, 255, 235));
        IDAP.setBorder(null);
        IDAP.setName("BundleIADP"); // NOI18N
        IDAP.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Monitoring Kepatuhan Bundle IADP ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame5.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame5.setName("internalFrame5"); // NOI18N
        internalFrame5.setLayout(new java.awt.BorderLayout(1, 1));

        PanelInput4.setName("PanelInput4"); // NOI18N
        PanelInput4.setOpaque(false);
        PanelInput4.setPreferredSize(new java.awt.Dimension(192, 456));
        PanelInput4.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput3.setName("scrollInput3"); // NOI18N
        scrollInput3.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput4.setBackground(new java.awt.Color(250, 255, 245));
        FormInput4.setBorder(null);
        FormInput4.setName("FormInput4"); // NOI18N
        FormInput4.setPreferredSize(new java.awt.Dimension(100, 1250));
        FormInput4.setLayout(null);

        FormInput5.setName("FormInput5"); // NOI18N
        FormInput5.setPreferredSize(new java.awt.Dimension(100, 100));
        FormInput5.setLayout(null);

        jLabel14.setText("No.Rawat :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput5.add(jLabel14);
        jLabel14.setBounds(0, 10, 80, 23);

        TNoRw4.setEditable(false);
        TNoRw4.setHighlighter(null);
        TNoRw4.setName("TNoRw4"); // NOI18N
        TNoRw4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRw4KeyPressed(evt);
            }
        });
        FormInput5.add(TNoRw4);
        TNoRw4.setBounds(84, 10, 136, 23);

        TNoRM4.setEditable(false);
        TNoRM4.setHighlighter(null);
        TNoRM4.setName("TNoRM4"); // NOI18N
        TNoRM4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRM4KeyPressed(evt);
            }
        });
        FormInput5.add(TNoRM4);
        TNoRM4.setBounds(222, 10, 112, 23);

        TPasien4.setEditable(false);
        TPasien4.setHighlighter(null);
        TPasien4.setName("TPasien4"); // NOI18N
        TPasien4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasien4KeyPressed(evt);
            }
        });
        FormInput5.add(TPasien4);
        TPasien4.setBounds(336, 10, 285, 23);

        jLabel17.setText("Tgl.Lahir :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput5.add(jLabel17);
        jLabel17.setBounds(625, 10, 60, 23);

        TglLahir4.setHighlighter(null);
        TglLahir4.setName("TglLahir4"); // NOI18N
        FormInput5.add(TglLahir4);
        TglLahir4.setBounds(689, 10, 100, 23);

        label17.setText("Petugas :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput5.add(label17);
        label17.setBounds(10, 40, 70, 23);

        KdPetugas3.setEditable(false);
        KdPetugas3.setName("KdPetugas3"); // NOI18N
        KdPetugas3.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugas3KeyPressed(evt);
            }
        });
        FormInput5.add(KdPetugas3);
        KdPetugas3.setBounds(84, 40, 100, 23);

        NmPetugas3.setEditable(false);
        NmPetugas3.setName("NmPetugas3"); // NOI18N
        NmPetugas3.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput5.add(NmPetugas3);
        NmPetugas3.setBounds(186, 40, 180, 23);

        BtnPetugas3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas3.setMnemonic('2');
        BtnPetugas3.setToolTipText("Alt+2");
        BtnPetugas3.setName("BtnPetugas3"); // NOI18N
        BtnPetugas3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugas3ActionPerformed(evt);
            }
        });
        BtnPetugas3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugas3KeyPressed(evt);
            }
        });
        FormInput5.add(BtnPetugas3);
        BtnPetugas3.setBounds(366, 40, 28, 23);

        label23.setText("Tanggal :");
        label23.setName("label23"); // NOI18N
        label23.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput5.add(label23);
        label23.setBounds(400, 40, 52, 23);

        Tanggal3.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "24-02-2025" }));
        Tanggal3.setDisplayFormat("dd-MM-yyyy");
        Tanggal3.setName("Tanggal3"); // NOI18N
        Tanggal3.setOpaque(false);
        Tanggal3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Tanggal3ActionPerformed(evt);
            }
        });
        Tanggal3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal3KeyPressed(evt);
            }
        });
        FormInput5.add(Tanggal3);
        Tanggal3.setBounds(460, 40, 90, 23);

        Jam3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam3.setName("Jam3"); // NOI18N
        Jam3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jam3ActionPerformed(evt);
            }
        });
        Jam3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Jam3KeyPressed(evt);
            }
        });
        FormInput5.add(Jam3);
        Jam3.setBounds(560, 40, 62, 23);

        Menit3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit3.setName("Menit3"); // NOI18N
        Menit3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menit3KeyPressed(evt);
            }
        });
        FormInput5.add(Menit3);
        Menit3.setBounds(620, 40, 62, 23);

        Detik3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik3.setName("Detik3"); // NOI18N
        Detik3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Detik3KeyPressed(evt);
            }
        });
        FormInput5.add(Detik3);
        Detik3.setBounds(690, 40, 62, 23);

        ChkKejadian3.setBorder(null);
        ChkKejadian3.setSelected(true);
        ChkKejadian3.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian3.setName("ChkKejadian3"); // NOI18N
        FormInput5.add(ChkKejadian3);
        ChkKejadian3.setBounds(750, 40, 23, 23);

        FormInput4.add(FormInput5);
        FormInput5.setBounds(0, 0, 1060, 80);

        jLabel389.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel389.setText("1. Hand hygiene Pada 5 Moment");
        jLabel389.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel389.setName("jLabel389"); // NOI18N
        FormInput4.add(jLabel389);
        jLabel389.setBounds(20, 90, 290, 20);

        cmbHand2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbHand2.setName("cmbHand2"); // NOI18N
        cmbHand2.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbHand2);
        cmbHand2.setBounds(40, 110, 80, 24);

        jLabel390.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel390.setText("Lainnya :");
        jLabel390.setName("jLabel390"); // NOI18N
        FormInput4.add(jLabel390);
        jLabel390.setBounds(40, 140, 60, 20);

        LainHand2.setFocusTraversalPolicyProvider(true);
        LainHand2.setName("LainHand2"); // NOI18N
        LainHand2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainHand2ActionPerformed(evt);
            }
        });
        FormInput4.add(LainHand2);
        LainHand2.setBounds(90, 140, 200, 23);

        jLabel391.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel391.setText("4. PEMILIHAN LOKASI INSERSI KATETER");
        jLabel391.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel391.setName("jLabel391"); // NOI18N
        FormInput4.add(jLabel391);
        jLabel391.setBounds(20, 510, 340, 20);

        jLabel392.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel392.setText("1. Tindakan pemasangan alat intra vena sentral, APD (topi,masker,gaun steril, dan sarung tangan steril) ");
        jLabel392.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel392.setName("jLabel392"); // NOI18N
        FormInput4.add(jLabel392);
        jLabel392.setBounds(40, 190, 504, 20);

        cmbInvasif1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInvasif1.setName("cmbInvasif1"); // NOI18N
        cmbInvasif1.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInvasif1);
        cmbInvasif1.setBounds(60, 210, 80, 24);

        jLabel393.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel393.setText("Lainnya :");
        jLabel393.setName("jLabel393"); // NOI18N
        FormInput4.add(jLabel393);
        jLabel393.setBounds(60, 240, 60, 20);

        LainInvasif1.setFocusTraversalPolicyProvider(true);
        LainInvasif1.setName("LainInvasif1"); // NOI18N
        LainInvasif1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInvasif1ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInvasif1);
        LainInvasif1.setBounds(110, 240, 200, 23);

        jLabel394.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel394.setText("2. Penutup area pasien dari kepala sampai kaki dengan kain steril dgn lubang kecil untuk area insersi");
        jLabel394.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel394.setName("jLabel394"); // NOI18N
        FormInput4.add(jLabel394);
        jLabel394.setBounds(40, 270, 478, 20);

        cmbInvasif2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInvasif2.setName("cmbInvasif2"); // NOI18N
        cmbInvasif2.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInvasif2);
        cmbInvasif2.setBounds(60, 290, 80, 24);

        jLabel395.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel395.setText("Lainnya :");
        jLabel395.setName("jLabel395"); // NOI18N
        FormInput4.add(jLabel395);
        jLabel395.setBounds(60, 320, 60, 20);

        LainInvasif2.setFocusTraversalPolicyProvider(true);
        LainInvasif2.setName("LainInvasif2"); // NOI18N
        LainInvasif2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInvasif2ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInvasif2);
        LainInvasif2.setBounds(110, 320, 200, 23);

        jLabel396.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel396.setText("3. Guinakan sarung tangan baru jika terjadi pergantian kateter yang diduga terkontaminasi");
        jLabel396.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel396.setName("jLabel396"); // NOI18N
        FormInput4.add(jLabel396);
        jLabel396.setBounds(40, 350, 436, 20);

        cmbInvasif3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInvasif3.setName("cmbInvasif3"); // NOI18N
        cmbInvasif3.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInvasif3);
        cmbInvasif3.setBounds(60, 370, 80, 24);

        jLabel397.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel397.setText("Lainnya :");
        jLabel397.setName("jLabel397"); // NOI18N
        FormInput4.add(jLabel397);
        jLabel397.setBounds(60, 400, 60, 20);

        LainInvasif3.setFocusTraversalPolicyProvider(true);
        LainInvasif3.setName("LainInvasif3"); // NOI18N
        LainInvasif3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInvasif3ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInvasif3);
        LainInvasif3.setBounds(110, 400, 200, 23);

        jLabel398.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel398.setText("3. Skin antiseptik dan biarkan mengering di area kulit sekitar insersi dengan menggunakan cairan antiseptik");
        jLabel398.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel398.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel398.setName("jLabel398"); // NOI18N
        FormInput4.add(jLabel398);
        jLabel398.setBounds(20, 430, 640, 20);

        cmbAntis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbAntis.setName("cmbAntis"); // NOI18N
        cmbAntis.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbAntis);
        cmbAntis.setBounds(40, 450, 80, 24);

        jLabel399.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel399.setText("Lainnya :");
        jLabel399.setName("jLabel399"); // NOI18N
        FormInput4.add(jLabel399);
        jLabel399.setBounds(40, 480, 60, 20);

        LainAntis.setFocusTraversalPolicyProvider(true);
        LainAntis.setName("LainAntis"); // NOI18N
        LainAntis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainAntisActionPerformed(evt);
            }
        });
        FormInput4.add(LainAntis);
        LainAntis.setBounds(90, 480, 200, 23);

        jLabel400.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel400.setText("2. MENGGUNAKAN APD PADA SAAT TINDAKAN INVASIF");
        jLabel400.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel400.setName("jLabel400"); // NOI18N
        FormInput4.add(jLabel400);
        jLabel400.setBounds(20, 170, 340, 20);

        jLabel401.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel401.setText("1. Pertimbangkan risiko dan manfaat pemasangan kateter vena sentral");
        jLabel401.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel401.setName("jLabel401"); // NOI18N
        FormInput4.add(jLabel401);
        jLabel401.setBounds(40, 530, 340, 20);

        cmbInsersi1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInsersi1.setName("cmbInsersi1"); // NOI18N
        cmbInsersi1.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInsersi1);
        cmbInsersi1.setBounds(60, 550, 80, 24);

        jLabel402.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel402.setText("Lainnya :");
        jLabel402.setName("jLabel402"); // NOI18N
        FormInput4.add(jLabel402);
        jLabel402.setBounds(60, 580, 60, 20);

        LainInsersi1.setFocusTraversalPolicyProvider(true);
        LainInsersi1.setName("LainInsersi1"); // NOI18N
        LainInsersi1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInsersi1ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInsersi1);
        LainInsersi1.setBounds(110, 580, 200, 23);

        jLabel403.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel403.setText("2. Hindari menggunakan vena femoralis");
        jLabel403.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel403.setName("jLabel403"); // NOI18N
        FormInput4.add(jLabel403);
        jLabel403.setBounds(40, 610, 189, 20);

        cmbInsersi2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInsersi2.setName("cmbInsersi2"); // NOI18N
        cmbInsersi2.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInsersi2);
        cmbInsersi2.setBounds(60, 630, 80, 24);

        jLabel404.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel404.setText("Lainnya :");
        jLabel404.setName("jLabel404"); // NOI18N
        FormInput4.add(jLabel404);
        jLabel404.setBounds(60, 660, 60, 20);

        LainInsersi2.setFocusTraversalPolicyProvider(true);
        LainInsersi2.setName("LainInsersi2"); // NOI18N
        LainInsersi2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInsersi2ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInsersi2);
        LainInsersi2.setBounds(110, 660, 200, 23);

        jLabel405.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel405.setText("3. Hindari penggunaan vena subclavia pada pasien hemodialisa dan penyakit ginjal kronis");
        jLabel405.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel405.setName("jLabel405"); // NOI18N
        FormInput4.add(jLabel405);
        jLabel405.setBounds(40, 690, 426, 20);

        cmbInsersi3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInsersi3.setName("cmbInsersi3"); // NOI18N
        cmbInsersi3.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInsersi3);
        cmbInsersi3.setBounds(60, 710, 80, 24);

        jLabel406.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel406.setText("Lainnya :");
        jLabel406.setName("jLabel406"); // NOI18N
        FormInput4.add(jLabel406);
        jLabel406.setBounds(60, 740, 60, 20);

        LainInsersi3.setFocusTraversalPolicyProvider(true);
        LainInsersi3.setName("LainInsersi3"); // NOI18N
        LainInsersi3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInsersi3ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInsersi3);
        LainInsersi3.setBounds(110, 740, 200, 23);

        jLabel407.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel407.setText("4. Gunakan panduan ultra sound saat memasang kateter vena sentral");
        jLabel407.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel407.setName("jLabel407"); // NOI18N
        FormInput4.add(jLabel407);
        jLabel407.setBounds(40, 770, 390, 20);

        cmbInsersi4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInsersi4.setName("cmbInsersi4"); // NOI18N
        cmbInsersi4.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInsersi4);
        cmbInsersi4.setBounds(60, 790, 80, 24);

        jLabel408.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel408.setText("Lainnya :");
        jLabel408.setName("jLabel408"); // NOI18N
        FormInput4.add(jLabel408);
        jLabel408.setBounds(60, 820, 60, 20);

        LainInsersi4.setFocusTraversalPolicyProvider(true);
        LainInsersi4.setName("LainInsersi4"); // NOI18N
        LainInsersi4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInsersi4ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInsersi4);
        LainInsersi4.setBounds(110, 820, 200, 23);

        jLabel409.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel409.setText("5. Gunakan CVC dengan jumlah minimum port atau lumen penting untuk pengelolaan pasien");
        jLabel409.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel409.setName("jLabel409"); // NOI18N
        FormInput4.add(jLabel409);
        jLabel409.setBounds(40, 850, 440, 20);

        cmbInsersi5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInsersi5.setName("cmbInsersi5"); // NOI18N
        cmbInsersi5.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInsersi5);
        cmbInsersi5.setBounds(60, 870, 80, 24);

        jLabel410.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel410.setText("Lainnya :");
        jLabel410.setName("jLabel410"); // NOI18N
        FormInput4.add(jLabel410);
        jLabel410.setBounds(60, 900, 60, 20);

        LainInsersi5.setFocusTraversalPolicyProvider(true);
        LainInsersi5.setName("LainInsersi5"); // NOI18N
        LainInsersi5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInsersi5ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInsersi5);
        LainInsersi5.setBounds(110, 900, 200, 23);

        jLabel411.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel411.setText("6. Segera Lepaskan kateter juka sudah tidak ada indikasi lagi");
        jLabel411.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel411.setName("jLabel411"); // NOI18N
        FormInput4.add(jLabel411);
        jLabel411.setBounds(40, 930, 291, 20);

        cmbInsersi6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInsersi6.setName("cmbInsersi6"); // NOI18N
        cmbInsersi6.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbInsersi6);
        cmbInsersi6.setBounds(60, 950, 80, 24);

        jLabel412.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel412.setText("Lainnya :");
        jLabel412.setName("jLabel412"); // NOI18N
        FormInput4.add(jLabel412);
        jLabel412.setBounds(60, 980, 60, 20);

        LainInsersi6.setFocusTraversalPolicyProvider(true);
        LainInsersi6.setName("LainInsersi6"); // NOI18N
        LainInsersi6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInsersi6ActionPerformed(evt);
            }
        });
        FormInput4.add(LainInsersi6);
        LainInsersi6.setBounds(110, 980, 200, 23);

        jLabel413.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel413.setText("5. Observasi rutin kateter vena sentral setiap hari");
        jLabel413.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel413.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel413.setName("jLabel413"); // NOI18N
        FormInput4.add(jLabel413);
        jLabel413.setBounds(30, 1010, 300, 20);

        cmbObser.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbObser.setName("cmbObser"); // NOI18N
        cmbObser.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput4.add(cmbObser);
        cmbObser.setBounds(50, 1030, 80, 24);

        jLabel414.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel414.setText("Lainnya :");
        jLabel414.setName("jLabel414"); // NOI18N
        FormInput4.add(jLabel414);
        jLabel414.setBounds(50, 1060, 60, 20);

        LainObser.setFocusTraversalPolicyProvider(true);
        LainObser.setName("LainObser"); // NOI18N
        LainObser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainObserActionPerformed(evt);
            }
        });
        FormInput4.add(LainObser);
        LainObser.setBounds(100, 1060, 200, 23);

        jLabel421.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel421.setText("NAMA AUDITOR");
        jLabel421.setName("jLabel421"); // NOI18N
        FormInput4.add(jLabel421);
        jLabel421.setBounds(30, 1100, 110, 20);

        KdAuditor3.setEditable(false);
        KdAuditor3.setName("KdAuditor3"); // NOI18N
        KdAuditor3.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditor3KeyPressed(evt);
            }
        });
        FormInput4.add(KdAuditor3);
        KdAuditor3.setBounds(40, 1120, 100, 23);

        NmAuditor3.setEditable(false);
        NmAuditor3.setName("NmAuditor3"); // NOI18N
        NmAuditor3.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput4.add(NmAuditor3);
        NmAuditor3.setBounds(140, 1120, 210, 23);

        BtnAuditor3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAuditor3.setMnemonic('2');
        BtnAuditor3.setToolTipText("Alt+2");
        BtnAuditor3.setName("BtnAuditor3"); // NOI18N
        BtnAuditor3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAuditor3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAuditor3ActionPerformed(evt);
            }
        });
        BtnAuditor3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAuditor3KeyPressed(evt);
            }
        });
        FormInput4.add(BtnAuditor3);
        BtnAuditor3.setBounds(350, 1120, 28, 23);

        jLabel422.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel422.setText("NAMA PJ RUANGAN");
        jLabel422.setName("jLabel422"); // NOI18N
        FormInput4.add(jLabel422);
        jLabel422.setBounds(30, 1150, 110, 20);

        KdPJR3.setEditable(false);
        KdPJR3.setName("KdPJR3"); // NOI18N
        KdPJR3.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR3KeyPressed(evt);
            }
        });
        FormInput4.add(KdPJR3);
        KdPJR3.setBounds(40, 1170, 100, 23);

        NmPJR3.setEditable(false);
        NmPJR3.setName("NmPJR3"); // NOI18N
        NmPJR3.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput4.add(NmPJR3);
        NmPJR3.setBounds(140, 1170, 210, 23);

        BtnPJR3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPJR3.setMnemonic('2');
        BtnPJR3.setToolTipText("Alt+2");
        BtnPJR3.setName("BtnPJR3"); // NOI18N
        BtnPJR3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPJR3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPJR3ActionPerformed(evt);
            }
        });
        BtnPJR3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPJR3KeyPressed(evt);
            }
        });
        FormInput4.add(BtnPJR3);
        BtnPJR3.setBounds(350, 1170, 28, 23);

        scrollInput3.setViewportView(FormInput4);

        PanelInput4.add(scrollInput3, java.awt.BorderLayout.CENTER);

        ChkInputIADP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputIADP.setMnemonic('M');
        ChkInputIADP.setText(".: Input Data");
        ChkInputIADP.setBorderPainted(true);
        ChkInputIADP.setBorderPaintedFlat(true);
        ChkInputIADP.setFocusable(false);
        ChkInputIADP.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInputIADP.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInputIADP.setName("ChkInputIADP"); // NOI18N
        ChkInputIADP.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInputIADP.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputIADP.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputIADP.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputIADP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputIADPActionPerformed(evt);
            }
        });
        PanelInput4.add(ChkInputIADP, java.awt.BorderLayout.PAGE_END);

        internalFrame5.add(PanelInput4, java.awt.BorderLayout.PAGE_START);

        ScrollIADP.setComponentPopupMenu(jPopupMenu4);
        ScrollIADP.setName("ScrollIADP"); // NOI18N
        ScrollIADP.setOpaque(true);

        tbIADP.setAutoCreateRowSorter(true);
        tbIADP.setName("tbIADP"); // NOI18N
        tbIADP.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbIADPMouseClicked(evt);
            }
        });
        tbIADP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbIADPKeyPressed(evt);
            }
        });
        ScrollIADP.setViewportView(tbIADP);

        internalFrame5.add(ScrollIADP, java.awt.BorderLayout.CENTER);

        IDAP.add(internalFrame5, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Bundle IADP", IDAP);

        Phlebitis.setBackground(new java.awt.Color(235, 255, 235));
        Phlebitis.setBorder(null);
        Phlebitis.setName("Bundle Phlebitis"); // NOI18N
        Phlebitis.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame6.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Monitoring Kepatuhan Bundle Phlebitis ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame6.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame6.setName("internalFrame6"); // NOI18N
        internalFrame6.setPreferredSize(new java.awt.Dimension(202, 400));
        internalFrame6.setLayout(new java.awt.BorderLayout(1, 1));

        PanelInput5.setName("PanelInput5"); // NOI18N
        PanelInput5.setOpaque(false);
        PanelInput5.setPreferredSize(new java.awt.Dimension(192, 456));
        PanelInput5.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput4.setName("scrollInput4"); // NOI18N
        scrollInput4.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput6.setBackground(new java.awt.Color(250, 255, 245));
        FormInput6.setBorder(null);
        FormInput6.setName("FormInput6"); // NOI18N
        FormInput6.setPreferredSize(new java.awt.Dimension(100, 650));
        FormInput6.setLayout(null);

        FormInput7.setName("FormInput7"); // NOI18N
        FormInput7.setPreferredSize(new java.awt.Dimension(100, 100));
        FormInput7.setLayout(null);

        jLabel20.setText("No.Rawat :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput7.add(jLabel20);
        jLabel20.setBounds(0, 10, 80, 23);

        TNoRw5.setHighlighter(null);
        TNoRw5.setName("TNoRw5"); // NOI18N
        TNoRw5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRw5KeyPressed(evt);
            }
        });
        FormInput7.add(TNoRw5);
        TNoRw5.setBounds(84, 10, 136, 23);

        TNoRM5.setEditable(false);
        TNoRM5.setHighlighter(null);
        TNoRM5.setName("TNoRM5"); // NOI18N
        TNoRM5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRM5KeyPressed(evt);
            }
        });
        FormInput7.add(TNoRM5);
        TNoRM5.setBounds(222, 10, 112, 23);

        TPasien5.setEditable(false);
        TPasien5.setHighlighter(null);
        TPasien5.setName("TPasien5"); // NOI18N
        TPasien5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasien5KeyPressed(evt);
            }
        });
        FormInput7.add(TPasien5);
        TPasien5.setBounds(336, 10, 285, 23);

        jLabel22.setText("Tgl.Lahir :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput7.add(jLabel22);
        jLabel22.setBounds(625, 10, 60, 23);

        TglLahir5.setHighlighter(null);
        TglLahir5.setName("TglLahir5"); // NOI18N
        FormInput7.add(TglLahir5);
        TglLahir5.setBounds(689, 10, 100, 23);

        label19.setText("Petugas :");
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput7.add(label19);
        label19.setBounds(10, 40, 70, 23);

        KdPetugas4.setEditable(false);
        KdPetugas4.setName("KdPetugas4"); // NOI18N
        KdPetugas4.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugas4KeyPressed(evt);
            }
        });
        FormInput7.add(KdPetugas4);
        KdPetugas4.setBounds(84, 40, 100, 23);

        NmPetugas4.setEditable(false);
        NmPetugas4.setName("NmPetugas4"); // NOI18N
        NmPetugas4.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput7.add(NmPetugas4);
        NmPetugas4.setBounds(186, 40, 180, 23);

        BtnPetugas4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas4.setMnemonic('2');
        BtnPetugas4.setToolTipText("Alt+2");
        BtnPetugas4.setName("BtnPetugas4"); // NOI18N
        BtnPetugas4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugas4ActionPerformed(evt);
            }
        });
        BtnPetugas4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugas4KeyPressed(evt);
            }
        });
        FormInput7.add(BtnPetugas4);
        BtnPetugas4.setBounds(366, 40, 28, 23);

        label24.setText("Tanggal :");
        label24.setName("label24"); // NOI18N
        label24.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput7.add(label24);
        label24.setBounds(400, 40, 52, 23);

        Tanggal4.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "24-02-2025" }));
        Tanggal4.setDisplayFormat("dd-MM-yyyy");
        Tanggal4.setName("Tanggal4"); // NOI18N
        Tanggal4.setOpaque(false);
        Tanggal4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Tanggal4ActionPerformed(evt);
            }
        });
        Tanggal4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal4KeyPressed(evt);
            }
        });
        FormInput7.add(Tanggal4);
        Tanggal4.setBounds(460, 40, 90, 23);

        Jam4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam4.setName("Jam4"); // NOI18N
        Jam4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jam4ActionPerformed(evt);
            }
        });
        Jam4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Jam4KeyPressed(evt);
            }
        });
        FormInput7.add(Jam4);
        Jam4.setBounds(560, 40, 62, 23);

        Menit4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit4.setName("Menit4"); // NOI18N
        Menit4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menit4KeyPressed(evt);
            }
        });
        FormInput7.add(Menit4);
        Menit4.setBounds(620, 40, 62, 23);

        Detik4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik4.setName("Detik4"); // NOI18N
        Detik4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Detik4KeyPressed(evt);
            }
        });
        FormInput7.add(Detik4);
        Detik4.setBounds(690, 40, 62, 23);

        ChkKejadian4.setBorder(null);
        ChkKejadian4.setSelected(true);
        ChkKejadian4.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian4.setName("ChkKejadian4"); // NOI18N
        FormInput7.add(ChkKejadian4);
        ChkKejadian4.setBounds(750, 40, 23, 23);

        FormInput6.add(FormInput7);
        FormInput7.setBounds(0, 0, 1060, 80);

        jLabel347.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel347.setText("1. Hand Hygiene Pada 5 Momrnt");
        jLabel347.setName("jLabel347"); // NOI18N
        FormInput6.add(jLabel347);
        jLabel347.setBounds(20, 90, 260, 20);

        jLabel348.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel348.setText("Lainnya :");
        jLabel348.setName("jLabel348"); // NOI18N
        FormInput6.add(jLabel348);
        jLabel348.setBounds(40, 140, 60, 20);

        jLabel349.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel349.setText("2. Gunakan APD sarung tangan sebelum memasang infus");
        jLabel349.setName("jLabel349"); // NOI18N
        FormInput6.add(jLabel349);
        jLabel349.setBounds(20, 170, 290, 20);

        LainSarung.setFocusTraversalPolicyProvider(true);
        LainSarung.setName("LainSarung"); // NOI18N
        LainSarung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainSarungActionPerformed(evt);
            }
        });
        FormInput6.add(LainSarung);
        LainSarung.setBounds(90, 220, 200, 23);

        jLabel350.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel350.setText("Lainnya :");
        jLabel350.setName("jLabel350"); // NOI18N
        FormInput6.add(jLabel350);
        jLabel350.setBounds(40, 220, 60, 20);

        jLabel351.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel351.setText("3. Tehnik pemasangan menggunakan prinsip aseptik antiseptik");
        jLabel351.setName("jLabel351"); // NOI18N
        FormInput6.add(jLabel351);
        jLabel351.setBounds(20, 250, 320, 20);

        LainTehnik.setFocusTraversalPolicyProvider(true);
        LainTehnik.setName("LainTehnik"); // NOI18N
        LainTehnik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainTehnikActionPerformed(evt);
            }
        });
        FormInput6.add(LainTehnik);
        LainTehnik.setBounds(90, 300, 200, 23);

        jLabel352.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel352.setText("Lainnya :");
        jLabel352.setName("jLabel352"); // NOI18N
        FormInput6.add(jLabel352);
        jLabel352.setBounds(40, 300, 60, 20);

        cmbTehnik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbTehnik.setName("cmbTehnik"); // NOI18N
        cmbTehnik.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbTehnik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTehnikActionPerformed(evt);
            }
        });
        FormInput6.add(cmbTehnik);
        cmbTehnik.setBounds(40, 270, 80, 24);

        cmbHand3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbHand3.setName("cmbHand3"); // NOI18N
        cmbHand3.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput6.add(cmbHand3);
        cmbHand3.setBounds(40, 110, 80, 24);

        LainHand3.setFocusTraversalPolicyProvider(true);
        LainHand3.setName("LainHand3"); // NOI18N
        LainHand3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainHand3ActionPerformed(evt);
            }
        });
        FormInput6.add(LainHand3);
        LainHand3.setBounds(90, 140, 200, 23);

        cmbSarung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbSarung.setName("cmbSarung"); // NOI18N
        cmbSarung.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput6.add(cmbSarung);
        cmbSarung.setBounds(40, 190, 80, 24);

        jLabel415.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel415.setText("4. Melakukan pemilihan lokasi insersi pada vena yang tepat");
        jLabel415.setName("jLabel415"); // NOI18N
        FormInput6.add(jLabel415);
        jLabel415.setBounds(20, 330, 290, 20);

        jLabel416.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel416.setText("Lainnya :");
        jLabel416.setName("jLabel416"); // NOI18N
        FormInput6.add(jLabel416);
        jLabel416.setBounds(40, 380, 60, 20);

        jLabel417.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel417.setText("5. Monitoring tanda tanda infeksi pada daerah tusukan setiap hari");
        jLabel417.setName("jLabel417"); // NOI18N
        FormInput6.add(jLabel417);
        jLabel417.setBounds(20, 410, 340, 20);

        LainInfeksi.setFocusTraversalPolicyProvider(true);
        LainInfeksi.setName("LainInfeksi"); // NOI18N
        LainInfeksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainInfeksiActionPerformed(evt);
            }
        });
        FormInput6.add(LainInfeksi);
        LainInfeksi.setBounds(90, 460, 200, 23);

        jLabel418.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel418.setText("Lainnya :");
        jLabel418.setName("jLabel418"); // NOI18N
        FormInput6.add(jLabel418);
        jLabel418.setBounds(40, 460, 60, 20);

        jLabel419.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel419.setText("6. Ganti lokasi, IV kateter, selang infus setelah 72 jam pemasangan");
        jLabel419.setName("jLabel419"); // NOI18N
        FormInput6.add(jLabel419);
        jLabel419.setBounds(20, 490, 330, 20);

        LainIV.setFocusTraversalPolicyProvider(true);
        LainIV.setName("LainIV"); // NOI18N
        LainIV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainIVActionPerformed(evt);
            }
        });
        FormInput6.add(LainIV);
        LainIV.setBounds(90, 540, 200, 23);

        jLabel420.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel420.setText("Lainnya :");
        jLabel420.setName("jLabel420"); // NOI18N
        FormInput6.add(jLabel420);
        jLabel420.setBounds(40, 540, 60, 20);

        cmbIV.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbIV.setName("cmbIV"); // NOI18N
        cmbIV.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbIV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbIVActionPerformed(evt);
            }
        });
        FormInput6.add(cmbIV);
        cmbIV.setBounds(40, 510, 80, 24);

        cmbPemilihan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbPemilihan.setName("cmbPemilihan"); // NOI18N
        cmbPemilihan.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput6.add(cmbPemilihan);
        cmbPemilihan.setBounds(40, 350, 80, 24);

        LainPemilihan.setFocusTraversalPolicyProvider(true);
        LainPemilihan.setName("LainPemilihan"); // NOI18N
        LainPemilihan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainPemilihanActionPerformed(evt);
            }
        });
        FormInput6.add(LainPemilihan);
        LainPemilihan.setBounds(90, 380, 200, 23);

        cmbInfeksi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        cmbInfeksi.setName("cmbInfeksi"); // NOI18N
        cmbInfeksi.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput6.add(cmbInfeksi);
        cmbInfeksi.setBounds(40, 430, 80, 24);

        jLabel423.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel423.setText("NAMA AUDITOR");
        jLabel423.setName("jLabel423"); // NOI18N
        FormInput6.add(jLabel423);
        jLabel423.setBounds(380, 100, 110, 20);

        KdAuditor4.setEditable(false);
        KdAuditor4.setName("KdAuditor4"); // NOI18N
        KdAuditor4.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditor4KeyPressed(evt);
            }
        });
        FormInput6.add(KdAuditor4);
        KdAuditor4.setBounds(390, 120, 100, 23);

        NmAuditor4.setEditable(false);
        NmAuditor4.setName("NmAuditor4"); // NOI18N
        NmAuditor4.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput6.add(NmAuditor4);
        NmAuditor4.setBounds(490, 120, 210, 23);

        BtnAuditor4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAuditor4.setMnemonic('2');
        BtnAuditor4.setToolTipText("Alt+2");
        BtnAuditor4.setName("BtnAuditor4"); // NOI18N
        BtnAuditor4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAuditor4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAuditor4ActionPerformed(evt);
            }
        });
        BtnAuditor4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAuditor4KeyPressed(evt);
            }
        });
        FormInput6.add(BtnAuditor4);
        BtnAuditor4.setBounds(700, 120, 28, 23);

        jLabel424.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel424.setText("NAMA PJ RUANGAN");
        jLabel424.setName("jLabel424"); // NOI18N
        FormInput6.add(jLabel424);
        jLabel424.setBounds(380, 150, 110, 20);

        KdPJR4.setEditable(false);
        KdPJR4.setName("KdPJR4"); // NOI18N
        KdPJR4.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR4KeyPressed(evt);
            }
        });
        FormInput6.add(KdPJR4);
        KdPJR4.setBounds(390, 170, 100, 23);

        NmPJR4.setEditable(false);
        NmPJR4.setName("NmPJR4"); // NOI18N
        NmPJR4.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput6.add(NmPJR4);
        NmPJR4.setBounds(490, 170, 210, 23);

        BtnPJR4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPJR4.setMnemonic('2');
        BtnPJR4.setToolTipText("Alt+2");
        BtnPJR4.setName("BtnPJR4"); // NOI18N
        BtnPJR4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPJR4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPJR4ActionPerformed(evt);
            }
        });
        BtnPJR4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPJR4KeyPressed(evt);
            }
        });
        FormInput6.add(BtnPJR4);
        BtnPJR4.setBounds(700, 170, 28, 23);

        scrollInput4.setViewportView(FormInput6);

        PanelInput5.add(scrollInput4, java.awt.BorderLayout.CENTER);

        ChkInputPhleb.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputPhleb.setMnemonic('M');
        ChkInputPhleb.setText(".: Input Data");
        ChkInputPhleb.setBorderPainted(true);
        ChkInputPhleb.setBorderPaintedFlat(true);
        ChkInputPhleb.setFocusable(false);
        ChkInputPhleb.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInputPhleb.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInputPhleb.setName("ChkInputPhleb"); // NOI18N
        ChkInputPhleb.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInputPhleb.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputPhleb.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputPhleb.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputPhleb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputPhlebActionPerformed(evt);
            }
        });
        PanelInput5.add(ChkInputPhleb, java.awt.BorderLayout.PAGE_END);

        internalFrame6.add(PanelInput5, java.awt.BorderLayout.PAGE_START);

        ScrollPhleb.setName("ScrollPhleb"); // NOI18N
        ScrollPhleb.setOpaque(true);

        tbPhleb.setAutoCreateRowSorter(true);
        tbPhleb.setComponentPopupMenu(jPopupMenu5);
        tbPhleb.setName("tbPhleb"); // NOI18N
        tbPhleb.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPhlebMouseClicked(evt);
            }
        });
        tbPhleb.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbPhlebKeyPressed(evt);
            }
        });
        ScrollPhleb.setViewportView(tbPhleb);

        internalFrame6.add(ScrollPhleb, java.awt.BorderLayout.CENTER);

        Phlebitis.add(internalFrame6, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Bundle Phlebitis", Phlebitis);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        PanelInput.setBackground(new java.awt.Color(255, 255, 255));
        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));
        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        panelGlass13.setName("panelGlass13"); // NOI18N
        panelGlass13.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass13.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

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
        panelGlass13.add(BtnSimpan);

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
        panelGlass13.add(BtnBatal);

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
        panelGlass13.add(BtnHapus);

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
        panelGlass13.add(BtnEdit);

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
        panelGlass13.add(BtnPrint);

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
        panelGlass13.add(BtnCari);

        jLabel15.setText("Record :");
        jLabel15.setName("jLabel15"); // NOI18N
        jLabel15.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass13.add(jLabel15);

        LCount2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount2.setText("0");
        LCount2.setName("LCount2"); // NOI18N
        LCount2.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass13.add(LCount2);

        BtnKeluar3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar3.setMnemonic('K');
        BtnKeluar3.setText("Keluar");
        BtnKeluar3.setToolTipText("Alt+K");
        BtnKeluar3.setName("BtnKeluar3"); // NOI18N
        BtnKeluar3.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluar3ActionPerformed(evt);
            }
        });
        BtnKeluar3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluar3KeyPressed(evt);
            }
        });
        panelGlass13.add(BtnKeluar3);

        internalFrame1.add(panelGlass13, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void chkAsuhanKeperawatanRanapBayiActionPerformed(java.awt.event.ActionEvent evt) {                                                                           
        // TODO add your handling code here:
    }                                                                          

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        int selectedIndex = TabRawat.getSelectedIndex();
//        if (selectedIndex==0){
            if(TNoRw1.getText().equals("")||TNoRM1.getText().equals("")||TPasien1.getText().equals("")){
            Valid.textKosong(TNoRw1,"Pasien");
            }else if(KdPetugas.getText().equals("")||NmPetugas.getText().equals("")){
                Valid.textKosong(BtnPetugas,"Petugas");
            }else if(TglLahir1.getText().equals("")){
                Valid.textKosong(TglLahir1,"Tanggal Lahir");
            }else if(Tanggal.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal,"Tanggal Asuhan");
            }else if(Tanggal1.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal1,"Tanggal Asuhan");
            }else if(Tanggal2.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal2,"Tanggal Asuhan");
            }else if(Tanggal3.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal3,"Tanggal Asuhan");
            }else if(Tanggal4.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal4,"Tanggal Asuhan");
            }else{
                
            switch(selectedIndex){
                case(0):if(Sequel.menyimpantf("assesmen_bundle","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",34,new String[]{
                        TNoRw1.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),KdPetugas.getText(),
                        KdAuditor.getText(),NmAuditor.getText(),
                        KdPJR.getText(),NmPJR.getText(),"ISK",
                        cmbUrine.getSelectedItem().toString(),LainUrine.getText(), 
                        cmbHand.getSelectedItem().toString(),LainHand.getText(), 
                        cmbAseptik.getSelectedItem().toString(),LainAseptik.getText(), 
                        cmbPengambilan.getSelectedItem().toString(),LainPengambilan.getText(), 
                        cmbPemeliharaan.getSelectedItem().toString(),LainPemeliharaan.getText(), 
                        cmbLantai.getSelectedItem().toString(),LainLantai.getText(), 
                        cmbRendah.getSelectedItem().toString(),LainRendah.getText(), 
                        cmbRusak.getSelectedItem().toString(),LainRusak.getText(),
                        cmbMelepas.getSelectedItem().toString(),LainMelepas.getText(),
                        "-","-","-","-","-","-","-","-"
                    })==true){
                    tampil();
                    emptTeks();
                    }
                break;
                case(1):if(Sequel.menyimpantf("assesmen_bundle","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",34,new String[]{
                        TNoRw2.getText(),Valid.SetTgl(Tanggal1.getSelectedItem()+"")+" "+Jam1.getSelectedItem()+":"+Menit1.getSelectedItem()+":"+Detik1.getSelectedItem(),KdPetugas1.getText(),
                        KdAuditor1.getText(),NmAuditor1.getText(),
                        KdPJR1.getText(),NmPJR1.getText(),"IDO",
                        cmbRambut.getSelectedItem().toString(),LainRambut.getText(), 
                        cmbIBS.getSelectedItem().toString(),LainIBS.getText(), 
                        cmbGula.getSelectedItem().toString(),LainGula.getText(), 
                        "-",KadarGula.getText(), 
                        cmbMandi.getSelectedItem().toString(),LainMandi.getText(), 
                        cmbLuka.getSelectedItem().toString(),LainLuka.getText(), 
                        cmbNacl.getSelectedItem().toString(),LainNacl.getText(), 
                        cmbNutrisi.getSelectedItem().toString(),LainNutrisi.getText(),
                        cmbPendidikan.getSelectedItem().toString(),LainPendidikan.getText(),
                        cmbCuci.getSelectedItem().toString(),LainCuci.getText(),
                        cmbSteril.getSelectedItem().toString(),LainSteril.getText(),
                        cmbSkin.getSelectedItem().toString(),LainSkin.getText(),
                        cmbPersonil.getSelectedItem().toString(),LainPersonil.getText()
                    })==true){
                    tampil1();
                    emptTeks();
                    }
                break;
                case(2):if(Sequel.menyimpantf("assesmen_bundle","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",34,new String[]{
                        TNoRw3.getText(),Valid.SetTgl(Tanggal2.getSelectedItem()+"")+" "+Jam2.getSelectedItem()+":"+Menit2.getSelectedItem()+":"+Detik2.getSelectedItem(),KdPetugas2.getText(),
                        KdAuditor2.getText(),NmAuditor2.getText(),
                        KdPJR2.getText(),NmPJR2.getText(),"VAP",
                        cmbHand1.getSelectedItem().toString(),LainHand1.getText(), 
                        cmbBed.getSelectedItem().toString(),LainBed.getText(), 
                        cmbOral.getSelectedItem().toString(),LainOral.getText(), 
                        cmbSuction.getSelectedItem().toString(),LainSuction.getText(), 
                        cmbAPD.getSelectedItem().toString(),LainAPD.getText(), 
                        cmbKateter.getSelectedItem().toString(),LainKateter.getText(), 
                        cmbSelang.getSelectedItem().toString(),LainSelang.getText(), 
                        cmbTubing.getSelectedItem().toString(),LainTubing.getText(),
                        cmbKajian.getSelectedItem().toString(),LainKajian.getText(),
                        cmbRutin.getSelectedItem().toString(),LainRutin.getText(),
                        cmbPeptic.getSelectedItem().toString(),LainPeptic.getText(),
                        cmbDVT.getSelectedItem().toString(),LainDVT.getText(),
                        "-","-"
                    })==true){
                    tampil2();
                    emptTeks();
                    }
                break;
                case(3):if(Sequel.menyimpantf("assesmen_bundle","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",34,new String[]{
                        TNoRw4.getText(),Valid.SetTgl(Tanggal3.getSelectedItem()+"")+" "+Jam3.getSelectedItem()+":"+Menit3.getSelectedItem()+":"+Detik3.getSelectedItem(),KdPetugas3.getText(),
                        KdAuditor3.getText(),NmAuditor3.getText(),
                        KdPJR3.getText(),NmPJR3.getText(),"IADP",
                        cmbHand2.getSelectedItem().toString(),LainHand2.getText(), 
                        cmbInvasif1.getSelectedItem().toString(),LainInvasif1.getText(), 
                        cmbInvasif2.getSelectedItem().toString(),LainInvasif2.getText(), 
                        cmbInvasif3.getSelectedItem().toString(),LainInvasif3.getText(), 
                        cmbAntis.getSelectedItem().toString(),LainAntis.getText(), 
                        cmbInsersi1.getSelectedItem().toString(),LainInsersi1.getText(), 
                        cmbInsersi2.getSelectedItem().toString(),LainInsersi2.getText(), 
                        cmbInsersi3.getSelectedItem().toString(),LainInsersi3.getText(),
                        cmbInsersi4.getSelectedItem().toString(),LainInsersi4.getText(),
                        cmbInsersi5.getSelectedItem().toString(),LainInsersi5.getText(),
                        cmbInsersi6.getSelectedItem().toString(),LainInsersi6.getText(),
                        cmbObser.getSelectedItem().toString(),LainObser.getText(),
                        "-","-"
                    })==true){
                    tampil3();
                    emptTeks();
                    }
                break;
                case(4):if(Sequel.menyimpantf("assesmen_bundle","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",34,new String[]{
                        TNoRw5.getText(),Valid.SetTgl(Tanggal4.getSelectedItem()+"")+" "+Jam4.getSelectedItem()+":"+Menit4.getSelectedItem()+":"+Detik4.getSelectedItem(),KdPetugas4.getText(),
                        KdAuditor4.getText(),NmAuditor4.getText(),
                        KdPJR4.getText(),NmPJR4.getText(),"PHLEBITIS",
                        cmbHand3.getSelectedItem().toString(),LainHand3.getText(), 
                        cmbSarung.getSelectedItem().toString(),LainSarung.getText(), 
                        cmbTehnik.getSelectedItem().toString(),LainTehnik.getText(), 
                        cmbPemilihan.getSelectedItem().toString(),LainPemilihan.getText(), 
                        cmbInfeksi.getSelectedItem().toString(),LainInfeksi.getText(), 
                        cmbIV.getSelectedItem().toString(),LainIV.getText(),
                        "-","-","-","-","-","-","-","-","-","-","-","-","-","-"
                    })==true){
                    tampil4();
                    emptTeks();
                    }
                break;
//                tampils();
//                emptTeks();
            }
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed
   
    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        int selected = TabRawat.getSelectedIndex();
        switch (selected){
            case(0):if(tbISK.getSelectedRow()>-1){
                        if(akses.getkode().equals("Admin Utama")){
                            hapus();
                        }else{
                            if(KdPetugas.getText().equals(tbISK.getValueAt(tbISK.getSelectedRow(),3).toString())){
                                hapus();
                            }else{
                                JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
                    } 
            break;
            case(1):if(tbIDO.getSelectedRow()>-1){
                        if(akses.getkode().equals("Admin Utama")){
                            hapus();
                        }else{
                            if(KdPetugas.getText().equals(tbIDO.getValueAt(tbIDO.getSelectedRow(),3).toString())){
                                hapus();
                            }else{
                                JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
                    } 
            break;
            case(2):if(tbVAP.getSelectedRow()>-1){
                        if(akses.getkode().equals("Admin Utama")){
                            hapus();
                        }else{
                            if(KdPetugas.getText().equals(tbVAP.getValueAt(tbVAP.getSelectedRow(),3).toString())){
                                hapus();
                            }else{
                                JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
                    } 
            break;
            case(3):if(tbIADP.getSelectedRow()>-1){
                        if(akses.getkode().equals("Admin Utama")){
                            hapus();
                        }else{
                            if(KdPetugas.getText().equals(tbIADP.getValueAt(tbIADP.getSelectedRow(),3).toString())){
                                hapus();
                            }else{
                                JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
                    } 
            break;
            case(4):if(tbPhleb.getSelectedRow()>-1){
                        if(akses.getkode().equals("Admin Utama")){
                            hapus();
                        }else{
                            if(KdPetugas.getText().equals(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),3).toString())){
                                hapus();
                            }else{
                                JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
                    } 
            break;
        }
        
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRw1.getText().trim().equals("")||TPasien1.getText().trim().equals("")){
            Valid.textKosong(TNoRw1,"pasien");
        }else if(KdPetugas.getText().trim().equals("")||NmPetugas.getText().trim().equals("")){
            Valid.textKosong(KdPetugas,"Petugas");
        }else{
            if(tbISK.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbISK.getValueAt(tbISK.getSelectedRow(),3).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else if(tbIDO.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas1.getText().equals(tbIDO.getValueAt(tbIDO.getSelectedRow(),3).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else if(tbVAP.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas2.getText().equals(tbVAP.getValueAt(tbVAP.getSelectedRow(),3).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else if(tbIADP.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas3.getText().equals(tbIADP.getValueAt(tbIADP.getSelectedRow(),3).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else if(tbPhleb.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas4.getText().equals(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),3).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }
            else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }
        }
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnEditKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        JOptionPane.showMessageDialog(rootPane,"Maaf, saat ini fitur cetak masih dalam pengembangan.");
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluar3ActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_BtnKeluar3ActionPerformed

    private void BtnKeluar3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluar3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnKeluar3KeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        //        BtnCari1ActionPerformed(null);
    }//GEN-LAST:event_TabRawatMouseClicked

    private void TPasien4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasien4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TPasien4KeyPressed

    private void TNoRM4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRM4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRM4KeyPressed

    private void TNoRw4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRw4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRw4KeyPressed

    private void TPasien3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasien3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TPasien3KeyPressed

    private void TNoRM3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRM3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRM3KeyPressed

    private void TNoRw3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRw3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRw3KeyPressed

    private void KdPetugas2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugas2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugas2KeyPressed

    private void BtnPetugas2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugas2ActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugas2ActionPerformed

    private void BtnPetugas2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugas2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugas2KeyPressed

    private void KdPetugas3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugas3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugas3KeyPressed

    private void BtnPetugas3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugas3ActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugas3ActionPerformed

    private void BtnPetugas3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugas3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugas3KeyPressed

    private void BtnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKeyPressed
        //Valid.pindah(evt,Monitoring,BtnSimpan);
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void BtnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugasActionPerformed

    private void KdPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugasKeyPressed

    }//GEN-LAST:event_KdPetugasKeyPressed

    private void TPasien1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasien1KeyPressed
        //        Valid.pindah(evt,TCari,BtnSimpan);
    }//GEN-LAST:event_TPasien1KeyPressed

    private void TNoRM1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRM1KeyPressed
        // Valid.pindah(evt, TNm, BtnSimpan);
    }//GEN-LAST:event_TNoRM1KeyPressed

    private void TNoRw1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRw1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
            isPsien();
        }else{
            //            Valid.pindah(evt,TCari,Tanggal);
        }
    }//GEN-LAST:event_TNoRw1KeyPressed

    private void LainLantaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainLantaiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainLantaiActionPerformed

    private void LainPemeliharaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainPemeliharaanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainPemeliharaanActionPerformed

    private void LainPengambilanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainPengambilanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainPengambilanActionPerformed

    private void LainAseptikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainAseptikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainAseptikActionPerformed

    private void LainHandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainHandActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainHandActionPerformed

    private void LainUrineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainUrineActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainUrineActionPerformed

    private void LainRendahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainRendahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainRendahActionPerformed

    private void LainRusakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainRusakActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainRusakActionPerformed

    private void LainMelepasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainMelepasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainMelepasActionPerformed

    private void KdAuditorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditorKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditorKeyPressed

    private void BtnAuditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditorActionPerformed
        auditor.isCek();
        auditor.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        auditor.setLocationRelativeTo(internalFrame1);
        auditor.setAlwaysOnTop(false);
        auditor.setVisible(true);
    }//GEN-LAST:event_BtnAuditorActionPerformed

    private void BtnAuditorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditorKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditorKeyPressed

    private void KdPJRKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJRKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJRKeyPressed

    private void BtnPJRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJRActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJRActionPerformed

    private void BtnPJRKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJRKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJRKeyPressed

    private void LainRambutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainRambutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainRambutActionPerformed

    private void LainMandiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainMandiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainMandiActionPerformed

    private void KadarGulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KadarGulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_KadarGulaActionPerformed

    private void LainGulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainGulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainGulaActionPerformed

    private void LainIBSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainIBSActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainIBSActionPerformed

    private void BtnPetugas1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugas1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugas1KeyPressed

    private void BtnPetugas1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugas1ActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugas1ActionPerformed

    private void KdPetugas1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugas1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugas1KeyPressed

    private void TPasien2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasien2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TPasien2KeyPressed

    private void TNoRM2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRM2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRM2KeyPressed

    private void TNoRw2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRw2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRw2KeyPressed

    private void LainCuciActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainCuciActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainCuciActionPerformed

    private void LainSterilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainSterilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainSterilActionPerformed

    private void LainSkinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainSkinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainSkinActionPerformed

    private void LainPersonilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainPersonilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainPersonilActionPerformed

    private void LainLukaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainLukaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainLukaActionPerformed

    private void LainNaclActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainNaclActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainNaclActionPerformed

    private void LainNutrisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainNutrisiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainNutrisiActionPerformed

    private void LainPendidikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainPendidikanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainPendidikanActionPerformed

    private void KdAuditor1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditor1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditor1KeyPressed

    private void BtnAuditor1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditor1ActionPerformed
        auditor.isCek();
        auditor.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        auditor.setLocationRelativeTo(internalFrame1);
        auditor.setAlwaysOnTop(false);
        auditor.setVisible(true);
    }//GEN-LAST:event_BtnAuditor1ActionPerformed

    private void BtnAuditor1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditor1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditor1KeyPressed

    private void KdPJR1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR1KeyPressed

    private void BtnPJR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR1ActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJR1ActionPerformed

    private void BtnPJR1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR1KeyPressed

    private void LainTehnikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainTehnikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainTehnikActionPerformed

    private void LainSarungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainSarungActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainSarungActionPerformed

    private void BtnPetugas4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugas4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugas4KeyPressed

    private void BtnPetugas4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugas4ActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugas4ActionPerformed

    private void KdPetugas4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugas4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugas4KeyPressed

    private void TPasien5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasien5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TPasien5KeyPressed

    private void TNoRM5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRM5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRM5KeyPressed

    private void TNoRw5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRw5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRw5KeyPressed

    private void cmbPersonilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPersonilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbPersonilActionPerformed

    private void cmbLukaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLukaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbLukaActionPerformed

    private void LainHand1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainHand1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainHand1ActionPerformed

    private void LainBedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainBedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainBedActionPerformed

    private void LainOralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainOralActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainOralActionPerformed

    private void LainSuctionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainSuctionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainSuctionActionPerformed

    private void LainKateterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainKateterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainKateterActionPerformed

    private void LainSelangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainSelangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainSelangActionPerformed

    private void LainTubingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainTubingActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainTubingActionPerformed

    private void LainKajianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainKajianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainKajianActionPerformed

    private void LainAPDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainAPDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainAPDActionPerformed

    private void LainRutinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainRutinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainRutinActionPerformed

    private void LainPepticActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainPepticActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainPepticActionPerformed

    private void LainDVTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainDVTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainDVTActionPerformed

    private void KdAuditor2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditor2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditor2KeyPressed

    private void BtnAuditor2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditor2ActionPerformed
        auditor.isCek();
        auditor.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        auditor.setLocationRelativeTo(internalFrame1);
        auditor.setAlwaysOnTop(false);
        auditor.setVisible(true);
    }//GEN-LAST:event_BtnAuditor2ActionPerformed

    private void BtnAuditor2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditor2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditor2KeyPressed

    private void KdPJR2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR2KeyPressed

    private void BtnPJR2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR2ActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJR2ActionPerformed

    private void BtnPJR2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR2KeyPressed

    private void LainHand2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainHand2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainHand2ActionPerformed

    private void LainInvasif1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInvasif1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInvasif1ActionPerformed

    private void LainInvasif2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInvasif2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInvasif2ActionPerformed

    private void LainInvasif3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInvasif3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInvasif3ActionPerformed

    private void LainAntisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainAntisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainAntisActionPerformed

    private void LainInsersi1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInsersi1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInsersi1ActionPerformed

    private void LainInsersi2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInsersi2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInsersi2ActionPerformed

    private void LainInsersi3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInsersi3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInsersi3ActionPerformed

    private void LainInsersi4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInsersi4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInsersi4ActionPerformed

    private void LainInsersi5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInsersi5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInsersi5ActionPerformed

    private void LainInsersi6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInsersi6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInsersi6ActionPerformed

    private void LainObserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainObserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainObserActionPerformed

    private void LainHand3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainHand3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainHand3ActionPerformed

    private void cmbTehnikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTehnikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTehnikActionPerformed

    private void LainInfeksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainInfeksiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainInfeksiActionPerformed

    private void LainIVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainIVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainIVActionPerformed

    private void cmbIVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbIVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbIVActionPerformed

    private void LainPemilihanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainPemilihanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainPemilihanActionPerformed

    private void KdAuditor3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditor3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditor3KeyPressed

    private void BtnAuditor3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditor3ActionPerformed
        auditor.isCek();
        auditor.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        auditor.setLocationRelativeTo(internalFrame1);
        auditor.setAlwaysOnTop(false);
        auditor.setVisible(true);
    }//GEN-LAST:event_BtnAuditor3ActionPerformed

    private void BtnAuditor3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditor3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditor3KeyPressed

    private void KdPJR3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR3KeyPressed

    private void BtnPJR3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR3ActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJR3ActionPerformed

    private void BtnPJR3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR3KeyPressed

    private void KdAuditor4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditor4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditor4KeyPressed

    private void BtnAuditor4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditor4ActionPerformed
        auditor.isCek();
        auditor.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        auditor.setLocationRelativeTo(internalFrame1);
        auditor.setAlwaysOnTop(false);
        auditor.setVisible(true);
    }//GEN-LAST:event_BtnAuditor4ActionPerformed

    private void BtnAuditor4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditor4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditor4KeyPressed

    private void KdPJR4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR4KeyPressed

    private void BtnPJR4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR4ActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJR4ActionPerformed

    private void BtnPJR4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR4KeyPressed

    private void KdPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KdPetugasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugasActionPerformed

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
//        Valid.pindah(evt,TCari,Jam);
    }//GEN-LAST:event_TanggalKeyPressed

    private void JamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamKeyPressed
        Valid.pindah(evt,Tanggal,Menit);
    }//GEN-LAST:event_JamKeyPressed

    private void MenitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitKeyPressed
        Valid.pindah(evt,Jam,Detik);
    }//GEN-LAST:event_MenitKeyPressed

    private void DetikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikKeyPressed
//        Valid.pindah(evt,Menit,btnPetugas);
    }//GEN-LAST:event_DetikKeyPressed

    private void TanggalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TanggalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TanggalActionPerformed

    private void JamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JamActionPerformed

    private void Tanggal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal1ActionPerformed

    private void Tanggal1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal1KeyPressed

    private void Jam1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam1ActionPerformed

    private void Jam1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam1KeyPressed

    private void Menit1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit1KeyPressed

    private void Detik1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik1KeyPressed

    private void Tanggal2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal2ActionPerformed

    private void Tanggal2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal2KeyPressed

    private void Jam2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam2ActionPerformed

    private void Jam2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam2KeyPressed

    private void Menit2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit2KeyPressed

    private void Detik2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik2KeyPressed

    private void Tanggal3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal3ActionPerformed

    private void Tanggal3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal3KeyPressed

    private void Jam3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam3ActionPerformed

    private void Jam3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam3KeyPressed

    private void Menit3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit3KeyPressed

    private void Detik3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik3KeyPressed

    private void Tanggal4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal4ActionPerformed

    private void Tanggal4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal4KeyPressed

    private void Jam4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam4ActionPerformed

    private void Jam4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam4KeyPressed

    private void Menit4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit4KeyPressed

    private void Detik4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik4KeyPressed

    private void ChkInputISKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputISKActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputISKActionPerformed

    private void tbISKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbISKMouseClicked
        if(tabModeISK.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbISKMouseClicked

    private void tbISKKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbISKKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbISKKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tampil();
        tampil1();
        tampil2();
        tampil3();
        tampil4();
    }//GEN-LAST:event_formWindowOpened

    private void ChkInputIDOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputIDOActionPerformed
        isForm1();
    }//GEN-LAST:event_ChkInputIDOActionPerformed

    private void tbIDOMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbIDOMouseClicked
       if(tabModeIDO.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbIDOMouseClicked

    private void tbIDOKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbIDOKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbIDOKeyPressed

    private void tbVAPMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbVAPMouseClicked
        if(tabModeVAP.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbVAPMouseClicked

    private void tbVAPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbVAPKeyPressed
//        if(tabModeVAP.getRowCount()!=0){
//            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
//                try {
//                    getData();
//                } catch (java.lang.NullPointerException e) {
//                }
//            }
//        }
    }//GEN-LAST:event_tbVAPKeyPressed

    private void ChkInputVAPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputVAPActionPerformed
        isForm2();
    }//GEN-LAST:event_ChkInputVAPActionPerformed

    private void ChkInputIADPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputIADPActionPerformed
        isForm3();
    }//GEN-LAST:event_ChkInputIADPActionPerformed

    private void tbIADPMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbIADPMouseClicked
        if(tabModeIADP.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbIADPMouseClicked

    private void tbIADPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbIADPKeyPressed
        if(tabModeIADP.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbIADPKeyPressed

    private void ChkInputPhlebActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputPhlebActionPerformed
        isForm4();
    }//GEN-LAST:event_ChkInputPhlebActionPerformed

    private void tbPhlebMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPhlebMouseClicked
        if(tabModePhleb.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbPhlebMouseClicked

    private void tbPhlebKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPhlebKeyPressed
        if(tabModePhleb.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbPhlebKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        if (TabRawat.getSelectedIndex()==0){
            Valid.tabelKosong(tabModeISK);
            try{
                ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                        + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                        + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                        + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                        + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                        + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                        + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'ISK'"
                );

                try{
                    rs=ps.executeQuery();
                    while(rs.next()){
                            tabModeISK.addRow(new String[]{
                                rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                                rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("q4"),rs.getString("c4"),
                                rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("q7"),rs.getString("c7"),
                                rs.getString("q8"),rs.getString("c8"),rs.getString("q9"),rs.getString("c9"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                            });
                        }
                }catch (Exception e) {
                    System.out.println("Notif : "+e);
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
        }else if (TabRawat.getSelectedIndex()==1) {
             Valid.tabelKosong(tabModeIDO);
            try{
                ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                        + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                        + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                        + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                        + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                        + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                        + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'IDO'"
                );

                try{
                    rs=ps.executeQuery();
                    while(rs.next()){
                            tabModeIDO.addRow(new String[]{
                                rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                                rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("c4"),
                                rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("q7"),rs.getString("c7"),
                                rs.getString("q8"),rs.getString("c8"),rs.getString("q9"),rs.getString("c9"),rs.getString("q10"),rs.getString("c10"),rs.getString("q11"),rs.getString("c11"),
                                rs.getString("q12"),rs.getString("c12"),rs.getString("q13"),rs.getString("c13"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                            });
                        }
                }catch (Exception e) {
                    System.out.println("Notif : "+e);
                }finally{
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
        }else if (TabRawat.getSelectedIndex()==2) {
             Valid.tabelKosong(tabModeVAP);
            try{
                ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                        + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                        + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                        + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                        + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                        + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                        + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'VAP'"
                );

                try{
                    rs=ps.executeQuery();
                    while(rs.next()){
                            tabModeVAP.addRow(new String[]{
                                rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                                rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("q4"),rs.getString("c4"),
                                rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("q7"),rs.getString("c7"),
                                rs.getString("q8"),rs.getString("c8"),rs.getString("q9"),rs.getString("c9"),rs.getString("q10"),rs.getString("c10"),rs.getString("q11"),rs.getString("c11"),
                                rs.getString("q12"),rs.getString("c12"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                            });
                        }
                }catch (Exception e) {
                    System.out.println("Notif : "+e);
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
        }else if (TabRawat.getSelectedIndex()==3) {
             Valid.tabelKosong(tabModeIADP);
            try{
                ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                        + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                        + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                        + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                        + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                        + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                        + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'IADP'"
                );

                try{
                    rs=ps.executeQuery();
                    while(rs.next()){
                            tabModeIADP.addRow(new String[]{
                                rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                                rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("q4"),rs.getString("c4"),
                                rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("q7"),rs.getString("c7"),
                                rs.getString("q8"),rs.getString("c8"),rs.getString("q9"),rs.getString("c9"),rs.getString("q10"),rs.getString("c10"),rs.getString("q11"),rs.getString("c11"),
                                rs.getString("q12"),rs.getString("c12"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                            });
                        }
                }catch (Exception e) {
                    System.out.println("Notif : "+e);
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
        }else if (TabRawat.getSelectedIndex()==4) {
            try{
                Valid.tabelKosong(tabModePhleb);
                ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                        + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                        + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                        + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                        + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                        + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                        + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'PHLEBITIS'"
                );

                try{
                    rs=ps.executeQuery();
                    while(rs.next()){
                            tabModePhleb.addRow(new String[]{
                                rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                                rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("q4"),rs.getString("c4"),
                                rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                            });
                        }
                }catch (Exception e) {
                    System.out.println("Notif : "+e);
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
        }
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            tampils();
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            //            Valid.pindah(evt, TCari, BtnPrint);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void MnCetakISKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakISKActionPerformed
        if(tbISK.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbISK.getValueAt(tbISK.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbISK.getValueAt(tbISK.getSelectedRow(),25).toString()+"\nID "+(finger.equals("")?tbISK.getValueAt(tbISK.getSelectedRow(),24).toString():finger)+"\n"+Valid.SetTgl3(tbISK.getValueAt(tbISK.getSelectedRow(),2).toString()));
            param.put("finger1","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbISK.getValueAt(tbISK.getSelectedRow(),27).toString()+"\nID "+(finger.equals("")?tbISK.getValueAt(tbISK.getSelectedRow(),26).toString():finger)+"\n"+Valid.SetTgl3(tbISK.getValueAt(tbISK.getSelectedRow(),2).toString()));
            
            Valid.MyReportqry("rptCetakKepatuhanISK.jasper","report","::[ Laporan Kepatuhan Bundle ISK ]::",
                "SELECT assesmen_bundle.*, petugas.nama, pasien.nm_pasien, pasien.jk,pasien.tgl_lahir FROM assesmen_bundle\n" +
                "INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat\n" +
                "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis\n" +
                "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle='ISK' "+
                "and assesmen_bundle.no_rawat='"+tbISK.getValueAt(tbISK.getSelectedRow(),0).toString()+"' "+
                "and assesmen_bundle.tanggal='"+tbISK.getValueAt(tbISK.getSelectedRow(),2).toString()+"'",param);
        }
    }//GEN-LAST:event_MnCetakISKActionPerformed

    private void MnCetakIDOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakIDOActionPerformed
        if(tbIDO.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbIDO.getValueAt(tbIDO.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbIDO.getValueAt(tbIDO.getSelectedRow(),32).toString()+"\nID "+(finger.equals("")?tbIDO.getValueAt(tbIDO.getSelectedRow(),31).toString():finger)+"\n"+Valid.SetTgl3(tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString()));
            param.put("finger1","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbIDO.getValueAt(tbIDO.getSelectedRow(),34).toString()+"\nID "+(finger.equals("")?tbIDO.getValueAt(tbIDO.getSelectedRow(),33).toString():finger)+"\n"+Valid.SetTgl3(tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString()));
            
            Valid.MyReportqry("rptCetakKepatuhanIDO.jasper","report","::[ Laporan Kepatuhan Bundle IDO ]::",
                "SELECT assesmen_bundle.*, petugas.nama, pasien.nm_pasien, pasien.jk,pasien.tgl_lahir FROM assesmen_bundle\n" +
                "INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat\n" +
                "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis\n" +
                "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle='IDO' "+
                "and assesmen_bundle.no_rawat='"+tbIDO.getValueAt(tbIDO.getSelectedRow(),0).toString()+"' "+
                "and assesmen_bundle.tanggal='"+tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString()+"'",param);
        }
    }//GEN-LAST:event_MnCetakIDOActionPerformed

    private void MnCetakVAPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakVAPActionPerformed
        if(tbVAP.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbVAP.getValueAt(tbVAP.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbVAP.getValueAt(tbVAP.getSelectedRow(),31).toString()+"\nID "+(finger.equals("")?tbVAP.getValueAt(tbVAP.getSelectedRow(),30).toString():finger)+"\n"+Valid.SetTgl3(tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString()));
            param.put("finger1","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbVAP.getValueAt(tbVAP.getSelectedRow(),33).toString()+"\nID "+(finger.equals("")?tbVAP.getValueAt(tbVAP.getSelectedRow(),32).toString():finger)+"\n"+Valid.SetTgl3(tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString()));
            
            Valid.MyReportqry("rptCetakKepatuhanVAP.jasper","report","::[ Laporan Kepatuhan Bundle VAP ]::",
                "SELECT assesmen_bundle.*, petugas.nama, pasien.nm_pasien, pasien.jk,pasien.tgl_lahir FROM assesmen_bundle\n" +
                "INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat\n" +
                "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis\n" +
                "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle='VAP' "+
                "and assesmen_bundle.no_rawat='"+tbVAP.getValueAt(tbVAP.getSelectedRow(),0).toString()+"' "+
                "and assesmen_bundle.tanggal='"+tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString()+"'",param);
        }
    }//GEN-LAST:event_MnCetakVAPActionPerformed

    private void MnCetakIADPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakIADPActionPerformed
        if(tbIADP.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbIADP.getValueAt(tbIADP.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbIADP.getValueAt(tbIADP.getSelectedRow(),31).toString()+"\nID "+(finger.equals("")?tbIADP.getValueAt(tbIADP.getSelectedRow(),30).toString():finger)+"\n"+Valid.SetTgl3(tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString()));
            param.put("finger1","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbIADP.getValueAt(tbIADP.getSelectedRow(),33).toString()+"\nID "+(finger.equals("")?tbIADP.getValueAt(tbIADP.getSelectedRow(),32).toString():finger)+"\n"+Valid.SetTgl3(tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString()));
            
            Valid.MyReportqry("rptCetakKepatuhanIADP.jasper","report","::[ Laporan Kepatuhan Bundle IADP ]::",
                "SELECT assesmen_bundle.*, petugas.nama, pasien.nm_pasien, pasien.jk,pasien.tgl_lahir FROM assesmen_bundle\n" +
                "INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat\n" +
                "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis\n" +
                "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle='IADP' "+
                "and assesmen_bundle.no_rawat='"+tbIADP.getValueAt(tbIADP.getSelectedRow(),0).toString()+"' "+
                "and assesmen_bundle.tanggal='"+tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString()+"'",param);
        }
    }//GEN-LAST:event_MnCetakIADPActionPerformed

    private void MnCetakPhlebActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakPhlebActionPerformed
        if(tbPhleb.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbPhleb.getValueAt(tbPhleb.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbPhleb.getValueAt(tbPhleb.getSelectedRow(),19).toString()+"\nID "+(finger.equals("")?tbPhleb.getValueAt(tbPhleb.getSelectedRow(),18).toString():finger)+"\n"+Valid.SetTgl3(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString()));
            param.put("finger1","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbPhleb.getValueAt(tbPhleb.getSelectedRow(),21).toString()+"\nID "+(finger.equals("")?tbPhleb.getValueAt(tbPhleb.getSelectedRow(),20).toString():finger)+"\n"+Valid.SetTgl3(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString()));
            
            Valid.MyReportqry("rptCetakKepatuhanPhleb.jasper","report","::[ Laporan Kepatuhan Bundle Phlebitis ]::",
                "SELECT assesmen_bundle.*, petugas.nama, pasien.nm_pasien, pasien.jk,pasien.tgl_lahir FROM assesmen_bundle\n" +
                "INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat\n" +
                "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis\n" +
                "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle='PHLEBITIS' "+
                "and assesmen_bundle.no_rawat='"+tbPhleb.getValueAt(tbPhleb.getSelectedRow(),0).toString()+"' "+
                "and assesmen_bundle.tanggal='"+tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString()+"'",param);
        }
    }//GEN-LAST:event_MnCetakPhlebActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMAsesmenBundle dialog = new RMAsesmenBundle(new javax.swing.JFrame(), true);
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
    private widget.Button BtnAuditor;
    private widget.Button BtnAuditor1;
    private widget.Button BtnAuditor2;
    private widget.Button BtnAuditor3;
    private widget.Button BtnAuditor4;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar3;
    private widget.Button BtnPJR;
    private widget.Button BtnPJR1;
    private widget.Button BtnPJR2;
    private widget.Button BtnPJR3;
    private widget.Button BtnPJR4;
    private widget.Button BtnPetugas;
    private widget.Button BtnPetugas1;
    private widget.Button BtnPetugas2;
    private widget.Button BtnPetugas3;
    private widget.Button BtnPetugas4;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInputIADP;
    private widget.CekBox ChkInputIDO;
    private widget.CekBox ChkInputISK;
    private widget.CekBox ChkInputPhleb;
    private widget.CekBox ChkInputVAP;
    private widget.CekBox ChkKejadian;
    private widget.CekBox ChkKejadian1;
    private widget.CekBox ChkKejadian2;
    private widget.CekBox ChkKejadian3;
    private widget.CekBox ChkKejadian4;
    private widget.ComboBox Detik;
    private widget.ComboBox Detik1;
    private widget.ComboBox Detik2;
    private widget.ComboBox Detik3;
    private widget.ComboBox Detik4;
    private widget.PanelBiasa FormInput10;
    private widget.panelisi FormInput11;
    private widget.PanelBiasa FormInput12;
    private widget.panelisi FormInput13;
    private widget.PanelBiasa FormInput4;
    private widget.panelisi FormInput5;
    private widget.PanelBiasa FormInput6;
    private widget.panelisi FormInput7;
    private widget.PanelBiasa FormInput8;
    private widget.panelisi FormInput9;
    private widget.InternalFrame IDAP;
    private widget.InternalFrame IDO;
    private widget.InternalFrame ISK;
    private widget.ComboBox Jam;
    private widget.ComboBox Jam1;
    private widget.ComboBox Jam2;
    private widget.ComboBox Jam3;
    private widget.ComboBox Jam4;
    private widget.TextBox KadarGula;
    private widget.TextBox KdAuditor;
    private widget.TextBox KdAuditor1;
    private widget.TextBox KdAuditor2;
    private widget.TextBox KdAuditor3;
    private widget.TextBox KdAuditor4;
    private widget.TextBox KdPJR;
    private widget.TextBox KdPJR1;
    private widget.TextBox KdPJR2;
    private widget.TextBox KdPJR3;
    private widget.TextBox KdPJR4;
    private widget.TextBox KdPetugas;
    private widget.TextBox KdPetugas1;
    private widget.TextBox KdPetugas2;
    private widget.TextBox KdPetugas3;
    private widget.TextBox KdPetugas4;
    private widget.Label LCount2;
    private widget.TextBox LainAPD;
    private widget.TextBox LainAntis;
    private widget.TextBox LainAseptik;
    private widget.TextBox LainBed;
    private widget.TextBox LainCuci;
    private widget.TextBox LainDVT;
    private widget.TextBox LainGula;
    private widget.TextBox LainHand;
    private widget.TextBox LainHand1;
    private widget.TextBox LainHand2;
    private widget.TextBox LainHand3;
    private widget.TextBox LainIBS;
    private widget.TextBox LainIV;
    private widget.TextBox LainInfeksi;
    private widget.TextBox LainInsersi1;
    private widget.TextBox LainInsersi2;
    private widget.TextBox LainInsersi3;
    private widget.TextBox LainInsersi4;
    private widget.TextBox LainInsersi5;
    private widget.TextBox LainInsersi6;
    private widget.TextBox LainInvasif1;
    private widget.TextBox LainInvasif2;
    private widget.TextBox LainInvasif3;
    private widget.TextBox LainKajian;
    private widget.TextBox LainKateter;
    private widget.TextBox LainLantai;
    private widget.TextBox LainLuka;
    private widget.TextBox LainMandi;
    private widget.TextBox LainMelepas;
    private widget.TextBox LainNacl;
    private widget.TextBox LainNutrisi;
    private widget.TextBox LainObser;
    private widget.TextBox LainOral;
    private widget.TextBox LainPemeliharaan;
    private widget.TextBox LainPemilihan;
    private widget.TextBox LainPendidikan;
    private widget.TextBox LainPengambilan;
    private widget.TextBox LainPeptic;
    private widget.TextBox LainPersonil;
    private widget.TextBox LainRambut;
    private widget.TextBox LainRendah;
    private widget.TextBox LainRusak;
    private widget.TextBox LainRutin;
    private widget.TextBox LainSarung;
    private widget.TextBox LainSelang;
    private widget.TextBox LainSkin;
    private widget.TextBox LainSteril;
    private widget.TextBox LainSuction;
    private widget.TextBox LainTehnik;
    private widget.TextBox LainTubing;
    private widget.TextBox LainUrine;
    private widget.ComboBox Menit;
    private widget.ComboBox Menit1;
    private widget.ComboBox Menit2;
    private widget.ComboBox Menit3;
    private widget.ComboBox Menit4;
    private javax.swing.JMenuItem MnCetakIADP;
    private javax.swing.JMenuItem MnCetakIDO;
    private javax.swing.JMenuItem MnCetakISK;
    private javax.swing.JMenuItem MnCetakPhleb;
    private javax.swing.JMenuItem MnCetakVAP;
    private widget.TextBox NmAuditor;
    private widget.TextBox NmAuditor1;
    private widget.TextBox NmAuditor2;
    private widget.TextBox NmAuditor3;
    private widget.TextBox NmAuditor4;
    private widget.TextBox NmPJR;
    private widget.TextBox NmPJR1;
    private widget.TextBox NmPJR2;
    private widget.TextBox NmPJR3;
    private widget.TextBox NmPJR4;
    private widget.TextBox NmPetugas;
    private widget.TextBox NmPetugas1;
    private widget.TextBox NmPetugas2;
    private widget.TextBox NmPetugas3;
    private widget.TextBox NmPetugas4;
    private javax.swing.JPanel PanelInput;
    private javax.swing.JPanel PanelInput4;
    private javax.swing.JPanel PanelInput5;
    private javax.swing.JPanel PanelInput6;
    private javax.swing.JPanel PanelInput7;
    private javax.swing.JPanel PanelInput8;
    private widget.TextBox Pekerjaan;
    private widget.InternalFrame Phlebitis;
    private widget.ScrollPane ScrollDO;
    private widget.ScrollPane ScrollIADP;
    private widget.ScrollPane ScrollISK;
    private widget.ScrollPane ScrollPhleb;
    private widget.ScrollPane ScrollVAP;
    private widget.TextBox TNoRM1;
    private widget.TextBox TNoRM2;
    private widget.TextBox TNoRM3;
    private widget.TextBox TNoRM4;
    private widget.TextBox TNoRM5;
    private widget.TextBox TNoRw1;
    private widget.TextBox TNoRw2;
    private widget.TextBox TNoRw3;
    private widget.TextBox TNoRw4;
    private widget.TextBox TNoRw5;
    private widget.TextBox TPasien1;
    private widget.TextBox TPasien2;
    private widget.TextBox TPasien3;
    private widget.TextBox TPasien4;
    private widget.TextBox TPasien5;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal Tanggal;
    private widget.Tanggal Tanggal1;
    private widget.Tanggal Tanggal2;
    private widget.Tanggal Tanggal3;
    private widget.Tanggal Tanggal4;
    private widget.TextBox TglLahir1;
    private widget.TextBox TglLahir2;
    private widget.TextBox TglLahir3;
    private widget.TextBox TglLahir4;
    private widget.TextBox TglLahir5;
    private widget.InternalFrame VAP;
    private javax.swing.ButtonGroup buttonGroup1;
    private widget.ComboBox cmbAPD;
    private widget.ComboBox cmbAntis;
    private widget.ComboBox cmbAseptik;
    private widget.ComboBox cmbBed;
    private widget.ComboBox cmbCuci;
    private widget.ComboBox cmbDVT;
    private widget.ComboBox cmbGula;
    private widget.ComboBox cmbHand;
    private widget.ComboBox cmbHand1;
    private widget.ComboBox cmbHand2;
    private widget.ComboBox cmbHand3;
    private widget.ComboBox cmbIBS;
    private widget.ComboBox cmbIV;
    private widget.ComboBox cmbInfeksi;
    private widget.ComboBox cmbInsersi1;
    private widget.ComboBox cmbInsersi2;
    private widget.ComboBox cmbInsersi3;
    private widget.ComboBox cmbInsersi4;
    private widget.ComboBox cmbInsersi5;
    private widget.ComboBox cmbInsersi6;
    private widget.ComboBox cmbInvasif1;
    private widget.ComboBox cmbInvasif2;
    private widget.ComboBox cmbInvasif3;
    private widget.ComboBox cmbKajian;
    private widget.ComboBox cmbKateter;
    private widget.ComboBox cmbLantai;
    private widget.ComboBox cmbLuka;
    private widget.ComboBox cmbMandi;
    private widget.ComboBox cmbMelepas;
    private widget.ComboBox cmbNacl;
    private widget.ComboBox cmbNutrisi;
    private widget.ComboBox cmbObser;
    private widget.ComboBox cmbOral;
    private widget.ComboBox cmbPemeliharaan;
    private widget.ComboBox cmbPemilihan;
    private widget.ComboBox cmbPendidikan;
    private widget.ComboBox cmbPengambilan;
    private widget.ComboBox cmbPeptic;
    private widget.ComboBox cmbPersonil;
    private widget.ComboBox cmbRambut;
    private widget.ComboBox cmbRendah;
    private widget.ComboBox cmbRusak;
    private widget.ComboBox cmbRutin;
    private widget.ComboBox cmbSarung;
    private widget.ComboBox cmbSelang;
    private widget.ComboBox cmbSkin;
    private widget.ComboBox cmbSteril;
    private widget.ComboBox cmbSuction;
    private widget.ComboBox cmbTehnik;
    private widget.ComboBox cmbTubing;
    private widget.ComboBox cmbUrine;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame6;
    private widget.InternalFrame internalFrame7;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel17;
    private widget.Label jLabel20;
    private widget.Label jLabel22;
    private widget.Label jLabel275;
    private widget.Label jLabel276;
    private widget.Label jLabel277;
    private widget.Label jLabel278;
    private widget.Label jLabel279;
    private widget.Label jLabel280;
    private widget.Label jLabel281;
    private widget.Label jLabel282;
    private widget.Label jLabel283;
    private widget.Label jLabel284;
    private widget.Label jLabel285;
    private widget.Label jLabel286;
    private widget.Label jLabel287;
    private widget.Label jLabel288;
    private widget.Label jLabel289;
    private widget.Label jLabel290;
    private widget.Label jLabel291;
    private widget.Label jLabel292;
    private widget.Label jLabel293;
    private widget.Label jLabel294;
    private widget.Label jLabel295;
    private widget.Label jLabel296;
    private widget.Label jLabel297;
    private widget.Label jLabel298;
    private widget.Label jLabel299;
    private widget.Label jLabel300;
    private widget.Label jLabel301;
    private widget.Label jLabel302;
    private widget.Label jLabel303;
    private widget.Label jLabel304;
    private widget.Label jLabel305;
    private widget.Label jLabel306;
    private widget.Label jLabel307;
    private widget.Label jLabel308;
    private widget.Label jLabel309;
    private widget.Label jLabel310;
    private widget.Label jLabel311;
    private widget.Label jLabel312;
    private widget.Label jLabel313;
    private widget.Label jLabel314;
    private widget.Label jLabel315;
    private widget.Label jLabel316;
    private widget.Label jLabel317;
    private widget.Label jLabel318;
    private widget.Label jLabel319;
    private widget.Label jLabel320;
    private widget.Label jLabel321;
    private widget.Label jLabel322;
    private widget.Label jLabel347;
    private widget.Label jLabel348;
    private widget.Label jLabel349;
    private widget.Label jLabel350;
    private widget.Label jLabel351;
    private widget.Label jLabel352;
    private widget.Label jLabel359;
    private widget.Label jLabel360;
    private widget.Label jLabel361;
    private widget.Label jLabel362;
    private widget.Label jLabel363;
    private widget.Label jLabel364;
    private widget.Label jLabel365;
    private widget.Label jLabel366;
    private widget.Label jLabel367;
    private widget.Label jLabel368;
    private widget.Label jLabel369;
    private widget.Label jLabel370;
    private widget.Label jLabel371;
    private widget.Label jLabel372;
    private widget.Label jLabel373;
    private widget.Label jLabel374;
    private widget.Label jLabel375;
    private widget.Label jLabel376;
    private widget.Label jLabel377;
    private widget.Label jLabel378;
    private widget.Label jLabel379;
    private widget.Label jLabel380;
    private widget.Label jLabel381;
    private widget.Label jLabel382;
    private widget.Label jLabel383;
    private widget.Label jLabel384;
    private widget.Label jLabel385;
    private widget.Label jLabel386;
    private widget.Label jLabel387;
    private widget.Label jLabel388;
    private widget.Label jLabel389;
    private widget.Label jLabel390;
    private widget.Label jLabel391;
    private widget.Label jLabel392;
    private widget.Label jLabel393;
    private widget.Label jLabel394;
    private widget.Label jLabel395;
    private widget.Label jLabel396;
    private widget.Label jLabel397;
    private widget.Label jLabel398;
    private widget.Label jLabel399;
    private widget.Label jLabel400;
    private widget.Label jLabel401;
    private widget.Label jLabel402;
    private widget.Label jLabel403;
    private widget.Label jLabel404;
    private widget.Label jLabel405;
    private widget.Label jLabel406;
    private widget.Label jLabel407;
    private widget.Label jLabel408;
    private widget.Label jLabel409;
    private widget.Label jLabel410;
    private widget.Label jLabel411;
    private widget.Label jLabel412;
    private widget.Label jLabel413;
    private widget.Label jLabel414;
    private widget.Label jLabel415;
    private widget.Label jLabel416;
    private widget.Label jLabel417;
    private widget.Label jLabel418;
    private widget.Label jLabel419;
    private widget.Label jLabel420;
    private widget.Label jLabel421;
    private widget.Label jLabel422;
    private widget.Label jLabel423;
    private widget.Label jLabel424;
    private widget.Label jLabel5;
    private widget.Label jLabel9;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JPopupMenu jPopupMenu2;
    private javax.swing.JPopupMenu jPopupMenu3;
    private javax.swing.JPopupMenu jPopupMenu4;
    private javax.swing.JPopupMenu jPopupMenu5;
    private widget.Label label12;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.Label label19;
    private widget.Label label21;
    private widget.Label label22;
    private widget.Label label23;
    private widget.Label label24;
    private widget.panelisi panelGlass13;
    private widget.ScrollPane scrollInput3;
    private widget.ScrollPane scrollInput4;
    private widget.ScrollPane scrollInput5;
    private widget.ScrollPane scrollInput6;
    private widget.ScrollPane scrollInput7;
    private widget.Table tbIADP;
    private widget.Table tbIDO;
    private widget.Table tbISK;
    private widget.Table tbPhleb;
    private widget.Table tbVAP;
    // End of variables declaration//GEN-END:variables

    public void tampil(){
        Valid.tabelKosong(tabModeISK);
        try{
            ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                    + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                    + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                    + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                    + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                    + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'ISK' AND assesmen_bundle.no_rawat=?"
            );
        
            try{
                ps.setString(1,TNoRw1.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeISK.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString(1),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                            rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("q4"),rs.getString("c4"),
                            rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("q7"),rs.getString("c7"),
                            rs.getString("q8"),rs.getString("c8"),rs.getString("q9"),rs.getString("c9"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                        });
                    }
            }catch (Exception e) {
                System.out.println("Notif : "+e);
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
        }
    
    public void tampil1(){
        Valid.tabelKosong(tabModeIDO);
        try{
            ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                    + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                    + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                    + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                    + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                    + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'IDO' AND assesmen_bundle.no_rawat=?"
            );
        
            try{
                ps.setString(1,TNoRw2.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeIDO.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                            rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("c4"),
                            rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("q7"),rs.getString("c7"),
                            rs.getString("q8"),rs.getString("c8"),rs.getString("q9"),rs.getString("c9"),rs.getString("q10"),rs.getString("c10"),rs.getString("q11"),rs.getString("c11"),
                            rs.getString("q12"),rs.getString("c12"),rs.getString("q13"),rs.getString("c13"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                        });
                    }
            }catch (Exception e) {
                System.out.println("Notif : "+e);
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
        }
    
    
    public void tampil2(){
        Valid.tabelKosong(tabModeVAP);
        try{
            ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                    + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                    + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                    + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                    + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                    + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'VAP' AND assesmen_bundle.no_rawat=?"
            );
        
            try{
                ps.setString(1,TNoRw3.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeVAP.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                            rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("q4"),rs.getString("c4"),
                            rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("q7"),rs.getString("c7"),
                            rs.getString("q8"),rs.getString("c8"),rs.getString("q9"),rs.getString("c9"),rs.getString("q10"),rs.getString("c10"),rs.getString("q11"),rs.getString("c11"),
                            rs.getString("q12"),rs.getString("c12"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                        });
                    }
            }catch (Exception e) {
                System.out.println("Notif : "+e);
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
        }
    
    
    public void tampil3(){
        Valid.tabelKosong(tabModeIADP);
        try{
            ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                    + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                    + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                    + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                    + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                    + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'IADP' AND assesmen_bundle.no_rawat=?"
            );
        
            try{
                ps.setString(1,TNoRw4.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeIADP.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                            rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("q4"),rs.getString("c4"),
                            rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("q7"),rs.getString("c7"),
                            rs.getString("q8"),rs.getString("c8"),rs.getString("q9"),rs.getString("c9"),rs.getString("q10"),rs.getString("c10"),rs.getString("q11"),rs.getString("c11"),
                            rs.getString("q12"),rs.getString("c12"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                        });
                    }
            }catch (Exception e) {
                System.out.println("Notif : "+e);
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
        }
    
    public void tampil4(){
        Valid.tabelKosong(tabModePhleb);
        try{
            ps=koneksi.prepareStatement("SELECT assesmen_bundle.no_rawat,assesmen_bundle.tanggal,assesmen_bundle.nip,assesmen_bundle.auditor,assesmen_bundle.nm_auditor,assesmen_bundle.penjab,assesmen_bundle.nm_penjab,assesmen_bundle.bundle,"
                    + "assesmen_bundle.q1,assesmen_bundle.c1,assesmen_bundle.q2,assesmen_bundle.c2,assesmen_bundle.q3,assesmen_bundle.c3,assesmen_bundle.q4,assesmen_bundle.c4,"
                    + "assesmen_bundle.q5,assesmen_bundle.c5,assesmen_bundle.q6,assesmen_bundle.c6,assesmen_bundle.q7,assesmen_bundle.c7,assesmen_bundle.q8,assesmen_bundle.c8,"
                    + "assesmen_bundle.q9,assesmen_bundle.c9,assesmen_bundle.q10,assesmen_bundle.c10,assesmen_bundle.q11,assesmen_bundle.c11,assesmen_bundle.q12,assesmen_bundle.c12,"
                    + "assesmen_bundle.q13,assesmen_bundle.c13,petugas.nama,pasien.nm_pasien "
                    + "from assesmen_bundle INNER JOIN reg_periksa ON assesmen_bundle.no_rawat=reg_periksa.no_rawat INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN petugas ON assesmen_bundle.nip=petugas.nip WHERE assesmen_bundle.bundle = 'PHLEBITIS' AND assesmen_bundle.no_rawat=?"
            );
        
            try{
                ps.setString(1,TNoRw5.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModePhleb.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("bundle"),
                            rs.getString("q1"),rs.getString("c1"),rs.getString("q2"),rs.getString("c2"),rs.getString("q3"),rs.getString("c3"),rs.getString("q4"),rs.getString("c4"),
                            rs.getString("q5"),rs.getString("c5"),rs.getString("q6"),rs.getString("c6"),rs.getString("auditor"),rs.getString("nm_auditor"),rs.getString("penjab"),rs.getString("nm_penjab")
                        });
                    }
            }catch (Exception e) {
                System.out.println("Notif : "+e);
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
        }
    
    private void getData() {
        int tabKepilih = TabRawat.getSelectedIndex();
//         System.out.println("Notifikasi : "+tabKepilih);
        if (tabKepilih==0) {
            if(tbISK.getSelectedRow()!= -1){
                TNoRw1.setText(tbISK.getValueAt(tbISK.getSelectedRow(),0).toString()); 
                TPasien1.setText(tbISK.getValueAt(tbISK.getSelectedRow(),1).toString());
                KdPetugas.setText(tbISK.getValueAt(tbISK.getSelectedRow(),3).toString());
                NmPetugas.setText(tbISK.getValueAt(tbISK.getSelectedRow(),4).toString());

                cmbUrine.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),6).toString());
                LainUrine.setText(tbISK.getValueAt(tbISK.getSelectedRow(),7).toString());
                cmbHand.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),8).toString());
                LainHand.setText(tbISK.getValueAt(tbISK.getSelectedRow(),9).toString());
                cmbAseptik.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),10).toString());
                LainAseptik.setText(tbISK.getValueAt(tbISK.getSelectedRow(),11).toString());
                cmbPengambilan.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),12).toString());
                LainPengambilan.setText(tbISK.getValueAt(tbISK.getSelectedRow(),13).toString());
                cmbPemeliharaan.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),14).toString());
                LainPemeliharaan.setText(tbISK.getValueAt(tbISK.getSelectedRow(),15).toString());
                cmbLantai.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),16).toString());
                LainLantai.setText(tbISK.getValueAt(tbISK.getSelectedRow(),17).toString());
                cmbRendah.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),18).toString());
                LainRendah.setText(tbISK.getValueAt(tbISK.getSelectedRow(),19).toString());
                cmbRusak.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),20).toString());
                LainRusak.setText(tbISK.getValueAt(tbISK.getSelectedRow(),21).toString());
                cmbMelepas.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),22).toString());
                LainMelepas.setText(tbISK.getValueAt(tbISK.getSelectedRow(),23).toString());
                KdAuditor.setText(tbISK.getValueAt(tbISK.getSelectedRow(),24).toString());
                NmAuditor.setText(tbISK.getValueAt(tbISK.getSelectedRow(),25).toString());
                KdPJR.setText(tbISK.getValueAt(tbISK.getSelectedRow(),26).toString());
                NmPJR.setText(tbISK.getValueAt(tbISK.getSelectedRow(),27).toString());

                Jam.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),2).toString().substring(11,13));
                Menit.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),2).toString().substring(14,16));
                Detik.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),2).toString().substring(17,19));
                Valid.SetTgl(Tanggal,tbISK.getValueAt(tbISK.getSelectedRow(),2).toString());
        
            }
        }else if (tabKepilih==1) {
            if (tbIDO.getSelectedRow()!= -1){
                TNoRw2.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),0).toString()); 
                TPasien2.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),1).toString());
                cmbRambut.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),6).toString());
                LainRambut.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),7).toString());
                cmbIBS.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),8).toString());
                LainIBS.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),9).toString());
                cmbGula.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),10).toString());
                LainGula.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),11).toString());
                KadarGula.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),12).toString());
                cmbMandi.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),13).toString());
                LainMandi.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),14).toString());
                cmbLuka.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),15).toString());
                LainLuka.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),16).toString());
                cmbNacl.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),17).toString());
                LainNacl.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),18).toString());
                cmbNutrisi.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),19).toString());
                LainNutrisi.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),20).toString());
                cmbPendidikan.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),21).toString());
                LainPendidikan.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),22).toString());
                cmbCuci.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),23).toString());
                LainCuci.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),24).toString());
                cmbSteril.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),25).toString());
                LainSteril.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),26).toString());
                cmbSkin.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),27).toString());
                LainSkin.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),28).toString());
                cmbPersonil.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),29).toString());
                LainPersonil.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),30).toString());
                KdAuditor1.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),31).toString());
                NmAuditor1.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),32).toString());
                KdPJR1.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),33).toString());
                NmPJR1.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),34).toString());
                
                Jam1.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString().substring(11,13));
                Menit1.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString().substring(14,16));
                Detik1.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString().substring(17,19));
                Valid.SetTgl(Tanggal1,tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString());
            }
        }else if (tabKepilih==2) {
            if (tbVAP.getSelectedRow()!= -1){
                TNoRw3.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),0).toString()); 
                TPasien3.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),1).toString());
                cmbHand1.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),6).toString());
                LainHand1.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),7).toString());
                cmbBed.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),8).toString());
                LainBed.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),9).toString());
                cmbOral.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),10).toString());
                LainOral.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),11).toString());
                cmbSuction.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),12).toString());
                LainSuction.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),13).toString());
                cmbAPD.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),14).toString());
                LainAPD.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),15).toString());
                cmbKateter.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),16).toString());
                LainKateter.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),17).toString());
                cmbSelang.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),18).toString());
                LainSelang.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),19).toString());
                cmbTubing.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),20).toString());
                LainTubing.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),21).toString());
                cmbKajian.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),22).toString());
                LainKajian.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),23).toString());
                cmbRutin.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),24).toString());
                LainRutin.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),25).toString());
                cmbPeptic.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),26).toString());
                LainPeptic.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),27).toString());
                cmbDVT.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),28).toString());
                LainDVT.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),29).toString());
                KdAuditor2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),30).toString());
                NmAuditor2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),31).toString());
                KdPJR2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),32).toString());
                NmPJR2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),33).toString());

                Jam2.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString().substring(11,13));
                Menit2.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString().substring(14,16));
                Detik2.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString().substring(17,19));
                Valid.SetTgl(Tanggal2,tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString());
            }
        }else if (tabKepilih==3){
            if (tbIADP.getSelectedRow()!= -1){
                TNoRw4.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),0).toString()); 
                TPasien4.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),1).toString());
                cmbHand2.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),6).toString());
                LainHand2.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),7).toString());
                cmbInvasif1.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),8).toString());
                LainInvasif1.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),9).toString());
                cmbInvasif2.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),10).toString());
                LainInvasif2.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),11).toString());
                cmbInvasif3.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),12).toString());
                LainInvasif3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),13).toString());
                cmbAntis.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),14).toString());
                LainAntis.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),15).toString());
                cmbInsersi1.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),16).toString());
                LainInsersi1.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),17).toString());
                cmbInsersi2.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),18).toString());
                LainInsersi2.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),19).toString());
                cmbInsersi3.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),20).toString());
                LainInsersi3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),21).toString());
                cmbInsersi4.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),22).toString());
                LainInsersi4.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),23).toString());
                cmbInsersi5.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),24).toString());
                LainInsersi5.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),25).toString());
                cmbInsersi6.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),26).toString());
                LainInsersi6.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),27).toString());
                KdAuditor3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),28).toString());
                NmAuditor3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),29).toString());
                KdPJR3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),30).toString());
                NmPJR3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),31).toString());
                
                Jam3.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString().substring(11,13));
                Menit3.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString().substring(14,16));
                Detik3.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString().substring(17,19));
                Valid.SetTgl(Tanggal3,tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString());
            }
        }else if(tabKepilih==4){
            if (tbPhleb.getSelectedRow()!= -1){
                TNoRw5.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),0).toString()); 
                TPasien5.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),1).toString());
                cmbHand3.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),6).toString());
                LainHand3.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),7).toString());
                cmbSarung.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),8).toString());
                LainSarung.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),9).toString());
                cmbTehnik.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),10).toString());
                LainTehnik.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),11).toString());
                cmbPemilihan.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),12).toString());
                LainPemilihan.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),13).toString());
                cmbInfeksi.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),14).toString());
                LainInfeksi.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),15).toString());
                cmbIV.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),16).toString());
                LainIV.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),17).toString());
                KdAuditor4.setText(tbISK.getValueAt(tbISK.getSelectedRow(),18).toString());
                NmAuditor4.setText(tbISK.getValueAt(tbISK.getSelectedRow(),19).toString());
                KdPJR4.setText(tbISK.getValueAt(tbISK.getSelectedRow(),20).toString());
                NmPJR4.setText(tbISK.getValueAt(tbISK.getSelectedRow(),21).toString());
                
                Jam4.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString().substring(11,13));
                Menit4.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString().substring(14,16));
                Detik4.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString().substring(17,19));
                Valid.SetTgl(Tanggal4,tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString());
            }
        }
    }
    
//    private void isPasien() {
//        try{
//            ps=koneksi.prepareStatement(
//                    "select pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tmp_lahir,pasien.tgl_lahir,pasien.agama,"+
//                    "bahasa_pasien.nama_bahasa,cacat_fisik.nama_cacat,pasien.gol_darah,pasien.nm_ibu,pasien.stts_nikah,pasien.pnd, "+
//                    "concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat,pasien.pekerjaan "+
//                    "from pasien inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
//                    "inner join cacat_fisik on cacat_fisik.id=pasien.cacat_fisik "+
//                    "inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel "+
//                    "inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec "+
//                    "inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab "+
//                    "where pasien.no_rkm_medis=?");
//            try {
////                ps.setString(1,NoRM.getText().trim());
//                rs=ps.executeQuery();
//                if(rs.next()){
////                    NoRM.setText(rs.getString("no_rkm_medis"));
////                    NmPasien.setText(rs.getString("nm_pasien"));
////                    Jk.setText(rs.getString("jk"));
////                    TempatLahir.setText(rs.getString("tmp_lahir"));
////                    TanggalLahir.setText(rs.getString("tgl_lahir"));
////                    Alamat.setText(rs.getString("alamat"));
////                    GD.setText(rs.getString("gol_darah"));
////                    IbuKandung.setText(rs.getString("nm_ibu"));
////                    Agama.setText(rs.getString("agama"));
////                    StatusNikah.setText(rs.getString("stts_nikah"));
////                    Pendidikan.setText(rs.getString("pnd"));
////                    Bahasa.setText(rs.getString("nama_bahasa"));
////                    CacatFisik.setText(rs.getString("nama_cacat"));
//                    Pekerjaan.setText(rs.getString("pekerjaan"));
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
//        } catch (Exception e) {
//            System.out.println("Notif : "+e);
//        }
//    }

    private void isForm(){
        if(ChkInputISK.isSelected()==true){
            if(internalFrame1.getHeight()>498){
                ChkInputISK.setVisible(false);
                PanelInput6.setPreferredSize(new Dimension(WIDTH,400));
                FormInput8.setVisible(true);      
                ChkInputISK.setVisible(true);
            }else{
                ChkInputISK.setVisible(false);
                PanelInput6.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-200));
                FormInput8.setVisible(true);      
                ChkInputISK.setVisible(true);
            }
        }else if(ChkInputISK.isSelected()==false){           
            ChkInputISK.setVisible(false);            
            PanelInput6.setPreferredSize(new Dimension(WIDTH,20));
            FormInput8.setVisible(false);      
            ChkInputISK.setVisible(true);
        }
    }
    
    private void isForm1(){
        if(ChkInputIDO.isSelected()==true){
            if(internalFrame1.getHeight()>498){
                ChkInputIDO.setVisible(false);
                PanelInput7.setPreferredSize(new Dimension(WIDTH,400));
                FormInput10.setVisible(true);      
                ChkInputIDO.setVisible(true);
            }else{
                ChkInputIDO.setVisible(false);
                PanelInput7.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-200));
                FormInput10.setVisible(true);      
                ChkInputIDO.setVisible(true);
            }
        }else if(ChkInputIDO.isSelected()==false){           
            ChkInputIDO.setVisible(false);            
            PanelInput7.setPreferredSize(new Dimension(WIDTH,20));
            FormInput10.setVisible(false);      
            ChkInputIDO.setVisible(true);
        }
    }
    
    private void isForm2(){
        if(ChkInputVAP.isSelected()==true){
            if(internalFrame1.getHeight()>498){
                ChkInputVAP.setVisible(false);
                PanelInput8.setPreferredSize(new Dimension(WIDTH,400));
                FormInput12.setVisible(true);      
                ChkInputVAP.setVisible(true);
            }else{
                ChkInputVAP.setVisible(false);
                PanelInput8.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-200));
                FormInput12.setVisible(true);      
                ChkInputVAP.setVisible(true);
            }
        }else if(ChkInputVAP.isSelected()==false){           
            ChkInputVAP.setVisible(false);            
            PanelInput8.setPreferredSize(new Dimension(WIDTH,20));
            FormInput12.setVisible(false);      
            ChkInputVAP.setVisible(true);
        }
    }
    
    private void isForm3(){
        if(ChkInputIADP.isSelected()==true){
            if(internalFrame1.getHeight()>498){
                ChkInputIADP.setVisible(false);
                PanelInput4.setPreferredSize(new Dimension(WIDTH,400));
                FormInput4.setVisible(true);      
                ChkInputIADP.setVisible(true);
            }else{
                ChkInputIADP.setVisible(false);
                PanelInput4.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-200));
                FormInput4.setVisible(true);      
                ChkInputIADP.setVisible(true);
            }
        }else if(ChkInputIADP.isSelected()==false){           
            ChkInputIADP.setVisible(false);            
            PanelInput4.setPreferredSize(new Dimension(WIDTH,20));
            FormInput4.setVisible(false);      
            ChkInputIADP.setVisible(true);
        }
    }
    
    private void isForm4(){
        if(ChkInputPhleb.isSelected()==true){
            if(internalFrame1.getHeight()>498){
                ChkInputPhleb.setVisible(false);
                PanelInput5.setPreferredSize(new Dimension(WIDTH,400));
                FormInput6.setVisible(true);      
                ChkInputPhleb.setVisible(true);
            }else{
                ChkInputPhleb.setVisible(false);
                PanelInput5.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-200));
                FormInput6.setVisible(true);      
                ChkInputPhleb.setVisible(true);
            }
        }else if(ChkInputPhleb.isSelected()==false){           
            ChkInputPhleb.setVisible(false);            
            PanelInput5.setPreferredSize(new Dimension(WIDTH,20));
            FormInput6.setVisible(false);      
            ChkInputPhleb.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getdata_HAIs());
        BtnHapus.setEnabled(akses.getdata_HAIs());
        BtnEdit.setEnabled(akses.getdata_HAIs());
        BtnPrint.setEnabled(akses.getdata_HAIs()); 
        if(akses.getjml2()>=1){
            KdPetugas.setEditable(false);
            BtnPetugas.setEnabled(false);
            KdPetugas.setText(akses.getkode());
            NmPetugas.setText(petugas.tampil3(KdPetugas.getText()));
            if(NmPetugas.getText().equals("")){
                KdPetugas.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
            
            KdPetugas1.setEditable(false);
            BtnPetugas1.setEnabled(false);
            KdPetugas1.setText(akses.getkode());
            NmPetugas1.setText(petugas.tampil3(KdPetugas1.getText()));
            if(NmPetugas1.getText().equals("")){
                KdPetugas1.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
            
            KdPetugas2.setEditable(false);
            BtnPetugas2.setEnabled(false);
            KdPetugas2.setText(akses.getkode());
            NmPetugas2.setText(petugas.tampil3(KdPetugas2.getText()));
            if(NmPetugas2.getText().equals("")){
                KdPetugas2.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
            
            KdPetugas3.setEditable(false);
            BtnPetugas3.setEnabled(false);
            KdPetugas3.setText(akses.getkode());
            NmPetugas3.setText(petugas.tampil3(KdPetugas3.getText()));
            if(NmPetugas3.getText().equals("")){
                KdPetugas3.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
            
            KdPetugas4.setEditable(false);
            BtnPetugas4.setEnabled(false);
            KdPetugas4.setText(akses.getkode());
            NmPetugas4.setText(petugas.tampil3(KdPetugas4.getText()));
            if(NmPetugas4.getText().equals("")){
                KdPetugas4.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
            
            
        }            
    }
    
    private void isRawat() {
         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw1.getText()+"' ",TNoRM1);
         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw1.getText()+"' ",TNoRM2);
         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw1.getText()+"' ",TNoRM3);
         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw1.getText()+"' ",TNoRM4);
         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw1.getText()+"' ",TNoRM5);
    }
    
    private void isPsien() {
        try {
            ps=koneksi.prepareStatement("select pasien.nm_pasien,pasien.jk,pasien.tgl_lahir as lahir from pasien where pasien.no_rkm_medis=?");
            try {
                ps.setString(1,TNoRM1.getText());
                ps.setString(1,TNoRM2.getText());
                ps.setString(1,TNoRM3.getText());
                ps.setString(1,TNoRM4.getText());
                ps.setString(1,TNoRM5.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TPasien1.setText(rs.getString("nm_pasien"));
                    TPasien2.setText(rs.getString("nm_pasien"));
                    TPasien3.setText(rs.getString("nm_pasien"));
                    TPasien4.setText(rs.getString("nm_pasien"));
                    TPasien5.setText(rs.getString("nm_pasien"));
//                    JK.setText(rs.getString("jk"));
                    TglLahir1.setText(rs.getString("lahir"));
                    TglLahir2.setText(rs.getString("lahir"));
                    TglLahir3.setText(rs.getString("lahir"));
                    TglLahir4.setText(rs.getString("lahir"));
                    TglLahir5.setText(rs.getString("lahir"));
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }finally {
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

    private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";
                
                Date now = Calendar.getInstance().getTime();

                // Mengambil nilaj JAM, MENIT, dan DETIK Sekarang
                if(ChkKejadian.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkKejadian.isSelected()==false){
                    nilai_jam =Jam.getSelectedIndex();
                    nilai_menit =Menit.getSelectedIndex();
                    nilai_detik =Detik.getSelectedIndex();
                }

                // Jika nilai JAM lebih kecil dari 10 (hanya 1 digit)
                if (nilai_jam <= 9) {
                    // Tambahkan "0" didepannya
                    nol_jam = "0";
                }
                // Jika nilai MENIT lebih kecil dari 10 (hanya 1 digit)
                if (nilai_menit <= 9) {
                    // Tambahkan "0" didepannya
                    nol_menit = "0";
                }
                // Jika nilai DETIK lebih kecil dari 10 (hanya 1 digit)
                if (nilai_detik <= 9) {
                    // Tambahkan "0" didepannya
                    nol_detik = "0";
                }
                // Membuat String JAM, MENIT, DETIK
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                // Menampilkan pada Layar
                //tampil_jam.setText("  " + jam + " : " + menit + " : " + detik + "  ");
                Jam.setSelectedItem(jam);
                Menit.setSelectedItem(menit);
                Detik.setSelectedItem(detik);
                Jam1.setSelectedItem(jam);
                Menit1.setSelectedItem(menit);
                Detik1.setSelectedItem(detik);
                Jam2.setSelectedItem(jam);
                Menit2.setSelectedItem(menit);
                Detik2.setSelectedItem(detik);
                Jam3.setSelectedItem(jam);
                Menit3.setSelectedItem(menit);
                Detik3.setSelectedItem(detik);
                Jam4.setSelectedItem(jam);
                Menit4.setSelectedItem(menit);
                Detik4.setSelectedItem(detik);
            }
        };
        // Timer
        new Timer(1000, taskPerformer).start();
    }
    
    public void setNoRm(String norwt, Date tgl2) {
        TNoRw1.setText(norwt);
        TNoRw2.setText(norwt);
        TNoRw3.setText(norwt);
        TNoRw4.setText(norwt);
        TNoRw5.setText(norwt);
//        TNoRM1.setText(norwt);
//        Sequel.cariIsi("select reg_periksa.tgl_registrasi from reg_periksa where reg_periksa.no_rawat='"+norwt+"'", DTPCari1);
//        DTPCari2.setDate(tgl2);
        isRawat();
        isPsien();
        ChkInputISK.setSelected(true);
        isForm();
        ChkInputIDO.setSelected(true);
        isForm1();
        ChkInputVAP.setSelected(true);
        isForm2();
        ChkInputIADP.setSelected(true);
        isForm3();
        ChkInputPhleb.setSelected(true);
        isForm4();
    }
    
    public void tampils(){
        tampil();
        tampil1();
        tampil2();
        tampil3();
        tampil4();
    }
    
    
    private void ganti() {
        int pilihTab = TabRawat.getSelectedIndex();
        if (pilihTab==0){
            if(Sequel.mengedittf("assesmen_bundle","tanggal=?",
            "no_rawat=?,tanggal=?,nip=?,auditor=?,nm_auditor=?,penjab=?,nm_pjr=?,bundle=?"+
            "q1=?,c1=?,q2=?,c2=?,q3=?,c3=?,q4=?,c4=?,q5=?,c5=?,"+
            "q6=?,c6=?,q7=?,c7=?,q8=?,c8=?,q9=?,c9=?,q10=?,c10=?,"+
            "q11=?,c11=?,q12=?,c12=?,q13=?,c13=?",35,new String[]{
                TNoRw1.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),KdPetugas.getText(),
                KdAuditor.getText(),NmAuditor.getText(),
                KdPJR.getText(),NmPJR.getText(),"ISK",
                cmbUrine.getSelectedItem().toString(),LainUrine.getText(),cmbHand.getSelectedItem().toString(),LainHand.getText(),cmbAseptik.getSelectedItem().toString(),LainAseptik.getText(),
                cmbPengambilan.getSelectedItem().toString(),LainPengambilan.getText(),cmbPemeliharaan.getSelectedItem().toString(),LainPemeliharaan.getText(),
                cmbLantai.getSelectedItem().toString(),LainLantai.getText(),cmbRendah.getSelectedItem().toString(),LainRendah.getText(),cmbRusak.getSelectedItem().toString(),LainRusak.getText(),
                cmbMelepas.getSelectedItem().toString(),LainMelepas.getText(),"-","-","-","-","-","-","-","-",
                tbISK.getValueAt(tbISK.getSelectedRow(),2).toString(),
            })==true){
            tampil();
//            emptTeks();
            }
            
        }else if (pilihTab==1){
            if(Sequel.mengedittf("assesmen_bundle","tanggal=?",
            "no_rawat=?,tanggal=?,nip=?,auditor=?,nm_auditor=?,penjab=?,nm_pjr=?,bundle=?"+
            "q1=?,c1=?,q2=?,c2=?,q3=?,c3=?,q4=?,c4=?,q5=?,c5=?,"+
            "q6=?,c6=?,q7=?,c7=?,q8=?,c8=?,q9=?,c9=?,q10=?,c10=?,"+
            "q11=?,c11=?,q12=?,c12=?,q13=?,c13=?",35,new String[]{
                TNoRw2.getText(),Valid.SetTgl(Tanggal1.getSelectedItem()+"")+" "+Jam1.getSelectedItem()+":"+Menit1.getSelectedItem()+":"+Detik1.getSelectedItem(),KdPetugas1.getText(),
                KdAuditor1.getText(),NmAuditor1.getText(),
                KdPJR1.getText(),NmPJR1.getText(),"IDO",
                cmbRambut.getSelectedItem().toString(),LainRambut.getText(), 
                cmbIBS.getSelectedItem().toString(),LainIBS.getText(), 
                cmbGula.getSelectedItem().toString(),LainGula.getText(), 
                "-",KadarGula.getText(), 
                cmbMandi.getSelectedItem().toString(),LainMandi.getText(), 
                cmbLuka.getSelectedItem().toString(),LainLuka.getText(), 
                cmbNacl.getSelectedItem().toString(),LainNacl.getText(), 
                cmbNutrisi.getSelectedItem().toString(),LainNutrisi.getText(),
                cmbPendidikan.getSelectedItem().toString(),LainPendidikan.getText(),
                cmbCuci.getSelectedItem().toString(),LainCuci.getText(),
                cmbSteril.getSelectedItem().toString(),LainSteril.getText(),
                cmbSkin.getSelectedItem().toString(),LainSkin.getText(),
                cmbPersonil.getSelectedItem().toString(),LainPersonil.getText(),
                tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString(),
            })==true){
            tampil1();
//            emptTeks();
            }
        }else if (pilihTab==2){
            if(Sequel.mengedittf("assesmen_bundle","tanggal=?",
            "no_rawat=?,tanggal=?,nip=?,auditor=?,nm_auditor=?,penjab=?,nm_pjr=?,bundle=?"+
            "q1=?,c1=?,q2=?,c2=?,q3=?,c3=?,q4=?,c4=?,q5=?,c5=?,"+
            "q6=?,c6=?,q7=?,c7=?,q8=?,c8=?,q9=?,c9=?,q10=?,c10=?,"+
            "q11=?,c11=?,q12=?,c12=?,q13=?,c13=?",35,new String[]{
                TNoRw3.getText(),Valid.SetTgl(Tanggal2.getSelectedItem()+"")+" "+Jam2.getSelectedItem()+":"+Menit2.getSelectedItem()+":"+Detik2.getSelectedItem(),KdPetugas2.getText(),
                KdAuditor2.getText(),NmAuditor2.getText(),
                KdPJR2.getText(),NmPJR2.getText(),"VAP",
                cmbHand1.getSelectedItem().toString(),LainHand1.getText(), 
                cmbBed.getSelectedItem().toString(),LainBed.getText(), 
                cmbOral.getSelectedItem().toString(),LainOral.getText(), 
                cmbSuction.getSelectedItem().toString(),LainSuction.getText(), 
                cmbAPD.getSelectedItem().toString(),LainAPD.getText(), 
                cmbKateter.getSelectedItem().toString(),LainKateter.getText(), 
                cmbSelang.getSelectedItem().toString(),LainSelang.getText(), 
                cmbTubing.getSelectedItem().toString(),LainTubing.getText(),
                cmbKajian.getSelectedItem().toString(),LainKajian.getText(),
                cmbRutin.getSelectedItem().toString(),LainRutin.getText(),
                cmbPeptic.getSelectedItem().toString(),LainPeptic.getText(),
                cmbDVT.getSelectedItem().toString(),LainDVT.getText(),
                "-","-",
                tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString(),
            })==true){
            tampil2();
//            emptTeks();
            }
        }else if (pilihTab==3){
            if(Sequel.mengedittf("assesmen_bundle","tanggal=?",
            "no_rawat=?,tanggal=?,nip=?,auditor=?,nm_auditor=?,penjab=?,nm_pjr=?,bundle=?"+
            "q1=?,c1=?,q2=?,c2=?,q3=?,c3=?,q4=?,c4=?,q5=?,c5=?,"+
            "q6=?,c6=?,q7=?,c7=?,q8=?,c8=?,q9=?,c9=?,q10=?,c10=?,"+
            "q11=?,c11=?,q12=?,c12=?,q13=?,c13=?",35,new String[]{
                TNoRw4.getText(),Valid.SetTgl(Tanggal3.getSelectedItem()+"")+" "+Jam3.getSelectedItem()+":"+Menit3.getSelectedItem()+":"+Detik3.getSelectedItem(),KdPetugas3.getText(),
                KdAuditor3.getText(),NmAuditor3.getText(),
                KdPJR3.getText(),NmPJR3.getText(),"IADP",
                cmbHand2.getSelectedItem().toString(),LainHand2.getText(), 
                cmbInvasif1.getSelectedItem().toString(),LainInvasif1.getText(), 
                cmbInvasif2.getSelectedItem().toString(),LainInvasif2.getText(), 
                cmbInvasif3.getSelectedItem().toString(),LainInvasif3.getText(), 
                cmbAntis.getSelectedItem().toString(),LainAntis.getText(), 
                cmbInsersi1.getSelectedItem().toString(),LainInsersi1.getText(), 
                cmbInsersi2.getSelectedItem().toString(),LainInsersi2.getText(), 
                cmbInsersi3.getSelectedItem().toString(),LainInsersi3.getText(),
                cmbInsersi4.getSelectedItem().toString(),LainInsersi4.getText(),
                cmbInsersi5.getSelectedItem().toString(),LainInsersi5.getText(),
                cmbInsersi6.getSelectedItem().toString(),LainInsersi6.getText(),
                cmbObser.getSelectedItem().toString(),LainObser.getText(),
                "-","-",
                tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString(),
            })==true){
            tampil3();
//            emptTeks();
            }
        }else if (pilihTab==4){
            if(Sequel.mengedittf("assesmen_bundle","tanggal=?",
            "no_rawat=?,tanggal=?,nip=?,auditor=?,nm_auditor=?,penjab=?,nm_pjr=?,bundle=?"+
            "q1=?,c1=?,q2=?,c2=?,q3=?,c3=?,q4=?,c4=?,q5=?,c5=?,"+
            "q6=?,c6=?,q7=?,c7=?,q8=?,c8=?,q9=?,c9=?,q10=?,c10=?,"+
            "q11=?,c11=?,q12=?,c12=?,q13=?,c13=?",35,new String[]{
                TNoRw5.getText(),Valid.SetTgl(Tanggal4.getSelectedItem()+"")+" "+Jam4.getSelectedItem()+":"+Menit4.getSelectedItem()+":"+Detik4.getSelectedItem(),KdPetugas4.getText(),
                KdAuditor4.getText(),NmAuditor4.getText(),
                KdPJR4.getText(),NmPJR4.getText(),"PHLEBITIS",
                cmbHand3.getSelectedItem().toString(),LainHand3.getText(), 
                cmbSarung.getSelectedItem().toString(),LainSarung.getText(), 
                cmbTehnik.getSelectedItem().toString(),LainTehnik.getText(), 
                cmbPemilihan.getSelectedItem().toString(),LainPemilihan.getText(), 
                cmbInfeksi.getSelectedItem().toString(),LainInfeksi.getText(), 
                cmbIV.getSelectedItem().toString(),LainIV.getText(),
                "-","-","-","-","-","-","-","-","-","-","-","-","-","-",
                tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString(),
            })==true){
            tampil4();
//            emptTeks();
            }
        }
    }
    
    public void hapus(){
        int selected = TabRawat.getSelectedIndex();
            switch(selected){
                case(0):
                    if(Sequel.queryu2tf("delete from assesmen_bundle where tanggal=? and bundle=?",2,new String[]{
                        tbISK.getValueAt(tbISK.getSelectedRow(),2).toString(),
                        tbISK.getValueAt(tbISK.getSelectedRow(),5).toString()})==true){
                        tabModeISK.removeRow(tbISK.getSelectedRow());
                    }
                break;
                case(1):
                    if(Sequel.queryu2tf("delete from assesmen_bundle where tanggal=? and bundle=?",2,new String[]{
                        tbIDO.getValueAt(tbIDO.getSelectedRow(),2).toString(),
                        tbIDO.getValueAt(tbIDO.getSelectedRow(),5).toString()})==true){
                        tabModeIDO.removeRow(tbIDO.getSelectedRow());
                    }
                break;
                case(2):
                    if(Sequel.queryu2tf("delete from assesmen_bundle where tanggal=? and bundle=?",2,new String[]{
                        tbVAP.getValueAt(tbVAP.getSelectedRow(),2).toString(),
                        tbVAP.getValueAt(tbVAP.getSelectedRow(),5).toString()})==true){
                        tabModeVAP.removeRow(tbVAP.getSelectedRow());
                    }
                break;
                case(3):
                    if(Sequel.queryu2tf("delete from assesmen_bundle where tanggal=? and bundle=?",2,new String[]{
                        tbIADP.getValueAt(tbIADP.getSelectedRow(),2).toString(),
                        tbIADP.getValueAt(tbIADP.getSelectedRow(),5).toString()})==true){
                        tabModeIADP.removeRow(tbIADP.getSelectedRow());
                    }
                break;
                case(4):
                    if(Sequel.queryu2tf("delete from assesmen_bundle where tanggal=? and bundle=?",2,new String[]{
                        tbPhleb.getValueAt(tbPhleb.getSelectedRow(),2).toString(),
                        tbPhleb.getValueAt(tbPhleb.getSelectedRow(),5).toString()})==true){
                        tabModePhleb.removeRow(tbPhleb.getSelectedRow());
                    }
                break;
                default: 
                    JOptionPane.showMessageDialog(rootPane,"Maaf Anda Belum Beruntung");
                break;
          }
        }
    
    public void emptTeks() {
        
        Tanggal.setDate(new Date());
        KdAuditor.setText("");
        NmAuditor.setText("");
        KdPJR.setText("");
        NmPJR.setText("");
        cmbUrine.setSelectedIndex(0);
        LainUrine.setText("");
        cmbHand.setSelectedIndex(0);
        LainHand.setText("");
        cmbAseptik.setSelectedIndex(0);
        LainAseptik.setText("");
        cmbPengambilan.setSelectedIndex(0);
        LainPengambilan.setText("");
        cmbPemeliharaan.setSelectedIndex(0);
        LainPemeliharaan.setText("");
        cmbLantai.setSelectedIndex(0);
        LainLantai.setText("");
        cmbRendah.setSelectedIndex(0);
        LainRendah.setText("");
        cmbRusak.setSelectedIndex(0);
        LainRusak.setText("");
        cmbMelepas.setSelectedIndex(0);
        LainMelepas.setText("");
       
        Tanggal1.setDate(new Date());
        KdAuditor1.setText("");
        NmAuditor1.setText("");
        KdPJR1.setText("");
        NmPJR1.setText("");
        cmbRambut.setSelectedIndex(0);
        LainRambut.setText(""); 
        cmbIBS.setSelectedIndex(0);
        LainIBS.setText(""); 
        cmbGula.setSelectedIndex(0);
        LainGula.setText(""); 
        KadarGula.setText(""); 
        cmbMandi.setSelectedIndex(0);
        LainMandi.setText(""); 
        cmbLuka.setSelectedIndex(0);
        LainLuka.setText(""); 
        cmbNacl.setSelectedIndex(0);
        LainNacl.setText(""); 
        cmbNutrisi.setSelectedIndex(0);
        LainNutrisi.setText("");
        cmbPendidikan.setSelectedIndex(0);
        LainPendidikan.setText("");
        cmbCuci.setSelectedIndex(0);
        LainCuci.setText("");
        cmbSteril.setSelectedIndex(0);
        LainSteril.setText("");
        cmbSkin.setSelectedIndex(0);
        LainSkin.setText("");
        cmbPersonil.setSelectedIndex(0);
        LainPersonil.setText("");
        
        Tanggal2.setDate(new Date());
        KdAuditor2.setText("");NmAuditor2.setText("");
        KdPJR2.setText("");NmPJR2.setText("");
        cmbHand1.setSelectedIndex(0);LainHand1.setText(""); 
        cmbBed.setSelectedIndex(0);LainBed.setText(""); 
        cmbOral.setSelectedIndex(0);LainOral.setText(""); 
        cmbSuction.setSelectedIndex(0);LainSuction.setText(""); 
        cmbAPD.setSelectedIndex(0);LainAPD.setText(""); 
        cmbKateter.setSelectedIndex(0);LainKateter.setText(""); 
        cmbSelang.setSelectedIndex(0);LainSelang.setText(""); 
        cmbTubing.setSelectedIndex(0);LainTubing.setText("");
        cmbKajian.setSelectedIndex(0);LainKajian.setText("");
        cmbRutin.setSelectedIndex(0);LainRutin.setText("");
        cmbPeptic.setSelectedIndex(0);LainPeptic.setText("");
        cmbDVT.setSelectedIndex(0);LainDVT.setText("");
        
        Tanggal3.setDate(new Date());
        KdAuditor3.setText("");NmAuditor3.setText("");
        KdPJR3.setText("");NmPJR3.setText("");
        cmbHand2.setSelectedIndex(0);LainHand2.setText(""); 
        cmbInvasif1.setSelectedIndex(0);LainInvasif1.setText(""); 
        cmbInvasif2.setSelectedIndex(0);LainInvasif2.setText(""); 
        cmbInvasif3.setSelectedIndex(0);LainInvasif3.setText(""); 
        cmbAntis.setSelectedIndex(0);LainAntis.setText(""); 
        cmbInsersi1.setSelectedIndex(0);LainInsersi1.setText(""); 
        cmbInsersi2.setSelectedIndex(0);LainInsersi2.setText(""); 
        cmbInsersi3.setSelectedIndex(0);LainInsersi3.setText("");
        cmbInsersi4.setSelectedIndex(0);LainInsersi4.setText("");
        cmbInsersi5.setSelectedIndex(0);LainInsersi5.setText("");
        cmbInsersi6.setSelectedIndex(0);LainInsersi6.setText("");
        cmbObser.setSelectedIndex(0);LainObser.setText("");
        
        Tanggal4.setDate(new Date());
        KdAuditor4.setText("");NmAuditor4.setText("");
        KdPJR4.setText("");NmPJR4.setText("");
        cmbHand3.setSelectedIndex(0);LainHand3.setText(""); 
        cmbSarung.setSelectedIndex(0);LainSarung.setText(""); 
        cmbTehnik.setSelectedIndex(0);LainTehnik.setText(""); 
        cmbPemilihan.setSelectedIndex(0);LainPemilihan.setText(""); 
        cmbInfeksi.setSelectedIndex(0);LainInfeksi.setText(""); 
        cmbIV.setSelectedIndex(0);LainIV.setText("");
    }
}
