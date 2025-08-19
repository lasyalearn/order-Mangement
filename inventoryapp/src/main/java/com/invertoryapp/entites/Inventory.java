package com.invertoryapp.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "inventorys")
public class Inventory
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true)
    private String productCode;
    private int quantity;

    public Inventory(String productCode, int quantity) {
        this.productCode = productCode;
        this.quantity = quantity;
    }

}
