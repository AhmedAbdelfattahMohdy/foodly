package com.food_delivery.foodly.service.impl;

import com.food_delivery.foodly.dto.reponse.CartDTO;
import com.food_delivery.foodly.dto.reponse.CartItemDTO;
import com.food_delivery.foodly.dto.reponse.ModifyCartItemResponse;
import com.food_delivery.foodly.dto.request.CartItemRequestDTO;
import com.food_delivery.foodly.dto.request.ModifyCartItemRequest;
import com.food_delivery.foodly.entity.Cart;
import com.food_delivery.foodly.entity.CartItem;
import com.food_delivery.foodly.entity.MenuItem;
import com.food_delivery.foodly.enums.CartStatus;
import com.food_delivery.foodly.exception.custom.CustomerNotFoundException;
import com.food_delivery.foodly.exception.custom.InvalidCartStatusException;
import com.food_delivery.foodly.exception.custom.MenuItemNotFoundException;
import com.food_delivery.foodly.exception.custom.UnauthorizedCartAccessException;
import com.food_delivery.foodly.repository.CartItemRepository;
import com.food_delivery.foodly.repository.CartRepository;
import com.food_delivery.foodly.entity.Customer;
import com.food_delivery.foodly.repository.CustomerRepository;
import com.food_delivery.foodly.repository.MenuItemRepository;
import com.food_delivery.foodly.service.CartService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.Instant;
import java.time.LocalDateTime;


