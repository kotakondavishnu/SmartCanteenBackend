package com.cat.service;


import java.util.List;

import com.cat.model.OrderItems;
import com.cat.model.Orders;


public interface OrderItemsService {

    OrderItems save(OrderItems item);

    List<OrderItems> getAll();

    List<OrderItems> getByOrder(Integer orderId);

    void delete(Integer id);

	Orders placeOrder(Orders order);

}
