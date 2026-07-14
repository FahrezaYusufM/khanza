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
public class WarnaTablePemeriksaan extends DefaultTableCellRenderer {
    
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column){
        Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        // Reset default warna
        component.setForeground(Color.BLACK);

//        // Warna dasar baris ganjil/genap
//        if (row % 2 == 1) {
//            component.setBackground(new Color(255, 244, 244));
//        } else {
//            component.setBackground(new Color(255, 255, 255));
//        }

        // Ambil nilai-nilai kolom
        String sttsVerif = table.getValueAt(row, 24).toString();

        // Prioritas pewarnaan
        if ("Belum diverif".equalsIgnoreCase(sttsVerif)) {
            component.setBackground(new Color(255, 228, 228));
        } else {
            if (row % 2 == 1) {
                component.setBackground(new Color(255, 244, 244));
            } else {
                component.setBackground(new Color(255, 255, 255));
            }
//            component.setBackground(new Color(231, 255, 228));
        }
        
        // Jika baris diblok/terseleksi, ubah foreground jadi merah
        if (isSelected) {
            component.setForeground(Color.RED);
        }
        return component;
    }
}
