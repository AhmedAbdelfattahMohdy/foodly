package com.food_delivery.foodly.service.impl;

import com.food_delivery.foodly.dto.reponse.OrderDTO;
import com.food_delivery.foodly.dto.request.OrderRequest;
import com.food_delivery.foodly.entity.MenuItem;
import com.food_delivery.foodly.repository.MenuItemRepository;
import com.food_delivery.foodly.service.MenuService;
import com.food_delivery.foodly.service.OrderHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class MenuserviceImpl extends OrderHandler implements MenuService {


    private final MenuItemRepository menuItemRepository;
    @Override
    public OrderDTO handleOrder(OrderRequest request, OrderDTO response)
    {
        double totalPrice = response.getItems().stream()
                .mapToDouble(cartItem ->
                {
                    MenuItem menuItem = menuItemRepository.findByMenuItemId(cartItem.getMenuItemId()).get();


                    if (menuItem.getMenuItemStockQuantity() < cartItem.getCartItemQuantity())
                    {
                        throw new IllegalArgumentException("Insufficient stock for item: " + menuItem.getMenuItemName());
                    }


                    menuItem.setMenuItemStockQuantity(menuItem.getMenuItemStockQuantity() - cartItem.getCartItemQuantity());


                    return menuItem.getMenuItemPrice()
                            .multiply(BigDecimal.valueOf(cartItem.getCartItemQuantity()))
                            .doubleValue();

                })
                .sum();

        response.setTotalPrice(totalPrice);

        return handleNext(request,response);
    }
}
