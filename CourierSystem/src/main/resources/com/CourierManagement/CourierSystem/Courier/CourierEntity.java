package com.CourierManagement.CourierSystem.Courier;


import com.CourierManagement.CourierSystem.Company.CompanyEntity;
import com.CourierManagement.CourierSystem.User.UserEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class CourierEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long trackingId;
 	private long courierId;

	private String receiverName;
	private String receiverAddress;
	private String receiverPhone;
	
	private String senderName;
	private String senderAddress;
	private String senderPhone;
	
	private String status;
	
	@OneToOne
	@JoinColumn(name = "user_id")
	private UserEntity user;
	
	  @ManyToOne
	  @JoinColumn(name = "company_id")   
	  private CompanyEntity company;
	
}
