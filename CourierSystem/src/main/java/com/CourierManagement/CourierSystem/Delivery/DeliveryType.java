package com.CourierManagement.CourierSystem.Delivery;

public enum DeliveryType {
    HOME_DELIVERY,      // Delivered at customer's home/office
    PICKUP_POINT,       // Customer collects from a pickup/collection center
    BRANCH_DELIVERY,    // Customer collects from a courier branch
    LOCKER_DELIVERY,    // Delivered to a smart locker (optional feature)
    SELF_PICKUP         // Customer comes to take parcel personally
}
