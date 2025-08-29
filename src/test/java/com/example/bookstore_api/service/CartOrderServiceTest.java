package com.example.bookstore_api.service;

import com.example.bookstore_api.entity.Book;
import com.example.bookstore_api.entity.CartItem;
import com.example.bookstore_api.entity.Order;
import com.example.bookstore_api.entity.User;
import com.example.bookstore_api.exception.NotFoundException;
import com.example.bookstore_api.repository.BookRepository;
import com.example.bookstore_api.repository.CartItemRepository;
import com.example.bookstore_api.repository.OrderRepository;
import com.example.bookstore_api.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class CartOrderServiceTest {

    @Mock
    private CartItemRepository cartRepo;
    @Mock
    private OrderRepository orderRepo;
    @Mock
    private UserRepository userRepo;
    @Mock
    private BookRepository bookRepo;

    @InjectMocks
    private CartOrderService cartOrderService;

    private User user;
    private Book book;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");

        book = new Book();
        book.setId(100L);
        book.setTitle("Clean Code");
        book.setPrice(500.0);
    }

    @Test
    void addToCart_ShouldSaveCartItem() {
        when(userRepo.findById(1L)).thenReturn(Optional.of(user));
        when(bookRepo.findById(100L)).thenReturn(Optional.of(book));

        CartItem cartItem = new CartItem();
        cartItem.setUser(user);
        cartItem.setBook(book);
        cartItem.setQuantity(2);

        when(cartRepo.save(any(CartItem.class))).thenReturn(cartItem);

        CartItem saved = cartOrderService.addToCart(1L, 100L, 2);

        assertThat(saved.getBook().getTitle()).isEqualTo("Clean Code");
        assertThat(saved.getQuantity()).isEqualTo(2);
    }

    @Test
    void viewCart_ShouldReturnCartItems() {
        CartItem cartItem = new CartItem();
        cartItem.setUser(user);
        cartItem.setBook(book);
        cartItem.setQuantity(1);

        when(userRepo.findById(1L)).thenReturn(Optional.of(user));
        when(cartRepo.findByUser(user)).thenReturn(List.of(cartItem));

        List<CartItem> items = cartOrderService.viewCart(1L);

        assertThat(items).hasSize(1);
        assertThat(items.get(0).getBook().getTitle()).isEqualTo("Clean Code");
    }

    @Test
    void checkout_ShouldCreateOrderAndClearCart() {
        CartItem cartItem = new CartItem();
        cartItem.setUser(user);
        cartItem.setBook(book);
        cartItem.setQuantity(2);

        when(userRepo.findById(1L)).thenReturn(Optional.of(user));
        when(cartRepo.findByUser(user)).thenReturn(List.of(cartItem));

        Order order = new Order();
        order.setId(10L);
        order.setUser(user);
        order.setItems(List.of(cartItem));
        order.setTotalPrice(1000.0);

        when(orderRepo.save(any(Order.class))).thenReturn(order);

        Order savedOrder = cartOrderService.checkout(1L);

        assertThat(savedOrder.getTotalPrice()).isEqualTo(1000.0);
        verify(cartRepo, times(1)).deleteAll(anyList());
    }

    @Test
    void getUserOrders_ShouldReturnOrders() {
        Order order = new Order();
        order.setId(1L);
        order.setUser(user);

        when(userRepo.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepo.findByUser(user)).thenReturn(List.of(order));

        List<Order> orders = cartOrderService.getUserOrders(1L);

        assertThat(orders).hasSize(1);
        assertThat(orders.get(0).getId()).isEqualTo(1L);
    }

    @Test
    void getAllOrders_ShouldReturnOrders() {
        Order order1 = new Order();
        order1.setId(1L);
        Order order2 = new Order();
        order2.setId(2L);

        when(orderRepo.findAll()).thenReturn(Arrays.asList(order1, order2));

        List<Order> orders = cartOrderService.getAllOrders();

        assertThat(orders).hasSize(2);
    }

    @Test
    void addToCart_ShouldThrowException_WhenUserNotFound() {
        when(userRepo.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> cartOrderService.addToCart(99L, 100L, 1))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("User not found");
    }
}
