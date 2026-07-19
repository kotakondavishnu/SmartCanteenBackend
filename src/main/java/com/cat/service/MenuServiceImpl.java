package com.cat.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cat.model.Menu;
import com.cat.repo.MenuRepo;


@Service
public class MenuServiceImpl implements MenuService {

	 @Autowired
	    private MenuRepo repository;

	    @Override
	    public Menu saveMenu(Menu menu) {
	        return repository.save(menu);
	    }

	    @Override
	    public List<Menu> getAllMenus() {
	        return repository.findAll();
	    }

	    @Override
	    public Menu getMenuById(Integer id) {
	        return repository.findById(id).orElse(null);
	    }

	    @Override
	    public Menu updateMenu(Integer id, Menu menu) {

	        Optional<Menu> optional = repository.findById(id);

	        if (optional.isPresent()) {
	            Menu existing = optional.get();

	            existing.setName(menu.getName());
	            existing.setPrice(menu.getPrice());
	            existing.setImage(menu.getImage());
	            existing.setCategory(menu.getCategory());

	            return repository.save(existing);
	        }

	        return null;
	    }

	    @Override
	    public String deleteMenu(Integer id) {

	        if (repository.existsById(id)) {
	            repository.deleteById(id);
	            return "Menu Deleted Successfully";
	        }

	        return "Menu Not Found";
	    }

	    @Override
	    public List<Menu> getMenuByCategory(String category) {
	        return repository.findByCategory(category);
	    }
	    
}
