public class ICICI implements IBank {
    @Override
    public boolean authenticate(Card card, int pin) {
        return card.getPin() == pin;
    }

    @Override
    public boolean hasSufficientBalance(Card card, int amount) {
        // dummy limit: real implementation would check actual balance via bank's adapter/service
        return amount <= 10000;
    }

    @Override
    public void processTransaction(Transaction txn) {
        // dummy behavior: real implementation would interact with bank's systems
        System.out.println("Rs. " + txn.amount + " debited from ICICI account");
    }
}
