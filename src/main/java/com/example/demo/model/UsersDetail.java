package com.example.demo.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="usersDetail")
@Getter
@Setter
@NoArgsConstructor
public class UsersDetail {
	
	@Id
	private UUID id;

	private String address;
	
	private String phone;
	
	private String cardNumber;
	
	@MapsId // 本Entity (UsersDetail)的id 是對面的PK
	@JoinColumn(name="users_id")
	@OneToOne(fetch = FetchType.LAZY)
	private Users users;
	
	
	
}
