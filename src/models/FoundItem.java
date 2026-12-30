
package models;

public class FoundItem extends Item {

    private String storageLocation;

    public FoundItem(String itemId, String itemName,
                     String description, String location,
                     String date, String reportedBy,
                     String storageLocation) {

        super(itemId, itemName, description,
                location, date, reportedBy);

        this.storageLocation = storageLocation;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    @Override
    public String getItemType() {
        return "Found Item";
    }

    @Override
    public String getDisplaySummary() {
        return "FOUND: " + getItemName()
                + " | Found at: " + getLocation()
                + " | Stored at: " + storageLocation;
    }
}
