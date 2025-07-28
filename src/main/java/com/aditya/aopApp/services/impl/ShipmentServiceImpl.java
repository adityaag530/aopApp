package com.aditya.aopApp.services.impl;


/*
 * @author adityagupta
 * @date 28/07/25
 */

import com.aditya.aopApp.services.ShipmentService;
import com.aditya.aopApp.services.aspect.MyLogging;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class ShipmentServiceImpl implements ShipmentService {

    @Override
    @MyLogging
    public String orderPackage(Long orderId) {

        // secondary code - additional functionality
        // log.info("orderPackage is called");

        // primary code - business logic
        try {
            log.info("Processing the order...");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            log.error("Error occured while processing the order", e);
        }
        return "Order has ben processed successfully, orderId: " + orderId;
    }

    @Override
    @Transactional
    public String trackPackage(Long orderId) {
        // log.info("trackPackage is called");

        try {
            log.info("Tracking the order...");
            Thread.sleep(500);
            throw new RuntimeException("Exception occured during trackPackage");
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
    }
}
