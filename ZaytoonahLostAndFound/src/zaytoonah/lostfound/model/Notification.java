package zaytoonah.lostfound.model;

public class Notification {
    private int id;
    private int userId;
    private String message;
    private String dateTime;
    private boolean read;

    public Notification(int id, int userId, String message, String dateTime, boolean read) {
        this.id = id;
        this.userId = userId;
        this.message = message;
        this.dateTime = dateTime;
        this.read = read;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getMessage() { return message; }
    public String getDateTime() { return dateTime; }
    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }
}
