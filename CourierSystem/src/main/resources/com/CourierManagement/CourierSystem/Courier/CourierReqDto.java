package com.CourierManagement.CourierSystem.Courier;


import lombok.Data;

@Data
public class CourierReqDto {

	
	
	private long courierId;
    private String senderName;
    private String senderAddress;
    private String senderPhone;

    private String receiverName;
    private String receiverAddress;
    private String receiverPhone;

    private String status;

    private Long userId;     
    private Long companyId;
}
