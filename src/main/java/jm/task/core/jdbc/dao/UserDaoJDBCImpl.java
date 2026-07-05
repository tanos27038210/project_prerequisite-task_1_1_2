package jm.task.core.jdbc.dao;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class UserDaoJDBCImpl implements UserDao {
    public UserDaoJDBCImpl() {

    }

    public void createUsersTable() {
        String sql = "CREATE TABLE IF NOT EXISTS user (" +
        "id BIGINT NOT NULL AUTO_INCREMENT," +
                "name VARCHAR(45) NOT NULL," +
        "lastname VARCHAR (45) NOT NULL," +
        "age TINYINT NOT NULL," +
        "PRIMARY KEY (id))";

        try (Connection connection = Util.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void dropUsersTable() {
String dropSql = "DROP TABLE IF EXISTS user";

        try (Connection connection = Util.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(dropSql);
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void saveUser(String name, String lastName, byte age) {
String saveUser = "INSERT INTO user(name, lastname, age) VALUES(?, ?, ?)";

try(Connection connection = Util.getConnection();
PreparedStatement preparedStatement = connection.prepareStatement(saveUser)) {

    preparedStatement.setString(1, name);
    preparedStatement.setString(2, lastName);
    preparedStatement.setByte(3, age);

    preparedStatement.executeUpdate();

} catch (SQLException e) {
    e.printStackTrace();
}
    }

    public void removeUserById(long id) {
String removeSql = "DELETE FROM user WHERE id = ?";
try(Connection connection = Util.getConnection();
PreparedStatement preparedStatement = connection.prepareStatement(removeSql)) {
    preparedStatement.setLong(1, id);
    preparedStatement.executeUpdate();
} catch (SQLException e) {
    e.printStackTrace();
}
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String readSql = "SELECT * FROM user";

        try (Connection connection = Util.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(readSql)) {

            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getLong("id"));
                user.setName(resultSet.getString("name"));
                user.setLastName(resultSet.getString("lastname"));
                user.setAge(resultSet.getByte("age"));
                users.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return  users;
    }

    public void cleanUsersTable() {
String cleanSql = "TRUNCATE TABLE user";
        try (Connection connection = Util.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(cleanSql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
