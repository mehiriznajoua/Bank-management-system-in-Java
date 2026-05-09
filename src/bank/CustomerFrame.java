package bank;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;

public class CustomerFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private Account account;
    private JLabel balanceLabel;
    private JTextArea textArea;

    public CustomerFrame(Account account) {
        this.account = account;

        setTitle("Customer Panel - " + account.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 450);

        JPanel contentPane = new JPanel(new BorderLayout(5, 5));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        // ── Top: account info ─────────────────────────────────
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setBorder(new TitledBorder("Account Info"));
        JLabel nameLabel = new JLabel("Name: " + account.getName() + "   |   IBAN: " + account.getNumber());
        balanceLabel = new JLabel("Balance: " + account.getBalance());
        infoPanel.add(nameLabel);
        infoPanel.add(Box.createHorizontalStrut(20));
        infoPanel.add(balanceLabel);
        contentPane.add(infoPanel, BorderLayout.NORTH);

        // ── Center: bank statement ────────────────────────────
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(new TitledBorder("Bank Statement"));
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        centerPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        contentPane.add(centerPanel, BorderLayout.CENTER);

        // ── Bottom: action buttons ────────────────────────────
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        bottomPanel.setBorder(new TitledBorder("Operations"));

        JButton btnDeposit  = new JButton("Deposit");
        JButton btnWithdraw = new JButton("Withdraw");
        JButton btnTransfer = new JButton("Transfer");
        JButton btnStatement = new JButton("Refresh Statement");
        JButton btnExit     = new JButton("Exit");

        bottomPanel.add(btnDeposit);
        bottomPanel.add(btnWithdraw);
        bottomPanel.add(btnTransfer);
        bottomPanel.add(btnStatement);
        bottomPanel.add(btnExit);
        contentPane.add(bottomPanel, BorderLayout.SOUTH);

        // ── Events ────────────────────────────────────────────
        btnDeposit.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter deposit amount:");
            if (input == null) return;
            try {
                double amount = Double.parseDouble(input);
                if (amount <= 0) { JOptionPane.showMessageDialog(this, "Amount must be positive."); return; }
                account.deposit(amount);
                refreshUI();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        });

        btnWithdraw.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter withdrawal amount:");
            if (input == null) return;
            try {
                double amount = Double.parseDouble(input);
                if (amount <= 0) { JOptionPane.showMessageDialog(this, "Amount must be positive."); return; }
                account.withdraw(amount);
                refreshUI();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        });

        btnTransfer.addActionListener(e -> {
            Bank bank = Bank.getInstance();
            String targetIban = JOptionPane.showInputDialog(this, "Enter target IBAN:");
            if (targetIban == null) return;
            Account target = bank.findByNumber(targetIban.trim());
            if (target == null) {
                JOptionPane.showMessageDialog(this, "Account not found.");
                return;
            }
            if (target == account) {
                JOptionPane.showMessageDialog(this, "Cannot transfer to your own account.");
                return;
            }
            String input = JOptionPane.showInputDialog(this, "Enter transfer amount:");
            if (input == null) return;
            try {
                double amount = Double.parseDouble(input);
                if (amount <= 0) { JOptionPane.showMessageDialog(this, "Amount must be positive."); return; }
                account.transfer(target, amount);
                refreshUI();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        });

        btnStatement.addActionListener(e -> refreshUI());
        btnExit.addActionListener(e -> dispose());

        refreshUI();
    }

    private void refreshUI() {
        balanceLabel.setText("Balance: " + account.getBalance());
        textArea.setText(account.bankStatement(LocalDate.now().minusMonths(1)));
    }
}