package org.example.service;

import org.example.model.item.FoodItem;
import org.example.model.item.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ConsumptionService { // Adds a layer between Food and Good services and CarbonService
    // It doesn't take in account for transport related items, which should be fixed
    // TODO: this is hella confusing with CarbonService and CarbonController that should oversee everything carbon related
    private final FoodService foodService;
    private final GoodService goodService;

    public ConsumptionService(FoodService foodService, GoodService goodService) {
        this.foodService = foodService;
        this.goodService = goodService;
    }

    public Double getCarbonValue(Item item, String itemCategory){
        return switch (itemCategory) {
            case "food" -> item.getQuantity() * foodService.getCostPerUnit(item.getObjectId());
            case "good" -> item.getQuantity() * goodService.getCostPerUnit(item.getObjectId());
            default -> throw new IllegalArgumentException("Invalid item category");
        };
    }

    public List<Double> getCarbonValues(List<? extends Item> items, String itemCategory) {
        List<Double> carbonValues = new ArrayList<>();
        for (Item item : items) {
            carbonValues.add(getCarbonValue(item, itemCategory));

        }
        return carbonValues;
    }

    public Double getTotalCost(List<FoodItem> items) {
        double result = 0.0;
        for (FoodItem foodItem : items) {
            result += foodItem.getQuantity()*foodService.getCostPerUnit(foodItem.getObjectId());
        }
        return result;
    }
}
