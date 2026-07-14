/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package rekammedis;

import fungsi.koneksiDB;
import fungsi.sekuel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.imageio.ImageIO;

/**
 *
 * @author tinok
 */
public class PanelDurante extends javax.swing.JPanel {

//    private ArrayList<Point> dataSistole = new ArrayList<>();
//    private ArrayList<Point> dataDiastole = new ArrayList<>();
//    private ArrayList<Point> dataNadi = new ArrayList<>();

    private int gridSize = 20;
    private int maxValue = 280;
    private int jumlahHeader = 6;
    private int kolomPerHeader = 6; // 6 kotak per nomor
    private String simbolAktif = "X";

    
//    private Set<Point> clickedPoints = new HashSet<>();
    private Map<Point, String> clickedPoints = new HashMap<>();
    private sekuel Sequel=new sekuel();
    private PreparedStatement ps;
    private ResultSet rs;
    private Connection koneksi=koneksiDB.condb();

    public PanelDurante() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(2000, 1200));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int col = e.getX() / gridSize;
                int row = e.getY() / gridSize;

                Point p = new Point(col, row);

                // toggle X
                if (clickedPoints.containsKey(p)) {
                    clickedPoints.remove(p); // klik lagi hapus
                } else {
                    clickedPoints.put(p, simbolAktif);
                }

//                if (clickedPoints.contains(p)) {
//                    clickedPoints.remove(p);
//                } else {
//                    clickedPoints.add(p);
//                }

                repaint();
            }
        });
    }
    
    @Override
    public Dimension getPreferredSize() {
        return getParent() != null ? getParent().getSize() : super.getPreferredSize();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        
        // ================= HEADER 1 - 6 =================
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 14));

        int offsetKolom = 2; // 2 kolom pertama kosong
        int offsetPixel = offsetKolom * gridSize;
        int totalKolom = offsetKolom + (jumlahHeader * kolomPerHeader);
        int maxWidthGrid = totalKolom * gridSize;


        for (int i = 1; i <= jumlahHeader; i++) {

            int xPosition = offsetPixel
                    + (i * kolomPerHeader * gridSize)
                    - (kolomPerHeader * gridSize / 2);

            g2.drawString(String.valueOf(i), xPosition, 20);
        }

        int width = getWidth();
        int height = getHeight();
        // ================= GRID =================
        for (int x = 0; x <= maxWidthGrid; x += gridSize) {

            int relativeX = x - offsetPixel;

            if (relativeX >= 0 && relativeX % (gridSize * kolomPerHeader) == 0) {
                g2.setStroke(new BasicStroke(2));  // garis tebal tiap 6 kotak
            } else {
                g2.setStroke(new BasicStroke(1));
            }

            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(x, 0, x, height);
        }

        // ================= GRID HORIZONTAL =================
        for (int y = 0; y < height; y += gridSize) {

            if (y % (gridSize * 5) == 0) {
                g2.setStroke(new BasicStroke(2));
            } else {
                g2.setStroke(new BasicStroke(1));
            }

            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(0, y, maxWidthGrid, y); // ⬅ GANTI width jadi maxWidthGrid
        }


        // ================= LABEL 0 - 300 =================
        int headerHeight = 40; 
        int chartHeight = getHeight() - headerHeight;

        for (int value = 0; value <= maxValue; value += 20) {

            int y = headerHeight + chartHeight 
                    - (value * chartHeight / maxValue);

            String label;

            if (value == 260) {
                label = "ABS";
            } else if (value == 280) {
                label = ""; // kosong
            } else {
                label = String.valueOf(value);
            }

            g2.drawString(label, 5, y);
        }


        // ================= DRAW X =================
        // ================= DRAW SYMBOL =================
        g2.setColor(Color.RED);
        g2.setStroke(new BasicStroke(2));
        g2.setFont(new Font("Arial", Font.BOLD, 14));

        for (Map.Entry<Point, String> entry : clickedPoints.entrySet()) {

            Point p = entry.getKey();
            String simbol = entry.getValue();

            int x = p.x * gridSize;
            int y = p.y * gridSize;

            if (x >= 0 && x < maxWidthGrid) {

                switch (simbol) {

                    case "X":
                        g2.drawLine(x, y, x + gridSize, y + gridSize);
                        g2.drawLine(x + gridSize, y, x, y + gridSize);
                        break;

                    case "O":
                        g2.drawOval(x+2, y+2, gridSize-4, gridSize-4);
                        break;

                    case "T":
                        drawCenteredText(g2, "T", x, y);
                        break;

                    case "-":
                        g2.drawLine(
                            x + 4,
                            y + gridSize / 2,
                            x + gridSize - 4,
                            y + gridSize / 2
                        );
                        break;
                    case ".":
                        int dotSize = 6;
                        g2.fillOval(
                            x + (gridSize - dotSize) / 2,
                            y + (gridSize - dotSize) / 2,
                            dotSize,
                            dotSize
                        );
                        break;

                    case "-><-":
                        drawCenteredText(g2, "-><-", x, y);
                        break;
//                    case "+":
//                    case "++":
//                        g2.drawString(simbol, x + gridSize/4, y + (gridSize*3)/4);
//                        break;
                }
            }
        }

