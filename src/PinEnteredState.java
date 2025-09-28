public class PinEnteredState implements IAtmState {
    @Override
    public void insertCard(ATM atm, Card card) {
        // no op
    }

    @Override
    public void enterPin(ATM atm, int pin) {
        //  no op
    }

    @Override
    public void selectTransaction(ATM atm, Transaction txn) {
        atm.setTransaction(txn);
        atm.setCurrentState(new AmountEnteredState());
    }

    @Override
    public void enterAmount(ATM atm) {
        throw new IllegalStateException("No transaction selected");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.setCurrentState(new IdleState());
        System.out.println("Card ejected");
    }
}
