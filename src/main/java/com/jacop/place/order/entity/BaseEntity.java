package com.jacop.place.order.entity;

import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BaseEntity {
    @Version
    private int version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
