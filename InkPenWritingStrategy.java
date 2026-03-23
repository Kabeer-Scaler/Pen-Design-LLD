public class InkPenWritingStrategy implements WritingStrategy {
    @Override
    public void write(Colour colour) {
        System.out.println("Ink pen writes elegantly with flowing liquid " + colour + " ink.");
    }
}
