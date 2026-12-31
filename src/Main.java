
import models.FoundItem;
import services.FileDataStore;

public class Main {

    public static void main(String[] args) {

        try {
            // Create a FoundItem object
            FoundItem wallet = new FoundItem(
                    "F001",
                    "Brown Wallet",
                    "Leather wallet",
                    "Cafeteria",
                    "31-12-2026",
                    "ST102",
                    "Security Office"
            );

            // Save object into a file
            FileDataStore.saveData(
                    wallet, "unirecover-test.dat"
            );

            System.out.println("Object saved successfully!");

            // Load object from file
            FoundItem loadedWallet =
                    FileDataStore.loadData("unirecover-test.dat");

            // Display loaded object
            System.out.println("Loaded Item: "
                    + loadedWallet.getItemName());

            System.out.println("Item ID: "
                    + loadedWallet.getItemId());

            System.out.println("Location: "
                    + loadedWallet.getLocation());

            System.out.println("Storage Location: "
                    + loadedWallet.getStorageLocation());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
