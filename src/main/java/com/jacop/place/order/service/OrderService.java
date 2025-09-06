package com.jacop.place.order.service;

import com.jacop.place.order.entity.OrderEntity;
import com.jacop.place.order.model.ProductNotFoundException;
import com.jacop.place.order.repo.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderEntity> findAll() {
        return orderRepository.findAll();
    }

    public Optional<OrderEntity> findById(Long id) {
        Optional<OrderEntity> byId = orderRepository.findById(id.intValue());
        if (byId.isEmpty()) throw new ProductNotFoundException();
        return byId;
    }

    public Optional<OrderEntity> save(OrderEntity order) {
        if (order == null ) throw new ProductNotFoundException();
        Optional<OrderEntity> existEntity = findById(order.getId());
        //update
        if (existEntity.isPresent()) {
            OrderEntity existOrder = existEntity.get();
            convertEntity(existOrder, order);
            return Optional.ofNullable(orderRepository.save(existOrder));
        } // save
        return Optional.empty();
    }

    public Optional<OrderEntity> updateOrder(OrderEntity order) {
        if (order == null) throw new ProductNotFoundException();

        OrderEntity createOrder = new OrderEntity();
        convertEntity(createOrder, order);
        return Optional.ofNullable(orderRepository.save(createOrder));
    }

    private void convertEntity(OrderEntity existOrder, OrderEntity givenEntity ) {
        existOrder.setOrderItems(givenEntity.getOrderItems());
        existOrder.setUpdatedAt(givenEntity.getUpdatedAt());
        existOrder.setUserId(givenEntity.getUserId());
        existOrder.setVersion(givenEntity.getVersion());
        existOrder.setId(givenEntity.getId());
    }

}
