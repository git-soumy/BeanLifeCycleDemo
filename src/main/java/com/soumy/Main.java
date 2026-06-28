package com.soumy;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        OrderService orderService = (OrderService) context.getBean("orderService");
//        orderService.placeOrder();

//        CartService cart = context.getBean(CartService.class);
//        System.out.println(cart.getValue(1));
//
//        context.close();
    }
}