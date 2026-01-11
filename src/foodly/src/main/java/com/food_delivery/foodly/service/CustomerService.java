package com.food_delivery.foodly.service;

import com.food_delivery.foodly.entity.Customer;
import java.util.List;

public interface CustomerService {

    Customer getCustomerById(Long customerId);

    List<?> getOrderHistory(Long customerId);

    Object getOrderStatus(Long orderId);

    List<?> getAddresses(Long customerId);

    Object addAddress(Long customerId, Object address);

    void deleteAddress(Long addressId);

    Object getPaymentSettings(Long customerId);

    Object updatePaymentSettings(Long customerId, Object setting);

    Object submitInquiry(Long customerId, Object inquiry);

    List<?> getRecommendations(Long customerId);

    void deactivateAccount(Long customerId);
}
