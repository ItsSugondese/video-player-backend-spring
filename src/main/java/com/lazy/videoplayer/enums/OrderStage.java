package com.lazy.videoplayer.enums;

import lombok.Getter;

@Getter
public enum OrderStage {
    PENDING("order.pending"),
    PACKAGING("order.packaging"),
    SENT("order.sent"),
    DELIVERED("order.delivered"),
    CANCELLED("order.cancelled"),
    REFUNDED("order.refunded");

    private final String messageSourceName;

    OrderStage(String messageSourceName) {
        this.messageSourceName = messageSourceName;
    }
}
