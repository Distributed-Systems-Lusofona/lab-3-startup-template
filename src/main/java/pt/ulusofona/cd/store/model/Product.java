package pt.ulusofona.cd.store.model;

import pt.ulusofona.cd.store.repository.Identifiable;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class Product implements Identifiable {
    private UUID id;

    @NotBlank
    @Size(min = 3, max = 120)
    private String name;

    private String description;

    @NotBlank
    private String sku;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal price;

    @Min(0)
    private int stock;

    private String currency = "EUR";

    private Instant createdAt;
    private Instant updatedAt;
}