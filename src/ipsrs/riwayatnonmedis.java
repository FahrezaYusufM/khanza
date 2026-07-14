/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package ipsrs;

import fungsi.koneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author khanzamedia
 */
public class riwayatnonmedis {
    private final Connection koneksi=koneksiDB.condb(); 
    private ResultSet rs,rsawal;
    private PreparedStatement ps,psawal;
    private double stokawal=0,stokakhir=0;

    // ================================================================
    // VERSI LAMA (6 parameter) - TIDAK DIUBAH PERILAKUNYA.
    // Dipakai oleh form-form lain (Pengeluaran, Opname, dsb.).
    // Tetap append biasa + tanggal/jam dari CURRENT_DATE()/CURRENT_TIME().
    // Aman: form lain berperilaku sama persis seperti sebelumnya.
    // ================================================================
    public void catatRiwayat(String kodebarang, double masuk, double keluar,
                         String posisi, String petugas, String status) {
    PreparedStatement psLast = null;
    PreparedStatement psIns  = null;
    ResultSet rsLast         = null;

    try {
        double stokawal  = 0;
        double stokakhir = 0;

        // 1. Ambil stok_akhir terakhir dari ipsrs_riwayat_barang
        try {
            psLast = koneksi.prepareStatement(
                "SELECT stok_akhir " +
                "FROM ipsrs_riwayat_barang " +
                "WHERE kode_brng=? " +
                "ORDER BY tanggal DESC, jam DESC " +
                "LIMIT 1"
            );
            psLast.setString(1, kodebarang);
            rsLast = psLast.executeQuery();
            if (rsLast.next()) {
                stokawal = rsLast.getDouble("stok_akhir");
            } else {
                stokawal = 0; // belum ada riwayat
            }
        } catch (Exception e) {
            System.out.println("Notif ambil stok_awal riwayat IPSRS : " + e);
        } finally {
            try { if (rsLast != null) rsLast.close(); } catch (Exception ex) {}
            try { if (psLast != null) psLast.close(); } catch (Exception ex) {}
        }

        // 2. Hitung stok_akhir
        if ("Opname".equalsIgnoreCase(posisi)) {
            stokakhir = masuk;
        } else {
            stokakhir = stokawal + masuk - keluar;
        }

        // 3. Insert ke ipsrs_riwayat_barang
        psIns = koneksi.prepareStatement(
            "INSERT INTO ipsrs_riwayat_barang " +
            "(kode_brng, stok_awal, masuk, keluar, stok_akhir, posisi, tanggal, jam, petugas, status) " +
            "VALUES (?,?,?,?,?,?,CURRENT_DATE(),CURRENT_TIME(),?,?)"
        );

        psIns.setString(1, kodebarang);
        psIns.setDouble(2, stokawal);

        if ("Opname".equalsIgnoreCase(posisi)) {
            psIns.setDouble(3, masuk);
            psIns.setDouble(4, 0);
            psIns.setDouble(5, stokakhir);
        } else {
            psIns.setDouble(3, masuk);
            psIns.setDouble(4, keluar);
            psIns.setDouble(5, stokakhir);
        }

        psIns.setString(6, posisi);
        psIns.setString(7, petugas);
        psIns.setString(8, status);

        psIns.executeUpdate();

    } catch (Exception ex) {
        System.out.println("Notifikasi catatRiwayat IPSRS : " + ex);
    } finally {
        try { if (psIns != null) psIns.close(); } catch (Exception ex) {}
    }
}

