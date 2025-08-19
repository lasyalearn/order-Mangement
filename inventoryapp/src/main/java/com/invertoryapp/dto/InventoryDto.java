package com.invertoryapp.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryDto
{

    private int id;
    @NotBlank
    private String productCode;
    @NotNull
    private int quantity;
    public InventoryDto(String productCode, int quantity)
    {
        this.productCode = productCode;
        this.quantity = quantity;
    }

}
