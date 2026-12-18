package zaytoonah.lostfound.model;

public class Claim {
    private int id;
    private int itemId;
    private String itemTitle;
    private int claimantId;
    private String claimantName;
    private String description;
    private String proof;
    private String status;
    private String adminNote;
    private String createdDate;
    private String updatedDate;

    public Claim(int id, int itemId, String itemTitle, int claimantId, String claimantName,
                 String description, String proof, String status, String adminNote,
                 String createdDate, String updatedDate) {
        this.id = id;
        this.itemId = itemId;
        this.itemTitle = itemTitle;
        this.claimantId = claimantId;
        this.claimantName = claimantName;
        this.description = description;
        this.proof = proof;
        this.status = status;
        this.adminNote = adminNote;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public int getItemId() { return itemId; }
    public String getItemTitle() { return itemTitle; }
    public int getClaimantId() { return claimantId; }
    public String getClaimantName() { return claimantName; }
    public String getDescription() { return description; }
    public String getProof() { return proof; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAdminNote() { return adminNote; }
    public void setAdminNote(String adminNote) { this.adminNote = adminNote; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(String updatedDate) { this.updatedDate = updatedDate; }
}
