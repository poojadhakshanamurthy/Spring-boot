package com.sfl.ordermanagement.service;

import com.sfl.ordermanagement.dto.ItemDTO;
import com.sfl.ordermanagement.entity.Order;
import com.sfl.ordermanagement.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public ItemDTO getItem(Long itemId) {

        String url = "http://localhost:8080/api/v1/items/" + itemId;

        return restTemplate.getForObject(url, ItemDTO.class);
    }

    public Order createOrder(Order order) {

        ItemDTO item = getItem(order.getItemId());

        double totalPrice = item.getPrice() * order.getQuantity();

        order.setTotalPrice(totalPrice);

        return repository.save(order);
    }

    public Order updateOrder(Integer id, Order order) {

        Order existing = repository.findById(id).orElse(null);

        if(existing != null){

            existing.setCustomerName(order.getCustomerName());
            existing.setItemId(order.getItemId());
            existing.setQuantity(order.getQuantity());

            ItemDTO item = getItem(order.getItemId());

            existing.setTotalPrice(item.getPrice() * order.getQuantity());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteOrder(Integer id) {
        repository.deleteById(id);
    }
}