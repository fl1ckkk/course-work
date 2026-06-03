package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.CourierCreateRequest;
import ua.opnu.labwork2.dto.CourierResponse;
import ua.opnu.labwork2.dto.CourierUpdateRequest;
import ua.opnu.labwork2.dto.ApiErrorResponse;
import ua.opnu.labwork2.model.Courier;
import ua.opnu.labwork2.service.CourierService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/couriers")
@Tag(name = "Кур'єри", description = "Управління персоналом доставки, реєстрація співробітників та транспортних засобів")
public class CourierController {

    @Autowired
    private CourierService courierService;

    @GetMapping
    @Operation(summary = "Отримати список усіх кур'єрів", description = "Повертає перелік усіх зареєстрованих кур'єрів.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список успішно отримано",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CourierResponse.class)))
    })
    public ResponseEntity<List<CourierResponse>> getAllCouriers() {
        List<CourierResponse> responses = courierService.getAllCouriers().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping
    @Operation(summary = "Зареєструвати нового кур'єра", description = "Додає нового кур'єра до штату.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Кур'єра успішно створено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CourierResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невірний формат полів (наприклад, помилка в номері телефону)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CourierResponse> createCourier(@Valid @RequestBody CourierCreateRequest request) {
        Courier courier = new Courier();
        courier.setFirstName(request.getFirstName());
        courier.setLastName(request.getLastName());
        courier.setPhone(request.getPhone());
        courier.setVehicleType(request.getVehicleType());

        Courier saved = courierService.saveCourier(courier);
        return ResponseEntity.ok(mapToResponse(saved));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Редагувати профіль кур'єра", description = "Оновлює особисті дані кур'єра за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані успішно модифіковано",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CourierResponse.class))),
            @ApiResponse(responseCode = "404", description = "Кур'єра з таким ID не знайдено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CourierResponse> updateCourier(@PathVariable Long id, @Valid @RequestBody CourierUpdateRequest request) {
        Courier courier = courierService.getCourierById(id);
        if (courier == null) {
            return ResponseEntity.notFound().build();
        }

        courier.setFirstName(request.getFirstName());
        courier.setLastName(request.getLastName());
        courier.setPhone(request.getPhone());
        courier.setVehicleType(request.getVehicleType());

        Courier updated = courierService.saveCourier(courier);
        return ResponseEntity.ok(mapToResponse(updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Звільнити/видалити кур'єра", description = "Видаляє запис про кур'єра з бази даних.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Кур'єра успішно видалено з системи")
    })
    public ResponseEntity<String> deleteCourier(@PathVariable Long id) {
        courierService.deleteCourier(id);
        return ResponseEntity.ok("Courier deleted OK");
    }

    private CourierResponse mapToResponse(Courier courier) {
        CourierResponse res = new CourierResponse();
        res.setId(courier.getId());
        res.setFirstName(courier.getFirstName());
        res.setLastName(courier.getLastName());
        res.setPhone(courier.getPhone());
        res.setVehicleType(courier.getVehicleType());
        return res;
    }
}
