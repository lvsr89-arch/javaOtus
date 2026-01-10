package otus.task.utils;
import java.sql.*;

public class ConnectionManager {
    private final String connectionUrl = System.getenv("connectionUrl");
    private final String login = System.getenv("login");
    private final String password = System.getenv("password");

    private Connection connection;
    private Statement statement;

    private static ConnectionManager instance;

    public static ConnectionManager getInstance() {
        if (instance == null)
            instance = new ConnectionManager();
        return instance;
        }

    private ConnectionManager() {
        try {
            connection = DriverManager.getConnection(connectionUrl, login, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } try {
            statement = connection.createStatement();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ResultSet executeQuery(String query) {
        try {
            return statement.executeQuery(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void executeUpdate(String query) {
        try {
            statement.executeUpdate(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        try {
            statement.close();
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
