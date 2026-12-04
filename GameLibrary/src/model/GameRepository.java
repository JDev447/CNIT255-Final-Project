/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

/**
 * Handles database CRUD operations for video games.
 */
public class GameRepository {

    /**
     * Adds a new game to the database.
     *
     * @param game the game to add
     * @throws SQLException if the operation fails
     */
    public void addGame(GameTitle game) throws SQLException {

        String sql = "INSERT INTO games "
                + "(title, developer, genre, price, multiplayer, "
                + "owned, game_type, operating_system, storage_gb, "
                + "console, physical_copy) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            setGameParameters(statement, game);
            statement.executeUpdate();
        }
    }

    /**
     * Retrieves all games from the database.
     *
     * @return an ArrayList containing all games
     * @throws SQLException if the operation fails
     */
    public ArrayList<GameTitle> getAllGames() throws SQLException {

        ArrayList<GameTitle> games = new ArrayList<>();

        String sql = "SELECT * FROM games ORDER BY id";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                games.add(createGameFromResult(result));
            }
        }

        return games;
    }

    /**
     * Updates an existing game in the database.
     *
     * @param game the game containing updated information
     * @throws SQLException if the operation fails
     */
    public void updateGame(GameTitle game) throws SQLException {

        String sql = "UPDATE games SET "
                + "title = ?, developer = ?, genre = ?, "
                + "price = ?, multiplayer = ?, owned = ?, "
                + "game_type = ?, operating_system = ?, "
                + "storage_gb = ?, console = ?, physical_copy = ? "
                + "WHERE id = ?";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            setGameParameters(statement, game);
            statement.setInt(12, game.getId());

            statement.executeUpdate();
        }
    }

    /**
     * Deletes a game from the database using its ID.
     *
     * @param id the ID of the game to delete
     * @throws SQLException if the operation fails
     */
    public void deleteGame(int id) throws SQLException {

        String sql = "DELETE FROM games WHERE id = ?";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    /**
     * Assigns a game's properties to a prepared SQL statement.
     *
     * @param statement the prepared SQL statement
     * @param game the game containing the values
     * @throws SQLException if parameter assignment fails
     */
    private void setGameParameters(PreparedStatement statement,
            GameTitle game) throws SQLException {

        statement.setString(1, game.getTitle());
        statement.setString(2, game.getDeveloper());
        statement.setString(3, game.getGenre());
        statement.setDouble(4, game.getPrice());
        statement.setBoolean(5, game.isMultiplayer());
        statement.setBoolean(6, game.isOwned());

        if (game instanceof PCGame) {

            PCGame pcGame = (PCGame) game;

            statement.setString(7, "PC");
            statement.setString(8, pcGame.getOperatingSystem());
            statement.setDouble(9, pcGame.getStorageGB());

            statement.setNull(10, Types.VARCHAR);
            statement.setNull(11, Types.INTEGER);

        } else if (game instanceof ConsoleGame) {

            ConsoleGame consoleGame = (ConsoleGame) game;

            statement.setString(7, "Console");

            statement.setNull(8, Types.VARCHAR);
            statement.setNull(9, Types.REAL);

            statement.setString(10, consoleGame.getConsole());
            statement.setBoolean(11, consoleGame.isPhysicalCopy());

        } else {
            throw new IllegalArgumentException(
                    "Unsupported game type.");
        }
    }

    /**
     * Reconstructs a game object from a database record.
     *
     * @param result the current database record
     * @return a PCGame or ConsoleGame object
     * @throws SQLException if reading the record fails
     */
    private GameTitle createGameFromResult(ResultSet result)
            throws SQLException {

        int id = result.getInt("id");
        String title = result.getString("title");
        String developer = result.getString("developer");
        String genre = result.getString("genre");
        double price = result.getDouble("price");
        boolean multiplayer = result.getBoolean("multiplayer");
        boolean owned = result.getBoolean("owned");
        String gameType = result.getString("game_type");

        if ("PC".equals(gameType)) {

            return new PCGame(
                    id,
                    title,
                    developer,
                    genre,
                    price,
                    multiplayer,
                    owned,
                    result.getString("operating_system"),
                    result.getDouble("storage_gb")
            );

        } else if ("Console".equals(gameType)) {

            return new ConsoleGame(
                    id,
                    title,
                    developer,
                    genre,
                    price,
                    multiplayer,
                    owned,
                    result.getString("console"),
                    result.getBoolean("physical_copy")
            );

        } else {
            throw new SQLException(
                    "Unknown game type: " + gameType);
        }
    }
}
