package dungnt.entity;

import dungnt.util.ValidationUtils;

import java.math.BigDecimal;

public class InvoiceItem {
    private int id;
    private Invoice invoice;
    private Product product;
    private Integer quantity;
    private BigDecimal unitPrice = BigDecimal.ZERO;
    private BigDecimal costPriceSnapshot = BigDecimal.ZERO;
    private BigDecimal vatRate = BigDecimal.ZERO;
    private BigDecimal discount = BigDecimal.ZERO;
    private BigDecimal lineTotal = BigDecimal.ZERO;

    public InvoiceItem(int id, Invoice invoice, Product product, Integer quantity, BigDecimal unitPrice, BigDecimal costPriceSnapshot, BigDecimal vatRate, BigDecimal discount, BigDecimal lineTotal) {
        this.id = id;
        this.invoice = invoice;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.costPriceSnapshot = costPriceSnapshot;
        this.vatRate = vatRate;
        this.discount = discount;
        this.lineTotal = lineTotal;
    }

    public int getId() {
        return id;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public BigDecimal getCostPriceSnapshot() {
        return costPriceSnapshot;
    }

    public BigDecimal getVatRate() {
        return vatRate;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    @Override
    public String toString() {
        return "InvoiceItem{" + "id=" + id + ", invoice ID=" + invoice.getId() + ", product=" + product + ", quantity=" + quantity + ", unitPrice=" + unitPrice + ", costPriceSnapshot=" + costPriceSnapshot + ", vatRate=" + vatRate + ", discount=" + discount + ", lineTotal=" + lineTotal + '}';
    }

    /**
     * Lợi nhuận dòng = (đơn giá - giá vốn) * SL - discount.
     */
    public BigDecimal getLineProfit() {
        if (unitPrice == null || costPriceSnapshot == null || quantity == null) return BigDecimal.ZERO;
        BigDecimal profit = unitPrice.subtract(costPriceSnapshot).multiply(BigDecimal.valueOf(quantity));
        if (discount != null) profit = profit.subtract(discount);
        return profit;
    }
}
