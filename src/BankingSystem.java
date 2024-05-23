package AsgPack;
import java.awt.BorderLayout;

import java.awt.Color;

import java.awt.Dimension;

import java.awt.EventQueue;

import java.awt.Font;

import java.awt.Graphics;

import java.awt.Image;

import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;

import java.io.BufferedReader;

import java.io.FileReader;

import java.io.FileWriter;

import java.io.IOException;

import java.io.PrintWriter;

import java.util.ArrayList;

import javax.swing.ImageIcon;

import javax.swing.JButton;

import javax.swing.JComboBox;

import javax.swing.JFrame;

import javax.swing.JLabel;

import javax.swing.JOptionPane;

import javax.swing.JPanel;

import javax.swing.JScrollPane;

import javax.swing.JTable;

import javax.swing.JTextField;

import javax.swing.SwingConstants;

import javax.swing.border.EmptyBorder;

import javax.swing.table.DefaultTableModel;

public class BankingSystem extends JFrame {

  

private static final long serialVersionUID = 1L;

private JPanel contentPane;

private JPanel depositPanel;

private JPanel withdrawPanel;

private JPanel transferPanel;

private JPanel showallPanel;

private ArrayList<BankAccount> accounts;

private JTable table;

  

public static void main(String[] args) {

EventQueue.invokeLater(new Runnable() {

public void run() {

try {

BankingSystem frame = new BankingSystem();

frame.setVisible(true);

} catch (Exception e) {

e.printStackTrace();

}

}

});

}

  

public BankingSystem() {

setTitle("Banking System");

setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

setBounds(100, 100, 898, 528);

  

ImageIcon backgroundImageIcon = new ImageIcon("C:\\Users\\USER\\Desktop\\Working\\Java Projects\\Assessment\\src\\AsgPack\\bg.jpg");

Image backgroundImage = backgroundImageIcon.getImage();

Image scaledBackgroundImage = backgroundImage.getScaledInstance(898, 528, Image.SCALE_SMOOTH);

ImageIcon scaledBackgroundImageIcon = new ImageIcon(scaledBackgroundImage);

  

JLabel backgroundLabel = new JLabel(scaledBackgroundImageIcon);

backgroundLabel.setBounds(0, 0, 898, 528);

 

contentPane = new JPanel();

contentPane.setLayout(null); 

  

JLabel welcomeMsg = new JLabel("Welcome, Enjoy secure transaction with us!");

welcomeMsg.setHorizontalAlignment(SwingConstants.CENTER);

welcomeMsg.setForeground(new Color(0x555555));

welcomeMsg.setFont(new Font("Verdana 10", Font.BOLD, 25));

welcomeMsg.setBounds(92, -5, 710, 83);

contentPane.add(welcomeMsg);

  

JButton btnWithdraw = createButton("Withdraw", 523, 244);

btnWithdraw.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

showPanel(withdrawPanel);

}

});

contentPane.add(btnWithdraw);

  

JButton btnTransfer = createButton("Transfer", 233, 364);

btnTransfer.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

showPanel(transferPanel);

}

});

contentPane.add(btnTransfer);

  

JButton btnShowAccounts = createButton("Accounts", 523, 364);

btnShowAccounts.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

showPanel(showallPanel);

}

});

contentPane.add(btnShowAccounts);

  

JButton btnDeposit = createButton("Deposit", 233, 244);

btnDeposit.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

showPanel(depositPanel);

}

});

contentPane.add(btnDeposit);

  

showallPanel = createShowAllPanel();

depositPanel = createDepositPanel();

withdrawPanel = createWithdrawPanel();

transferPanel = createTransferPanel();


contentPane.add(backgroundLabel, new Integer(Integer.MIN_VALUE));

setContentPane(contentPane);

  

showPanel(contentPane);

}

  

private JButton createButton(String text, int x, int y) {

JButton button = new JButton(text);

button.setFont(new Font("Franklin Gothic Medium", Font.BOLD, 20));

button.setBackground(new Color(0x85C1E9 ));

button.setBounds(x, y, 125, 35);

return button;

}

  

private void showPanel(JPanel panel) {

contentPane.setVisible(panel == contentPane);

depositPanel.setVisible(panel == depositPanel);

withdrawPanel.setVisible(panel == withdrawPanel);

transferPanel.setVisible(panel == transferPanel);

showallPanel.setVisible(panel == showallPanel);

setContentPane(panel);

}

  

