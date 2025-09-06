package com.jacop.place.order.controler;

import com.google.gson.Gson;
import com.jacop.place.order.entity.OrderEntity;
import com.jacop.place.order.entity.OrderItemEntity;
import com.jacop.place.order.service.OrderService;
import com.jacop.place.order.util.GsonUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    MockMvc mockMvc;

    Gson gson;

    @MockitoBean
    private OrderService orderService;

    private OrderEntity order;
    private OrderItemEntity orderItem;

    @BeforeEach
    void setUp() {
        gson = GsonUtils.withAdapters();
        orderItem = new OrderItemEntity(10L, order, 1, 10);
        order = new OrderEntity(10L, 1, LocalDateTime.now(), Set.of(orderItem));
    }

    @Test
    void getAllOrder_shouldFindAllOrders() throws Exception {

        //given
        List<OrderEntity> orderEntityList = Arrays.asList(
                new OrderEntity(1L, 1, LocalDateTime.now(), null),
                new OrderEntity(2L, 1, LocalDateTime.now(), null),
                new OrderEntity(3L, 1, LocalDateTime.now(), null)
        );

        when(orderService.findAll()).thenReturn(orderEntityList);

        // when & then
        mockMvc.perform(get("/api/order"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(3));

        // optional: verify service call

        verify(orderService, times(1)).findAll();

    }

    // place order
    @Test
    void placeOrder_shouldDecreaseStock_andCreateOrder_andEmitEvents() {
        // given
        //when(orderService.saveOrdUpdate(any(OrderEntity.class))).thenReturn(Optional.of(order));

        //when
        //OrderEntity

        // then


    }


}