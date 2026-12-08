package rslack.tracker.service.impl;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;
import rslack.tracker.dao.ItemDAO;
import rslack.tracker.dto.ItemDTO;
import rslack.tracker.dto.request.AddItemRequest;
import rslack.tracker.entity.ItemEntity;
import rslack.tracker.exception.GenericException;
import rslack.tracker.exception.ItemNotFoundException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static rslack.tracker.helper.MockRequests.*;

@ExtendWith(MockitoExtension.class)
class ItemServiceImplTest {

    @Mock
    private ItemDAO itemDAO;

    @InjectMocks
    private ItemServiceImpl itemService;

    @Test
    @DisplayName("IT-0100 - Add item successfully")
    void givenAddItemRequest_whenAddItem_thenSuccess() throws GenericException {
        //Arrange
        String name = "Sample";
        String type = "TYPE";
        BigDecimal price = BigDecimal.valueOf(1.00);
        AddItemRequest request = mockAddItemRequest(name, type, price);
        ItemEntity itemEntity = mockItemEntity(name, type, price);
        ItemDTO expectedItemDTO = mockItemDTO(name, type, price);

        when(itemDAO.save(any())).thenReturn(itemEntity);

        //Act
        ItemDTO actualItemDTO = itemService.addItem(request);

        //Assert
        assertEquals(expectedItemDTO.getName(), actualItemDTO.getName());
        assertEquals(expectedItemDTO.getType(), actualItemDTO.getType());
        assertEquals(expectedItemDTO.getPrice(), actualItemDTO.getPrice());
    }

    @Test
    @DisplayName("IT-0200 - Get item successfully")
    void givenId_whenGetItem_thenSuccess() throws GenericException {
        //Arrange
        UUID id = UUID.randomUUID();
        String name = "Sample";
        String type = "TYPE";
        BigDecimal price = BigDecimal.valueOf(1.00);
        ItemEntity itemEntity = mockItemEntity(name, type, price);
        ItemDTO expectedItemDTO = mockItemDTO(name, type, price);

        when(itemDAO.findById(id)).thenReturn(itemEntity);

        //Act
        ItemDTO actualItemDTO = itemService.getItem(id);

        //Assert
        assertEquals(expectedItemDTO.getName(), actualItemDTO.getName());
        assertEquals(expectedItemDTO.getType(), actualItemDTO.getType());
        assertEquals(expectedItemDTO.getPrice(), actualItemDTO.getPrice());
    }

    @Test
    @DisplayName("IT-0202 - Item not found")
    void givenUnknownId_whenGetItem_thenThrowItemNotFoundException() throws GenericException {
        //Arrange
        UUID id = UUID.randomUUID();
        when(itemDAO.findById(id)).thenReturn(null);

        //Act & Assert
        assertThrows(ItemNotFoundException.class, () -> itemService.getItem(id));
    }



    @Test
    @DisplayName("IT-0300 - Successfully get all items")
    void getAllItem() throws GenericException {
        //Arrange
        UUID id = UUID.randomUUID();
        String name = "Cola";
        String type = "DRINK";
        BigDecimal price = BigDecimal.valueOf(12.00);

        String name2 = "Fries";
        String type2 = "FOOD";
        BigDecimal price2 = BigDecimal.valueOf(35.00);

        ItemEntity itemEntity1 = mockItemEntity(name, type, price);
        ItemEntity itemEntity2 = mockItemEntity(name2, type2, price2);
        List<ItemEntity> itemEntityList = new ArrayList<>();
        itemEntityList.add(itemEntity1);
        itemEntityList.add(itemEntity2);


        ItemDTO item1 = mockItemDTO(name, type, price);
        ItemDTO item2 = mockItemDTO(name2, type2, price2);
        List<ItemDTO> expectedItemDTOList = new ArrayList<>();
        expectedItemDTOList.add(item1);
        expectedItemDTOList.add(item2);

        when(itemDAO.findAll()).thenReturn(itemEntityList);

        //Act
        List<ItemDTO> actualItemDTOList = itemService.getAllItem(null);

        //Assert
        assertEquals(expectedItemDTOList.size(), actualItemDTOList.size());
        assertEquals(expectedItemDTOList.getFirst().getName(), actualItemDTOList.getFirst().getName());
        assertEquals(expectedItemDTOList.getFirst().getType(), actualItemDTOList.getFirst().getType());
        assertEquals(expectedItemDTOList.getFirst().getPrice(), actualItemDTOList.getFirst().getPrice());
        assertEquals(expectedItemDTOList.getLast().getName(), actualItemDTOList.getLast().getName());
        assertEquals(expectedItemDTOList.getLast().getType(), actualItemDTOList.getLast().getType());
        assertEquals(expectedItemDTOList.getLast().getPrice(), actualItemDTOList.getLast().getPrice());
    }
}