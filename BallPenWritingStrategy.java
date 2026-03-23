public class BallPenWritingStrategy implements WritingStrategy {
    @Override
    public void write(Colour colour) {
        System.out.println("Ball pen writes smoothly with controlled oil-based " + colour + " ink.");
    }
}
