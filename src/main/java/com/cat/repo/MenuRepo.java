package com.cat.repo;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cat.model.Menu;

@Repository
	public interface MenuRepo extends JpaRepository<Menu, Integer> {

	    List<Menu> findByCategory(String category);

	}

