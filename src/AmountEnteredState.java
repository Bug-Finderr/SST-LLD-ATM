public class AmountEnteredState implements IAtmState {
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
        int amount = atm.getPinEntryUI().enterAmount();
        Transaction txn = atm.getSession().getTransaction();
        if (txn == null) throw new IllegalStateException("No transaction selected");
        txn.amount = amount;
        
        if (txn.validate(atm)) {
            atm.setCurrentState(new TransactionCompletedState());
            txn.execute(atm);
            atm.ejectCard();
        } else {
            System.out.println("Invalid amount or insufficient balance");
            atm.setCurrentState(new PinEnteredState());
        }
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.setCurrentState(new IdleState());
        System.out.println("Card ejected");
    }
}
