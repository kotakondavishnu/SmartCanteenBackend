package com.cat.service;

import java.util.List;

import com.cat.model.Menu;

public interface MenuService {
	public Menu saveMenu(Menu menu);

	  public   List<Menu> getAllMenus();

	   public Menu getMenuById(Integer id);

	  public  Menu updateMenu(Integer id, Menu menu);

	    public String deleteMenu(Integer id);

	   public List<Menu> getMenuByCategory(String category);
	   
}
