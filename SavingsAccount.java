public class SavingsAccount extends Account {
  // Private visibility marker (-)
  private double rate;

  public SavingsAccount(String accountNo, double opening, double rate) {
    super(accountNo, opening);
    this.rate = rate;
  }

  @Override
  public boolean withdraw(double amount) {
    // Must refuse any request that would take the balance below zero
    if (amount > 0 && (this.balance - amount) >= 0) {
      this.balance -= amount;
      return true;
    }
    return false;
  }

  public void addInterest() {
    // Adds rate% of the balance back into the balance field
    double interest = this.balance * (this.rate / 100.0);
    this.balance += interest;
  }
}