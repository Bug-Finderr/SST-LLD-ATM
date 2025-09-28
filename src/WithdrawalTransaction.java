import java.util.Map;

public class WithdrawalTransaction extends Transaction {
    public WithdrawalTransaction(Card card) {
        super(card);
    }

    @Override
    public boolean validate(ATM atm) {
        if (amount % 100 != 0) return false; // multiple of min denom
        if (!atm.getSession().getBank().hasSufficientBalance(card, amount)) return false;
        return atm.getStrategy().canWithdraw(amount, atm.getCashInventory());
    }

    @Override
    public void execute(ATM atm) {
        if (!validate(atm)) throw new IllegalStateException("Validation failed");
        Map<Denomination, Integer> dispensed = atm.getStrategy().withdraw(amount, atm.getCashInventory());
        atm.dispenseCash(dispensed);
        atm.getSession().getBank().processTransaction(this);
        atm.getPrinter().printReceipt("Withdrawal: Rs. " + amount);
    }
}
