public class InkPenRefillStrategy implements RefillStrategy {
    @Override
    public void refill(Colour newColour) {
        System.out.println("Refilling ink pen reservoir with " + newColour + " ink.");
    }
}
