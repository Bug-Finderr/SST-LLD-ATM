public interface IAtmState {
    void insertCard(ATM atm, Card card);
    void enterPin(ATM atm, int pin);
    void selectTransaction(ATM atm, Transaction txn);
    void enterAmount(ATM atm);
    void ejectCard(ATM atm);
}
