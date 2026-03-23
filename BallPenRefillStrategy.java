public class BallPenRefillStrategy implements RefillStrategy {
    @Override
    public void refill(Colour newColour) {
        System.out.println("Replacing ball pen refill with " + newColour + " refill.");
    }
}
