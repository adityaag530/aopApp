package com.aditya.aopApp.services.impl;

import com.aditya.aopApp.services.ShipmentService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/*
 * @author adityagupta
 * @date 28/07/25
 */

@SpringBootTest
@Slf4j
class ShipmentServiceImplTest {

    @Autowired
    private ShipmentService shipmentService;

    @Test
    void orderPackage() {
       String orderString =  shipmentService.orderPackage(4L);
       log.info(orderString);
    }

    @Test
    void trackPackage() {
        shipmentService.trackPackage(4L);
    }
}