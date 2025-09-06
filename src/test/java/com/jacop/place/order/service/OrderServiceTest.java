package com.jacop.place.order.service;

import com.google.gson.Gson;
import com.jacop.place.order.entity.OrderEntity;
import com.jacop.place.order.entity.OrderItemEntity;
import com.jacop.place.order.model.ProductNotFoundException;
import com.jacop.place.order.repo.OrderRepository;
import com.jacop.place.order.util.GsonUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    Gson gson;
    OrderEntity order;
    OrderItemEntity orderItem;

    public OrderServiceTest() {
    }

    @BeforeEach
    void setUp() {
        gson = GsonUtils.withAdapters();
        order = new OrderEntity(10L, 1, LocalDateTime.now(), null);
        orderItem = new OrderItemEntity(10L, order, 1, 10);
        order.setOrderItems(Set.of(orderItem));
    }

    @Test
    @DisplayName("findAl should find and return all orders")
    void findAll_shouldReturnAllOrders() {

        //given
        List<OrderEntity> orders = List.of(order);
        when(orderRepository.findAll()).thenReturn(orders);

        //when
        List<OrderEntity> result = orderService.findAll();

        //then
        assertEquals(orders, result);
        verify(orderRepository).findAll();

    }


    @Test
    @DisplayName("should give an entity for given id")
    void findById_shouldGetExistingEntity_byGivenId() {
        // given
        when(orderRepository.findById(10)).thenReturn(Optional.of(order));

        // when
        Optional<OrderEntity> result = orderService.findById(10L);

        // then
        assertThat(result).isPresent();
        assertEquals(order, result.get());
        assertThat(result.get().getOrderItems()).size().isEqualTo(1);
        verify(orderRepository, times(1)).findById(10);

    }

    @Test
    @DisplayName("should not give an entity for given id is not present")
    void findById_shouldNotGetExistingEntity_byGivenId() {
        // given
        int id = 1;
        when(orderRepository.findById(id)).thenReturn(Optional.empty());

        // when & then
        assertThrows(ProductNotFoundException.class, () -> {
            orderService.findById(1L);
        });

    }


    @Test
    @DisplayName("save should save an order")
    void save_whenOrderExists_shouldUpdateAndReturnOrder() {
        // given
        when(orderRepository.findById(10)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(OrderEntity.class))).thenAnswer(i -> i.getArgument(0));

        // when
        Optional<OrderEntity> result = orderService.save(order);

        // then verify size, id , times

        assertThat(result).isPresent();
        assertThat(result.get().getUserId()).isEqualTo(1);
        assertThat(result.get().getId()).isEqualTo(10);
        verify(orderRepository, times(1)).save(any(OrderEntity.class));
        verify(orderRepository, times(1)).findById(orderItem.getId().intValue());

    }

    @Test
    @DisplayName("save should throw an exception when given order not found")
    void save_whenOrderIsNull_shouldThrowProductNotFoundException() {
        assertThrows(ProductNotFoundException.class, () -> orderService.save(null));
    }

    @Test
    @DisplayName("update order should throw ProductNotFoundException when given order is not valid")
    void updateOrder_whenGivenOrderIsNull_thanThrowProductNotFoundException() {
        assertThrows(ProductNotFoundException.class, () -> orderService.updateOrder(null));
    }

    @Test
    void updateOrder_whenOrderIsValid_updateOrder(){

        // given
        when(orderRepository.save(any(OrderEntity.class))).thenReturn(order);

        // when
        Optional<OrderEntity> result = orderService.updateOrder(order);

        //than
        assertTrue(result.isPresent());
        assertEquals(order, result.get());
        assertEquals(10L, result.get().getId());

    }


    @Test
    @DisplayName("delete should delete an existing order")
    void deleteOrder_shouldDeleteExistingOrder() {


    }


}
