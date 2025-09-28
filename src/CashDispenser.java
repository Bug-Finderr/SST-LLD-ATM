import java.util.EnumMap;
import java.util.Map;

public class CashDispenser {
    private Map<Denomination, Integer> cashInventory = new EnumMap<>(Denomination.class);

    public void setCashInventory(Map<Denomination, Integer> initial) {
        this.cashInventory.putAll(initial);
    }

    public Map<Denomination, Integer> getCashInventory() { return new EnumMap<>(cashInventory); }

    public void dispense(Map<Denomination, Integer> toDispense) {
        StringBuilder log = new StringBuilder("Dispensing cash: ");
        
        for (Map.Entry<Denomination, Integer> e : toDispense.entrySet()) {
            Denomination denom = e.getKey();
            int count = e.getValue();
            int curCount = cashInventory.getOrDefault(denom, 0);
            if (count > curCount) throw new IllegalStateException("Insufficient " + denom + " notes");
            cashInventory.put(denom, curCount - count);
            log.append(' ').append(count).append('x').append(denom.getValue()).append(',');
        }
        
        if (log.charAt(log.length() - 1) == ',') log.setLength(log.length() - 1);
        if (log.toString().equals("Dispensing cash: ")) log.append(" none");
        System.out.println(log.toString());
    }
}
