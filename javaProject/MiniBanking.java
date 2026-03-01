import java.util.*;

public class MiniBanking {
    private static Map<Long, Account> accounts = new HashMap<>();
    private static Account currentAccount = null;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        
        while (!exit) {
            if (currentAccount == null) {
                showMainMenu();
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        loginAccount();
                        break;
                    case 3:
                        exit = true;
                        System.out.println("Thank you for using our banking system!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } else {
                showAccountMenu();
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        currentAccount.deposit();
                        break;
                    case 2:
                        currentAccount.Withdraw();
                        break;
                    case 3:
                        currentAccount.checkBalance();
                        break;
                    case 4:
                        currentAccount.showTransactionHistory();
                        break;
                    case 5:
                        currentAccount = null;
                        System.out.println("Logged out successfully.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n===== Welcome to Mini Banking System =====");
        System.out.println("1. Create Account");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("==========================================");
    }
    
    private static void showAccountMenu() {
        System.out.println("\n===== Account Menu =====");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Transaction History");
        System.out.println("5. Logout");
        System.out.println("========================");
    }
    
    private static void createAccount() {
        System.out.println("\n----- Create New Account -----");
        
        String bankName = getStringInput("Enter Bank name: ");
        String accountHolderName = getStringInput("Enter Account holder Name: ");
        
        long mobileNumber;
        while (true) {
            mobileNumber = getLongInput("Enter mobile Number (10 digits): ");
            if (String.valueOf(mobileNumber).length() == 10) {
                if (accounts.containsKey(mobileNumber)) {
                    System.out.println("An account with this mobile number already exists.");
                    return;
                }
                break;
            } else {
                System.out.println("Mobile number must be 10 digits. Please try again.");
            }
        }
        
        String password;
        while (true) {
            password = getStringInput("Create a password (min 4 characters): ");
            if (password.length() >= 4) {
                break;
            } else {
                System.out.println("Password must be at least 4 characters long.");
            }
        }
        
        int initialAmount = getIntInput("Enter initial amount to deposit: ");
        
        Account newAccount = new Account(accountHolderName, bankName, mobileNumber, password, initialAmount);
        accounts.put(mobileNumber, newAccount);
        
        System.out.println("Congratulations! Your Account Creation is Successful.");
        System.out.println("Your account number is: " + mobileNumber);
    }
    
    private static void loginAccount() {
        System.out.println("\n----- Login to Your Account -----");
        
        long mobileNumber = getLongInput("Enter your mobile number: ");
        String password = getStringInput("Enter your password: ");
        
        if (accounts.containsKey(mobileNumber)) {
            Account account = accounts.get(mobileNumber);
            if (account.verifyPassword(password)) {
                currentAccount = account;
                System.out.println("Login successful! Welcome, " + account.AccountHolderName);
            } else {
                System.out.println("Incorrect password. Please try again.");
            }
        } else {
            System.out.println("No account found with this mobile number.");
        }
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.next();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
            }
        }
    }
    
    private static long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextLong();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
            }
        }
    }
}

class Account {
    String AccountHolderName;
    String BankName;
    long AccountNumber;
    long MobileNumber;
    private String password;
    private int Balance;
    private List<String> transactionHistory;
    
    public Account(String accountHolderName, String bankName, long mobileNumber, String password, int initialAmount) {
        this.AccountHolderName = accountHolderName;
        this.BankName = bankName;
        this.AccountNumber = mobileNumber; // Using mobile number as account number for simplicity
        this.MobileNumber = mobileNumber;
        this.password = password;
        this.Balance = initialAmount;
        this.transactionHistory = new ArrayList<>();
        addTransaction("Initial deposit: +" + initialAmount);
    }
    
    public boolean verifyPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    
    void Withdraw() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Amount To Withdraw: ");
        int WA = sc.nextInt();
        
        if (WA <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
            return;
        }
        
        if (WA <= Balance) {
            Balance -= WA;
            addTransaction("Withdrawal: -" + WA);
            System.out.println("Withdrawal of " + WA + " is Successful.");
            System.out.println("Remaining Balance: " + Balance);
        } else {
            System.out.println("Insufficient Balance.");
            System.out.println("Current Balance: " + Balance);
        }
    }
    
    public void deposit() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Amount To Deposit: ");
        int DA = sc.nextInt();
        
        if (DA <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
            return;
        }
        
        Balance += DA;
        addTransaction("Deposit: +" + DA);
        System.out.println("Your Amount Has been Successfully Deposited to Your Account.");
        System.out.println("Updated Balance: " + Balance);
    }
    
    public void checkBalance() {
        System.out.println("Current Balance: " + Balance);
    }
    
    public void showTransactionHistory() {
        System.out.println("\n----- Transaction History -----");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
        System.out.println("Current Balance: " + Balance);
        System.out.println("-------------------------------");
    }
    
    private void addTransaction(String transaction) {
        String timestamp = new Date().toString();
        transactionHistory.add(timestamp + " - " + transaction);
    }
}