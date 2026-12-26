package entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Settlement {
    private String senderId;
    private String receiverId;
    private BigDecimal amount;
    private final LocalDateTime transactionDate;

    public Settlement(String senderId, String receiverId, BigDecimal amount, LocalDateTime transactionDate) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.amount = amount;
        this.transactionDate = transactionDate == null ? LocalDateTime.now() : transactionDate;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(String receiverId) {
        this.receiverId = receiverId;
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }
}
