import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double balance = 1000.0;
        boolean running = true;

        try (Scanner scanner = new Scanner(System.in)) {
            while (running) {
                System.out.println("\n=== ATM Simulator ===");
                System.out.println("1. Check balance");
                System.out.println("2. Deposit money");
                System.out.println("3. Withdraw money");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");

                if (!scanner.hasNextInt()) {
                    if (!scanner.hasNext()) {
                        break;
                    }
                    System.out.println("Please enter a valid menu option.");
                    scanner.next();
                    continue;
                }

                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        System.out.printf("Your balance is ₹%.2f%n", balance);
                        break;
                    case 2:
                        System.out.print("Enter the amount to deposit: ₹");
                        if (!scanner.hasNextDouble()) {
                            if (!scanner.hasNext()) {
                                running = false;
                                break;
                            }
                            System.out.println("Please enter a valid amount.");
                            scanner.next();
                            break;
                        }
                        double deposit = scanner.nextDouble();
                        if (deposit > 0 && Double.isFinite(deposit) && Double.isFinite(balance + deposit)) {
                            balance += deposit;
                            System.out.printf("Deposit successful. Your new balance is ₹%.2f%n", balance);
                        } else {
                            System.out.println("Deposit amount must be greater than zero and within the supported range.");
                        }
                        break;
                    case 3:
                        System.out.print("Enter the amount to withdraw: ₹");
                        if (!scanner.hasNextDouble()) {
                            if (!scanner.hasNext()) {
                                running = false;
                                break;
                            }
                            System.out.println("Please enter a valid amount.");
                            scanner.next();
                            break;
                        }
                        double withdrawal = scanner.nextDouble();
                        if (withdrawal <= 0 || !Double.isFinite(withdrawal)) {
                            System.out.println("Withdrawal amount must be greater than zero and within the supported range.");
                        } else if (withdrawal > balance) {
                            System.out.println("Insufficient balance.");
                        } else {
                            balance -= withdrawal;
                            System.out.printf("Withdrawal successful. Your new balance is ₹%.2f%n", balance);
                        }
                        break;
                    case 4:
                        running = false;
                        System.out.println("Thank you for using the ATM Simulator.");
                        break;
                    default:
                        System.out.println("Please choose an option from 1 to 4.");
                }
            }
        }
    }
}
