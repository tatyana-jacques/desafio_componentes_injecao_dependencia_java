package com.tatyanajacques.Desafio01.services;

import com.tatyanajacques.Desafio01.entities.Order;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order){
        if (order.getBasic()<100.0)
            return 20.0;
        else if(order.getBasic()<200)
            return 12.0;
        else
            return 0;
    }
}
