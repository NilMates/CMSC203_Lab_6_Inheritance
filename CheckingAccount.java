package Lab6Inheritance;

public class CheckingAccount extends BankAccount {
	
	final double FEE = 0.15;
	
	public CheckingAccount(String name, double startingBalance) {
		super(name, startingBalance); // calls the super class constructor
		String newAccountNumber = super.getAccountNumber() + "-10"; // assigns the -10 extension
		super.setAccountNumber(newAccountNumber); // uses the mutator method to set the new AccountNumber as the account number		
	}
	
	
	@Override
	public boolean withdraw(double amount) {
		double withdrawal = amount + FEE; // adds the fee surcharge
		return super.withdraw(withdrawal); // calls the withdraw method with the updated value
		
	}

}
