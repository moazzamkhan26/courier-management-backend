package com.CourierManagement.CourierSystem.User;
import lombok.Data;

@Data
public class UserRespDto {

	  private long userId;
		private String userName;
		private String email;
	
		private String courierName;
		private long courierId;
		
}
