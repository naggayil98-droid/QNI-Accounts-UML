public abstract class Account implements Statement {
  // Protected visibility markers (#) as specified in the UML diagram
  protected String accountNo;
  protected double balance;

  // Public constructor (+)
  public Account(String accountNo, double opening) {
    this.accountNo = accountNo;
    this.balance = opening;
  }

  // Public deposit method (+)
  public void deposit(double amount) {
    if (amount > 0) {
      this.balance += amount;
    }
  }

  // Abstract method placeholder ({abstract}) to be defined by sub-types
  public abstract boolean withdraw(double amount);

  // Public getter (+)
  public double getBalance() {
    return this.balance;
  }

  // Sensible statement generation implementation returning account tracking
  // specifics
  @Override
  public String generateStatement() {
    return "Account Number: " + accountNo + " | Current Balance: UGX " + balance;
  }
}