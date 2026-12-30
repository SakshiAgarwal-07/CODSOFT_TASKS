package Task2_ATM;

import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BankAccount account = new BankAccount(10000);

        int choice = 0;

        System.out.println("================================");
        System.out.println("          WELCOME TO ATM");
        System.out.println("================================");

        do {

            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("\nEnter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid choice. Enter a number.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.printf(
                            "Current Balance: Rs. %.2f%n",
                            account.getBalance()
                    );
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");

                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        scanner.next();
                        break;
                    }

                    double depositAmount = scanner.nextDouble();

                    if (account.deposit(depositAmount)) {
                        System.out.println("Deposit successful!");
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");

                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        scanner.next();
                        break;
                    }

                    double withdrawAmount = scanner.nextDouble();

                    if (account.withdraw(withdrawAmount)) {
                        System.out.println("Withdrawal successful!");
                    } else {
                        System.out.println(
                                "Invalid amount or insufficient balance."
                        );
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using our ATM!");
                    break;

                default:
                    System.out.println("Please select a valid option.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
