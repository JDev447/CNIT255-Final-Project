/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Represents a PC game in the digital storefront and library.
 * Inherits shared game properties from GameTitle.
 */
public class PCGame extends GameTitle {

    private String operatingSystem;
    private double storageGB;

    /**
     * Default constructor.
     */
    public PCGame() {
        super();
        this.operatingSystem = "Windows";
        this.storageGB = 0.0;
    }

    /**
     * Constructor for a new PC game without a database ID.
     */
    public PCGame(String title, String developer,
            String genre, double price,
            boolean multiplayer, boolean owned,
            String operatingSystem, double storageGB) {

        super(title, developer, genre, price,
                multiplayer, owned);

        setOperatingSystem(operatingSystem);
        setStorageGB(storageGB);
    }

    /**
     * Constructor for an existing PC game with a database ID.
     */
    public PCGame(int id, String title, String developer,
            String genre, double price,
            boolean multiplayer, boolean owned,
            String operatingSystem, double storageGB) {

        super(id, title, developer, genre, price,
                multiplayer, owned);

        setOperatingSystem(operatingSystem);
        setStorageGB(storageGB);
    }

    /** Returns the supported operating system. */
    public String getOperatingSystem() {
        return operatingSystem;
    }

    /** Sets the supported operating system. */
    public void setOperatingSystem(String operatingSystem) {
        if (operatingSystem == null
                || operatingSystem.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Operating system cannot be empty.");
        }
        this.operatingSystem = operatingSystem;
    }

    /** Returns the required storage in gigabytes. */
    public double getStorageGB() {
        return storageGB;
    }

    /** Sets the required storage in gigabytes. */
    public void setStorageGB(double storageGB) {
        if (storageGB < 0 || !Double.isFinite(storageGB)) {
            throw new IllegalArgumentException(
                    "Storage must be a valid non-negative number.");
        }
        this.storageGB = storageGB;
    }

    /**
     * Returns PC-specific platform information.
     */
    @Override
    public String getPlatformDetails() {
        return "PC - " + operatingSystem + " - "
                + storageGB + " GB";
    }

    /**
     * Returns a string representation of the PC game.
     */
    @Override
    public String toString() {
        return super.toString() + " - " + getPlatformDetails();
    }
}
