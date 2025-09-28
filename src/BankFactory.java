public class BankFactory {
    private BankFactory() {}
    
    public static IBank getBank(char bankId) {
        // for simplicity, let's assume:
        if (bankId == '1') return new SBI();
        else if (bankId == '2') return new HDFC();
        else if (bankId == '3') return new ICICI();
        else throw new IllegalArgumentException("Unsupported card type");
    }
}