private JPanel createShowAllPanel() {

JPanel panel = new JPanel();

panel.setBackground(new Color(0x99BC85));

panel.setLayout(new BorderLayout());

  

accounts = new ArrayList<>();

try (BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\USER\\Desktop\\Working\\Java Projects\\Assessment\\src\\AsgPack\\Accounts.csv"))) {

String line;

while ((line = reader.readLine()) != null) {

String[] data = line.split(",");

String firstName = data[0];

String lastName = data[1];

int accountNumber = Integer.parseInt(data[2]);

int balance = Integer.parseInt(data[3]);

accounts.add(new BankAccount(firstName, lastName, accountNumber, balance));

}

} catch (IOException e) {

e.printStackTrace();

}

  

DefaultTableModel model = new DefaultTableModel();

model.addColumn("First Name");

model.addColumn("Last Name");

model.addColumn("Account Number");

model.addColumn("Balance");

for (BankAccount account : accounts) {

model.addRow(new Object[]{account.getFirstName(), account.getLastName(), account.getAccountNumber(), account.getBalance()});

}

  

table = new JTable(model);

JScrollPane scrollPane = new JScrollPane(table);

panel.add(scrollPane, BorderLayout.CENTER);

  

JButton btnGoToHomepage = createButton("Back", 5, 5);

btnGoToHomepage.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

showPanel(contentPane);

}

});

panel.add(btnGoToHomepage, BorderLayout.NORTH);

  

return panel;

}

  

private JPanel createDepositPanel() {

JPanel panel = new JPanel();

panel.setBackground(new Color(0x99BC85));

panel.setLayout(null);

panel.setBorder(null);

  

JLabel lblSelectAccount = new JLabel("Select Account:");

lblSelectAccount.setBounds(50, 50, 150, 30);

panel.add(lblSelectAccount);

  

JComboBox<String> accountComboBox = new JComboBox<>();

accountComboBox.setBounds(200, 50, 200, 30);

for (BankAccount account : accounts) {

accountComboBox.addItem(account.getFirstName() + " " + account.getLastName());

}

panel.add(accountComboBox);

  

JLabel lblEnterAmount = new JLabel("Enter Amount:");

lblEnterAmount.setBounds(50, 100, 150, 30);

panel.add(lblEnterAmount);

  

JTextField amountTextField = new JTextField();

amountTextField.setBounds(200, 100, 200, 30);

panel.add(amountTextField);

  

JButton btnDeposit = createButton("Deposit", 100, 150);

btnDeposit.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

int selectedIndex = accountComboBox.getSelectedIndex();

if (selectedIndex >= 0) {

BankAccount selectedAccount = accounts.get(selectedIndex);

int depositAmount = Integer.parseInt(amountTextField.getText());

selectedAccount.deposit(depositAmount);

updateAccountTable();

updateCSV();

JOptionPane.showMessageDialog(panel, "Deposit successful!");

} else {

JOptionPane.showMessageDialog(panel, "Please select an account.");

}

}

});

panel.add(btnDeposit);

  

JButton btnGoToHomepage = createButton("Back", 5, 5);

btnGoToHomepage.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

showPanel(contentPane);

}

});

panel.add(btnGoToHomepage);

  

return panel;

}

  

private JPanel createWithdrawPanel() {

JPanel panel = new JPanel();

panel.setBackground(new Color(0x99BC85));

panel.setLayout(null);

  

JLabel lblSelectAccount = new JLabel("Select Account:");

lblSelectAccount.setBounds(50, 50, 150, 30);

panel.add(lblSelectAccount);

  

JComboBox<String> accountComboBox = new JComboBox<>();

accountComboBox.setBounds(200, 50, 200, 30);

for (BankAccount account : accounts) {

accountComboBox.addItem(account.getFirstName() + " " + account.getLastName());

}

panel.add(accountComboBox);

  

JLabel lblEnterAmount = new JLabel("Enter Amount:");

lblEnterAmount.setBounds(50, 100, 150, 30);

panel.add(lblEnterAmount);

  

JTextField amountTextField = new JTextField();

amountTextField.setBounds(200, 100, 200, 30);

panel.add(amountTextField);

  

JButton btnWithdraw = createButton("Withdraw", 100, 150);

btnWithdraw.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

int selectedIndex = accountComboBox.getSelectedIndex();

if (selectedIndex >= 0) {

BankAccount selectedAccount = accounts.get(selectedIndex);

int withdrawAmount = Integer.parseInt(amountTextField.getText());

if (selectedAccount.getBalance() >= withdrawAmount) {

selectedAccount.withdraw(withdrawAmount);

updateAccountTable();

updateCSV();

JOptionPane.showMessageDialog(panel, "Withdrawal successful!");

} else {

JOptionPane.showMessageDialog(panel, "Insufficient balance.");

}

} else {

JOptionPane.showMessageDialog(panel, "Please select an account.");

}

}

});

