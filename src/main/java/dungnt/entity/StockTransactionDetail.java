package dungnt.entity;

import java.math.BigDecimal;

public class StockTransactionDetail {
    private int id;
    private Integer quantity;
    private BigDecimal unitPrice;
    private Product product;
    private StockTransaction stockTransaction;

    public StockTransactionDetail(int id, Integer quantity, BigDecimal unitPrice, Product product, StockTransaction stockTransaction) {
        this.id = id;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.product = product;
        this.stockTransaction = stockTransaction;
    }

    public int getId() {
        return id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public StockTransaction getStockTransaction() {
        return stockTransaction;
    }

    public void setStockTransaction(StockTransaction stockTransaction) {
        this.stockTransaction = stockTransaction;
    }

    @Override
    public String toString() {
        return "StockTransactionDetail{" + "id=" + id + ", quantity=" + quantity + ", unitPrice=" + unitPrice + ", product=" + product + ", stockTransaction=" + stockTransaction + '}';
    }

    // tổng dòng = đơn giá * số lượng
    public BigDecimal getLineTotal() {
        if (unitPrice == null || quantity == null) return BigDecimal.ZERO;
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
