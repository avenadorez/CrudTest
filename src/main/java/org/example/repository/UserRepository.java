package org.example.repository;

import org.example.entity.User;
import org.example.util.ConfiguredDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    public static final String FIND_ALL = "SELECT * FROM users";

    private final ConfiguredDataSource dataSource;

    public UserRepository(ConfiguredDataSource dataSource) {
        this.dataSource = dataSource;
    }

    // CRUD - create findById findAll update delete
// 1. Получить Connection
// 2. создать Statement
    // передать параметры
// 3. выполнить Statement
// 4. собрать результат
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL);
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
}