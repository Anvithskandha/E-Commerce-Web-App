package com.hegde.SpringEcom.Model.DTO;

import java.math.BigDecimal;

public record OrderitemResponse(String productName, int quantity, BigDecimal totalPrice) {
}
