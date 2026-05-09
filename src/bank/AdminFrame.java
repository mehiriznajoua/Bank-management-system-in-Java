package bank;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AdminFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;
    private JTextField textField_1;
    private JTextArea textArea;
    private Bank bank = Bank.getInstance();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                new AdminFrame().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public AdminFrame() {
        setTitle("Admin Panel - " + bank.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        JPanel leftPanel = new JPanel();
        leftPanel.setBorder(new TitledBorder(null, "New Account", TitledBorder.LEADING, TitledBorder.TOP, null, null));
        contentPane.add(leftPanel, BorderLayout.WEST);
        leftPanel.setLayout(new GridLayout(0, 2, 5, 5));
        leftPanel.setPreferredSize(new java.awt.Dimension(220, 0));

        leftPanel.add(new JLabel("Name"));
        textField = new JTextField();
        leftPanel.add(textField);

        leftPanel.add(new JLabel("Balance"));
        textField_1 = new JTextField();
        leftPanel.add(textField_1);

        leftPanel.add(new JLabel("Account Type"));
        JComboBox<String> comboBox = new JComboBox<>(new String[]{"Current", "Saving"});
        leftPanel.add(comboBox);

        leftPanel.add(new JLabel()); leftPanel.add(new JLabel());

        // FIX: wired up Create button
        JButton btnCreate = new JButton("Create Account");
        btnCreate.addActionListener(e -> {
            String name = textField.getText().trim();
            String balanceStr = textField_1.getText().trim();
            if (name.isEmpty() || balanceStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }
            try {
                double balance = Double.parseDouble(balanceStr);
                String type = (String) comboBox.getSelectedItem();
                Account acc = type.equals("Current")
                    ? new CurrentAccount(name, balance, 500)
                    : new SavingAccount(name, balance, 0.02);
                bank.addAccount(acc);
                refreshList();
                textField.setText("");
                textField_1.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Balance must be a number.");
            }
        });
        leftPanel.add(btnCreate);
        leftPanel.add(new JLabel());

        // FIX: wired up Exit button
        JButton btnExit = new JButton("Exit");
        btnExit.addActionListener(e -> dispose());
        leftPanel.add(btnExit);

        JPanel rightPanel = new JPanel();
        rightPanel.setBorder(new TitledBorder(null, "Accounts List", TitledBorder.LEADING, TitledBorder.TOP, null, null));
        contentPane.add(rightPanel, BorderLayout.CENTER);
        rightPanel.setLayout(new BorderLayout(0, 0));

        textArea = new JTextArea();
        textArea.setEditable(false);
        rightPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);

        refreshList();
    }

    private void refreshList() {
        StringBuilder sb = new StringBuilder();
        for (Account a : bank.getAccounts())
            sb.append(a.toString()).append("\n");
        textArea.setText(sb.toString());
    }
}