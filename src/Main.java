package AsgPack;

import java.io.IOException;
import java.util.LinkedList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;


public class Main {
    public static void main(String[] args) throws IOException {
        LinkedList<Account> accounts = new LinkedList<>();
        LinkedList<String> firstNames;
        LinkedList<String> lastNames;
        LinkedList<Integer> accountList;
        LinkedList<Integer> balanceList;

        String file = "C:\\Users\\USER\\Desktop\\Working\\Java Projects\\Assessment\\src\\AsgPack\\Accounts.csv";
        ReadAccounts readAccounts = new ReadAccounts(file);
        
        try {
        	firstNames = readAccounts.getFirstNames();
            lastNames = readAccounts.getLastNames();
            accountList = readAccounts.getAccounts();
            balanceList = readAccounts.getBalances();

            for (int i = 0; i < firstNames.size(); i++) {
                accounts.add(new Account(firstNames.get(i), lastNames.get(i), accountList.get(i), balanceList.get(i)));
            }
            
            for (Account account : accounts) {
                System.out.println("Account Holder: " + account.getFirstName() + " " + account.getLastName());
                System.out.println("Account Number: " + account.getAccountNum());
                System.out.println("Balance: " + account.getBalance());
                System.out.println();
            }

            for (Account account : accounts) {
            	System.out.println("Account Holder: " + account.getFirstName() + " " + account.getLastName());
                System.out.println("Account Number: " + account.getAccountNum());
                System.out.println("Balance before deposit: " + account.getBalance());
                account.deposit(100); 
                System.out.println("Balance after deposit: " + account.getBalance());
                account.withdraw(50); 
                System.out.println("Balance after withdrawal: " + account.getBalance());
                System.out.println();
            }
        } catch (IOException e) {
        	e.printStackTrace();
        	
        }
        
    }
}
class Customer {

    private String firstName;
    private String lastName;

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String FName) {
        firstName = FName;
    }

    public void setLastName(String LName) {
        lastName = LName;
    }
}

class Account extends Customer {

    private int balance;
    private int accountNumber;

    public Account(String FName, String LName, int accNum, int accBal) {
        setFirstName(FName);
        setLastName(LName);
        accountNumber = accNum;
        balance = accBal;
    }

    public int getBalance() {
        return balance;
    }

    public int getAccountNum() {
        return accountNumber;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public void withdraw(int amount) {
        balance -= amount;
    }
}

class Transaction {
    public void transfer(Account acc1, Account acc2, int amount) {
        acc1.withdraw(amount);
        acc2.deposit(amount);
    }
}

class ReadAccounts {
    private BufferedReader reader;
    private String url;

    public ReadAccounts(String URL) {
        this.url = URL;
    }

    public LinkedList<String> getFirstNames() throws IOException {
        LinkedList<String> firstNames = new LinkedList<>();
        reader = new BufferedReader(new FileReader(url));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            firstNames.add(data[0]);
        }
        reader.close();
        return firstNames;
    }

    public LinkedList<String> getLastNames() throws IOException {
        LinkedList<String> lastNames = new LinkedList<>();
        reader = new BufferedReader(new FileReader(url));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            lastNames.add(data[1]);
        }
        reader.close();
        return lastNames;
    }

    public LinkedList<Integer> getAccounts() throws IOException {
        LinkedList<Integer> accountList = new LinkedList<>();
        reader = new BufferedReader(new FileReader(url));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            accountList.add(Integer.parseInt(data[2]));
        }
        reader.close();
        return accountList;
    }

    public LinkedList<Integer> getBalances() throws IOException {
        LinkedList<Integer> balanceList = new LinkedList<>();
        reader = new BufferedReader(new FileReader(url));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            balanceList.add(Integer.parseInt(data[3]));
        }
        reader.close();
        return balanceList;
    }
}
