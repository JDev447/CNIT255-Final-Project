package controller;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import model.ConsoleGame;
import model.GameRepository;
import model.GameTitle;
import model.PCGame;
import view.GameView;

/** Coordinates user actions, validation, and updates to the SQLite-backed game library. */
public class GameController {

    private final GameRepository repository;
    private final GameView view;
    private List<GameTitle> games = Collections.emptyList();

    /**
     * Connects the form actions to the repository and loads the saved games.
     *
     * @param repository source of saved games and destination for changes
     * @param view window that provides form input and displays results
     */
    public GameController(GameRepository repository, GameView view) {
        this.repository = repository;
        this.view = view;
        view.onAdd(() -> save(false));
        view.onUpdate(() -> save(true));
        view.onDelete(this::delete);
        view.onClear(this::clear);
        view.onSelection(this::selectGame);
        reload("Library loaded");
    }

    private boolean reload(String message) {
        try {
            games = repository.getAllGames();
            view.showGames(games);
            view.setStatus(message + " | " + games.size() + " game(s)");
            return true;
        } catch (SQLException | IllegalArgumentException ex) {
            view.showError("Could not load games: " + ex.getMessage());
            return false;
        }
    }

    private void selectGame() {
        GameTitle game = selectedGame();
        view.setSelectionActionsEnabled(game != null);
        if (game != null) {
            view.showGame(game);
        }
    }

    private GameTitle selectedGame() {
        int row = view.getSelectedGameRow();
        return row >= 0 && row < games.size() ? games.get(row) : null;
    }

    private void save(boolean update) {
        GameTitle selected = selectedGame();
        if (update && selected == null) {
            return;
        }
        GameView.GameInput input = view.getGameInput();
        try {
            double price = parseNumber(input.price(), "Price");
            int id = update ? selected.getId() : 0;
            GameTitle game;
            if (input.pc()) {
                double storage = parseNumber(input.storage(), "Storage");
                game = new PCGame(id, input.title(), input.developer(), input.genre(),
                        price, input.multiplayer(), input.owned(), input.platform(), storage);
            } else {
                game = new ConsoleGame(id, input.title(), input.developer(), input.genre(),
                        price, input.multiplayer(), input.owned(), input.platform(),
                        input.physicalCopy());
            }

            if (update) {
                repository.updateGame(game);
            } else {
                repository.addGame(game);
            }
            if (reload(update ? "Game updated" : "Game added")) {
                clear();
            }
        } catch (SQLException ex) {
            view.showError("Could not save the game: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            view.showError(ex.getMessage());
        }
    }

    private void delete() {
        GameTitle game = selectedGame();
        if (game == null || !view.confirmDelete(game.getTitle())) {
            return;
        }
        try {
            repository.deleteGame(game.getId());
            if (reload("Game deleted")) {
                clear();
            }
        } catch (SQLException ex) {
            view.showError("Could not delete the game: " + ex.getMessage());
        }
    }

    private void clear() {
        view.clearForm();
        view.setSelectionActionsEnabled(false);
    }

    private double parseNumber(String value, String label) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(label + " must be a valid number.");
        }
    }
}
