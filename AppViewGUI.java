import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AppViewGUI {
    // 1. Deklarasi Komponen
    private HeroDAO heroDAO = new HeroDAO();
    private JTextField txtNama = new JTextField(15);
    private JTextField txtLevel = new JTextField(15);
    private JButton btnSimpan = new JButton("Simpan ke DB");
    private JButton btnHapus = new JButton("Hapus Data");
    private DefaultTableModel tableModel;
    private JTable tableHero;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppViewGUI().buildUI());
    }

    public void buildUI() {
        JFrame frame = new JFrame("Database Guild Manager");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // 2. Setup Panel (GridLayout 3 baris, 2 kolom)
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInput.add(new JLabel("Nama Hero :"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Level :"));
        panelInput.add(txtLevel);
        panelInput.add(btnSimpan);
        panelInput.add(btnHapus); // Tombol Hapus ditambahkan di sini

        // 3. Setup Tabel
        String[] kolom = {"ID", "Nama Hero", "Level"};
        tableModel = new DefaultTableModel(kolom, 0);
        tableHero = new JTable(tableModel);

        frame.add(panelInput, BorderLayout.NORTH);
        frame.add(new JScrollPane(tableHero), BorderLayout.CENTER);

        initListeners();
        loadDataTabel();
        frame.setVisible(true);
    }

    private void initListeners() {
        // Listener Simpan
        btnSimpan.addActionListener(e -> {
            String nama = txtNama.getText();
            int level = Integer.parseInt(txtLevel.getText());
            heroDAO.simpanPahlawan(new Hero(nama, level));
            JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
            loadDataTabel();
        });

        // 4. Listener Hapus (FITUR UTAMA)
        btnHapus.addActionListener(e -> {
            int row = tableHero.getSelectedRow();
            
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Pilih baris yang mau dihapus dulu!");
            } else {
                Object idObj = tableHero.getValueAt(row, 0);
                
                // SYARAT MUTLAK: Komentar penjelasan konversi
                // Mengambil nilai Object dari tabel, diubah menjadi String, 
                // lalu di-parse ke Integer agar bisa digunakan sebagai ID di database.
                int idTarget = Integer.parseInt(idObj.toString());

                heroDAO.hapusHero(idTarget);
                loadDataTabel();
                JOptionPane.showMessageDialog(null, "Data berhasil dihapus dari Database!");
            }
        });
    }

    private void loadDataTabel() {
        tableModel.setRowCount(0);
        List<Hero> daftarHero = heroDAO.ambilSemuaHero();
        for (Hero h : daftarHero) {
            tableModel.addRow(new Object[]{h.getId(), h.getNama(), h.getLevel()});
        }
    }
}