package entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Expenses {
    private final String id;
    private BigDecimal amount;
    private String groupId;
    private final User createdBy;
    private final List<ParticipantsTransaction> transactions;

    public Expenses(ExpenseBuilder builder) {
        this.id = builder.id;
        this.amount = builder.amount;
        this.groupId = builder.groupId;
        this.createdBy = builder.createdBy;
        this.transactions = builder.transactions;
    }

    static String generateId() {
        return UUID.randomUUID().toString();
    }

     public static class ExpenseBuilder {
        private final String id = generateId();
        private BigDecimal amount;
        private String groupId = null;
        private User createdBy = null;
        private List<ParticipantsTransaction> transactions = new ArrayList<>();

        public ExpenseBuilder setTransactions(List<ParticipantsTransaction> transactions) {
            this.transactions = transactions;
            return this;
        }

        public ExpenseBuilder setAmount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public ExpenseBuilder setGroupId(String groupId) {
            this.groupId = groupId;
            return this;
        }

        public ExpenseBuilder setCreatedBy(User createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        public Expenses build() {
            return new Expenses(this);
        }
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public Optional<String> getGroupId() {
        return Optional.ofNullable(groupId);
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public List<ParticipantsTransaction> getTransactions() {
        return transactions;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getId() {
        return id;
    }
}
