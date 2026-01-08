
package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.Cart;
import com.example.demo.model.CartRepository;
import com.example.demo.model.GoodPhotoRepository;
import com.example.demo.model.UsersRepository;

@Service
public class CartService {
	
	@Autowired
	private CartRepository cartRepo;
	
	@Autowired
	private UsersRepository usersRepo;
	
	@Autowired
	private GoodPhotoRepository goodPhotoRepo;
	
	@Transactional
	public Cart addToCart(UUID usersId, Integer goodPhotoId) {
		
		Cart dbCart = cartRepo.findByUsersIdAndGoodPhotoId(usersId, goodPhotoId);
		
		if(dbCart == null) {
			Cart cart = new Cart();
			cart.setCountNum(1);
			cart.setUsers(usersRepo.findById(usersId).get());
			cart.setGoodPhoto(goodPhotoRepo.findById(goodPhotoId).get());
			
			return cartRepo.save(cart);
		}
		
			dbCart.setCountNum(dbCart.getCountNum() + 1);
		
		return dbCart;
	}
	
	@Transactional
	public void minusOne(UUID usersId, Integer goodPhotoId) {
		
		Cart dbCart = cartRepo.findByUsersIdAndGoodPhotoId(usersId, goodPhotoId);
		
		if(dbCart.getCountNum() == 1) {
			cartRepo.delete(dbCart);
		}else {
		    dbCart.setCountNum(dbCart.getCountNum() - 1);
		}
	}

	
	public List<Cart> findByUsersId(UUID usersId){
		return cartRepo.findByUsersId(usersId);
	}
	
	public boolean isCartLimitReached(UUID usersId, Integer goodPhotoId) {
		
		Cart existCart = cartRepo.findByUsersIdAndGoodPhotoId(usersId, goodPhotoId);
		
		if(existCart != null) {
			// 商品已存在購物車，只是加數量，所以不受限制
			return false;
		}
			
		Integer result = cartRepo.usersAndPhotosCount(usersId);
		
		return result >= 10;
	}

}
