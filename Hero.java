public class Hero {
    // 1. Atribut Private sesuai kolom Tabel Database
    private int id;
    private String nama;
    private int level;

    // 2. Constructor Kosong
    public Hero() {}

    // 3. Constructor dengan Parameter
    public Hero(String nama, int level) {
        this.nama = nama;
        this.level = level;
    }

    // 4. Getter
    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getLevel() {
        return level;
    }

    // 5. Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}