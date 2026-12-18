package zaytoonah.lostfound.model;

public class StatusHistory {
    private int id;
    private int itemId;
    private String itemTitle;
    private String oldStatus;
    private String newStatus;
    private String changedBy;
    private String dateTime;

    public StatusHistory(int id, int itemId, String itemTitle, String oldStatus,
                         String newStatus, String changedBy, String dateTime) {
        this.id = id;
        this.itemId = itemId;
        this.itemTitle = itemTitle;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changedBy = changedBy;
        this.dateTime = dateTime;
    }

    public int getId() { return id; }
    public int getItemId() { return itemId; }
    public String getItemTitle() { return itemTitle; }
    public String getOldStatus() { return oldStatus; }
    public String getNewStatus() { return newStatus; }
    public String getChangedBy() { return changedBy; }
    public String getDateTime() { return dateTime; }
}
