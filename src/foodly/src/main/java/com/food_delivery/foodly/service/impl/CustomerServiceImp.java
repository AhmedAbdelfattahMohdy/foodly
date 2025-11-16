package com.food_delivery.foodly.service.impl;

import com.food_delivery.foodly.entity.Customer;
import com.food_delivery.foodly.repository.AddressRepository;
import com.food_delivery.foodly.repository.CustomerRepository;
import com.food_delivery.foodly.repository.OrderRepository;
import com.food_delivery.foodly.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;


@Service
@AllArgsConstructor
public class CustomerServiceImp implements CustomerService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final AddressRepository addressRepository;

    @Override
    public Customer getCustomerById(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public List<?> getOrderHistory(Long customerId) {
        Customer customer = getCustomerById(customerId);
        return orderRepository.findByCustomerId(customerId);
    }

    @Override
    public Object getOrderStatus(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public List<?> getAddresses(Long customerId) {
        Customer customer = getCustomerById(customerId);
        return addressRepository.findByCustomerId(customerId);
    }

    @Override
    public Object addAddress(Long customerId, Object address) {
        Customer customer = getCustomerById(customerId);
        // TODO: Map address object to Address entity and save
        return null;
    }

    @Override
    public void deleteAddress(Long addressId) {
        addressRepository.deleteById(addressId);
    }

    @Override
    public Object getPaymentSettings(Long customerId) {
        Customer customer = getCustomerById(customerId);
        // TODO: Retrieve preferred payment settings
        return null;
    }

    @Override
    public Object updatePaymentSettings(Long customerId, Object setting) {
        Customer customer = getCustomerById(customerId);
        // TODO: Update payment settings
        return null;
    }

    @Override
    public Object submitInquiry(Long customerId, Object inquiry) {
        Customer customer = getCustomerById(customerId);
        // TODO: Save customer inquiry
        return null;
    }

    @Override
    public List<?> getRecommendations(Long customerId) {
        // TODO: Generate recommendations based on order history
        return null;
    }

    @Override
    public void deactivateAccount(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // already deactivated
        if (!customer.getActive()) {
            return; // do nothing
        }

        customer.setActive(false);
        customer.setDeactivatedAt(Instant.now());
        customerRepository.save(customer);
    }

}
