package rslack.tracker.service;

import rslack.tracker.dto.request.AddItemRequest;
import rslack.tracker.dto.response.AddItemResponse;
import rslack.tracker.dto.response.GetItemResponse;

import java.util.UUID;

public interface ItemService {
    AddItemResponse addItem (AddItemRequest request);
    GetItemResponse getItem(UUID id);
}
