import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class BankSystem extends JFrame implements ActionListener {

    JTextField nameField, accField, amountField;
    JTextArea output;
    double balance = 0;

    JButton createBtn, depositBtn, withdrawBtn, balanceBtn, saveBtn;

    public BankSystem() {

        setTitle("Bank Management System");
        setSize(550, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ===== HEADER =====
        JLabel title = new JLabel("Bank Management System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setOpaque(true);
        title.setBackground(new Color(30, 136, 229));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Account Details"));
        formPanel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        nameField = new JTextField();
        accField = new JTextField();
        amountField = new JTextField();

        formPanel.add(new JLabel("Account Holder Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Account Number:"));
        formPanel.add(accField);
        formPanel.add(new JLabel("Amount:"));
        formPanel.add(amountField);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 8, 8));

        createBtn = new JButton("Create");
        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");
        balanceBtn = new JButton("Balance");
        saveBtn = new JButton("Save");

        JButton[] buttons = { createBtn, depositBtn, withdrawBtn, balanceBtn, saveBtn };

        for (JButton btn : buttons) {
            btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btn.setFocusPainted(false);
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(topPanel, BorderLayout.CENTER);

        // ===== OUTPUT AREA =====
        output = new JTextArea();
        output.setFont(new Font("Consolas", Font.PLAIN, 14));
        output.setEditable(false);
        output.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(BorderFactory.createTitledBorder("Transaction Log"));

        add(scroll, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getSource() == createBtn) {
                output.setText("Account Created Successfully\n");
                output.append("Name: " + nameField.getText() + "\n");
                output.append("Account No: " + accField.getText() + "\n");
                balance = 0;
            }

            else if (e.getSource() == depositBtn) {
                double amt = Double.parseDouble(amountField.getText());
                if (amt <= 0) throw new Exception();
                balance += amt;
                output.append("Deposited: ₹" + amt + "\n");
            }

            else if (e.getSource() == withdrawBtn) {
                double amt = Double.parseDouble(amountField.getText());
                if (amt > balance) {
                    JOptionPane.showMessageDialog(this, "Insufficient Balance");
                } else {
                    balance -= amt;
                    output.append("Withdrawn: ₹" + amt + "\n");
                }
            }

            else if (e.getSource() == balanceBtn) {
                output.append("Current Balance: ₹" + balance + "\n");
            }

            else if (e.getSource() == saveBtn) {
                FileWriter fw = new FileWriter("bankdata.txt");
                fw.write(output.getText());
                fw.close();
                JOptionPane.showMessageDialog(this, "Data Saved Successfully");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    public static void main(String[] args) {
        new BankSystem();
    }
}
