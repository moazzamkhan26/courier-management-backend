package com.CourierManagement.CourierSystem.Courier;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourierImpl implements CourierService {

    @Autowired
    private CourierRepo courierRepo;

    @Override
    public CourierEntity addCourier(CourierEntity courier) {
        return courierRepo.save(courier);
    }

    @Override
    public List<CourierEntity> getAllCourier() {
        return courierRepo.findAll();
    }

    @Override
    public CourierEntity getCourierById(Long id) {
        return courierRepo.findById(id).orElse(null);
    }

    @Override
    public void deleteCourier(Long id) {
        courierRepo.deleteById(id);
    }

    // ✅ Added missing method
    @Override
    public CourierRespDto updateCourierStatus(long id, String status) {
        return courierRepo.findById(id)
                .map(courier -> {
                    courier.setStatus(status);
                    courierRepo.save(courier);

                    CourierRespDto dto = new CourierRespDto();
                    dto.setCourierId(courier.getCourierId());
                    dto.setStatus(courier.getStatus());
                    return dto;
                })
                .orElseThrow(() -> new RuntimeException("Courier not found with ID: " + id));
        
    
 
}}
