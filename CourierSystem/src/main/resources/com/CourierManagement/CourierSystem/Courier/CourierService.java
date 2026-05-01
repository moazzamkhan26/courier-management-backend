package com.CourierManagement.CourierSystem.Courier;

import java.util.List;

public interface CourierService {
	
	CourierEntity addCourier(CourierEntity courier);
	List<CourierEntity> getAllCourier();
	CourierEntity getCourierById(Long Id); 
	void deleteCourier(Long Id);
	CourierRespDto updateCourierStatus(long id, String status);

}


