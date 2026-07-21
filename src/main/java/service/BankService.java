package service;

import dao.AccountDao;
import dao.CustomerDao;
import dao.TransactionDao;
import model.*;


import java.sql.SQLException;
import java.util.List;

public class BankService {

    private final AccountDao accountDao = new AccountDao();
    private final TransactionDao transactionDao = new TransactionDao();
    private final CustomerDao customerDao=new CustomerDao();


    public void deposit(String account_no,double amount) throws SQLException
    {

        Account account=accountDao.findByAccountNo(account_no);

        if(account == null)
        {
            System.out.println("Account is Not found");
        }

        double newBalance=account.getBalance().doubleValue() + amount;

        accountDao.updateBalance(account_no,newBalance);

        transactionDao.addTransaction(account, TransactionType.DEPOSIT,amount,newBalance,
                TransactionStatus.SUCCESS,"Cash Deposit") ;

    }

    public void withdraw(String accountNo, double amount) throws SQLException {

        Account account = accountDao.findByAccountNo(accountNo);

        if (account == null) {
            throw new SQLException("Account not found.");
        }

        double currentBalance = account.getBalance().doubleValue();

        if (amount <= currentBalance) {
            double newBalance = currentBalance - amount;
            accountDao.updateBalance(accountNo, newBalance);

            transactionDao.addTransaction(account, TransactionType.WITHDRAW, amount, newBalance,
                    TransactionStatus.SUCCESS,
                    "Cash Withdraw");
            System.out.println("Withdraw Successful.");
        }
        else
        {
            System.out.println("Insufficient Balance.");
        }
    }

    public Account viewProfile(Customer customer) throws SQLException {

        return accountDao.findByCustomerId(customer.getCustomerId());
    }


    public List<BankTransaction> transactionHistory(Customer customer) throws SQLException {

        Account account = accountDao.findByCustomerId(customer.getCustomerId());

        return transactionDao.findByAccountNo(account.getAccountNo());
    }

    public List<Customer> getAllCustomers() throws SQLException {
        return customerDao.findAll();
    }

    public List<Account> getAllAccounts() throws SQLException {
        return accountDao.findAllAccount();
    }

    public List<BankTransaction> getAllTransactions() throws SQLException {
        return transactionDao.findAll();
    }
}
