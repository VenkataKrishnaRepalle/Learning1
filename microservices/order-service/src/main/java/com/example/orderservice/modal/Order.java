package com.example.orderservice.modal;

import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Entity
@Table(name = "orders")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String customerId;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderItem> items;

    private String status;

    private Date createdAt;

    public Map<String, String> isValid() {
        Map<String, String> errors = new HashMap<>();
        if (customerId == null || customerId.isEmpty()) {
            errors.put("customerId", "Customer ID is required");
        }
        if (items == null || items.isEmpty()) {
            errors.put("items", "At least one order item is required");
        } else {
            for (OrderItem item : items) {
                var orderItem = item.isValid();
                if(!orderItem.isEmpty()) {
                    errors.put("item", orderItem.toString());
                }
            }
        }
        return errors;
    }
}
