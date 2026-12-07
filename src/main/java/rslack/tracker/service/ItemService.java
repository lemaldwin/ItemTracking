package rslack.tracker.service;

import rslack.tracker.dto.ItemDTO;
import rslack.tracker.dto.request.AddItemRequest;
import rslack.tracker.dto.request.GetAllItemRequest;
import rslack.tracker.exception.GenericException;
import rslack.tracker.exception.ItemNotFoundException;

import java.util.List;
import java.util.UUID;

public interface ItemService {
    ItemDTO addItem (AddItemRequest request) throws GenericException;
    ItemDTO getItem(UUID id) throws ItemNotFoundException, GenericException;
    List<ItemDTO> getAllItem(GetAllItemRequest request) throws GenericException;
}
