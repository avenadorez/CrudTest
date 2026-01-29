package org.example.repository;

import org.example.entity.User;
import org.example.util.ConfiguredDataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class UserRepository {
    public static final String FIND_ALL = "SELECT * FROM users";
    public static final String INSERT_INTO = "INSERT INTO users (name, surname, age) VALUES (?, ?, ?)";
    public static final String UPDATE = "UPDATE users SET name = ? where id = ?";
    public static final String DELETE = "DELETE from users where id = ?";
    public static final String FIND_BY_ID = "SELECT * FROM users where id = ?";
    private final ConfiguredDataSource dataSource;


    public UserRepository(ConfiguredDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public User add(User user) {

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_INTO, PreparedStatement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, user.getName());
            statement.setString(2, user.getSurname());
            statement.setInt(3, user.getAge());

            int affectedRows = statement.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating user failed");
            }

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    user.setId(generatedKeys.getLong(1));
                } else {
                    throw new SQLException("Creating user failed");
                    //?
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error", e);
        }
        return user;
    }


    public List<User> FIND_ALL() {

        List<User> users = new ArrayList<>();
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(UserRepository.FIND_ALL);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                User user = new User();
                Long idFromDB = resultSet.getLong(1);
                String nameFromDB = resultSet.getString(2);
                String surnameFromDB = resultSet.getString(3);
                Integer ageFromDB = resultSet.getInt(4);
                user.setId(idFromDB);
                user.setName(nameFromDB);
                user.setSurname(surnameFromDB);
                user.setAge(ageFromDB);
                users.add(user);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not extract users", e);
        }
        return users;
    }


    public boolean update(User user) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(UserRepository.UPDATE)) {
            statement.setString(1, user.getName());
            statement.setLong(2, user.getId());


            return statement.executeUpdate() == 1;
        } catch (Exception ex) {
            throw new RuntimeException(" User was not updated " + ex.getMessage());

        }
    }

    public boolean delete(Long id) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(UserRepository.DELETE)) {
            statement.setLong(1, id);

            return statement.executeUpdate() == 1;
        } catch (Exception ex) {
            throw new RuntimeException(" User was not deleted " + ex.getMessage());

        }
    }

    public Optional<User> FIND_BY_ID(Long id) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(UserRepository.FIND_BY_ID)) {
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    User user = new User();
                    user.setId(resultSet.getLong("id"));
                    user.setName(resultSet.getString("name"));
                    user.setSurname(resultSet.getString("surname"));
                    user.setAge(resultSet.getInt("age"));
                    return Optional.of(user);
                }
            }


        } catch (SQLException e) {
            throw new RuntimeException(" User was not founded " + id, e);
        }

        return Optional.empty();
    }
}
// CRUD - create findById findAll update delete
// 1. Получить Connection
// 2. создать Statement
// передать параметры
// 3. выполнить Statement
// 4. собрать результат
