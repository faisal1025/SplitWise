package strategy;

import entity.Expenses;
import entity.ParticipantsTransaction;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class EqualSplit implements SplitStrategy{

    @Override
    public List<ParticipantsTransaction> split(Expenses expense) {
        List<ParticipantsTransaction> participants = expense.getTransactions();
        int noOfParticipants = participants.size();
        BigDecimal amount = expense.getAmount();
        BigDecimal perHead = amount.divide(BigDecimal.valueOf(noOfParticipants), 2, RoundingMode.HALF_UP);
        for(ParticipantsTransaction participant: participants) {
            participant.setOwed(perHead);
        }
        return participants;
    }
}
