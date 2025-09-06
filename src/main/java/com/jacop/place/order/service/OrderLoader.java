package com.jacop.place.order.service;

import aj.org.objectweb.asm.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jacop.place.order.entity.OrderEntity;
import com.jacop.place.order.entity.OrderItemEntity;
import com.jacop.place.order.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Component
@Slf4j
@RequiredArgsConstructor
public class OrderLoader implements CommandLineRunner {

    private final OrderRepository orderRepository;
    private final ObjectMapper objectMapper;



    @Override
    @Transactional(isolation = Isolation.DEFAULT)
    public void run(String... args) {
        if (orderRepository.count() == 0) {
            String jsonPath = "/data/order.json";
            log.info("Loading db from json:{}", jsonPath);
            try (InputStream inputStream = TypeReference.class.getResourceAsStream(jsonPath)) {
                if (inputStream == null) {
                    throw new IllegalStateException("Json file not found! path:" + jsonPath);
                }
                JsonNode root = objectMapper.readTree(inputStream);
                JsonNode ordersNode = root.get("orders");
                List<OrderEntity> orderList = new ArrayList<>();

                for (JsonNode orderNode : ordersNode) {
                    long id = orderNode.get("id").asLong();

                    Optional<OrderEntity> byId = orderRepository.findById((int) id);
                    if (byId.isPresent()) continue;

                    int userId = orderNode.get("userId").asInt();
                    LocalDateTime orderDate = LocalDateTime.parse(
                            orderNode.get("date").asText().replaceAll("Z$", "+00:00"),
                            DateTimeFormatter.ISO_DATE_TIME);

                    int version = orderNode.get("version").asInt();
                    OrderEntity order = new OrderEntity();
                    order.setId(id);
                    order.setUserId(userId);
                    order.setVersion(version);
                    order.setOrderDate(orderDate);
                    order.setCreatedAt(orderDate);
                    order.setUpdatedAt(orderDate);

                    // Products -> OrderItems
                    List<OrderItemEntity> items = new ArrayList<>();
                    JsonNode productsNode = orderNode.get("products");
                    for (JsonNode productNode : productsNode) {
                        int productId = productNode.get("productId").asInt();
                        int quantity = productNode.get("quantity").asInt();

                        OrderItemEntity item = new OrderItemEntity();
                        item.setOrder(order);
                        item.setProductId(productId);
                        item.setQuantity(quantity);
                        items.add(item);
                    }
                    order.setOrderItems(new HashSet<>(items));

                    orderList.add(order);

                }
                orderRepository.saveAll(orderList);
            } catch (Exception e) {
                log.error("Error during save all orders", e);
                throw new RuntimeException("Failed to read Json data");
            }
        }
    }

}
