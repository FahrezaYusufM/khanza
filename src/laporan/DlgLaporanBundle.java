/*
 MDSI AMINO HOSPITAL
 */

/*
 * DlgLhtBiaya.java
 *
 * Created on 12 Jul 10, 16:21:34
 */

package laporan;

import rekammedis.*;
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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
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
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import simrskhanza.DlgCariPasien;

/**
 *
 * @author windiarto
 */
public final class DlgLaporanBundle extends javax.swing.JDialog {    
    private validasi Valid=new validasi();    
    private final sekuel Sequel=new sekuel();
    private final DefaultTableModel tabModeDiare,tabModeIDO,tabModeVAP,tabModeIADP,tabModePhleb,tabModeOp,tabModeISK;
    private PreparedStatement ps;
    private ResultSet rs;
    private Connection koneksi=koneksiDB.condb();
    private int i=0,urut=0,w=0,s=0,urutdpjp=0;
    private String norawatibu="",DCbaru="",kdDCbaru="",OpUlg="",IADPulg="",infusbaru="",prwtinfusbaru="",loktinfusbaru="",ke4="",ke5="",ke6="",file="";
    private StringBuilder htmlContent;
    private HttpClient http = new HttpClient();
    private DlgCariPasien pasien=new DlgCariPasien(null,true);
    private DlgCariPetugas petugas=new DlgCariPetugas(null,false);
    private DlgCariPetugas akhir=new DlgCariPetugas(null,false);
    private DlgCariPetugas awal=new DlgCariPetugas(null,false);
    private DlgCariPetugas pjr=new DlgCariPetugas(null,false);
    private DlgCariDokter dokter=new DlgCariDokter(null,false);

    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgLaporanBundle(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);
        jam();
        
        tabModeDiare=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","JK","Tanggal Pelaporan","Kd.Petugas","Nama Petugas","Ruangan","Diagnosa Utama",
                "Usia","Tgl Diare","Kondisi Pasien","Status Kemandirian Pasien","Hari Rawat",
                "Asal Makanan","Penanganan yang dilakukan","Kode Petugas IPCLN","Nama Petugas IPCLN"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbISK.setModel(tabModeDiare);
        
