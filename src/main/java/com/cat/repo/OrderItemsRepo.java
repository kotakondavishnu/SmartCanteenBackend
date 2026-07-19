package com.cat.repo;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cat.model.OrderItems;
import com.cat.model.Orders;



@Repository
public interface OrderItemsRepo extends JpaRepository<OrderItems, Integer> {

    List<OrderItems> findByOrderId(Integer orderId);

	Orders save(Orders order);

}
