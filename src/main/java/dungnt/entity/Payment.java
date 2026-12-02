package dungnt.entity;

import dungnt.enums.PartnerType;
import dungnt.enums.PaymentMethod;
import dungnt.enums.PaymentType;
import dungnt.util.ValidationUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {
    private int id;
    private String code;
    private PaymentType type;
    private Integer partnerId;
    private PartnerType partnerType;
    private BigDecimal amount = BigDecimal.ZERO;
    private PaymentMethod method = PaymentMethod.CASH;
    private Invoice invoice;
    private User user;
    private String note;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Payment(int id, String code, PaymentType type, Integer partnerId, PartnerType partnerType, BigDecimal amount, PaymentMethod method, Invoice invoice, User user, String note, LocalDateTime createdAt) {
        this.id = ValidationUtils.requirePositive(id, "ID");
        this.code = ValidationUtils.requireNonBlank(code, "Code");
        this.type = type;
        this.partnerId = partnerId;
        this.partnerType = partnerType;
        this.amount = amount;
        this.method = method;
        this.invoice = invoice;
        this.user = user;
        this.note = note;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public PaymentType getType() {
        return type;
    }

    public Integer getPartnerId() {
        return partnerId;
    }

    public PartnerType getPartnerType() {
        return partnerType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public User getUser() {
        return user;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Payment{" + "id=" + id + ", code='" + code + '\'' + ", type=" + type + ", partnerId=" + partnerId + ", partnerType=" + partnerType + ", amount=" + amount + ", method=" + method + ", invoice=" + invoice.getId() + ", user=" + user.getId() + ", note='" + note + '\'' + ", createdAt=" + createdAt + '}';
    }
}
