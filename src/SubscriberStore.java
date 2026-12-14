package exercises;

import javax.sql.DataSource;
import java.sql.*;

public final class SubscriberStore {
    private final DataSource pool;

    public SubscriberStore(DataSource pool) throws SQLException {
        this.pool = pool;
        try (Connection connection = pool.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS users (
                    userid INTEGER PRIMARY KEY,
                    email TEXT NOT NULL COLLATE NOCASE UNIQUE,
                    firstname TEXT NOT NULL,
                    lastname TEXT NOT NULL
                )
                """);
        }
    }

    public boolean add(String email, String firstName, String lastName) throws SQLException {
        String sql = "INSERT INTO users (email, firstname, lastname) VALUES (?, ?, ?) ON CONFLICT(email) DO NOTHING";
        try (Connection connection = pool.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            statement.setString(2, firstName);
            statement.setString(3, lastName);
            return statement.executeUpdate() == 1;
        }
    }
}
