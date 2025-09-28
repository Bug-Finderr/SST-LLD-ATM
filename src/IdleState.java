public class IdleState implements IAtmState {
    @Override
    public void insertCard(ATM atm, Card card) {
        atm.setCurrentState(new CardInsertedState());
        System.out.println("Card inserted");
    }

    @Override
    public void enterPin(ATM atm, int pin) {
        throw new IllegalStateException("No card inserted");
    }

    @Override
    public void selectTransaction(ATM atm, Transaction txn) {
        throw new IllegalStateException("No card inserted");
    }

    @Override
    public void enterAmount(ATM atm) {
        throw new IllegalStateException("No card inserted");
    }

    @Override
    public void ejectCard(ATM atm) {
        // no op
    }
}
