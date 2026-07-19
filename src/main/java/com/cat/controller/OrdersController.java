package com.cat.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cat.dto.OrdersRequest;
import com.cat.model.Orders;
import com.cat.service.OrderService;



@RestController
@RequestMapping("/orders")
public class OrdersController {



@Autowired
private OrderService service;




@PostMapping("/save")
public Orders saveOrder(
        @RequestBody OrdersRequest request
){

    return service.placeOrder(request);

}




@GetMapping("/student/{name}")
public List<Orders> getStudentOrders(
        @PathVariable String name
){

    return service.getOrdersByStudent(name);

}



@GetMapping("/all")
public List<Orders> getAll(){

    return service.getAllOrders();

}
@PutMapping("/update/{id}")
public Orders updateOrder(
        @PathVariable Integer id,
        @RequestBody Orders order
) {
    return service.updateOrder(id, order);
}

}