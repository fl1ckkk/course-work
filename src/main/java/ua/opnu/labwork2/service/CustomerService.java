package ua.opnu.labwork2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.exception.ConflictOperationException;
import ua.opnu.labwork2.exception.DuplicateResourceException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.model.Customer;
import ua.opnu.labwork2.model.DeliveryOrder;
import ua.opnu.labwork2.repository.CustomerRepository;
import ua.opnu.labwork2.repository.DeliveryOrderRepository;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private DeliveryOrderRepository orderRepository;

    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    // Метод save з Бізнес-правилом №1
    public Customer save(Customer customer) {
        // Якщо це новий клієнт (id ще немає) і його email вже зареєстрований в БД
        if (customer.getId() == null && customerRepository.existsByEmail(customer.getEmail())) {
            throw new DuplicateResourceException(
                    "Клієнт із таким email (" + customer.getEmail() + ") вже зареєстрований у системі доставки!");
        }
        return customerRepository.save(customer);
    }

    public Customer getById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    // Специфічний запит: отримати всі замовлення конкретного клієнта
    public List<DeliveryOrder> getOrdersByCustomerId(Long id) {
        Customer customer = getById(id);
        return (customer != null) ? customer.getOrders() : null;
    }

    // Правило №4: заборона видалення при наявності активних замовлень
    public void deleteById(Long id) {
        // Спочатку перевіряємо, чи взагалі існує такий клієнт
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Неможливо видалити: Клієнта з ID " + id + " не знайдено");
        }

        // Отримуємо всі замовлення цього клієнта
        List<DeliveryOrder> customerOrders = orderRepository.findByCustomerId(id);

        // Перевіряємо, чи є серед них хоча б одне активне замовлення
        for (DeliveryOrder order : customerOrders) {
            if ("PENDING".equalsIgnoreCase(order.getStatus()) || "DELIVERING".equalsIgnoreCase(order.getStatus())) {
                throw new ConflictOperationException(
                        "Неможливо видалити клієнта! У нього є активне замовлення з ID " + order.getId()
                                + " у статусі " + order.getStatus());
            }
        }

        // Якщо активних замовлень немає — спокійно видаляємо
        customerRepository.deleteById(id);
    }
}
