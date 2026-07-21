package service;

import dao.AdminDao;
import dao.CustomerDao;
import dao.TransactionDao;
import model.Admin;
import model.Customer;
import utility.PasswordUtil;

import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;

public class AuthService {

    private final AdminDao adminDao;
    private final CustomerDao customerDao;
    private final TransactionDao transactionDao;

    public AuthService(AdminDao adminDao, CustomerDao customerDao, TransactionDao transactionDao) {
        this.adminDao = adminDao;
        this.customerDao = customerDao;
        this.transactionDao = transactionDao;
    }

    //admin login
   public Admin adminLogin(String email,String password) throws SQLException, NoSuchAlgorithmException {
    return adminDao.findByEmailAndPassword(email, PasswordUtil.hash(password));
}


    // customer login
    public Customer customerLogin(String email,String passwordHash ) throws NoSuchAlgorithmException, SQLException {
        return customerDao.findByEmailAndPassword(email,PasswordUtil.hash(passwordHash));
    }


}
