package bank;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {

	private String number;
	private String name;
	private double balance;
	private List<Operation> operations;
	
	public Account(String name, double balance) {
		this.number = Integer.toHexString((int)(Math.random() * 0xFFFF));
		this.name = name;
		this.balance = balance;
		this.operations = new ArrayList<>();
	}
	
	public String getNumber() {
		return number;
	}
	public String getName() {
		return name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double b) {
		this.balance=b;
	}
	
	public void deposit(double amount) {
	    balance += amount;
	    add(new Operation(Operation.DEPOSIT, amount, LocalDate.now()));
	}

	public void withdraw(double amount) {
	    if (amount > balance) {
	        System.out.println("Insufficient funds!");
	        return;
	    }
	    balance -= amount;
	    add(new Operation(Operation.WITHDRAW, amount, LocalDate.now()));
	}
	public void transfer(Account target, double amount) {
	    this.withdraw(amount);
	    target.deposit(amount);
	}
	
	
	public boolean add(Operation e) {
		return operations.add(e);
	}
	public boolean remove(Operation e) {
		return operations.remove(e);
	}
	
	public String bankStatement(LocalDate fromDate) {
	    String result = "Operations\n";
	    for (Operation op : operations) {
	        if (fromDate == null || !op.getDate().isBefore(fromDate))
	            result += op.toString() + "\n";
	    }
	    return result;
	}
	
	@Override
	public String toString() {
	    return "IBAN=" + number + " Name=" + name + " Balance=" + balance;
	}
}
