public class BallPen extends Pen {

    public BallPen(Colour colour, StartStrategy startStrategy, CloseStrategy closeStrategy) {
        super(
                colour,
                new BallPenWritingStrategy(),
                new BallPenRefillStrategy(),
                startStrategy,
                closeStrategy
        );
    }

    @Override
    public PenType getType() {
        return PenType.BALL;
    }
}