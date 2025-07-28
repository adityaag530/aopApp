package com.aditya.aopApp.services;


/*
 * @author adityagupta
 * @date 28/07/25
 */

public interface ShipmentService {
    public String orderPackage(Long orderId);
    public String trackPackage(Long orderId);
}
