
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HalamanFilm extends JFrame {
    private JTextField txtJudul;
    private JComboBox<String> cmbGenre;
    private JComboBox<String> cmbRating;

    private JButton btnSimpan;
    private JButton btnEdit;
    private JButton btnHapus;
    private JButton btnBersihkan;

    private JLabel lblStatus;
    private JTable tabelFilm;
    private DefaultTableModel model;

    private FilmDAO filmDAO = new FilmDAO();

    public HalamanFilm() {

        setTitle("Aplikasi Pencatat Film");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buatTampilan();

        tampilkanData();
    }

    private void buatTampilan() {

        setLayout(new BorderLayout(10, 10));

        JLabel lblJudul = new JLabel(
            "APLIKASI PENCATAT FILM",
            SwingConstants.CENTER
        );

        lblJudul.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        lblJudul.setBorder(
            BorderFactory.createEmptyBorder(15, 5, 10, 5)
        );

        add(lblJudul, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(
            new GridLayout(3, 2, 10, 10)
        );

        panelForm.setBorder(
            BorderFactory.createTitledBorder("Form Data Film")
        );

        txtJudul = new JTextField();

        cmbGenre = new JComboBox<>(new String[]{
            "Action",
            "Comedy",
            "Drama",
            "Horror",
            "Romance",
            "Animation"
        });

        cmbRating = new JComboBox<>(new String[]{
            "0.0",
            "1.0",
            "2.0",
            "3.0",
            "4.0",
            "5.0"
        });

        panelForm.add(new JLabel("Judul Film"));
        panelForm.add(txtJudul);

        panelForm.add(new JLabel("Genre"));
        panelForm.add(cmbGenre);

        panelForm.add(new JLabel("Rating"));
        panelForm.add(cmbRating);

        JPanel panelTombol = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 10, 5)
        );

        btnSimpan = new JButton("Simpan");
        btnEdit = new JButton("Edit");
        btnHapus = new JButton("Hapus");
        btnBersihkan = new JButton("Bersihkan");

        panelTombol.add(btnSimpan);
        panelTombol.add(btnEdit);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);

        JPanel panelAtas = new JPanel(
            new BorderLayout(5, 10)
        );

        panelAtas.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        model = new DefaultTableModel(
            new String[]{
                "ID",
                "Judul Film",
                "Genre",
                "Rating"
            }, 0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelFilm = new JTable(model);

        tabelFilm.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(tabelFilm);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Daftar Film")
        );

        JPanel panelKonten = new JPanel(
            new BorderLayout(10, 10)
        );

        panelKonten.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 10)
        );

        panelKonten.add(panelAtas, BorderLayout.NORTH);
        panelKonten.add(scrollPane, BorderLayout.CENTER);

        add(panelKonten, BorderLayout.CENTER);


        // =========================
        // LABEL STATUS
        // =========================

        lblStatus = new JLabel("Status: Siap");

        lblStatus.setBorder(
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        );

        add(lblStatus, BorderLayout.SOUTH);

        btnSimpan.addActionListener(e -> simpanFilm());

        btnEdit.addActionListener(e -> editFilm());

        btnHapus.addActionListener(e -> hapusFilm());

        btnBersihkan.addActionListener(e -> bersihkanForm());

        tabelFilm.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                pilihDataTabel();
            }

        });

    }

    private void aturTombol(boolean aktif) {

        btnSimpan.setEnabled(aktif);
        btnEdit.setEnabled(aktif);
        btnHapus.setEnabled(aktif);
        btnBersihkan.setEnabled(aktif);

    }

    private void bersihkanForm() {

        txtJudul.setText("");

        cmbGenre.setSelectedIndex(0);

        cmbRating.setSelectedIndex(0);

        tabelFilm.clearSelection();

    }

    private void pilihDataTabel() {

        int baris = tabelFilm.getSelectedRow();

        if (baris >= 0) {

            txtJudul.setText(
                model.getValueAt(baris, 1).toString()
            );

            cmbGenre.setSelectedItem(
                model.getValueAt(baris, 2).toString()
            );

            double rating = Double.parseDouble(
                model.getValueAt(baris, 3).toString()
            );

            cmbRating.setSelectedItem(
                String.format(java.util.Locale.US, "%.1f", rating)
            );

        }

    }

    private Film ambilInput() {

        String judul = txtJudul.getText().trim();

        String genre = cmbGenre.getSelectedItem().toString();

        double rating = Double.parseDouble(
            cmbRating.getSelectedItem().toString()
        );

        if (judul.isEmpty()) {

            throw new IllegalArgumentException(
                "Judul film harus diisi!"
            );

        }

        return new Film(judul, genre, rating);

    }

    private void simpanFilm() {

        Film film;

        try {

            film = ambilInput();

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage()
            );

            return;

        }

        aturTombol(false);

        lblStatus.setText("Status: Saving...");

        new Thread(() -> {

            try {

                filmDAO.tambahFilm(film);

                List<Film> data = filmDAO.getSemuaFilm();

                // KEMBALI KE GUI
                SwingUtilities.invokeLater(() -> {

                    perbaruiTabel(data);

                    bersihkanForm();

                    lblStatus.setText(
                        "Status: Data berhasil disimpan!"
                    );

                    aturTombol(true);

                });

            } catch (Exception ex) {

                SwingUtilities.invokeLater(() -> {

                    lblStatus.setText(
                        "Status: Gagal menyimpan data!"
                    );

                    aturTombol(true);

                    JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE
                    );

                });

            }

        }).start();

    }

    private void tampilkanData() {

        aturTombol(false);

        lblStatus.setText("Status: Loading data...");

        new Thread(() -> {

            try {

                List<Film> data = filmDAO.getSemuaFilm();

                SwingUtilities.invokeLater(() -> {

                    perbaruiTabel(data);

                    lblStatus.setText(
                        "Status: Data berhasil dimuat!"
                    );

                    aturTombol(true);

                });

            } catch (Exception ex) {

                SwingUtilities.invokeLater(() -> {

                    lblStatus.setText(
                        "Status: Gagal memuat data!"
                    );

                    aturTombol(true);

                    JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE
                    );

                });

            }

        }).start();

    }

    private void editFilm() {

        int baris = tabelFilm.getSelectedRow();

        if (baris < 0) {

            JOptionPane.showMessageDialog(
                this,
                "Pilih film yang ingin diedit!"
            );

            return;

        }

        Film film;

        try {

            Film input = ambilInput();

            int id = Integer.parseInt(
                model.getValueAt(baris, 0).toString()
            );

            film = new Film(
                id,
                input.getJudul(),
                input.getGenre(),
                input.getRating()
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage()
            );

            return;

        }

        aturTombol(false);

        lblStatus.setText("Status: Updating...");

        new Thread(() -> {

            try {

                filmDAO.updateFilm(film);

                List<Film> data = filmDAO.getSemuaFilm();

                SwingUtilities.invokeLater(() -> {

                    perbaruiTabel(data);

                    bersihkanForm();

                    lblStatus.setText(
                        "Status: Data berhasil diperbarui!"
                    );

                    aturTombol(true);

                });

            } catch (Exception ex) {

                SwingUtilities.invokeLater(() -> {

                    lblStatus.setText(
                        "Status: Gagal memperbarui data!"
                    );

                    aturTombol(true);

                    JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE
                    );

                });

            }

        }).start();

    }

    private void hapusFilm() {

        int baris = tabelFilm.getSelectedRow();

        if (baris < 0) {

            JOptionPane.showMessageDialog(
                this,
                "Pilih film yang ingin dihapus!"
            );

            return;

        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Apakah kamu yakin ingin menghapus film ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(
            model.getValueAt(baris, 0).toString()
        );

        aturTombol(false);

        lblStatus.setText("Status: Deleting...");

        new Thread(() -> {

            try {

                filmDAO.hapusFilm(id);

                List<Film> data = filmDAO.getSemuaFilm();

                SwingUtilities.invokeLater(() -> {

                    perbaruiTabel(data);

                    bersihkanForm();

                    lblStatus.setText(
                        "Status: Data berhasil dihapus!"
                    );

                    aturTombol(true);

                });

            } catch (Exception ex) {

                SwingUtilities.invokeLater(() -> {

                    lblStatus.setText(
                        "Status: Gagal menghapus data!"
                    );

                    aturTombol(true);

                    JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE
                    );

                });

            }

        }).start();

    }

    private void perbaruiTabel(List<Film> daftarFilm) {

        model.setRowCount(0);

        for (Film film : daftarFilm) {

            model.addRow(new Object[]{
                film.getId(),
                film.getJudul(),
                film.getGenre(),
                film.getRating()
            });

        }

    }

}
