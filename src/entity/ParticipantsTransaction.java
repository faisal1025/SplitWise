package entity;

import java.math.BigDecimal;
import java.util.LinkedList;

public class ParticipantsTransaction {
    private String userId;
    private BigDecimal spend;
    private BigDecimal owed;
    private final LinkedList<Settlement> history;

    public ParticipantsTransaction(String userId, BigDecimal spend, BigDecimal owed, LinkedList<Settlement> history) {
        this.userId = userId;
        this.spend = spend;
        this.owed = owed;
        this.history = history == null ? new LinkedList<>() : history;
    }

    public ParticipantsTransaction(String userId, BigDecimal spend, BigDecimal owed) {
        this(userId, spend, owed, null);
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LinkedList<Settlement> getHistory() {
        return history;
    }

    public BigDecimal getOwed() {
        return owed;
    }

    public void setOwed(BigDecimal owed) {
        this.owed = owed;
    }

    public BigDecimal getSpend() {
        return spend;
    }

    public void setSpend(BigDecimal spend) {
        this.spend = spend;
    }
}
