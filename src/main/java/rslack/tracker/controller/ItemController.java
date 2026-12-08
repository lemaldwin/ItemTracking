package rslack.tracker.controller;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rslack.tracker.annotation.ProcessCode;
import rslack.tracker.dto.ItemDTO;
import rslack.tracker.dto.request.AddItemRequest;
import rslack.tracker.dto.request.GetAllItemRequest;
import rslack.tracker.dto.response.ApiResponse;
import rslack.tracker.enums.ProcessCodes;
import rslack.tracker.enums.ResultCodes;
import rslack.tracker.exception.GenericException;
import rslack.tracker.service.ItemService;

import java.util.List;
import java.util.UUID;

import static rslack.tracker.util.ResponseBuilder.buildResponse;

@RestController
@RequestMapping("api/v1/item")
public class ItemController {

    private final ItemService itemService;

    ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @ProcessCode(ProcessCodes.ADD_ITEM)
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<?>> addItem(@Valid @RequestBody AddItemRequest request) throws Exception {
        ItemDTO addedItem = itemService.addItem(request);
        ApiResponse<ItemDTO> response = buildResponse(addedItem, ResultCodes.SUCCESS, ProcessCodes.ADD_ITEM);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    @ProcessCode(ProcessCodes.GET_ITEM)
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getItem(@PathVariable UUID id) throws GenericException {
        ItemDTO item = itemService.getItem(id);
        ApiResponse<ItemDTO> response = buildResponse(item, ResultCodes.SUCCESS, ProcessCodes.GET_ITEM);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    @ProcessCode(ProcessCodes.GET_ALL_ITEM)
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<?>> getItem(@RequestBody(required = false) GetAllItemRequest request) throws GenericException {
        List<ItemDTO> item = itemService.getAllItem(request);
        ApiResponse<List<ItemDTO>> response = buildResponse(item, ResultCodes.SUCCESS, ProcessCodes.GET_ALL_ITEM);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

}
