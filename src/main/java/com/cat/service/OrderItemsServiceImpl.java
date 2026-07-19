package com.cat.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cat.model.Menu;
import com.cat.model.OrderItems;
import com.cat.model.Orders;
import com.cat.repo.MenuRepo;
import com.cat.repo.OrderItemsRepo;

@Service
public class OrderItemsServiceImpl implements OrderItemsService {


    @Autowired
    private OrderItemsRepo repo;
    
    @Autowired
    private MenuRepo menuRepository;


    @Override
    public OrderItems save(OrderItems item) {

        return repo.save(item);
    }


    @Override
    public List<OrderItems> getAll() {

        return repo.findAll();
    }


    @Override
    public List<OrderItems> getByOrder(Integer orderId) {

        return repo.findByOrderId(orderId);
    }


    @Override
    public void delete(Integer id) {

        repo.deleteById(id);
    }
    @Override
    public Orders placeOrder(Orders order) {


        order.getItems().forEach(item -> {


            item.setOrder(order);


            Menu menu = menuRepository
                    .findById(item.getMenu().getId())
                    .orElseThrow(() ->
                        new RuntimeException("Menu not found")
                    );


            item.setMenu(menu);

        });


        order.setStatus("placed");


        return repo.save(order);
    }
    

}