import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            HalamanFilm halaman = new HalamanFilm();

            halaman.setVisible(true);

        });
    }
}