package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {

    // Required: empty/default constructor
    public UserDaoJDBCImpl() {}

    private static final String CREATE_TABLE_SQL =
            "CREATE TABLE IF NOT EXISTS users (" +
                    "  id BIGINT NOT NULL AUTO_INCREMENT," +
                    "  name VARCHAR(45) NOT NULL," +
                    "  lastName VARCHAR(45) NOT NULL," +
                    "  age TINYINT NOT NULL," +
                    "  PRIMARY KEY (id)" +
                    ") ENGINE=InnoDB";

    private static final String DROP_TABLE_SQL =
            "DROP TABLE IF EXISTS users";

    private static final String INSERT_SQL =
            "INSERT INTO users (name, lastName, age) VALUES (?, ?, ?)";

    private static final String DELETE_BY_ID_SQL =
            "DELETE FROM users WHERE id = ?";

    private static final String SELECT_ALL_SQL =
            "SELECT id, name, lastName, age FROM users";

    private static final String TRUNCATE_SQL =
            "TRUNCATE TABLE users";

    @Override
    public void createUsersTable() {
        try (Connection conn = Util.getConnection();
             Statement st = conn.createStatement()) {
            st.executeUpdate(CREATE_TABLE_SQL); // IF NOT EXISTS -> no exception if already exists
        } catch (SQLException | RuntimeException e) {
            // All DB-related exceptions handled here
            throw new RuntimeException("createUsersTable failed", e);
        }
    }

    @Override
    public void dropUsersTable() {
        try (Connection conn = Util.getConnection();
             Statement st = conn.createStatement()) {
            st.executeUpdate(DROP_TABLE_SQL); // IF EXISTS -> no exception if not exists
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException("dropUsersTable failed", e);
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        try (Connection conn = Util.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, name);
            ps.setString(2, lastName);
            ps.setByte(3, age);
            ps.executeUpdate();
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException("saveUser failed", e);
        }
    }

    @Override
    public void removeUserById(long id) {
        try (Connection conn = Util.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_BY_ID_SQL)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException("removeUserById failed", e);
        }
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (Connection conn = Util.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL_SQL)) {
            while (rs.next()) {
                Long id = rs.getLong("id");
                String name = rs.getString("name");
                String lastName = rs.getString("lastName");
                Byte age = rs.getByte("age");
                users.add(new User(id, name, lastName, age));
            }
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException("getAllUsers failed", e);
        }
        return users;
    }

    @Override
    public void cleanUsersTable() {
        try (Connection conn = Util.getConnection();
             Statement st = conn.createStatement()) {
            st.executeUpdate(TRUNCATE_SQL);
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException("cleanUsersTable failed", e);
        }
    }
}
