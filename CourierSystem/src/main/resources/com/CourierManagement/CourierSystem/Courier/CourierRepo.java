package com.CourierManagement.CourierSystem.Courier;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface CourierRepo extends JpaRepository<CourierEntity, Long>{

}
