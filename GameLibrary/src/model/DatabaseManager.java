/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Manages the SQLite database connection and
 * initializes the database table.
 */
public class DatabaseManager {

    public static final String DATABASE_FILENAME = "project.db";
    private static final String DATABASE_URL = "jdbc:sqlite:" + DATABASE_FILENAME;

    /**
     * Establishes and returns a connection to the database.
     *
     * @return connection to the SQLite database
     * @throws SQLException if the connection fails
     */
    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(DATABASE_URL);
    }

    /**
     * Creates the games table if it does not already exist.
     *
     * @throws SQLException if database initialization fails
     */
    public static void initializeDatabase()
            throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS games ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT NOT NULL, "
                + "developer TEXT NOT NULL, "
                + "genre TEXT NOT NULL, "
                + "price REAL NOT NULL, "
                + "multiplayer INTEGER NOT NULL, "
                + "owned INTEGER NOT NULL, "
                + "game_type TEXT NOT NULL, "
                + "operating_system TEXT, "
                + "storage_gb REAL, "
                + "console TEXT, "
                + "physical_copy INTEGER"
                + ")";

        try (Connection connection = getConnection();
                Statement statement = connection.createStatement()) {

            statement.execute(sql);
        }
    }
}
