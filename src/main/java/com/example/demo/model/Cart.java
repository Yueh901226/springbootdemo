package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="cart")
public class Cart {
		
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false)
	private Integer countNum;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="users_id", nullable = false)
	private Users users;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="goodPhoto_id", nullable = false)
	private GoodPhoto goodPhoto;
	
	
}
