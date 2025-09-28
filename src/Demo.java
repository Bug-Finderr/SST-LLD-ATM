import java.util.Map;

public class Demo {
    public static void main(String[] args) {
        ATM atm = new ATM(new Printer(), new MinimizeDenomStrategy(), new ButtonUI());

        atm.getDispenser().setCashInventory(Map.of(
            Denomination.HUNDRED, 20,
            Denomination.TWO_HUNDRED, 10,
            Denomination.FIVE_HUNDRED, 10,
            Denomination.TWO_THOUSAND, 5
        ));

        // above parts to be done by admin

        Card card = new Card("1234-5678-9012-3456", "12/25", 1234);

        atm.insertCard(card);
        atm.enterPin(); // 1234
        atm.selectTransaction(new WithdrawalTransaction(card));
        atm.enterAmount();
        atm.ejectCard();
    }
}
