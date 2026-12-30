
package models;

public class LostItem extends Item {

    private String rewardDetails;

    public LostItem(String itemId, String itemName,
                    String description, String location,
                    String date, String reportedBy,
                    String rewardDetails) {

        super(itemId, itemName, description,
                location, date, reportedBy);

        this.rewardDetails = rewardDetails;
    }

    public String getRewardDetails() {
        return rewardDetails;
    }

    @Override
    public String getItemType() {
        return "Lost Item";
    }

    @Override
    public String getDisplaySummary() {
        return "LOST: " + getItemName()
                + " | Location: " + getLocation()
                + " | Reward: " + rewardDetails;
    }
}
