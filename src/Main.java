
import models.FoundItem;
import models.ClaimRequest;
import services.ItemService;
import services.ClaimService;

public class Main {

    public static void main(String[] args) {

        ItemService itemService = new ItemService();

        ClaimService claimService =
                new ClaimService(itemService);

        // Create and register a found item
        FoundItem wallet = new FoundItem(
                "F001",
                "Brown Wallet",
                "Leather wallet",
                "Cafeteria",
                "31-12-2026",
                "ST102",
                "Security Office"
        );

        itemService.addItem(wallet);

        // Student submits a claim
        boolean submitted = claimService.submitClaim(
                "F001",
                "ST101",
                "Wallet contains my university card"
        );

        System.out.println("Claim Submitted: " + submitted);

        // Get the generated claim
        ClaimRequest claim =
                claimService.getAllClaims().get(0);

        System.out.println("Claim ID: "
                + claim.getClaimId());

        System.out.println("Initial Status: "
                + claim.getStatus());

        // Admin approves claim
        boolean approved = claimService.approveClaim(
                claim.getClaimId(),
                "Identifying details reviewed."
        );

        System.out.println("Approved: " + approved);

        // Admin confirms physical handover
        boolean handedOver =
                claimService.completeHandover(
                        claim.getClaimId()
                );

        System.out.println("Handover Completed: "
                + handedOver);

        System.out.println("Final Claim Status: "
                + claim.getStatus());

        System.out.println("Final Item Status: "
                + wallet.getStatus());
    }
}
