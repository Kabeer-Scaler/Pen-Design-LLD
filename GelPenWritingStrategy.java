public class GelPenWritingStrategy implements WritingStrategy {
    @Override
    public void write(Colour colour) {
        System.out.println("Gel pen writes vividly with smooth gel-based " + colour + " ink.");
    }
}
