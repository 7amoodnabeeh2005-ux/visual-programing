package zaytoonah.lostfound.model;

public class Item {
    private int id;
    private String title;
    private String description;
    private String type;
    private String category;
    private String location;
    private String date;
    private String photoPath;
    private String status;
    private int reportedByUserId;
    private String reportedByName;

    public Item(int id, String title, String description, String type, String category,
                String location, String date, String photoPath, String status,
                int reportedByUserId, String reportedByName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.type = type;
        this.category = category;
        this.location = location;
        this.date = date;
        this.photoPath = photoPath;
        this.status = status;
        this.reportedByUserId = reportedByUserId;
        this.reportedByName = reportedByName;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getType() { return type; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public String getDate() { return date; }
    public String getPhotoPath() { return photoPath; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getReportedByUserId() { return reportedByUserId; }
    public String getReportedByName() { return reportedByName; }
}