panel.add(btnWithdraw);

  

JButton btnGoToHomepage = createButton("Back", 5, 5);

btnGoToHomepage.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

showPanel(contentPane);

}

});

panel.add(btnGoToHomepage);

  

return panel;

}

  

private JPanel createTransferPanel() {

JPanel panel = new JPanel();

panel.setBackground(new Color(0x99BC85));

panel.setLayout(null);

  

JLabel lblSelectSourceAccount = new JLabel("From:");

lblSelectSourceAccount.setBounds(50, 50, 200, 30);

panel.add(lblSelectSourceAccount);

  

JComboBox<String> sourceAccountComboBox = new JComboBox<>();

sourceAccountComboBox.setBounds(250, 50, 200, 30);

for (BankAccount account : accounts) {

sourceAccountComboBox.addItem(account.getFirstName() + " " + account.getLastName());

}

panel.add(sourceAccountComboBox);

  

JLabel lblSelectDestinationAccount = new JLabel("To:");

lblSelectDestinationAccount.setBounds(50, 100, 200, 30);

panel.add(lblSelectDestinationAccount);

  

JComboBox<String> destinationAccountComboBox = new JComboBox<>();

destinationAccountComboBox.setBounds(250, 100, 200, 30);

for (BankAccount account : accounts) {

destinationAccountComboBox.addItem(account.getFirstName() + " " + account.getLastName());

}

panel.add(destinationAccountComboBox);

  

JLabel lblEnterAmount = new JLabel("Enter Amount:");

lblEnterAmount.setBounds(50, 150, 150, 30);

panel.add(lblEnterAmount);

  

JTextField amountTextField = new JTextField();

amountTextField.setBounds(250, 150, 200, 30);

panel.add(amountTextField);

  

JButton btnTransfer = createButton("Transfer", 150, 200);

btnTransfer.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

int sourceIndex = sourceAccountComboBox.getSelectedIndex();

int destinationIndex = destinationAccountComboBox.getSelectedIndex();

if (sourceIndex >= 0 && destinationIndex >= 0) {

BankAccount sourceAccount = accounts.get(sourceIndex);

BankAccount destinationAccount = accounts.get(destinationIndex);

int transferAmount = Integer.parseInt(amountTextField.getText());

if (sourceAccount.getBalance() >= transferAmount) {

sourceAccount.withdraw(transferAmount);

destinationAccount.deposit(transferAmount);

updateAccountTable();

updateCSV();

JOptionPane.showMessageDialog(panel, "Transfer successful!");

} else {

JOptionPane.showMessageDialog(panel, "Insufficient balance.");

}

} else {

JOptionPane.showMessageDialog(panel, "Please select source and destination accounts.");

}

}

});

panel.add(btnTransfer);

  

JButton btnGoToHomepage = createButton("Back", 5, 5);

btnGoToHomepage.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

showPanel(contentPane);

}

});

panel.add(btnGoToHomepage);

  

return panel;

}

  

private void updateAccountTable() {

DefaultTableModel model = (DefaultTableModel) table.getModel();

model.setRowCount(0);

for (BankAccount account : accounts) {

model.addRow(new Object[]{account.getFirstName(), account.getLastName(), account.getAccountNumber(), account.getBalance()});

}

}

  

private void updateCSV() {

try (PrintWriter writer = new PrintWriter(new FileWriter("C:\\Users\\USER\\Desktop\\Working\\Java Projects\\Assessment\\src\\AsgPack\\Accounts.csv"))) {

for (BankAccount account : accounts) {

writer.println(account.getFirstName() + "," + account.getLastName() + "," + account.getAccountNumber() + "," + account.getBalance());

}

} catch (IOException e) {

e.printStackTrace();

}

}

  

private class BankAccount {

private String firstName;

private String lastName;

private int accountNumber;

private int balance;

  

public BankAccount(String firstName, String lastName, int accountNumber, int balance) {

this.firstName = firstName;

this.lastName = lastName;

this.accountNumber = accountNumber;

this.balance = balance;

}

  

public String getFirstName() {

return firstName;

}

  

public String getLastName() {

return lastName;

}

  

public int getAccountNumber() {

return accountNumber;

}

  

public int getBalance() {

return balance;

}

  

public void deposit(int amount) {

balance += amount;

}

  

public void withdraw(int amount) {

balance -= amount;

}

}

}