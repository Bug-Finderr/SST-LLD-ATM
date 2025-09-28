public class CardInsertedState implements IAtmState {
    @Override
    public void insertCard(ATM atm, Card card) {
        // no op
    }

    @Override
    public void enterPin(ATM atm, int pin) {
        ATMSession session = atm.getSession();
        if (session == null) throw new IllegalStateException("No active session");

        if (session.getBank().authenticate(session.getCard(), pin)) {
            atm.setCurrentState(new PinEnteredState());
            System.out.println("PIN entered correctly");
        } else {
            System.out.println("Incorrect PIN");
            atm.ejectCard();
        }
    }

    @Override
    public void selectTransaction(ATM atm, Transaction txn) {
        throw new IllegalStateException("No PIN entered");
    }

    @Override
    public void enterAmount(ATM atm) {
        throw new IllegalStateException("No PIN entered");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.setCurrentState(new IdleState());
        System.out.println("Card ejected");
    }
}
