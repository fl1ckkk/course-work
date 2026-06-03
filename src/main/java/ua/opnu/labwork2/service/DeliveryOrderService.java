package ua.opnu.labwork2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.exception.BadRequestException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.model.DeliveryOrder;
import ua.opnu.labwork2.repository.CustomerRepository;
import ua.opnu.labwork2.repository.DeliveryOrderRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeliveryOrderService {

    @Autowired
    private DeliveryOrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public List<DeliveryOrder> getAll() {
        return orderRepository.findAll();
    }

    // Надійний метод save з бізнес-правилами
    public DeliveryOrder save(DeliveryOrder order) {
        // 1. Правило №2: Жорстка ручна перевірка існування зв'язаного клієнта
        if (order.getCustomer() != null && order.getCustomer().getId() != null) {
            Long customerId = order.getCustomer().getId();

            // ПРЯМИЙ ЗАПИТ У БАЗУ: якщо клієнта з таким ID немає — викидаємо 404 помилку
            boolean customerExists = customerRepository.existsById(customerId);
            if (!customerExists) {
                throw new ResourceNotFoundException(
                        "Неможливо створити/оновити замовлення: Клієнта з ID " + customerId + " не існує в системі!");
            }

            // Якщо він існує, підтягуємо його актуальний стан з бази,
            // щоб Hibernate випадково не затер або не здублював дані
            order.setCustomer(customerRepository.findById(customerId).orElse(null));
        }

        // 2. Правило №5: Перевіряємо логіку дат
        if (order.getOrderDate() != null && order.getOrderDate().isAfter(LocalDateTime.now())) {
            throw new BadRequestException("Дата замовлення не може бути в майбутньому часі!");
        }

        // 3. Правило №3: Заборона дублікатів активних замовлень
        if (order.getId() == null && order.getCustomer() != null && order.getCustomer().getId() != null && order.getDeliveryAddress() != null) {
            List<DeliveryOrder> existingOrders = orderRepository.findByCustomerId(order.getCustomer().getId());
            if (existingOrders != null) {
                for (DeliveryOrder existingOrder : existingOrders) {
                    if (existingOrder != null && existingOrder.getDeliveryAddress() != null && existingOrder.getStatus() != null) {
                        if (existingOrder.getDeliveryAddress().equalsIgnoreCase(order.getDeliveryAddress())
                                && "PENDING".equalsIgnoreCase(existingOrder.getStatus())) {
                            throw new ua.opnu.labwork2.exception.ConflictOperationException(
                                    "Операція відхилена: У цього клієнта вже є активне замовлення в статусі PENDING на адресу: "
                                            + order.getDeliveryAddress());
                        }
                    }
                }
            }
        }

        return orderRepository.save(order);
    }

    public DeliveryOrder getById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    public List<DeliveryOrder> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
