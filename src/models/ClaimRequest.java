
package models;

public class ClaimRequest implements java.io.Serializable {

    private String claimId;
    private String itemId;
    private String claimantId;
    private String identifyingDetails;
    private String status;
    private String adminRemarks;

    public ClaimRequest(String claimId, String itemId,
                        String claimantId,
                        String identifyingDetails) {

        this.claimId = claimId;
        this.itemId = itemId;
        this.claimantId = claimantId;
        this.identifyingDetails = identifyingDetails;
        this.status = "Pending";
        this.adminRemarks = "Not reviewed yet";
    }

    public String getClaimId() {
        return claimId;
    }

    public String getItemId() {
        return itemId;
    }

    public String getClaimantId() {
        return claimantId;
    }

    public String getIdentifyingDetails() {
        return identifyingDetails;
    }

    public String getStatus() {
        return status;
    }

    public String getAdminRemarks() {
        return adminRemarks;
    }

    public void approve(String remarks) {
        this.status = "Approved";
        this.adminRemarks = remarks;
    }

    public void reject(String remarks) {
        this.status = "Rejected";
        this.adminRemarks = remarks;
    }

    public void markAsHandedOver() {
        if (status.equals("Approved")) {
            this.status = "Handed Over";
        }
    }
}
