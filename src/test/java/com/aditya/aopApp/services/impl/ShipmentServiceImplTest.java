package com.aditya.aopApp.services.impl;

import com.aditya.aopApp.services.ShipmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/*
 * @author adityagupta
 * @date 28/07/25
 */

@SpringBootTest
class ShipmentServiceImplTest {

    @Autowired
    private ShipmentService shipmentService;

    @Test
    void orderPackage() {
        shipmentService.orderPackage(4L);
    }

    @Test
    void trackPackage() {
        shipmentService.trackPackage(4L);
    }
}