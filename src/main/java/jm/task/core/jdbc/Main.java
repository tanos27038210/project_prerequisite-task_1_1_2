package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;

import java.sql.Connection;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Cristiano", "Ronaldo", (byte) 41);
        System.out.println("User с именем Cristiano добавлен в базу данных");
        userService.saveUser("Lionel", "messi", (byte) 39);
        System.out.println("User с именем Lionel добавлен в базу данных");
        userService.saveUser("David", "Beckham", (byte) 51);
        System.out.println("User с именем David добавлен в базу данных");
        userService.saveUser("Diego", "Simeone", (byte) 55);
        System.out.println("User с именем Diego добавлен в базу данных");

       List<User> saveUsers = userService.getAllUsers();
       for(User list : saveUsers) {
           System.out.println(list);
       }

//       userService.cleanUsersTable();

//       userService.dropUsersTable();

    }
}
