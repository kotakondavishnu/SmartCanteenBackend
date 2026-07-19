package com.cat.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cat.model.OrderItems;
import com.cat.service.OrderItemsService;


@RestController
@RequestMapping("/orderitems")
public class OrderItemsController {

    @Autowired
    private OrderItemsService service;

    @PostMapping("/save")
    public OrderItems save(@RequestBody OrderItems item) {
        return service.save(item);
    }

    @GetMapping("/all")
    public List<OrderItems> getAll() {
        return service.getAll();
    }

    @GetMapping("/order/{orderId}")
    public List<OrderItems> getByOrder(@PathVariable Integer orderId) {
        return service.getByOrder(orderId);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "Deleted Successfully";
    }

}