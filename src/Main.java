
import models.LostItem;
import models.FoundItem;
import models.Item;
import services.ItemService;

public class Main {

    public static void main(String[] args) {

        try {
            // Create ItemService
            ItemService itemService = new ItemService();

            // Create a lost item
            LostItem phone = new LostItem(
                    "L001",
                    "Samsung Phone",
                    "Black Samsung phone",
                    "Library",
                    "01-01-2027",
                    "ST101",
                    "No reward"
            );

            // Create a found item
            FoundItem wallet = new FoundItem(
                    "F001",
                    "Brown Wallet",
                    "Leather wallet",
                    "Cafeteria",
                    "01-01-2027",
                    "ST102",
                    "Security Office"
            );

            // Add items
            itemService.addItem(phone);
            itemService.addItem(wallet);

            // Save items
            itemService.saveToFile("data/items.dat");

            System.out.println("Items saved successfully!");

            // Load items
            ItemService loadedService =
                    ItemService.loadFromFile("data/items.dat");

            System.out.println("Items loaded successfully!");

            // Display loaded items
            for (Item item : loadedService.getAllItems()) {

                System.out.println("--------------------");
                System.out.println("Type: " + item.getItemType());
                System.out.println("Name: " + item.getItemName());
                System.out.println("ID: " + item.getItemId());
                System.out.println("Summary: " + item.getDisplaySummary());
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
