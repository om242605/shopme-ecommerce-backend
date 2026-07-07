package com.shopme.ecommerce.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequest {
    @NotNull(message = "User ID is required for checkout")
    private Long userId;
}
