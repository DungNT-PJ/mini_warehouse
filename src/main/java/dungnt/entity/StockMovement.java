package dungnt.entity;

import dungnt.enums.MovementType;
import dungnt.util.ValidationUtils;

import java.time.LocalDateTime;

public class StockMovement {
    private int id;
    private Product product;
    private MovementType type;
    private Integer quantityChange;
    private Integer balanceAfter;
    private Integer refTransactionId;
    private String note;
    private LocalDateTime createdAt = LocalDateTime.now();

    public StockMovement(int id, Product product, MovementType type, Integer quantityChange, Integer balanceAfter, Integer refTransactionId, String note, LocalDateTime createdAt) {
        this.id = ValidationUtils.requirePositive(id, "ID");
        this.product = ValidationUtils.requireNonNull(product, "Product");
        this.type = type;
        this.quantityChange = quantityChange;
        this.balanceAfter = balanceAfter;
        this.refTransactionId = refTransactionId;
        this.note = note;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public MovementType getType() {
        return type;
    }

    public Integer getQuantityChange() {
        return quantityChange;
    }

    public Integer getBalanceAfter() {
        return balanceAfter;
    }

    public Integer getRefTransactionId() {
        return refTransactionId;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "StockMovement{" + "id=" + id + ", product=" + product.getSku() + ", type=" + type + ", quantityChange=" + quantityChange + ", balanceAfter=" + balanceAfter + ", refTransactionId=" + refTransactionId + ", note='" + note + '\'' + ", createdAt=" + createdAt + '}';
    }
}
