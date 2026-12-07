package rslack.tracker.dao;

import rslack.tracker.entity.ItemEntity;
import rslack.tracker.exception.GenericException;

import java.util.List;
import java.util.UUID;

public interface ItemDAO {
    ItemEntity save(ItemEntity itemEntity) throws GenericException;
    ItemEntity update(ItemEntity itemEntity) throws GenericException;
    ItemEntity findById(UUID id) throws GenericException;
    List<ItemEntity> findAll() throws GenericException;
}
