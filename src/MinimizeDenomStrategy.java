import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

public class MinimizeDenomStrategy implements IWithdrawalStrategy {
    private static final Denomination[] DENOMS_DESC = Arrays.stream(Denomination.values())
                                                   .sorted((a, b) -> b.getValue() - a.getValue())
                                                   .toArray(Denomination[]::new);

    @Override
    public Map<Denomination, Integer> withdraw(int amount, Map<Denomination, Integer> availableCash) {
        Map<Denomination, Integer> result = new EnumMap<>(Denomination.class);
        int remaining = amount;

        for (Denomination d : DENOMS_DESC) {
            int count = Math.min(remaining / d.getValue(), availableCash.getOrDefault(d, 0));
            if (count > 0) {
                result.put(d, count);
                remaining -= count * d.getValue();
            }
        }

        if (remaining > 0) throw new IllegalStateException("Cannot dispense requested amount with available denominations");
        return result;
    }

    @Override
    public boolean canWithdraw(int amount, Map<Denomination, Integer> availableCash) {
        int remaining = amount;

        for (Denomination d : DENOMS_DESC) {
            int count = Math.min(remaining / d.getValue(), availableCash.getOrDefault(d, 0));
            remaining -= count * d.getValue();
        }

        return remaining == 0;
    }
}
