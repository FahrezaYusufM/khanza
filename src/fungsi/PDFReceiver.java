package fungsi;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import fungsi.koneksiDB;
import java.util.Base64;
import simrskhanza.frmUtama;

public class PDFReceiver {
    public static void main(String[] args) {
        Connection koneksi = null;
        PreparedStatement pspdf = null;
        ResultSet rspdf = null;

        try {
            koneksi = koneksiDB.condb();
            pspdf = koneksi.prepareStatement("SELECT pdf_data, nama_file FROM tmp_pdf LIMIT 1");
            rspdf = pspdf.executeQuery();

            if (rspdf.next()) {
                String base64PDF = rspdf.getString("pdf_data"); // kolom yang menyimpan base64
                String defaultFileName = rspdf.getString("nama_file"); // nama default file

                // Decode base64 ke byte[]
                byte[] pdfBytes = Base64.getDecoder().decode(base64PDF);

                // Tampilkan dialog simpan file
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setSelectedFile(new File(defaultFileName)); // default filename
                int userSelection = fileChooser.showSaveDialog(null);

                if (userSelection == JFileChooser.APPROVE_OPTION) {
                    File fileToSave = fileChooser.getSelectedFile();
                    try (FileOutputStream fos = new FileOutputStream(fileToSave)) {
                        fos.write(pdfBytes);
                        JOptionPane.showMessageDialog(null, "File berhasil disimpan ke: " + fileToSave.getAbsolutePath());
                    }
                }

            } else {
                JOptionPane.showMessageDialog(null, "Pasien tersebut belum terbit SEP, silahkan hubungi bagian terkait..!!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rspdf != null) rspdf.close();
                if (pspdf != null) pspdf.close();
                if (koneksi != null) koneksi.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public PDFReceiver(frmUtama aThis, boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
