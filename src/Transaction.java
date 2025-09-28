public abstract class Transaction {
    protected int amount = 0;
    protected Card card;

    protected Transaction(Card card) {
        this.card = card;
    }

    public abstract boolean validate(ATM atm);
    public abstract void execute(ATM atm);
}
