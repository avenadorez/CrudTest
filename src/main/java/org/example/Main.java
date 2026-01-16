package org.example;

import org.example.entity.User;
import org.example.repository.UserRepository;
import org.example.util.ConfiguredDataSource;

import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        ConfiguredDataSource dataSource = new ConfiguredDataSource();
        UserRepository userRepository = new UserRepository(dataSource);
        List<User> user = userRepository.findAll();
        System.out.println(user);
        Thread.sleep(20000);
    }

}