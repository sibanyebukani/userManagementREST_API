package com.example.user_management;

import com.example.user_management.entity.User;
import com.example.user_management.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
class UserManagementApplicationTests {

	@Autowired
	private UserService userService;

	@Test
	void contextLoads() {
		// Verifies that the Spring application context loads successfully
	}

	@Test
	void testUserServiceInjection() {
		// Verifies that UserService is properly injected
		assertNotNull(userService, "UserService should be injected");
	}

	@Test
	void testCreateUser() {
		// Tests creating a user to verify UserService and JPA functionality
		User user = new User();
		user.setUsername("testuser");
		user.setPassword("testpass");
		user.setEmail("test@example.com");

		User savedUser = userService.createUser(user);
		assertNotNull(savedUser, "Saved user should not be null");
		assertNotNull(savedUser.getId(), "Saved user should have an ID");
	}
}