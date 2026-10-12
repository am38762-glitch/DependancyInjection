package ug.main;

import java.util.Scanner;

// 1. National Identity Management System
class IdService {
    public static boolean check(String nin) {
        if (nin != null && nin.toUpperCase().startsWith("UG")) {
            System.out.println("🟢 [UgId] Success: National Identification Number is valid and registered.");
            return true;
        } else {
            System.out.println("🔴 [UgId] Error: NIN is not registered or does not start with UG!");
            return false;
        }
    }
}

// 2. Passport Processing System
class PassportManager {
    public static void requestPassport(String nin) {
        System.out.println("\n[UgPass] Processing biometric passport issuance request...");
        if (IdService.check(nin)) {
            System.out.println("🟢 [UgPass] Success: Approved and Ugandan passport printed successfully!");
        } else {
            System.out.println("🔴 [UgPass] Failure: Passport issuance denied because the identity is invalid!");
        }
    }
}

// 3. Tax Collection System
class TaxCollectorUtil {
    public static void collect(String tin, double income) {
        double taxAmount = income * 0.30; // 30% tax rate
        System.out.println("🟢 [UgTax] TIN: " + tin + " | Tax Amount: " + taxAmount + " UGX");
    }
}

// 4. Business Registration System
class Registry {
    public static void registerCompany(String name, double capital) {
        if (capital < 1000000) {
            System.out.println("🔴 [UgBiz] Failure: The minimum capital to register a company is 1,000,000 UGX.");
        } else {
            System.out.println("🟢 [UgBiz] Success: The company [" + name + "] has been officially registered.");
        }
    }
}

// Unified Interactive Main Execution Class
public class StartApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System  .in);
        boolean running = true;

        System. out.println("=========================================================");
        System. out.println("    Welcome to the Unified Electronic System of Uganda   ");
        System  .out.println("=========================================================");

        while (running) {
            System.out.println("\nPlease choose the required service:");
            System.out.println("1. Verify National Identification Number (NIN)");
            System.out.println("2. Request Passport Issuance");
            System.out.println("3. Calculate and Collect Taxes (TIN)");
            System.out.println("4. Register a New Company");
            System.out.println("5. Exit System");
            System.out.print("Your choice: ");

            int choice = input.nextInt();
            input.nextLine(); // Clear the buffer after reading the integer

            switch (choice) {
                case 1:
                    System.out.print("Enter National Identification Number (NIN): ");
                    String ninCheck = input.nextLine();
                    IdService.check(ninCheck);
                    break;

                case 2:
                    System.out.print("Enter National Identification Number (NIN) for Passport: ");
                    String ninPass = input.nextLine();
                    PassportManager.requestPassport(ninPass);
                    break;

                case 3:
                    System.out.print("Enter Tax Identification Number (TIN): ");
                    String tin = input.nextLine();
                    System.out.print("Enter Annual Income in Shillings (UGX): ");
                    double income = input.nextDouble();
                    TaxCollectorUtil.collect(tin, income);
                    break;

                case 4:
                    System.out.print("Enter Company Name: ");
                    String compName = input.nextLine();
                    System.out.print("Enter Company Capital in Shillings (UGX): ");
                    double capital = input.nextDouble();
                    Registry.registerCompany(compName, capital);
                    break;

                case 5:
                    running = false;
                    System.out.println("👋 Logged out of the unified system. Thank you!");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice! Please select a number from 1 to 5.");
            }
        }
        input.close();
    }
}