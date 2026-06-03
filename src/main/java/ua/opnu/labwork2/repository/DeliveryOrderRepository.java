package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork2.model.DeliveryOrder;

import java.util.List;

@Repository
public interface DeliveryOrderRepository extends JpaRepository<DeliveryOrder, Long> {

    // Додаємо цей рядок, щоб зникла червона помилка в сервісі:
    List<DeliveryOrder> findByCustomerId(Long customerId);

}
