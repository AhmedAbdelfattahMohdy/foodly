package com.food_delivery.foodly.service;

import com.food_delivery.foodly.dto.reponse.OrderDTO;
import com.food_delivery.foodly.dto.request.OrderRequest;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Data
public abstract class  OrderHandler {
    protected OrderHandler nextHandler;

    public void setNext(OrderHandler next) 
    {
        this.nextHandler = next;
    }

    public abstract OrderDTO handleOrder(OrderRequest request, OrderDTO response);

    protected OrderDTO handleNext(OrderRequest request, OrderDTO response)
    {
        if (nextHandler != null)
        {
            return nextHandler.handleOrder(request, response);
        }
        return response;
    }
}
