package com.example.bookstore_api.repository;

import com.example.bookstore_api.entity.Order;
import com.example.bookstore_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
