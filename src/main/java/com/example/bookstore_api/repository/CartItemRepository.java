package com.example.bookstore_api.repository;

import com.example.bookstore_api.entity.CartItem;
import com.example.bookstore_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUser(User user);
}
