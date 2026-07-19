package com.cat.repo;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cat.model.Orders;



@Repository
public interface OrdersRepo extends JpaRepository<Orders, Integer> {

    List<Orders> findByStudentName(String studentName);

    List<Orders> findByStatus(String status);

}
