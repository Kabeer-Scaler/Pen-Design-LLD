public class ClickStartStrategy implements StartStrategy {
    @Override
    public void start() {
        System.out.println("Clicking the pen to expose the tip.");
    }
}
