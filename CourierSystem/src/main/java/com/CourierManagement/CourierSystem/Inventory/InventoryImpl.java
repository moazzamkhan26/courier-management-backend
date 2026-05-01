package com.CourierManagement.CourierSystem.Inventory;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.CourierManagement.CourierSystem.payload.MessageResponse;

@Service
public class InventoryImpl implements InventoryService {

    @Autowired
    private InventoryRepo inventoryRepo;

    @Autowired
    private InventoryMapper mapper;


   private InventoryEntity getActiveEntity(Long id) {
        return inventoryRepo.findById(id)
                .filter(InventoryEntity::getActive)
                .orElseThrow(() -> new RuntimeException("Inventory not found"));
    }


   		@Override
   		@Transactional
   		public MessageResponse addInventory(InventoryReqDto reqDto) {

        InventoryEntity entity = mapper.toEntity(reqDto);
        entity.setActive(true);               
        entity.setStatus(InventoryStatus.AVAILABLE);

        inventoryRepo.save(entity);

        return new MessageResponse("Inventory added successfully");
    }


   @Override
    public List<InventoryRespDto> getAllInventories() {

        return inventoryRepo.findByActiveTrue()   // BETTER THAN .stream().filter
                .stream()
                .map(mapper::toRespDto)
                .toList();
    }

@Override
    public InventoryRespDto getInventoryById(Long id) {

        InventoryEntity entity = getActiveEntity(id);
        return mapper.toRespDto(entity);
    }


   
    @Override
    @Transactional
    public MessageResponse deleteInventory(Long id) {

        InventoryEntity entity = getActiveEntity(id);
        entity.softDelete();

        return new MessageResponse("Inventory deleted successfully");
    }


  
    @Override
    @Transactional
    public MessageResponse updateInventory(Long id, InventoryReqDto reqDto) {

        InventoryEntity entity = getActiveEntity(id);

        mapper.updateEntityFromDto(reqDto, entity);
        // entity automatically saved because persistence context

        return new MessageResponse("Inventory updated successfully");
    }


    @Override
    @Transactional
    public MessageResponse updateInventoryStatus(Long id, InventoryStatus status) {

        InventoryEntity entity = getActiveEntity(id);
        entity.setStatus(status);

        return new MessageResponse("Inventory status updated successfully");
    }
}
