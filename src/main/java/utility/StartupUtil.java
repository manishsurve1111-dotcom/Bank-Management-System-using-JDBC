package utility;

import dao.AccountDao;
import dao.AdminDao;
import dao.CustomerDao;
import dao.TransactionDao;
import model.*;
import service.AuthService;
import service.BankService;

import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class StartupUtil {

    private static Scanner scanner;

    private final AdminDao adminDao;
    private final CustomerDao customerDao;
    private final TransactionDao transactionDao;
    private final AuthService authService;
    private final AccountDao accountDao;
    private final BankService bankService;


    public StartupUtil() {
        this.scanner = new Scanner(System.in);
        this.customerDao = new CustomerDao();
        this.adminDao = new AdminDao();
        this.transactionDao = new TransactionDao();
        this.authService = new AuthService(adminDao, customerDao, transactionDao);
        this.accountDao = new AccountDao();
        this.bankService = new BankService();
    }


    public void start() {

        while (true) {

            System.out.println("\n===== Bank Application =====");
            System.out.println("1. Sign Up");
            System.out.println("2. Admin Sign In");
            System.out.println("3. Sign In ");

            try {

                int choice = readInt("Choose option: ");

                switch (choice) {

                    case 1 -> customerRegister();

                    case 2 -> adminLogin();

                    case 3 -> customerLogin();
                    case 0 -> {
                        System.out.println("Logging out...");
                        return;
                    }
                    default -> System.out.println("Invalid Choice");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }
    }

    public static String readLine(String label) {
        System.out.print(label);
        return scanner.nextLine();
    }

    public static int readInt(String label) {
        return Integer.parseInt(readLine(label));
    }

    public long readLong(String label) {
        return Long.parseLong(readLine(label));
    }

    public boolean readBoolean(String label) {
        return Boolean.parseBoolean(readLine(label));
    }

    public void adminLogin() throws Exception {

        Admin admin = authService.adminLogin(readLine("Email : "), readLine("Password : "));

        if (admin == null) {
            System.out.println("Invalid Admin");
            return;
        }
        System.out.println("Login Successful");

        adminMenu(admin);
    }

    public void customerRegister() throws Exception {

        String name = readLine("Name : ");
        String email = readLine("Email : ");
        String password = readLine("Password : ");

        Customer customer = customerDao.createCustomer(name, email, password);

        System.out.println("Customer Registered Successfully");
        System.out.println("Customer Id : " + customer.getCustomerId());


        System.out.println("\nChoose Branch:");
        System.out.println("1. Thane");
        System.out.println("2. Ghansoli");
        System.out.println("3. Vashi");

        int choice = readInt("Choose : ");

        Branch branch;

        switch (choice) {
            case 1 -> branch = Branch.THANE;
            case 2 -> branch = Branch.GHANSOLI;
            case 3 -> branch = Branch.VASHI;
            default -> throw new IllegalArgumentException("Invalid Branch");
        }

        System.out.println("Your Account Number :"+ AccountUtil.generateAccountNumber(customer.getCustomerId()));

        Account account = accountDao.createAccount(customer, branch);

        System.out.println("--------------------------------");
        System.out.println("Registration Successful");
        System.out.println("Customer ID   : " + customer.getCustomerId());
        System.out.println("Account No    : " + account.getAccountNo());
        System.out.println("Branch        : " + account.getBranch());
        System.out.println("IFSC Code     : " + account.getIfscCode());
        System.out.println("--------------------------------");
    }

    public void customerLogin() throws SQLException, NoSuchAlgorithmException {
        Customer customer = authService.customerLogin(readLine("Email :"), readLine("Password :"));

        if (customer == null) {
            System.out.println("Invalid Customer");
            return;
        }
        System.out.println("Customer Login SuccessFul");
        customerMenu(customer);

    }

    private void customerMenu(Customer customer) throws SQLException {

        while (true) {
            System.out.println("Customer Menu :" + customer.getName());
            System.out.println("1. Deposit Amount");
            System.out.println("2. Withdraw Amount");
            System.out.println("3. My Profiles");
            System.out.println("4. Check Account Balance");
            System.out.println("5. Transaction History");
            System.out.println("0. Logout");

            int choice = readInt("choose :");

            switch (choice) {

                case 1 -> {
                    double amount = readLong("Amount :");
                    Account account = accountDao.findByCustomerId(customer.getCustomerId());

                    bankService.deposit(account.getAccountNo(), amount);

                    System.out.println("Amount Deposit Successfully");
                }

                case 2 -> {
                    double amount = readLong("Amount :");
                    Account account = accountDao.findByCustomerId(customer.getCustomerId());

                    bankService.withdraw(account.getAccountNo(), amount);

                }

                case 3 -> {

                    Account account = bankService.viewProfile(customer);

                    System.out.println("\n===== My Profile =====");
                    System.out.println("Customer Id : " + customer.getCustomerId());
                    System.out.println("Name        : " + customer.getName());
                    System.out.println("Email       : " + customer.getEmail());

                    System.out.println("------------------------------");

                    System.out.println("Account No  : " + account.getAccountNo());
                    System.out.println("Branch      : " + account.getBranch());
                    System.out.println("IFSC Code   : " + account.getIfscCode());
                    System.out.println("Balance     : ₹" + account.getBalance());
                    System.out.println("Created At  : " + account.getCreatedAt());
                }
                case 4 -> {
                    Account account = accountDao.findByCustomerId(customer.getCustomerId());
                    System.out.println("Balance : " + account.getBalance());
                }

                case 5 -> {

                    List<BankTransaction> list = bankService.transactionHistory(customer);

                    if (list.isEmpty()) {
                        System.out.println("No Transactions Found.");
                    } else {

                        System.out.println("\n========= Transaction History =========");

                        for (BankTransaction transaction : list) {

                            System.out.println("---------------------------------------");
                            System.out.println("Transaction Id : " + transaction.getTransactionId());
                            System.out.println("Type           : " + transaction.getType());
                            System.out.println("Amount         : ₹" + transaction.getAmount());
                            System.out.println("Balance        : ₹" + transaction.getBalance());
                            System.out.println("Status         : " + transaction.getStatus());
                            System.out.println("Reason         : " + transaction.getReason());
                            System.out.println("Date           : " + transaction.getTransactionAt());
                        }
                    }
                }

                case 0 -> {
                    System.out.println("Logout Successfully...");
                    return;
                }
            }
        }
    }

    private void adminMenu(Admin admin) throws Exception {

        while (true) {

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("Welcome : " + admin.getName());
            System.out.println("1. View All Customers");
            System.out.println("2. View All Accounts");
            System.out.println("3. View All Transactions");
            System.out.println("0. Logout");

            int choice = readInt("Choose : ");

            switch (choice) {

                case 1 -> viewAllCustomers();

                case 2 -> viewAllAccounts();

                case 3 -> viewAllTransactions();


                case 0 -> {
                    System.out.println("Admin Logout Successfully");
                    return;
                }

                default -> System.out.println("Invalid Choice");
            }
        }
    }

    private void viewAllCustomers() throws Exception {

        List<Customer> customers = bankService.getAllCustomers();

        for (Customer customer : customers) {

            System.out.println("--------------------------------");
            System.out.println("Customer Id : " + customer.getCustomerId());
            System.out.println("Name        : " + customer.getName());
            System.out.println("Email       : " + customer.getEmail());
        }
    }

    private void viewAllAccounts() throws Exception {

        List<Account> accounts = bankService.getAllAccounts();

        for (Account account : accounts) {

            System.out.println("--------------------------------");
            System.out.println("Account No : " + account.getAccountNo());
            System.out.println("Customer Id: " + account.getCustomerId());
            System.out.println("Branch     : " + account.getBranch());
            System.out.println("IFSC       : " + account.getIfscCode());
            System.out.println("Balance    : " + account.getBalance());
        }
    }


    private void viewAllTransactions() throws Exception {

        List<BankTransaction> list = bankService.getAllTransactions();

        for (BankTransaction transaction : list) {

            System.out.println("--------------------------------");
            System.out.println("Transaction Id : " + transaction.getTransactionId());
            System.out.println("Account No     : " + transaction.getAccountNo());
            System.out.println("Type           : " + transaction.getType());
            System.out.println("Amount         : " + transaction.getAmount());
            System.out.println("Balance        : " + transaction.getBalance());
            System.out.println("Status         : " + transaction.getStatus());
            System.out.println("Reason         : " + transaction.getReason());
            System.out.println("Date           : " + transaction.getTransactionAt());
        }
    }
}