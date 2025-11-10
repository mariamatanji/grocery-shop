import java.util.Scanner;

// Custom exception class for item not found
class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) {
        super(message);
    }
}

public class ShoppingCart {

    // 1. FILTER ITEMS BELOW PRICE method
    public static void filterItemsBelowPrice(String[] items, float[] prices, float threshold) {
        // checking to ensure arrays are not mismatched
        if (items.length != prices.length) {
            System.out.println("Error: Item and price lists have different lengths.");
            return; // Exit the method
        }
        System.out.println("Items below $" + threshold + ":");
        boolean foundAny = false;

        // check each price
        for (int i = 0; i < prices.length; i++) {

            // If the price is below the threshold
            if (prices[i] < threshold) {
                // Print the corresponding item name
                System.out.printf("- %s ($%.2f)%n", items[i], prices[i]);
                foundAny = true;
            }
        }

        // If no items were found below the price
        if (!foundAny) {
            System.out.println("No items found below this price.");
        }
    }

    // 2. CALCULATE AVERAGE PRICE method
    public static float calculateAveragePrice(float[] prices) {
        float total = 0.0f;
        if (prices.length == 0) {
            return 0.0f;
        }
        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }
        // CORRECTED: Must return the calculated average
        return total / prices.length;
    }

    // 3. SEARCH ITEM method
    public static int searchItem(String[] items, String itemName) {
        
        // Return the index if found, or -1 if not found.
        for (int i = 0; i < items.length; i++) {
            if (items[i].equalsIgnoreCase(itemName)) {
                return i; // Item found, return index
            }
        }
        return -1; // Item not found
    }

    // 4. CALCULATE TOTAL BILL method
    public static float calculateTotalBill(float[] prices) {
        float total = 0.0f;
        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }
        return total;
    }


    public static void main(String[] args) {
        // Data structure initialized (using a more concise structure)
        String[] itemNames = {"Apple", "Banana", "Bread", "Milk", "Eggs", "Cheese", "Chicken", "Rice", "Pasta", "Tomato"};
        float[] prices = {0.50f, 0.30f, 2.00f, 1.50f, 2.50f, 3.00f, 5.00f, 1.00f, 1.20f, 0.80f};
        int[] stock = {10, 20, 5, 8, 12, 6, 4, 15, 10, 20}; // Initial stock
        
        // Large price array for discount testing
        float[] largePrices = {50.00f, 25.50f, 30.00f, 15.25f}; 

        Scanner scanner = new Scanner(System.in);

        // --- SECTION 1: INTERACTIVE USER SHOPPING & INVENTORY ---
        System.out.println("\n=========================================");
        System.out.println("   🛒 WELCOME TO THE SHOPPING CART 🛒");
        System.out.println("=========================================");
        
        // Outer loop removed for simplicity in a single execution environment
        
        float currentBill = 0.0f;
        
        // Inner loop for shopping session
        while (true) {
            try {
                System.out.print("\nEnter item name ('finish' to checkout, 'exit' to quit program): ");
                String inputItem = scanner.nextLine();

                if (inputItem.equalsIgnoreCase("exit")) {
                    System.out.println("Thank you for using the shopping cart. Goodbye!");
                    return; // Exits the main method and the program
                }
                
                if (inputItem.equalsIgnoreCase("finish")) {
                    break; // Exit the shopping loop to calculate final bill
                }

                // Find the index of the item
                int itemIndex = searchItem(itemNames, inputItem);

                // If the item is not found, throw the custom exception
                if (itemIndex == -1) {
                    throw new ItemNotFoundException("Item '" + inputItem + "' not found. Please try again.");
                }

                // Ask for the quantity of the item
                System.out.print("Enter the quantity of " + itemNames[itemIndex] + " (Stock: " + stock[itemIndex] + "): ");
                int quantity = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character

                // Inventory Management Check
                if (stock[itemIndex] < quantity) {
                    System.out.printf("🚫 FAILURE: Insufficient stock for %s. Only %d remaining.%n", 
                                      itemNames[itemIndex], stock[itemIndex]);
                    continue; // Skip the rest of the loop and ask for the next item
                }

                // Successful Purchase Logic
                
                // 1. Decrease Stock
                stock[itemIndex] -= quantity; 
                
                // 2. Calculate Cost & Update Bill
                float itemCost = prices[itemIndex] * quantity;
                currentBill += itemCost;

                System.out.printf("✅ Added %d x %s to the bill. New stock: %d. Current total: $%.2f%n", 
                                  quantity, itemNames[itemIndex], stock[itemIndex], currentBill);
                
            } catch (ItemNotFoundException e) {
                System.out.println("⚠️ " + e.getMessage()); 
            } catch (java.util.InputMismatchException e) {
                System.out.println("❌ Invalid input for quantity. Please enter a whole number.");
                scanner.nextLine(); // Clear the invalid input
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                scanner.nextLine(); // Clear input
            }
        }
        
        // --- CHECKOUT AND DISCOUNT LOGIC ---
        System.out.println("\n=========================================");
        System.out.println("             💵 CHECKOUT 💵");
        
        // Apply conditional discount logic (Original Total is currentBill)
        float originalTotal = currentBill;
        float discountedTotal = originalTotal; 
        
        System.out.printf("Original Total Bill: $%.2f%n", originalTotal);

        if (originalTotal > 100.00f) {
            float discountAmount = originalTotal * 0.10f;
            discountedTotal = originalTotal - discountAmount;
            
            System.out.println("🎉 Congratulations! 10% Discount Applied!");
            System.out.printf("Discounted Total: $%.2f%n", discountedTotal);
        } else {
            System.out.println("No discount applied (Minimum purchase of $100.01 required).");
        }
        System.out.printf("Your Final Bill is: $%.2f%n", discountedTotal);
        System.out.println("Thank you for shopping with us!");

        // --- SECTION 2: TESTING UTILITY METHODS (Runs after interactive session) ---
        System.out.println("\n=========================================");
        System.out.println("    🛠️ UTILITY METHOD TESTING 🛠️");
        System.out.println("=========================================");
        
        // 1. Test searchItem
        int foundIndex = searchItem(itemNames, "Milk");
        if (foundIndex != -1) {
             System.out.println("Search Test: 'Milk' found at index: " + foundIndex);
        } else {
             System.out.println("Search Test: 'Milk' not found.");
        }

        // 2. Test calculateAveragePrice
        float averagePrice = calculateAveragePrice(prices);
        System.out.printf("Average Price Test: $%.2f%n", averagePrice);
        
        // 3. Test filterItemsBelowPrice
        System.out.println("\nFilter Test:");
        filterItemsBelowPrice(itemNames, prices, 1.50f);
        
        // 4. Test calculateTotalBill (with largePrices for discount scenario simulation)
        float largeTotal = calculateTotalBill(largePrices);
        System.out.printf("\nTotal Bill Test (Large): $%.2f%n", largeTotal);

        scanner.close();
    }
}
