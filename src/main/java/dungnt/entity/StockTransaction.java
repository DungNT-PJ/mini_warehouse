package dungnt.entity;

import dungnt.enums.PartnerType;
import dungnt.enums.TransactionType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class StockTransaction {
    private int id;
    private TransactionType type;
    private int partnerId;
    private PartnerType partnerType;
    private User user;
    private String note;
    private LocalDateTime createAt = LocalDateTime.now();
    private List<StockTransactionDetail> details = new ArrayList<>();


    public StockTransaction(int id, TransactionType type, int partnerId, PartnerType partnerType, User user, String note, LocalDateTime createAt, List<StockTransactionDetail> details) {
        this.id = id;
        this.type = type;
        this.partnerId = partnerId;
        this.partnerType = partnerType;
        this.user = user;
        this.note = note;
        this.createAt = createAt;
        this.details = details;
    }

    public int getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public int getPartnerId() {
        return partnerId;
    }

    public PartnerType getPartnerType() {
        return partnerType;
    }

    public User getUser() {
        return user;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public List<StockTransactionDetail> getDetails() {
        return details;
    }

    public void setDetails(List<StockTransactionDetail> details) {
        this.details = details;
    }

    @Override
    public String toString() {
        return "StockTransaction{" + "id=" + id + ", type=" + type + ", partnerId=" + partnerId + ", partnerType=" + partnerType + ", user=" + user + ", note='" + note + '\'' + ", createAt=" + createAt + '}';
    }
}
