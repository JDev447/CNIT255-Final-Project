/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Represents a console game in the digital storefront and library.
 * Inherits shared game properties from GameTitle.
 */
public class ConsoleGame extends GameTitle {

    private String console;
    private boolean physicalCopy;

    /**
     * Default constructor.
     */
    public ConsoleGame() {
        super();
        this.console = "Unknown";
        this.physicalCopy = false;
    }

    /**
     * Constructor for a new console game without a database ID.
     */
    public ConsoleGame(String title, String developer,
            String genre, double price,
            boolean multiplayer, boolean owned,
            String console, boolean physicalCopy) {

        super(title, developer, genre, price,
                multiplayer, owned);

        setConsole(console);
        setPhysicalCopy(physicalCopy);
    }

    /**
     * Constructor for an existing console game with a database ID.
     */
    public ConsoleGame(int id, String title, String developer,
            String genre, double price,
            boolean multiplayer, boolean owned,
            String console, boolean physicalCopy) {

        super(id, title, developer, genre, price,
                multiplayer, owned);

        setConsole(console);
        setPhysicalCopy(physicalCopy);
    }

    /** Returns the console platform. */
    public String getConsole() {
        return console;
    }

    /** Sets the console platform. */
    public void setConsole(String console) {
        if (console == null || console.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Console cannot be empty.");
        }
        this.console = console;
    }

    /** Returns whether a physical copy is available. */
    public boolean isPhysicalCopy() {
        return physicalCopy;
    }

    /** Sets physical copy availability. */
    public void setPhysicalCopy(boolean physicalCopy) {
        this.physicalCopy = physicalCopy;
    }

    /**
     * Returns console-specific platform information.
     */
    @Override
    public String getPlatformDetails() {
        return console + " - "
                + (physicalCopy ? "Physical and Digital" : "Digital Only");
    }

    /**
     * Returns a string representation of the console game.
     */
    @Override
    public String toString() {
        return super.toString() + " - " + getPlatformDetails();
    }
}