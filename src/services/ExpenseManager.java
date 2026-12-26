package services;

import entity.Expenses;
import entity.ParticipantsTransaction;
import entity.User;

import java.math.BigDecimal;
import java.util.List;

public interface ExpenseManager {
        Expenses createExpanse(User createdBy, BigDecimal amount, String groupId,
                           List<ParticipantsTransaction> transactions);
        Expenses createExpanse(User createdBy, BigDecimal amount);
        List<ParticipantsTransaction> splitExpenses(String expenseId);
        List<ParticipantsTransaction> getParticipantsGraph(String expanseId);
}