//        g2.setColor(Color.RED);
//        g2.setStroke(new BasicStroke(2));
//
//        for (Point p : clickedPoints) {
//
//            int x = p.x * gridSize;
//            int y = p.y * gridSize;
//
//            // Batasi supaya hanya dalam area grid
//            if (x >= 0 && x < maxWidthGrid) {
//
//                g2.drawLine(x, y, x + gridSize, y + gridSize);
//                g2.drawLine(x + gridSize, y, x, y + gridSize);
//            }
//        }

    }

    @SuppressWarnings("unchecked")
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
    }// </editor-fold>//GEN-END:initComponents

    void setViewportView(PanelDurante panelDurante) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void setSimbolAktif(String simbol){
        this.simbolAktif = simbol;
    }
    
    public void simpanKeDatabase(String noRawat) {
        try {

            // 1️⃣ Hapus dulu data lama
            Sequel.queryu("DELETE FROM durante_detail WHERE no_rawat='" + noRawat + "' and posisi like '%1%'");
            System.out.println("Jumlah data: " + clickedPoints.size());
            // 2️⃣ Simpan ulang semua titik
            for (Map.Entry<Point, String> entry : clickedPoints.entrySet()) {

                Point p = entry.getKey();
                String simbol = entry.getValue();
                
                System.out.println("Simpan -> " + noRawat + " | " + p.x + " | " + p.y + " | " + simbol);

                Sequel.queryu(
                    "INSERT INTO durante_detail(no_rawat,kolom,baris,simbol,tgl_input,posisi) VALUES(" +
                    "'" + noRawat + "'," +
                    p.x + "," +
                    p.y + "," +
                    "'" + simbol + "',now(),'1')"
                );
            }

            JOptionPane.showMessageDialog(null, "Data Durante berhasil disimpan");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data");
        }
    }
    
    public void empt() {
        clickedPoints.clear();
    }
    
    public void loadDariDatabase(String noRawat) {
        try{
//            clickedPoints.clear();
                ps=koneksi.prepareStatement(
                    "SELECT kolom, baris, simbol FROM durante_detail WHERE no_rawat= ? and posisi like '%1%'");
            
            try {
                    ps.setString(1,noRawat);
                
                    
                rs=ps.executeQuery();
                while(rs.next()){
                    
                    int x = rs.getInt("kolom");
                    int y = rs.getInt("baris");
                    String simbol = rs.getString("simbol");

                    clickedPoints.put(new Point(x, y), simbol);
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
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public BufferedImage getImage() {
        BufferedImage img = new BufferedImage(
            getWidth(),
            getHeight(),
            BufferedImage.TYPE_INT_RGB
        );

        Graphics2D g2 = img.createGraphics();
        paint(g2);
        g2.dispose();

        return img;
    }
    
    private void drawCenteredText(Graphics2D g2, String text, int x, int y) {

        Font oldFont = g2.getFont();
        Font smallFont = new Font("Tahoma", Font.BOLD, gridSize / 2);
        g2.setFont(smallFont);

        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textHeight = fm.getAscent();

        int centerX = x + (gridSize - textWidth) / 2;
        int centerY = y + (gridSize - fm.getHeight()) / 2 + textHeight;

        g2.drawString(text, centerX, centerY);
        g2.drawString(text, centerX + 1, centerY);
        g2.drawString(text, centerX, centerY + 1);
        g2.drawString(text, centerX + 1, centerY + 1);

        g2.setFont(oldFont);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
