package com.sfl.itemmanagement.service;

import com.sfl.itemmanagement.entity.Item;
import com.sfl.itemmanagement.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    @Override
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    @Override
    public Item getItemById(Long id) {
        return itemRepository.findById(id).orElse(null);
    }

    @Override
    public Item updateItem(Long id, Item item) {
        Item existing = itemRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setItemName(item.getItemName());
            existing.setPrice(item.getPrice());
            existing.setQuantity(item.getQuantity());

            return itemRepository.save(existing);
        }

        return null;
    }

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
