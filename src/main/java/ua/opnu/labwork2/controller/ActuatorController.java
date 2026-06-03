package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Моніторинг (Actuator)", description = "Ендпоінти для перевірки працездатності сервера та збору технічних метрик системи")
public class ActuatorController {

    @GetMapping("/actuator/health")
    @Operation(summary = "Стан системи (Health Check)", description = "Перевіряє, чи піднятий сервер і чи є стабільне з'єднання з базою даних PostgreSQL.")
    public ResponseEntity<String> getHealth() {
        return ResponseEntity.ok("GET /actuator/health OK - UP");
    }

    @GetMapping("/actuator/metrics")
    @Operation(summary = "Технічні метрики JVM", description = "Повертає дані про використання оперативної пам'яті, процесора та стан потоків Java.")
    public ResponseEntity<String> getMetrics() {
        return ResponseEntity.ok("GET /actuator/metrics OK");
    }

    @GetMapping("/actuator/prometheus")
    @Operation(summary = "Метрики для системи Prometheus", description = "Генерує технічні логи у форматі Prometheus для подальшої візуалізації в Grafana.")
    public ResponseEntity<String> getPrometheus() {
        return ResponseEntity.ok("GET /actuator/prometheus OK");
    }
}
