package com.food_delivery.foodly.service.impl;

import com.food_delivery.foodly.dto.reponse.OrderDTO;
import com.food_delivery.foodly.dto.request.OrderRequest;
import com.food_delivery.foodly.entity.CartItem;
import com.food_delivery.foodly.entity.Customer;
import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderStatus;
import com.food_delivery.foodly.repository.OrderRepository;
import com.food_delivery.foodly.repository.OrderStatusRepository;
import com.food_delivery.foodly.service.OrderHandler;
import com.food_delivery.foodly.service.OrderService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.ast.Or;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImp extends OrderHandler implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderStatusRepository orderStatusRepository;

    private  List<OrderStatus> orderStatuses;



    @Override
    public void cancelOrder(Long orderId)
    {
        Order order = orderRepository.findById(orderId).get();

        if(order.getOrderStatus().getName().equalsIgnoreCase("pending"))
        {
            OrderStatus cancelled = orderStatuses.get(4);
            order.setOrderStatus(cancelled);
        }

        else  throw new IllegalArgumentException("order can not be cancelled!");



    }

    @PostConstruct
    private void populateStatus()
    {
        orderStatuses = orderStatusRepository.findAll();
        log.info("Loaded {} order statuses from database", orderStatuses.size());
    }


    @Override
    public OrderDTO handleOrder(OrderRequest request, OrderDTO response) {



        Order order = Order.builder() // set customer and status
                .createdAt(OffsetDateTime.from(Instant.now()))
                .createdBy(request.getCustomerId())
                .deliveryAddress(request.getDeliveryAddress())
                .build();

        // set order details to the response

        return handleNext(request,response);
    }
}
