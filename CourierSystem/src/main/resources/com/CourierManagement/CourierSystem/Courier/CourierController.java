package com.CourierManagement.CourierSystem.Courier;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/couriers")
public class CourierController {

    @Autowired
    private CourierService courierService;

    // Add a new courier
    @PostMapping("/add")
    public CourierEntity addCourier(@RequestBody CourierEntity courier) {
        return courierService.addCourier(courier);
    }

    // Get all couriers
    @GetMapping("/all")
    public List<CourierEntity> getAllCouriers() {
        return courierService.getAllCourier();
    }

    // Update courier status
    @PutMapping("/update/{id}")
    public CourierRespDto updateCourierStatus(@PathVariable long id, @RequestBody String status) {
        return courierService.updateCourierStatus(id, status);
    }

    // Delete a courier
    @DeleteMapping("/delete/{id}")
    public String deleteCourier(@PathVariable long id) {
        courierService.deleteCourier(id);
        return "Courier with ID " + id + " deleted successfully!";
    }
}
