package com.example;

import com.example.stationerystore.model.AdminUser;
import com.example.stationerystore.model.CustomerUser;
import com.example.stationerystore.model.ManagerUser;
import com.example.stationerystore.model.User;
import com.example.stationerystore.model.UserRole;
import com.example.stationerystore.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    CommandLineRunner demo(UserService userService) {
        return args -> {
            System.out.println("=== Создание пользователей ===");

            // Создаём пользователей (id сгенерирует база данных)
            User admin = userService.createUser(new AdminUser("admin_ivan", "admin@shop.com", "IT Department"));
            User manager = userService.createUser(new ManagerUser("manager_petr", "manager@shop.com", "Store #1"));
            User customer1 = userService.createUser(new CustomerUser("customer_anna", "anna@mail.com", 100));
            User customer2 = userService.createUser(new CustomerUser("customer_boris", "boris@mail.com", 250));

            System.out.println("Создан admin с ID: " + admin.getId());
            System.out.println("Создан manager с ID: " + manager.getId());

            // Выводим всех пользователей
            System.out.println("\n=== Все пользователи ===");
            List<User> allUsers = userService.findAllUsers();
            for (User user : allUsers) {
                System.out.println(user);
            }

            // Ищем по ID
            System.out.println("\n=== Поиск по ID = 1 ===");
            userService.findUserById(1L).ifPresentOrElse(
                    user -> System.out.println("Найден: " + user),
                    () -> System.out.println("Пользователь с ID 1 не найден")
            );

            // Ищем по роли
            System.out.println("\n=== Пользователи с ролью CUSTOMER ===");
            List<User> customers = userService.findUsersByRole(UserRole.CUSTOMER);
            for (User user : customers) {
                System.out.println(user);
            }

            // ⚠️ ВАЖНО: сначала ОБНОВЛЯЕМ, потом УДАЛЯЕМ (иначе будет ошибка)
            System.out.println("\n=== Обновление пользователя с ID = 1 ===");
            try {
                User updatedAdmin = new AdminUser("admin_ivan_updated", "new_admin@shop.com", "HR Department");
                User result = userService.updateUser(1L, updatedAdmin);
                System.out.println("После обновления: " + result);
            } catch (RuntimeException e) {
                System.out.println("Ошибка при обновлении: " + e.getMessage());
            }

            // И только теперь удаляем
            System.out.println("\n=== Удаление пользователя с ID = 1 ===");
            try {
                userService.deleteUser(1L);
                System.out.println("Пользователь с ID 1 удалён");
            } catch (RuntimeException e) {
                System.out.println("Ошибка при удалении: " + e.getMessage());
            }

            System.out.println("\n=== Все пользователи после удаления ===");
            allUsers = userService.findAllUsers();
            for (User user : allUsers) {
                System.out.println(user);
            }

            System.out.println("\n=================================");
            System.out.println("Приложение запущено и готово принимать HTTP-запросы");
            System.out.println("Откройте в браузере: http://localhost:8080/api/users");
            System.out.println("=================================\n");
        };
    }
}