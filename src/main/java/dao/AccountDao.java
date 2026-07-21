package dao;

import config.DatabaseConnection;
import model.Account;
import model.Branch;
import model.Customer;
import utility.AccountUtil;

import javax.xml.crypto.Data;
import java.awt.dnd.DropTarget;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AccountDao {

    public Account createAccount(Customer customer, Branch branch)
            throws SQLException {

        String sql =
                "INSERT INTO account(account_no, customer_id, ifsc_code, branch, balance) VALUES(?,?,?,?,?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            String accountNo =
                    AccountUtil.generateAccountNumber(customer.getCustomerId());

            statement.setString(1, accountNo);
            statement.setInt(2, customer.getCustomerId());
            statement.setString(3, branch.getIfsc());
            statement.setString(4, branch.getBranchName());
            statement.setDouble(5, 0.0);

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {

                if (keys.next()) {

                    Account account = findById(keys.getLong(1));

                    if (account == null) {
                        throw new SQLException("Failed to load account");
                    }

                    return account;
                }

                throw new SQLException("Account creation failed.");
            }
        }
    }

    private Account findById(long account_id) throws SQLException {

        String sql="select * from account where account_id=?";

        try(Connection connection=DatabaseConnection.getConnection();
            PreparedStatement statement=connection.prepareStatement(sql))
        {
            statement.setLong(1,account_id);

            try(ResultSet resultSet=statement.executeQuery())
            {
                return resultSet.next() ? map(resultSet) : null;
            }
        }

    }



    public Account map(ResultSet resultSet) throws SQLException {
        return new Account(

                resultSet.getString("account_no"),
                resultSet.getInt("customer_id"),
                resultSet.getString("ifsc_code"),
                resultSet.getString("branch"),
                resultSet.getBigDecimal("balance"),
                resultSet.getTimestamp("created_at")
        );
    }

    public Account findByAccountNo(String account_no) throws SQLException
    {
        String sql="select * from account where account_no=?";

        try(Connection connection=DatabaseConnection.getConnection();
        PreparedStatement statement=connection.prepareStatement(sql))
        {
            statement.setString(1,account_no);

            try(ResultSet resultSet=statement.executeQuery())
            {
                return resultSet.next() ? map(resultSet) : null;
            }
        }
    }

    public Account findByCustomerId(int customer_id) throws SQLException {

        String sql="select * from account where customer_id=?";

        try(Connection connection=DatabaseConnection.getConnection();
            PreparedStatement statement=connection.prepareStatement(sql))
        {
            statement.setInt(1,customer_id);

            try(ResultSet resultSet=statement.executeQuery())
            {
                return resultSet.next() ? map(resultSet) : null;
            }
        }

    }

    public void updateBalance(String accountNo, double balance) throws SQLException {

        String sql = "UPDATE account SET balance=? WHERE account_no=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, balance);
            statement.setString(2, accountNo);

            statement.executeUpdate();
        }
    }

    public List<Account> findAllAccount() throws SQLException
    {
        List<Account> list=new ArrayList<>();

        String sql="Select * from Account";

        try(Connection connection=DatabaseConnection.getConnection();
        PreparedStatement statement=connection.prepareStatement(sql);
        ResultSet resultSet=statement.executeQuery())
        {
            while (resultSet.next())
            {
                list.add(map(resultSet));
            }
        }
        return list;
    }
}