import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final MenuItemRepository menuItemRepository;
    private final CartItemServiceImpl cartItemService;
    private final CustomerRepository customerRepository;


    @Override
    @Transactional
    public ModifyCartItemResponse modifyCartItem(Long cartItemId, ModifyCartItemRequest request, Long userId) {
        log.info("User {} modifying cart item {} - new quantity: {}",
                userId, cartItemId, request.getNewQuantity());

        // STEP 1: GET CUSTOMER FROM USER_ID
        Customer customer = customerRepository.findByUserId(userId)
                .orElseThrow(() -> new CustomerNotFoundException(userId));
        log.info("Found customer {} for user {}", customer.getCustomerId(), userId);

        // STEP 2: LOAD CART ITEM WITH ASSOCIATED CART
        CartItem cartItem = cartItemRepository.findByIdWithCart(cartItemId);
        Cart cart = cartItem.getCart();
        log.info("Found cart item {} with cart {}", cartItem.getCartItemId(), cart.getCartId());

        // STEP 3: VERIFY CART OWNERSHIP
        if (!cart.getCustomerId().equals(customer.getCustomerId())) {
            log.warn("User {} (customer {}) attempted to modify cart item {} belonging to customer {}",
                    userId, customer.getCustomerId(), cartItemId, cart.getCustomerId());
            throw new UnauthorizedCartAccessException();
        }

        // STEP 4: VERIFY CART STATUS IS ACTIVE
        if (cart.getStatus() != CartStatus.ACTIVE) {
            log.warn("User {} attempted to modify cart item {} belonging to cart {} with status {}",
                    userId, cartItemId, cart.getCartId(), cart.getStatus());
            throw new InvalidCartStatusException(cart.getStatus());
        }

        // STEP 5: LOAD AND VALIDATE MENU ITEM
        MenuItem menuItem = menuItemRepository.findById(cartItem.getMenuItemId())
                .orElseThrow(() -> new MenuItemNotFoundException(cartItem.getMenuItemId()));
        log.info("Found menu item {} for cart item {}", menuItem.getMenuItemId(), cartItemId);

        // STEP 6: CHECK MENU ITEM IS ACTIVE
        if (!Boolean.TRUE.equals(menuItem.getMenuItemIsActive())) {
            log.warn("User {} attempted to modify cart item {} belonging to menu item {} with status {}",
                    userId, cartItemId, menuItem.getMenuItemId(), menuItem.getMenuItemIsActive());
            throw new MenuItemNotFoundException(menuItem.getMenuItemId());
        }


        // STEP 7: CHECK STOCK AVAILABILITY (IF INCREASING QUANTITY)
        Integer deltaQuantity = request.getNewQuantity() - cartItem.getCartItemQuantity();
        if (deltaQuantity > 0 && menuItem.getMenuItemStockQuantity() != null) {
            if (menuItem.getMenuItemStockQuantity() < deltaQuantity) {
                log.warn("User {} attempted to modify cart item {} belonging to menu item {} with quantity {} which exceeds stock quantity {}",
                        userId, cartItemId, menuItem.getMenuItemId(), request.getNewQuantity(), menuItem.getMenuItemStockQuantity());
                throw new MenuItemNotFoundException(menuItem.getMenuItemId());
            }
        }

        // STEP 8: HANDLE MODIFICATION - REMOVE OR UPDATE
        CartItemDTO cartItemDTO = null;
        if (request.getNewQuantity() == 0) {
            // Remove cart item
            log.info("Removing cart item {} from cart {}", cartItemId, cart.getCartId());
            cartItemRepository.delete(cartItem);
            cart.getItems().remove(cartItem);
        } else {
            // Update item
            log.info("Updating cart item {} quantity to {}", cartItemId, request.getNewQuantity());
            cartItem.setCartItemQuantity(request.getNewQuantity());
            if (cartItem.getCartItemSpecialInstructions() != null) {
                cartItem.setCartItemSpecialInstructions(request.getSpecialInstructions());
            }
            cartItem.calculateTotalPrice();
            cartItem.setUpdatedBy(userId);
            cartItemRepository.save(cartItem);
            cartItemDTO = buildCardItemDTO(cartItem, menuItem);
            log.info("Updated cart item {} with quantity {}", cartItemId, cartItemDTO.getQuantity());
        }
            // Update cart
            cart.setUpdatedBy(userId);
            cartRepository.save(cart);

            CartDTO cartDTO = buildCartDTO(cart);


        String message = request.getNewQuantity() == 0
                ? "Cart item removed successfully"
                : "Cart item updated successfully";

        log.info("ModifyCart operation completed for user {} - cart total: {}",
                userId, cartDTO.getTotalAmount());

        return ModifyCartItemResponse.builder()
                .success(true)
                .message(message)
                .cartItem(cartItemDTO)
                .cart(cartDTO)
                .build();
    }


    @Override
    @Transactional
    public CartDTO deleteCartItem (Long customerId, Long cartItemId)
    {
        CartItem cartItem = cartItemService.getById(cartItemId);

        Cart cart = cartItem.getCart();

        log.info("User {} deleting cart item {} from cart {}",
                customerId, cartItemId, cart.getCartId());

        isCartActive(cart);

        checkOwnership(cart,customerId,cartItemId);

        cart.getItems().removeIf(item -> item.getCartItemId().equals(cartItemId));


        cart.setUpdatedBy(customerId);
        cart.setUpdatedAt(Instant.from(LocalDateTime.now()));

        return buildCartDTO(cartRepository.save(cart));

    }



    @Transactional
    @Override
    public void clearCart(Long cartId) {
        Cart cart = getCart(cartId);
        isCartActive(cart);
        cartItemRepository.deleteAllByCart_CartId(cartId);
    }


    private void checkOwnership(Cart cart, Long customerId, Long cartItemId)
    {
        if (!cart.getCustomerId().equals(customerId)) {
            log.warn("customer {} attempted to modify cart item {}",
                     customerId, cartItemId);
            throw new UnauthorizedCartAccessException();
        }
    }


    private void isCartActive(Cart cart)
    {
        if (cart.getStatus() != CartStatus.ACTIVE)
            throw new InvalidCartStatusException(cart.getStatus());
    }

    private Cart getCart(Long cartId)
    {
        return cartRepository.findByCartId(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    private CartDTO buildCartDTO(Cart cart) {
        return CartDTO.builder()
                .cartId(cart.getCartId())
                .customerId(cart.getCustomerId())
                .restaurantId(cart.getRestaurantId())
                .status(cart.getStatus())
                .items(cart.getItems().stream().map(item->{
                    MenuItem menuItem = menuItemRepository.findById(item.getMenuItemId())
                            .orElse(null);
                    return buildCardItemDTO(item, menuItem);
                }).collect(Collectors.toList()))
                .totalAmount(cart.calculateTotal())
                .totalItems(cart.getItems().size())
                .updatedAt(cart.getUpdatedAt())
                .build();
    }

    private CartItemDTO buildCardItemDTO(CartItem item, MenuItem menuItem) {
        return CartItemDTO.builder()
                .cartItemId(item.getCartItemId())
                .menuItemId(menuItem.getMenuItemId())
                .menuItemName(menuItem != null ? menuItem.getMenuItemName() : "Unknown")
                .specialInstructions(item.getCartItemSpecialInstructions())
                .quantity(item.getCartItemQuantity())
                .unitPrice(item.getCartItemUnitPrice())
                .totalPrice(item.getCartItemTotalPrice())
                .build();
    }

//    private Customer getCustomer(CartItemRequestDTO cartItemRequest){
//        Customer customer = CustomerRepository.findById(cartItemRequest.getCustomerId()).orElseThrow(() -> {
//                    throw new EntityNotFoundException("Customer with ID " + cartItemRequest.getCustomerId() + " not found");
//                });
//        return customer;
//    }

    @Transactional
    public CartItemDTO addCartItem(CartItemRequestDTO cartItemRequest) {

//        Customer customer = getCustomer(cartItemRequest);

        // STEP 1: VALIDATE QUANTITY
//        if (cartItemRequest.getQuantity() <= 0) {
//            throw new InvalidQuantityException("Quantity must be greater than 0 " + cartItemRequest.getQuantity());
//        }
//
//        // STEP 2: GET CUSTOMER
//        Customer customer = customerRepository.findByUserId(userId)
//                .orElseThrow(() -> new CustomerNotFoundException(userId));

        // STEP 3: GET ACTIVE CART
//        Cart cart = cartRepository.findByCustomerIdAndStatus(customer.getCustomerId(), CartStatus.ACTIVE)
//                .orElseThrow(() -> new InvalidCartStatusException(CartStatus.ACTIVE));

        // STEP 4: VALIDATE MENU ITEM
        MenuItem menuItem = menuItemRepository.findById(cartItemRequest.getMenuItemId())
                .orElseThrow(() -> new MenuItemNotFoundException(cartItemRequest.getMenuItemId()));

        if (!Boolean.TRUE.equals(menuItem.getMenuItemIsActive())) {
            throw new MenuItemNotFoundException(cartItemRequest.getMenuItemId());
        }

        // STEP 5: CHECK STOCK AVAILABILITY
        if (menuItem.getMenuItemStockQuantity() != null &&
                menuItem.getMenuItemStockQuantity() < cartItemRequest.getQuantity()) {
            throw new MenuItemNotFoundException("Insufficient stock for menu item");
        }

//         STEP 6: CREATE AND ADD CART ITEM
//        CartItem cartItem = CartItem.builder()
//                .cartItemId(cart)
//                .menuItemId(menuItem.getMenuItemId())
//                .cartItemQuantity(cartItemRequest.getQuantity())
//                .cartItemUnitPrice(menuItem.getMenuItemPrice())
////                .cartItemSpecialInstructions(cartItemRequest.getSpecialInstructions())
//                .createdBy(userId)
//                .build();
//        cartItem.calculateTotalPrice();
//
//        CartItem savedCartItem = cartItemRepository.save(cartItem);
//        cart.getItems().add(savedCartItem);
//        cartRepository.save(cart);
//
//        log.info("Cart item added successfully for user {}", userId);
//        return buildCardItemDTO(savedCartItem, menuItem);
        return null;
    }

}



