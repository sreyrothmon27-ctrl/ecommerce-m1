package edu.kh.istad.springbootrestfullapi.repository;

import edu.kh.istad.springbootrestfullapi.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByFullNameStartingWith(){
        String search = "s";
        List<User> users = userRepository.findByFullNameStartingWithIgnoreCase(search);

        users.forEach(user -> {

            System.out.println("Found user " + user.getFullName());
            System.out.println("-------------------------------");
        });
    }

    @Test
    void testFindByFullNameContains(){
        String search = "a";
        List<User> users = userRepository.findByFullNameContainsIgnoreCase(search);

        users.forEach(user -> {

            System.out.println("Found user " + user.getFullName());
            System.out.println("-------------------------------");
        });
    }

}