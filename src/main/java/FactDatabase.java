import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class FactDatabase {

    private final String dbUrl;

    FactDatabase(String dbUrl) {
        this.dbUrl = dbUrl;
    }

    // The other methods are left out of this practice repository.
}
