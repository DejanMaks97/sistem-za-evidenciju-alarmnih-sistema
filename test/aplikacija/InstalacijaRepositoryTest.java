
package aplikacija;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

import org.junit.jupiter.api.Test;

public class InstalacijaRepositoryTest {

    @Test
    public void sacuvajNovogKlijentaIInstalaciju() throws SQLException {

        String nazivKlijenta = "TEST_KLIJENT_01";

        InstalacijaRepository repository = new InstalacijaRepository();

        repository.sacuvajInstalaciju(
                nazivKlijenta,
                "Test adresa 01",
                "Testiranje instalacije",
                "17.12.2026",
                "Kuca",
                "Alarmni sistem",
                5,
                "Gotovina"
        );

        try (Connection connection = DatabaseConnection.getConnection()) {

            String sql = "SELECT k.klijent_id, i.adresa, i.opis_radova "
                    + "FROM Klijent k "
                    + "JOIN Instalacija i ON k.klijent_id = i.klijent_id "
                    + "WHERE k.naziv_klijenta = ? "
                    + "AND i.adresa = ?";

            try (PreparedStatement ps = connection.prepareStatement(sql)) {

                ps.setString(1, nazivKlijenta);
                ps.setString(2, "Test adresa 01");

                try (ResultSet rs = ps.executeQuery()) {

                    assertTrue(rs.next(), "Klijent i instalacija moraju biti sačuvani.");

                    assertEquals("Test adresa 01", rs.getString("adresa"));
                    assertEquals("Testiranje instalacije", rs.getString("opis_radova"));
                }
            }
        }
    }

@Test
public void postojeciKlijentMozeImatiViseInstalacija() throws SQLException {

	String nazivKlijenta = "TEST_KLIJENT_02_" + UUID.randomUUID();

    InstalacijaRepository repository = new InstalacijaRepository();

    repository.sacuvajInstalaciju(
            nazivKlijenta, "Adresa 1", "Prva instalacija",
            "17.12.2026", "Kuca", "Alarmni sistem", 5, "Gotovina"
    );

    repository.sacuvajInstalaciju(
            nazivKlijenta, "Adresa 2", "Druga instalacija",
            "17.12.2026", "Stan", "Alarmni sistem", 3, "Kartica"
    );

    try (Connection connection = DatabaseConnection.getConnection()) {

        String sql = "SELECT COUNT(*) FROM Klijent WHERE naziv_klijenta = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nazivKlijenta);

            try (ResultSet rs = ps.executeQuery()) {
                assertTrue(rs.next());
                assertEquals(1, rs.getInt(1));
            }
        }

        sql = "SELECT COUNT(*) FROM Instalacija i "
                + "JOIN Klijent k ON i.klijent_id = k.klijent_id "
                + "WHERE k.naziv_klijenta = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nazivKlijenta);

            try (ResultSet rs = ps.executeQuery()) {
                assertTrue(rs.next());
                assertEquals(2, rs.getInt(1));
            }
        }
    }
}

}
