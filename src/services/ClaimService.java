
package services;

import models.Item;
import models.ClaimRequest;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.Serializable;

public class ClaimService {

    private List<ClaimRequest> claims;
    private ItemService itemService;
    private int nextClaimNumber;

    public ClaimService(ItemService itemService) {

        this.claims = new ArrayList<>();
        this.itemService = itemService;
        this.nextClaimNumber = 1;
    }

    // Submit a new claim
    public boolean submitClaim(String itemId,
                               String claimantId,
                               String identifyingDetails) {

        Item item = itemService.findItemById(itemId);

        if (item == null || claimantId == null
                || identifyingDetails == null) {
            return false;
        }

        if (!item.getItemType().equals("Found Item")
                || !item.getStatus().equals("Available")) {
            return false;
        }

        if (claimantId.trim().isEmpty()
                || identifyingDetails.trim().isEmpty()) {
            return false;
        }

        // Prevent the reporter from claiming their own found item
        if (claimantId.equalsIgnoreCase(item.getReportedBy())) {
            return false;
        }

        // Prevent duplicate active claims
        for (ClaimRequest claim : claims) {

            boolean sameItem =
                    claim.getItemId().equalsIgnoreCase(itemId);

            boolean sameStudent =
                    claim.getClaimantId().equalsIgnoreCase(claimantId);

            boolean activeClaim =
                    claim.getStatus().equals("Pending")
                            || claim.getStatus().equals("Approved");

            if (sameItem && sameStudent && activeClaim) {
                return false;
            }
        }

        String claimId = String.format(
                "C%03d", nextClaimNumber
        );

        ClaimRequest claim = new ClaimRequest(
                claimId,
                itemId,
                claimantId,
                identifyingDetails
        );

        claims.add(claim);
        nextClaimNumber++;

        return true;
    }

    // Approve a pending claim
    public boolean approveClaim(String claimId, String remarks) {

        ClaimRequest claim = findClaimById(claimId);

        if (claim == null
                || !claim.getStatus().equals("Pending")
                || remarks == null
                || remarks.trim().isEmpty()) {
            return false;
        }

        Item item = itemService.findItemById(claim.getItemId());

        if (item == null || !item.getStatus().equals("Available")) {
            return false;
        }

        // Only one claim can be approved for an item
        for (ClaimRequest other : claims) {

            if (!other.getClaimId().equals(claimId)
                    && other.getItemId().equalsIgnoreCase(
                    claim.getItemId())
                    && other.getStatus().equals("Approved")) {
                return false;
            }
        }

        claim.approve(remarks);
        return true;
    }

    // Reject a pending claim
    public boolean rejectClaim(String claimId, String remarks) {

        ClaimRequest claim = findClaimById(claimId);

        if (claim == null
                || !claim.getStatus().equals("Pending")
                || remarks == null
                || remarks.trim().isEmpty()) {
            return false;
        }

        claim.reject(remarks);
        return true;
    }

    // Complete physical handover
    public boolean completeHandover(String claimId) {

        ClaimRequest claim = findClaimById(claimId);

        if (claim == null
                || !claim.getStatus().equals("Approved")) {
            return false;
        }

        Item item = itemService.findItemById(claim.getItemId());

        if (item == null || !item.getStatus().equals("Available")) {
            return false;
        }

        claim.markAsHandedOver();
        item.setStatus("Handed Over");

        return true;
    }

    // Find claim using its ID
    public ClaimRequest findClaimById(String claimId) {

        for (ClaimRequest claim : claims) {

            if (claim.getClaimId().equalsIgnoreCase(claimId)) {
                return claim;
            }
        }

        return null;
    }

    // Get all claims
    public List<ClaimRequest> getAllClaims() {
        return new ArrayList<>(claims);
    }

    public void saveToFile(String filePath) throws IOException {

        ClaimStorageData data =
                new ClaimStorageData(claims, nextClaimNumber);

        FileDataStore.saveData(data, filePath);
    }

    public static ClaimService loadFromFile(
            String filePath, ItemService itemService)
            throws IOException, ClassNotFoundException {

        ClaimStorageData data =
                FileDataStore.loadData(filePath);

        ClaimService service = new ClaimService(itemService);

        service.claims.addAll(data.claims);
        service.nextClaimNumber = data.nextClaimNumber;

        return service;
    }

    // Stores claims and the next claim number together.
    private static class ClaimStorageData implements Serializable {

        private static final long serialVersionUID = 1L;

        private List<ClaimRequest> claims;
        private int nextClaimNumber;

        public ClaimStorageData(
                List<ClaimRequest> claims, int nextClaimNumber) {

            this.claims = new ArrayList<>(claims);
            this.nextClaimNumber = nextClaimNumber;
        }
    }

}
