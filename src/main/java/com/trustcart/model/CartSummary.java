package com.trustcart.model;

import java.math.BigDecimal;
import java.util.List;

public class CartSummary {
    private final List<CartLine> lines;
    private final BigDecimal subtotal;
    private final BigDecimal shippingFee;
    private final BigDecimal ecoPackagingFee;
    private final BigDecimal discount;
    private final BigDecimal total;

    public CartSummary(List<CartLine> lines, boolean ecoPackaging) {
        this.lines = lines;
        this.subtotal = lines.stream()
                .map(CartLine::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        this.shippingFee = lines.isEmpty() ? BigDecimal.ZERO : BigDecimal.valueOf(75);
        this.ecoPackagingFee = (!lines.isEmpty() && ecoPackaging) ? BigDecimal.valueOf(25) : BigDecimal.ZERO;
        this.discount = subtotal.compareTo(BigDecimal.valueOf(1500)) >= 0 ? BigDecimal.valueOf(100) : BigDecimal.ZERO;
        this.total = subtotal.add(shippingFee).add(ecoPackagingFee).subtract(discount);
    }

    public List<CartLine> getLines() { return lines; }
    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getShippingFee() { return shippingFee; }
    public BigDecimal getEcoPackagingFee() { return ecoPackagingFee; }
    public BigDecimal getDiscount() { return discount; }
    public BigDecimal getTotal() { return total; }
    public int getTotalItems() {
        return lines.stream().mapToInt(CartLine::getQuantity).sum();
    }
}
