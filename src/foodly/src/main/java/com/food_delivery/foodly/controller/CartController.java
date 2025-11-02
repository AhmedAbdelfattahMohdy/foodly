package com.food_delivery.foodly.controller;

import com.food_delivery.foodly.dto.reponse.CartDTO;
import com.food_delivery.foodly.dto.reponse.ModifyCartItemResponse;
import com.food_delivery.foodly.dto.request.ModifyCartItemRequest;
import com.food_delivery.foodly.entity.Cart;
import com.food_delivery.foodly.service.CartService;
import com.food_delivery.foodly.util.dto.GenericApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cart/items")
public class CartController {

    private final CartService cartService;

    // NOTE: for testing purpose only
    @GetMapping
    public String welcome() {
        return "Welcome to Cart API";
    }

    @PutMapping("/{cartItemId}")
    public ResponseEntity<ModifyCartItemResponse> modifyCartItem(
            @PathVariable("cartItemId") Long cartItemId,
            @RequestBody ModifyCartItemRequest request,
            @RequestHeader(value = "userId") Long userId) {
        log.info("User {} modifying cart item {} with new quantity {}", userId, cartItemId, request.getNewQuantity());
        ModifyCartItemResponse response = cartService.modifyCartItem(cartItemId, request, userId);
        log.info("ModifyCart operation completed for user {} - cart total: {}", userId, response.getCart().getTotalAmount());
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<GenericApiResponse> clearCart(@PathVariable Long cartId)
    {

        cartService.clearCart(cartId);

        return ResponseEntity.ok(new GenericApiResponse("Succefully cleared cart!", true, null));
    }


    @DeleteMapping("/{cartItemId}/customer/{customerId}")
    public ResponseEntity<GenericApiResponse> removeCartItem(@PathVariable Long cartItemId, @PathVariable Long customerId)
    {
        CartDTO cart = cartService.deleteCartItem(customerId,cartItemId);

        return ResponseEntity.ok(new GenericApiResponse(cart,true,null));
    }



}
