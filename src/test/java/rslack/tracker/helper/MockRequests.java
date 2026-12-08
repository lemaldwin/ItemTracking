package rslack.tracker.helper;


import rslack.tracker.dto.ItemDTO;
import rslack.tracker.dto.request.AddItemRequest;
import rslack.tracker.entity.ItemEntity;

import java.math.BigDecimal;
import java.util.UUID;

public class MockRequests {
    public static AddItemRequest mockAddItemRequest(String name, String type, BigDecimal price) {
        return new AddItemRequest(name, type, price);
    }

    public static ItemDTO mockItemDTO(String name, String type, BigDecimal price) {
        return ItemDTO.builder()
                .id(UUID.randomUUID())
                .name(name)
                .type(type)
                .price(price)
                .build();
    }

    public static ItemEntity mockItemEntity(String name, String type, BigDecimal price) {
        return ItemEntity.builder()
                .name(name)
                .type(type)
                .price(price)
                .build();
    }
}
