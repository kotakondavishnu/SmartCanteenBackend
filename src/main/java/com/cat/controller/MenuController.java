package com.cat.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cat.model.Menu;
import com.cat.service.MenuService;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService service;

    @PostMapping("/save")
    public Menu save(@RequestBody Menu menu) {
        return service.saveMenu(menu);
    }

    @GetMapping("/all")
    public List<Menu> getAll() {
        return service.getAllMenus();
    }

    @GetMapping("/{id}")
    public Menu getById(@PathVariable Integer id) {
        return service.getMenuById(id);
    }

    @PutMapping("/update/{id}")
    public Menu update(@PathVariable Integer id, @RequestBody Menu menu) {
        return service.updateMenu(id, menu);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        return service.deleteMenu(id);
    }

    @GetMapping("/category/{category}")
    public List<Menu> getByCategory(@PathVariable String category) {
        return service.getMenuByCategory(category);
    }
}
