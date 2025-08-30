package jm.task.core.jdbc.service;

import jm.task.core.jdbc.model.User;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class UserServiceTest {
    private UserService service;

    @Before
    public void setUp() {
        service = new UserServiceImpl();
        service.createUsersTable();
    }

    @After
    public void tearDown() {
        service.dropUsersTable();
    }

    @Test
    public void testCreateUsersTable() {
        // just check no exception thrown
        service.createUsersTable();
    }

    @Test
    public void testSaveUserAndGetAll() {
        service.saveUser("John", "Doe", (byte) 25);
        service.saveUser("Jane", "Smith", (byte) 30);

        List<User> users = service.getAllUsers();
        Assert.assertEquals(2, users.size());
        Assert.assertEquals("John", users.get(0).getName());
        Assert.assertEquals("Smith", users.get(1).getLastName());
    }

    @Test
    public void testRemoveUserById() {
        service.saveUser("Test", "User", (byte) 20);
        List<User> users = service.getAllUsers();
        Assert.assertFalse(users.isEmpty());

        long idToRemove = users.get(0).getId();
        service.removeUserById(idToRemove);

        List<User> remaining = service.getAllUsers();
        Assert.assertTrue(remaining.isEmpty());
    }

    @Test
    public void testCleanUsersTable() {
        service.saveUser("Temp", "User", (byte) 22);
        service.saveUser("Another", "One", (byte) 33);

        service.cleanUsersTable();

        List<User> users = service.getAllUsers();
        Assert.assertTrue(users.isEmpty());
    }

    @Test
    public void testDropUsersTable() {
        service.dropUsersTable();
        // if no exception -> success
    }
}
