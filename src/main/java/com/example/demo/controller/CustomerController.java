package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Customer;
import com.example.demo.model.CustomerRepository;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
public class CustomerController {
	
	@Autowired
	private CustomerRepository cusRepo;
	
	@GetMapping("/cus/test1")
	public Customer test1() {
		
		Customer cus1 = new Customer();
		cus1.setName("Jerry");
		cus1.setLevel(3);
		
		return cusRepo.save(cus1);
	}
	
	@GetMapping("/cus/test2")
	public List<Customer> test2() {
		
		List<Customer> cusList = new ArrayList<>();
		
		Customer cus1 = new Customer();
		cus1.setName("Mary5");
		cus1.setLevel(5);
		
		Customer cus2 = new Customer();
		cus2.setName("阿文5");
		cus2.setLevel(3);
		
		cusList.add(cus1);
		cusList.add(cus2);
		
		List<Customer> resList = cusRepo.saveAll(cusList);
		
		return resList;
	}
	
	@GetMapping("/cus/test3")
	public Customer test3() {
		
		Optional<Customer> op = cusRepo.findById((long) 2);
		
		if(op.isPresent()) {
			Customer cus = op.get();
			return cus;
		}
		
		return null;
	}
	
	@GetMapping("/cus/test4")
	public List<Customer> test4() {
		
		return cusRepo.findAll();
	}
	
	@GetMapping("/cus/test5")
	public String test5() {
		
		cusRepo.deleteById((long) 3);
		
		return "已刪除";
	}
	
	@GetMapping("/cus/test6")
	public String test6Update() {
		
		Optional<Customer> optional = cusRepo.findById((long) 1);
		
		if(optional.isPresent()) {
			Customer cus = optional.get();
			cus.setName("Jerry666");
			cusRepo.save(cus);  
			// 讓物件從 Detached 狀態回到 Persistent(Managed) 狀態，
			// 若物件有 id, 則會做 sql update, 若沒有 id 則做 sql insert into 
		}	
		
//		if(optional.isPresent()) {
//			Customer cus = optional.get();
//			cus.setName("Jerry777");  // 可以搭配 @Transactional 取得交易，但不建議在這邊做
//		}	

		return "修改OK~";
	}
	
	@GetMapping("/cus/test7")
	public Page<Customer> test7() {
		
		Pageable pgb = PageRequest.of(2, 2, Sort.Direction.ASC, "id");
		
		Page<Customer> page= cusRepo.findAll(pgb);
		
		return page;
	}
	
	@GetMapping("/cus/testQuery1")
	public List<Customer> testQuery1() {
		
//		List<Customer> result = cusRepo.findCustomerByName("Mary2");
//		List<Customer> result = cusRepo.findCustomerByName2("Mary2");
		
		Pageable pgb = PageRequest.of(1, 2, Sort.Direction.ASC, "id");
		
//		List<Customer> result = cusRepo.findCustomerByName2("Mary2");
		
//		Page<Customer> pageResult = cusRepo.findCustomerByName3("Mary2", pgb);
		
//		List<Customer> result = cusRepo.findCustomerByNamelike("文");
		
//		List<Customer> result = cusRepo.findByName("Mary2");
		
		List<Customer> result = cusRepo.findByNameContaining("r");
		
		return result;
	}
	
	@GetMapping("/cus/testQuery2")
	public List<Customer> testNativeSQLQuery() {	
		return cusRepo.findCustomerTopSQL();
	}
	
	
	@GetMapping("/cus/testQuery3")
	public Integer testUpdateQuery() {	
		
		Integer changedCount = cusRepo.updateCustomerNameById("Jerry888", (long) 1);
		
		return changedCount;
	}
	
	
	
	

}
