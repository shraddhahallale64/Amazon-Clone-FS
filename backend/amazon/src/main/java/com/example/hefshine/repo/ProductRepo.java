package com.example.hefshine.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.hefshine.model.Product;
import com.example.hefshine.projection.ProductUi;
import com.example.hefshine.projection.ProductUiBuyer;

public interface ProductRepo extends JpaRepository<Product, Integer> {

	List<Product> findByUserid(int userid);
	@Query(value = "select p.id, p.name, p.price, p.quantity, p.description, p.discount, p.rating ,c.name as cat  from Product p join category c on p.categoryid = c.id where p.userid=?1", nativeQuery = true)
    List<ProductUi> findByAllUserid(int userid);
    @Query(value ="select id, name , price, quantity, description, discount, rating, datediff(now(),date) as date from Product p where categoryid=?1 and price>?2 and price <?3 and rating=?4;", nativeQuery = true)
	List<ProductUiBuyer> getByFilter(int catgoryid, int minPrice,int maxPrice, double minRating);
	

}
