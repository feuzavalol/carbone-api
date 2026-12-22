package org.example.service;

import org.example.model.*;
import org.example.model.responses.CarbonResponse;
import org.example.model.transport.Transport;
import org.example.service.transport.TransportService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CarbonService {
    private final TransportService transportService;
    private final FoodService foodService;
    private final GoodService goodService;

    public CarbonService(TransportService transportService, FoodService foodService, GoodService goodService) {

        this.transportService = transportService;
        this.foodService = foodService;
        this.goodService = goodService;
    }

    public double getCarbonValue(Food food, double quantity){
        return food.getCostPerUnit()*quantity;
    }

    public double getCarbonValue(Transport transport, double distance){
        return transport.getCost_per_unit()*distance;
    }

    public double getCarbonValue(Good good, double quantity){
        return good.getCostPerUnit()*quantity;
    }

    public CarbonResponse getTransportCarbonValue(UUID id, double distance) {
        Transport transport = transportService.findById(id);
        return new CarbonResponse(transport.getCost_per_unit()*distance);
    }

    public CarbonResponse getFoodCarbonValue(UUID id, double distance) {
        Food food = foodService.findById(id);
        return new CarbonResponse(food.getCostPerUnit()*distance);
    }

    public CarbonResponse getGoodCarbonValue(UUID goodId, double distance) {
        Good good = goodService.findById(goodId);
        return new CarbonResponse(good.getCostPerUnit()*distance);
    }

}
