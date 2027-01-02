
package services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ApplicationDataManager {

    private static final String AUTH_FILE = "data/auth.dat";
    private static final String ITEM_FILE = "data/items.dat";
    private static final String CLAIM_FILE = "data/claims.dat";

    private AuthService authService;
    private ItemService itemService;
    private ClaimService claimService;

    public ApplicationDataManager() {

        try {
            // Load users
            if (Files.exists(Paths.get(AUTH_FILE))) {
                authService = AuthService.loadFromFile(AUTH_FILE);
            } else {
                authService = new AuthService();
            }

            // Load items
            if (Files.exists(Paths.get(ITEM_FILE))) {
                itemService = ItemService.loadFromFile(ITEM_FILE);
            } else {
                itemService = new ItemService();
            }

            // Load claims using the loaded ItemService
            if (Files.exists(Paths.get(CLAIM_FILE))) {
                claimService = ClaimService.loadFromFile(
                        CLAIM_FILE, itemService
                );
            } else {
                claimService = new ClaimService(itemService);
            }

        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException(
                    "Unable to load application data.", e
            );
        }
    }

    // Save all application data
    public void saveAll() throws IOException {

        authService.saveToFile(AUTH_FILE);
        itemService.saveToFile(ITEM_FILE);
        claimService.saveToFile(CLAIM_FILE);
    }

    // Get service objects
    public AuthService getAuthService() {
        return authService;
    }

    public ItemService getItemService() {
        return itemService;
    }

    public ClaimService getClaimService() {
        return claimService;
    }
}
