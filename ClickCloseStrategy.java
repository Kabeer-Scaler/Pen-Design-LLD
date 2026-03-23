public class ClickCloseStrategy implements CloseStrategy {
    @Override
    public void close() {
        System.out.println("Clicking the pen again to retract the tip.");
    }
}
