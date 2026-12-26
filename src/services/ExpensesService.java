package services;

import entity.Expenses;
import entity.ParticipantsTransaction;
import entity.User;
import exception.ExpenseNotFoundException;
import repository.ExpensesRepository;
import repository.InMemoryExpenseRepository;
import strategy.SplitStrategy;

import java.math.BigDecimal;
import java.util.List;

public class ExpensesService implements ExpenseManager{
    ExpensesRepository expensesRepository;
    SplitStrategy splitStrategy;

    public ExpensesService(ExpensesRepository expensesRepository, SplitStrategy splitStrategy) {
        this.expensesRepository = expensesRepository;
        this.splitStrategy = splitStrategy;
    }

    @Override
    public Expenses createExpanse(User createdBy,
                                  BigDecimal amount,
                                  String groupId,
                                  List<ParticipantsTransaction> transactions) {

        Expenses toAdd = new Expenses.ExpenseBuilder()
                .setCreatedBy(createdBy)
                .setAmount(amount)
                .setGroupId(groupId)
                .setTransactions(transactions)
                .build();

        return expensesRepository.add(toAdd);
    }

    @Override
    public Expenses createExpanse(User createdBy, BigDecimal amount) {
        Expenses toAdd = new Expenses.ExpenseBuilder()
                .setCreatedBy(createdBy)
                .setAmount(amount)
                .build();

        return expensesRepository.add(toAdd);
    }

    @Override
    public List<ParticipantsTransaction> splitExpenses(String expenseId) {
        Expenses expense = expensesRepository.get(expenseId);
        if(expense == null) {
            throw new ExpenseNotFoundException("Expense with: "+expenseId+" not found");
        }

        return splitStrategy.split(expense);
    }

    @Override
    public List<ParticipantsTransaction> getParticipantsGraph(String expanseId) {
        return expensesRepository.getPariticipants(expanseId);
    }
}
