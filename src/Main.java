
import models.ClaimRequest;

public class Main {

    public static void main(String[] args) {

        ClaimRequest claim = new ClaimRequest(
                "C001",
                "F001",
                "ST101",
                "Brown wallet with a university card"
        );

        System.out.println("Initial Status: "
                + claim.getStatus());

        // Admin approves the claim
        claim.approve("Details verified by admin.");

        System.out.println("After Approval: "
                + claim.getStatus());

        // Item is handed over
        claim.markAsHandedOver();

        System.out.println("Final Status: "
                + claim.getStatus());

        System.out.println("Admin Remarks: "
                + claim.getAdminRemarks());
    }
}
