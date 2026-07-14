/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package fungsi;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Owner
 */
public class WarnaTableKasirRalan extends DefaultTableCellRenderer {
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column){
        Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        // Reset default warna
        component.setForeground(Color.BLACK);

        // Jika baris diblok/terseleksi, ubah foreground jadi merah
        if (isSelected) {
            component.setForeground(Color.RED);
//            component.setBackground(table.getSelectionBackground()); // tetap gunakan background seleksi
            return component;
        }

        // Warna dasar baris ganjil/genap
        if (row % 2 == 1) {
            component.setBackground(new Color(255, 244, 244));
        } else {
            component.setBackground(new Color(255, 255, 255));
        }

        // Ambil nilai-nilai kolom
        String statusBayar = table.getValueAt(row, 15).toString();
        String status = table.getValueAt(row, 10).toString();
        String jenis = table.getValueAt(row, 20).toString();

        // Prioritas pewarnaan
        if ("Sudah Bayar".equalsIgnoreCase(statusBayar)) {
            component.setBackground(new Color(50, 50, 50));
            component.setForeground(new Color(255, 255, 255));
        } else if ("Sudah".equalsIgnoreCase(status)) {
            component.setBackground(new Color(200, 0, 0));
            component.setForeground(new Color(255, 230, 230));
        } else if ("Batal".equalsIgnoreCase(status)) {
            component.setBackground(new Color(255, 243, 109));
            component.setForeground(new Color(120, 110, 50));
        } else if ("Dirujuk".equalsIgnoreCase(status) ||
                   "Meninggal".equalsIgnoreCase(status) ||
                   "Pulang Paksa".equalsIgnoreCase(status)) {
            component.setBackground(new Color(152, 152, 156));
            component.setForeground(new Color(245, 245, 255));
        } else if ("Dirawat".equalsIgnoreCase(status)) {
            component.setBackground(new Color(119, 221, 119));
            component.setForeground(new Color(0, 60, 0));
        } else if ("Fast Track".equalsIgnoreCase(jenis)) {
            component.setBackground(new Color(200, 255, 200));
            component.setForeground(Color.BLACK);
        }

        return component;
//        if (row % 2 == 1){
//            component.setBackground(new Color(255,244,244));
//        }else{
//            component.setBackground(new Color(255,255,255));
//        } 
//        if (table.getValueAt(row, 20).toString().equals("Fast Track")) {
//            component.setBackground(new Color(200, 255, 200)); // hijau pastel
//            component.setForeground(new Color(255,230,230));
//        }else if(table.getValueAt(row,10).toString().equals("Sudah")){
//            component.setBackground(new Color(200,0,0));
//            component.setForeground(new Color(255,230,230));
//        }else if(table.getValueAt(row,10).toString().equals("Batal")){
//            component.setBackground(new Color(255,243,109));
//            component.setForeground(new Color(120,110,50));
//        }else if(table.getValueAt(row,10).toString().equals("Dirujuk")||table.getValueAt(row,10).toString().equals("Meninggal")||table.getValueAt(row,10).toString().equals("Pulang Paksa")){
//            component.setBackground(new Color(152,152,156));
//            component.setForeground(new Color(245,245,255));
//        }else if(table.getValueAt(row,10).toString().equals("Dirawat")){
//            component.setBackground(new Color(119,221,119));
//            component.setForeground(new Color(245,255,245));
//        }
//        if(table.getValueAt(row,15).toString().equals("Sudah Bayar")){
//            component.setBackground(new Color(50,50,50));
//            component.setForeground(new Color(255,255,255));
//        }
//        return component;
    }

}
