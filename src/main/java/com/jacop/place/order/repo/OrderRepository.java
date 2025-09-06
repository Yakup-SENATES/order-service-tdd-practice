package com.jacop.place.order.repo;

import com.jacop.place.order.entity.OrderEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Set;

public interface OrderRepository extends ListCrudRepository<OrderEntity, Integer> {

    @Query("SELECT o.id FROM OrderEntity o")
    Set<Long> findAllIds();
}
