package dao;

import db.DatabaseConnection;
import model.CV;

import java.sql.*;
import java.util.ArrayList;

public class CVDAO {

    /** Save a new CV */
    public boolean save(CV cv) {
        String sql = "INSERT INTO cvs (user_id, title, content) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, cv.getUserId());
            stmt.setString(2, cv.getTitle());
            stmt.setString(3, cv.getContent());

            int affected = stmt.executeUpdate();

            if (affected > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) {
                    cv.setId(keys.getInt(1));
                }
                return true;
            }

        } catch (SQLException e) {
            System.err.println("[CVDAO] Error saving CV: " + e.getMessage());
        }

        return false;
    }

    /** Update an existing CV */
    public boolean update(CV cv) {
        String sql = "UPDATE cvs SET title = ?, content = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cv.getTitle());
            stmt.setString(2, cv.getContent());
            stmt.setInt(3, cv.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[CVDAO] Error updating CV: " + e.getMessage());
        }

        return false;
    }

    /** Delete a CV by ID */
    public boolean delete(int cvId) {
        String sql = "DELETE FROM cvs WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cvId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[CVDAO] Error deleting CV: " + e.getMessage());
        }

        return false;
    }

    /** Get all CVs */
    public CV[] getAllCVs() {
        String sql = "SELECT * FROM cvs";
        ArrayList<CV> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToCV(rs));
            }

        } catch (SQLException e) {
            System.err.println("[CVDAO] Error fetching all CVs: " + e.getMessage());
        }

        return list.toArray(new CV[0]);
    }

    /** Get CVs by user ID */
    public CV[] getCVsByUser(int userId) {
        String sql = "SELECT * FROM cvs WHERE user_id = ?";
        ArrayList<CV> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToCV(rs));
            }

        } catch (SQLException e) {
            System.err.println("[CVDAO] Error fetching CVs by user: " + e.getMessage());
        }

        return list.toArray(new CV[0]);
    }

    /** Map a ResultSet row to a CV object */
    private CV mapResultSetToCV(ResultSet rs) throws SQLException {
        return new CV(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getString("title"),
                rs.getString("content"),
                rs.getString("created_at")
        );
    }
}