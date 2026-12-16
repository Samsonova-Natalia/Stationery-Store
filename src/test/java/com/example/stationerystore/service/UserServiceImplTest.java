package com.example.stationerystore.service;

import com.example.stationerystore.exception.InvalidDataException;
import com.example.stationerystore.exception.ResourceNotFoundException;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import com.example.stationerystore.model.AdminUser;
import com.example.stationerystore.model.CustomerUser;
import com.example.stationerystore.model.ManagerUser;
import com.example.stationerystore.model.User;
import com.example.stationerystore.model.UserRole;
import com.example.stationerystore.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private AdminUser testAdmin;
    private CustomerUser testCustomer;

    @BeforeEach
    void setUp() {
        testAdmin = new AdminUser("admin_ivan", "admin@shop.com", "IT Department");
        testAdmin.setId(1L); // В тестах id задаём вручную для удобства

        testCustomer = new CustomerUser("customer_anna", "anna@mail.com", 100);
        testCustomer.setId(2L);
    }

    @Test
    void testCreateUser() {
        when(userRepository.save(any(User.class))).thenReturn(testAdmin);

        User result = userService.createUser(testAdmin);

        assertNotNull(result);
        assertEquals("admin_ivan", result.getUsername());
        assertEquals(1L, result.getId());

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testFindUserById() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testAdmin));

        Optional<User> result = userService.findUserById(1L);

        assertTrue(result.isPresent());
        assertEquals("admin_ivan", result.get().getUsername());
    }

    @Test
    void testFindUserByIdNotFound() {
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<User> result = userService.findUserById(999L);

        assertFalse(result.isPresent());
    }

    @Test
    void testFindAllUsers() {
        List<User> userList = Arrays.asList(testAdmin, testCustomer);
        when(userRepository.findAll()).thenReturn(userList);

        List<User> result = userService.findAllUsers();

        assertEquals(2, result.size());
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void testDeleteUser() {
        when(userRepository.existsById(1L)).thenReturn(true);

        userService.deleteUser(1L);

        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void testFindUsersByRole() {
        List<User> customers = Arrays.asList(testCustomer);
        when(userRepository.findByRole(UserRole.CUSTOMER)).thenReturn(customers);

        List<User> result = userService.findUsersByRole(UserRole.CUSTOMER);

        assertEquals(1, result.size());
        assertEquals(UserRole.CUSTOMER, result.get(0).getRole());
    }

    @Test
    void testFindUserByUsername() {
        when(userRepository.findByUsername("admin_ivan")).thenReturn(Optional.of(testAdmin));

        Optional<User> result = userService.findUserByUsername("admin_ivan");

        assertTrue(result.isPresent());
        assertEquals("admin_ivan", result.get().getUsername());
    }

    @Test
    void testUpdateUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testAdmin));
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User updatedAdmin = new AdminUser("admin_new", "new@shop.com", "HR");
        User result = userService.updateUser(1L, updatedAdmin);

        assertEquals("admin_new", result.getUsername());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testCreateUserWithEmptyUsernameThrowsException() {
        User invalidUser = new AdminUser("", "test@test.com", "IT");

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> userService.createUser(invalidUser)
        );

        assertEquals("username", exception.getFieldName());
        assertTrue(exception.getMessage().contains("имя пользователя не может быть пустым"));
    }

    @Test
    void testDeleteNonExistentUserThrowsException() {
        when(userRepository.existsById(999L)).thenReturn(false);

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> userService.deleteUser(999L)
        );

        assertEquals("User", exception.getResourceName());
        assertEquals("id", exception.getFieldName());
        assertEquals(999L, exception.getFieldValue());
    }

    @Test
    void testUpdateNonExistentUserThrowsException() {
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        User updatedUser = new AdminUser("new_name", "new@test.com", "IT");

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> userService.updateUser(999L, updatedUser)
        );

        assertEquals("User", exception.getResourceName());
    }
}