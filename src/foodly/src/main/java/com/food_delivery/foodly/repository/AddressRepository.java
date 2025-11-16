package com.food_delivery.foodly.repository;

import com.food_delivery.foodly.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findByCustomerId(Long customerId);

    List<Address> findByCustomerIdAndIsDefault(Long customerId, Boolean isDefault);
}