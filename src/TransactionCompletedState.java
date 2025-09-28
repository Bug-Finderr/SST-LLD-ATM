public class TransactionCompletedState implements IAtmState {
    @Override
    public void insertCard(ATM atm, Card card) {
        // no op
    }

    @Override
    public void enterPin(ATM atm, int pin) {
        // no op
    }

    @Override
    public void selectTransaction(ATM atm, Transaction txn) {
        // no op
    }

    @Override
    public void enterAmount(ATM atm) {
        // no op
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.setCurrentState(new IdleState());
        System.out.println("Card ejected");
    }
}
