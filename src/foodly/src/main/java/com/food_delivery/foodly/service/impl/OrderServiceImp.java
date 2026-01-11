package com.food_delivery.foodly.service.impl;

import com.food_delivery.foodly.dto.response.ErrorResponse;
import com.food_delivery.foodly.dto.response.OrderHistoryItemDTO;
import com.food_delivery.foodly.dto.response.OrderHistoryPageDTO;
import com.food_delivery.foodly.dto.response.OrderResponse;
import com.food_delivery.foodly.dto.request.PlaceOrderRequest;
import com.food_delivery.foodly.repository.*;
import com.food_delivery.foodly.service.OrderService;
import com.food_delivery.foodly.entity.Cart;
import com.food_delivery.foodly.entity.CartItem;
import com.food_delivery.foodly.entity.MenuItem;
import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderItem;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

import java.time.OffsetDateTime;
import java.util.List;

@AllArgsConstructor
@Service
public class OrderServiceImp implements OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final MenuItemRepository menuItemRepository;
    private final CustomerRepository customerRepository;
    private final RestaurantRepository restaurantRepository;
    private final OrderStatusRepository orderStatusRepository;


    @Override
    public OrderResponse placeOrder(PlaceOrderRequest placeOrderRequest) {
        // Validate cart belongs to customerId and fetch cart
        Cart cart = validateAndGetCart(placeOrderRequest.getCartId(), placeOrderRequest.getCustomerId());

        // Step 2: Validate cart has items
        validateCartHasItems(cart);

        // Step 3: Validate items in stock
        validateItemsInStock(cart);

        // Step 4: Calculate total price
        BigDecimal totalPrice = calculateTotalPrice(cart);

        // Step 5: Create order entity
        Order order = Order.builder()
                .customer(customerRepository.findById(cart.getCustomerId())
                        .orElseThrow(() -> new RuntimeException("Customer not found")))
                .restaurant(restaurantRepository.findById(cart.getRestaurantId())
                        .orElseThrow(() -> new RuntimeException("Restaurant not found")))
                .deliveryAddress(placeOrderRequest.getDeliveryAddress())
                .orderTotalAmount(totalPrice)
                .orderStatus(orderStatusRepository.findByName("PENDING")  // Fetch PENDING status from DB
                        .orElseThrow(() -> new RuntimeException("Order status not found")))
                .createdAt(OffsetDateTime.now())
                .updatedAt(OffsetDateTime.now())
                .build();

        Order savedOrder = orderRepository.save(order);

        // Step 6: Create order items from cart items
        for (CartItem cartItem : cart.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(cartItem.getMenuItemId())
                    .orElseThrow(() -> new RuntimeException("MenuItem not found"));

            BigDecimal itemTotalPrice = menuItem.getMenuItemPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getCartItemQuantity()));

            OrderItem orderItem = OrderItem.builder()
                    .order(savedOrder)
                    .menuItemId(cartItem.getMenuItemId())
                    .itemName(menuItem.getMenuItemName())
                    .quantity(cartItem.getCartItemQuantity())
                    .unitPrice(menuItem.getMenuItemPrice())
                    .totalPrice(itemTotalPrice)
                    .createdAt(OffsetDateTime.now())
                    .updatedAt(OffsetDateTime.now())
                    .build();

            orderItemRepository.save(orderItem);
        }
import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderItem;
import com.food_delivery.foodly.exception.custom.OrderNotFoundException;
import com.food_delivery.foodly.repository.OrderItemRepository;
import com.food_delivery.foodly.repository.OrderRepository;
import com.food_delivery.foodly.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;


    @Override
    public Order getOrderSummary(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(
                        () -> new OrderNotFoundException(orderId)
                );
    }

    @Override
    public List<OrderItem> getOrderItems(Long orderId) {
        return orderItemRepository.findOrderById(orderId);
    }

}

        // Step 6: Delete cart (once, after loop)
        // Clear cart
        cartRepository.delete(cart);

        // Step 7: Return response
        return OrderResponse.builder()
                .orderId(savedOrder.getId())
                .customerId(savedOrder.getCustomer().getId())
                .deliveryAddress(savedOrder.getDeliveryAddress())
                .totalPrice(savedOrder.getOrderTotalAmount().doubleValue())
                .orderStatus(savedOrder.getOrderStatus().toString())
                .createdAt(savedOrder.getCreatedAt().toString())
                .updatedAt(savedOrder.getUpdatedAt().toString())
                .build();
    }

    private Cart validateAndGetCart (Long cartId, Long customerId){
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found with ID: " + cartId));
        if (!cart.getCustomerId().equals(customerId)) {
            throw new RuntimeException("Cart does not belong to this customer");
        }
        return cart;
    }

    private BigDecimal calculateTotalPrice (Cart cart){
        return cart.getItems().stream()
                .map(item -> {
                    MenuItem menuItem = menuItemRepository.findById(item.getMenuItemId())
                            .orElseThrow(() -> new RuntimeException("MenuItem not found"));
                    return menuItem.getMenuItemPrice()
                            .multiply(BigDecimal.valueOf(item.getCartItemQuantity()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private void validateCartHasItems (Cart cart){
        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty, Cannot place order");
        }
    }

    private void validateItemsInStock (Cart cart){
        for (CartItem cartItem : cart.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(cartItem.getMenuItemId())
                    .orElseThrow(() -> new RuntimeException("MenuItem not found"));
            if (menuItem.getMenuItemStockQuantity() < cartItem.getCartItemQuantity()) {
                throw new RuntimeException("Insufficient stock for item: " + menuItem.getMenuItemName());
            }
        }
    }

    @Override
    public OrderResponse getOrderById(Long orderId) {
        return null;
    }

    @Override
    public List<OrderResponse> getCustomerOrders(Long customerId) {
        return List.of();
    }

    @Override
    public OrderResponse cancelOrder(Long orderId) {
        return null;
    }

    @Override
    public OrderResponse updateOrderStatus(Long orderId, String status) {
        return null;
    }

    public Object getOrderHistory(Long customerId, int page, int size) {
        // 1) check if customer exists
        boolean exists = customerRepository.existsById(customerId);
        if (!exists) {
            ErrorResponse errorResponse = ErrorResponse.builder()
                    .success(false)
                    .message("Customer with ID " + customerId + " not found")
                    .errorCode("CUSTOMER_NOT_FOUND").build();
            return errorResponse;
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Order> orders = orderRepository.findByCustomerId(customerId, pageable);
        List<OrderHistoryItemDTO> orderItems = orders.getContent()
                .stream()
                .map(this::mapToHistoryItem)
                .toList();
//        order -> this.mapToHistoryItem(order)

        OrderHistoryPageDTO dto = OrderHistoryPageDTO.builder()
                .page(orders.getNumber())
                .size(orders.getSize())
                .totalElements(orders.getTotalElements())
                .totalPages(orders.getTotalPages())
                .orders(orderItems)
                .build();
        return dto;
    }

    private OrderHistoryItemDTO mapToHistoryItem(Order order) {
        return OrderHistoryItemDTO.builder()
                .orderId(order.getId())
                .restaurantName(order.getRestaurant().getName())
                .status(order.getOrderStatus().getName())
                .totalAmount(order.getOrderTotalAmount())
                .createdAt(order.getCreatedAt())
                .estimatedDeliveryTime(order.getEstimatedDeliveryTime())
                .itemsCount(order.getItems().size())
                .build();
    }
}