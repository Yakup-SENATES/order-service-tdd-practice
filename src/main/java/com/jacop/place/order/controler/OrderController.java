package com.jacop.place.order.controler;

import com.jacop.place.order.entity.OrderEntity;
import com.jacop.place.order.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "api/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    @GetMapping
    public List<OrderEntity> getAllOrders() {
        return orderService.findAll();
    }




}
