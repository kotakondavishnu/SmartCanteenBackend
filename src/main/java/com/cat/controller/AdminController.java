package com.cat.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cat.model.Admin;
import com.cat.repo.AdminRepo;

@RestController
@RequestMapping("/admin")
public class AdminController {


@Autowired
private AdminRepo repo;



@PostMapping("/login")
public ResponseEntity<?> login(
@RequestBody Admin admin
){


Admin data =
repo.findByUsername(admin.getUsername());


if(data!=null &&
data.getPassword().equals(admin.getPassword())){


return ResponseEntity.ok(data);


}


return ResponseEntity
.status(401)
.body("Invalid Login");


}

}