        tbISK.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbISK.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 16; i++) {
            TableColumn column = tbISK.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(40);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbISK.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeISK=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","JK","Tanggal Pelaporan","Kd.Petugas","Nama Petugas","Ruangan","Diagnosa Utama",
                "Usia","Indikasi Pemasangan","Tgl Pasang DC Awal","Perawat yang memasang DC Awal","Tanda Infeksi",
                "Penanganan yang dilakukan","Pasang DC Baru","Tgl Pasang DC Baru","Perawat yg memasang DC Baru",
                "Kode Petugas IPCLN","Nama Petugas IPCLN"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbISK1.setModel(tabModeISK);
        
        tbISK1.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbISK1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 19; i++) {
            TableColumn column = tbISK1.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(40);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbISK1.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeIDO=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","JK","Tanggal Pelaporan","Kd.Petugas","Nama Petugas","Ruangan","Diagnosa Utama",
                "Usia","Operasi yang dilakukan","Tgl Operasi","Dokter Operator","Tanda Infeksi","Tgl Diketahui IDO","Penanganan",
                "Operasi Ulang","Tgl Operasi Ulang","Kode Petugas IPCLN","Nama Petugas IPCLN"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIDO.setModel(tabModeIDO);
        
        tbIDO.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIDO.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 19; i++) {
            TableColumn column = tbIDO.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(40);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbIDO.setDefaultRenderer(Object.class, new WarnaTable());

        
        tabModeVAP=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","JK","Tanggal Pelaporan","Kd.Petugas","Nama Petugas","Ruangan","Diagnosa Utama",
                "Usia","Tgl Pemasangan ETT","DPJP","Suhu Tubuh","Jumlah Leukosit","Sekresi Trakea","Oksigenasi","Foto Thoraks",
                "Tgl Diketahui VAP","Penanganan yg dilakukan","Kode Petugas IPCLN","Nama Petugas IPCLN"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbVAP.setModel(tabModeVAP);
        
        tbVAP.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbVAP.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 20; i++) {
            TableColumn column = tbVAP.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(40);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbVAP.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeIADP=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","JK","Tanggal Pelaporan","Kd.Petugas","Nama Petugas","Ruangan","Diagnosa Utama",
                "Usia","Tgl Pemasangan","Dokter Operator","Tanda Infeksi","Tgl Diketahui IADP","Penanganan yg dilakukan","Apakah dilakukan pemasangan baru",
                "Tgl Pemasangan baru","Kode Petugas IPCLN","Nama Petugas IPCLN"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIADP.setModel(tabModeIADP);
        
        tbIADP.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIADP.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 18; i++) {
            TableColumn column = tbIADP.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(40);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbIADP.setDefaultRenderer(Object.class, new WarnaTable());
       
        tabModePhleb=new DefaultTableModel(null,new Object[]{
                "No.Rawat","Nama Pasien","JK","Tanggal Pelaporan","Kd.Petugas","Nama Petugas","Ruangan","Diagnosa Utama",
                "Usia","Tgl Pemasangan Infus Awal","","Pemasang Infus Awal","Lokasi Penusukan Jarum Awal","Cairan Infus yg Diberikan",
                "Tanda Infeksi yang muncul","Penanganan yg dilakukan","Tgl Pemasangan Infus Baru","Pemasang Infus Baru",
                "Lokasi Penusukan Jarum Baru","Kode Petugas IPCLN","Nama Petugas IPCLN"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPhleb.setModel(tabModePhleb);
        
        tbPhleb.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPhleb.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 20; i++) {
            TableColumn column = tbPhleb.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(40);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(100);
            }
            else if(i==8){
                column.setPreferredWidth(80);
            }
            else if(i==9){
                column.setPreferredWidth(80);
            }
            else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
            else{
                column.setPreferredWidth(170);
            }
        }
        tbPhleb.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeOp=new DefaultTableModel(null,new Object[]{
                "Kode Operasi","Nama Operasi","Tgl Operasi","Dokter Operator"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbOp.setModel(tabModeOp);
        
        tbOp.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbOp.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        for (i = 0; i < 4; i++) {
            TableColumn column = tbOp.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(106);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else{
                column.setPreferredWidth(170);
            }
        }
        tbOp.setDefaultRenderer(Object.class, new WarnaTable());
        
//        NoRM.setDocument(new batasInput((byte)20).getKata(NoRM));
//        NoRawat.setDocument(new batasInput((byte)20).getKata(NoRawat));
        

        ChkInputISK.setSelected(false);
        isForm();
        ChkInputIDO.setSelected(false);
        isForm1();
        ChkInputVAP.setSelected(false);
        isForm2();
        ChkInputIADP.setSelected(false);
        isForm3();
        ChkInputPhleb.setSelected(false);
        isForm4();
        ChkInputISK1.setSelected(false);
        isForm5();
        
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
                    KdPetugas5.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                    NmPetugas5.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());   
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
        
        dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){ 
                    KdPJR5.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmPJR5.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());   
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
        
        awal.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(awal.getTable().getSelectedRow()!= -1){ 
                    KdAuditor4.setText(awal.getTable().getValueAt(awal.getTable().getSelectedRow(),0).toString());
                    NmAuditor4.setText(awal.getTable().getValueAt(awal.getTable().getSelectedRow(),1).toString());   
                    KdAuditor6.setText(awal.getTable().getValueAt(awal.getTable().getSelectedRow(),0).toString());
                    NmAuditor6.setText(awal.getTable().getValueAt(awal.getTable().getSelectedRow(),1).toString());   
                    KdPJR5.setText(awal.getTable().getValueAt(awal.getTable().getSelectedRow(),0).toString());
                    NmPJR5.setText(awal.getTable().getValueAt(awal.getTable().getSelectedRow(),1).toString());   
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
        
        akhir.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(akhir.getTable().getSelectedRow()!= -1){ 
                    KdAuditor5.setText(akhir.getTable().getValueAt(akhir.getTable().getSelectedRow(),0).toString());
                    NmAuditor5.setText(akhir.getTable().getValueAt(akhir.getTable().getSelectedRow(),1).toString());   
                    KdAuditor7.setText(akhir.getTable().getValueAt(akhir.getTable().getSelectedRow(),0).toString());
                    NmAuditor7.setText(akhir.getTable().getValueAt(akhir.getTable().getSelectedRow(),1).toString());   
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
                    KdPJR6.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),0).toString());   
                    NmPJR6.setText(pjr.getTable().getValueAt(pjr.getTable().getSelectedRow(),1).toString()); 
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
        
        tbOp.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Mendeteksi double-click
                    if (tbOp.getSelectedRow() != -1) {
                        Ope.setText(tbOp.getValueAt(tbOp.getSelectedRow(), 1).toString());
                        TglOp.setText(tbOp.getValueAt(tbOp.getSelectedRow(), 2).toString());
                        DokOpe.setText(tbOp.getValueAt(tbOp.getSelectedRow(), 3).toString());
                        WindowPilihOp.dispose(); // Tutup dialog setelah memilih data
                    }
                }
            }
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
        WindowPilihOp = new javax.swing.JDialog();
        internalFrame10 = new widget.InternalFrame();
        panelBiasa5 = new widget.PanelBiasa();
        BtnSimpanBatalPindah = new widget.Button();
        BtnKeluar5 = new widget.Button();
        Scroll1 = new widget.ScrollPane();
        tbOp = new widget.Table();
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new javax.swing.JTabbedPane();
        ISK = new widget.InternalFrame();
        internalFrame7 = new widget.InternalFrame();
        PanelInput6 = new javax.swing.JPanel();
        scrollInput5 = new widget.ScrollPane();
        FormInput8 = new widget.PanelBiasa();
        jLabel276 = new widget.Label();
        jLabel279 = new widget.Label();
        Diagnosa = new widget.TextBox();
        jLabel280 = new widget.Label();
        jLabel281 = new widget.Label();
        Penanganan = new widget.TextBox();
        jLabel286 = new widget.Label();
        FormInput9 = new widget.panelisi();
        jLabel5 = new widget.Label();
        TNoRw1 = new widget.TextBox();
        TNoRM1 = new widget.TextBox();
        TPasien1 = new widget.TextBox();
        label14 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnPetugas = new widget.Button();
        ChkKejadian = new widget.CekBox();
        Detik = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Jam = new widget.ComboBox();
        label12 = new widget.Label();
        Tanggal = new widget.Tanggal();
        Kamar1 = new widget.TextBox();
        TglDiare = new widget.Tanggal();
        cmbKondisi = new widget.ComboBox();
        cmbAsal = new widget.ComboBox();
        cmbHari = new widget.ComboBox();
        jLabel294 = new widget.Label();
        KdPJR = new widget.TextBox();
        NmPJR = new widget.TextBox();
        BtnPJR = new widget.Button();
        jLabel282 = new widget.Label();
        jLabel283 = new widget.Label();
        cmbKemandirian = new widget.ComboBox();
        ChkInputISK = new widget.CekBox();
        ScrollISK = new widget.ScrollPane();
        tbISK = new widget.Table();
        ISK1 = new widget.InternalFrame();
        internalFrame11 = new widget.InternalFrame();
        PanelInput9 = new javax.swing.JPanel();
        scrollInput8 = new widget.ScrollPane();
        FormInput14 = new widget.PanelBiasa();
        Diagnosa5 = new widget.TextBox();
        jLabel301 = new widget.Label();
        Penanganan1 = new widget.TextBox();
        jLabel304 = new widget.Label();
        FormInput15 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TNoRw6 = new widget.TextBox();
        TNoRM6 = new widget.TextBox();
        TPasien6 = new widget.TextBox();
        label18 = new widget.Label();
        KdPetugas5 = new widget.TextBox();
        NmPetugas5 = new widget.TextBox();
        BtnPetugas5 = new widget.Button();
        ChkKejadian5 = new widget.CekBox();
        Detik5 = new widget.ComboBox();
        Menit5 = new widget.ComboBox();
        Jam5 = new widget.ComboBox();
        label13 = new widget.Label();
        Tanggal5 = new widget.Tanggal();
        Kamar5 = new widget.TextBox();
        cmbDCbaru = new widget.ComboBox();
        jLabel305 = new widget.Label();
        KdPJR6 = new widget.TextBox();
        NmPJR6 = new widget.TextBox();
        BtnPJR7 = new widget.Button();
        jLabel306 = new widget.Label();
        jLabel308 = new widget.Label();
        TglDC = new widget.Tanggal();
        jLabel426 = new widget.Label();
        KdAuditor6 = new widget.TextBox();
        NmAuditor6 = new widget.TextBox();
        BtnAuditor6 = new widget.Button();
        jLabel353 = new widget.Label();
        cmbTandaInfek = new widget.ComboBox();
        jLabel317 = new widget.Label();
        Indikasi = new widget.TextBox();
        jLabel318 = new widget.Label();
        TglDCbaru = new widget.Tanggal();
        jLabel427 = new widget.Label();
        KdAuditor7 = new widget.TextBox();
        NmAuditor7 = new widget.TextBox();
        BtnAuditor7 = new widget.Button();
        ChkInputISK1 = new widget.CekBox();
        ScrollISK1 = new widget.ScrollPane();
        tbISK1 = new widget.Table();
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
        Kamar = new widget.TextBox();
        Ope = new widget.TextBox();
        jLabel314 = new widget.Label();
        jLabel315 = new widget.Label();
        DokOpe = new widget.TextBox();
        jLabel319 = new widget.Label();
        jLabel321 = new widget.Label();
        cmbOpUlang = new widget.ComboBox();
        cmbTanda = new widget.ComboBox();
        jLabel302 = new widget.Label();
        KdPJR1 = new widget.TextBox();
        NmPJR1 = new widget.TextBox();
        BtnPilihOpe = new widget.Button();
        Diagnosa1 = new widget.TextBox();
        jLabel284 = new widget.Label();
        jLabel285 = new widget.Label();
        TglIDO = new widget.Tanggal();
        jLabel287 = new widget.Label();
        PenangananIDO = new widget.TextBox();
        jLabel288 = new widget.Label();
        TglOpUIg = new widget.Tanggal();
        jLabel316 = new widget.Label();
        TglOp = new widget.TextBox();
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
        Kamar2 = new widget.TextBox();
        jLabel309 = new widget.Label();
        cmbSuhu = new widget.ComboBox();
        jLabel311 = new widget.Label();
        cmbSekresi = new widget.ComboBox();
        jLabel322 = new widget.Label();
        cmbOksigenasi = new widget.ComboBox();
        jLabel373 = new widget.Label();
        cmbThoraks = new widget.ComboBox();
        jLabel378 = new widget.Label();
        cmbLeukosit = new widget.ComboBox();
        jLabel383 = new widget.Label();
        jLabel388 = new widget.Label();
        KdPJR2 = new widget.TextBox();
        NmPJR2 = new widget.TextBox();
        BtnPJR2 = new widget.Button();
        jLabel289 = new widget.Label();
        TglVAP = new widget.Tanggal();
        TglETT = new widget.Tanggal();
        jLabel290 = new widget.Label();
        DPJP = new widget.TextBox();
        jLabel310 = new widget.Label();
        PenangananVAp = new widget.TextBox();
        jLabel291 = new widget.Label();
        Diagnosa2 = new widget.TextBox();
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
        Kamar3 = new widget.TextBox();
        jLabel401 = new widget.Label();
        cmbPsgBaru = new widget.ComboBox();
        jLabel422 = new widget.Label();
        KdPJR3 = new widget.TextBox();
        NmPJR3 = new widget.TextBox();
        BtnPJR3 = new widget.Button();
        jLabel292 = new widget.Label();
        Diagnosa3 = new widget.TextBox();
        jLabel293 = new widget.Label();
        TglPsg = new widget.Tanggal();
        jLabel312 = new widget.Label();
        jLabel320 = new widget.Label();
        cmbTanda1 = new widget.ComboBox();
        jLabel295 = new widget.Label();
        TglIADP = new widget.Tanggal();
        jLabel313 = new widget.Label();
        PenangananIADP = new widget.TextBox();
        jLabel296 = new widget.Label();
        TglPsgBaru = new widget.Tanggal();
        KdPJR5 = new widget.TextBox();
        NmPJR5 = new widget.TextBox();
        BtnPJR5 = new widget.Button();
        BtnPJR6 = new widget.Button();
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
        Kamar4 = new widget.TextBox();
        jLabel351 = new widget.Label();
        cmbTehnik = new widget.ComboBox();
        jLabel415 = new widget.Label();
        jLabel417 = new widget.Label();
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
        jLabel297 = new widget.Label();
        TglPsg1 = new widget.Tanggal();
        jLabel298 = new widget.Label();
        Diagnosa4 = new widget.TextBox();
        cmbTanda2 = new widget.ComboBox();
        jLabel323 = new widget.Label();
        jLabel352 = new widget.Label();
        cmbTehnik1 = new widget.ComboBox();
        jLabel425 = new widget.Label();
        KdAuditor5 = new widget.TextBox();
        NmAuditor5 = new widget.TextBox();
        BtnAuditor5 = new widget.Button();
        jLabel299 = new widget.Label();
        TglPsg2 = new widget.Tanggal();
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
        jLabel15 = new widget.Label();
        LCount2 = new widget.Label();
        BtnKeluar3 = new widget.Button();

        Pekerjaan.setEditable(false);
        Pekerjaan.setName("Pekerjaan"); // NOI18N
        Pekerjaan.setPreferredSize(new java.awt.Dimension(100, 23));

        WindowPilihOp.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowPilihOp.setName("WindowPilihOp"); // NOI18N
        WindowPilihOp.setUndecorated(true);
        WindowPilihOp.setResizable(false);

        internalFrame10.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 235, 225)), "::[ Operasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 70, 50))); // NOI18N
        internalFrame10.setName("internalFrame10"); // NOI18N
        internalFrame10.setLayout(new java.awt.BorderLayout(1, 1));

        panelBiasa5.setName("panelBiasa5"); // NOI18N
        panelBiasa5.setLayout(null);

        BtnSimpanBatalPindah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpanBatalPindah.setMnemonic('T');
        BtnSimpanBatalPindah.setText("Simpan");
        BtnSimpanBatalPindah.setToolTipText("Alt+T");
        BtnSimpanBatalPindah.setName("BtnSimpanBatalPindah"); // NOI18N
        BtnSimpanBatalPindah.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpanBatalPindah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanBatalPindahActionPerformed(evt);
            }
        });
        panelBiasa5.add(BtnSimpanBatalPindah);
        BtnSimpanBatalPindah.setBounds(330, 110, 100, 30);

        BtnKeluar5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar5.setMnemonic('K');
        BtnKeluar5.setText("Keluar");
        BtnKeluar5.setToolTipText("Alt+K");
        BtnKeluar5.setName("BtnKeluar5"); // NOI18N
        BtnKeluar5.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluar5ActionPerformed(evt);
            }
        });
        panelBiasa5.add(BtnKeluar5);
        BtnKeluar5.setBounds(450, 110, 100, 30);

        Scroll1.setToolTipText("Double click untuk memilih data");
        Scroll1.setName("Scroll1"); // NOI18N
        Scroll1.setOpaque(true);

        tbOp.setToolTipText("Klik dua kali untuk memilih data");
        tbOp.setName("tbOp"); // NOI18N
        tbOp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbOpMouseClicked(evt);
            }
        });
        tbOp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbOpKeyPressed(evt);
            }
        });
        Scroll1.setViewportView(tbOp);

        panelBiasa5.add(Scroll1);
        Scroll1.setBounds(10, 10, 570, 60);

        internalFrame10.add(panelBiasa5, java.awt.BorderLayout.CENTER);

        WindowPilihOp.getContentPane().add(internalFrame10, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pelaporan HAIs ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(50, 50, 50))); // NOI18N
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
        ISK.setOpaque(false);
        ISK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ISKMouseClicked(evt);
            }
        });
        ISK.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame7.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pelaporan Diare ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput8.setPreferredSize(new java.awt.Dimension(100, 355));
        FormInput8.setLayout(null);

        jLabel276.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel276.setText("Kondisi Pasien");
        jLabel276.setName("jLabel276"); // NOI18N
        FormInput8.add(jLabel276);
        jLabel276.setBounds(20, 230, 300, 20);

        jLabel279.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel279.setText("Tanggal mulai diare");
        jLabel279.setName("jLabel279"); // NOI18N
        FormInput8.add(jLabel279);
        jLabel279.setBounds(20, 130, 110, 20);

        Diagnosa.setEditable(false);
        Diagnosa.setFocusTraversalPolicyProvider(true);
        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DiagnosaActionPerformed(evt);
            }
        });
        FormInput8.add(Diagnosa);
        Diagnosa.setBounds(30, 100, 250, 23);

        jLabel280.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel280.setText("Hari Rawat");
        jLabel280.setName("jLabel280"); // NOI18N
        FormInput8.add(jLabel280);
        jLabel280.setBounds(400, 80, 320, 20);

        jLabel281.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel281.setText("Asal Makanan");
        jLabel281.setName("jLabel281"); // NOI18N
        FormInput8.add(jLabel281);
        jLabel281.setBounds(400, 130, 400, 20);

        Penanganan.setFocusTraversalPolicyProvider(true);
        Penanganan.setName("Penanganan"); // NOI18N
        Penanganan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PenangananActionPerformed(evt);
            }
        });
        FormInput8.add(Penanganan);
        Penanganan.setBounds(410, 200, 250, 23);

        jLabel286.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel286.setText("Penanganan yang dilakukan");
        jLabel286.setName("jLabel286"); // NOI18N
        FormInput8.add(jLabel286);
        jLabel286.setBounds(400, 180, 150, 20);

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
        Menit.setBounds(625, 40, 62, 23);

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

        label12.setText("Tanggal :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput9.add(label12);
        label12.setBounds(400, 40, 52, 23);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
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

        Kamar1.setEditable(false);
        Kamar1.setHighlighter(null);
        Kamar1.setName("Kamar1"); // NOI18N
        Kamar1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Kamar1KeyPressed(evt);
            }
        });
        FormInput9.add(Kamar1);
        Kamar1.setBounds(625, 10, 100, 23);

        FormInput8.add(FormInput9);
        FormInput9.setBounds(0, 0, 1060, 70);

        TglDiare.setForeground(new java.awt.Color(50, 70, 50));
        TglDiare.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglDiare.setDisplayFormat("dd-MM-yyyy");
        TglDiare.setName("TglDiare"); // NOI18N
        TglDiare.setOpaque(false);
        TglDiare.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglDiareActionPerformed(evt);
            }
        });
        TglDiare.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglDiareKeyPressed(evt);
            }
        });
        FormInput8.add(TglDiare);
        TglDiare.setBounds(30, 150, 110, 23);

        cmbKondisi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tenang", "Gelisah" }));
        cmbKondisi.setName("cmbKondisi"); // NOI18N
        cmbKondisi.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbKondisi);
        cmbKondisi.setBounds(30, 250, 80, 24);

        cmbAsal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Instalasi Gizi RS", "Dibawakan Keluarga", "Dari Makanan Pasien Lain", "Mengambil Sendiri" }));
        cmbAsal.setName("cmbAsal"); // NOI18N
        cmbAsal.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbAsal);
        cmbAsal.setBounds(410, 150, 130, 24);

        cmbHari.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "< 7 Hari", "8 - 14 Hari", "15 - 21 Hari", "> 21 Hari" }));
        cmbHari.setName("cmbHari"); // NOI18N
        cmbHari.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbHari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbHariActionPerformed(evt);
            }
        });
        FormInput8.add(cmbHari);
        cmbHari.setBounds(410, 100, 110, 24);

        jLabel294.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel294.setText("PETUGAS IPCLN");
        jLabel294.setName("jLabel294"); // NOI18N
        FormInput8.add(jLabel294);
        jLabel294.setBounds(400, 230, 130, 20);

        KdPJR.setEditable(false);
        KdPJR.setName("KdPJR"); // NOI18N
        KdPJR.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJRKeyPressed(evt);
            }
        });
        FormInput8.add(KdPJR);
        KdPJR.setBounds(410, 250, 100, 23);

        NmPJR.setEditable(false);
        NmPJR.setName("NmPJR"); // NOI18N
        NmPJR.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput8.add(NmPJR);
        NmPJR.setBounds(510, 250, 210, 23);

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
        BtnPJR.setBounds(720, 250, 28, 23);

        jLabel282.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel282.setText(" Diagnosa Utama");
        jLabel282.setName("jLabel282"); // NOI18N
        FormInput8.add(jLabel282);
        jLabel282.setBounds(20, 80, 90, 20);

        jLabel283.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel283.setText("Status Kemandirian Pasien");
        jLabel283.setName("jLabel283"); // NOI18N
        FormInput8.add(jLabel283);
        jLabel283.setBounds(20, 180, 400, 20);

        cmbKemandirian.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Minimal Care", "Partial Care", "Total Care" }));
        cmbKemandirian.setName("cmbKemandirian"); // NOI18N
        cmbKemandirian.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput8.add(cmbKemandirian);
        cmbKemandirian.setBounds(30, 200, 130, 24);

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

        TabRawat.addTab("Diare", ISK);

        ISK1.setBackground(new java.awt.Color(235, 255, 235));
        ISK1.setBorder(null);
        ISK1.setName("ISK1"); // NOI18N
        ISK1.setOpaque(false);
        ISK1.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame11.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pelaporan ISK ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame11.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame11.setName("internalFrame11"); // NOI18N
        internalFrame11.setPreferredSize(new java.awt.Dimension(202, 300));
        internalFrame11.setLayout(new java.awt.BorderLayout(1, 1));

        PanelInput9.setName("PanelInput9"); // NOI18N
        PanelInput9.setOpaque(false);
        PanelInput9.setPreferredSize(new java.awt.Dimension(192, 456));
        PanelInput9.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput8.setName("scrollInput8"); // NOI18N
        scrollInput8.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput14.setBackground(new java.awt.Color(250, 255, 245));
        FormInput14.setBorder(null);
        FormInput14.setName("FormInput14"); // NOI18N
        FormInput14.setPreferredSize(new java.awt.Dimension(100, 355));
        FormInput14.setLayout(null);

        Diagnosa5.setEditable(false);
        Diagnosa5.setFocusTraversalPolicyProvider(true);
        Diagnosa5.setName("Diagnosa5"); // NOI18N
        Diagnosa5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Diagnosa5ActionPerformed(evt);
            }
        });
        FormInput14.add(Diagnosa5);
        Diagnosa5.setBounds(30, 100, 250, 23);

        jLabel301.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel301.setText("Apakah dipasang DC baru?");
        jLabel301.setName("jLabel301"); // NOI18N
        FormInput14.add(jLabel301);
        jLabel301.setBounds(400, 80, 320, 20);

        Penanganan1.setFocusTraversalPolicyProvider(true);
        Penanganan1.setName("Penanganan1"); // NOI18N
        Penanganan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Penanganan1ActionPerformed(evt);
            }
        });
        FormInput14.add(Penanganan1);
        Penanganan1.setBounds(30, 350, 250, 23);

        jLabel304.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel304.setText("Penanganan yang dilakukan");
        jLabel304.setName("jLabel304"); // NOI18N
        FormInput14.add(jLabel304);
        jLabel304.setBounds(30, 330, 150, 20);

        FormInput15.setName("FormInput15"); // NOI18N
        FormInput15.setPreferredSize(new java.awt.Dimension(100, 100));
        FormInput15.setLayout(null);

        jLabel6.setText("No.Rawat :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormInput15.add(jLabel6);
        jLabel6.setBounds(0, 10, 80, 23);

        TNoRw6.setEditable(false);
        TNoRw6.setHighlighter(null);
        TNoRw6.setName("TNoRw6"); // NOI18N
        TNoRw6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRw6KeyPressed(evt);
            }
        });
        FormInput15.add(TNoRw6);
        TNoRw6.setBounds(84, 10, 136, 23);

        TNoRM6.setEditable(false);
        TNoRM6.setHighlighter(null);
        TNoRM6.setName("TNoRM6"); // NOI18N
        TNoRM6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRM6KeyPressed(evt);
            }
        });
        FormInput15.add(TNoRM6);
        TNoRM6.setBounds(222, 10, 112, 23);

        TPasien6.setEditable(false);
        TPasien6.setHighlighter(null);
        TPasien6.setName("TPasien6"); // NOI18N
        TPasien6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasien6KeyPressed(evt);
            }
        });
        FormInput15.add(TPasien6);
        TPasien6.setBounds(336, 10, 285, 23);

        label18.setText("Petugas :");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput15.add(label18);
        label18.setBounds(10, 40, 70, 23);

        KdPetugas5.setEditable(false);
        KdPetugas5.setName("KdPetugas5"); // NOI18N
        KdPetugas5.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KdPetugas5ActionPerformed(evt);
            }
        });
        KdPetugas5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugas5KeyPressed(evt);
            }
        });
        FormInput15.add(KdPetugas5);
        KdPetugas5.setBounds(84, 40, 100, 23);

        NmPetugas5.setEditable(false);
        NmPetugas5.setName("NmPetugas5"); // NOI18N
        NmPetugas5.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput15.add(NmPetugas5);
        NmPetugas5.setBounds(186, 40, 180, 23);

        BtnPetugas5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas5.setMnemonic('2');
        BtnPetugas5.setToolTipText("Alt+2");
        BtnPetugas5.setName("BtnPetugas5"); // NOI18N
        BtnPetugas5.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugas5ActionPerformed(evt);
            }
        });
        BtnPetugas5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugas5KeyPressed(evt);
            }
        });
        FormInput15.add(BtnPetugas5);
        BtnPetugas5.setBounds(366, 40, 28, 23);

        ChkKejadian5.setBorder(null);
        ChkKejadian5.setSelected(true);
        ChkKejadian5.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian5.setName("ChkKejadian5"); // NOI18N
        FormInput15.add(ChkKejadian5);
        ChkKejadian5.setBounds(750, 40, 23, 23);

        Detik5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik5.setName("Detik5"); // NOI18N
        Detik5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Detik5KeyPressed(evt);
            }
        });
        FormInput15.add(Detik5);
        Detik5.setBounds(690, 40, 62, 23);

        Menit5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit5.setName("Menit5"); // NOI18N
        Menit5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menit5KeyPressed(evt);
            }
        });
        FormInput15.add(Menit5);
        Menit5.setBounds(625, 40, 62, 23);

        Jam5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam5.setName("Jam5"); // NOI18N
        Jam5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jam5ActionPerformed(evt);
            }
        });
        Jam5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Jam5KeyPressed(evt);
            }
        });
        FormInput15.add(Jam5);
        Jam5.setBounds(560, 40, 62, 23);

        label13.setText("Tanggal :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput15.add(label13);
        label13.setBounds(400, 40, 52, 23);

        Tanggal5.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        Tanggal5.setDisplayFormat("dd-MM-yyyy");
        Tanggal5.setName("Tanggal5"); // NOI18N
        Tanggal5.setOpaque(false);
        Tanggal5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Tanggal5ActionPerformed(evt);
            }
        });
        Tanggal5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal5KeyPressed(evt);
            }
        });
        FormInput15.add(Tanggal5);
        Tanggal5.setBounds(460, 40, 90, 23);

        Kamar5.setEditable(false);
        Kamar5.setHighlighter(null);
        Kamar5.setName("Kamar5"); // NOI18N
        Kamar5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Kamar5KeyPressed(evt);
            }
        });
        FormInput15.add(Kamar5);
        Kamar5.setBounds(625, 10, 100, 23);

        FormInput14.add(FormInput15);
        FormInput15.setBounds(0, 0, 1060, 70);

        cmbDCbaru.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        cmbDCbaru.setName("cmbDCbaru"); // NOI18N
        cmbDCbaru.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbDCbaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDCbaruActionPerformed(evt);
            }
        });
        FormInput14.add(cmbDCbaru);
        cmbDCbaru.setBounds(410, 100, 110, 24);

        jLabel305.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel305.setText("PETUGAS IPCLN");
        jLabel305.setName("jLabel305"); // NOI18N
        FormInput14.add(jLabel305);
        jLabel305.setBounds(400, 250, 130, 20);

        KdPJR6.setEditable(false);
        KdPJR6.setName("KdPJR6"); // NOI18N
        KdPJR6.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR6KeyPressed(evt);
            }
        });
        FormInput14.add(KdPJR6);
        KdPJR6.setBounds(400, 270, 100, 23);

        NmPJR6.setEditable(false);
        NmPJR6.setName("NmPJR6"); // NOI18N
        NmPJR6.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput14.add(NmPJR6);
        NmPJR6.setBounds(500, 270, 210, 23);

        BtnPJR7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPJR7.setMnemonic('2');
        BtnPJR7.setToolTipText("Alt+2");
        BtnPJR7.setName("BtnPJR7"); // NOI18N
        BtnPJR7.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPJR7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPJR7ActionPerformed(evt);
            }
        });
        BtnPJR7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPJR7KeyPressed(evt);
            }
        });
        FormInput14.add(BtnPJR7);
        BtnPJR7.setBounds(710, 270, 28, 23);

        jLabel306.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel306.setText(" Diagnosa Utama");
        jLabel306.setName("jLabel306"); // NOI18N
        FormInput14.add(jLabel306);
        jLabel306.setBounds(30, 80, 90, 20);

        jLabel308.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel308.setText("Tanggal Pemasangan Dower Catheter Awal");
        jLabel308.setName("jLabel308"); // NOI18N
        FormInput14.add(jLabel308);
        jLabel308.setBounds(30, 180, 230, 20);

        TglDC.setForeground(new java.awt.Color(50, 70, 50));
        TglDC.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglDC.setDisplayFormat("dd-MM-yyyy");
        TglDC.setName("TglDC"); // NOI18N
        TglDC.setOpaque(false);
        TglDC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglDCActionPerformed(evt);
            }
        });
        TglDC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglDCKeyPressed(evt);
            }
        });
        FormInput14.add(TglDC);
        TglDC.setBounds(30, 200, 110, 23);

        jLabel426.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel426.setText("Perawat yg memasang DC awal");
        jLabel426.setName("jLabel426"); // NOI18N
        FormInput14.add(jLabel426);
        jLabel426.setBounds(30, 230, 180, 20);

        KdAuditor6.setEditable(false);
        KdAuditor6.setName("KdAuditor6"); // NOI18N
        KdAuditor6.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditor6KeyPressed(evt);
            }
        });
        FormInput14.add(KdAuditor6);
        KdAuditor6.setBounds(30, 250, 100, 23);

        NmAuditor6.setEditable(false);
        NmAuditor6.setName("NmAuditor6"); // NOI18N
        NmAuditor6.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput14.add(NmAuditor6);
        NmAuditor6.setBounds(130, 250, 210, 23);

        BtnAuditor6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAuditor6.setMnemonic('2');
        BtnAuditor6.setToolTipText("Alt+2");
        BtnAuditor6.setName("BtnAuditor6"); // NOI18N
        BtnAuditor6.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAuditor6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAuditor6ActionPerformed(evt);
            }
        });
        BtnAuditor6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAuditor6KeyPressed(evt);
            }
        });
        FormInput14.add(BtnAuditor6);
        BtnAuditor6.setBounds(340, 250, 28, 23);

        jLabel353.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel353.setText("Tanda tanda infeksi yang muncul");
        jLabel353.setName("jLabel353"); // NOI18N
        FormInput14.add(jLabel353);
        jLabel353.setBounds(30, 280, 320, 20);

        cmbTandaInfek.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Uretra Merah/Luka", "Nyeri/Sensasi terbakar saat BAK", "BAK tidak lancar (Sedikit tapi sering)", "Urin berbau tidak sedap dan keruh", "Demam, Menggigil", "Mual, Muntah", "Nyeri pinggang menjalar ke punggung" }));
        cmbTandaInfek.setName("cmbTandaInfek"); // NOI18N
        cmbTandaInfek.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbTandaInfek.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTandaInfekActionPerformed(evt);
            }
        });
        FormInput14.add(cmbTandaInfek);
        cmbTandaInfek.setBounds(30, 300, 160, 24);

        jLabel317.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel317.setText("Indikasi Pemasangan");
        jLabel317.setName("jLabel317"); // NOI18N
        FormInput14.add(jLabel317);
        jLabel317.setBounds(30, 130, 150, 20);

        Indikasi.setFocusTraversalPolicyProvider(true);
        Indikasi.setName("Indikasi"); // NOI18N
        Indikasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IndikasiActionPerformed(evt);
            }
        });
        FormInput14.add(Indikasi);
        Indikasi.setBounds(30, 150, 250, 23);

        jLabel318.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel318.setText("Tanggal Pemasangan Dower Catheter Baru");
        jLabel318.setName("jLabel318"); // NOI18N
        FormInput14.add(jLabel318);
        jLabel318.setBounds(400, 140, 230, 20);

        TglDCbaru.setForeground(new java.awt.Color(50, 70, 50));
        TglDCbaru.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglDCbaru.setDisplayFormat("dd-MM-yyyy");
        TglDCbaru.setName("TglDCbaru"); // NOI18N
        TglDCbaru.setOpaque(false);
        TglDCbaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglDCbaruActionPerformed(evt);
            }
        });
        TglDCbaru.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglDCbaruKeyPressed(evt);
            }
        });
        FormInput14.add(TglDCbaru);
        TglDCbaru.setBounds(400, 160, 110, 23);

        jLabel427.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel427.setText("Perawat yg memasang DC Baru");
        jLabel427.setName("jLabel427"); // NOI18N
        FormInput14.add(jLabel427);
        jLabel427.setBounds(400, 190, 180, 20);

        KdAuditor7.setEditable(false);
        KdAuditor7.setName("KdAuditor7"); // NOI18N
        KdAuditor7.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditor7KeyPressed(evt);
            }
        });
        FormInput14.add(KdAuditor7);
        KdAuditor7.setBounds(400, 210, 100, 23);

        NmAuditor7.setEditable(false);
        NmAuditor7.setName("NmAuditor7"); // NOI18N
        NmAuditor7.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput14.add(NmAuditor7);
        NmAuditor7.setBounds(500, 210, 210, 23);

        BtnAuditor7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAuditor7.setMnemonic('2');
        BtnAuditor7.setToolTipText("Alt+2");
        BtnAuditor7.setName("BtnAuditor7"); // NOI18N
        BtnAuditor7.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAuditor7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAuditor7ActionPerformed(evt);
            }
        });
        BtnAuditor7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAuditor7KeyPressed(evt);
            }
        });
        FormInput14.add(BtnAuditor7);
        BtnAuditor7.setBounds(710, 210, 28, 23);

        scrollInput8.setViewportView(FormInput14);

        PanelInput9.add(scrollInput8, java.awt.BorderLayout.CENTER);

        ChkInputISK1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputISK1.setMnemonic('M');
        ChkInputISK1.setText(".: Input Data");
        ChkInputISK1.setBorderPainted(true);
        ChkInputISK1.setBorderPaintedFlat(true);
        ChkInputISK1.setFocusable(false);
        ChkInputISK1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInputISK1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInputISK1.setName("ChkInputISK1"); // NOI18N
        ChkInputISK1.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInputISK1.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInputISK1.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputISK1.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInputISK1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputISK1ActionPerformed(evt);
            }
        });
        PanelInput9.add(ChkInputISK1, java.awt.BorderLayout.PAGE_END);

        internalFrame11.add(PanelInput9, java.awt.BorderLayout.PAGE_START);

        ScrollISK1.setName("ScrollISK1"); // NOI18N
        ScrollISK1.setOpaque(true);

        tbISK1.setAutoCreateRowSorter(true);
        tbISK1.setName("tbISK1"); // NOI18N
        tbISK1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbISK1MouseClicked(evt);
            }
        });
        tbISK1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbISK1KeyPressed(evt);
            }
        });
        ScrollISK1.setViewportView(tbISK1);

        internalFrame11.add(ScrollISK1, java.awt.BorderLayout.CENTER);

        ISK1.add(internalFrame11, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("ISK", ISK1);

        IDO.setBackground(new java.awt.Color(235, 255, 235));
        IDO.setBorder(null);
        IDO.setName("Bundle IDO"); // NOI18N
        IDO.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame8.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pelaporan IDO ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        Tanggal1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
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
        Menit1.setBounds(625, 40, 62, 23);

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
        ChkKejadian1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkKejadian1ActionPerformed(evt);
            }
        });
        FormInput11.add(ChkKejadian1);
        ChkKejadian1.setBounds(750, 40, 23, 23);

        Kamar.setEditable(false);
        Kamar.setHighlighter(null);
        Kamar.setName("Kamar"); // NOI18N
        Kamar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KamarActionPerformed(evt);
            }
        });
        Kamar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KamarKeyPressed(evt);
            }
        });
        FormInput11.add(Kamar);
        Kamar.setBounds(625, 10, 100, 23);

        FormInput10.add(FormInput11);
        FormInput11.setBounds(0, 0, 1060, 80);

        Ope.setFocusTraversalPolicyProvider(true);
        Ope.setName("Ope"); // NOI18N
        Ope.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OpeActionPerformed(evt);
            }
        });
        FormInput10.add(Ope);
        Ope.setBounds(30, 160, 250, 23);

        jLabel314.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel314.setText("Operasi yang dilakukan");
        jLabel314.setName("jLabel314"); // NOI18N
        FormInput10.add(jLabel314);
        jLabel314.setBounds(20, 140, 130, 20);

        jLabel315.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel315.setText("Dokter operator");
        jLabel315.setName("jLabel315"); // NOI18N
        FormInput10.add(jLabel315);
        jLabel315.setBounds(20, 240, 320, 20);

        DokOpe.setFocusTraversalPolicyProvider(true);
        DokOpe.setName("DokOpe"); // NOI18N
        DokOpe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DokOpeActionPerformed(evt);
            }
        });
        FormInput10.add(DokOpe);
        DokOpe.setBounds(30, 260, 250, 23);

        jLabel319.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel319.setText("Tanda-tanda infeksi yang muncul");
        jLabel319.setName("jLabel319"); // NOI18N
        FormInput10.add(jLabel319);
        jLabel319.setBounds(20, 290, 330, 20);

        jLabel321.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel321.setText("Apakah diadakan operasi ulang?");
        jLabel321.setName("jLabel321"); // NOI18N
        FormInput10.add(jLabel321);
        jLabel321.setBounds(420, 90, 340, 20);

        cmbOpUlang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        cmbOpUlang.setName("cmbOpUlang"); // NOI18N
        cmbOpUlang.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbOpUlang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbOpUlangActionPerformed(evt);
            }
        });
        FormInput10.add(cmbOpUlang);
        cmbOpUlang.setBounds(420, 110, 80, 24);

        cmbTanda.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Rubor", "Tumor", "Kalor", "Dolor", "Funtio Lesa" }));
        cmbTanda.setName("cmbTanda"); // NOI18N
        cmbTanda.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbTanda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTandaActionPerformed(evt);
            }
        });
        FormInput10.add(cmbTanda);
        cmbTanda.setBounds(20, 310, 110, 24);

        jLabel302.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel302.setText("PETUGAS IPCLN");
        jLabel302.setName("jLabel302"); // NOI18N
        FormInput10.add(jLabel302);
        jLabel302.setBounds(410, 200, 110, 20);

        KdPJR1.setEditable(false);
        KdPJR1.setName("KdPJR1"); // NOI18N
        KdPJR1.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR1KeyPressed(evt);
            }
        });
        FormInput10.add(KdPJR1);
        KdPJR1.setBounds(420, 220, 100, 23);

        NmPJR1.setEditable(false);
        NmPJR1.setName("NmPJR1"); // NOI18N
        NmPJR1.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput10.add(NmPJR1);
        NmPJR1.setBounds(520, 220, 210, 23);

        BtnPilihOpe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPilihOpe.setMnemonic('2');
        BtnPilihOpe.setToolTipText("Alt+2");
        BtnPilihOpe.setName("BtnPilihOpe"); // NOI18N
        BtnPilihOpe.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPilihOpe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPilihOpeActionPerformed(evt);
            }
        });
        BtnPilihOpe.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPilihOpeKeyPressed(evt);
            }
        });
        FormInput10.add(BtnPilihOpe);
        BtnPilihOpe.setBounds(280, 160, 28, 23);

        Diagnosa1.setEditable(false);
        Diagnosa1.setFocusTraversalPolicyProvider(true);
        Diagnosa1.setName("Diagnosa1"); // NOI18N
        Diagnosa1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Diagnosa1ActionPerformed(evt);
            }
        });
        FormInput10.add(Diagnosa1);
        Diagnosa1.setBounds(30, 110, 250, 23);

        jLabel284.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel284.setText(" Diagnosa Utama");
        jLabel284.setName("jLabel284"); // NOI18N
        FormInput10.add(jLabel284);
        jLabel284.setBounds(20, 90, 90, 20);

        jLabel285.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel285.setText("Tanggal diketahui adanya IDO");
        jLabel285.setName("jLabel285"); // NOI18N
        FormInput10.add(jLabel285);
        jLabel285.setBounds(20, 340, 200, 20);

        TglIDO.setForeground(new java.awt.Color(50, 70, 50));
        TglIDO.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglIDO.setDisplayFormat("dd-MM-yyyy");
        TglIDO.setName("TglIDO"); // NOI18N
        TglIDO.setOpaque(false);
        TglIDO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglIDOActionPerformed(evt);
            }
        });
        TglIDO.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglIDOKeyPressed(evt);
            }
        });
        FormInput10.add(TglIDO);
        TglIDO.setBounds(20, 360, 110, 23);

        jLabel287.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel287.setText("Penanganan yang dilakukan");
        jLabel287.setName("jLabel287"); // NOI18N
        FormInput10.add(jLabel287);
        jLabel287.setBounds(20, 390, 150, 20);

        PenangananIDO.setFocusTraversalPolicyProvider(true);
        PenangananIDO.setName("PenangananIDO"); // NOI18N
        PenangananIDO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PenangananIDOActionPerformed(evt);
            }
        });
        FormInput10.add(PenangananIDO);
        PenangananIDO.setBounds(30, 410, 250, 23);

        jLabel288.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel288.setText("Tanggal Operasi Ulang");
        jLabel288.setName("jLabel288"); // NOI18N
        FormInput10.add(jLabel288);
        jLabel288.setBounds(420, 140, 200, 20);

        TglOpUIg.setForeground(new java.awt.Color(50, 70, 50));
        TglOpUIg.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglOpUIg.setDisplayFormat("dd-MM-yyyy");
        TglOpUIg.setName("TglOpUIg"); // NOI18N
        TglOpUIg.setOpaque(false);
        TglOpUIg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglOpUIgActionPerformed(evt);
            }
        });
        TglOpUIg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglOpUIgKeyPressed(evt);
            }
        });
        FormInput10.add(TglOpUIg);
        TglOpUIg.setBounds(420, 160, 110, 23);

        jLabel316.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel316.setText("Tanggal Operasi");
        jLabel316.setName("jLabel316"); // NOI18N
        FormInput10.add(jLabel316);
        jLabel316.setBounds(20, 190, 130, 20);

        TglOp.setFocusTraversalPolicyProvider(true);
        TglOp.setName("TglOp"); // NOI18N
        TglOp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglOpActionPerformed(evt);
            }
        });
        FormInput10.add(TglOp);
        TglOp.setBounds(30, 210, 250, 23);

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
        BtnPJR1.setBounds(730, 220, 28, 23);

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

        TabRawat.addTab("IDO", IDO);

        VAP.setBackground(new java.awt.Color(235, 255, 235));
        VAP.setBorder(null);
        VAP.setName("VAP"); // NOI18N
        VAP.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame9.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pelaporan VAP ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput12.setPreferredSize(new java.awt.Dimension(100, 430));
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
        Tanggal2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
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
        Menit2.setBounds(625, 40, 62, 23);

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

        Kamar2.setEditable(false);
        Kamar2.setHighlighter(null);
        Kamar2.setName("Kamar2"); // NOI18N
        Kamar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Kamar2ActionPerformed(evt);
            }
        });
        Kamar2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Kamar2KeyPressed(evt);
            }
        });
        FormInput13.add(Kamar2);
        Kamar2.setBounds(625, 10, 100, 23);

        FormInput12.add(FormInput13);
        FormInput13.setBounds(0, 0, 1060, 70);

        jLabel309.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel309.setText("DPJP");
        jLabel309.setName("jLabel309"); // NOI18N
        FormInput12.add(jLabel309);
        jLabel309.setBounds(30, 180, 290, 20);

        cmbSuhu.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "36,5-38,4", "38,5-38,9", ">39 atau <36" }));
        cmbSuhu.setName("cmbSuhu"); // NOI18N
        cmbSuhu.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbSuhu);
        cmbSuhu.setBounds(30, 250, 100, 24);

        jLabel311.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel311.setText("Sekresi Trakea");
        jLabel311.setName("jLabel311"); // NOI18N
        FormInput12.add(jLabel311);
        jLabel311.setBounds(30, 330, 180, 20);

        cmbSekresi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Sedikit", "Sedang", "Sedang+Bernanah", "Banyak" }));
        cmbSekresi.setName("cmbSekresi"); // NOI18N
        cmbSekresi.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbSekresi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSekresiActionPerformed(evt);
            }
        });
        FormInput12.add(cmbSekresi);
        cmbSekresi.setBounds(30, 350, 110, 24);

        jLabel322.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel322.setText("Oksigenasi");
        jLabel322.setName("jLabel322"); // NOI18N
        FormInput12.add(jLabel322);
        jLabel322.setBounds(420, 80, 290, 20);

        cmbOksigenasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { ">240 atau ARDS", "<240 atau tidak ARDS" }));
        cmbOksigenasi.setName("cmbOksigenasi"); // NOI18N
        cmbOksigenasi.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbOksigenasi);
        cmbOksigenasi.setBounds(420, 100, 140, 24);

        jLabel373.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel373.setText("Foto Thoraks");
        jLabel373.setName("jLabel373"); // NOI18N
        FormInput12.add(jLabel373);
        jLabel373.setBounds(420, 130, 290, 20);

        cmbThoraks.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Infiltrat", "Bercak atau infiltrat difus", "Infiltrat terlokalisir" }));
        cmbThoraks.setName("cmbThoraks"); // NOI18N
        cmbThoraks.setPreferredSize(new java.awt.Dimension(72, 24));
        FormInput12.add(cmbThoraks);
        cmbThoraks.setBounds(420, 150, 140, 24);

        jLabel378.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel378.setText("Jumlah Leukosit Darah");
        jLabel378.setName("jLabel378"); // NOI18N
        FormInput12.add(jLabel378);
        jLabel378.setBounds(30, 280, 290, 20);

        cmbLeukosit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "4000-11000", "<4000", ">11000" }));
        cmbLeukosit.setName("cmbLeukosit"); // NOI18N
        cmbLeukosit.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbLeukosit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbLeukositActionPerformed(evt);
            }
        });
        FormInput12.add(cmbLeukosit);
        cmbLeukosit.setBounds(30, 300, 110, 24);

        jLabel383.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel383.setText("Suhu Tubuh Pasien");
        jLabel383.setName("jLabel383"); // NOI18N
        FormInput12.add(jLabel383);
        jLabel383.setBounds(30, 230, 220, 20);

        jLabel388.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel388.setText("NAMA PETUGAS IPCLN");
        jLabel388.setName("jLabel388"); // NOI18N
        FormInput12.add(jLabel388);
        jLabel388.setBounds(420, 280, 110, 20);

        KdPJR2.setEditable(false);
        KdPJR2.setName("KdPJR2"); // NOI18N
        KdPJR2.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR2KeyPressed(evt);
            }
        });
        FormInput12.add(KdPJR2);
        KdPJR2.setBounds(420, 300, 100, 23);

        NmPJR2.setEditable(false);
        NmPJR2.setName("NmPJR2"); // NOI18N
        NmPJR2.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput12.add(NmPJR2);
        NmPJR2.setBounds(520, 300, 210, 23);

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
        BtnPJR2.setBounds(730, 300, 28, 23);

        jLabel289.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel289.setText("Tanggal diketahui adanya VAP");
        jLabel289.setName("jLabel289"); // NOI18N
        FormInput12.add(jLabel289);
        jLabel289.setBounds(420, 180, 200, 20);

        TglVAP.setForeground(new java.awt.Color(50, 70, 50));
        TglVAP.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglVAP.setDisplayFormat("dd-MM-yyyy");
        TglVAP.setName("TglVAP"); // NOI18N
        TglVAP.setOpaque(false);
        TglVAP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglVAPActionPerformed(evt);
            }
        });
        TglVAP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglVAPKeyPressed(evt);
            }
        });
        FormInput12.add(TglVAP);
        TglVAP.setBounds(420, 200, 110, 23);

        TglETT.setForeground(new java.awt.Color(50, 70, 50));
        TglETT.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglETT.setDisplayFormat("dd-MM-yyyy");
        TglETT.setName("TglETT"); // NOI18N
        TglETT.setOpaque(false);
        TglETT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglETTActionPerformed(evt);
            }
        });
        TglETT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglETTKeyPressed(evt);
            }
        });
        FormInput12.add(TglETT);
        TglETT.setBounds(30, 150, 110, 23);

        jLabel290.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel290.setText("Tanggal Intubasi/Pemasangan ETT");
        jLabel290.setName("jLabel290"); // NOI18N
        FormInput12.add(jLabel290);
        jLabel290.setBounds(30, 130, 200, 20);

        DPJP.setFocusTraversalPolicyProvider(true);
        DPJP.setName("DPJP"); // NOI18N
        DPJP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DPJPActionPerformed(evt);
            }
        });
        FormInput12.add(DPJP);
        DPJP.setBounds(30, 200, 250, 23);

        jLabel310.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel310.setText("Penanganan");
        jLabel310.setName("jLabel310"); // NOI18N
        FormInput12.add(jLabel310);
        jLabel310.setBounds(420, 230, 290, 20);

        PenangananVAp.setFocusTraversalPolicyProvider(true);
        PenangananVAp.setName("PenangananVAp"); // NOI18N
        PenangananVAp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PenangananVApActionPerformed(evt);
            }
        });
        FormInput12.add(PenangananVAp);
        PenangananVAp.setBounds(420, 250, 250, 23);

        jLabel291.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel291.setText(" Diagnosa Utama");
        jLabel291.setName("jLabel291"); // NOI18N
        FormInput12.add(jLabel291);
        jLabel291.setBounds(30, 80, 90, 20);

        Diagnosa2.setEditable(false);
        Diagnosa2.setFocusTraversalPolicyProvider(true);
        Diagnosa2.setName("Diagnosa2"); // NOI18N
        Diagnosa2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Diagnosa2ActionPerformed(evt);
            }
        });
        FormInput12.add(Diagnosa2);
        Diagnosa2.setBounds(30, 100, 250, 23);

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

        TabRawat.addTab("VAP", VAP);

        IDAP.setBackground(new java.awt.Color(235, 255, 235));
        IDAP.setBorder(null);
        IDAP.setName("BundleIADP"); // NOI18N
        IDAP.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pelaporan IADP ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput4.setPreferredSize(new java.awt.Dimension(100, 430));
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
        Tanggal3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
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
        Menit3.setBounds(625, 40, 62, 23);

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

        Kamar3.setEditable(false);
        Kamar3.setHighlighter(null);
        Kamar3.setName("Kamar3"); // NOI18N
        Kamar3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Kamar3ActionPerformed(evt);
            }
        });
        Kamar3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Kamar3KeyPressed(evt);
            }
        });
        FormInput5.add(Kamar3);
        Kamar3.setBounds(625, 10, 100, 23);

        FormInput4.add(FormInput5);
        FormInput5.setBounds(0, 0, 1060, 80);

        jLabel401.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel401.setText("Apakah dilakukan penggantian pemasangan baru");
        jLabel401.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel401.setName("jLabel401"); // NOI18N
        FormInput4.add(jLabel401);
        jLabel401.setBounds(500, 80, 235, 20);

        cmbPsgBaru.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        cmbPsgBaru.setName("cmbPsgBaru"); // NOI18N
        cmbPsgBaru.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbPsgBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbPsgBaruActionPerformed(evt);
            }
        });
        FormInput4.add(cmbPsgBaru);
        cmbPsgBaru.setBounds(500, 100, 80, 24);

        jLabel422.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel422.setText("NAMA PETUGAS IPCLN");
        jLabel422.setName("jLabel422"); // NOI18N
        FormInput4.add(jLabel422);
        jLabel422.setBounds(500, 200, 110, 20);

        KdPJR3.setEditable(false);
        KdPJR3.setName("KdPJR3"); // NOI18N
        KdPJR3.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR3KeyPressed(evt);
            }
        });
        FormInput4.add(KdPJR3);
        KdPJR3.setBounds(500, 220, 100, 23);

        NmPJR3.setEditable(false);
        NmPJR3.setName("NmPJR3"); // NOI18N
        NmPJR3.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput4.add(NmPJR3);
        NmPJR3.setBounds(600, 220, 210, 23);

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
        BtnPJR3.setBounds(370, 200, 28, 23);

        jLabel292.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel292.setText(" Diagnosa Utama");
        jLabel292.setName("jLabel292"); // NOI18N
        FormInput4.add(jLabel292);
        jLabel292.setBounds(30, 80, 90, 20);

        Diagnosa3.setEditable(false);
        Diagnosa3.setFocusTraversalPolicyProvider(true);
        Diagnosa3.setName("Diagnosa3"); // NOI18N
        Diagnosa3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Diagnosa3ActionPerformed(evt);
            }
        });
        FormInput4.add(Diagnosa3);
        Diagnosa3.setBounds(30, 100, 250, 23);

        jLabel293.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel293.setText("Tanggal Pemasangan");
        jLabel293.setName("jLabel293"); // NOI18N
        FormInput4.add(jLabel293);
        jLabel293.setBounds(30, 130, 200, 20);

        TglPsg.setForeground(new java.awt.Color(50, 70, 50));
        TglPsg.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglPsg.setDisplayFormat("dd-MM-yyyy");
        TglPsg.setName("TglPsg"); // NOI18N
        TglPsg.setOpaque(false);
        TglPsg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglPsgActionPerformed(evt);
            }
        });
        TglPsg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPsgKeyPressed(evt);
            }
        });
        FormInput4.add(TglPsg);
        TglPsg.setBounds(30, 150, 110, 23);

        jLabel312.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel312.setText("Dokter/Petugas Operator");
        jLabel312.setName("jLabel312"); // NOI18N
        FormInput4.add(jLabel312);
        jLabel312.setBounds(30, 180, 290, 20);

        jLabel320.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel320.setText("Tanda-tanda infeksi yang muncul");
        jLabel320.setName("jLabel320"); // NOI18N
        FormInput4.add(jLabel320);
        jLabel320.setBounds(30, 230, 330, 20);

        cmbTanda1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Rubor", "Tumor", "Kalor", "Dolor", "Funtio Lesa" }));
        cmbTanda1.setName("cmbTanda1"); // NOI18N
        cmbTanda1.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbTanda1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTanda1ActionPerformed(evt);
            }
        });
        FormInput4.add(cmbTanda1);
        cmbTanda1.setBounds(30, 250, 110, 24);

        jLabel295.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel295.setText("Tanggal Diketahui IADP");
        jLabel295.setName("jLabel295"); // NOI18N
        FormInput4.add(jLabel295);
        jLabel295.setBounds(30, 280, 200, 20);

        TglIADP.setForeground(new java.awt.Color(50, 70, 50));
        TglIADP.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglIADP.setDisplayFormat("dd-MM-yyyy");
        TglIADP.setName("TglIADP"); // NOI18N
        TglIADP.setOpaque(false);
        TglIADP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglIADPActionPerformed(evt);
            }
        });
        TglIADP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglIADPKeyPressed(evt);
            }
        });
        FormInput4.add(TglIADP);
        TglIADP.setBounds(30, 300, 110, 23);

        jLabel313.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel313.setText("Penanganan");
        jLabel313.setName("jLabel313"); // NOI18N
        FormInput4.add(jLabel313);
        jLabel313.setBounds(30, 330, 290, 20);

        PenangananIADP.setFocusTraversalPolicyProvider(true);
        PenangananIADP.setName("PenangananIADP"); // NOI18N
        PenangananIADP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PenangananIADPActionPerformed(evt);
            }
        });
        FormInput4.add(PenangananIADP);
        PenangananIADP.setBounds(30, 350, 250, 23);

        jLabel296.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel296.setText("Tanggal Pemasangan baru");
        jLabel296.setName("jLabel296"); // NOI18N
        FormInput4.add(jLabel296);
        jLabel296.setBounds(500, 140, 200, 20);

        TglPsgBaru.setForeground(new java.awt.Color(50, 70, 50));
        TglPsgBaru.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglPsgBaru.setDisplayFormat("dd-MM-yyyy");
        TglPsgBaru.setName("TglPsgBaru"); // NOI18N
        TglPsgBaru.setOpaque(false);
        TglPsgBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglPsgBaruActionPerformed(evt);
            }
        });
        TglPsgBaru.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPsgBaruKeyPressed(evt);
            }
        });
        FormInput4.add(TglPsgBaru);
        TglPsgBaru.setBounds(500, 160, 110, 23);

        KdPJR5.setEditable(false);
        KdPJR5.setName("KdPJR5"); // NOI18N
        KdPJR5.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR5KeyPressed(evt);
            }
        });
        FormInput4.add(KdPJR5);
        KdPJR5.setBounds(30, 200, 100, 23);

        NmPJR5.setEditable(false);
        NmPJR5.setName("NmPJR5"); // NOI18N
        NmPJR5.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput4.add(NmPJR5);
        NmPJR5.setBounds(130, 200, 210, 23);

        BtnPJR5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPJR5.setMnemonic('2');
        BtnPJR5.setToolTipText("Alt+2");
        BtnPJR5.setName("BtnPJR5"); // NOI18N
        BtnPJR5.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPJR5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPJR5ActionPerformed(evt);
            }
        });
        BtnPJR5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPJR5KeyPressed(evt);
            }
        });
        FormInput4.add(BtnPJR5);
        BtnPJR5.setBounds(340, 200, 28, 23);

        BtnPJR6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPJR6.setMnemonic('2');
        BtnPJR6.setToolTipText("Alt+2");
        BtnPJR6.setName("BtnPJR6"); // NOI18N
        BtnPJR6.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPJR6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPJR6ActionPerformed(evt);
            }
        });
        BtnPJR6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPJR6KeyPressed(evt);
            }
        });
        FormInput4.add(BtnPJR6);
        BtnPJR6.setBounds(810, 220, 28, 23);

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

        TabRawat.addTab("IADP", IDAP);

        Phlebitis.setBackground(new java.awt.Color(235, 255, 235));
        Phlebitis.setBorder(null);
        Phlebitis.setName("Phlebitis"); // NOI18N
        Phlebitis.setLayout(new java.awt.BorderLayout(1, 1));

        internalFrame6.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pelalporan Phlebitis ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput6.setPreferredSize(new java.awt.Dimension(100, 430));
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
        Tanggal4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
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
        Menit4.setBounds(625, 40, 62, 23);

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

        Kamar4.setEditable(false);
        Kamar4.setHighlighter(null);
        Kamar4.setName("Kamar4"); // NOI18N
        Kamar4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Kamar4ActionPerformed(evt);
            }
        });
        Kamar4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Kamar4KeyPressed(evt);
            }
        });
        FormInput7.add(Kamar4);
        Kamar4.setBounds(625, 10, 100, 23);

        FormInput6.add(FormInput7);
        FormInput7.setBounds(0, 0, 1060, 80);

        jLabel351.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel351.setText("Lokasi Penusukan jarum infus awal");
        jLabel351.setName("jLabel351"); // NOI18N
        FormInput6.add(jLabel351);
        jLabel351.setBounds(40, 230, 320, 20);

        cmbTehnik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Lengan Kanan", "Lengan Kiri", "Kaki Kanan", "Kaki Kiri" }));
        cmbTehnik.setName("cmbTehnik"); // NOI18N
        cmbTehnik.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbTehnik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTehnikActionPerformed(evt);
            }
        });
        FormInput6.add(cmbTehnik);
        cmbTehnik.setBounds(40, 250, 140, 24);

        jLabel415.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel415.setText("Cairan Infus yang diberikan");
        jLabel415.setName("jLabel415"); // NOI18N
        FormInput6.add(jLabel415);
        jLabel415.setBounds(40, 290, 290, 20);

        jLabel417.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel417.setText("Penanganan yang dilakukan terhadap infeksi");
        jLabel417.setName("jLabel417"); // NOI18N
        FormInput6.add(jLabel417);
        jLabel417.setBounds(440, 90, 340, 20);

        LainPemilihan.setFocusTraversalPolicyProvider(true);
        LainPemilihan.setName("LainPemilihan"); // NOI18N
        LainPemilihan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LainPemilihanActionPerformed(evt);
            }
        });
        FormInput6.add(LainPemilihan);
        LainPemilihan.setBounds(40, 310, 230, 23);

        cmbInfeksi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Dipindah Lokasi Infus", "Infus Dilepas" }));
        cmbInfeksi.setName("cmbInfeksi"); // NOI18N
        cmbInfeksi.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbInfeksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbInfeksiActionPerformed(evt);
            }
        });
        FormInput6.add(cmbInfeksi);
        cmbInfeksi.setBounds(440, 110, 120, 24);

        jLabel423.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel423.setText("Perawat yg memasang infus awal");
        jLabel423.setName("jLabel423"); // NOI18N
        FormInput6.add(jLabel423);
        jLabel423.setBounds(40, 180, 180, 20);

        KdAuditor4.setEditable(false);
        KdAuditor4.setName("KdAuditor4"); // NOI18N
        KdAuditor4.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditor4KeyPressed(evt);
            }
        });
        FormInput6.add(KdAuditor4);
        KdAuditor4.setBounds(40, 200, 100, 23);

        NmAuditor4.setEditable(false);
        NmAuditor4.setName("NmAuditor4"); // NOI18N
        NmAuditor4.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput6.add(NmAuditor4);
        NmAuditor4.setBounds(140, 200, 210, 23);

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
        BtnAuditor4.setBounds(350, 200, 28, 23);

        jLabel424.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel424.setText("NAMA PETUGAS IPCLN");
        jLabel424.setName("jLabel424"); // NOI18N
        FormInput6.add(jLabel424);
        jLabel424.setBounds(440, 290, 110, 20);

        KdPJR4.setEditable(false);
        KdPJR4.setName("KdPJR4"); // NOI18N
        KdPJR4.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPJR4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPJR4KeyPressed(evt);
            }
        });
        FormInput6.add(KdPJR4);
        KdPJR4.setBounds(450, 310, 100, 23);

        NmPJR4.setEditable(false);
        NmPJR4.setName("NmPJR4"); // NOI18N
        NmPJR4.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput6.add(NmPJR4);
        NmPJR4.setBounds(550, 310, 210, 23);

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
        BtnPJR4.setBounds(760, 310, 28, 23);

        jLabel297.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel297.setText("Tanggal Pemasangan Infus Awal");
        jLabel297.setName("jLabel297"); // NOI18N
        FormInput6.add(jLabel297);
        jLabel297.setBounds(40, 130, 200, 20);

        TglPsg1.setForeground(new java.awt.Color(50, 70, 50));
        TglPsg1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglPsg1.setDisplayFormat("dd-MM-yyyy");
        TglPsg1.setName("TglPsg1"); // NOI18N
        TglPsg1.setOpaque(false);
        TglPsg1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglPsg1ActionPerformed(evt);
            }
        });
        TglPsg1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPsg1KeyPressed(evt);
            }
        });
        FormInput6.add(TglPsg1);
        TglPsg1.setBounds(40, 150, 110, 23);

        jLabel298.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel298.setText(" Diagnosa Utama");
        jLabel298.setName("jLabel298"); // NOI18N
        FormInput6.add(jLabel298);
        jLabel298.setBounds(40, 80, 90, 20);

        Diagnosa4.setEditable(false);
        Diagnosa4.setFocusTraversalPolicyProvider(true);
        Diagnosa4.setName("Diagnosa4"); // NOI18N
        Diagnosa4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Diagnosa4ActionPerformed(evt);
            }
        });
        FormInput6.add(Diagnosa4);
        Diagnosa4.setBounds(40, 100, 250, 23);

        cmbTanda2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Rubor", "Tumor", "Kalor", "Dolor", "Funtio Lesa" }));
        cmbTanda2.setName("cmbTanda2"); // NOI18N
        cmbTanda2.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbTanda2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTanda2ActionPerformed(evt);
            }
        });
        FormInput6.add(cmbTanda2);
        cmbTanda2.setBounds(40, 360, 110, 24);

        jLabel323.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel323.setText("Tanda-tanda infeksi yang muncul");
        jLabel323.setName("jLabel323"); // NOI18N
        FormInput6.add(jLabel323);
        jLabel323.setBounds(40, 340, 330, 20);

        jLabel352.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel352.setText("Lokasi Penusukan jarum infus baru");
        jLabel352.setName("jLabel352"); // NOI18N
        FormInput6.add(jLabel352);
        jLabel352.setBounds(440, 240, 320, 20);

        cmbTehnik1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Lengan Kanan", "Lengan Kiri", "Kaki Kanan", "Kaki Kiri", "-" }));
        cmbTehnik1.setName("cmbTehnik1"); // NOI18N
        cmbTehnik1.setPreferredSize(new java.awt.Dimension(72, 24));
        cmbTehnik1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTehnik1ActionPerformed(evt);
            }
        });
        FormInput6.add(cmbTehnik1);
        cmbTehnik1.setBounds(440, 260, 140, 24);

        jLabel425.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel425.setText("Perawat yg memasang infus baru");
        jLabel425.setName("jLabel425"); // NOI18N
        FormInput6.add(jLabel425);
        jLabel425.setBounds(440, 190, 180, 20);

        KdAuditor5.setEditable(false);
        KdAuditor5.setName("KdAuditor5"); // NOI18N
        KdAuditor5.setPreferredSize(new java.awt.Dimension(80, 23));
        KdAuditor5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdAuditor5KeyPressed(evt);
            }
        });
        FormInput6.add(KdAuditor5);
        KdAuditor5.setBounds(440, 210, 100, 23);

        NmAuditor5.setEditable(false);
        NmAuditor5.setName("NmAuditor5"); // NOI18N
        NmAuditor5.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput6.add(NmAuditor5);
        NmAuditor5.setBounds(540, 210, 210, 23);

        BtnAuditor5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAuditor5.setMnemonic('2');
        BtnAuditor5.setToolTipText("Alt+2");
        BtnAuditor5.setName("BtnAuditor5"); // NOI18N
        BtnAuditor5.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAuditor5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAuditor5ActionPerformed(evt);
            }
        });
        BtnAuditor5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAuditor5KeyPressed(evt);
            }
        });
        FormInput6.add(BtnAuditor5);
        BtnAuditor5.setBounds(750, 210, 28, 23);

        jLabel299.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel299.setText("Tanggal Pemasangan Infus Baru");
        jLabel299.setName("jLabel299"); // NOI18N
        FormInput6.add(jLabel299);
        jLabel299.setBounds(440, 140, 200, 20);

        TglPsg2.setForeground(new java.awt.Color(50, 70, 50));
        TglPsg2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-10-2024" }));
        TglPsg2.setDisplayFormat("dd-MM-yyyy");
        TglPsg2.setName("TglPsg2"); // NOI18N
        TglPsg2.setOpaque(false);
        TglPsg2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglPsg2ActionPerformed(evt);
            }
        });
        TglPsg2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPsg2KeyPressed(evt);
            }
        });
        FormInput6.add(TglPsg2);
        TglPsg2.setBounds(440, 160, 110, 23);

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

        TabRawat.addTab("Phlebitis", Phlebitis);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);
        TabRawat.getAccessibleContext().setAccessibleName("ISK");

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
            }else if(Tanggal.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal,"Tanggal Pelaporan");
            }else if(Tanggal1.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal1,"Tanggal Pelaporan");
            }else if(Tanggal2.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal2,"Tanggal Pelaporan");
            }else if(Tanggal3.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal3,"Tanggal Pelaporan");
            }else if(Tanggal4.getSelectedItem().equals("")){
                Valid.textKosong(Tanggal4,"Tanggal Pelaporan");
            }else{
                if (cmbDCbaru.getSelectedIndex()== 0){
                    DCbaru=Valid.SetTgl(TglDCbaru.getSelectedItem()+"");
                    kdDCbaru=KdAuditor7.getText();
                }else{
                    DCbaru="0000-00-00";
                    kdDCbaru="-";
                }
                
                
                if (cmbOpUlang.getSelectedIndex()== 0){
                    OpUlg=Valid.SetTgl(TglOpUIg.getSelectedItem()+"");
                }else{
                    OpUlg="0000-00-00";
                }
                
                if (cmbPsgBaru.getSelectedIndex() == 0) {
                    IADPulg=Valid.SetTgl(TglPsgBaru.getSelectedItem()+"");
                }else{
                    IADPulg="0000-00-00";
                }
                
                
                if (cmbInfeksi.getSelectedIndex()==1) {
                    infusbaru="0000-00-00";
                    prwtinfusbaru="-";
                    loktinfusbaru="-";
                }else{
                    infusbaru=Valid.SetTgl(TglPsg2.getSelectedItem()+"");
                    prwtinfusbaru=KdAuditor5.getText();
                    loktinfusbaru=cmbTehnik1.getSelectedItem().toString();
                }
                
            switch(selectedIndex){
                case(0):
                    if(Sequel.menyimpantf("lapor_bundle_diare","?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",12,new String[]{
                        TNoRw1.getText(),KdPetugas.getText(),Kamar1.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                        Valid.SetTgl(TglDiare.getSelectedItem()+""),cmbKemandirian.getSelectedItem().toString(),cmbKondisi.getSelectedItem().toString(),
                        cmbHari.getSelectedItem().toString(),cmbAsal.getSelectedItem().toString(),Penanganan.getText(),KdPJR.getText(),NmPJR.getText()
                    })==true){
                    tampil();
                    emptTeks();
                    }
                break;
                case 1 :
                    if(Sequel.menyimpantf("lapor_bundle_isk","?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",14,new String[]{
                        TNoRw6.getText(),KdPetugas.getText(),Kamar1.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                        Indikasi.getText(),Valid.SetTgl(TglDC.getSelectedItem()+""),KdAuditor6.getText(),cmbTandaInfek.getSelectedItem().toString(),Penanganan1.getText(),
                        cmbDCbaru.getSelectedItem().toString(),DCbaru,kdDCbaru,KdPJR6.getText(),NmPJR6.getText()
                    })==true){
                    tampil5();
                    emptTeks();
                    }
                break;
                case(2):
                    if(Sequel.menyimpantf("lapor_bundle_ido","?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",14,new String[]{
                        TNoRw2.getText(),KdPetugas1.getText(),Kamar.getText(),Valid.SetTgl(Tanggal1.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                        Ope.getText(),TglOp.getText(),DokOpe.getText(),cmbTanda.getSelectedItem().toString(),Valid.SetTgl(TglIDO.getSelectedItem()+""),
                        PenangananIDO.getText(),cmbOpUlang.getSelectedItem().toString(),OpUlg,KdPJR1.getText(),NmPJR1.getText()
                    })==true){
                    tampil1();
                    emptTeks();
                    }
                break;
                case(3):
                    if(Sequel.menyimpantf("lapor_bundle_vap","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",15,new String[]{
                        TNoRw3.getText(),KdPetugas2.getText(),Kamar2.getText(),Valid.SetTgl(Tanggal2.getSelectedItem()+"")+" "+Jam2.getSelectedItem()+":"+Menit2.getSelectedItem()+":"+Detik2.getSelectedItem(),
                        Valid.SetTgl(TglETT.getSelectedItem()+""),DPJP.getText(),cmbSuhu.getSelectedItem().toString(),cmbLeukosit.getSelectedItem().toString(),
                        cmbSekresi.getSelectedItem().toString(),cmbOksigenasi.getSelectedItem().toString(),cmbThoraks.getSelectedItem().toString(),
                        Valid.SetTgl(TglVAP.getSelectedItem()+""),PenangananVAp.getText(),
                        KdPJR2.getText(),NmPJR2.getText()
                    })==true){
                    tampil2();
                    emptTeks();
                    }
                break;
                case(4):
                    if(Sequel.menyimpantf("lapor_bundle_iadp","?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",14,new String[]{
                        TNoRw4.getText(),KdPetugas3.getText(),Kamar3.getText(),Valid.SetTgl(Tanggal3.getSelectedItem()+"")+" "+Jam3.getSelectedItem()+":"+Menit3.getSelectedItem()+":"+Detik3.getSelectedItem(),
                        Valid.SetTgl(TglPsg.getSelectedItem()+""),KdPJR5.getText(),NmPJR5.getText(),cmbTanda1.getSelectedItem().toString(),Valid.SetTgl(TglIADP.getSelectedItem()+""),
                        PenangananIADP.getText(),cmbPsgBaru.getSelectedItem().toString(),IADPulg,KdPJR3.getText(),NmPJR3.getText()
                    })==true){
                    tampil3();
                    emptTeks();
                    }
                break;
                case(5):
                    if(Sequel.menyimpantf("lapor_bundle_pleb","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",15,new String[]{
                        TNoRw5.getText(),KdPetugas4.getText(),Kamar4.getText(),Valid.SetTgl(Tanggal4.getSelectedItem()+"")+" "+Jam4.getSelectedItem()+":"+Menit4.getSelectedItem()+":"+Detik4.getSelectedItem(),
                        Valid.SetTgl(TglPsg1.getSelectedItem()+""),KdAuditor4.getText(),cmbTehnik.getSelectedItem().toString(),LainPemilihan.getText(),cmbTanda2.getSelectedItem().toString(),
                        cmbInfeksi.getSelectedItem().toString(),infusbaru,prwtinfusbaru,loktinfusbaru,KdPJR4.getText(),NmPJR4.getText()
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
//        }else if(KdPetugas.getText().trim().equals("")||NmPetugas.getText().trim().equals("")){
//            Valid.textKosong(KdPetugas,"Petugas");
//        }else if(KdPetugas1.getText().trim().equals("")||NmPetugas1.getText().trim().equals("")){
//            Valid.textKosong(KdPetugas1,"Petugas");
//        }else if(KdPetugas2.getText().trim().equals("")||NmPetugas2.getText().trim().equals("")){
//            Valid.textKosong(KdPetugas2,"Petugas");
//        }else if(KdPetugas3.getText().trim().equals("")||NmPetugas3.getText().trim().equals("")){
//            Valid.textKosong(KdPetugas3,"Petugas");
//        }else if(KdPetugas4.getText().trim().equals("")||NmPetugas4.getText().trim().equals("")){
//            Valid.textKosong(KdPetugas4,"Petugas");
//        }else if(KdPetugas5.getText().trim().equals("")||NmPetugas5.getText().trim().equals("")){
//            Valid.textKosong(KdPetugas5,"Petugas");
        }else{
            if(tbISK.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbISK.getValueAt(tbISK.getSelectedRow(),4).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }
            if(tbISK1.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas5.getText().equals(tbISK1.getValueAt(tbISK1.getSelectedRow(),4).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else if(tbIDO.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas1.getText().equals(tbIDO.getValueAt(tbIDO.getSelectedRow(),4).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else if(tbVAP.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas2.getText().equals(tbVAP.getValueAt(tbVAP.getSelectedRow(),4).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else if(tbIADP.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas3.getText().equals(tbIADP.getValueAt(tbIADP.getSelectedRow(),4).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else if(tbPhleb.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas4.getText().equals(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),4).toString())){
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

    private void PenangananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PenangananActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PenangananActionPerformed

    private void DiagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DiagnosaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DiagnosaActionPerformed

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

    private void ChkInputISKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputISKActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputISKActionPerformed

    private void tbISKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbISKMouseClicked
        if(tabModeDiare.getRowCount()!=0){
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
        tampil5();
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

    private void cmbHariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbHariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbHariActionPerformed

    private void TglDiareActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglDiareActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglDiareActionPerformed

    private void TglDiareKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglDiareKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglDiareKeyPressed

    private void Kamar1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Kamar1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Kamar1KeyPressed

    private void Diagnosa1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Diagnosa1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Diagnosa1ActionPerformed

    private void BtnPilihOpeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPilihOpeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPilihOpeKeyPressed

    private void BtnPilihOpeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPilihOpeActionPerformed
//        pjr.isCek();
//        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
//        pjr.setLocationRelativeTo(internalFrame1);
//        pjr.setAlwaysOnTop(false);
//        pjr.setVisible(true);

            WindowPilihOp.setSize(602, 181);
            WindowPilihOp.setLocationRelativeTo(internalFrame1);
            WindowPilihOp.setVisible(true);
//            TglRiwayat.setDate(new Date());
            tampilOp();
    }//GEN-LAST:event_BtnPilihOpeActionPerformed

    private void KdPJR1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR1KeyPressed

    private void DokOpeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DokOpeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DokOpeActionPerformed

    private void OpeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OpeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_OpeActionPerformed

    private void KamarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KamarKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KamarKeyPressed

    private void Detik1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik1KeyPressed

    private void Menit1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit1KeyPressed

    private void Jam1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam1KeyPressed

    private void Jam1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam1ActionPerformed

    private void Tanggal1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal1KeyPressed

    private void Tanggal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal1ActionPerformed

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

    private void cmbTandaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTandaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTandaActionPerformed

    private void TglIDOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglIDOActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglIDOActionPerformed

    private void TglIDOKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglIDOKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglIDOKeyPressed

    private void PenangananIDOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PenangananIDOActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PenangananIDOActionPerformed

    private void TglOpUIgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglOpUIgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglOpUIgActionPerformed

    private void TglOpUIgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglOpUIgKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglOpUIgKeyPressed

    private void TglOpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglOpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglOpActionPerformed

    private void BtnSimpanBatalPindahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanBatalPindahActionPerformed
        int dialogResult = JOptionPane.showConfirmDialog(rootPane, "Yakin Ingin Membatalkan Pindah Kamar ???","Konfirmasi",JOptionPane.YES_NO_OPTION);
        if (dialogResult == JOptionPane.YES_OPTION) {
            if(tbOp.getSelectedRow()>-1){
                if(Sequel.menyimpantf("pindah_kamar_batal","?,?,?,?,?,?,?,?","No.Rawat, Tanggal & Jam",8,new String[]{
//                    tbKamIn.getValueAt(tbKamIn.getSelectedRow(), 0).toString(),
//                    tbKamIn.getValueAt(tbKamIn.getSelectedRow(), 19).toString(),
//                    tbKamIn.getValueAt(tbKamIn.getSelectedRow(), 9).toString(),
//                    tbKamIn.getValueAt(tbKamIn.getSelectedRow(), 10).toString(),
//                    tbKamIn.getValueAt(tbKamIn.getSelectedRow(), 11).toString(),
//                    tbKamIn.getValueAt(tbKamIn.getSelectedRow(), 12).toString(),
//                    Valid.SetTgl(TglRiwayat.getSelectedItem()+"")+" "+TglRiwayat.getSelectedItem().toString().substring(11,19),
                    "Batal Pindah"})==true){
            if(Sequel.queryu2tf("delete from kamar_inap where no_rawat=? and stts_pulang=?",2,new String[]{
//                TNoRwCari.getText(),"-"
            })==true){
//                Sequel.mengedit("kamar","kd_kamar='"+tbKamIn.getValueAt(tbKamIn.getSelectedRow(),19).toString()+"'","status='KOSONG'");
                if(Sequel.mengedittf("kamar_inap","no_rawat=? and kd_kamar=? and tgl_keluar=?","no_rawat=?,tgl_keluar=?,jam_keluar=?,stts_pulang=?",7,new String[]{
//                    TNoRwCari.getText(),NULL,NULL,"-",
                    tbOp.getValueAt(tbOp.getSelectedRow(),0).toString(),
                    tbOp.getValueAt(tbOp.getSelectedRow(),3).toString(),
                    tbOp.getValueAt(tbOp.getSelectedRow(),6).toString(),
                })==true){
                    Sequel.mengedit("kamar","kd_kamar='"+tbOp.getValueAt(tbOp.getSelectedRow(),3).toString()+"'","status='ISI'");
                    JOptionPane.showMessageDialog(rootPane, "Data Berhasil di Ubah...");
                    tampil();
                    WindowPilihOp.dispose();
                }
            }
        } else {
            JOptionPane.showMessageDialog(rootPane, "Data Gagal di Ubah...");
//            WindowBatalPindah();
            tampil();
        }
        } else {
            JOptionPane.showMessageDialog(rootPane, "Klik dulu data di tabel...");
//            WindowBatalPindah();
            tampil();
        }
        } else {
//            WindowBatalPindah();
            tampil();
//            tampilPindah();
        }
    }//GEN-LAST:event_BtnSimpanBatalPindahActionPerformed

    private void BtnKeluar5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluar5ActionPerformed
        // TODO add your handling code here:
        WindowPilihOp.dispose();
    }//GEN-LAST:event_BtnKeluar5ActionPerformed

    private void tbOpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbOpMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbOpMouseClicked

    private void tbOpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbOpKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbOpKeyPressed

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

    private void KamarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KamarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_KamarActionPerformed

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

    private void tbPhlebMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPhlebMouseClicked
        if(tabModePhleb.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbPhlebMouseClicked

    private void ChkInputPhlebActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputPhlebActionPerformed
        isForm4();
    }//GEN-LAST:event_ChkInputPhlebActionPerformed

    private void BtnPJR4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR4KeyPressed

    private void BtnPJR4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR4ActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJR4ActionPerformed

    private void KdPJR4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR4KeyPressed

    private void BtnAuditor4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditor4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditor4KeyPressed

    private void BtnAuditor4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditor4ActionPerformed
        awal.isCek();
        awal.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        awal.setLocationRelativeTo(internalFrame1);
        awal.setAlwaysOnTop(false);
        awal.setVisible(true);
    }//GEN-LAST:event_BtnAuditor4ActionPerformed

    private void KdAuditor4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditor4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditor4KeyPressed

    private void LainPemilihanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LainPemilihanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LainPemilihanActionPerformed

    private void cmbTehnikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTehnikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTehnikActionPerformed

    private void Detik4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik4KeyPressed

    private void Menit4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit4KeyPressed

    private void Jam4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam4KeyPressed

    private void Jam4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam4ActionPerformed

    private void Tanggal4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal4KeyPressed

    private void Tanggal4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal4ActionPerformed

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

    private void tbIADPMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbIADPMouseClicked
        if(tabModeIADP.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbIADPMouseClicked

    private void ChkInputIADPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputIADPActionPerformed
        isForm3();
    }//GEN-LAST:event_ChkInputIADPActionPerformed

    private void BtnPJR3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR3KeyPressed

    private void BtnPJR3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR3ActionPerformed
        awal.isCek();
        awal.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        awal.setLocationRelativeTo(internalFrame1);
        awal.setAlwaysOnTop(false);
        awal.setVisible(true);
    }//GEN-LAST:event_BtnPJR3ActionPerformed

    private void KdPJR3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR3KeyPressed

    private void Detik3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik3KeyPressed

    private void Menit3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit3KeyPressed

    private void Jam3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam3KeyPressed

    private void Jam3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam3ActionPerformed

    private void Tanggal3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal3KeyPressed

    private void Tanggal3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal3ActionPerformed

    private void BtnPetugas3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugas3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugas3KeyPressed

    private void BtnPetugas3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugas3ActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugas3ActionPerformed

    private void KdPetugas3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugas3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugas3KeyPressed

    private void TPasien4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasien4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TPasien4KeyPressed

    private void TNoRM4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRM4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRM4KeyPressed

    private void TNoRw4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRw4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRw4KeyPressed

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

    private void tbVAPMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbVAPMouseClicked
        if(tabModeVAP.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbVAPMouseClicked

    private void ChkInputVAPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputVAPActionPerformed
        isForm2();
    }//GEN-LAST:event_ChkInputVAPActionPerformed

    private void DPJPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DPJPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DPJPActionPerformed

    private void TglETTKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglETTKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglETTKeyPressed

    private void TglETTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglETTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglETTActionPerformed

    private void TglVAPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglVAPKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglVAPKeyPressed

    private void TglVAPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglVAPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglVAPActionPerformed

    private void BtnPJR2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR2KeyPressed

    private void BtnPJR2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR2ActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJR2ActionPerformed

    private void KdPJR2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR2KeyPressed

    private void cmbLeukositActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLeukositActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbLeukositActionPerformed

    private void cmbSekresiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSekresiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbSekresiActionPerformed

    private void Kamar2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Kamar2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Kamar2KeyPressed

    private void Kamar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Kamar2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Kamar2ActionPerformed

    private void Detik2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik2KeyPressed

    private void Menit2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit2KeyPressed

    private void Jam2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam2KeyPressed

    private void Jam2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam2ActionPerformed

    private void Tanggal2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal2KeyPressed

    private void Tanggal2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal2ActionPerformed

    private void BtnPetugas2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugas2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugas2KeyPressed

    private void BtnPetugas2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugas2ActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugas2ActionPerformed

    private void KdPetugas2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugas2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugas2KeyPressed

    private void TPasien3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasien3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TPasien3KeyPressed

    private void TNoRM3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRM3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRM3KeyPressed

    private void TNoRw3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRw3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRw3KeyPressed

    private void PenangananVApActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PenangananVApActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PenangananVApActionPerformed

    private void Diagnosa2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Diagnosa2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Diagnosa2ActionPerformed

    private void Kamar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Kamar3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Kamar3ActionPerformed

    private void Kamar3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Kamar3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Kamar3KeyPressed

    private void Diagnosa3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Diagnosa3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Diagnosa3ActionPerformed

    private void TglPsgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglPsgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPsgActionPerformed

    private void TglPsgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPsgKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPsgKeyPressed

    private void cmbTanda1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTanda1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTanda1ActionPerformed

    private void TglIADPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglIADPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglIADPActionPerformed

    private void TglIADPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglIADPKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglIADPKeyPressed

    private void PenangananIADPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PenangananIADPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PenangananIADPActionPerformed

    private void TglPsgBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglPsgBaruActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPsgBaruActionPerformed

    private void TglPsgBaruKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPsgBaruKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPsgBaruKeyPressed

    private void Kamar4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Kamar4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Kamar4ActionPerformed

    private void Kamar4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Kamar4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Kamar4KeyPressed

    private void TglPsg1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglPsg1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPsg1ActionPerformed

    private void TglPsg1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPsg1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPsg1KeyPressed

    private void Diagnosa4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Diagnosa4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Diagnosa4ActionPerformed

    private void cmbTanda2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTanda2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTanda2ActionPerformed

    private void cmbTehnik1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTehnik1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTehnik1ActionPerformed

    private void KdAuditor5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditor5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditor5KeyPressed

    private void BtnAuditor5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditor5ActionPerformed
        akhir.isCek();
        akhir.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        akhir.setLocationRelativeTo(internalFrame1);
        akhir.setAlwaysOnTop(false);
        akhir.setVisible(true);
    }//GEN-LAST:event_BtnAuditor5ActionPerformed

    private void BtnAuditor5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditor5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditor5KeyPressed

    private void TglPsg2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglPsg2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPsg2ActionPerformed

    private void TglPsg2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPsg2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPsg2KeyPressed

    private void KdPJR5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR5KeyPressed

    private void BtnPJR5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR5ActionPerformed
        dokter.emptTeks();
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnPJR5ActionPerformed

    private void BtnPJR5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR5KeyPressed

    private void BtnPJR6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR6ActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJR6ActionPerformed

    private void BtnPJR6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR6KeyPressed

    private void Diagnosa5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Diagnosa5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Diagnosa5ActionPerformed

    private void Penanganan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Penanganan1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Penanganan1ActionPerformed

    private void TNoRw6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRw6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRw6KeyPressed

    private void TNoRM6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRM6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TNoRM6KeyPressed

    private void TPasien6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasien6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TPasien6KeyPressed

    private void KdPetugas5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KdPetugas5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugas5ActionPerformed

    private void KdPetugas5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugas5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPetugas5KeyPressed

    private void BtnPetugas5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugas5ActionPerformed
        petugas.isCek();
        petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugas5ActionPerformed

    private void BtnPetugas5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugas5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugas5KeyPressed

    private void Detik5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Detik5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Detik5KeyPressed

    private void Menit5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menit5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Menit5KeyPressed

    private void Jam5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jam5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam5ActionPerformed

    private void Jam5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Jam5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jam5KeyPressed

    private void Tanggal5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tanggal5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal5ActionPerformed

    private void Tanggal5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal5KeyPressed

    private void Kamar5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Kamar5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Kamar5KeyPressed

    private void cmbDCbaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDCbaruActionPerformed
        if (cmbDCbaru.getSelectedItem()=="Tidak") {
            // Jika pilihan 1 dipilih, maka disable JDateTimePicker
            TglDCbaru.setEnabled(false);
            BtnAuditor7.setEnabled(false);
        } else {
            // Jika pilihan lain dipilih, maka enable JDateTimePicker
            TglDCbaru.setEnabled(true);
            BtnAuditor7.setEnabled(true);
        }
    }//GEN-LAST:event_cmbDCbaruActionPerformed

    private void KdPJR6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPJR6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdPJR6KeyPressed

    private void BtnPJR7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPJR7ActionPerformed
        pjr.isCek();
        pjr.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        pjr.setLocationRelativeTo(internalFrame1);
        pjr.setAlwaysOnTop(false);
        pjr.setVisible(true);
    }//GEN-LAST:event_BtnPJR7ActionPerformed

    private void BtnPJR7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPJR7KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPJR7KeyPressed

    private void ChkInputISK1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputISK1ActionPerformed
        isForm5();
    }//GEN-LAST:event_ChkInputISK1ActionPerformed

    private void tbISK1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbISK1MouseClicked
       if(tabModeISK.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbISK1MouseClicked

    private void tbISK1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbISK1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbISK1KeyPressed

    private void TglDCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglDCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglDCActionPerformed

    private void TglDCKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglDCKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglDCKeyPressed

    private void KdAuditor6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditor6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditor6KeyPressed

    private void BtnAuditor6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditor6ActionPerformed
        awal.isCek();
        awal.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        awal.setLocationRelativeTo(internalFrame1);
        awal.setAlwaysOnTop(false);
        awal.setVisible(true);
    }//GEN-LAST:event_BtnAuditor6ActionPerformed

    private void BtnAuditor6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditor6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditor6KeyPressed

    private void cmbTandaInfekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTandaInfekActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTandaInfekActionPerformed

    private void IndikasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IndikasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IndikasiActionPerformed

    private void TglDCbaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglDCbaruActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglDCbaruActionPerformed

    private void TglDCbaruKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglDCbaruKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglDCbaruKeyPressed

    private void KdAuditor7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdAuditor7KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdAuditor7KeyPressed

    private void BtnAuditor7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAuditor7ActionPerformed
        akhir.isCek();
        akhir.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        akhir.setLocationRelativeTo(internalFrame1);
        akhir.setAlwaysOnTop(false);
        akhir.setVisible(true);
    }//GEN-LAST:event_BtnAuditor7ActionPerformed

    private void BtnAuditor7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAuditor7KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAuditor7KeyPressed

    private void ChkKejadian1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkKejadian1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ChkKejadian1ActionPerformed

    private void cmbOpUlangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbOpUlangActionPerformed
       if (cmbOpUlang.getSelectedItem()=="Tidak") {
            // Jika pilihan 1 dipilih, maka disable JDateTimePicker
            TglOpUIg.setEnabled(false);
        } else {
            // Jika pilihan lain dipilih, maka enable JDateTimePicker
            TglOpUIg.setEnabled(true);
        }
    }//GEN-LAST:event_cmbOpUlangActionPerformed

    private void cmbPsgBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPsgBaruActionPerformed
        if (cmbPsgBaru.getSelectedItem()=="Tidak") {
            // Jika pilihan 1 dipilih, maka disable JDateTimePicker
            TglPsgBaru.setEnabled(false);
        } else {
            // Jika pilihan lain dipilih, maka enable JDateTimePicker
            TglPsgBaru.setEnabled(true);
        }
    }//GEN-LAST:event_cmbPsgBaruActionPerformed

    private void cmbInfeksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbInfeksiActionPerformed
        if (cmbInfeksi.getSelectedItem()=="Infus Dilepas") {
            // Jika pilihan 1 dipilih, maka disable JDateTimePicker
            TglPsg2.setEnabled(false);
            BtnAuditor5.setEnabled(false);
            cmbTehnik1.setSelectedIndex(4);
            cmbTehnik1.setEnabled(false);
        } else {
            // Jika pilihan lain dipilih, maka enable JDateTimePicker
            TglPsg2.setEnabled(true);
            BtnAuditor5.setEnabled(true);
            cmbTehnik1.setEnabled(true);
        }
    }//GEN-LAST:event_cmbInfeksiActionPerformed

    private void ISKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ISKMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_ISKMouseClicked

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgLaporanBundle dialog = new DlgLaporanBundle(new javax.swing.JFrame(), true);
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
    private widget.Button BtnAuditor4;
    private widget.Button BtnAuditor5;
    private widget.Button BtnAuditor6;
    private widget.Button BtnAuditor7;
    private widget.Button BtnBatal;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar3;
    private widget.Button BtnKeluar5;
    private widget.Button BtnPJR;
    private widget.Button BtnPJR1;
    private widget.Button BtnPJR2;
    private widget.Button BtnPJR3;
    private widget.Button BtnPJR4;
    private widget.Button BtnPJR5;
    private widget.Button BtnPJR6;
    private widget.Button BtnPJR7;
    private widget.Button BtnPetugas;
    private widget.Button BtnPetugas1;
    private widget.Button BtnPetugas2;
    private widget.Button BtnPetugas3;
    private widget.Button BtnPetugas4;
    private widget.Button BtnPetugas5;
    private widget.Button BtnPilihOpe;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanBatalPindah;
    private widget.CekBox ChkInputIADP;
    private widget.CekBox ChkInputIDO;
    private widget.CekBox ChkInputISK;
    private widget.CekBox ChkInputISK1;
    private widget.CekBox ChkInputPhleb;
    private widget.CekBox ChkInputVAP;
    private widget.CekBox ChkKejadian;
    private widget.CekBox ChkKejadian1;
    private widget.CekBox ChkKejadian2;
    private widget.CekBox ChkKejadian3;
    private widget.CekBox ChkKejadian4;
    private widget.CekBox ChkKejadian5;
    private widget.TextBox DPJP;
    private widget.ComboBox Detik;
    private widget.ComboBox Detik1;
    private widget.ComboBox Detik2;
    private widget.ComboBox Detik3;
    private widget.ComboBox Detik4;
    private widget.ComboBox Detik5;
    private widget.TextBox Diagnosa;
    private widget.TextBox Diagnosa1;
    private widget.TextBox Diagnosa2;
    private widget.TextBox Diagnosa3;
    private widget.TextBox Diagnosa4;
    private widget.TextBox Diagnosa5;
    private widget.TextBox DokOpe;
    private widget.PanelBiasa FormInput10;
    private widget.panelisi FormInput11;
    private widget.PanelBiasa FormInput12;
    private widget.panelisi FormInput13;
    private widget.PanelBiasa FormInput14;
    private widget.panelisi FormInput15;
    private widget.PanelBiasa FormInput4;
    private widget.panelisi FormInput5;
    private widget.PanelBiasa FormInput6;
    private widget.panelisi FormInput7;
    private widget.PanelBiasa FormInput8;
    private widget.panelisi FormInput9;
    private widget.InternalFrame IDAP;
    private widget.InternalFrame IDO;
    private widget.InternalFrame ISK;
    private widget.InternalFrame ISK1;
    private widget.TextBox Indikasi;
    private widget.ComboBox Jam;
    private widget.ComboBox Jam1;
    private widget.ComboBox Jam2;
    private widget.ComboBox Jam3;
    private widget.ComboBox Jam4;
    private widget.ComboBox Jam5;
    private widget.TextBox Kamar;
    private widget.TextBox Kamar1;
    private widget.TextBox Kamar2;
    private widget.TextBox Kamar3;
    private widget.TextBox Kamar4;
    private widget.TextBox Kamar5;
    private widget.TextBox KdAuditor4;
    private widget.TextBox KdAuditor5;
    private widget.TextBox KdAuditor6;
    private widget.TextBox KdAuditor7;
    private widget.TextBox KdPJR;
    private widget.TextBox KdPJR1;
    private widget.TextBox KdPJR2;
    private widget.TextBox KdPJR3;
    private widget.TextBox KdPJR4;
    private widget.TextBox KdPJR5;
    private widget.TextBox KdPJR6;
    private widget.TextBox KdPetugas;
    private widget.TextBox KdPetugas1;
    private widget.TextBox KdPetugas2;
    private widget.TextBox KdPetugas3;
    private widget.TextBox KdPetugas4;
    private widget.TextBox KdPetugas5;
    private widget.Label LCount2;
    private widget.TextBox LainPemilihan;
    private widget.ComboBox Menit;
    private widget.ComboBox Menit1;
    private widget.ComboBox Menit2;
    private widget.ComboBox Menit3;
    private widget.ComboBox Menit4;
    private widget.ComboBox Menit5;
    private widget.TextBox NmAuditor4;
    private widget.TextBox NmAuditor5;
    private widget.TextBox NmAuditor6;
    private widget.TextBox NmAuditor7;
    private widget.TextBox NmPJR;
    private widget.TextBox NmPJR1;
    private widget.TextBox NmPJR2;
    private widget.TextBox NmPJR3;
    private widget.TextBox NmPJR4;
    private widget.TextBox NmPJR5;
    private widget.TextBox NmPJR6;
    private widget.TextBox NmPetugas;
    private widget.TextBox NmPetugas1;
    private widget.TextBox NmPetugas2;
    private widget.TextBox NmPetugas3;
    private widget.TextBox NmPetugas4;
    private widget.TextBox NmPetugas5;
    private widget.TextBox Ope;
    private javax.swing.JPanel PanelInput;
    private javax.swing.JPanel PanelInput4;
    private javax.swing.JPanel PanelInput5;
    private javax.swing.JPanel PanelInput6;
    private javax.swing.JPanel PanelInput7;
    private javax.swing.JPanel PanelInput8;
    private javax.swing.JPanel PanelInput9;
    private widget.TextBox Pekerjaan;
    private widget.TextBox Penanganan;
    private widget.TextBox Penanganan1;
    private widget.TextBox PenangananIADP;
    private widget.TextBox PenangananIDO;
    private widget.TextBox PenangananVAp;
    private widget.InternalFrame Phlebitis;
    private widget.ScrollPane Scroll1;
    private widget.ScrollPane ScrollDO;
    private widget.ScrollPane ScrollIADP;
    private widget.ScrollPane ScrollISK;
    private widget.ScrollPane ScrollISK1;
    private widget.ScrollPane ScrollPhleb;
    private widget.ScrollPane ScrollVAP;
    private widget.TextBox TNoRM1;
    private widget.TextBox TNoRM2;
    private widget.TextBox TNoRM3;
    private widget.TextBox TNoRM4;
    private widget.TextBox TNoRM5;
    private widget.TextBox TNoRM6;
    private widget.TextBox TNoRw1;
    private widget.TextBox TNoRw2;
    private widget.TextBox TNoRw3;
    private widget.TextBox TNoRw4;
    private widget.TextBox TNoRw5;
    private widget.TextBox TNoRw6;
    private widget.TextBox TPasien1;
    private widget.TextBox TPasien2;
    private widget.TextBox TPasien3;
    private widget.TextBox TPasien4;
    private widget.TextBox TPasien5;
    private widget.TextBox TPasien6;
    private javax.swing.JTabbedPane TabRawat;
    private widget.Tanggal Tanggal;
    private widget.Tanggal Tanggal1;
    private widget.Tanggal Tanggal2;
    private widget.Tanggal Tanggal3;
    private widget.Tanggal Tanggal4;
    private widget.Tanggal Tanggal5;
    private widget.Tanggal TglDC;
    private widget.Tanggal TglDCbaru;
    private widget.Tanggal TglDiare;
    private widget.Tanggal TglETT;
    private widget.Tanggal TglIADP;
    private widget.Tanggal TglIDO;
    private widget.TextBox TglOp;
    private widget.Tanggal TglOpUIg;
    private widget.Tanggal TglPsg;
    private widget.Tanggal TglPsg1;
    private widget.Tanggal TglPsg2;
    private widget.Tanggal TglPsgBaru;
    private widget.Tanggal TglVAP;
    private widget.InternalFrame VAP;
    private javax.swing.JDialog WindowPilihOp;
    private javax.swing.ButtonGroup buttonGroup1;
    private widget.ComboBox cmbAsal;
    private widget.ComboBox cmbDCbaru;
    private widget.ComboBox cmbHari;
    private widget.ComboBox cmbInfeksi;
    private widget.ComboBox cmbKemandirian;
    private widget.ComboBox cmbKondisi;
    private widget.ComboBox cmbLeukosit;
    private widget.ComboBox cmbOksigenasi;
    private widget.ComboBox cmbOpUlang;
    private widget.ComboBox cmbPsgBaru;
    private widget.ComboBox cmbSekresi;
    private widget.ComboBox cmbSuhu;
    private widget.ComboBox cmbTanda;
    private widget.ComboBox cmbTanda1;
    private widget.ComboBox cmbTanda2;
    private widget.ComboBox cmbTandaInfek;
    private widget.ComboBox cmbTehnik;
    private widget.ComboBox cmbTehnik1;
    private widget.ComboBox cmbThoraks;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame10;
    private widget.InternalFrame internalFrame11;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame6;
    private widget.InternalFrame internalFrame7;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel12;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel20;
    private widget.Label jLabel276;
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
    private widget.Label jLabel301;
    private widget.Label jLabel302;
    private widget.Label jLabel304;
    private widget.Label jLabel305;
    private widget.Label jLabel306;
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
    private widget.Label jLabel323;
    private widget.Label jLabel351;
    private widget.Label jLabel352;
    private widget.Label jLabel353;
    private widget.Label jLabel373;
    private widget.Label jLabel378;
    private widget.Label jLabel383;
    private widget.Label jLabel388;
    private widget.Label jLabel401;
    private widget.Label jLabel415;
    private widget.Label jLabel417;
    private widget.Label jLabel422;
    private widget.Label jLabel423;
    private widget.Label jLabel424;
    private widget.Label jLabel425;
    private widget.Label jLabel426;
    private widget.Label jLabel427;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label19;
    private widget.Label label21;
    private widget.Label label22;
    private widget.Label label23;
    private widget.Label label24;
    private widget.PanelBiasa panelBiasa5;
    private widget.panelisi panelGlass13;
    private widget.ScrollPane scrollInput3;
    private widget.ScrollPane scrollInput4;
    private widget.ScrollPane scrollInput5;
    private widget.ScrollPane scrollInput6;
    private widget.ScrollPane scrollInput7;
    private widget.ScrollPane scrollInput8;
    private widget.Table tbIADP;
    private widget.Table tbIDO;
    private widget.Table tbISK;
    private widget.Table tbISK1;
    private widget.Table tbOp;
    private widget.Table tbPhleb;
    private widget.Table tbVAP;
    // End of variables declaration//GEN-END:variables

     public void tampil(){
        Valid.tabelKosong(tabModeDiare);
        try{
            ps=koneksi.prepareStatement("SELECT lapor_bundle_diare.no_rawat,lapor_bundle_diare.tgl_lapor,lapor_bundle_diare.petugas,lapor_bundle_diare.kamar,lapor_bundle_diare.tgl_diare,lapor_bundle_diare.kemandirian,lapor_bundle_diare.kondisi,lapor_bundle_diare.hari_rawat,lapor_bundle_diare.makanan,"
                    + "lapor_bundle_diare.penanganan,lapor_bundle_diare.kd_ipcln,lapor_bundle_diare.nm_ipcln,petugas.nama,pasien.nm_pasien,pasien.jk,concat(diagnosa_pasien.kd_penyakit,' ',penyakit.nm_penyakit) as diagnos, "
                    + "reg_periksa.umurdaftar "
                    + "from lapor_bundle_diare INNER JOIN reg_periksa ON reg_periksa.no_rawat=lapor_bundle_diare.no_rawat "
                    + "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN kamar_inap ON lapor_bundle_diare.no_rawat = kamar_inap.no_rawat " 
                    + "INNER JOIN diagnosa_pasien ON lapor_bundle_diare.no_rawat = diagnosa_pasien.no_rawat "
                    + "INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit = penyakit.kd_penyakit "
                    + "INNER JOIN petugas ON lapor_bundle_diare.petugas=petugas.nip "
                    + "WHERE lapor_bundle_diare.no_rawat=? and diagnosa_pasien.prioritas='1' LIMIT 1"
            );
        
            try{
                ps.setString(1,TNoRw1.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeDiare.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getString("tgl_lapor"),rs.getString("petugas"),rs.getString("nama"),
                            rs.getString("kamar"),rs.getString("diagnos"),rs.getString("umurdaftar"),rs.getString("tgl_diare"),rs.getString("kondisi"),rs.getString("kemandirian"),
                            rs.getString("hari_rawat"),rs.getString("makanan"),rs.getString("penanganan"),rs.getString("kd_ipcln"),rs.getString("nm_ipcln")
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
            ps=koneksi.prepareStatement("SELECT lapor_bundle_ido.no_rawat,lapor_bundle_ido.tgl_lapor,lapor_bundle_ido.petugas,lapor_bundle_ido.kamar,lapor_bundle_ido.tgl_ido,lapor_bundle_ido.op_dilakukan,lapor_bundle_ido.tgl_op,lapor_bundle_ido.dok_op,lapor_bundle_ido.tanda_infeksi,"
                    + "lapor_bundle_ido.penanganan,lapor_bundle_ido.op_ulang,lapor_bundle_ido.tgl_op_ulang,lapor_bundle_ido.kd_ipcln,lapor_bundle_ido.nm_ipcln,petugas.nama,pasien.nm_pasien,pasien.jk,concat(diagnosa_pasien.kd_penyakit,' ',penyakit.nm_penyakit) as diagnos, "
                    + "reg_periksa.umurdaftar "
                    + "from lapor_bundle_ido INNER JOIN reg_periksa ON reg_periksa.no_rawat=lapor_bundle_ido.no_rawat "
                    + "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN kamar_inap ON lapor_bundle_ido.no_rawat = kamar_inap.no_rawat " 
                    + "INNER JOIN diagnosa_pasien ON lapor_bundle_ido.no_rawat = diagnosa_pasien.no_rawat "
                    + "INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit = penyakit.kd_penyakit "
                    + "INNER JOIN petugas ON lapor_bundle_ido.petugas=petugas.nip "
                    + "WHERE lapor_bundle_ido.no_rawat=? and diagnosa_pasien.prioritas='1' LIMIT 1"
            );
        
            try{
                ps.setString(1,TNoRw2.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeIDO.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getString("tgl_lapor"),rs.getString("petugas"),rs.getString("nama"),
                            rs.getString("kamar"),rs.getString("diagnos"),rs.getString("umurdaftar"),rs.getString("op_dilakukan"),rs.getString("tgl_op"),rs.getString("dok_op"),rs.getString("tanda_infeksi"),
                            rs.getString("tgl_ido"),rs.getString("penanganan"),rs.getString("op_ulang"),rs.getString("tgl_op_ulang"),rs.getString("kd_ipcln"),rs.getString("nm_ipcln")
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
            ps=koneksi.prepareStatement("SELECT lapor_bundle_vap.no_rawat,lapor_bundle_vap.petugas,lapor_bundle_vap.kamar,lapor_bundle_vap.tgl_lapor,lapor_bundle_vap.tgl_pasangett,lapor_bundle_vap.dpjp,lapor_bundle_vap.suhu,lapor_bundle_vap.leukosit,"
                    + "lapor_bundle_vap.sekresi,lapor_bundle_vap.oksigenasi,lapor_bundle_vap.foto,lapor_bundle_vap.tgl_vap,lapor_bundle_vap.penanganan,lapor_bundle_vap.kd_ipcln,lapor_bundle_vap.nm_ipcln,"
                    + "petugas.nama,pasien.nm_pasien,pasien.jk,concat(diagnosa_pasien.kd_penyakit,' ',penyakit.nm_penyakit) as diagnos, "
                    + "reg_periksa.umurdaftar "
                    + "from lapor_bundle_vap INNER JOIN reg_periksa ON lapor_bundle_vap.no_rawat=reg_periksa.no_rawat "
                    + "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN kamar_inap ON lapor_bundle_vap.no_rawat = kamar_inap.no_rawat " 
                    + "INNER JOIN diagnosa_pasien ON lapor_bundle_vap.no_rawat = diagnosa_pasien.no_rawat "
                    + "INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit = penyakit.kd_penyakit "
                    + "INNER JOIN petugas ON lapor_bundle_vap.petugas=petugas.nip "
                    + "WHERE lapor_bundle_vap.no_rawat=? and diagnosa_pasien.prioritas='1' LIMIT 1"
            );
        
            try{
                ps.setString(1,TNoRw3.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeVAP.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getString("tgl_lapor"),rs.getString("petugas"),rs.getString("nama"),
                            rs.getString("kamar"),rs.getString("diagnos"),rs.getString("umurdaftar"),rs.getString("tgl_pasangett"),rs.getString("dpjp"),rs.getString("suhu"),rs.getString("leukosit"),
                            rs.getString("sekresi"),rs.getString("oksigenasi"),rs.getString("foto"),rs.getString("tgl_vap"),rs.getString("penanganan"),rs.getString("kd_ipcln"),rs.getString("nm_ipcln")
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
            ps=koneksi.prepareStatement("SELECT lapor_bundle_iadp.no_rawat,lapor_bundle_iadp.petugas,lapor_bundle_iadp.tgl_pemasangan_baru,lapor_bundle_iadp.kamar,lapor_bundle_iadp.tgl_lapor,lapor_bundle_iadp.tgl_pemasangan,lapor_bundle_iadp.dr_operator,lapor_bundle_iadp.nm_operator,"
                    + "lapor_bundle_iadp.tanda_infeksi,lapor_bundle_iadp.tgl_diketahui_infeksi,lapor_bundle_iadp.penanganan,lapor_bundle_iadp.pemasangan_baru,lapor_bundle_iadp.kd_ipcln,lapor_bundle_iadp.nm_ipcln,"
                    + "petugas.nama,pasien.nm_pasien,pasien.jk,concat(diagnosa_pasien.kd_penyakit,' ',penyakit.nm_penyakit) as diagnos, "
                    + "reg_periksa.umurdaftar "
                    + "from lapor_bundle_iadp INNER JOIN reg_periksa ON lapor_bundle_iadp.no_rawat=reg_periksa.no_rawat "
                    + "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN kamar_inap ON lapor_bundle_iadp.no_rawat = kamar_inap.no_rawat " 
                    + "INNER JOIN diagnosa_pasien ON lapor_bundle_iadp.no_rawat = diagnosa_pasien.no_rawat "
                    + "INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit = penyakit.kd_penyakit "
                    + "INNER JOIN petugas ON lapor_bundle_iadp.petugas=petugas.nip "
                    + "WHERE lapor_bundle_iadp.no_rawat=? and diagnosa_pasien.prioritas='1' LIMIT 1"
            );
        
            try{
                ps.setString(1,TNoRw4.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeIADP.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getString("tgl_lapor"),rs.getString("petugas"),rs.getString("nama"),
                            rs.getString("kamar"),rs.getString("diagnos"),rs.getString("umurdaftar"),rs.getString("tgl_pemasangan"),rs.getString("dr_operator"),rs.getString("tanda_infeksi"),
                            rs.getString("tgl_diketahui_infeksi"),rs.getString("penanganan"),rs.getString("pemasangan_baru"),rs.getString("tgl_pemasangan_baru"),rs.getString("kd_ipcln"),rs.getString("nm_ipcln")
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
            ps=koneksi.prepareStatement("SELECT lapor_bundle_pleb.no_rawat,lapor_bundle_pleb.petugas,lapor_bundle_pleb.kamar,lapor_bundle_pleb.tgl_lapor,lapor_bundle_pleb.tgl_infus_awal,lapor_bundle_pleb.pemasang_infus_awal," 
                    + "lapor_bundle_pleb.lokasi_infus_awal,lapor_bundle_pleb.infus_diberikan,lapor_bundle_pleb.tanda_infeksi_muncul,lapor_bundle_pleb.penanganan_infeksi,lapor_bundle_pleb.tgl_infus_baru," 
                    + "lapor_bundle_pleb.lokasi_infus_baru,lapor_bundle_pleb.pemasang_infus_baru,lapor_bundle_pleb.kd_ipcln,lapor_bundle_pleb.nm_ipcln,petugas.nama,pasien.nm_pasien,pasien.jk,concat(diagnosa_pasien.kd_penyakit,' ',penyakit.nm_penyakit) as diagnos, "
                    + "reg_periksa.umurdaftar "
                    + "from lapor_bundle_pleb INNER JOIN reg_periksa ON lapor_bundle_pleb.no_rawat=reg_periksa.no_rawat "
                    + "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN kamar_inap ON lapor_bundle_pleb.no_rawat = kamar_inap.no_rawat " 
                    + "INNER JOIN diagnosa_pasien ON lapor_bundle_pleb.no_rawat = diagnosa_pasien.no_rawat "
                    + "INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit = penyakit.kd_penyakit "
                    + "INNER JOIN petugas ON lapor_bundle_pleb.petugas=petugas.nip "
                    + "LEFT JOIN petugas AS infus_awal ON lapor_bundle_pleb.pemasang_infus_awal = infus_awal.nip " 
                    + "LEFT JOIN petugas AS infus_baru ON lapor_bundle_pleb.pemasang_infus_baru = infus_baru.nip "
                    + "WHERE lapor_bundle_pleb.no_rawat=? and diagnosa_pasien.prioritas='1' LIMIT 1"
            );
        
            try{
                ps.setString(1,TNoRw5.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModePhleb.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getString("tgl_lapor"),rs.getString("petugas"),rs.getString("nama"),
                            rs.getString("kamar"),rs.getString("diagnos"),rs.getString("umurdaftar"),rs.getString("tgl_infus_awal"),rs.getString("pemasang_infus_awal"),rs.getString("lokasi_infus_awal"),
                            rs.getString("infus_diberikan"),rs.getString("tanda_infeksi_muncul"),rs.getString("penanganan_infeksi"),rs.getString("tgl_infus_baru"),rs.getString("pemasang_infus_baru"),
                            rs.getString("lokasi_infus_baru"),rs.getString("kd_ipcln"),rs.getString("nm_ipcln")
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
    
    public void tampil5(){
        Valid.tabelKosong(tabModeISK);
        try{
            ps=koneksi.prepareStatement("SELECT lapor_bundle_isk.no_rawat,lapor_bundle_isk.petugas,lapor_bundle_isk.kamar,lapor_bundle_isk.tgl_lapor,lapor_bundle_isk.indikasi,lapor_bundle_isk.tgl_dcawal,lapor_bundle_isk.kd_dcawal,lapor_bundle_isk.tanda,"
                    + "lapor_bundle_isk.penanganan,lapor_bundle_isk.dcbaru,lapor_bundle_isk.tgl_dcbaru,lapor_bundle_isk.kd_dcbaru,lapor_bundle_isk.kd_ipcln,lapor_bundle_isk.nm_ipcln,"
                    + "petugas.nama,pasien.nm_pasien,pasien.jk,concat(diagnosa_pasien.kd_penyakit,' ',penyakit.nm_penyakit) as diagnos,"
                    + "reg_periksa.umurdaftar "
                    + "from lapor_bundle_isk INNER JOIN reg_periksa ON reg_periksa.no_rawat=lapor_bundle_isk.no_rawat "
                    + "INNER JOIN pasien ON reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
                    + "INNER JOIN kamar_inap ON lapor_bundle_isk.no_rawat = kamar_inap.no_rawat " 
                    + "INNER JOIN diagnosa_pasien ON lapor_bundle_isk.no_rawat = diagnosa_pasien.no_rawat "
                    + "INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit = penyakit.kd_penyakit "
                    + "INNER JOIN petugas ON lapor_bundle_isk.petugas=petugas.nip "
                    + "WHERE lapor_bundle_isk.no_rawat=? and diagnosa_pasien.prioritas='1' LIMIT 1"
                    );
        
            try{
                ps.setString(1,TNoRw6.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeISK.addRow(new String[]{
                            rs.getString("no_rawat"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getString("tgl_lapor"),rs.getString("petugas"),rs.getString("nama"),
                            rs.getString("kamar"),rs.getString("diagnos"),rs.getString("umurdaftar"),rs.getString("indikasi"),rs.getString("tgl_dcawal"),rs.getString("kd_dcawal"),rs.getString("tanda"),rs.getString("penanganan"),
                            rs.getString("dcbaru"),rs.getString("tgl_dcbaru"),rs.getString("kd_dcbaru"),rs.getString("kd_ipcln"),rs.getString("nm_ipcln")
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
    
    private void tampilOp(){
        Valid.tabelKosong(tabModeOp);
        try{
            ps=koneksi.prepareStatement("SELECT" +
                "  operasi.tgl_operasi," +
                "  operasi.kode_paket," +
                "  paket_operasi.nm_perawatan," +
                "  operasi.operator1," +
                "  dokter.nm_dokter" +
                "FROM operasi" +
                "  INNER JOIN paket_operasi" +
                "    ON operasi.kode_paket = paket_operasi.kode_paket" +
                "  INNER JOIN reg_periksa" +
                "    ON operasi.no_rawat = reg_periksa.no_rawat" +
                "  INNER JOIN dokter" +
                "    ON operasi.operator1 = dokter.kd_dokter" +
                "WHERE reg_periksa.no_rawat = ?"
            );
        
            try{
                ps.setString(1,TNoRw2.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                        tabModeOp.addRow(new String[]{
                            rs.getString("kode_paket"),rs.getString("nm_perawatan"),rs.getString("tgl_operasi"),rs.getString("nm_dokter")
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
        if (tabKepilih==0) {
            if(tbISK.getSelectedRow()!= -1){
                TNoRw1.setText(tbISK.getValueAt(tbISK.getSelectedRow(),0).toString());
                TPasien1.setText(tbISK.getValueAt(tbISK.getSelectedRow(),1).toString());
                KdPetugas.setText(tbISK.getValueAt(tbISK.getSelectedRow(),4).toString());
                NmPetugas.setText(tbISK.getValueAt(tbISK.getSelectedRow(),5).toString());
                Kamar1.setText(tbISK.getValueAt(tbISK.getSelectedRow(),6).toString());
                Diagnosa.setText(Sequel.cariIsi("select CONCAT(diagnosa_pasien.kd_penyakit,'-',penyakit.nm_penyakit) from diagnosa_pasien INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? AND diagnosa_pasien.`status`='Ranap' AND diagnosa_pasien.prioritas='1'",TNoRw1.getText()));
                Valid.SetTgl(TglDiare,tbISK.getValueAt(tbISK.getSelectedRow(),9).toString());
                cmbKondisi.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),10).toString());
                cmbKemandirian.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),11).toString());
                cmbHari.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),12).toString());
                cmbAsal.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),13).toString());
                Penanganan.setText(tbISK.getValueAt(tbISK.getSelectedRow(),14).toString());
                KdPJR.setText(tbISK.getValueAt(tbISK.getSelectedRow(),15).toString());
                NmPJR.setText(tbISK.getValueAt(tbISK.getSelectedRow(),16).toString());

                Jam.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),3).toString().substring(11,13));
                Menit.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),3).toString().substring(14,16));
                Detik.setSelectedItem(tbISK.getValueAt(tbISK.getSelectedRow(),3).toString().substring(17,19));
                Valid.SetTgl(Tanggal,tbISK.getValueAt(tbISK.getSelectedRow(),3).toString());
        
            }
            
        }else if (tabKepilih==1) {
            if (tbISK1.getSelectedRow()!= -1){
                TNoRw2.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),0).toString()); 
                TPasien2.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),1).toString());
                KdPetugas5.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),4).toString());
                NmPetugas5.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),5).toString());
                Kamar5.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),6).toString());
                Diagnosa5.setText(Sequel.cariIsi("select CONCAT(diagnosa_pasien.kd_penyakit,'-',penyakit.nm_penyakit) from diagnosa_pasien INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? AND diagnosa_pasien.`status`='Ranap' AND diagnosa_pasien.prioritas='1'",TNoRw1.getText()));
                Indikasi.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),9).toString());
                Valid.SetTgl(TglDC,tbISK1.getValueAt(tbISK1.getSelectedRow(),10).toString());
                KdAuditor6.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),11).toString());
                NmAuditor6.setText(Sequel.cariIsi("select nama from petugas where petugas.nip=?",tbISK1.getValueAt(tbISK1.getSelectedRow(),11).toString()));

                cmbTandaInfek.setSelectedItem(tbISK1.getValueAt(tbISK1.getSelectedRow(),12).toString());
                Penanganan1.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),13).toString());
                cmbDCbaru.setSelectedItem(tbISK1.getValueAt(tbISK1.getSelectedRow(),14).toString());
