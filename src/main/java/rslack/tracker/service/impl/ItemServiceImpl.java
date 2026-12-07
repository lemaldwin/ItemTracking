package rslack.tracker.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import rslack.tracker.dao.ItemDAO;
import rslack.tracker.dto.ItemDTO;
import rslack.tracker.dto.request.AddItemRequest;
import rslack.tracker.entity.ItemEntity;
import rslack.tracker.service.ItemService;

import java.util.UUID;

@Service
@Slf4j
public class ItemServiceImpl implements ItemService {

    ItemDAO itemDAO;

    ItemServiceImpl(ItemDAO itemDAO) {
        this.itemDAO = itemDAO;
    }

    @Override
    public ItemDTO addItem(AddItemRequest request) {
        log.info("add new item");

        // save the item to db
        ItemEntity newEntity = convertAddItemRequestToItemEntity(request);
        ItemEntity savedEntity = itemDAO.save(newEntity);

        return convertItemEntityToItemDTO(savedEntity);
    }

    @Override
    public ItemDTO getItem(UUID id) {
        log.info("Look for item with id: {}", id);
        ItemEntity itemEntity = itemDAO.findById(id);

        return convertItemEntityToItemDTO(itemEntity);
    }

    private ItemDTO convertItemEntityToItemDTO(ItemEntity savedEntity) {
        if (ObjectUtils.isEmpty(savedEntity)) {
            log.warn("Item not available");
            return null;
        }

        return ItemDTO.builder()
                .id(savedEntity.getId())
                .name(savedEntity.getName())
                .type(savedEntity.getType())
                .price(savedEntity.getPrice())
                .build();
    }

    private ItemEntity convertAddItemRequestToItemEntity(AddItemRequest request) {
        return ItemEntity.builder()
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .build();
    }
}
