import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        HeroDAO databaseKu = new HeroDAO();

        // ============================
        // INSERT DATA
        // ============================
        System.out.println("\n--- PROSES INSERT DATA ---");

        Hero pahlawanSatu = new Hero("Gatotkaca", 99);
        Hero pahlawanDua = new Hero("Kadita", 45);

        databaseKu.simpanPahlawan(pahlawanSatu);
        databaseKu.simpanPahlawan(pahlawanDua);

        // ============================
        // UPDATE DATA
        // ============================
        System.out.println("\n--- PROSES UPDATE DATA ---");
        databaseKu.updateLevel(1, 100);

        // ============================
        // DELETE DATA
        // ============================
        System.out.println("\n--- PROSES DELETE DATA ---");
        databaseKu.hapusHero(2);

        // ============================
        // TAMPILKAN HASIL
        // ============================
        System.out.println("\n--- ISI DATABASE SETELAH UPDATE & DELETE ---");

        List<Hero> semuaData = databaseKu.ambilSemuaHero();

        for (Hero heroDB : semuaData) {
            System.out.println(
                "[*] ID: " + heroDB.getId()
                + " | Nama: " + heroDB.getNama()
                + " | Level: " + heroDB.getLevel()
            );
        }
    }
}