package service;

import dao.CVDAO;
import model.CV;

public class CvService {

    private CVDAO cvDAO = new CVDAO();

    /** Create a new CV */
    public boolean createCV(CV cv) {
        return cvDAO.save(cv);
    }

    /** Update an existing CV */
    public boolean updateCV(CV cv) {
        return cvDAO.update(cv);
    }

    /** Delete a CV by its ID */
    public boolean deleteCV(int cvId) {
        return cvDAO.delete(cvId);
    }

    /** Fetch all CVs (admin use) */
    public CV[] getAllCVs() {
        return cvDAO.getAllCVs();
    }

    /** Fetch CVs for a specific user */
    public CV[] getCVsByUser(int userId) {
        return cvDAO.getCVsByUser(userId);
    }
}