
package aplikacija;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InstalacijaRepository {

    public void sacuvajInstalaciju(
            String nazivKlijenta,
            String adresa,
            String opisRadova,
            String datum,
            String vrstaObjekta,
            String vrstaSistema,
            int brojUredjaja,
            String nacinPlacanja) throws SQLException {

        String sqlKlijent =
                "SELECT klijent_id FROM Klijent WHERE naziv_klijenta = ?";

        String sqlNoviKlijent =
                "INSERT INTO Klijent (naziv_klijenta) VALUES (?)";

        String sqlInstalacija =
                "INSERT INTO Instalacija "
                + "(klijent_id, adresa, opis_radova, datum, "
                + "vrsta_objekta, vrsta_sistema, broj_uredjaja, nacin_placanja) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int klijentId;

                try (PreparedStatement ps =
                        connection.prepareStatement(sqlKlijent)) {

                    ps.setString(1, nazivKlijenta);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            klijentId = rs.getInt("klijent_id");
                        } else {
                            try (PreparedStatement noviKlijent =
                                    connection.prepareStatement(
                                            sqlNoviKlijent,
                                            Statement.RETURN_GENERATED_KEYS)) {

                                noviKlijent.setString(1, nazivKlijenta);
                                noviKlijent.executeUpdate();

                                try (ResultSet keys =
                                        noviKlijent.getGeneratedKeys()) {

                                    if (!keys.next()) {
                                        throw new SQLException(
                                                "Nije moguce dobiti ID klijenta.");
                                    }

                                    klijentId = keys.getInt(1);
                                }
                            }
                        }
                    }
                }

                try (PreparedStatement ps =
                        connection.prepareStatement(sqlInstalacija)) {

                    ps.setInt(1, klijentId);
                    ps.setString(2, adresa);
                    ps.setString(3, opisRadova);
                    ps.setString(4, datum);
                    ps.setString(5, vrstaObjekta);
                    ps.setString(6, vrstaSistema);
                    ps.setInt(7, brojUredjaja);
                    ps.setString(8, nacinPlacanja);

                    ps.executeUpdate();
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }
}
