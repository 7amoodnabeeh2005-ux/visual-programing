package zaytoonah.lostfound.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String passwordHash;
    private String role;
    private boolean active;

    public User(int id, String name, String email, String passwordHash, String role, boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.active = active;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public String getRole() { return role; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
