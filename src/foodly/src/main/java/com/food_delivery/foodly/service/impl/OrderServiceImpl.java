package com.food_delivery.foodly.service.impl;

import com.food_delivery.foodly.dto.reponse.OrderDetailsResponse;
import com.food_delivery.foodly.dto.request.UpdateOrderStatusRequest;
import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderStatus;
import com.food_delivery.foodly.entity.OrderStatusHistory;
import com.food_delivery.foodly.entity.User;
import com.food_delivery.foodly.exception.custom.InvalidOrderStatusTransitionException;
import com.food_delivery.foodly.exception.custom.OrderNotFoundException;
import com.food_delivery.foodly.exception.custom.StatusNotFoundException;
import com.food_delivery.foodly.exception.custom.UnauthorizedOrderAccessException;
import com.food_delivery.foodly.enums.Role;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.food_delivery.foodly.repository.OrderRepository;
import com.food_delivery.foodly.repository.OrderStatusHistoryRepository;
import com.food_delivery.foodly.repository.OrderStatusRepository;
import com.food_delivery.foodly.repository.UserRepository;
import com.food_delivery.foodly.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderStatusRepository orderStatusRepository;

    @Autowired
    private OrderStatusHistoryRepository orderStatusHistoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Override

    public OrderDetailsResponse updateOrderStatus(Long orderId, UpdateOrderStatusRequest request, User currentUser) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + orderId));

        OrderStatus newStatus = orderStatusRepository.findByName(request.getStatus())
                .orElseThrow(() -> new StatusNotFoundException("Status not found: " + request.getStatus()));

        if (!isUserAuthorized(currentUser, order, newStatus)) {
            throw new UnauthorizedOrderAccessException("User is not authorized to update the order status.");
        }

        if (!isValidTransition(order.getOrderStatus(), newStatus, currentUser.getRole())) {
            throw new InvalidOrderStatusTransitionException("Invalid status transition from " + order.getOrderStatus().getName() + " to " + newStatus.getName());
        }

        order.setOrderStatus(newStatus);

        OrderStatusHistory history = OrderStatusHistory.builder()
                .order(order)
                .status(newStatus)
                .notes(request.getNotes())
                .timestamp(LocalDateTime.now())
                .build();

        order.getStatusHistory().add(history);

        Order updatedOrder = orderRepository.save(order);

        return mapToOrderDetailsResponse(updatedOrder);
    }

    @Override
    public List<OrderDetailsResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::mapToOrderDetailsResponse)
                .collect(Collectors.toList());
    }

    private OrderDetailsResponse mapToOrderDetailsResponse(Order order) {

        OrderDetailsResponse response = new OrderDetailsResponse();
        response.setOrderId(order.getId());
        response.setStatus(order.getOrderStatus().getName());
        response.setCustomerId(order.getCustomer().getCustomerId());

        if (order.getRestaurantAdmin() != null) {
            response.setRestaurantAdminId(order.getRestaurantAdmin().getId());
        }

        if (order.getDeliveryDriver() != null) {
            response.setDeliveryDriverId(order.getDeliveryDriver().getId());
        }
        response.setItems(order.getItems());
        return response;
    }


    private boolean isUserAuthorized(User user, Order order, OrderStatus newStatus) {

        Role role = user.getRole();

        switch (role) {
            case CUSTOMER:
                return order.getCustomer().getUser().getId().equals(user.getId()) && newStatus.getName().equals("CANCELED");
            case RESTAURANT_ADMIN:
                return order.getRestaurantAdmin().getId().equals(user.getId());
            case DELIVERY_DRIVER:
                return order.getDeliveryDriver().getId().equals(user.getId());
            default:
                return false;
        }

    }

    private boolean isValidTransition(OrderStatus currentStatus, OrderStatus newStatus, Role role) {
        String currentStatusName = currentStatus.getName();
        String newStatusName = newStatus.getName();

        switch (role) {
            case RESTAURANT_ADMIN:
                return (currentStatusName.equals("PENDING") && newStatusName.equals("CONFIRMED")) ||
                        (currentStatusName.equals("CONFIRMED") && newStatusName.equals("PREPARING")) ||
                        (currentStatusName.equals("PREPARING") && newStatusName.equals("READY_FOR_PICKUP"));
            case DELIVERY_DRIVER:
                return (currentStatusName.equals("READY_FOR_PICKUP") && newStatusName.equals("PICKED_UP")) ||
                        (currentStatusName.equals("PICKED_UP") && newStatusName.equals("DELIVERED"));
            case CUSTOMER:
                return currentStatusName.equals("PENDING") && newStatusName.equals("CANCELED");
            default:
                return false;

        }

    }

}

    
