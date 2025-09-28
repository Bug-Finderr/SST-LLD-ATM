import java.util.Map;

public class ATM {
    private IAtmState state = new IdleState();
    private final CashDispenser dispenser = new CashDispenser();
    private final IPinEntryUI pinEntryUI;
    private final IPrinter printer;
    private final IWithdrawalStrategy strategy;
    private ATMSession session;

    public ATM(IPrinter p, IWithdrawalStrategy s, IPinEntryUI ui) {
        this.printer = p;
        this.strategy = s;
        this.pinEntryUI = ui;
    }
    
    public void insertCard(Card c) {
        this.session = new ATMSession(c);
        state.insertCard(this, c);
    }

    public void enterPin() {
        state.enterPin(this, pinEntryUI.enterPin());
    }

    public void selectTransaction(Transaction t) {
        state.selectTransaction(this, t);
    }

    public void enterAmount() {
        state.enterAmount(this);
    }

    public void ejectCard() {
        state.ejectCard(this);
        this.session = null;
    }

    public void setCurrentState(IAtmState s) {
        this.state = s;
    }

    public void setTransaction(Transaction t) {
        if (this.session == null) throw new IllegalStateException("No active session");
        this.session.setTransaction(t);
    }

    public void dispenseCash(Map<Denomination, Integer> cash) {
        dispenser.dispense(cash);
    }

    // getters
    public CashDispenser getDispenser() { return this.dispenser; }
    public Map<Denomination, Integer> getCashInventory() { return this.dispenser.getCashInventory(); }
    public IPinEntryUI getPinEntryUI() { return this.pinEntryUI; }
    public IPrinter getPrinter() { return this.printer; }
    public IWithdrawalStrategy getStrategy() { return this.strategy; }
    public ATMSession getSession() { return this.session; }
}