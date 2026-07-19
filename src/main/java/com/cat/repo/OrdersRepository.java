package com.cat.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cat.model.Orders;

public interface OrdersRepository extends JpaRepository<Orders, Integer> {

    List<Orders> findByStudentName(String name);

}
