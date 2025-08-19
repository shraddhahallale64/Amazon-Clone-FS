package com.example.hefshine.controller;
import java.util.*;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.QueryAnnotation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hefshine.model.Product;
import com.example.hefshine.projection.ProductUi;
import com.example.hefshine.repo.ProductRepo;

@RestController
@CrossOrigin
@RequestMapping("seller")
public class SellerController {
@Autowired
ProductRepo productRepo;

@RequestMapping("getAllProducts{userid}")
public List<Product>getAllProducts(@PathVariable int userid)
{
	return productRepo.findByUserid(userid);
}

@RequestMapping("addNewProduct")
public Product addNewProduct(@RequestBody Product obj)
{
	obj.setDate(new Date());
	return productRepo.save(obj);
	
}
@RequestMapping("getProduct{userid}")
public List<ProductUi> getAllProducts1(@PathVariable int userid)
{
	return productRepo.findByAllUserid(userid);
}



}
