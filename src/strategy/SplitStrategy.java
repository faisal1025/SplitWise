package strategy;

import entity.Expenses;
import entity.ParticipantsTransaction;

import java.util.List;

public interface SplitStrategy {
    List<ParticipantsTransaction> split(Expenses expense);
}
