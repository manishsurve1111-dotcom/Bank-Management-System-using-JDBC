package dao;

import config.DatabaseConnection;
import model.Customer;
import utility.PasswordUtil;

import javax.xml.crypto.Data;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class CustomerDao {


    public Customer createCustomer(String name,String email,String password) throws SQLException, NoSuchAlgorithmException {

        String sql="insert into customers(name,email,password_hash) values(?,?,?)";

        try(Connection connection= DatabaseConnection.getConnection();
            PreparedStatement statement=connection.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS))
        {
            statement.setString(1,name);
            statement.setString(2,email);
            statement.setString(3, PasswordUtil.hash(password));

            statement.executeUpdate();

            try(ResultSet keys = statement.getGeneratedKeys())
            {
                keys.next();
                Customer customer= findById(keys.getInt(1));

                if(customer==null)
                {
                    throw new SQLException("failed to load newly created customer");
                }
                return  customer;

            }

        }


    }

    private Customer findById(int id) throws SQLException {

        String sql="select * from customers where customer_id=?";

        try(Connection connection=DatabaseConnection.getConnection();
            PreparedStatement statement=connection.prepareStatement(sql))
        {
            statement.setInt(1,id);

            try(ResultSet resultSet=statement.executeQuery())
            {
                return resultSet.next() ? map(resultSet) : null;
            }
        }

    }


    public Customer findByEmailAndPassword(String email ,String passwordHash) throws SQLException {
        String sql="select * from customers where email=? AND password_hash=?";

        try(Connection connection= DatabaseConnection.getConnection();
            PreparedStatement statement=connection.prepareStatement(sql))
        {
            statement.setString(1,email);
            statement.setString(2,passwordHash);

            try(ResultSet resultSet=statement.executeQuery())
            {
                return resultSet.next()  ? map(resultSet) : null;
            }
        }
    }



    public  Customer map(ResultSet resultSet) throws SQLException{

        return new Customer(
                resultSet.getInt("customer_id"),
                resultSet.getString("name"),
                resultSet.getString("email")
        );
    }

    public List<Customer> findAll() throws SQLException {

        List<Customer> list = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                list.add(map(resultSet));
            }
        }

        return list;
    }
}
