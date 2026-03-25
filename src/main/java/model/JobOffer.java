package model;

public class JobOffer {

    private int id;
    private int userId;        // The user who posted the job
    private String title;
    private String description;
    private String createdAt;  // Timestamp from DB

    // Constructor without id (for new job offers)
    public JobOffer(int userId, String title, String description) {
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.createdAt = null; // DB will fill automatically
    }

    // Constructor with all fields
    public JobOffer(int id, int userId, String title, String description, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}