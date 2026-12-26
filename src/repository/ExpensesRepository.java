package repository;

import entity.Expenses;
import entity.ParticipantsTransaction;

import java.util.List;

public interface ExpensesRepository {
    Expenses add(Expenses expense);
    Expenses get(String expenseId);
    List<ParticipantsTransaction> getPariticipants(String expenseId);
    List<ParticipantsTransaction> addParticipants(
            String id, ParticipantsTransaction trans);
    List<ParticipantsTransaction> removeParticipants(
            String id, ParticipantsTransaction trans);

}
