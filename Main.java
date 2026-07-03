public class Main {
  public static void main(String[] args) {
    System.out.println("=== COMMUNITY BANK ACCOUNT MODULE TESTING ===");

    // Create a customer
    Customer customer = new Customer("Derrick Rogers Kimbugwe");

    // Instantiate a Savings Account (Opening: 500,000, Interest Rate: 5%)
    SavingsAccount savings = new SavingsAccount("SA-98712", 500000.0, 5.0);

    // Instantiate a Current Account (Opening: 200,000, Overdraft Limit: 100,000)
    CurrentAccount current = new CurrentAccount("CA-12345", 200000.0, 100000.0);

    // Aggregate accounts to the customer
    customer.addAccount(savings);
    customer.addAccount(current);

    // Print initial statements
    System.out.println(savings.generateStatement());
    System.out.println(current.generateStatement());
    System.out.println("Initial Customer Total Worth: UGX " + customer.totalWorth());
    System.out.println("----------------------------------------------");

    // Test Savings Withdrawal boundaries (Attempting to go below 0)
    System.out.println("Withdrawing UGX 600,000 from Savings (Should Fail)...");
    boolean savingsCheck = savings.withdraw(600000.0);
    System.out.println("Savings Transaction Status: " + (savingsCheck ? "SUCCESS" : "FAILED"));

    // Test valid Savings Withdrawal & Interest Calculation
    System.out.println("Withdrawing UGX 100,000 from Savings (Should Pass)...");
    savings.withdraw(100000.0);
    System.out.println("Applying 5% Interest to Savings...");
    savings.addInterest();
    System.out.println(savings.generateStatement());
    System.out.println("----------------------------------------------");

    // Test Current Account Overdraft boundaries (Within Limit vs Excess)
    System.out.println("Withdrawing UGX 250,000 from Current Account (Should Pass into Overdraft)...");
    boolean currentCheck1 = current.withdraw(250000.0);
    System.out.println("Current Account Status: " + (currentCheck1 ? "SUCCESS" : "FAILED") + " | Balance: UGX "
        + current.getBalance());

    System.out.println("Withdrawing an extra UGX 60,000 from Current Account (Should Fail - Exceeds Overdraft)...");
    boolean currentCheck2 = current.withdraw(60000.0);
    System.out.println("Current Account Status: " + (currentCheck2 ? "SUCCESS" : "FAILED"));
    System.out.println("----------------------------------------------");

    // Print Final System Metrics
    System.out.println("Final Customer Total Worth: UGX " + customer.totalWorth());
  }
}