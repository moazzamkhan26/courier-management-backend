package com.CourierManagement.CourierSystem.Courier;
import lombok.Data;

@Data
public class CourierRespDto {

	
	private long courierId;
    private String senderName;
    private String receiverName;

    private String status;

    private String userName;     // instead of userId, return user's name
    private String companyName;  // instead of companyId, return company's name
}
