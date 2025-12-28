package com.food_delivery.foodly.controller;

import com.food_delivery.foodly.dto.response.CartDTO;
import com.food_delivery.foodly.dto.response.ModifyCartItemResponse;
import com.food_delivery.foodly.dto.request.ModifyCartItemRequest;
import com.food_delivery.foodly.entity.Cart;
import com.food_delivery.foodly.repository.CartRepository;
import com.food_delivery.foodly.service.CartService;
import com.food_delivery.foodly.util.dto.GenericApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/carts")
public class CartController {

    private final CartService cartService;
    private CartRepository repository;


    @GetMapping("")
    public ResponseEntity<Cart> getAllCart() {
        List<Cart> carts = repository.findAll();
        return ResponseEntity.ok(carts.get(0));
    }


//    //add item to cart by cart_id
//    @PostMapping("/item/{cartId}")
//    public ResponseEntity<GenericApiResponse> addCartItem(@Valid @RequestBody CartItemRequestDTO cartItemRequest){
//
//        GenericApiResponse cartResponse = cartService.addCartItem(cartItemRequest);
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(cartResponse);
//    }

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
    public ResponseEntity<GenericApiResponse> clearCart(@PathVariable Long cartId) {
        cartService.clearCart(cartId);
        return ResponseEntity.ok(new GenericApiResponse("Succefully cleared cart!", true, null));
    }


    @DeleteMapping("/{cartItemId}/customer/{customerId}")
    public ResponseEntity<GenericApiResponse> removeCartItem(@PathVariable Long cartItemId, @PathVariable Long customerId) {
        CartDTO cart = cartService.deleteCartItem(customerId, cartItemId);
        return ResponseEntity.ok(new GenericApiResponse(cart, true, null));
    }


}
