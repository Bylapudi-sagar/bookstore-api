package com.example.bookstore_api.repository;

import com.example.bookstore_api.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test") // use application-test.properties
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void cleanDb() {
        userRepository.deleteAll();
    }

    @Test
    void testFindByUsername() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setPassword("12345");
        user.setRole("USER");
        userRepository.save(user);

        assertThat(userRepository.findByUsername("testuser")).isPresent();
        assertThat(userRepository.findByUsername("wrong")).isNotPresent();
    }

    @Test
    void testFindByEmail() {
        User user = new User();
        user.setUsername("another");
        user.setEmail("another@test.com");
        user.setPassword("pass");
        user.setRole("USER");
        userRepository.save(user);

        assertThat(userRepository.findByEmail("another@test.com")).isPresent();
    }
}
