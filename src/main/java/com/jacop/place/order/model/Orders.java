package com.jacop.place.order.model;

import com.jacop.place.order.entity.OrderEntity;

import java.util.List;

public record Orders(
        List<OrderEntity> orders
) {
}
