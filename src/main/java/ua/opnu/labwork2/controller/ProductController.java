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
import ua.opnu.labwork2.dto.ProductCreateRequest;
import ua.opnu.labwork2.dto.ProductResponse;
import ua.opnu.labwork2.dto.ProductUpdateRequest;
import ua.opnu.labwork2.dto.ApiErrorResponse;
import ua.opnu.labwork2.model.Product;
import ua.opnu.labwork2.service.ProductService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
@Tag(name = "Товари", description = "Управління номенклатурою товарів служби доставки та перевірка характеристик")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    @Operation(summary = "Отримати всі товари", description = "Повертає повний список доступних у системі товарів.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список товарів успішно отримано",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProductResponse.class)))
    })
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        List<ProductResponse> responses = productService.getAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping
    @Operation(summary = "Додати новий товар", description = "Реєструє нову позицію товару в каталозі.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Товар успішно створено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації полів товару (наприклад, від'ємна вага)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setWeight(request.getWeight());

        Product saved = productService.save(product);
        return ResponseEntity.ok(mapToResponse(saved));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити параметри товару", description = "Змінює дані існуючого товару за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані товару успішно оновлено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProductResponse.class))),
            @ApiResponse(responseCode = "404", description = "Товар з таким ID не знайдено в системі",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductUpdateRequest request) {
        Product product = productService.getAll().stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setWeight(request.getWeight());

        Product updated = productService.save(product);
        return ResponseEntity.ok(mapToResponse(updated));
    }

    private ProductResponse mapToResponse(Product product) {
        ProductResponse res = new ProductResponse();
        res.setId(product.getId());
        res.setName(product.getName());
        res.setDescription(product.getDescription());
        res.setWeight(product.getWeight());
        return res;
    }
}
