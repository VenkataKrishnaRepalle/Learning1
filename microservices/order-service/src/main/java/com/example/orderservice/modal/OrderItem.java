package com.example.orderservice.modal;

import jakarta.persistence.*;
import lombok.*;

import java.util.Map;
import java.util.UUID;

@Entity(name = "order_item")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_uuid", referencedColumnName = "uuid")
    private Order order;

    private String productId;

    private int quantity;

    public Map<String, String> isValid() {
        Map<String, String> errors = new java.util.HashMap<>();
        if (productId == null || productId.isEmpty()) {
            errors.put("productId", "Product ID is required");
        }
        if (quantity <= 0) {
            errors.put("quantity", "Quantity must be greater than zero");
        }
        return errors;
    }
}
