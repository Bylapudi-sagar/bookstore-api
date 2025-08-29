package com.example.bookstore_api.service;

import com.example.bookstore_api.entity.*;
import com.example.bookstore_api.exception.NotFoundException;
import com.example.bookstore_api.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartOrderService {
    private final CartItemRepository cartRepo;
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final BookRepository bookRepo;

    public CartOrderService(CartItemRepository cartRepo, OrderRepository orderRepo,
                            UserRepository userRepo, BookRepository bookRepo) {
        this.cartRepo = cartRepo;
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.bookRepo = bookRepo;
    }

    // Add book to cart
    public CartItem addToCart(Long userId, Long bookId, int qty) {
        User user = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        Book book = bookRepo.findById(bookId).orElseThrow(() -> new NotFoundException("Book not found"));

        CartItem item = new CartItem();
        item.setUser(user);
        item.setBook(book);
        item.setQuantity(qty);
        return cartRepo.save(item);
    }

    // View cart
    public List<CartItem> viewCart(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        return cartRepo.findByUser(user);
    }

    // Checkout (create order & clear cart)
    public Order checkout(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        List<CartItem> cartItems = cartRepo.findByUser(user);
        if (cartItems.isEmpty()) throw new RuntimeException("Cart is empty");

        double total = cartItems.stream()
                .mapToDouble(item -> item.getBook().getPrice() * item.getQuantity())
                .sum();

        Order order = new Order();
        order.setUser(user);
        order.setItems(cartItems);
        order.setTotalPrice(total);

        orderRepo.save(order);
        cartRepo.deleteAll(cartItems); // clear cart after checkout
        return order;
    }

    // Get user orders
    public List<Order> getUserOrders(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        return orderRepo.findByUser(user);
    }

    // ADMIN: get all orders
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }
}
