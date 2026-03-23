public class GelPen extends Pen {

    public GelPen(Colour colour, StartStrategy startStrategy, CloseStrategy closeStrategy) {
        super(
                colour,
                new GelPenWritingStrategy(),
                new GelPenRefillStrategy(),
                startStrategy,
                closeStrategy
        );
    }

    @Override
    public PenType getType() {
        return PenType.GEL;
    }
}