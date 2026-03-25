package dao;

import db.DatabaseConnection;
import model.JobOffer;

import java.sql.*;
import java.util.ArrayList;

public class JobOfferDAO {

    /** Save a new job offer */
    public boolean save(JobOffer offer) {
        String sql = "INSERT INTO job_offers (user_id, title, description) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, offer.getUserId());
            stmt.setString(2, offer.getTitle());
            stmt.setString(3, offer.getDescription());

            int affected = stmt.executeUpdate();
            if (affected > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) {
                    offer.setId(keys.getInt(1));
                }
                return true;
            }

        } catch (SQLException e) {
            System.err.println("[JobOfferDAO] Error saving job offer: " + e.getMessage());
        }

        return false;
    }

    /** Update an existing job offer */
    public boolean update(JobOffer offer) {
        String sql = "UPDATE job_offers SET title = ?, description = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, offer.getTitle());
            stmt.setString(2, offer.getDescription());
            stmt.setInt(3, offer.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[JobOfferDAO] Error updating job offer: " + e.getMessage());
        }

        return false;
    }

    /** Delete a job offer by ID */
    public boolean delete(int offerId) {
        String sql = "DELETE FROM job_offers WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, offerId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[JobOfferDAO] Error deleting job offer: " + e.getMessage());
        }

        return false;
    }

    /** Get all job offers */
    public JobOffer[] getAllJobOffers() {
        String sql = "SELECT * FROM job_offers";
        ArrayList<JobOffer> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToJobOffer(rs));
            }

        } catch (SQLException e) {
            System.err.println("[JobOfferDAO] Error fetching all job offers: " + e.getMessage());
        }

        return list.toArray(new JobOffer[0]);
    }

    /** Get job offers by user ID */
    public JobOffer[] getJobOffersByUser(int userId) {
        String sql = "SELECT * FROM job_offers WHERE user_id = ?";
        ArrayList<JobOffer> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToJobOffer(rs));
            }

        } catch (SQLException e) {
            System.err.println("[JobOfferDAO] Error fetching job offers by user: " + e.getMessage());
        }

        return list.toArray(new JobOffer[0]);
    }

    /** Map a ResultSet row to a JobOffer object */
    private JobOffer mapResultSetToJobOffer(ResultSet rs) throws SQLException {
        return new JobOffer(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("created_at")
        );
    }
}