package Lab6Inheritance;

public class SavingsAccount extends BankAccount {
	
	protected double rate = 0.025;
	protected int savingsNumber = 0;
	protected String accountNumber;  // Hides the super class's accountNumber attribute
	
	SavingsAccount(String name, double startingDeposit) {
		super(name, startingDeposit); // calls super class constructor
		this.savingsNumber = 0; // initializes the savings account number
		this.accountNumber = super.getAccountNumber() + "-" + savingsNumber; // assigns the hyphen and savings number extension.
		
		}
	
	SavingsAccount(SavingsAccount original, double initialBalance) {
		super(original, initialBalance); // copy constructor
		this.savingsNumber = original.savingsNumber + 1; // updates the savings number
		this.accountNumber = super.getAccountNumber() + "-" + this.savingsNumber; // assigns the savings number to the account number
		
	}
	
	public void postInterest() {
		double monthlyInterest = (super.getBalance() * rate) / 12; // converts the annual rate to monthly
		super.deposit(monthlyInterest); // deposits the interest using the superclass deposit function
	}
	
	@Override
	public String getAccountNumber() {
		return this.accountNumber; // overrides the superclass's getAccountNumber function with subclass's specialized account number
		}
	
}
