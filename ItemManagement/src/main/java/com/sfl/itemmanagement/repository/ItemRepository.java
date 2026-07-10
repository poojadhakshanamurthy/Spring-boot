package com.sfl.itemmanagement.repository;

import com.sfl.itemmanagement.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}