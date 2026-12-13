/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gamelibrary;

import controller.GameController;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import model.DatabaseManager;
import model.GameRepository;
import model.GameTitle;
import model.PCGame;
import view.GameView;

/** Starts the game library and connects its model, view, and controller. */
public class GameLibrary {

    /**
     * Initializes the database and normally opens the Swing window.
     *
     * @param args pass {@code --console} as the first argument to print stored games without opening the window
     */
    public static void main(String[] args) {
        boolean consoleOnly = args.length > 0 && "--console".equals(args[0]);
        Path database = Path.of(DatabaseManager.DATABASE_FILENAME);
        GameRepository repository = new GameRepository();

        try {
            boolean firstRun = Files.notExists(database);
            DatabaseManager.initializeDatabase();

            // Only seed a new database so restarts don't duplicate or restore a deleted game.
            if (firstRun && repository.getAllGames().isEmpty()) {
                repository.addGame(new PCGame("Outer Wilds", "Mobius Digital",
                        "Adventure", 24.99, false, true, "Windows", 8.0));
            }

            System.out.println("SQLite database: " + database.toAbsolutePath());
            System.out.println("Games in database:");
            for (GameTitle game : repository.getAllGames()) {
                System.out.println("  #" + game.getId() + " " + game);
            }
        } catch (SQLException ex) {
            System.err.println("Could not open the game library: " + ex.getMessage());
            if (!consoleOnly) {
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(null,
                        "Could not open the game library: " + ex.getMessage(),
                        "Database error", JOptionPane.ERROR_MESSAGE));
            }
            return;
        }

        if (!consoleOnly) {
            SwingUtilities.invokeLater(() -> {
                GameView view = new GameView();
                new GameController(repository, view);
                view.setVisible(true);
            });
        }
    }
}
