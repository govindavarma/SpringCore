package com.main;

import com.config.AppConfig;
import com.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EcommerceMain {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService orderService = context.getBean(OrderService.class);

        System.out.println(orderService.checkout("CART001"));       // Item out of stock
        System.out.println(orderService.checkout("CART_INVALID"));  // Cart is invalid
    }
}
