
package services;

import models.Item;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class ItemService {

    private List<Item> items;

    public ItemService() {
        items = new ArrayList<>();
    }

    // Add a new item
    public boolean addItem(Item item) {

        if (item == null || findItemById(item.getItemId()) != null) {
            return false;
        }

        items.add(item);
        return true;
    }

    // Get all items
    public List<Item> getAllItems() {
        return new ArrayList<>(items);
    }

    // Search items by name
    public List<Item> searchItems(String keyword) {

        List<Item> results = new ArrayList<>();

        if (keyword == null) {
            return results;
        }

        for (Item item : items) {

            if (item.getItemName()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {

                results.add(item);
            }
        }

        return results;
    }

    // Get lost items
    public List<Item> getLostItems() {

        List<Item> results = new ArrayList<>();

        for (Item item : items) {

            if (item.getItemType().equals("Lost Item")) {
                results.add(item);
            }
        }

        return results;
    }

    // Get found items
    public List<Item> getFoundItems() {

        List<Item> results = new ArrayList<>();

        for (Item item : items) {

            if (item.getItemType().equals("Found Item")) {
                results.add(item);
            }
        }

        return results;
    }

    // Find item using ID
    public Item findItemById(String itemId) {

        for (Item item : items) {

            if (item.getItemId().equalsIgnoreCase(itemId)) {
                return item;
            }
        }

        return null;
    }

    // Update item status
    public boolean updateItemStatus(String itemId, String status) {

        Item item = findItemById(itemId);

        if (item == null || status == null || status.trim().isEmpty()) {
            return false;
        }

        item.setStatus(status);
        return true;
    }

    public void saveToFile(String filePath) throws IOException {
        FileDataStore.saveData(items, filePath);
    }

    public static ItemService loadFromFile(String filePath)
            throws IOException, ClassNotFoundException {

        ItemService service = new ItemService();

        List<Item> loadedItems = FileDataStore.loadData(filePath);

        service.items.addAll(loadedItems);

        return service;
    }

}
