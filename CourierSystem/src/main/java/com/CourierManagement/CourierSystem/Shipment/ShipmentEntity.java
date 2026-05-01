package com.CourierManagement.CourierSystem.Shipment;

import java.time.LocalDate;
import java.time.LocalTime;

import com.CourierManagement.CourierSystem.BaseEntity.BaseEntity;
import com.CourierManagement.CourierSystem.Branch.BranchEntity;
import com.CourierManagement.CourierSystem.Customer.CustomerEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Shipment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shipment_id")
    private Long shipmentId;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

    public void softDelete() {
        this.isDeleted = true;
    }

    @Column(name = "sender_name", nullable = false, length = 100)
    private String senderName;

    @Column(name = "sender_address", nullable = false, length = 200)
    private String senderAddress;

    @Column(name = "sender_phone", length = 15)
    private String senderPhone;

    @Column(name = "receiver_name", nullable = false, length = 100)
    private String receiverName;

    @Column(name = "receiver_address", nullable = false, length = 200)
    private String receiverAddress;

    @Column(name = "receiver_phone", length = 15)
    private String receiverPhone;

    private LocalDate shipmentDate;
    private LocalTime shipmentTime;

    @Enumerated(EnumType.STRING)
    private ShipmentStatus shipmentStatus;

    @Enumerated(EnumType.STRING)
    private ShipmentType shipmentType;

    private int shipmentQuantity;
    private double packageWeight;

    @Column(unique = true)
    private String trackingNumber;

    // ✅ FIXED
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_branch_id")
    private BranchEntity sourceBranch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_branch_id")
    private BranchEntity destinationBranch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

	public Object getBranch() {
		// TODO Auto-generated method stub
		return null;
	}
}