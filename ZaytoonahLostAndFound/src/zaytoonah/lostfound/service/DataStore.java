package zaytoonah.lostfound.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import zaytoonah.lostfound.model.Category;
import zaytoonah.lostfound.model.Claim;
import zaytoonah.lostfound.model.Item;
import zaytoonah.lostfound.model.Notification;
import zaytoonah.lostfound.model.StatusHistory;
import zaytoonah.lostfound.model.User;

public class DataStore {
    private static DataStore instance;
    private final List<User> users = new ArrayList<User>();
    private final List<Category> categories = new ArrayList<Category>();
    private final List<Item> items = new ArrayList<Item>();
    private final List<Claim> claims = new ArrayList<Claim>();
    private final List<StatusHistory> statusHistory = new ArrayList<StatusHistory>();
    private final List<Notification> notifications = new ArrayList<Notification>();

    private int nextUserId = 1;
    private int nextCategoryId = 1;
    private int nextItemId = 1;
    private int nextClaimId = 1;
    private int nextHistoryId = 1;
    private int nextNotificationId = 1;
    private User currentUser;

    private DataStore() {
        seedData();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    public static String hashPassword(String plain) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(plain.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < digest.length; i++) {
                sb.append(String.format("%02x", digest[i]));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return plain;
        }
    }

