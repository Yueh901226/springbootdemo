package com.example.demo.model;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

	// 文件: https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html#jpa.query-methods.query-creation
	
	List<Pokemon> findByName(String name);
	
	List<Pokemon> findByNameContaining(String name);
	
	@Query("from Pokemon where name = ?1")
	List<Pokemon> findPokemonByName(String name);
	
	@Query("from Pokemon where name = :n")
	List<Pokemon> findPokemonByName2(@Param("n") String name);
	
	@Query("from Pokemon where name = :n")
	Page<Pokemon> findPokemonByName3(@Param("n") String name, Pageable pgb);
	// 如果要總頁數、目前在第幾頁等 Page 物件的資訊，可以用 Page<Customer> 當回傳值，記得要帶 Pageable 進來
	
	// 只能下原生 sql 的情況，(無跨資料庫DBMS的功能)
	@Query(value="select top(5) * from Pokemon order by id",nativeQuery = true)
	List<Pokemon> findPokemonTopSQL();
	
	@Query("from Pokemon where name like %:n% ")
	List<Pokemon> findPokemonByNamelike(@Param("n") String name);
	
	@Transactional
	@Modifying
	@Query("update Pokemon set name = :n where id = :id ")
	Integer updatePokemonNameById(@Param("n") String name, @Param("id") Long id);
	
}
