package com.cat.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class OrderItems {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;


	    @ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "order_id")
	    @JsonBackReference
	    private Orders order;


	    @ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "item_id")
	    private Menu menu;


	    private Integer qty;

}
