package com.food_delivery.foodly.controller;

import com.food_delivery.foodly.dto.response.OrderHistoryPageDTO;
import com.food_delivery.foodly.service.CustomerService;
import com.food_delivery.foodly.service.OrderService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Data
@AllArgsConstructor

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final OrderService orderService;

    // List order history
    @GetMapping("/{customerId}/orders")
    public ResponseEntity<Object> getOrderHistory(
            @PathVariable Long customerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Object response = orderService.getOrderHistory(customerId, page, size);
        return ResponseEntity.ok(response);
    }


    // Account deactivation
    @PatchMapping("/{customerId}/deactivate")
    public ResponseEntity<Object> deactivateAccount(@PathVariable Long customerId) {
        customerService.deactivateAccount(customerId);
        return ResponseEntity.ok("Account deactivated");
    }

}
