
package update;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.util.Base64;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

/**
 *
 * @author Thomas Otero (H3R3T1C)
 */
public class Main {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", 9000), 0);
        server.createContext("/upload", (HttpExchange exchange) -> {
            if ("POST".equals(exchange.getRequestMethod())) {
                // Terima request body
                InputStream is = exchange.getRequestBody();
                BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }

                // Ambil data POST
                String postData = sb.toString();
                String[] pairs = postData.split("&");
                String nosep = "", pdfBase64 = "";
                for (String pair : pairs) {
                    String[] keyVal = pair.split("=");
                    if (keyVal.length == 2) {
                        String key = URLDecoder.decode(keyVal[0], "UTF-8");
                        String val = URLDecoder.decode(keyVal[1], "UTF-8");
                        if (key.equals("nosep")) nosep = val;
                        if (key.equals("pdf_base64")) pdfBase64 = val;
                    }
                }

                byte[] pdfBytes = Base64.getDecoder().decode(pdfBase64);
                String finalNosep = nosep;

                // Jalankan pop-up simpan di thread UI
                SwingUtilities.invokeLater(() -> {
                    try {
                        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                        JFileChooser fileChooser = new JFileChooser();
                        fileChooser.setSelectedFile(new File(finalNosep + ".pdf"));
                        int result = fileChooser.showSaveDialog(null);
                        if (result == JFileChooser.APPROVE_OPTION) {
                            File saveFile = fileChooser.getSelectedFile();
                            try (FileOutputStream fos = new FileOutputStream(saveFile)) {
                                fos.write(pdfBytes);
                                JOptionPane.showMessageDialog(null, "✅ File berhasil disimpan di: " + saveFile.getAbsolutePath());
                            } catch (IOException ex) {
                                JOptionPane.showMessageDialog(null, "❌ Gagal menyimpan file: " + ex.getMessage());
                            }
                        }
                    } catch (Exception e) {
                        Logger.getLogger(PDFReceiver.class.getName()).log(Level.SEVERE, null, e);
                    }
                });

                // Kirim respons ke PHP
                String response = "OK";
                exchange.sendResponseHeaders(200, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        });

        server.setExecutor(null); // default thread pool
        server.start();

        // Tampilkan IP LAN untuk diakses dari PHP
        String localIP = InetAddress.getLocalHost().getHostAddress();
        System.out.println("📡 Java listener aktif di http://" + localIP + ":9000/upload");
    }
    
}
