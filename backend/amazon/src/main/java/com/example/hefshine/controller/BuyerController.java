package com.example.hefshine.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hefshine.model.Product;
import com.example.hefshine.projection.ProductUiBuyer;
import com.example.hefshine.repo.ProductRepo;

@RestController
@CrossOrigin
@RequestMapping("buyer")
public class BuyerController {
	
@Autowired
ProductRepo productRepo;

@RequestMapping("getByFilter")
public List<ProductUiBuyer>getAllProducts(@RequestBody int a[])
{
	return productRepo.getByFilter(a[0], a[1], a[2], a[3]);
}


}
