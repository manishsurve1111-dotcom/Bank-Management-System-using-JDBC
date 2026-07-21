package dao;

import config.DatabaseConnection;
import model.*;


import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class TransactionDao {

    public BankTransaction addTransaction(Account account,
                                          TransactionType type,
                                          double amount,
                                          double balance,
                                          TransactionStatus status,
                                          String reason) throws SQLException {

        String sql = """
            INSERT INTO bank_transaction
            (account_no, type, amount, balance, status, reason)
            VALUES(?,?,?,?,?,?)
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, account.getAccountNo());
            statement.setString(2, type.name());
            statement.setDouble(3, amount);
            statement.setDouble(4, balance);
            statement.setString(5, status.name());
            statement.setString(6, reason);

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {

                if (keys.next()) {
                    return findById(keys.getLong(1));
                }

                throw new SQLException("Transaction creation failed.");
            }
        }
    }

    private BankTransaction findById(long transaction_id) throws SQLException {

        String sql = "SELECT * FROM bank_transaction WHERE transaction_id=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, transaction_id);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() ? map(resultSet) : null;
            }
        }
    }

    private BankTransaction map(ResultSet rs) throws SQLException {

        return new BankTransaction(

                rs.getLong("transaction_id"),
                rs.getString("account_no"),
                TransactionType.valueOf(rs.getString("type")),
                rs.getDouble("amount"),
                rs.getDouble("balance"),
                TransactionStatus.valueOf(rs.getString("status")),
                rs.getString("reason"),
                rs.getTimestamp("transaction_at")
        );
    }

    public List<BankTransaction> findByAccountNo(String accountNo)
            throws SQLException {

        List<BankTransaction> list = new ArrayList<>();

        String sql = """
            SELECT *
            FROM bank_transaction
            WHERE account_no=?
            ORDER BY transaction_at DESC
            """;

        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql))
        {

            statement.setString(1, accountNo);

            try(ResultSet rs = statement.executeQuery())
            {
                while(rs.next())
                {
                    list.add(map(rs));
                }
            }
        }

        return list;
    }

    public List<BankTransaction> findAll() throws SQLException
    {
        List<BankTransaction> list=new ArrayList<>();

        String sql = "SELECT * FROM bank_transaction ORDER BY transaction_at DESC";

        try(Connection connection= DatabaseConnection.getConnection();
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
