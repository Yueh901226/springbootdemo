package com.example.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.model.Cart;
import com.example.demo.service.CartService;

import jakarta.servlet.http.HttpSession;


@Controller
public class CartController {
	
	@Autowired
	private CartService cartService;
	
	// return in photo view
	@GetMapping("/cart/add")
	public String addCart(
			@RequestParam("pid") Integer goodPhotoId,
			HttpSession httpSession,
			RedirectAttributes redirectAttributes) {
		
		// RedirectAttributes.addFlashAttribute, 把屬性放到記憶體內, 帶到下一個 request(redirect)
		// Redirect 要帶東西到下一頁，都要使用這個介面	
		
		UUID loginUserId = (UUID) httpSession.getAttribute("loginUserId");
		
		if(loginUserId == null) {
			return "401View";
		}
		
		boolean cartLimitReached = cartService.isCartLimitReached(loginUserId, goodPhotoId);
		
		if(cartLimitReached) {
			redirectAttributes.addFlashAttribute("numError", "購物車太多種商品");
			return "redirect:/goodphoto/show";
		}
		
		cartService.addToCart(loginUserId, goodPhotoId);
		
		redirectAttributes.addFlashAttribute("addToCartOk", "已加入購物車");

		
		return "redirect:/goodphoto/show";
	}
	
	// return in cart view
	@GetMapping("/cart/add2")
	public String addCart2(
			@RequestParam("pid") Integer goodPhotoId,
			HttpSession httpSession,
			RedirectAttributes redirectAttributes) {
		
		UUID loginUserId = (UUID) httpSession.getAttribute("loginUserId");
		
		if(loginUserId == null) {
			return "401View";
		}
		
		cartService.addToCart(loginUserId, goodPhotoId);
		
		redirectAttributes.addFlashAttribute("addToCartOne", "已加1");

		
		return "redirect:/cart";
	}
	
	@GetMapping("/cart/minus")
	public String minusOne(
			@RequestParam("pid") Integer goodPhotoId,
			HttpSession httpSession,
			RedirectAttributes redirectAttributes) {
		
        UUID loginUserId = (UUID) httpSession.getAttribute("loginUserId");
		
		if(loginUserId == null) {
			return "401View";
		}
		
		cartService.minusOne(loginUserId, goodPhotoId);
		
		redirectAttributes.addFlashAttribute("minusCartOne", "商品數量已減一");
		
		return "redirect:/cart";
	}
	
	
	@GetMapping("/cart")
	public String cart(HttpSession httpSession,Model model) {
		
		UUID loginUserId = (UUID) httpSession.getAttribute("loginUserId");
		
		if(loginUserId == null) {
			return "401View";
		}
		
		List<Cart> cartList = cartService.findByUsersId(loginUserId);
		
		if(cartList.size() == 0) {
			model.addAttribute("emptyCart", "哭哭，購物車還沒有東西");
			return "cartView";
		}
		
		model.addAttribute("cartList", cartList);
		
		return "cartView";
	}
	
	

}
