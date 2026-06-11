import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BankAccount[] accounts = {
            new BankAccount("1", "User 1", 1000.00),
            new BankAccount("2", "User 2", 2500.00),
            new BankAccount("3", "User 3", 5000.00)
        };

        System.out.println("\n=== CUBOX BANK ===");
        System.out.println("Available accounts:");
        for (int i = 0; i < accounts.length; i++) {
            System.out.println("  [" + (i + 1) + "] " + accounts[i].getAccountDetails());
        }

        System.out.print("\nSelect account (1-3): ");
        int accountIndex = 0;
        try {
            accountIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (accountIndex < 0 || accountIndex >= accounts.length) {
                System.out.println("Invalid selection. Defaulting to account 1.");
                accountIndex = 0;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Defaulting to account 1.");
            accountIndex = 0;
        }

        BankAccount account = accounts[accountIndex];

        boolean running = true;
        while (running) {
            System.out.println("\n=== CUBOX BANK ===");
            System.out.println(account.getAccountDetails());
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Exit");

            System.out.print("Choose option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter deposit amount: ");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine().trim());
                        account.deposit(amount);
                        System.out.println("Successfully deposited " + String.format("%.2f", amount));
                    } catch (InvalidAmountException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Invalid number format");
                    }
                    
                    break;

                case "2":
                    System.out.print("Enter withdrawal amount: ");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine().trim());
                        account.withdraw(amount);
                        System.out.println("Successfully withdrew " + String.format("%.2f", amount));
                    } catch (InvalidAmountException | InsufficientFundsException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Invalid number format");
                    }
                    break;

                case "3":
                    System.out.println("Thank you for using CUBOX Bank!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }

        scanner.close();
    }
}
