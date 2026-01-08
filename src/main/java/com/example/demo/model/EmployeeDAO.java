package com.example.demo.model;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Transactional(readOnly = true)
@Repository
public class EmployeeDAO {
	
	// DAO: Data Access Object : 專門做資料存取的物件
	
	@PersistenceContext
	private EntityManager entityManager;
	
	@Transactional  // AOP 程式設計
	public void saveEmp(String name, String phoneNumber) {
		
//		entityManager.getTransaction().begin();
		
		Employee emp = new Employee();
		emp.setName(name);
		emp.setPhoneNumber(phoneNumber);
		
		entityManager.persist(emp);
		
//		entityManager.getTransaction().commit();
	}
	
	public Employee findById(Integer id) {
		return entityManager.find(Employee.class, id);
	}
	
	@Transactional
	public Employee updatePhoneById(Integer id, String newPhoneNumber) {
		Employee emp = entityManager.find(Employee.class, id);
		
		if(emp != null) {
			emp.setPhoneNumber(newPhoneNumber);
			return emp;
		}
		
		return null;
	}
	
	public List<Employee> findEmpByName(String name){
		
		String jpql = "from Employee where name = :n";
		
		Query query = entityManager.createQuery(jpql, Employee.class);
		query.setParameter("n", name);
		
		return query.getResultList();	
	}
	
	// 透過 id 做刪除
	@Transactional
	public void deleteEmpById(Integer id) {
		Employee emp = entityManager.find(Employee.class, id);
		
		if(emp != null) {
			entityManager.remove(emp);
		}
	}
	

}
