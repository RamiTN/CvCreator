package service;

import dao.UserDAO;
import model.User;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class AuthService {

    private UserDAO userDAO;

    public AuthService() {
        userDAO = new UserDAO();
    }

    // Hash password with SHA-256
    public String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encoded = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : encoded) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("[AuthService] SHA-256 not supported", e);
        }
    }

    // Register a new user
    public boolean register(User user) {
        // Hash password before saving
        user.setPassword(hashPassword(user.getPassword()));
        return userDAO.createUser(user);
    }

    // Login validation
    public User login(String identifier, String password) {
        for (User u : userDAO.getAllUsers()) {
            if ((u.getUsername().equals(identifier) || u.getEmail().equals(identifier)) && u.getPassword().equals(hashPassword(password))) {
                System.out.println("[AuthService] Login successful: " + u.getUsername());
                return u;
            }
        }
        System.out.println("[AuthService] Login failed for: " + identifier);
        return null;
    }
}