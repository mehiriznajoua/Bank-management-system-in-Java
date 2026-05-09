package bank;

public class Main {
	public static void main(String[] args) {
        Bank bank = Bank.getInstance();
        bank.setName("SimBank");
        bank.makeSimulation();
        new AdminFrame().setVisible(true);
    }

}
