

package com.CourierManagement.CourierSystem.User;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user") 
public class UserController {

    @Autowired
    private UserService userService;

    // Add a new courier
    @PostMapping("/add")
    public UserEntity addUser(@RequestBody UserEntity user) {
        return userService.addUser(user);
    }

    // Get all couriers
    @GetMapping("/all")
    public List<UserEntity> getAllUsers() {
        return userService.getAllUsers();
    }

    // Update courier status
    @PutMapping("/update/{id}")
    public UserEntity updateUserStatus(@PathVariable long id, @RequestBody String status) {
        return userService.updateUserStatus(id, status);
    }

    // Delete a courier
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable long id) {
        userService.deleteUser(id);
        return "User with ID " + id + " deleted successfully!";
    }
}