    public static String nowDateTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
    }

    public static String todayDate() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    private void seedData() {
        User admin = new User(nextUserId++, "Admin User", "admin@zuj.edu.jo", hashPassword("admin123"), "Admin", true);
        User student1 = new User(nextUserId++, "Ahmad Ali", "ahmad@zuj.edu.jo", hashPassword("123456"), "Student", true);
        User staff1 = new User(nextUserId++, "Sara Hassan", "sara@zuj.edu.jo", hashPassword("123456"), "Staff", true);
        users.add(admin);
        users.add(student1);
        users.add(staff1);

        categories.add(new Category(nextCategoryId++, "Wallets", true));
        categories.add(new Category(nextCategoryId++, "Bags", true));
        categories.add(new Category(nextCategoryId++, "Keys", true));
        categories.add(new Category(nextCategoryId++, "Electronics", true));
        categories.add(new Category(nextCategoryId++, "Documents", true));

        Item i1 = new Item(nextItemId++, "Black wallet", "Leather wallet containing university ID card.", "Lost", "Wallets", "Library", "2026-11-10", "", "Reported", student1.getId(), student1.getName());
        Item i2 = new Item(nextItemId++, "Blue backpack", "Navy blue backpack with notebooks inside.", "Found", "Bags", "Cafeteria", "2026-11-12", "", "Under Claim", staff1.getId(), staff1.getName());
        Item i3 = new Item(nextItemId++, "Car keys", "Toyota key fob on a black lanyard.", "Found", "Keys", "Gate 2", "2026-11-14", "", "Reported", staff1.getId(), staff1.getName());
        Item i4 = new Item(nextItemId++, "iPhone 13", "Black iPhone 13 in a clear case.", "Lost", "Electronics", "Lab IT-3", "2026-11-15", "", "Claimed", student1.getId(), student1.getName());
        items.add(i1);
        items.add(i2);
        items.add(i3);
        items.add(i4);

        claims.add(new Claim(nextClaimId++, i2.getId(), i2.getTitle(), student1.getId(), student1.getName(), "I left my blue backpack near the back table.", "Contains my Discrete Math notebook with my name.", "Pending", "", "2026-11-13", "2026-11-13"));
        claims.add(new Claim(nextClaimId++, i4.getId(), i4.getTitle(), student1.getId(), student1.getName(), "It is my phone.", "Serial number ends in 9482.", "Approved", "Verified at IT office.", "2026-11-15", "2026-11-16"));

        statusHistory.add(new StatusHistory(nextHistoryId++, i1.getId(), i1.getTitle(), "-", "Reported", student1.getName(), "2026-11-10 10:15"));
        statusHistory.add(new StatusHistory(nextHistoryId++, i2.getId(), i2.getTitle(), "Reported", "Under Claim", student1.getName(), "2026-11-13 12:30"));
        statusHistory.add(new StatusHistory(nextHistoryId++, i4.getId(), i4.getTitle(), "Under Claim", "Claimed", admin.getName(), "2026-11-16 09:00"));

        notifications.add(new Notification(nextNotificationId++, student1.getId(), "Claim approved for iPhone 13.", "2026-11-16 09:00", false));
        notifications.add(new Notification(nextNotificationId++, student1.getId(), "Item status changed: Blue backpack is now Under Claim.", "2026-11-13 12:30", false));
        notifications.add(new Notification(nextNotificationId++, admin.getId(), "New pending claim submitted for Blue backpack.", "2026-11-13 12:30", false));
    }

    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User user) { this.currentUser = user; }
    public List<User> getUsers() { return users; }
    public List<Category> getCategories() { return categories; }
    public List<Item> getItems() { return items; }
    public List<Claim> getClaims() { return claims; }
    public List<StatusHistory> getStatusHistory() { return statusHistory; }
    public List<Notification> getNotifications() { return notifications; }

    public User authenticate(String email, String password) {
        String hash = hashPassword(password);
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email.trim()) && u.getPasswordHash().equals(hash)) {
                if (!u.isActive()) return null;
                currentUser = u;
                return u;
            }
        }
        return null;
    }

    public boolean isEmailRegistered(String email) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email.trim())) return true;
        }
        return false;
    }

    public User register(String name, String email, String password, String role) {
        User u = new User(nextUserId++, name.trim(), email.trim(), hashPassword(password), role, true);
        users.add(u);
        return u;
    }

    public Item addItem(String title, String description, String type, String category,
                        String location, String date, String photoPath, User reporter) {
        Item item = new Item(nextItemId++, title.trim(), description.trim(), type, category,
                location.trim(), date.trim(), photoPath == null ? "" : photoPath,
                "Reported", reporter.getId(), reporter.getName());
        items.add(item);
        addHistory(item, "-", "Reported", reporter.getName());
        return item;
    }

    public Claim addClaim(Item item, User claimant, String description, String proof) {
        Claim c = new Claim(nextClaimId++, item.getId(), item.getTitle(), claimant.getId(),
                claimant.getName(), description.trim(), proof.trim(), "Pending", "",
                todayDate(), todayDate());
        claims.add(c);
        if ("Reported".equalsIgnoreCase(item.getStatus())) {
            String old = item.getStatus();
            item.setStatus("Under Claim");
            addHistory(item, old, "Under Claim", claimant.getName());
        }
        addNotification(claimant.getId(), "Claim submitted for " + item.getTitle() + " (Pending).");
        for (User u : users) {
            if ("Admin".equalsIgnoreCase(u.getRole())) {
                addNotification(u.getId(), "New pending claim for " + item.getTitle() + " by " + claimant.getName() + ".");
            }
        }
        return c;
    }

    public void cancelClaim(Claim claim, User user) {
        claim.setStatus("Cancelled");
        claim.setUpdatedDate(todayDate());
        Item item = findItemById(claim.getItemId());
        if (item != null && "Under Claim".equalsIgnoreCase(item.getStatus())) {
            String old = item.getStatus();
            item.setStatus("Reported");
            addHistory(item, old, "Reported", user.getName());
        }
        addNotification(user.getId(), "Claim cancelled for " + claim.getItemTitle() + ".");
    }

    public void approveClaim(Claim claim, String note, User admin) {
        claim.setStatus("Approved");
        claim.setAdminNote(note);
        claim.setUpdatedDate(todayDate());
        Item item = findItemById(claim.getItemId());
        if (item != null) {
            String old = item.getStatus();
            item.setStatus("Claimed");
            addHistory(item, old, "Claimed", admin.getName());
        }
        addNotification(claim.getClaimantId(), "Claim approved for " + claim.getItemTitle() + ". " + (note.isEmpty() ? "" : "Note: " + note));
    }

    public void rejectClaim(Claim claim, String reason, User admin) {
        claim.setStatus("Rejected");
        claim.setAdminNote(reason);
        claim.setUpdatedDate(todayDate());
        Item item = findItemById(claim.getItemId());
        if (item != null && "Under Claim".equalsIgnoreCase(item.getStatus())) {
            String old = item.getStatus();
            item.setStatus("Reported");
            addHistory(item, old, "Reported", admin.getName());
        }
        addNotification(claim.getClaimantId(), "Claim rejected for " + claim.getItemTitle() + ". Reason: " + reason);
    }

    public void markItemReturned(Item item, User admin) {
        String old = item.getStatus();
        item.setStatus("Returned");
        addHistory(item, old, "Returned", admin.getName());
    }

    public void removeItem(Item item, User admin) {
        String old = item.getStatus();
        item.setStatus("Removed");
        addHistory(item, old, "Removed", admin.getName());
    }

    public void addCategory(String name) {
        categories.add(new Category(nextCategoryId++, name.trim(), true));
    }

    public void addHistory(Item item, String oldStatus, String newStatus, String changedBy) {
        statusHistory.add(new StatusHistory(nextHistoryId++, item.getId(), item.getTitle(),
                oldStatus, newStatus, changedBy, nowDateTime()));
    }

    public void addNotification(int userId, String message) {
        notifications.add(new Notification(nextNotificationId++, userId, message, nowDateTime(), false));
    }

    public void markAllNotificationsRead(int userId) {
        for (Notification n : notifications) {
            if (n.getUserId() == userId) n.setRead(true);
        }
    }

    public Item findItemById(int id) {
        for (Item i : items) {
            if (i.getId() == id) return i;
        }
        return null;
    }

    public Claim findClaimById(int id) {
        for (Claim c : claims) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public List<String> getActiveCategoryNames() {
        List<String> names = new ArrayList<String>();
        for (Category c : categories) {
            if (c.isActive()) names.add(c.getName());
        }
        return names;
    }
}
