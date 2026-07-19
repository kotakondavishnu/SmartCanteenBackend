package com.cat.service;


import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.cat.dto.ItemRequest;
import com.cat.dto.OrdersRequest;

import com.cat.model.Menu;
import com.cat.model.OrderItems;
import com.cat.model.Orders;
import com.cat.repo.MenuRepo;

import com.cat.repo.OrdersRepo;



@Service
public class OrdersServiceImpl implements OrderService {



    @Autowired
    private OrdersRepo repo;



    @Autowired
    private MenuRepo menuRepository;



    @Override
    public Orders placeOrder(OrdersRequest request) {


        Orders order = new Orders();


        order.setStudentName(
            request.getStudentName()
        );


        order.setMobile(
            request.getMobile()
        );


        order.setTotal(
            request.getTotal()
        );


        order.setStatus("placed");



        List<OrderItems> items = new ArrayList<>();



        for(ItemRequest req : request.getItems()){


            Menu menu =
                    menuRepository
                    .findById(req.getMenuId())
                    .orElseThrow(
                        ()-> new RuntimeException("Menu Not Found")
                    );



            OrderItems item = new OrderItems();



            item.setMenu(menu);



            item.setQty(
                req.getQty()
            );



            item.setOrder(order);



            items.add(item);

        }



        order.setItems(items);



        return repo.save(order);

    }





    @Override
    public List<Orders> getAllOrders(){

        return repo.findAll();

    }





    @Override
    public Orders getOrderById(Integer id){

        return repo.findById(id)
                .orElse(null);

    }


    @Override
    public Orders updateOrder(Integer id, Orders order) {

        Orders old = repo.findById(id).orElse(null);

        if(old != null){

            old.setStatus(order.getStatus());

            return repo.save(old);

        }

        return null;

    }





    @Override
    public void deleteOrder(Integer id){

        repo.deleteById(id);

    }





    @Override
    public List<Orders> getOrdersByStatus(String status){

        return repo.findByStatus(status);

    }





    @Override
    public List<Orders> getOrdersByStudent(String name){

        return repo.findByStudentName(name);

    }


}