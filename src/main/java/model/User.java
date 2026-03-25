package model;

/**
 * Represents a registered user in the CvCreator application.
 * Maps directly to the 'users' table in the database.
 */
public class User {

    private int id;
    private String username;
    private String email;
    private String password;   // Stored as hashed value — never plain text
    private Role role;
    private String createdAt;

    // --- Constructors ---

    /**
     * Full constructor — used when loading a user from the database.
     */
    public User(int id, String username, String email, String password, Role role, String createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.createdAt = createdAt;
    }

    /**
     * Registration constructor — used when creating a new user.
     * ID and createdAt are assigned by the database.
     */
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = Role.USER; // Default role for new registrations
    }

    // --- Getters ---

    public int getId()          { return id; }
    public String getUsername() { return username; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }
    public Role getRole()       { return role; }
    public String getCreatedAt(){ return createdAt; }

    // --- Setters ---

    public void setId(int id)               { this.id = id; }
    public void setUsername(String username){ this.username = username; }
    public void setEmail(String email)      { this.email = email; }
    public void setPassword(String password){ this.password = password; }
    public void setRole(Role role)          { this.role = role; }
    public void setCreatedAt(String createdAt){ this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "', email='" + email + "', role=" + role + "}";
    }
}