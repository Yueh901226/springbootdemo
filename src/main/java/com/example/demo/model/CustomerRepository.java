package com.example.demo.model;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	// 文件: https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html#jpa.query-methods.query-creation
	
	List<Customer> findByName(String name);
	
	List<Customer> findByNameContaining(String name);
	
	@Query("from Customer where name = ?1")
	List<Customer> findCustomerByName(String name);
	
	@Query("from Customer where name = :n")
	List<Customer> findCustomerByName2(@Param("n") String name);
	
	@Query("from Customer where name = :n")
	Page<Customer> findCustomerByName3(@Param("n") String name, Pageable pgb);
	// 如果要總頁數、目前在第幾頁等 Page 物件的資訊，可以用 Page<Customer> 當回傳值，記得要帶 Pageable 進來
	
	// 只能下原生 sql 的情況，(無跨資料庫DBMS的功能)
	@Query(value="select top(5) * from customer order by id",nativeQuery = true)
	List<Customer> findCustomerTopSQL();
	
	@Query("from Customer where name like %:n% ")
	List<Customer> findCustomerByNamelike(@Param("n") String name);
	
	@Transactional
	@Modifying
	@Query("update Customer set name = :n where id = :id ")
	Integer updateCustomerNameById(@Param("n") String name, @Param("id") Long id);
	
}
