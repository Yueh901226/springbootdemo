package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;
import com.example.demo.model.EmployeeDAO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeDAO employeeDAO;
	
	@GetMapping("/emp/add")
	public String add1() {
		
		employeeDAO.saveEmp("Mary", "1313123");
		
		return "新增OK!";
	}
	
	@GetMapping("/emp/find")
	public String findEmp() {
		
		Employee employee = employeeDAO.findById(2);
		
		if(employee != null) {
			return "姓名: " + employee.getName() + " 電話: " + employee.getPhoneNumber();
		}
		
		return "沒有這筆資料";
	}
	
	@GetMapping("/emp/q1")
	public List<Employee>  findByName() {
		
		List<Employee> empList = employeeDAO.findEmpByName("jerry");
		
		return empList;
	}
	
	@GetMapping("/emp/update")
	public String testUpdate() {
		
		Employee employee = employeeDAO.updatePhoneById(1, "6666666");
		
		if(employee != null) {
			return "修改OK!";
		}
		
		return null;
	}
	
	@GetMapping("/emp/delete")
	public String deleteEmp() {
		
		employeeDAO.deleteEmpById(1);
		
		return "刪除OK";
	}
	
	
	
	
	

}
