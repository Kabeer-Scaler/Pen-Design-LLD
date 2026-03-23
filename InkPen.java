public class InkPen extends Pen {

    public InkPen(Colour colour, StartStrategy startStrategy, CloseStrategy closeStrategy) {
        super(
                colour,
                new InkPenWritingStrategy(),
                new InkPenRefillStrategy(),
                startStrategy,
                closeStrategy
        );
    }

    @Override
    public PenType getType() {
        return PenType.INK;
    }
}
