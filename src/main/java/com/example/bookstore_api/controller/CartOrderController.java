package com.example.bookstore_api.controller;

import com.example.bookstore_api.entity.CartItem;
import com.example.bookstore_api.entity.Order;
import com.example.bookstore_api.service.CartOrderService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartOrderController {

    private final CartOrderService service;

    public CartOrderController(CartOrderService service) {
        this.service = service;
    }

    // USER adds book to cart
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/{userId}/add/{bookId}")
    public CartItem addToCart(@PathVariable Long userId,
                              @PathVariable Long bookId,
                              @RequestParam int qty) {
        return service.addToCart(userId, bookId, qty);
    }

    // USER views their cart
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{userId}")
    public List<CartItem> viewCart(@PathVariable Long userId) {
        return service.viewCart(userId);
    }

    // USER checks out
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/{userId}/checkout")
    public Order checkout(@PathVariable Long userId) {
        return service.checkout(userId);
    }

    // USER views their orders
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/orders/{userId}")
    public List<Order> getUserOrders(@PathVariable Long userId) {
        return service.getUserOrders(userId);
    }

    // ADMIN views all orders
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }
}
