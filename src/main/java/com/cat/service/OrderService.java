package com.cat.service;

import java.util.List;

import com.cat.dto.OrdersRequest;
import com.cat.model.Orders;


public interface OrderService {


    Orders placeOrder(OrdersRequest request);



    List<Orders> getAllOrders();



    Orders getOrderById(Integer id);



    Orders updateOrder(Integer id, Orders order);



    void deleteOrder(Integer id);



    List<Orders> getOrdersByStatus(String status);



    List<Orders> getOrdersByStudent(String name);


}
