
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmDAO {

    // CREATE
    public void tambahFilm(Film film) throws SQLException {

        String sql = "INSERT INTO film (judul, genre, rating) VALUES (?, ?, ?)";

        try (Connection conn = Koneksi.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, film.getJudul());
                ps.setString(2, film.getGenre());
                ps.setDouble(3, film.getRating());

                ps.executeUpdate();

                conn.commit();

            } catch (SQLException e) {

                conn.rollback();
                throw e;
            }
        }
    }

    // READ
    public List<Film> getSemuaFilm() throws SQLException {

        List<Film> daftarFilm = new ArrayList<>();

        String sql = "SELECT * FROM film";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Film film = new Film(
                    rs.getInt("id"),
                    rs.getString("judul"),
                    rs.getString("genre"),
                    rs.getDouble("rating")
                );

                daftarFilm.add(film);
            }
        }

        return daftarFilm;
    }

    // UPDATE
    public void updateFilm(Film film) throws SQLException {

        String sql = "UPDATE film SET judul=?, genre=?, rating=? WHERE id=?";

        try (Connection conn = Koneksi.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, film.getJudul());
                ps.setString(2, film.getGenre());
                ps.setDouble(3, film.getRating());
                ps.setInt(4, film.getId());

                ps.executeUpdate();

                conn.commit();

            } catch (SQLException e) {

                conn.rollback();
                throw e;
            }
        }
    }

    // DELETE
    public void hapusFilm(int id) throws SQLException {

        String sql = "DELETE FROM film WHERE id=?";

        try (Connection conn = Koneksi.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                ps.executeUpdate();

                conn.commit();

            } catch (SQLException e) {

                conn.rollback();
                throw e;
            }
        }
    }
}