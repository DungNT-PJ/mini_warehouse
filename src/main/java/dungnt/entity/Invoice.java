package dungnt.entity;

import dungnt.enums.InvoiceStatus;
import dungnt.util.ValidationUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private int id;
    private String code;
    private int transactionId;
    private Customer customer;
    private User user;
    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal vatAmount = BigDecimal.ZERO;
    private BigDecimal discount = BigDecimal.ZERO;
    private BigDecimal total = BigDecimal.ZERO;
    private BigDecimal paid = BigDecimal.ZERO;
    private BigDecimal debt = BigDecimal.ZERO;
    private InvoiceStatus status = InvoiceStatus.DRAFT;
    private LocalDate issueDate = LocalDate.now();
    private LocalDate dueDate;
    private String note;
    private LocalDateTime createdAt = LocalDateTime.now();
    private List<InvoiceItem> items = new ArrayList<>();

    public Invoice(int id, String code, int transactionId, Customer customer, User user, BigDecimal subtotal, BigDecimal vatAmount, BigDecimal discount, BigDecimal total, BigDecimal paid, BigDecimal debt, InvoiceStatus status, LocalDate issueDate, LocalDate dueDate, String note, LocalDateTime createdAt, List<InvoiceItem> items) {
        this.id = ValidationUtils.requirePositive(id, "ID");
        this.code = ValidationUtils.requireNonBlank(code, "Code");
        this.transactionId = ValidationUtils.requirePositive(transactionId, "Transaction ID");
        this.customer = ValidationUtils.requireNonNull(customer, "Customer");
        this.user = ValidationUtils.requireNonNull(user, "User");
        this.subtotal = subtotal;
        this.vatAmount = vatAmount;
        this.discount = discount;
        this.total = total;
        this.paid = paid;
        this.debt = debt;
        this.status = status;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.note = note;
        this.createdAt = createdAt;
        this.items = items;
    }

    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public User getUser() {
        return user;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getVatAmount() {
        return vatAmount;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public BigDecimal getPaid() {
        return paid;
    }

    public BigDecimal getDebt() {
        return debt;
    }

    public InvoiceStatus getStatus() {
        return status;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<InvoiceItem> getItems() {
        return items;
    }

    @Override
    public String toString() {
        return "Invoice{" + "id=" + id + ", code='" + code + '\'' + ", transactionId=" + transactionId + ", customer=" + customer + ", user=" + user + ", subtotal=" + subtotal + ", vatAmount=" + vatAmount + ", discount=" + discount + ", total=" + total + ", paid=" + paid + ", debt=" + debt + ", status=" + status + ", issueDate=" + issueDate + ", dueDate=" + dueDate + ", note='" + note + '\'' + ", createdAt=" + createdAt + ", items=" + items + '}';
    }

    /**
     * Cập nhật trạng thái dựa trên paid.
     */
    public void recomputeStatus() {
        if (status == InvoiceStatus.CANCELLED || status == InvoiceStatus.DRAFT) return;
        int cmp = paid.compareTo(total);
        if (cmp >= 0) status = InvoiceStatus.PAID;    // đã thu đủ
        else if (paid.signum() > 0) status = InvoiceStatus.PARTIAL;// paid > 0 nhưng < total => thu một phần (cmp == -1 vẫn là đã thu)
        else status = InvoiceStatus.ISSUED;   // chưa thu gì
    }
}
