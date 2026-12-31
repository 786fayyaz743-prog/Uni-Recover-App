
package models;

public abstract class Item implements java.io.Serializable {

    private String itemId;
    private String itemName;
    private String description;
    private String location;
    private String date;
    private String reportedBy;
    private String status;

    public Item(String itemId, String itemName,
                String description, String location,
                String date, String reportedBy) {

        this.itemId = itemId;
        this.itemName = itemName;
        this.description = description;
        this.location = location;
        this.date = date;
        this.reportedBy = reportedBy;
        this.status = "Available";
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getReportedBy() {
        return reportedBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract String getItemType();

    public abstract String getDisplaySummary();
}
