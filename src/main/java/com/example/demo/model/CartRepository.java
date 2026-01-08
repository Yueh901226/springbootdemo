package com.example.demo.model;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CartRepository extends JpaRepository<Cart, Integer> {
	
	Cart findByUsersIdAndGoodPhotoId(UUID usersId, Integer goodPhotoId);

//	@Query("from Cart c where c.users.id = :uid")
//	List<Cart> findCartByUserId(@Param("uid") UUID uid);
	
	List<Cart> findByUsersId(UUID usersId);
	
	@Query("select count(c.id) from Cart c where c.users.id = :uid ")
	Integer usersAndPhotosCount(@Param("uid") UUID usersId);
}
