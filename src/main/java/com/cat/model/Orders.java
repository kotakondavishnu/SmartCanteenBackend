package com.cat.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String studentName;
	private String mobile;
	private Integer total;
	private String status;
	
	@OneToMany(
		    mappedBy = "order",
		    cascade = CascadeType.ALL,
		    orphanRemoval = true
		)
		@JsonManagedReference
		private List<OrderItems> items = new ArrayList<>();
	
}
