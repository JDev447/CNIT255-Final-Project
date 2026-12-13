/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import gamelibrary.GameLibrary;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.ConsoleGame;
import model.GameTitle;
import model.PCGame;

/** Displays the library table and game form, and forwards user actions to the controller. */
public class GameView extends javax.swing.JFrame {

    private final JTextField title = new JTextField(16);
    private final JTextField developer = new JTextField(16);
    private final JTextField genre = new JTextField(16);
    private final JTextField price = new JTextField(8);
    private final JComboBox<String> type = new JComboBox<>(new String[]{"PC", "Console"});
    private final JLabel platformLabel = new JLabel();
    private final JTextField platform = new JTextField(16);
    private final JLabel storageLabel = new JLabel("Storage (GB)");
    private final JTextField storage = new JTextField(8);
    private final JCheckBox physical = new JCheckBox("Physical copy");
    private final JCheckBox multiplayer = new JCheckBox("Multiplayer");
    private final JCheckBox owned = new JCheckBox("Owned");
    private final JButton add = new JButton("Add");
    private final JButton update = new JButton("Update");
    private final JButton delete = new JButton("Delete");
    private final JButton clear = new JButton("Clear");
    private final JLabel status = new JLabel(" ");
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Title", "Developer", "Genre", "Price ($)", "Platform", "Owned"}, 0) {
        /**
         * Keeps table cells read-only so edits go through the form.
         *
         * @param row model row index
         * @param column model column index
         * @return always {@code false}
         */
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }

        /**
         * Returns the type used to render and sort a table column.
         *
         * @param column model column index
         * @return class of values stored in the column
         */
        @Override
        public Class<?> getColumnClass(int column) {
            if (column == 3) {
                return Double.class;
            }
            return column == 5 ? Boolean.class : String.class;
        }
    };
    private final JTable table = new JTable(tableModel);

    /** Creates the library window and its input and display controls. */
    public GameView() {
        initComponents();
        buildLibraryLayout();
    }

    // Keep custom controls outside the code managed by NetBeans' Form Editor.
    private void buildLibraryLayout() {
        setTitle("Indie Game Library");
        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        JPanel form = new JPanel(new GridLayout(0, 4, 8, 6));
        addField(form, new JLabel("Title"), title);
        addField(form, new JLabel("Developer"), developer);
        addField(form, new JLabel("Genre"), genre);
        addField(form, new JLabel("Price ($)"), price);
        addField(form, new JLabel("Game type"), type);
        addField(form, platformLabel, platform);
        addField(form, storageLabel, storage);
        form.add(physical);
        form.add(multiplayer);
        form.add(owned);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEADING, 6, 0));
        actions.add(add);
        actions.add(update);
        actions.add(delete);
        actions.add(clear);

        JPanel controls = new JPanel(new BorderLayout(0, 8));
        controls.add(form, BorderLayout.CENTER);
        controls.add(actions, BorderLayout.SOUTH);

        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(4).setPreferredWidth(185);
        table.setPreferredScrollableViewportSize(new Dimension(740, 235));
        content.add(controls, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(status, BorderLayout.SOUTH);

        type.addActionListener(event -> updatePlatformFields());
        updatePlatformFields();
        setSelectionActionsEnabled(false);
        setContentPane(content);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    private void addField(JPanel form, JLabel label, JComponent field) {
        label.setLabelFor(field);
        form.add(label);
        form.add(field);
    }

    private void updatePlatformFields() {
        boolean pc = type.getSelectedIndex() == 0;
        platformLabel.setText(pc ? "Operating system" : "Console");
        storageLabel.setEnabled(pc);
        storage.setEnabled(pc);
        physical.setEnabled(!pc);
    }

    /**
     * Captures the current form values before the controller validates them.
     *
     * @param title game title
     * @param developer game developer
     * @param genre game genre
     * @param price price as entered
     * @param pc whether the selected type is PC rather than console
     * @param platform operating system or console name
     * @param storage PC storage requirement as entered
     * @param multiplayer whether the game supports multiplayer
     * @param owned whether the game is marked as owned
     * @param physicalCopy whether the console game has a physical copy
     */
    public record GameInput(String title, String developer, String genre, String price,
            boolean pc, String platform, String storage, boolean multiplayer,
            boolean owned, boolean physicalCopy) { }

    /**
     * Collects text and selections from the form.
     *
     * @return unvalidated form values for the controller
     */
    public GameInput getGameInput() {
        return new GameInput(title.getText().trim(), developer.getText().trim(),
                genre.getText().trim(), price.getText().trim(), type.getSelectedIndex() == 0,
                platform.getText().trim(), storage.getText().trim(), multiplayer.isSelected(),
                owned.isSelected(), physical.isSelected());
    }

    /**
     * Replaces the displayed rows with the supplied games.
     *
     * @param games games in table model order
     */
    public void showGames(List<GameTitle> games) {
        table.clearSelection();
        tableModel.setRowCount(0);
        for (GameTitle game : games) {
            tableModel.addRow(new Object[]{game.getTitle(), game.getDeveloper(),
                game.getGenre(), game.getPrice(), game.getPlatformDetails(), game.isOwned()});
        }
    }

    /**
     * Fills the form with a selected game, including its platform-specific fields.
     *
     * @param game game whose details should be displayed
     */
    public void showGame(GameTitle game) {
        title.setText(game.getTitle());
        developer.setText(game.getDeveloper());
        genre.setText(game.getGenre());
        price.setText(Double.toString(game.getPrice()));
        multiplayer.setSelected(game.isMultiplayer());
        owned.setSelected(game.isOwned());

        if (game instanceof PCGame pc) {
            type.setSelectedIndex(0);
            platform.setText(pc.getOperatingSystem());
            storage.setText(Double.toString(pc.getStorageGB()));
            physical.setSelected(false);
        } else if (game instanceof ConsoleGame console) {
            type.setSelectedIndex(1);
            platform.setText(console.getConsole());
            storage.setText("");
            physical.setSelected(console.isPhysicalCopy());
        }
    }

    /** Clears the selected row and restores the default form values. */
    public void clearForm() {
        table.clearSelection();
        title.setText("");
        developer.setText("");
        genre.setText("");
        price.setText("");
        type.setSelectedIndex(0);
        platform.setText("");
        storage.setText("");
        multiplayer.setSelected(false);
        owned.setSelected(false);
        physical.setSelected(false);
        title.requestFocusInWindow();
    }

    /**
     * Finds the selected row in model order even after sorting.
     *
     * @return selected model row index, or {@code -1} if none is selected
     */
    public int getSelectedGameRow() {
        int row = table.getSelectedRow();
        return row < 0 ? -1 : table.convertRowIndexToModel(row);
    }

    /**
     * Enables or disables actions that require a selected game.
     *
     * @param enabled whether Update and Delete should be enabled
     */
    public void setSelectionActionsEnabled(boolean enabled) {
        update.setEnabled(enabled);
        delete.setEnabled(enabled);
    }

    /**
     * Registers a callback for settled table selection changes.
     *
     * @param action callback to run when selection changes
     */
    public void onSelection(Runnable action) {
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                action.run();
            }
        });
    }

    /**
     * Registers a callback for the Add button.
     *
     * @param action callback to run when Add is pressed
     */
    public void onAdd(Runnable action) {
        add.addActionListener(event -> action.run());
    }

    /**
     * Registers a callback for the Update button.
     *
     * @param action callback to run when Update is pressed
     */
    public void onUpdate(Runnable action) {
        update.addActionListener(event -> action.run());
    }

    /**
     * Registers a callback for the Delete button.
     *
     * @param action callback to run when Delete is pressed
     */
    public void onDelete(Runnable action) {
        delete.addActionListener(event -> action.run());
    }

    /**
     * Registers a callback for the Clear button.
     *
     * @param action callback to run when Clear is pressed
     */
    public void onClear(Runnable action) {
        clear.addActionListener(event -> action.run());
    }

    /**
     * Asks the user whether to delete the selected game.
     *
     * @param gameTitle title to show in the confirmation
     * @return {@code true} only if the user confirms
     */
    public boolean confirmDelete(String gameTitle) {
        return JOptionPane.showConfirmDialog(this, "Delete " + gameTitle + "?",
                "Delete game", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    /**
     * Updates the status message below the table.
     *
     * @param message new status text
     */
    public void setStatus(String message) {
        status.setText(message);
    }

    /**
     * Shows an error without closing the library window.
     *
     * @param message explanation to display
     */
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Game Library", JOptionPane.ERROR_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Delegates to the main application launcher.
     *
     * @param args command-line arguments forwarded to the application
     */
    public static void main(String[] args) {
        GameLibrary.main(args);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
