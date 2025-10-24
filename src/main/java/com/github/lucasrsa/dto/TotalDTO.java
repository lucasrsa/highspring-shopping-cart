package com.github.lucasrsa.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TotalDTO {
    private double subtotal;
    private double salesTax;
    private double totalCost;
}
