import java.util.Scanner;

void main() {
    final int MAX_PRODUCTS = 100;
    int[] productCodes = new int[MAX_PRODUCTS];
    String[] productNames = new String[MAX_PRODUCTS];
    double[] prices = new double[MAX_PRODUCTS];
    int[] stockQuantities = new int[MAX_PRODUCTS];
    int[] soldQuantities = new int[MAX_PRODUCTS];
    int productCount = 0;

    Scanner scanner = new Scanner(System.in);
    int choice;

    do {
        System.out.println("\n===== STORE MANAGEMENT SYSTEM =====");
        System.out.println("1. Add New Product");
        System.out.println("2. Display All Products");
        System.out.println("3. Sell Product");
        System.out.println("4. Restock Product");
        System.out.println("5. Search Product by Code");
        System.out.println("6. Show Low Stock Alert (quantity < 5)");
        System.out.println("7. Calculate Total Inventory Value");
        System.out.println("8. Show Sales Report");
        System.out.println("9. Show Best Selling Product");
        System.out.println("0. Exit");
        System.out.println("====================================");
        System.out.print("Enter your choice: ");
        choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1: {
                if (productCount >= MAX_PRODUCTS) {
                    System.out.println("Error: Store is full! Cannot add more products.");
                    break;
                }
                System.out.print("Enter product code: ");
                int code = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter product name: ");
                String name = scanner.nextLine().trim();
                System.out.print("Enter price: ");
                double price = scanner.nextDouble();
                System.out.print("Enter initial stock: ");
                int qty = scanner.nextInt();
                scanner.nextLine();

                boolean exists = false;
                for (int i = 0; i < productCount; i++) {
                    if (productCodes[i] == code) {
                        exists = true;
                        break; }
                }

                if (exists) {
                    System.out.println("Error: Product code already exists!");
                } else if (name.isEmpty()) {
                    System.out.println("Error: Product name cannot be empty!");
                } else if (price <= 0) {
                    System.out.println("Error: Price must be greater than 0!");
                } else if (qty < 0) {
                    System.out.println("Error: Stock quantity cannot be negative!");
                } else {
                    productCodes[productCount] = code;
                    productNames[productCount] = name;
                    prices[productCount] = price;
                    stockQuantities[productCount] = qty;
                    soldQuantities[productCount] = 0;
                    productCount++;
                    System.out.println("✓ Product added successfully!");
                }
                break;
            }

            case 2: {
                if (productCount == 0) {
                    System.out.println("No products in the system.");
                    break;
                }
                String line = "=".repeat(64);
                System.out.printf("%-8s%-20s%10s%8s%8s%n", "Code", "Name", "Price", "Stock", "Sold");
                System.out.println(line);
                for (int i = 0; i < productCount; i++) {
                    System.out.printf("%-8d%-20s%10.2f%8d%8d%n",
                            productCodes[i], productNames[i], prices[i],
                            stockQuantities[i], soldQuantities[i]);
                }
                System.out.println(line);
                System.out.println("Total Products: " + productCount);
                break;
            }

            case 3: {
                System.out.print("Enter product code: ");
                int code = scanner.nextInt();
                System.out.print("Enter quantity to sell: ");
                int qty = scanner.nextInt();
                scanner.nextLine();

                int idx = -1;
                for (int i = 0; i < productCount; i++) {
                    if (productCodes[i] == code) { idx = i; break; }
                }

                if (idx == -1) {
                    System.out.println("Error: Product not found!");
                } else if (qty <= 0) {
                    System.out.println("Error: Quantity must be greater than 0!");
                } else if (qty > stockQuantities[idx]) {
                    System.out.println("Error: Only " + stockQuantities[idx] + " units available in stock!");
                } else {
                    double total = prices[idx] * qty;
                    stockQuantities[idx] -= qty;
                    soldQuantities[idx] += qty;
                    System.out.println("✓ Sale successful!");
                    System.out.printf("Total Price: $%.2f%n", total);
                    System.out.println("Remaining Stock: " + stockQuantities[idx] + " units");
                }
                break;
            }

            case 4: {
                System.out.print("Enter product code: ");
                int code = scanner.nextInt();
                System.out.print("Enter quantity to add: ");
                int qty = scanner.nextInt();
                scanner.nextLine();

                int idx = -1;
                for (int i = 0; i < productCount; i++) {
                    if (productCodes[i] == code) { idx = i; break; }
                }

                if (idx == -1) {
                    System.out.println("Error: Product not found!");
                } else if (qty <= 0) {
                    System.out.println("Error: Quantity must be greater than 0!");
                } else {
                    stockQuantities[idx] += qty;
                    System.out.println("✓ Product restocked successfully! New stock: "
                            + stockQuantities[idx] + " units");
                }
                break;
            }

            case 5: {
                System.out.print("Enter product code: ");
                int code = scanner.nextInt();
                scanner.nextLine();

                int idx = -1;
                for (int i = 0; i < productCount; i++) {
                    if (productCodes[i] == code) { idx = i; break; }
                }

                if (idx == -1) {
                    System.out.println("Error: Product not found!");
                } else {
                    String line = "=".repeat(18);
                    System.out.println("Product Found:");
                    System.out.println(line);
                    System.out.println("Code: " + productCodes[idx]);
                    System.out.println("Name: " + productNames[idx]);
                    System.out.printf("Price: $%.2f%n", prices[idx]);
                    System.out.println("Stock: " + stockQuantities[idx] + " units");
                    System.out.println("Sold: " + soldQuantities[idx] + " units");
                    System.out.printf("Total Revenue from this product: $%,.2f%n",
                            prices[idx] * soldQuantities[idx]);
                    System.out.println(line);
                }
                break;
            }

            case 6: {
                int lowCount = 0;
                for (int i = 0; i < productCount; i++) {
                    if (stockQuantities[i] < 5) {
                        if (lowCount == 0) {
                            System.out.println("⚠ LOW STOCK ALERT ⚠");
                            System.out.printf("%-8s%-20s%10s%8s%n", "Code", "Name", "Price", "Stock");
                            System.out.println("=".repeat(46));
                        }
                        System.out.printf("%-8d%-20s%10.2f%8d%n",
                                productCodes[i], productNames[i], prices[i], stockQuantities[i]);
                        lowCount++;
                    }
                }
                if (lowCount == 0) {
                    System.out.println("✓ All products are well stocked!");
                } else {
                    System.out.println("=".repeat(46));
                    System.out.println("Total Low Stock Items: " + lowCount);
                }
                break;
            }

            case 7: {
                if (productCount == 0) {
                    System.out.println("No products in the system.");
                    break;
                }
                double total = 0;
                for (int i = 0; i < productCount; i++) {
                    total += prices[i] * stockQuantities[i];
                }
                System.out.printf("Total Inventory Value: $%,.2f%n", total);
                break;
            }

            case 8: {
                int unitsSold = 0;
                double revenue = 0;
                for (int i = 0; i < productCount; i++) {
                    unitsSold += soldQuantities[i];
                    revenue += prices[i] * soldQuantities[i];
                }
                if (unitsSold == 0) {
                    System.out.println("No sales recorded yet.");
                    break;
                }
                String line = "=".repeat(64);
                System.out.println("■ SALES REPORT ■");
                System.out.println(line);
                System.out.println("Total Units Sold: " + unitsSold + " units");
                System.out.printf("Total Revenue: $%,.2f%n", revenue);
                System.out.printf("Average Sale Value: $%,.2f%n", revenue / unitsSold);
                System.out.println("\nProduct-wise Sales:");
                for (int i = 0; i < productCount; i++) {
                    System.out.printf("%d. %s (Code: %d): %d units sold, Revenue: $%,.2f%n",
                            i + 1, productNames[i], productCodes[i],
                            soldQuantities[i], prices[i] * soldQuantities[i]);
                }
                System.out.println(line);
                break;
            }

            case 9: {
                if (productCount == 0) {
                    System.out.println("No sales recorded yet.");
                    break;
                }
                int best = 0;
                for (int i = 1; i < productCount; i++) {
                    if (soldQuantities[i] > soldQuantities[best]) best = i;
                }
                if (soldQuantities[best] == 0) {
                    System.out.println("No sales recorded yet.");
                } else {
                    System.out.println("🏆 BEST SELLING PRODUCT");
                    System.out.println("=".repeat(18));
                    System.out.println("Code: " + productCodes[best]);
                    System.out.println("Name: " + productNames[best]);
                    System.out.printf("Price: $%.2f%n", prices[best]);
                    System.out.println("Stock: " + stockQuantities[best] + " units");
                    System.out.println("Units Sold: " + soldQuantities[best]);
                    System.out.printf("Total Revenue: $%,.2f%n",
                            prices[best] * soldQuantities[best]);
                }
                break;
            }

            case 0:
                System.out.println("Goodbye!");
                break;

            default:
                System.out.println("Error: Invalid choice!");
        }
    } while (choice != 0);

    scanner.close();
}