package dungnt.entity;

import dungnt.util.ValidationUtils;

import java.math.BigDecimal;

public class PurchaseOrderItem {
    private int id;
    private PurchaseOrder purchaseOrder;
    private Product product;
    private Integer orderedQty;
    private Integer receivedQty = 0;
    /**
     * Số lượng thực nhận (mặc định = ordered qty, có thể nhỏ hơn nếu partial).
     */
    private BigDecimal unitPrice = BigDecimal.ZERO;
    private BigDecimal lineTotal = BigDecimal.ZERO;

    public PurchaseOrderItem(Product product, Integer orderedQty, BigDecimal unitPrice) {
        this.product = product;
        this.orderedQty = orderedQty;
        this.receivedQty = 0;
        this.unitPrice = unitPrice;
        this.lineTotal = unitPrice.multiply(BigDecimal.valueOf(orderedQty));
    }

    public PurchaseOrderItem(int id, PurchaseOrder purchaseOrder, Product product, Integer orderedQty, Integer receivedQty, BigDecimal unitPrice, BigDecimal lineTotal) {
        this.id = ValidationUtils.requirePositive(id, "ID");
        this.purchaseOrder = purchaseOrder;
        this.product = product;
        this.orderedQty = orderedQty;
        this.receivedQty = receivedQty;
        this.unitPrice = unitPrice;
        this.lineTotal = lineTotal;
    }

    public int getId() {
        return id;
    }

    public PurchaseOrder getPurchaseOrder() {
        return purchaseOrder;
    }

    public Product getProduct() {
        return product;
    }

    public Integer getOrderedQty() {
        return orderedQty;
    }

    public Integer getReceivedQty() {
        return receivedQty;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    @Override
    public String toString() {
        return "PurchaseOrderItem{" + "id=" + id + ", purchaseOrder=" + purchaseOrder.toString() + ", product=" + product.getSku() + ", orderedQty=" + orderedQty + ", receivedQty=" + receivedQty + ", unitPrice=" + unitPrice + ", lineTotal=" + lineTotal + '}';
    }

//    kiểm tra xem số lượng hàng đã nhận có đạt đủ số lượng hàng đã đặt hay chưa.
    public boolean isFullyReceived() { return receivedQty != null && orderedQty != null && receivedQty >= orderedQty; }

}
