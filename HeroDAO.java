import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HeroDAO {

    // Method untuk MENYIMPAN (Insert) objek Hero ke DB
    public void simpanPahlawan(Hero h) {

        String sql = "INSERT INTO hero (nama, level) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, h.getNama());
            pst.setInt(2, h.getLevel());

            pst.executeUpdate();
            System.out.println("SUKSES: Hero " + h.getNama() + " berhasil masuk DB!");

        } catch (SQLException e) {
            System.out.println("GAGAL: Terjadi Error SQL - " + e.getMessage());
        }
    }

    // Method untuk MEMBACA (Select) semua isi tabel
    public List<Hero> ambilSemuaHero() {

        List<Hero> daftarHero = new ArrayList<>();
        String sql = "SELECT * FROM hero";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Hero h = new Hero();

                h.setId(rs.getInt("id"));
                h.setNama(rs.getString("nama"));
                h.setLevel(rs.getInt("level"));

                daftarHero.add(h);
            }

        } catch (SQLException e) {
            System.out.println("Error pas narik data: " + e.getMessage());
        }

        return daftarHero;
    }

    // Method untuk UPDATE level Hero berdasarkan ID
    public void updateLevel(int id_target, int level_baru) {

        // Tanda tanya pertama (?) diisi level baru
        // Tanda tanya kedua (?) diisi ID Hero yang akan diupdate
        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, level_baru);
            pst.setInt(2, id_target);

            int hasil = pst.executeUpdate();

            if (hasil > 0) {
                System.out.println("SUKSES: Level Hero berhasil diupdate!");
            } else {
                System.out.println("Hero dengan ID " + id_target + " tidak ditemukan.");
            }

        } catch (SQLException e) {
            System.out.println("Gagal update data: " + e.getMessage());
        }
    }

    // Method untuk MENGHAPUS Hero berdasarkan ID
    public void hapusHero(int id_target) {

        // Tanda tanya (?) diisi ID Hero yang akan dihapus
        String sql = "DELETE FROM hero WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id_target);

            int hasil = pst.executeUpdate();

            if (hasil > 0) {
                System.out.println("SUKSES: Hero berhasil dihapus!");
            } else {
                System.out.println("Hero dengan ID " + id_target + " tidak ditemukan.");
            }

        } catch (SQLException e) {
            System.out.println("Gagal menghapus data: " + e.getMessage());
        }
    }

}