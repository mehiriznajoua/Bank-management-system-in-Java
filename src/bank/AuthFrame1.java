package bank;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AuthFrame1 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextField loginField;
    private JPasswordField passwordField;
    private JLabel statusLabel;
    private Bank bank;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Bank bank = Bank.getInstance();
                bank.setName("SimBank");
                bank.makeSimulation();
                new AuthFrame1(bank).setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public AuthFrame1(Bank bank) {
        this.setBank(bank);

        setTitle("SimBank");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 408, 300);

        JPanel contentPane = new JPanel(new BorderLayout(5, 5));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        JPanel topPanel = new JPanel(null);
        topPanel.setBorder(BorderFactory.createTitledBorder("Authentification"));
        topPanel.setPreferredSize(new Dimension(380, 185));

        JLabel lblLogin = new JLabel("Login");
        lblLogin.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblLogin.setBounds(58, 35, 60, 22);
        topPanel.add(lblLogin);

        loginField = new JTextField();
        loginField.setBounds(160, 35, 170, 22);
        topPanel.add(loginField);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblPassword.setBounds(58, 75, 70, 22);
        topPanel.add(lblPassword);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 75, 170, 22);
        topPanel.add(passwordField);

        JButton btnOK = new JButton("OK");
        btnOK.setBounds(160, 125, 55, 25);
        topPanel.add(btnOK);

        JButton btnCancel = new JButton("Cancel");
        btnCancel.setBounds(254, 125, 76, 25);
        topPanel.add(btnCancel);

        contentPane.add(topPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Status"));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Tahoma", Font.PLAIN, 11));
        statusLabel.setBorder(new EmptyBorder(4, 6, 4, 6));
        bottomPanel.add(statusLabel, BorderLayout.CENTER);

        contentPane.add(bottomPanel, BorderLayout.SOUTH);

        btnOK.addActionListener(e -> authenticate());
        btnCancel.addActionListener(e -> dispose());
        loginField.addActionListener(e -> authenticate());
        passwordField.addActionListener(e -> authenticate());
    }

    private void authenticate() {
        String login    = loginField.getText().trim();
        // FIX: password logic was inverted — now correctly checks for "admin123"
        String password = new String(passwordField.getPassword());

        if (login.equals("a")) {
            if (!password.equals("admin123")) {
                statusLabel.setForeground(Color.RED);
                statusLabel.setText("Incorrect password.");
                return;
            }
            statusLabel.setForeground(new Color(0, 128, 0));
            statusLabel.setText("Admin authentication successful.");
            Timer t = new Timer(800, ev -> {
                dispose();
                new AdminFrame().setVisible(true);
            });
            t.setRepeats(false);
            t.start();

        } else if (login.equals("c")) {
            if (!password.equals("customer123")) {
                statusLabel.setForeground(Color.RED);
                statusLabel.setText("Incorrect password.");
                return;
            }
            statusLabel.setForeground(new Color(0, 128, 0));
            statusLabel.setText("Customer authentication successful.");
            Timer t = new Timer(800, ev -> {
                dispose();
                Account account = Bank.getInstance().getAccounts().get(0);
                new CustomerFrame(account).setVisible(true);
            });
            t.setRepeats(false);
            t.start();

        } else {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("Unknown user. Use 'a' (admin) or 'c' (customer).");
        }
    }

	public Bank getBank() {
		return bank;
	}

	public void setBank(Bank bank) {
		this.bank = bank;
	}
}