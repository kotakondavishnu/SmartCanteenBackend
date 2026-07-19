package com.cat.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cat.model.Cart;
import com.cat.model.Menu;
import com.cat.model.Student;
import com.cat.repo.CartRepo;
import com.cat.repo.MenuRepo;
import com.cat.repo.StudentRepo;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private MenuRepo menuRepo;

    @Override
    public Cart addToCart(Integer studentId,Integer menuId,Integer qty) {

        Student student = studentRepo.findById(studentId).get();

        Menu menu = menuRepo.findById(menuId).get();

        Optional<Cart> existing =
                cartRepo.findByStudentIdAndMenuId(studentId,menuId);

        if(existing.isPresent()){

            Cart cart = existing.get();

            cart.setQuantity(cart.getQuantity()+qty);

            return cartRepo.save(cart);
        }

        Cart cart = new Cart();

        cart.setStudent(student);

        cart.setMenu(menu);

        cart.setQuantity(qty);

        return cartRepo.save(cart);
    }

    @Override
    public List<Cart> getCart(Integer studentId){

        return cartRepo.findByStudentId(studentId);
    }

    @Override
    public void removeCart(Integer cartId){

        cartRepo.deleteById(cartId);

    }

}
