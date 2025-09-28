public class ATMSession {
    private final Card card;
    private final IBank bank;
    private Transaction txn;

    public ATMSession(Card card) {
        this.card = card;
        this.bank = BankFactory.getBank(card.getBankId());
    }

    public Card getCard() { return this.card; }
    public IBank getBank() { return this.bank; }
    public Transaction getTransaction() { return this.txn; }

    public void setTransaction(Transaction t) { this.txn = t; }
}
