package rslack.tracker.dao.impl;

import org.springframework.stereotype.Service;
import rslack.tracker.dao.BaseDAO;
import rslack.tracker.dao.ItemDAO;
import rslack.tracker.entity.ItemEntity;
import rslack.tracker.exception.GenericException;
import rslack.tracker.repository.ItemRepository;

import java.util.List;
import java.util.UUID;

@Service
public class ItemDAOImpl extends BaseDAO implements ItemDAO {

    ItemRepository itemRepository;

    ItemDAOImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public ItemEntity save(ItemEntity itemEntity) throws GenericException {
        return invoke(itemEntity, itemRepository::save);
    }

    @Override
    public ItemEntity update(ItemEntity itemEntity) throws GenericException {
        return invoke(itemEntity, itemRepository::save);
    }

    @Override
    public ItemEntity findById(UUID id) throws GenericException {
        return invoke(id, itemRepository::findById).orElse(null);
    }

    @Override
    public List<ItemEntity> findAll() throws GenericException {
        return invoke(itemRepository::findAll);
    }
}
