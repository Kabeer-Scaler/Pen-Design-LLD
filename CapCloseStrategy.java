public class CapCloseStrategy implements CloseStrategy {
    @Override
    public void close() {
        System.out.println("Closing the pen by putting the cap back on.");
    }
}
