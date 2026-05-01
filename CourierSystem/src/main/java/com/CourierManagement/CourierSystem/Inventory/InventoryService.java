package com.CourierManagement.CourierSystem.Inventory;

import java.util.List;
import com.CourierManagement.CourierSystem.payload.MessageResponse;

public interface InventoryService {

	    MessageResponse addInventory(InventoryReqDto reqDto);

        List<InventoryRespDto> getAllInventories();
        InventoryRespDto getInventoryById(Long id);

        MessageResponse updateInventoryStatus(Long id, InventoryStatus status);

		MessageResponse updateInventory(Long id, InventoryReqDto reqDto);
		
		MessageResponse deleteInventory(Long id);

}
