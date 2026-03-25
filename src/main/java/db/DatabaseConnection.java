package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Singleton class responsible for managing the SQLite database connection.
 * Ensures a single shared connection is used throughout the application.
 */
public class DatabaseConnection {

    private static final String DB_URL = "jdbc:sqlite:cvcreator.db";

    // The single shared connection instance
    private static Connection connection;

    // Private constructor — no instantiation allowed
    private DatabaseConnection() {}

    /**
     * Returns the shared SQLite connection.
     * Creates it if it doesn't exist yet, then initializes the schema.
     *
     * @return the active Connection instance
     * @throws SQLException if the connection cannot be established
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL);

            // Enable foreign key constraints (disabled by default in SQLite)
            try (Statement stmt = connection.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON;");
            }

            initializeSchema();
        }
        return connection;
    }

    /**
     * Closes the shared connection.
     * Should be called when the application shuts down.
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println("[DB] Error closing connection: " + e.getMessage());
            }
        }
    }

    /**
     * Creates all necessary tables if they don't already exist.
     * This is the single source of truth for the database schema.
     */
    private static void initializeSchema() throws SQLException {
        try (Statement stmt = connection.createStatement()) {

            // --- Users table ---
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    username    TEXT NOT NULL UNIQUE,
                    email       TEXT NOT NULL UNIQUE,
                    password    TEXT NOT NULL,
                    role        TEXT NOT NULL DEFAULT 'USER',
                    created_at  TEXT NOT NULL DEFAULT (datetime('now'))
                );
            """);

            // --- Profiles table ---
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS profiles (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id     INTEGER NOT NULL UNIQUE,
                    full_name   TEXT,
                    phone       TEXT,
                    address     TEXT,
                    linkedin    TEXT,
                    github      TEXT,
                    summary     TEXT,
                    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
                );
            """);

            // --- CVs table ---
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS cvs (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id     INTEGER NOT NULL,
                    title       TEXT NOT NULL,
                    content     TEXT,
                    template    TEXT DEFAULT 'DEFAULT',
                    created_at  TEXT NOT NULL DEFAULT (datetime('now')),
                    updated_at  TEXT NOT NULL DEFAULT (datetime('now')),
                    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
                );
            """);

            // --- Job Offers table ---
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS job_offers (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    title       TEXT NOT NULL,
                    company     TEXT NOT NULL,
                    description TEXT,
                    location    TEXT,
                    url         TEXT,
                    posted_at   TEXT
                );
            """);

            System.out.println("[DB] Schema initialized successfully.");
        }
    }
}