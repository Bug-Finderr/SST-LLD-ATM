import java.util.Scanner;

public class TouchUI implements IPinEntryUI {
    private final Scanner s = new Scanner(System.in);

    @Override
    public int enterPin() {
        System.out.print("Please enter your PIN: ");
        return s.nextInt();
    }

    @Override
    public int enterAmount() {
        System.out.print("Please enter the amount: ");
        return s.nextInt();
    }

}
