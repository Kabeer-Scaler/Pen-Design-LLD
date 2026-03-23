public class GelPenRefillStrategy implements RefillStrategy {
    @Override
    public void refill(Colour newColour) {
        System.out.println("Replacing gel pen refill with " + newColour + " refill.");
    }
}
