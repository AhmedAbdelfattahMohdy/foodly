package com.food_delivery.foodly.config;
import com.food_delivery.foodly.entity.Cart;
import com.food_delivery.foodly.entity.CartItem;
import com.food_delivery.foodly.entity.Customer;
import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderStatus;
import com.food_delivery.foodly.entity.User;
import com.food_delivery.foodly.enums.CartStatus;
import com.food_delivery.foodly.enums.Role;
import java.math.BigDecimal;
import com.food_delivery.foodly.repository.CartRepository;
import com.food_delivery.foodly.repository.CustomerRepository;
import com.food_delivery.foodly.repository.OrderRepository;
import com.food_delivery.foodly.repository.OrderStatusRepository;
import com.food_delivery.foodly.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final OrderStatusRepository orderStatusRepository;
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    @Bean
    public CommandLineRunner loadSampleData() {
        return args -> {
            if (orderStatusRepository.count() == 0) {
                OrderStatus pending = OrderStatus.builder().name("PENDING").description("Order is pending confirmation.").build();
                OrderStatus confirmed = OrderStatus.builder().name("CONFIRMED").description("Order is confirmed.").build();
                OrderStatus preparing = OrderStatus.builder().name("PREPARING").description("Order is being prepared.").build();
                OrderStatus readyForPickup = OrderStatus.builder().name("READY_FOR_PICKUP").description("Order is ready for pickup.").build();
                OrderStatus pickedUp = OrderStatus.builder().name("PICKED_UP").description("Order has been picked up.").build();
                OrderStatus delivered = OrderStatus.builder().name("DELIVERED").description("Order has been delivered.").build();
                OrderStatus canceled = OrderStatus.builder().name("CANCELED").description("Order has been canceled.").build();
                orderStatusRepository.saveAll(List.of(pending, confirmed, preparing, readyForPickup, pickedUp, delivered, canceled));
                System.out.println("✅ Sample order statuses inserted successfully!");
            }

            if (userRepository.count() == 0) {
                User customerUser = User.builder().username("customer").password("password").email("customer@example.com").role(com.food_delivery.foodly.enums.Role.CUSTOMER).build();
                User restaurantAdminUser = User.builder().username("admin").password("password").email("admin@example.com").role(com.food_delivery.foodly.enums.Role.RESTAURANT_ADMIN).build();
                User deliveryDriverUser = User.builder().username("driver").password("password").email("driver@example.com").role(com.food_delivery.foodly.enums.Role.DELIVERY_DRIVER).build();
                userRepository.saveAll(List.of(customerUser, restaurantAdminUser, deliveryDriverUser));

                Customer customer = new Customer();
                customer.setUser(customerUser);
                customer.setFirstName("Test");
                customer.setLastName("Customer");
                customer.setCustomerPhone("1234567890");
                customerRepository.save(customer);

                System.out.println("✅ Sample users and customer inserted successfully!");
            }

            if (orderRepository.count() == 0) {
                User customerUser = userRepository.findByUsername("customer").orElseThrow();
                User restaurantAdminUser = userRepository.findByUsername("admin").orElseThrow();
                User deliveryDriverUser = userRepository.findByUsername("driver").orElseThrow();
                Customer customer = customerRepository.findByUserId(customerUser.getId()).orElseThrow();

                OrderStatus pending = orderStatusRepository.findByName("PENDING").orElseThrow();
                OrderStatus confirmed = orderStatusRepository.findByName("CONFIRMED").orElseThrow();
                OrderStatus preparing = orderStatusRepository.findByName("PREPARING").orElseThrow();
                OrderStatus readyForPickup = orderStatusRepository.findByName("READY_FOR_PICKUP").orElseThrow();
                OrderStatus pickedUp = orderStatusRepository.findByName("PICKED_UP").orElseThrow();

                Order order1 = Order.builder().customer(customer).restaurantAdmin(restaurantAdminUser).deliveryDriver(deliveryDriverUser).orderStatus(pending).deliveryAddress("123 Main St").orderTotalAmount(BigDecimal.valueOf(100.0)).build();
                Order order2 = Order.builder().customer(customer).restaurantAdmin(restaurantAdminUser).deliveryDriver(deliveryDriverUser).orderStatus(confirmed).deliveryAddress("123 Main St").orderTotalAmount(BigDecimal.valueOf(100.0)).build();
                Order order3 = Order.builder().customer(customer).restaurantAdmin(restaurantAdminUser).deliveryDriver(deliveryDriverUser).orderStatus(preparing).deliveryAddress("123 Main St").orderTotalAmount(BigDecimal.valueOf(100.0)).build();
                Order order4 = Order.builder().customer(customer).restaurantAdmin(restaurantAdminUser).deliveryDriver(deliveryDriverUser).orderStatus(readyForPickup).deliveryAddress("123 Main St").orderTotalAmount(BigDecimal.valueOf(100.0)).build();
                Order order5 = Order.builder().customer(customer).restaurantAdmin(restaurantAdminUser).deliveryDriver(deliveryDriverUser).orderStatus(pickedUp).deliveryAddress("123 Main St").orderTotalAmount(BigDecimal.valueOf(100.0)).build();

                orderRepository.saveAll(List.of(order1, order2, order3, order4, order5));
                System.out.println("✅ Sample orders inserted successfully!");
            }

            if (cartRepository.count() == 0) {

                Cart cart1 = Cart.builder()
                        .customerId(1L)
                        .restaurantId(101L)
                        .status(CartStatus.ACTIVE)
                        .build();

                CartItem item1 = CartItem.builder()
                        .cart(cart1)
                        .menuItemId(1001L)
                        .cartItemQuantity(2)
                        .cartItemUnitPrice(BigDecimal.valueOf(50.0))
                        .cartItemSpecialInstructions("Extra spicy")
                        .build();

                CartItem item2 = CartItem.builder()
                        .cart(cart1)
                        .menuItemId(1002L)
                        .cartItemQuantity(1)
                        .cartItemUnitPrice(BigDecimal.valueOf(80.0))
                        .build();

                cart1.setItems(List.of(item1, item2));

                // --- Second Cart ---
                Cart cart2 = Cart.builder()
                        .customerId(2L)
                        .restaurantId(102L)
                        .status(CartStatus.ACTIVE)
                        .build();

                CartItem item3 = CartItem.builder()
                        .cart(cart2)
                        .menuItemId(2001L)
                        .cartItemQuantity(3)
                        .cartItemUnitPrice(BigDecimal.valueOf(30.0))
                        .build();

                cart2.setItems(List.of(item3));


                cartRepository.saveAll(List.of(cart1, cart2));

                System.out.println("✅ Sample carts and items inserted successfully!");
            } else {
                System.out.println("ℹ️ Database already initialized, skipping sample data.");
            }
        };
    }
}