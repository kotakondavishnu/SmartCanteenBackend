package com.cat.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cat.model.Cart;
import com.cat.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService service;

    @PostMapping("/add")
    public Cart add(@RequestParam Integer studentId,
                    @RequestParam Integer menuId,
                    @RequestParam Integer qty){

        return service.addToCart(studentId,menuId,qty);
    }

    @GetMapping("/{studentId}")
    public List<Cart> getCart(@PathVariable Integer studentId){

        return service.getCart(studentId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){

        service.removeCart(id);
    }

}
