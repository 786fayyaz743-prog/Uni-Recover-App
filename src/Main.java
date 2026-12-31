
import models.Item;
import models.LostItem;
import models.FoundItem;
import services.ItemService;

public class Main {

    public static void main(String[] args) {

        ItemService service = new ItemService();

        LostItem laptop = new LostItem(
                "L001",
                "Laptop",
                "Black HP laptop",
                "Library",
                "31-12-2026",
                "ST101",
                "No reward"
        );

        FoundItem wallet = new FoundItem(
                "F001",
                "Wallet",
                "Brown leather wallet",
                "Cafeteria",
                "31-12-2026",
                "ST102",
                "Security Office"
        );

        // Add items
        service.addItem(laptop);
        service.addItem(wallet);

        // Display all items
        System.out.println("ALL ITEMS:");

        for (Item item : service.getAllItems()) {
            System.out.println(item.getDisplaySummary());
        }

        // Search an item
        System.out.println("\nSEARCH RESULTS:");

        for (Item item : service.searchItems("Laptop")) {
            System.out.println(item.getItemName());
        }

        // Display found items
        System.out.println("\nFOUND ITEMS: "
                + service.getFoundItems().size());

        // Update status
        service.updateItemStatus("F001", "Claimed");

        System.out.println("Wallet Status: "
                + service.findItemById("F001").getStatus());
    }
}
