package bank;
import java.util.ArrayList;
import java.util.List;

public class Bank {

    // FIX 1: eager initialization — simple and thread-safe
    private static Bank instance = new Bank();
    private String name;
    private List<Account> accounts;

    private Bank() {
        accounts = new ArrayList<>();
    }

    public static Bank getInstance() {
        return instance;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Account> getAccounts() { return accounts; }

    // FIX 2: renamed from LookFor() to follow Java naming conventions
    public Account findByNumber(String number) {
        for (Account a : accounts) {
            if (a.getNumber().equals(number)) return a;
        }
        return null;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void makeSimulation() {
        accounts.add(new CurrentAccount("El Atlassi Marwa", 1900, 500));
        accounts.add(new SavingAccount("Rguig Hind", 5000, 0.02));
        accounts.add(new CurrentAccount("Haigoun Rim", 3000, 10));
        accounts.add(new SavingAccount("Taouil Ghita", 2000, 0.05));
        accounts.add(new CurrentAccount("Mehiriz Sara", 1700, 1000));

        String[] types = {"DEPOSIT", "WITHDRAW", "TRANSFER"};
        for (int i = 0; i < 10; i++) {
            int randomType = (int)(Math.random() * 3);
            int randomAccount = (int)(Math.random() * accounts.size());
            double randomAmount = Math.round(Math.random() * 1000 * 10.0) / 10.0;
            Account acc = accounts.get(randomAccount);
            if (types[randomType].equals("DEPOSIT")) {
                acc.deposit(randomAmount);
            } else if (types[randomType].equals("WITHDRAW")) {
                acc.withdraw(randomAmount);
            } else {
                int otherIndex;
                do {
                    otherIndex = (int)(Math.random() * accounts.size());
                } while (otherIndex == randomAccount);
                acc.transfer(accounts.get(otherIndex), randomAmount);
            }
        }
    }

    // FIX 3: toString() now shows all accounts, no crash on empty list
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bank: " + name + "\n");
        for (Account a : accounts)
            sb.append(a.toString()).append("\n");
        return sb.toString();
    }
}