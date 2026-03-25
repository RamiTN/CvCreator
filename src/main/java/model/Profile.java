package model;

public class Profile {

    private int id;
    private int userId;        // Reference to the User
    private String fullName;
    private String phone;
    private String address;
    private String bio;        // Short description or summary
    private String createdAt;  // Timestamp from DB

    // Constructor without id (for new profiles)
    public Profile(int userId, String fullName, String phone, String address, String bio) {
        this.userId = userId;
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
        this.bio = bio;
        this.createdAt = null; // DB will fill automatically
    }

    // Constructor with all fields
    public Profile(int id, int userId, String fullName, String phone, String address, String bio, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
        this.bio = bio;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

}