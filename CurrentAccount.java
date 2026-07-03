public class CurrentAccount extends Account {
  // Private visibility marker (-)
  private double overdraft;

  public CurrentAccount(String accountNo, double opening, double overdraft) {
    super(accountNo, opening);
    this.overdraft = overdraft;
  }

  @Override
  public boolean withdraw(double amount) {
    // May take the balance negative, but only as far as the overdraft limit allows
    if (amount > 0 && (this.balance - amount) >= -this.overdraft) {
      this.balance -= amount;
      return true;
    }
    return false;
  }
}