    // ================================================================
    // VERSI BARU (7 parameter) - KHUSUS form yang mengirim tanggal dari
    // form (mis. IPSRSPemesanan mengirim TglFaktur.getDate()).
    // Tanggal & jam diambil dari parameter, lalu seluruh rantai stok
    // barang dihitung ulang secara kronologis (urut tanggal, jam) supaya
    // input backdate menyisip di posisi yang benar dan stok konsisten.
    //
    // Form lain yang memakai versi 6 parameter TIDAK terpengaruh method ini.
    // TIDAK mengubah struktur tabel.
    // ================================================================
    public void catatRiwayat(String kodebarang, double masuk, double keluar,
                         String posisi, String petugas, String status, Date waktu) {
        PreparedStatement psIns = null;

        // Fallback ke waktu sistem jika parameter waktu kosong (null)
        if (waktu == null) {
            waktu = new Date();
        }
        SimpleDateFormat sdfTgl = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat sdfJam = new SimpleDateFormat("HH:mm:ss");
        String tanggal = sdfTgl.format(waktu);
        String jam     = sdfJam.format(waktu);

        try {
            // Insert dulu baris baru dengan stok sementara 0.
            // Nilai stok_awal & stok_akhir yang benar dihitung oleh recalcRiwayat().
            psIns = koneksi.prepareStatement(
                "INSERT INTO ipsrs_riwayat_barang " +
                "(kode_brng, stok_awal, masuk, keluar, stok_akhir, posisi, tanggal, jam, petugas, status) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?)"
            );

            psIns.setString(1, kodebarang);
            psIns.setDouble(2, 0); // stok_awal sementara

            if ("Opname".equalsIgnoreCase(posisi)) {
                psIns.setDouble(3, masuk); // masuk = nilai stok hasil opname
                psIns.setDouble(4, 0);
            } else {
                psIns.setDouble(3, masuk);
                psIns.setDouble(4, keluar);
            }

            psIns.setDouble(5, 0); // stok_akhir sementara
            psIns.setString(6, posisi);
            psIns.setString(7, tanggal); // <-- tanggal dari form (backdate aman)
            psIns.setString(8, jam);     // <-- jam dari form
            psIns.setString(9, petugas);
            psIns.setString(10, status);

            psIns.executeUpdate();

        } catch (Exception ex) {
            System.out.println("Notifikasi catatRiwayat (backdate) IPSRS : " + ex);
        } finally {
            try { if (psIns != null) psIns.close(); } catch (Exception ex) {}
        }

        // Hitung ulang seluruh rantai stok untuk barang ini (urut tanggal, jam)
        recalcRiwayat(kodebarang);
    }

