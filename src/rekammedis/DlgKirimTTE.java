/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package rekammedis;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Base64;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
 import okhttp3.*;
import java.net.URL;
import org.apache.http.entity.StringEntity;
import fungsi.koneksiDB;
import java.awt.Desktop;
import java.awt.Dimension;
//import java.awt.TextField;
import static java.awt.event.KeyEvent.VK_SPACE;
import java.io.FileFilter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.WildcardFileFilter;
import org.apache.http.HttpEntity;
import org.json.JSONObject;


/**
 *
 * @author firkan
 */
public class DlgKirimTTE extends javax.swing.JDialog {
    private JFileChooser op;
    private final DefaultTableModel tr_Dok,daftar_file, tr_Log;
    private FileNameExtensionFilter ftype;
    private String NIK, passphrase, encoding, id_dok;
    private StringEntity req_ent;
    private Response response,resp_dok;
//    private HttpResponse response;
    private Connection koneksi=koneksiDB.condb();
    private Request request,req;
    private String usrname,pass,outputFilePath,urlDownload,urlSign,r,res,hsl;
    private PreparedStatement ps;
    private ResultSet rs;       
    private HttpEntity Enty;
    private int i;
    private File nama_pdf;
   
    
        /**
     * Creates new form DlgKirimTTE
     */
    public DlgKirimTTE(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        urlDownload = "https://dev.portaltte.jatengprov.go.id/api/sign/download/";
        urlSign = "https://dev.portaltte.jatengprov.go.id/api/sign/pdf";
        usrname = "devsimrsamino";
        pass = "devsimrsamino2024";
        try{
        encoding = Base64.getEncoder().encodeToString((usrname.concat(":").concat(pass)).getBytes("UTF-8"));
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        tr_Dok=new DefaultTableModel(null,new Object[]{
            "No","NIK","Nama Dokter","Phrase"}){
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
                @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==1)||(colIndex==8)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class,java.lang.Object.class
             };
//             /*Class[] types = new Class[] {
//                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
//             };*/
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tr_Log=new DefaultTableModel(null,new Object[]{
            "ID","Timestamp","Hasil","Petugas","Dokumen"}){
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
                @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==1)||(colIndex==8)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class,java.lang.Object.class,
                java.lang.Object.class 
             };
             /*Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };*/
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        daftar_file=new DefaultTableModel(null,new Object[]{"","Nama File"}){
//              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
                @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==0)||(colIndex==1)||(colIndex==8)) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class
             };
             /*Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };*/
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbDok.setModel(tr_Dok);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbDok.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDok.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tbDok.getColumnModel().getColumn(3).setPreferredWidth(0);
        tbDok.getColumnModel().getColumn(3).setMinWidth(0);
        tbDok.getColumnModel().getColumn(3).setMaxWidth(0);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbDok.getColumnModel().getColumn(i);
            if (i==0){
                column.setPreferredWidth(25);
            }else if (i==1){
                column.setPreferredWidth(150);
            }else if (i==2){
                column.setPreferredWidth(220);
            }else if (i==3){
                column.setPreferredWidth(0);
            }
        }
        tbLog.setModel(tr_Log);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbLog.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbLog.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tbLog.getColumnModel().getColumn(3).setPreferredWidth(0);
        tbLog.getColumnModel().getColumn(3).setMinWidth(0);
        tbLog.getColumnModel().getColumn(3).setMaxWidth(0);

        for (i = 0; i < 5; i++) {
            TableColumn column = tbLog.getColumnModel().getColumn(i);
            if (i==0){
                column.setPreferredWidth(25);
            }else if (i==1){
                column.setPreferredWidth(85);
            }else if (i==2){
                column.setPreferredWidth(150);
            }else if (i==3){
                column.setPreferredWidth(150);
            }else if (i==4){
                column.setPreferredWidth(350);
            }
        }
        
      tbList_file.setModel(daftar_file);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbList_file.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbList_file.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 2; i++) {
            TableColumn column = tbList_file.getColumnModel().getColumn(i);
            if (i==0){
                column.setPreferredWidth(30);
            }else if (i==1){
                column.setPreferredWidth(500);
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Dok = new javax.swing.JFrame();
        internalFrame2 = new widget.InternalFrame();
        panelBiasa4 = new widget.PanelBiasa();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbDok = new widget.Table();
        panelBiasa6 = new widget.PanelBiasa();
        crDok = new widget.TextBox();
        button3 = new widget.Button();
        panelisi1 = new widget.panelisi();
        button6 = new widget.Button();
        Log = new javax.swing.JFrame();
        internalFrame3 = new widget.InternalFrame();
        panelBiasa7 = new widget.PanelBiasa();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbLog = new widget.Table();
        panelBiasa5 = new widget.PanelBiasa();
        tanggal1 = new widget.Tanggal();
        button8 = new widget.Button();
        panelisi2 = new widget.panelisi();
        button9 = new widget.Button();
        Login_user = new javax.swing.JFrame();
        internalFrame4 = new widget.InternalFrame();
        panelBiasa8 = new widget.PanelBiasa();
        label3 = new widget.Label();
        label4 = new widget.Label();
        edUsr = new widget.TextBox();
        edPass = new widget.PasswordBox();
        panelBiasa9 = new widget.PanelBiasa();
        label5 = new widget.Label();
        panelBiasa10 = new widget.PanelBiasa();
        button13 = new widget.Button();
        internalFrame1 = new widget.InternalFrame();
        panelBiasa1 = new widget.PanelBiasa();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbList_file = new widget.Table();
        panelBiasa2 = new widget.PanelBiasa();
        button1 = new widget.Button();
        txTTD = new widget.TextBox();
        label1 = new widget.Label();
        label2 = new widget.Label();
        txNamaFile = new widget.TextBox();
        button2 = new widget.Button();
        txOut = new widget.Label();
        button7 = new widget.Button();
        panelBiasa3 = new widget.PanelBiasa();
        button4 = new widget.Button();
        button5 = new widget.Button();
        button10 = new widget.Button();
        button12 = new widget.Button();

        Dok.setUndecorated(true);

        internalFrame2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "..:: Cari Dokter ::..", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 11))); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout());

        panelBiasa4.setLayout(new java.awt.BorderLayout());

        tbDok.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbDok.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbDokKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(tbDok);

        panelBiasa4.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        internalFrame2.add(panelBiasa4, java.awt.BorderLayout.CENTER);

        crDok.setPreferredSize(new java.awt.Dimension(200, 24));
        panelBiasa6.add(crDok);

        button3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        button3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button3ActionPerformed(evt);
            }
        });
        panelBiasa6.add(button3);

        panelisi1.setPreferredSize(new java.awt.Dimension(250, 36));

        javax.swing.GroupLayout panelisi1Layout = new javax.swing.GroupLayout(panelisi1);
        panelisi1.setLayout(panelisi1Layout);
        panelisi1Layout.setHorizontalGroup(
            panelisi1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 248, Short.MAX_VALUE)
        );
        panelisi1Layout.setVerticalGroup(
            panelisi1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 34, Short.MAX_VALUE)
        );

        panelBiasa6.add(panelisi1);

        button6.setText("Tutup");
        button6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button6ActionPerformed(evt);
            }
        });
        panelBiasa6.add(button6);

        internalFrame2.add(panelBiasa6, java.awt.BorderLayout.PAGE_END);

        Dok.getContentPane().add(internalFrame2, java.awt.BorderLayout.CENTER);

        Log.setUndecorated(true);

        internalFrame3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "..:: Log TTE ::..", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 11))); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout());

        panelBiasa7.setLayout(new java.awt.BorderLayout());

        tbLog.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane4.setViewportView(tbLog);

        panelBiasa7.add(jScrollPane4, java.awt.BorderLayout.CENTER);

        internalFrame3.add(panelBiasa7, java.awt.BorderLayout.PAGE_START);

        panelBiasa5.add(tanggal1);

        button8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        button8.setPreferredSize(new java.awt.Dimension(38, 32));
        panelBiasa5.add(button8);

        panelisi2.setMinimumSize(new java.awt.Dimension(98, 25));
        panelisi2.setPreferredSize(new java.awt.Dimension(480, 25));

        javax.swing.GroupLayout panelisi2Layout = new javax.swing.GroupLayout(panelisi2);
        panelisi2.setLayout(panelisi2Layout);
        panelisi2Layout.setHorizontalGroup(
            panelisi2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 478, Short.MAX_VALUE)
        );
        panelisi2Layout.setVerticalGroup(
            panelisi2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 23, Short.MAX_VALUE)
        );

        panelBiasa5.add(panelisi2);

        button9.setText("Tutup");
        button9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button9ActionPerformed(evt);
            }
        });
        panelBiasa5.add(button9);

        internalFrame3.add(panelBiasa5, java.awt.BorderLayout.CENTER);

        Log.getContentPane().add(internalFrame3, java.awt.BorderLayout.CENTER);

        Login_user.setUndecorated(true);

        internalFrame4.setLayout(new java.awt.BorderLayout());

        panelBiasa8.setLayout(null);

        label3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label3.setText("NIK");
        label3.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        panelBiasa8.add(label3);
        label3.setBounds(40, 20, 70, 20);

        label4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label4.setText("Passphrase");
        label4.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        panelBiasa8.add(label4);
        label4.setBounds(40, 60, 70, 20);
        panelBiasa8.add(edUsr);
        edUsr.setBounds(130, 20, 200, 30);

        edPass.setForeground(new java.awt.Color(0, 0, 0));
        edPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                edPassActionPerformed(evt);
            }
        });
        panelBiasa8.add(edPass);
        edPass.setBounds(130, 60, 200, 30);

        internalFrame4.add(panelBiasa8, java.awt.BorderLayout.CENTER);

        label5.setText("Akun TTE");
        label5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        javax.swing.GroupLayout panelBiasa9Layout = new javax.swing.GroupLayout(panelBiasa9);
        panelBiasa9.setLayout(panelBiasa9Layout);
        panelBiasa9Layout.setHorizontalGroup(
            panelBiasa9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBiasa9Layout.createSequentialGroup()
                .addContainerGap(186, Short.MAX_VALUE)
                .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(184, 184, 184))
        );
        panelBiasa9Layout.setVerticalGroup(
            panelBiasa9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBiasa9Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        internalFrame4.add(panelBiasa9, java.awt.BorderLayout.PAGE_START);

        button13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        button13.setText("Simpan");
        button13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button13ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBiasa10Layout = new javax.swing.GroupLayout(panelBiasa10);
        panelBiasa10.setLayout(panelBiasa10Layout);
        panelBiasa10Layout.setHorizontalGroup(
            panelBiasa10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBiasa10Layout.createSequentialGroup()
                .addContainerGap(177, Short.MAX_VALUE)
                .addComponent(button13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(146, 146, 146))
        );
        panelBiasa10Layout.setVerticalGroup(
            panelBiasa10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBiasa10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(button13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        internalFrame4.add(panelBiasa10, java.awt.BorderLayout.PAGE_END);

        Login_user.getContentPane().add(internalFrame4, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "..:: Tanda Tangan Elektronik ::..", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 11))); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout());

        panelBiasa1.setLayout(new java.awt.BorderLayout());

        tbList_file.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(tbList_file);

        panelBiasa1.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        internalFrame1.add(panelBiasa1, java.awt.BorderLayout.CENTER);

        panelBiasa2.setMinimumSize(new java.awt.Dimension(0, 0));
        panelBiasa2.setPreferredSize(new java.awt.Dimension(440, 95));
        panelBiasa2.setLayout(null);

        button1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        button1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        button1.setText("Buka");
        button1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button1ActionPerformed(evt);
            }
        });
        panelBiasa2.add(button1);
        button1.setBounds(30, 50, 50, 30);
        panelBiasa2.add(txTTD);
        txTTD.setBounds(70, 10, 230, 30);

        label1.setText("Dokter");
        panelBiasa2.add(label1);
        label1.setBounds(30, 20, 32, 10);

        label2.setText("Dokumen");
        panelBiasa2.add(label2);
        label2.setBounds(370, 20, 50, 14);
        panelBiasa2.add(txNamaFile);
        txNamaFile.setBounds(430, 10, 270, 30);

        button2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        button2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button2ActionPerformed(evt);
            }
        });
        panelBiasa2.add(button2);
        button2.setBounds(700, 10, 30, 30);

        txOut.setForeground(new java.awt.Color(51, 51, 255));
        txOut.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txOut.setText("-");
        txOut.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        panelBiasa2.add(txOut);
        txOut.setBounds(100, 60, 240, 14);

        button7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        button7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button7ActionPerformed(evt);
            }
        });
        panelBiasa2.add(button7);
        button7.setBounds(300, 10, 30, 30);

        internalFrame1.add(panelBiasa2, java.awt.BorderLayout.PAGE_START);

        panelBiasa3.setPreferredSize(new java.awt.Dimension(240, 50));
        panelBiasa3.setLayout(null);

        button4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/101.png"))); // NOI18N
        button4.setText("Tutup");
        button4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button4ActionPerformed(evt);
            }
        });
        panelBiasa3.add(button4);
        button4.setBounds(630, 10, 100, 22);

        button5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/011.png"))); // NOI18N
        button5.setText(" Kirim ↔ Download");
        button5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button5ActionPerformed(evt);
            }
        });
        panelBiasa3.add(button5);
        button5.setBounds(10, 10, 170, 22);

        button10.setText("Show Log");
        button10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button10ActionPerformed(evt);
            }
        });
        panelBiasa3.add(button10);
        button10.setBounds(430, 10, 110, 20);

        button12.setText("Credentials");
        button12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button12ActionPerformed(evt);
            }
        });
        panelBiasa3.add(button12);
        button12.setBounds(210, 10, 110, 20);

        internalFrame1.add(panelBiasa3, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void smua_file(){
        
//        File curDir = new File(".");
//        getAllFiles(curDir);
    }
    
    private void button2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button2ActionPerformed
       op = new JFileChooser();
        ftype = new FileNameExtensionFilter("PDF Files", "pdf");
        op.addChoosableFileFilter(ftype);
        op.setFileFilter(ftype);
        int retVal = op.showOpenDialog(null);
       
        if (retVal == JFileChooser.APPROVE_OPTION){
            File sf = op.getSelectedFile();
             String path_file = sf.getAbsolutePath();
             txOut.setText(sf.getParentFile().getAbsolutePath());
//            =================================
             File curDir = new File(txOut.getText());
             FileFilter extFile = new WildcardFileFilter("*.pdf");
//                File[] filesList = curDir.listFiles(extFile);
             List<File> filesList = (List<File>) FileUtils.listFiles(curDir, new String[]{"pdf"}, true);
                daftar_file.setRowCount(0);
                for(File f : filesList){
//                    if(f.isDirectory())
//                        System.out.println(f.getName());
                    if(f.isFile()){
                       daftar_file.addRow(new Object[]{
                       false,f.getName()
                       });
                }
                }                         
//            =================================
             try (BufferedReader br = new BufferedReader(new FileReader(sf))) {
                String line;
                while ((line = br.readLine()) != null) {
//                    System.out.println(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
             txNamaFile.setText(path_file);
        }else{
            System.out.println("Tidak ada File dipilih !");
            txNamaFile.setText("Tidak ada File dipilih !");
        }
        File nama_pdf = new File(txNamaFile.getText());
        
        System.out.println(nama_pdf.getName());
    }//GEN-LAST:event_button2ActionPerformed

    private void button4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button4ActionPerformed
        dispose();
    }//GEN-LAST:event_button4ActionPerformed
   
    private void download_pdf(){
//          outputFilePath = "F:/pdf/pdf_test/"+"dokSign-"+nama_pdf.getName()+".pdf";
            outputFilePath = txOut.getText()+"/"+"dokSign-"+nama_pdf.getName()+".pdf";
         try {
            URL url = new URL(urlDownload+id_dok);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestProperty("Authorization", "Basic "+encoding);
            connection.setRequestProperty("Content-Type", "application/pdf");
            connection.setRequestMethod("GET");
            connection.connect();
            InputStream inputStream = connection.getInputStream();
            FileOutputStream outputStream = new FileOutputStream(outputFilePath);
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            outputStream.close();
            inputStream.close();
            JOptionPane.showMessageDialog(rootPane, "Berhasil");
            System.out.println("PDF file saved successfully.");
            System.out.println(connection.getResponseCode());
            System.out.println("File disimpan di : " + outputFilePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void post_dok(){
        nama_pdf = new File(txNamaFile.getText());
        File gbr = new File("TTE/LOGOTTE.jpeg");
        String pwd = new String(edPass.getPassword());
        OkHttpClient client = new OkHttpClient().newBuilder().build();
        RequestBody fileBody = RequestBody.create(MediaType.parse("application/pdf"),nama_pdf);
        RequestBody gbrBody = RequestBody.create(MediaType.parse("image/jpeg"),gbr);
        RequestBody body = new MultipartBody.Builder().setType(MultipartBody.FORM)
        .addFormDataPart("file",nama_pdf.getName(),fileBody)
        .addFormDataPart("imageTTD",gbr.getName(),gbrBody)
        .addFormDataPart("nik",edUsr.getText())
        .addFormDataPart("passphrase",pwd)
        .addFormDataPart("tampilan","visible")
        .addFormDataPart("image","true")
        .addFormDataPart("width","200")
        .addFormDataPart("height","100")
        .addFormDataPart("tag_koordinat","#")
        .build();
        request = new Request.Builder()
        .url(urlSign)
        .post(body)
//                ZGV2c2ltcnNhbWlubzpkZXZzaW1yc2FtaW5vMjAyNA==
        .addHeader("Authorization", "Basic "+encoding)
        .build();
        try{
        response = client.newCall(request).execute();
        String result = response.body().string();
        JSONObject json = new JSONObject(result);
        hsl = json.get("status_code").toString();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        try{
        if(response.code()==200){
            try{
           ps=koneksi.prepareStatement("insert into log_tte values(?,?,?,?,?)");
           ps.setNull(1, java.sql.Types.INTEGER);
           ps.setTimestamp(2, new java.sql.Timestamp(new java.util.Date().getTime()));
           ps.setString(3, "Berhasil");
           ps.setString(4, txTTD.getText());
           ps.setString(5, nama_pdf.getName());
           ps.executeUpdate();
           id_dok = response.header("id_dokumen").toString();
           download_pdf();
           }catch(Exception e){
                System.out.println("Error Code :"+e.getMessage());
            }
        }else if(Integer.valueOf(hsl)==2011){
           try {
           ps=koneksi.prepareStatement("insert into log_tte values(?,?,?,?,?)");
           ps.setNull(1, java.sql.Types.INTEGER);
           ps.setTimestamp(2, new java.sql.Timestamp(new java.util.Date().getTime()));
           ps.setString(3, "Gagal - Username salah");
           ps.setString(4, txTTD.getText());
           ps.setString(5, nama_pdf.getName());
           ps.executeUpdate();
           }catch(Exception e){
               System.out.println(e.getMessage());
           }
            JOptionPane.showMessageDialog(rootPane, "Username salah");
        }else if(Integer.valueOf(hsl)==2031){
            try {
           ps=koneksi.prepareStatement("insert into log_tte values(?,?,?,?,?)");
           ps.setNull(1, java.sql.Types.INTEGER);
           ps.setTimestamp(2, new java.sql.Timestamp(new java.util.Date().getTime()));
           ps.setString(3, "Gagal - Passphrase salah");
           ps.setString(4, txTTD.getText());
           ps.setString(5, nama_pdf.getName());
           ps.executeUpdate();
           }catch(Exception e){
               System.out.println(e.getMessage());
           }
            JOptionPane.showMessageDialog(rootPane, "Passphrase salah");
        }
        else{
            try{
           ps=koneksi.prepareStatement("insert into log_tte values(?,?,?,?,?)");
           ps.setNull(1, java.sql.Types.INTEGER);
           ps.setTimestamp(2, new java.sql.Timestamp(new java.util.Date().getTime()));
           ps.setString(3, "Gagal" + response.code());
           ps.setString(4, txTTD.getText());
           ps.setString(5, nama_pdf.getName());
           ps.executeUpdate();
           JOptionPane.showMessageDialog(rootPane, "Gagal Kirim"+". Code : "+response.code());
            }catch(Exception e){
                System.out.println("Error Code :"+e.getMessage());
            }
        }
        }catch(Exception e){
        System.out.println("Gagal Upload : "+e.getMessage());
        }
   }
//    
    private void button5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button5ActionPerformed
//      int i;
        for( int i=daftar_file.getRowCount()-1;i>=0;i--){
          Boolean isCek = (Boolean)daftar_file.getValueAt(i, 0);
          if (isCek!=null && isCek){
              if (edUsr.getText().isEmpty() && edPass.getPassword().length==0){
                Login_user.setSize(370,200);
                Login_user.setLocationRelativeTo(internalFrame4);
                Login_user.setVisible(true);
              }else{
               nama_pdf = new File(txOut.getText()+"/"+daftar_file.getValueAt(i, 1).toString());
               post_dok();
              }
          }
      }
//        JOptionPane.showMessageDialog(rootPane, "Terkirim");
    }//GEN-LAST:event_button5ActionPerformed

    private void button3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button3ActionPerformed
        try{
            ps=koneksi.prepareStatement("Select nip,nama,agama from petugas where nama like ?");
            ps.setString(1, "%"+crDok.getText()+"%");
            rs=ps.executeQuery();
            tr_Dok.setRowCount(0);
            i=1;
            while(rs.next()){
                tr_Dok.addRow(new Object []{
                i,rs.getString("nip"),rs.getString("nama"),rs.getString("agama")
                });
                i++;
            }
            
        }catch(Exception e){
            System.out.println("Error Dok :"+e.getMessage());
        }
    }//GEN-LAST:event_button3ActionPerformed

    private void tbDokKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDokKeyPressed
        if (evt.getKeyCode()==VK_SPACE){
            String pass = tbDok.getValueAt(tbDok.getSelectedRow(), 1).toString();
            String isi = tbDok.getValueAt(tbDok.getSelectedRow(), 3).toString();
            System.out.println("Error Code :"+isi+"-"+pass);
        }
    }//GEN-LAST:event_tbDokKeyPressed

    private void button6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button6ActionPerformed
        Dok.dispose();
    }//GEN-LAST:event_button6ActionPerformed

    private void button7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_button7ActionPerformed

    private void button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button1ActionPerformed
        // TODO add your handling code here:
        try{
        Desktop.getDesktop().open(new File(txOut.getText()));
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }//GEN-LAST:event_button1ActionPerformed

    private void tampil_log(){
        try {
        ps=koneksi.prepareStatement("select id,tgl,hasil,petugas,nm_dok from log_tte order by tgl asc");
        rs=ps.executeQuery();
        while(rs.next()){
            tr_Log.addRow(new Object[]{
            rs.getString("id"),rs.getDate("tgl"),rs.getString("hasil"),rs.getString("petugas"),rs.getString("nm_dok")
            });
        }
        }catch(Exception e){
            System.out.println("Error Log : "+e.getMessage());
        }
    }
    
    private void button10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button10ActionPerformed
//        Log dlgrwinap=new DlgPemberianObat(null,false);
        Log.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
        Log.setLocationRelativeTo(internalFrame1);
        Log.setVisible(true);
        tampil_log();
//        JOptionPane.showMessageDialog(rootPane, edUsr.getText()+""+edPass.getText());
    }//GEN-LAST:event_button10ActionPerformed

    private void button9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button9ActionPerformed
        Log.setVisible(false);
    }//GEN-LAST:event_button9ActionPerformed

    private void button12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button12ActionPerformed
        Login_user.setSize(370,250);
        Login_user.setLocationRelativeTo(internalFrame4);
        Login_user.setVisible(true);
