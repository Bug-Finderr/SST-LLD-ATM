public class Printer implements IPrinter {
    @Override
    public void printReceipt(String content) {
        System.out.println("Receipt: " + content);
    }
}