    // ================================================================
    // Hitung ulang stok_awal & stok_akhir untuk satu kode barang,
    // diurutkan kronologis (tanggal, jam). Aman untuk input backdate.
    // Tanpa kolom id: baca semua baris -> hapus -> tulis ulang berurutan.
    //
    // Menghormati transaksi luar: jika koneksi sedang di dalam transaksi
    // (autoCommit=false, mis. dari form saat Simpan), method ini TIDAK
    // commit/rollback sendiri (ikut transaksi form). Jika dipanggil di luar
    // transaksi, method ini mengelola transaksinya sendiri.
    // ================================================================
    public void recalcRiwayat(String kodebarang) {
        PreparedStatement psSel = null;
        PreparedStatement psDel = null;
        PreparedStatement psIns = null;
        ResultSet rsSel = null;

        List<Double> masukList   = new ArrayList<>();
        List<Double> keluarList  = new ArrayList<>();
        List<String> posisiList  = new ArrayList<>();
        List<String> tanggalList = new ArrayList<>();
        List<String> jamList     = new ArrayList<>();
        List<String> petugasList = new ArrayList<>();
        List<String> statusList  = new ArrayList<>();

        // Tentukan apakah perlu mengelola transaksi sendiri
        boolean kelolaTx = false;
        try {
            kelolaTx = koneksi.getAutoCommit(); // true berarti belum ada transaksi luar
        } catch (Exception e) {
            kelolaTx = false;
        }

        try {
            // 1. Baca semua baris riwayat barang ini secara kronologis (ke memori)
            psSel = koneksi.prepareStatement(
                "SELECT masuk, keluar, posisi, tanggal, jam, petugas, status " +
                "FROM ipsrs_riwayat_barang " +
                "WHERE kode_brng=? " +
                "ORDER BY tanggal ASC, jam ASC"
            );
            psSel.setString(1, kodebarang);
            rsSel = psSel.executeQuery();
            while (rsSel.next()) {
                masukList.add(rsSel.getDouble("masuk"));
                keluarList.add(rsSel.getDouble("keluar"));
                posisiList.add(rsSel.getString("posisi"));
                tanggalList.add(rsSel.getString("tanggal"));
                jamList.add(rsSel.getString("jam"));
                petugasList.add(rsSel.getString("petugas"));
                statusList.add(rsSel.getString("status"));
            }
            rsSel.close(); rsSel = null;
            psSel.close(); psSel = null;

            if (masukList.isEmpty()) {
                return; // tidak ada data
            }

            if (kelolaTx) {
                koneksi.setAutoCommit(false);
            }

            // 2. Hapus semua baris barang ini
            psDel = koneksi.prepareStatement(
                "DELETE FROM ipsrs_riwayat_barang WHERE kode_brng=?"
            );
            psDel.setString(1, kodebarang);
            psDel.executeUpdate();
            psDel.close(); psDel = null;

            // 3. Tulis ulang berurutan dengan stok yang dihitung ulang
            psIns = koneksi.prepareStatement(
                "INSERT INTO ipsrs_riwayat_barang " +
                "(kode_brng, stok_awal, masuk, keluar, stok_akhir, posisi, tanggal, jam, petugas, status) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?)"
            );

            double running = 0; // stok berjalan
            for (int k = 0; k < masukList.size(); k++) {
                double stokAwal = running;
                double stokAkhir;

                if ("Opname".equalsIgnoreCase(posisiList.get(k))) {
                    // Opname = penyesuaian stok absolut (nilai di kolom 'masuk')
                    stokAkhir = masukList.get(k);
                } else {
                    stokAkhir = stokAwal + masukList.get(k) - keluarList.get(k);
                }

                psIns.setString(1, kodebarang);
                psIns.setDouble(2, stokAwal);
                psIns.setDouble(3, masukList.get(k));
                psIns.setDouble(4, keluarList.get(k));
                psIns.setDouble(5, stokAkhir);
                psIns.setString(6, posisiList.get(k));
                psIns.setString(7, tanggalList.get(k));
                psIns.setString(8, jamList.get(k));
                psIns.setString(9, petugasList.get(k));
                psIns.setString(10, statusList.get(k));
                psIns.addBatch();

                running = stokAkhir;
            }
            psIns.executeBatch();
            psIns.close(); psIns = null;

            if (kelolaTx) {
                koneksi.commit();
            }

        } catch (Exception e) {
            System.out.println("Notif recalc riwayat IPSRS : " + e);
            if (kelolaTx) {
                try { koneksi.rollback(); } catch (Exception ex) {}
            }
        } finally {
            try { if (rsSel != null) rsSel.close(); } catch (Exception ex) {}
            try { if (psSel != null) psSel.close(); } catch (Exception ex) {}
            try { if (psDel != null) psDel.close(); } catch (Exception ex) {}
            try { if (psIns != null) psIns.close(); } catch (Exception ex) {}
            if (kelolaTx) {
                try { koneksi.setAutoCommit(true); } catch (Exception ex) {}
            }
        }
    }

    // ================================================================
    // (Opsional) Hitung ulang stok untuk SEMUA barang.
    // ================================================================
    public void recalcSemuaBarang() {
        PreparedStatement psSel = null;
        ResultSet rsSel = null;
        List<String> kodes = new ArrayList<>();
        try {
            psSel = koneksi.prepareStatement(
                "SELECT DISTINCT kode_brng FROM ipsrs_riwayat_barang"
            );
            rsSel = psSel.executeQuery();
            while (rsSel.next()) {
                kodes.add(rsSel.getString("kode_brng"));
            }
        } catch (Exception e) {
            System.out.println("Notif ambil daftar barang utk recalc IPSRS : " + e);
        } finally {
            try { if (rsSel != null) rsSel.close(); } catch (Exception ex) {}
            try { if (psSel != null) psSel.close(); } catch (Exception ex) {}
        }
        for (String kode : kodes) {
            recalcRiwayat(kode);
        }
    }
}
