package com.cat.service;

import java.util.List;

import com.cat.model.Cart;

public interface CartService {

    Cart addToCart(Integer studentId, Integer menuId, Integer qty);

    List<Cart> getCart(Integer studentId);

    void removeCart(Integer cartId);

}
