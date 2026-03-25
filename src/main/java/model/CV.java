package model;

public class CV {

    private int id;
    private int userId;         // Owner of the CV
    private String title;
    private String content;     // CV details, could be JSON or plain text
    private String createdAt;   // Timestamp as String, database can fill it automatically

    // Constructor without id (for new CVs)
    public CV(int userId, String title, String content) {
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.createdAt = null; // Database will generate
    }

    // Constructor with all fields
    public CV(int id, int userId, String title, String content, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public Profile toProfile() {
        return new Profile(userId, "User " + userId, "N/A", "N/A", content);
    }
}