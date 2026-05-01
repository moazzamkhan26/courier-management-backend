package com.CourierManagement.CourierSystem.Delivery;

public enum DeliveryStatus {
    PENDING,        // Shipment created, waiting to be picked up
    PICKED_UP,      // Courier has collected the shipment from sender
    ON_THE_WAY,     // In transit to customer
    DELIVERED,      // Successfully delivered to customer
    FAILED,         // Delivery attempt failed (customer not available, address incorrect)
    RESCHEDULED,    // Failed but rescheduled for another attempt
    RETURNED        // Returned to sender after multiple failed attempts
}
