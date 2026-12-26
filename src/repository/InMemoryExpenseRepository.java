package repository;

import entity.Expenses;
import entity.ParticipantsTransaction;

import java.util.ArrayList;
import java.util.List;

public class InMemoryExpenseRepository implements ExpensesRepository{
    ArrayList<Expenses> expenses = new ArrayList<>();


    @Override
    public Expenses add(Expenses expense) {
        if(expenses.add(expense))
            return expense;
        return null;
    }

    @Override
    public Expenses get(String expenseId) {
        return expenses.stream().filter(expense -> expense.getId().equals(expenseId))
                .findFirst().orElse(null);
    }

    @Override
    public List<ParticipantsTransaction> getPariticipants(String expenseId) {
        Expenses expense = this.get(expenseId);
        if(expense != null)
            return expense.getTransactions();
        return List.of();
    }

    @Override
    public List<ParticipantsTransaction> addParticipants(String id, ParticipantsTransaction trans) {
        Expenses expense = this.get(id);
        if(expense != null){
            expense.getTransactions().add(trans);
            return expense.getTransactions();
        }
        return List.of();
    }

    @Override
    public List<ParticipantsTransaction> removeParticipants(String id, ParticipantsTransaction trans) {
        Expenses expense = this.get(id);
        if(expense != null){
            expense.getTransactions().remove(trans);
            return expense.getTransactions();
        }
        return List.of();
    }
}
