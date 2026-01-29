package org.example;

import org.example.entity.User;
import org.example.repository.UserRepository;
import org.example.util.ConfiguredDataSource;

import java.util.List;

public class Main {

    static void main() throws InterruptedException {
        ConfiguredDataSource dataSource = new ConfiguredDataSource();
        UserRepository userRepository = new UserRepository(dataSource);
        List<User> users = userRepository.FIND_ALL();
        //User Jamal = new User(1L, "Ubludok", "Obsosov", 23);
        //User Sanyok = new User(2L, "Sanyok", "Natich", 28);
        //userRepository.add(Jamal);
        //userRepository.add(Sanyok);
        //userRepository.update(Sanyok);
        //System.out.println(users);
        //Thread.sleep(20000);
       // System.out.println(Sanyok);
        // userRepository.delete(1L);
        userRepository.FIND_BY_ID(2L);
        System.out.println(userRepository.FIND_BY_ID(2L));

    }

}

