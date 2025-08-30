package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService service = new UserServiceImpl();

        service.createUsersTable();

        service.saveUser("Alice", "Nguyen", (byte) 24);
        service.saveUser("Bob", "Martinez", (byte) 31);
        service.saveUser("Clara", "Kim", (byte) 27);
        service.saveUser("David", "Ivanov", (byte) 45);

        List<User> users = service.getAllUsers();
        for (User u : users) {
            System.out.println(u);
        }

        service.cleanUsersTable();
        service.dropUsersTable();
    }
}