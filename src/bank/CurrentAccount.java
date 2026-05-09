package bank;

public class CurrentAccount extends Account {

	private double creditLimit;
	public CurrentAccount(String name, double balance, double creditLimit) {
		super(name, balance);
		this.creditLimit = creditLimit;
	}
	@Override 
	public void withdraw(double amount) {
		 if (amount > getBalance() + creditLimit) {
		        System.out.println("Insufficient funds!");
		    } else {
		        setBalance(getBalance() - amount);
		        add(new Operation(Operation.WITHDRAW, amount, java.time.LocalDate.now()));
		    }
	}
	public String toString() {
		 return "IBAN= " + getNumber() + " Name= " + getName() 
         + " Balance= " + getBalance() 
         + " (" + creditLimit + " authorized)";
	}
}