//        tampil_log();
    }//GEN-LAST:event_button12ActionPerformed

    private void button13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button13ActionPerformed
        // TODO add your handling code here:
        Login_user.setVisible(false);        
    }//GEN-LAST:event_button13ActionPerformed

    private void edPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_edPassActionPerformed
//        if(edPass2.getEchoChar()!='*'){
        edPass.setEchoChar('*');
//        }
    }//GEN-LAST:event_edPassActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DlgKirimTTE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DlgKirimTTE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DlgKirimTTE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DlgKirimTTE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
             
        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
                DlgKirimTTE dialog = new DlgKirimTTE(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JFrame Dok;
    private javax.swing.JFrame Log;
    private javax.swing.JFrame Login_user;
    private widget.Button button1;
    private widget.Button button10;
    private widget.Button button12;
    private widget.Button button13;
    private widget.Button button2;
    private widget.Button button3;
    private widget.Button button4;
    private widget.Button button5;
    private widget.Button button6;
    private widget.Button button7;
    private widget.Button button8;
    private widget.Button button9;
    private widget.TextBox crDok;
    private widget.PasswordBox edPass;
    private widget.TextBox edUsr;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private widget.Label label1;
    private widget.Label label2;
    private widget.Label label3;
    private widget.Label label4;
    private widget.Label label5;
    private widget.PanelBiasa panelBiasa1;
    private widget.PanelBiasa panelBiasa10;
    private widget.PanelBiasa panelBiasa2;
    private widget.PanelBiasa panelBiasa3;
    private widget.PanelBiasa panelBiasa4;
    private widget.PanelBiasa panelBiasa5;
    private widget.PanelBiasa panelBiasa6;
    private widget.PanelBiasa panelBiasa7;
    private widget.PanelBiasa panelBiasa8;
    private widget.PanelBiasa panelBiasa9;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi2;
    private widget.Tanggal tanggal1;
    private widget.Table tbDok;
    private widget.Table tbList_file;
    private widget.Table tbLog;
    private widget.TextBox txNamaFile;
    private widget.Label txOut;
    private widget.TextBox txTTD;
    // End of variables declaration//GEN-END:variables
}
