package rslack.tracker.service;

import rslack.tracker.dto.ItemDTO;
import rslack.tracker.dto.request.AddItemRequest;

import java.util.UUID;

public interface ItemService {
    ItemDTO addItem (AddItemRequest request);
    ItemDTO getItem(UUID id);
}
