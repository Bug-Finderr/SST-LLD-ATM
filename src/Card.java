public class Card {
    private String cardNumber;
    private String expiry;
    private int pin;

    public Card(String cardNumber, String expiry, int pin) {
        this.cardNumber = cardNumber;
        this.expiry = expiry;
        this.pin = pin;
    }

    public String getCardNumber() { return cardNumber; }
    public String getExpiry() { return expiry; }
    public int getPin() { return pin; }
    public char getBankId() { return cardNumber.charAt(0); }
}
