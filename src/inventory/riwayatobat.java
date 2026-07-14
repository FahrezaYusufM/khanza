package inventory;

import fungsi.koneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class riwayatobat {
    private final Connection koneksi = koneksiDB.condb();
    private ResultSet rs;
    private PreparedStatement ps, psawal;

    private double stokawal = 0, stokakhir = 0;

    // =========================
    // METHOD LAMA (JANGAN DIUBAH LOGIKANYA, hanya rapikan close rs)
    // =========================
    public void catatRiwayat(
            String kodebarang, double masuk, double keluar,
            String posisi, String petugas, String kdbangsal, String status,
            String nobatch, String nofaktur, String keterangan
    ) {
        try {
            stokakhir = 0;
            stokawal = 0;

            psawal = koneksi.prepareStatement(
                "select stok from gudangbarang where kode_brng=? and kd_bangsal=? and no_batch=? and no_faktur=?"
            );
            try {
                psawal.setString(1, kodebarang);
                psawal.setString(2, kdbangsal);
                psawal.setString(3, nobatch);
                psawal.setString(4, nofaktur);

                rs = psawal.executeQuery();
                if (rs.next()) {
                    stokawal = rs.getDouble("stok");
                    stokakhir = stokawal + masuk - keluar;
                } else {
                    stokawal = 0;
                    stokakhir = stokawal + masuk - keluar;
                }
            } catch (Exception e) {
                System.out.println("Notif Stok : " + e);
            } finally {
                try { if (rs != null) rs.close(); } catch (Exception e) {}
                try { if (psawal != null) psawal.close(); } catch (Exception e) {}
            }

            ps = koneksi.prepareStatement(
                "insert into riwayat_barang_medis values(?,?,?,?,?,?,current_date(),current_time(),?,?,?,?,?,?)"
            );
            try {
                if (posisi.equals("Opname")) {
                    ps.setString(1, kodebarang);
                    ps.setDouble(2, stokawal);
                    ps.setDouble(3, masuk);
                    ps.setDouble(4, 0);
                    ps.setDouble(5, masuk); // (logika lama)
                    ps.setString(6, posisi);
                    ps.setString(7, petugas);
                    ps.setString(8, kdbangsal);
                    ps.setString(9, status);
                    ps.setString(10, nobatch);
                    ps.setString(11, nofaktur);
                    ps.setString(12, keterangan);
                    ps.executeUpdate();
                } else {
                    ps.setString(1, kodebarang);
                    ps.setDouble(2, stokawal);
                    ps.setDouble(3, masuk);
                    ps.setDouble(4, keluar);
                    ps.setDouble(5, stokakhir);
                    ps.setString(6, posisi);
                    ps.setString(7, petugas);
                    ps.setString(8, kdbangsal);
                    ps.setString(9, status);
                    ps.setString(10, nobatch);
                    ps.setString(11, nofaktur);
                    ps.setString(12, keterangan);
                    ps.executeUpdate();
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            } finally {
                try { if (ps != null) ps.close(); } catch (Exception e) {}
            }

        } catch (Exception ex) {
            System.out.println("Notifikasi : " + ex);
        }
    }

    // =========================
    // METHOD BARU KHUSUS OPNAME (BATCH ON/OFF) - POSISI TETAP "Opname"
    // masuk/keluar = SELISIH, stok_akhir = stokReal
    // INSERT pakai NAMA KOLOM -> tidak tergantung urutan kolom table
    // =========================
    public void catatRiwayatOpname(
            String kodebarang,
            double stokReal,
            String petugas,
            String kdbangsal,
            String status,
            String nobatch,
            String nofaktur,
            String keterangan
    ) {
        PreparedStatement psAwal = null;
        PreparedStatement psIns = null;
        ResultSet rsAwal = null;

        double stokAwalGudang = 0;

        try {
            // 1) ambil stok awal dari gudangbarang (sebelum update stok)
            psAwal = koneksi.prepareStatement(
                "select stok from gudangbarang where kode_brng=? and kd_bangsal=? and no_batch=? and no_faktur=?"
            );
            psAwal.setString(1, kodebarang);
            psAwal.setString(2, kdbangsal);
            psAwal.setString(3, nobatch);
            psAwal.setString(4, nofaktur);

            rsAwal = psAwal.executeQuery();
            if (rsAwal.next()) {
                stokAwalGudang = rsAwal.getDouble("stok");
            } else {
                stokAwalGudang = 0;
            }

            // 2) hitung selisih
            double selisih = stokReal - stokAwalGudang;
            double masukAdj = (selisih > 0) ? selisih : 0;
            double keluarAdj = (selisih < 0) ? -selisih : 0;

            // DEBUG: aktifkan kalau perlu
            // System.out.println("[OPNAME] kode=" + kodebarang + " awal=" + stokAwalGudang +
            //        " real=" + stokReal + " masukAdj=" + masukAdj + " keluarAdj=" + keluarAdj +
            //        " bangsal=" + kdbangsal + " batch=" + nobatch + " faktur=" + nofaktur);

            // 3) insert riwayat, posisi harus "Opname"
            psIns = koneksi.prepareStatement(
                "insert into riwayat_barang_medis " +
                "(kode_brng, stok_awal, masuk, keluar, stok_akhir, posisi, tanggal, jam, petugas, kd_bangsal, status, no_batch, no_faktur, keterangan) " +
                "values (?,?,?,?,?,'Opname',current_date(),current_time(),?,?,?,?,?,?)"
            );
            psIns.setString(1, kodebarang);
            psIns.setDouble(2, stokAwalGudang);
            psIns.setDouble(3, masukAdj);
            psIns.setDouble(4, keluarAdj);
            psIns.setDouble(5, stokReal);
            psIns.setString(6, petugas);
            psIns.setString(7, kdbangsal);
            psIns.setString(8, status);
            psIns.setString(9, nobatch);
            psIns.setString(10, nofaktur);
            psIns.setString(11, keterangan);

            psIns.executeUpdate();

        } catch (Exception e) {
            System.out.println("Notifikasi catatRiwayatOpname : " + e);
        } finally {
            try { if (rsAwal != null) rsAwal.close(); } catch (Exception e) {}
            try { if (psAwal != null) psAwal.close(); } catch (Exception e) {}
            try { if (psIns != null) psIns.close(); } catch (Exception e) {}
        }
    }
}
