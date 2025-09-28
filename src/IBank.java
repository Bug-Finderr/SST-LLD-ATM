public interface IBank {
    boolean authenticate(Card card, int pin);
    boolean hasSufficientBalance(Card card, int amount);
    void processTransaction(Transaction txn);
}
