package ua.opnu.labwork2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.model.OrderItem;
import ua.opnu.labwork2.repository.OrderItemRepository;

import java.util.List;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    public List<OrderItem> getAllItems() {
        return orderItemRepository.findAll();
    }

    public OrderItem saveItem(OrderItem item) {
        return orderItemRepository.save(item);
    }

    public OrderItem getItemById(Long id) {
        return orderItemRepository.findById(id).orElse(null);
    }

    public void deleteItem(Long id) {
        orderItemRepository.deleteById(id);
    }
}