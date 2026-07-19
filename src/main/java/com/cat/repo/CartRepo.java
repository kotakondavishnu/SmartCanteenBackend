package com.cat.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cat.model.Cart;

@Repository
public interface CartRepo extends JpaRepository<Cart, Integer> {

    List<Cart> findByStudentId(Integer studentId);

    Optional<Cart> findByStudentIdAndMenuId(Integer studentId, Integer menuId);
}
