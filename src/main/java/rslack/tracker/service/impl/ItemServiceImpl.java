package rslack.tracker.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;
import rslack.tracker.dao.ItemDAO;
import rslack.tracker.dto.request.AddItemRequest;
import rslack.tracker.dto.response.AddItemResponse;
import rslack.tracker.dto.ItemDTO;
import rslack.tracker.dto.response.GetItemResponse;
import rslack.tracker.entity.ItemEntity;
import rslack.tracker.enums.ErrorCodes;
import rslack.tracker.enums.ProcessCodes;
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
    public AddItemResponse addItem(AddItemRequest request) {
        log.info("add new item");

        // save the item to db
        ItemEntity newEntity = convertRequestToItemEntity(request);
        ItemEntity savedEntity = itemDAO.save(newEntity);

        ItemDTO itemDTO = convertItemEntityToItemDTO(savedEntity);
        return convertToAddItemResponse(itemDTO, ErrorCodes.SUCCESS, ProcessCodes.ADD_ITEM);
    }

    @Override
    public GetItemResponse getItem(UUID id) {
        log.info("Look for item with id: {}", id);
        ItemEntity itemEntity = itemDAO.findById(id);
        ItemDTO itemDTO = convertItemEntityToItemDTO(itemEntity);
        return buildResponse(itemDTO, ErrorCodes.SUCCESS, ProcessCodes.GET_ITEM);
    }

    private ItemDTO convertItemEntityToItemDTO(ItemEntity savedEntity) {
        return ItemDTO.builder()
                .id(savedEntity.getId())
                .name(savedEntity.getName())
                .type(savedEntity.getType())
                .price(savedEntity.getPrice())
                .build();
    }

    private ItemEntity convertRequestToItemEntity(AddItemRequest request) {
        return ItemEntity.builder()
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .build();
    }

    private AddItemResponse convertToAddItemResponse(ItemDTO itemDTO, ErrorCodes errorCode, ProcessCodes process) {
        return AddItemResponse.builder()
                .message(errorCode.getMessage())
                .code("IT-"+process.getCode()+errorCode.getCode())
                .traceId(MDC.get("traceId"))
                .status(errorCode.toString())
                .item(itemDTO)
                .build();
    }

    private GetItemResponse buildResponse(ItemDTO itemDTO, ErrorCodes errorCode, ProcessCodes process) {
        return GetItemResponse.builder()
                .message(errorCode.getMessage())
                .code("IT-"+process.getCode()+errorCode.getCode())
                .traceId(MDC.get("traceId"))
                .status(errorCode.getStatus())
                .item(itemDTO)
                .build();
    }
}
