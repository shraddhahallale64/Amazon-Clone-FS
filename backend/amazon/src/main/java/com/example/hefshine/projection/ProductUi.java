package com.example.hefshine.projection;

import com.example.hefshine.model.Product;
public interface ProductUi<Product, Integer> {

	
	int getId();
	String getName();
	int getQuantity();
	int getPrice();
	String getDescription();
	int getDiscount();
	double getRating();
	String getCat();

}
