import java.util.Map;

public interface IWithdrawalStrategy {
    Map<Denomination, Integer> withdraw(int amount, Map<Denomination, Integer> availableCash);
    boolean canWithdraw(int amount, Map<Denomination, Integer> availableCash);
}
