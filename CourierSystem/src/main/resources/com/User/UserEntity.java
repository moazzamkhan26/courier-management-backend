package com.CourierManagement.CourierSystem.User;


import java.util.List;

import com.CourierManagement.CourierSystem.Courier.CourierEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class UserEntity {
	
	@Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	
	  private long userId;
	private String userName;
	private String email;
	private String password;
	private String status;
	
	@OneToMany
	@JoinColumn(name = "user_id")
	private List<CourierEntity> courier;
	

}
