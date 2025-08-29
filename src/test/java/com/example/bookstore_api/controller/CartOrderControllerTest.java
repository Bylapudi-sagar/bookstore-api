package com.example.bookstore_api.controller;

import com.example.bookstore_api.entity.CartItem;
import com.example.bookstore_api.entity.Order;
import com.example.bookstore_api.service.CartOrderService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartOrderController.class)
@ActiveProfiles("test")
class CartOrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CartOrderService service;

    //  Test add to cart
    @Test
    @WithMockUser(roles = "USER")
    void testAddToCart() throws Exception {
        CartItem item = new CartItem();
        item.setId(1L);

        Mockito.when(service.addToCart(anyLong(), anyLong(), anyInt())).thenReturn(item);

        mockMvc.perform(post("/api/cart/1/add/100?qty=2")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    //  Test view cart
    @Test
    @WithMockUser(roles = "USER")
    void testViewCart() throws Exception {
        CartItem item = new CartItem();
        item.setId(1L);

        Mockito.when(service.viewCart(1L)).thenReturn(List.of(item));

        mockMvc.perform(get("/api/cart/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L));
    }

    //  Test checkout
    @Test
    @WithMockUser(roles = "USER")
    void testCheckout() throws Exception {
        Order order = new Order();
        order.setId(10L);

        Mockito.when(service.checkout(1L)).thenReturn(order);

        mockMvc.perform(post("/api/cart/1/checkout"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10L));
    }

    //  Test get user orders
    @Test
    @WithMockUser(roles = "USER")
    void testGetUserOrders() throws Exception {
        Order order = new Order();
        order.setId(20L);

        Mockito.when(service.getUserOrders(1L)).thenReturn(List.of(order));

        mockMvc.perform(get("/api/cart/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(20L));
    }

    //  Test get all orders (admin)
    @Test
    @WithMockUser(roles = "ADMIN")
    void testGetAllOrders() throws Exception {
        Order order = new Order();
        order.setId(30L);

        Mockito.when(service.getAllOrders()).thenReturn(List.of(order));

        mockMvc.perform(get("/api/cart/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(30L));
    }
}
