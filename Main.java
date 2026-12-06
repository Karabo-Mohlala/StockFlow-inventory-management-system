// Project: StockFlow
// Developer: Karabo Mohlala
// Version: 0.1
// Description: Stock and Inventory Management System

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Create Scanner to capture user input
        Scanner input = new Scanner(System.in);

        // Declare the menu selection variable
        int choice;

        // Repeat the menu until the user exits
        do {

            // Display the system heading
            System.out.println("\n======================================");
            System.out.println("              STOCKFLOW");
            System.out.println("    Stock and Inventory Management");
            System.out.println("======================================");

            // Display the main menu
            System.out.println("1. Register Stock Item");
            System.out.println("2. Receive Stock");
            System.out.println("3. Issue Stock");
            System.out.println("4. View Inventory");
            System.out.println("5. Search Stock");
            System.out.println("6. Low Stock Report");
            System.out.println("7. Stock Valuation");
            System.out.println("8. Transaction History");
            System.out.println("0. Exit System");

            System.out.println("======================================");
            System.out.print("Enter your selection: ");

            // Validate user input
            if (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.nextLine();
                choice = -1;
                continue;
            }

            // Capture the user's selection
            choice = input.nextInt();
            input.nextLine();

            // Execute the selected menu option
            switch (choice) {

                case 1:
                    System.out.println("Stock Registration");
                    break;

                case 2:
                    System.out.println("Stock Intake");
                    break;

                case 3:
                    System.out.println("Stock Distribution");
                    break;

                case 4:
                    System.out.println("Inventory Overview");
                    break;

                case 5:
                    System.out.println("Search Stock");
                    break;

                case 6:
                    System.out.println("Low Stock Report");
                    break;

                case 7:
                    System.out.println("Stock Valuation");
                    break;

                case 8:
                    System.out.println("Transaction History");
                    break;

                case 0:
                    System.out.println("Thank you for using StockFlow.");
                    break;

                default:
                    System.out.println("Invalid menu selection.");
            }

        } while (choice != 0);

        // Close the Scanner
        input.close();
    }
}