package com.CourierManagement.CourierSystem.PricingAndTariff;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CourierManagement.CourierSystem.Company.CompanyRepo;
import com.CourierManagement.CourierSystem.Branch.BranchRepo;
import com.CourierManagement.CourierSystem.payload.MessageResponse;

@Service
public class TariffImpl implements TariffService {

    @Autowired
    private TariffRepo tariffRepo;

    @Autowired
    private CompanyRepo companyRepo;

    @Autowired
    private BranchRepo branchRepo;

    @Autowired
    private TariffMapper mapper;

    @Override
    public MessageResponse addTariff(TariffReqDto reqDto) {
        TariffEntity entity = mapper.toEntity(reqDto);
        
        // Set default values
        entity.setStatus(TariffStatus.ACTIVE);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setIsDeleted(false);

        // Set company
        entity.setCompany(companyRepo.findById(reqDto.companyId())
                .orElseThrow(() -> new RuntimeException("Company not found")));


        tariffRepo.save(entity);
        return new MessageResponse("Tariff added successfully");
    }

    @Override
    public List<TariffRespDto> getAllTariffs() {
        return tariffRepo.findAll().stream()
                .filter(t -> !Boolean.TRUE.equals(t.getIsDeleted()))
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public TariffRespDto getTariffById(Long id) {
        TariffEntity entity = tariffRepo.findById(id)
                .filter(t -> !Boolean.TRUE.equals(t.getIsDeleted()))
                .orElseThrow(() -> new RuntimeException("Tariff not found"));

        return mapper.toDto(entity);
    }


    @Override
    public MessageResponse deleteTariff(Long id) {
        TariffEntity entity = tariffRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tariff not found"));
        entity.setIsDeleted(true);
        entity.setUpdatedAt(LocalDateTime.now());
        tariffRepo.save(entity);
        return new MessageResponse("Tariff deleted successfully");
    }

    @Override
    public MessageResponse updateTariffStatus(Long id, TariffStatus status) {
        TariffEntity entity = tariffRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tariff not found"));
        entity.setStatus(status);
        entity.setUpdatedAt(LocalDateTime.now());
        tariffRepo.save(entity);
        return new MessageResponse("Tariff status updated successfully");
    }

    @Override
    public MessageResponse updateTariff(Long id, TariffReqDto reqDto) {
        TariffEntity entity = tariffRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tariff not found"));

        // Update fields from ReqDto
        mapper.updateEntityFromDto(reqDto, entity);
        entity.setUpdatedAt(LocalDateTime.now());

        tariffRepo.save(entity);
        return new MessageResponse("Tariff updated successfully");
    }

	public BranchRepo getBranchRepo() {
		return branchRepo;
	}

	public void setBranchRepo(BranchRepo branchRepo) {
		this.branchRepo = branchRepo;
	}
}
