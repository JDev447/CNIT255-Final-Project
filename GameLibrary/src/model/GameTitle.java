/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Abstract base class representing a video game
 * in the digital storefront and library.
 */
public abstract class GameTitle {

    private int id;
    private String title;
    private String developer;
    private String genre;
    private double price;
    private boolean multiplayer;
    private boolean owned;

    /**
     * Default constructor.
     */
    public GameTitle() {
        this(0, "Untitled", "Unknown", "Unknown",
                0.0, false, false);
    }

    /**
     * Constructor for a new game without a database ID.
     */
    public GameTitle(String title, String developer,
            String genre, double price,
            boolean multiplayer, boolean owned) {

        this(0, title, developer, genre, price,
                multiplayer, owned);
    }

    /**
     * Constructor for an existing game with a database ID.
     */
    public GameTitle(int id, String title, String developer,
            String genre, double price,
            boolean multiplayer, boolean owned) {

        setId(id);
        setTitle(title);
        setDeveloper(developer);
        setGenre(genre);
        setPrice(price);
        setMultiplayer(multiplayer);
        setOwned(owned);
    }

    /** Returns the database ID. */
    public int getId() {
        return id;
    }

    /** Sets the database ID. */
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException(
                    "ID cannot be negative.");
        }
        this.id = id;
    }

    /** Returns the game title. */
    public String getTitle() {
        return title;
    }

    /** Sets the game title. */
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Title cannot be empty.");
        }
        this.title = title;
    }

    /** Returns the developer. */
    public String getDeveloper() {
        return developer;
    }

    /** Sets the developer. */
    public void setDeveloper(String developer) {
        if (developer == null || developer.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Developer cannot be empty.");
        }
        this.developer = developer;
    }

    /** Returns the game genre. */
    public String getGenre() {
        return genre;
    }

    /** Sets the game genre. */
    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Genre cannot be empty.");
        }
        this.genre = genre;
    }

    /** Returns the retail price. */
    public double getPrice() {
        return price;
    }

    /** Sets the retail price. */
    public void setPrice(double price) {
        if (price < 0 || !Double.isFinite(price)) {
            throw new IllegalArgumentException(
                    "Price must be a valid non-negative number.");
        }
        this.price = price;
    }

    /** Returns whether multiplayer is supported. */
    public boolean isMultiplayer() {
        return multiplayer;
    }

    /** Sets multiplayer support. */
    public void setMultiplayer(boolean multiplayer) {
        this.multiplayer = multiplayer;
    }

    /** Returns whether the game is owned. */
    public boolean isOwned() {
        return owned;
    }

    /** Sets the game's ownership status. */
    public void setOwned(boolean owned) {
        this.owned = owned;
    }

    /**
     * Returns platform-specific information about the game.
     */
    public abstract String getPlatformDetails();

    /**
     * Returns a string representation of the game.
     */
    @Override
    public String toString() {
        return title + " - " + developer + " - $"
                + String.format("%.2f", price);
    }
}