//                
//                if (tbISK1.getValueAt(tbISK1.getSelectedRow(),15).toString()==null) {
//                    TglDCbaru.setDate(new Date());
//                }else{
//                    Valid.SetTgl(TglDCbaru,tbISK1.getValueAt(tbISK1.getSelectedRow(),15).toString());
//                }
//                
//                if (tbISK1.getValueAt(tbISK1.getSelectedRow(),16).toString()==null) {
//                    KdAuditor7.setText("");
//                    NmAuditor7.setText("");
//                }else{
//                    KdAuditor7.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),16).toString());
//                    NmAuditor7.setText(Sequel.cariIsi("select nama from petugas where petugas.nip=?",tbISK1.getValueAt(tbISK1.getSelectedRow(),16).toString()));
//                }
                
                KdAuditor7.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),16).toString());
                NmAuditor7.setText(Sequel.cariIsi("select nama from petugas where petugas.nip=?",tbISK1.getValueAt(tbISK1.getSelectedRow(),16).toString()));
                KdPJR6.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),17).toString());
                NmPJR6.setText(tbISK1.getValueAt(tbISK1.getSelectedRow(),18).toString());
                
                Jam5.setSelectedItem(tbISK1.getValueAt(tbISK1.getSelectedRow(),3).toString().substring(11,13));
                Menit5.setSelectedItem(tbISK1.getValueAt(tbISK1.getSelectedRow(),3).toString().substring(14,16));
                Detik5.setSelectedItem(tbISK1.getValueAt(tbISK1.getSelectedRow(),3).toString().substring(17,19));
                Valid.SetTgl(Tanggal5,tbISK1.getValueAt(tbISK1.getSelectedRow(),3).toString());
                
                Valid.SetTgl(TglDCbaru,tbISK1.getValueAt(tbISK1.getSelectedRow(),15).toString());
            }
            
        }else if (tabKepilih==2) {
            if (tbIDO.getSelectedRow()!= -1){
                TNoRw2.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),0).toString()); 
                TPasien2.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),1).toString());
                KdPetugas1.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),4).toString());
                NmPetugas1.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),5).toString());
                Kamar.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),6).toString());
                Diagnosa1.setText(Sequel.cariIsi("select CONCAT(diagnosa_pasien.kd_penyakit,'-',penyakit.nm_penyakit) from diagnosa_pasien INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? AND diagnosa_pasien.`status`='Ranap' AND diagnosa_pasien.prioritas='1'",TNoRw1.getText()));
                Ope.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),9).toString());
                TglOp.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),10).toString());
                DokOpe.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),11).toString());
                cmbTanda.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),12).toString());
                
                Valid.SetTgl(TglIDO,tbIDO.getValueAt(tbIDO.getSelectedRow(),13).toString());
                PenangananIDO.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),14).toString());
                
                cmbOpUlang.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),15).toString());
                Valid.SetTgl(TglOpUIg,tbIDO.getValueAt(tbIDO.getSelectedRow(),16).toString());
                KdPJR1.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),17).toString());
                NmPJR1.setText(tbIDO.getValueAt(tbIDO.getSelectedRow(),18).toString());

                Jam2.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),3).toString().substring(11,13));
                Menit2.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),3).toString().substring(14,16));
                Detik2.setSelectedItem(tbIDO.getValueAt(tbIDO.getSelectedRow(),3).toString().substring(17,19));
                Valid.SetTgl(Tanggal2,tbIDO.getValueAt(tbIDO.getSelectedRow(),3).toString());
            }
            
        }else if (tabKepilih==3){
            if (tbVAP.getSelectedRow()!= -1){
                TNoRw3.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),0).toString()); 
                TPasien3.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),1).toString());
                KdPetugas2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),4).toString());
                NmPetugas2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),5).toString());
                Kamar2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),6).toString());
                Diagnosa2.setText(Sequel.cariIsi("select CONCAT(diagnosa_pasien.kd_penyakit,'-',penyakit.nm_penyakit) from diagnosa_pasien INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? AND diagnosa_pasien.`status`='Ranap' AND diagnosa_pasien.prioritas='1'",TNoRw1.getText()));
                
                Valid.SetTgl(TglETT,tbVAP.getValueAt(tbVAP.getSelectedRow(),9).toString());
                DPJP.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),10).toString());
                cmbSuhu.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),11).toString());
                cmbLeukosit.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),12).toString());
                cmbSekresi.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),13).toString());
                cmbOksigenasi.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),14).toString());
                cmbThoraks.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),15).toString());
                Valid.SetTgl(TglVAP,tbVAP.getValueAt(tbVAP.getSelectedRow(),16).toString());
                PenangananVAp.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),17).toString());
    
                KdPJR2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),18).toString());
                NmPJR2.setText(tbVAP.getValueAt(tbVAP.getSelectedRow(),19).toString());
                
                Jam3.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),3).toString().substring(11,13));
                Menit3.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),3).toString().substring(14,16));
                Detik3.setSelectedItem(tbVAP.getValueAt(tbVAP.getSelectedRow(),3).toString().substring(17,19));
                Valid.SetTgl(Tanggal3,tbVAP.getValueAt(tbVAP.getSelectedRow(),3).toString());
            }
            
        }else if(tabKepilih==4){
            if (tbIADP.getSelectedRow()!= -1){
                TNoRw4.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),0).toString()); 
                TPasien4.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),1).toString());
                KdPetugas3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),4).toString());
                NmPetugas3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),5).toString());
                Kamar3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),6).toString());
                Diagnosa3.setText(Sequel.cariIsi("select CONCAT(diagnosa_pasien.kd_penyakit,'-',penyakit.nm_penyakit) from diagnosa_pasien INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? AND diagnosa_pasien.`status`='Ranap' AND diagnosa_pasien.prioritas='1'",TNoRw1.getText()));
                
                Valid.SetTgl(TglPsg,tbIADP.getValueAt(tbIADP.getSelectedRow(),9).toString());
                KdPJR5.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),10).toString());
                NmPJR5.setText(Sequel.cariIsi("select nama from petugas where petugas.nip=?",tbIADP.getValueAt(tbIADP.getSelectedRow(),10).toString()));
                NmPJR5.setText(Sequel.cariIsi("select nm_dokter from dokter where dokter.kd_dokter=?",tbIADP.getValueAt(tbIADP.getSelectedRow(),10).toString()));
                cmbTanda1.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),11).toString());
                Valid.SetTgl(TglIADP,tbIADP.getValueAt(tbIADP.getSelectedRow(),12).toString());
                PenangananIADP.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),13).toString());
                
                cmbPsgBaru.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),14).toString());
                Valid.SetTgl(TglPsgBaru,tbIADP.getValueAt(tbIADP.getSelectedRow(),15).toString());
  
                KdPJR3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),16).toString());
                NmPJR3.setText(tbIADP.getValueAt(tbIADP.getSelectedRow(),17).toString());
                
                Jam3.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),3).toString().substring(11,13));
                Menit3.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),3).toString().substring(14,16));
                Detik3.setSelectedItem(tbIADP.getValueAt(tbIADP.getSelectedRow(),3).toString().substring(17,19));
                Valid.SetTgl(Tanggal3,tbIADP.getValueAt(tbIADP.getSelectedRow(),3).toString());
            }
            
        }else if(tabKepilih==5){
            if (tbPhleb.getSelectedRow()!= -1){
                TNoRw5.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),0).toString()); 
                TPasien5.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),1).toString());
                KdPetugas4.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),4).toString());
                NmPetugas4.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),5).toString());
                Kamar4.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),6).toString());
                Diagnosa4.setText(Sequel.cariIsi("select CONCAT(diagnosa_pasien.kd_penyakit,'-',penyakit.nm_penyakit) from diagnosa_pasien INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? AND diagnosa_pasien.`status`='Ranap' AND diagnosa_pasien.prioritas='1'",TNoRw1.getText()));
                
                Valid.SetTgl(TglPsg1,tbPhleb.getValueAt(tbPhleb.getSelectedRow(),9).toString());
                KdAuditor4.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),10).toString());
                NmAuditor4.setText(Sequel.cariIsi("select nama from petugas where petugas.nip=?",tbPhleb.getValueAt(tbPhleb.getSelectedRow(),10).toString()));
                cmbTehnik.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),11).toString());
                LainPemilihan.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),12).toString());
                cmbTanda2.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),13).toString());
                
                cmbInfeksi.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),14).toString());
                Valid.SetTgl(TglPsg2,tbPhleb.getValueAt(tbPhleb.getSelectedRow(),15).toString());
                
                KdAuditor5.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),16).toString());
                NmAuditor5.setText(Sequel.cariIsi("select nama from petugas where petugas.nip=?",tbPhleb.getValueAt(tbPhleb.getSelectedRow(),16).toString()));
                cmbTehnik1.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),17).toString());
                KdPJR4.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),18).toString());
                NmPJR4.setText(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),19).toString());
                
                Jam4.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),3).toString().substring(11,13));
                Menit4.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),3).toString().substring(14,16));
                Detik4.setSelectedItem(tbPhleb.getValueAt(tbPhleb.getSelectedRow(),3).toString().substring(17,19));
                Valid.SetTgl(Tanggal4,tbPhleb.getValueAt(tbPhleb.getSelectedRow(),3).toString());
            }
        }
    }
    
   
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
    
    private void isForm5(){
        if(ChkInputISK1.isSelected()==true){
            if(internalFrame1.getHeight()>498){
                ChkInputISK1.setVisible(false);
                PanelInput9.setPreferredSize(new Dimension(WIDTH,400));
                FormInput14.setVisible(true);      
                ChkInputISK1.setVisible(true);
            }else{
                ChkInputISK1.setVisible(false);
                PanelInput9.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-200));
                FormInput14.setVisible(true);      
                ChkInputISK1.setVisible(true);
            }
        }else if(ChkInputISK1.isSelected()==false){           
            ChkInputISK1.setVisible(false);            
            PanelInput9.setPreferredSize(new Dimension(WIDTH,20));
            FormInput14.setVisible(false);      
            ChkInputISK1.setVisible(true);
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
         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw1.getText()+"' ",TNoRM6);
    }
    
    private void isPsien() {
        try {
            ps=koneksi.prepareStatement("select pasien.nm_pasien,pasien.tgl_lahir as lahir from pasien where pasien.no_rkm_medis=?");
            try {
                ps.setString(1,TNoRM1.getText());
                ps.setString(1,TNoRM2.getText());
                ps.setString(1,TNoRM3.getText());
                ps.setString(1,TNoRM4.getText());
                ps.setString(1,TNoRM5.getText());
                ps.setString(1,TNoRM6.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TPasien1.setText(rs.getString("nm_pasien"));
                    TPasien2.setText(rs.getString("nm_pasien"));
                    TPasien3.setText(rs.getString("nm_pasien"));
                    TPasien4.setText(rs.getString("nm_pasien"));
                    TPasien5.setText(rs.getString("nm_pasien"));
                    TPasien6.setText(rs.getString("nm_pasien"));
//                    JK.setText(rs.getString("jk"));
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
                Jam5.setSelectedItem(jam);
                Menit5.setSelectedItem(menit);
                Detik5.setSelectedItem(detik);
            }
        };
        // Timer
        new Timer(1000, taskPerformer).start();
    }
    
    public void setNoRm(String norwt, Date tgl1, Date tgl2) {
        TNoRw1.setText(norwt);
        TNoRw2.setText(norwt);
        TNoRw3.setText(norwt);
        TNoRw4.setText(norwt);
        TNoRw5.setText(norwt);
        TNoRw6.setText(norwt);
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
        ChkInputISK1.setSelected(true);
        isForm5();
        
        norawatibu=Sequel.cariIsi("select ranap_gabung.no_rawat from ranap_gabung where ranap_gabung.no_rawat2=?",TNoRw1.getText());
        if(!norawatibu.equals("")){
            Kamar.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",norawatibu));
            Kamar1.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",norawatibu));
            Kamar2.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",norawatibu));
            Kamar3.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",norawatibu));
            Kamar4.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",norawatibu));
            Kamar5.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",norawatibu));
        }else{
            Kamar.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",TNoRw1.getText()));
            Kamar1.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",TNoRw2.getText()));
            Kamar2.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",TNoRw3.getText()));
            Kamar3.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",TNoRw4.getText()));
            Kamar4.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",TNoRw4.getText()));
            Kamar5.setText(Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1",TNoRw4.getText()));
        }

        String diagnosa=Sequel.cariIsi("select CONCAT(diagnosa_pasien.kd_penyakit,'-',penyakit.nm_penyakit) from diagnosa_pasien INNER JOIN penyakit ON diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit where diagnosa_pasien.no_rawat=? AND diagnosa_pasien.`status`='Ranap' AND diagnosa_pasien.prioritas='1'",TNoRw1.getText());
        Diagnosa.setText(diagnosa);
        Diagnosa1.setText(diagnosa);
        Diagnosa2.setText(diagnosa);
        Diagnosa3.setText(diagnosa);
        Diagnosa4.setText(diagnosa);
        Diagnosa5.setText(diagnosa);
        
        String dpjp=Sequel.cariIsi("select group_CONCAT(dokter.nm_dokter) from dokter INNER JOIN dpjp_ranap ON dokter.kd_dokter=dpjp_ranap.kd_dokter where dpjp_ranap.no_rawat=?",TNoRw1.getText());
        DPJP.setText(dpjp);
    }
    
    public void tampils(){
        tampil();
        tampil1();
        tampil2();
        tampil3();
        tampil4();
        tampil5();
    }
    
    
    private void ganti() {
        
        if (cmbDCbaru.getSelectedIndex()== 0){
            DCbaru=Valid.SetTgl(TglDCbaru.getSelectedItem()+"");
            kdDCbaru=KdAuditor7.getText();
        }else{
            DCbaru="0000-00-00";
            kdDCbaru="-";
        }
                
                
        if (cmbOpUlang.getSelectedIndex()== 0){
            OpUlg=Valid.SetTgl(TglOpUIg.getSelectedItem()+"");
        }else{
            OpUlg="0000-00-00";
        }
                
        if (cmbPsgBaru.getSelectedIndex() == 0) {
            IADPulg=Valid.SetTgl(TglPsgBaru.getSelectedItem()+"");
        }else{
            IADPulg="0000-00-00";
        }      
                
        if (cmbInfeksi.getSelectedIndex()==1) {
            infusbaru="0000-00-00";
            prwtinfusbaru="-";
            loktinfusbaru="-";
        }else{
            infusbaru=Valid.SetTgl(TglPsg2.getSelectedItem()+"");
            prwtinfusbaru=KdAuditor5.getText();
            loktinfusbaru=cmbTehnik1.getSelectedItem().toString();
        }
        
        int pilihTab = TabRawat.getSelectedIndex();
        if (pilihTab==0){
            if(Sequel.mengedittf("lapor_bundle_diare","no_rawat=?",
            "no_rawat=?,petugas=?,kamar=?,tgl_lapor=?,tgl_diare=?,kemandirian=?,kondisi=?,hari_rawat=?,"+
            "makanan=?,penanganan=?,kd_ipcln=?,nm_ipcln=?",13,new String[]{
                TNoRw1.getText(),KdPetugas.getText(),Kamar1.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                Valid.SetTgl(TglDiare.getSelectedItem()+""),cmbKemandirian.getSelectedItem().toString(),cmbKondisi.getSelectedItem().toString(),
                cmbHari.getSelectedItem().toString(),cmbAsal.getSelectedItem().toString(),Penanganan.getText(),KdPJR.getText(),NmPJR.getText(),
                tbISK.getValueAt(tbISK.getSelectedRow(),0).toString(),
            })==true){
            tampil();
            emptTeks();
            }
            
        }else if (pilihTab==1){
            if(Sequel.mengedittf("lapor_bundle_isk","no_rawat=?",
            "no_rawat=?,petugas=?,kamar=?,tgl_lapor=?,indikasi=?,tgl_dcawal=?,kd_dcawal=?,tanda=?,"+
            "penanganan=?,dcbaru=?,tgl_dcbaru=?,kd_dcbaru=?,kd_ipcln=?,nm_ipcln=?",15,new String[]{
                TNoRw6.getText(),KdPetugas.getText(),Kamar1.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                Indikasi.getText(),Valid.SetTgl(TglDC.getSelectedItem()+""),KdAuditor6.getText(),cmbTandaInfek.getSelectedItem().toString(),Penanganan1.getText(),
                cmbDCbaru.getSelectedItem().toString(),DCbaru,kdDCbaru,KdPJR6.getText(),NmPJR6.getText(),
                tbISK1.getValueAt(tbISK1.getSelectedRow(),0).toString(),
            })==true){
            tampil5();
            emptTeks();
            }
        }else if (pilihTab==2){
            if(Sequel.mengedittf("lapor_bundle_ido","no_rawat=?",
            "no_rawat=?,petugas=?,kamar=?,tgl_lapor=?,op_dilakukan=?,tgl_op=?,dok_op=?,tanda_infeksi=?,"+
            "tgl_ido=?,penanganan=?,op_ulang=?,tgl_op_ulang=?,kd_ipcln=?,nm_ipcln=?",15,new String[]{
                TNoRw2.getText(),KdPetugas1.getText(),Kamar.getText(),Valid.SetTgl(Tanggal1.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                Ope.getText(),TglOp.getText(),DokOpe.getText(),cmbTanda.getSelectedItem().toString(),Valid.SetTgl(TglIDO.getSelectedItem()+""),
                PenangananIDO.getText(),cmbOpUlang.getSelectedItem().toString(),OpUlg,KdPJR1.getText(),NmPJR1.getText(),
                tbIDO.getValueAt(tbIDO.getSelectedRow(),0).toString(),
            })==true){
            tampil1();
            emptTeks();
            }
            
        }else if (pilihTab==3){
            if(Sequel.mengedittf("lapor_bundle_vap","no_rawat=?",
            "no_rawat=?,petugas=?,kamar=?,tgl_lapor=?,tgl_pasangett=?,dpjp=?,suhu=?,leukosit=?,"+
            "sekresi=?,oksigenasi=?,foto=?,tgl_vap=?,penanganan=?,kd_ipcln=?,nm_ipcln=?",16,new String[]{
                TNoRw3.getText(),KdPetugas2.getText(),Kamar2.getText(),Valid.SetTgl(Tanggal2.getSelectedItem()+"")+" "+Jam2.getSelectedItem()+":"+Menit2.getSelectedItem()+":"+Detik2.getSelectedItem(),
                Valid.SetTgl(TglETT.getSelectedItem()+""),DPJP.getText(),cmbSuhu.getSelectedItem().toString(),cmbLeukosit.getSelectedItem().toString(),
                cmbSekresi.getSelectedItem().toString(),cmbOksigenasi.getSelectedItem().toString(),cmbThoraks.getSelectedItem().toString(),
                Valid.SetTgl(TglVAP.getSelectedItem()+""),PenangananVAp.getText(),KdPJR2.getText(),NmPJR2.getText(),
                tbVAP.getValueAt(tbVAP.getSelectedRow(),0).toString(),
            })==true){
            tampil2();
            emptTeks();
            }
            
        }else if (pilihTab==4){
            if(Sequel.mengedittf("lapor_bundle_iadp","no_rawat=?",
            "no_rawat=?,petugas=?,kamar=?,tgl_lapor=?,tgl_pemasangan=?,dr_operator=?,nm_operator=?,tanda_infeksi=?,"+
            "tgl_diketahui_infeksi=?,penanganan=?,pemasangan_baru=?,tgl_pemasangan_baru=?,kd_ipcln=?,nm_ipcln=?",15,new String[]{
                TNoRw4.getText(),KdPetugas3.getText(),Kamar3.getText(),Valid.SetTgl(Tanggal3.getSelectedItem()+"")+" "+Jam3.getSelectedItem()+":"+Menit3.getSelectedItem()+":"+Detik3.getSelectedItem(),
                Valid.SetTgl(TglPsg.getSelectedItem()+""),KdPJR5.getText(),NmPJR5.getText(),cmbTanda1.getSelectedItem().toString(),Valid.SetTgl(TglIADP.getSelectedItem()+""),
                PenangananIADP.getText(),cmbPsgBaru.getSelectedItem().toString(),IADPulg,KdPJR3.getText(),NmPJR3.getText(),
                tbIDO.getValueAt(tbIDO.getSelectedRow(),0).toString(),
            })==true){
            tampil3();
            emptTeks();
            }
            
        }else if (pilihTab==5){
            if(Sequel.mengedittf("lapor_bundle_pleb","no_rawat=?",
            "no_rawat=?,petugas=?,kamar=?,tgl_lapor=?,tgl_infus_awal=?,pemasang_infus_awal=?,lokasi_infus_awal=?,infus_diberikan=?,"+
            "tanda_infeksi_muncul=?,penanganan_infeksi=?,tgl_infus_baru=?,lokasi_infus_baru=?,pemasang_infus_baru=?,kd_ipcln=?,nm_ipcln=?",16,new String[]{
                TNoRw5.getText(),KdPetugas4.getText(),Kamar4.getText(),Valid.SetTgl(Tanggal4.getSelectedItem()+"")+" "+Jam4.getSelectedItem()+":"+Menit4.getSelectedItem()+":"+Detik4.getSelectedItem(),
                Valid.SetTgl(TglPsg1.getSelectedItem()+""),KdAuditor4.getText(),cmbTehnik.getSelectedItem().toString(),LainPemilihan.getText(),cmbTanda2.getSelectedItem().toString(),
                cmbInfeksi.getSelectedItem().toString(),infusbaru,prwtinfusbaru,loktinfusbaru,KdPJR4.getText(),NmPJR4.getText(),
                tbPhleb.getValueAt(tbPhleb.getSelectedRow(),0).toString(),
            })==true){
            tampil4();
            emptTeks();
            }
        }
    }
    
    public void hapus(){
        int selected = TabRawat.getSelectedIndex();
            switch(selected){
                case(0):
                    if(Sequel.queryu2tf("delete from lapor_bundle_diare where no_rawat=?",1,new String[]{
                        tbISK.getValueAt(tbISK.getSelectedRow(),0).toString()})==true){
                        tabModeDiare.removeRow(tbISK.getSelectedRow());
                    }
                break;
                case(1):
                    if(Sequel.queryu2tf("delete from lapor_bundle_isk where no_rawat=?",1,new String[]{
                        tbISK1.getValueAt(tbISK1.getSelectedRow(),0).toString()})==true){
                        tabModeISK.removeRow(tbISK1.getSelectedRow());
                    }
                break;
                case(2):
                    if(Sequel.queryu2tf("delete from lapor_bundle_ido where no_rawat=?",1,new String[]{
                        tbIDO.getValueAt(tbIDO.getSelectedRow(),0).toString()})==true){
                        tabModeIDO.removeRow(tbIDO.getSelectedRow());
                    }
                break;
                case(3):
                    if(Sequel.queryu2tf("delete from lapor_bundle_vap where no_rawat=?",1,new String[]{
                        tbVAP.getValueAt(tbVAP.getSelectedRow(),0).toString()})==true){
                        tabModeVAP.removeRow(tbVAP.getSelectedRow());
                    }
                break;
                case(4):
                    if(Sequel.queryu2tf("delete from lapor_bundle_iadp where no_rawat=?",1,new String[]{
                        tbIADP.getValueAt(tbIADP.getSelectedRow(),0).toString()})==true){
                        tabModeIADP.removeRow(tbIADP.getSelectedRow());
                    }
                break;
                case(5):
                    if(Sequel.queryu2tf("delete from lapor_bundle_pleb where no_rawat=?",1,new String[]{
                        tbPhleb.getValueAt(tbPhleb.getSelectedRow(),0).toString()})==true){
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
        Diagnosa.setText("");
        TglDiare.setDate(new Date());
        cmbKemandirian.setSelectedIndex(0);
        cmbKondisi.setSelectedIndex(0);
        cmbHari.setSelectedIndex(0);
        cmbAsal.setSelectedIndex(0);
        Penanganan.setText("");
        KdPJR.setText("");
        NmPJR.setText("");
       
        Tanggal5.setDate(new Date());
        Diagnosa5.setText("");
        Indikasi.setText("");
        TglDC.setDate(new Date());
        KdAuditor6.setText("");
        NmAuditor6.setText("");
        cmbTandaInfek.setSelectedIndex(0);
        Penanganan1.setText("");
        cmbDCbaru.setSelectedIndex(0);
        TglDCbaru.setDate(new Date());
        KdAuditor7.setText("");
        NmAuditor7.setText("");
        KdPJR6.setText("");
        NmPJR6.setText("");
        
        Tanggal1.setDate(new Date());
        Diagnosa.setText("");Ope.setText("");
        TglOp.setText("");DokOpe.setText("");
        cmbTanda.setSelectedIndex(0);TglIDO.setDate(new Date());
        PenangananIDO.setText("");
        cmbOpUlang.setSelectedIndex(0);TglOpUIg.setDate(new Date());
        KdPJR1.setText("");NmPJR1.setText("");
        
        Tanggal2.setDate(new Date());
        Diagnosa2.setText("");TglETT.setDate(new Date());
        DPJP.setText("");
        cmbLeukosit.setSelectedIndex(0);cmbSuhu.setSelectedIndex(0);
        cmbSekresi.setSelectedIndex(0);cmbOksigenasi.setSelectedIndex(0);
        cmbThoraks.setSelectedIndex(0);
        TglVAP.setDate(new Date());PenangananVAp.setText("");
        KdPJR2.setText("");NmPJR2.setText("");
        
        Tanggal3.setDate(new Date());
        Diagnosa3.setText("");TglPsg.setDate(new Date());
        KdPJR5.setText("");NmPJR5.setText("");
        cmbTanda1.setSelectedIndex(0);TglIADP.setDate(new Date());
        PenangananIADP.setText("");cmbPsgBaru.setSelectedIndex(0);
        TglPsgBaru.setDate(new Date());
        KdPJR3.setText("");NmPJR3.setText("");
        
        Tanggal4.setDate(new Date());
        Diagnosa4.setText("");TglPsg1.setDate(new Date());
        KdAuditor4.setText("");NmAuditor4.setText("");
        cmbTehnik.setSelectedIndex(0);LainPemilihan.setText("");
        cmbTanda2.setSelectedIndex(0);cmbInfeksi.setSelectedIndex(0);
        TglPsg2.setDate(new Date());KdAuditor5.setText("");
        NmAuditor5.setText("");cmbTehnik1.setSelectedIndex(0);
        KdPJR4.setText("");NmPJR4.setText("");
    }
}
