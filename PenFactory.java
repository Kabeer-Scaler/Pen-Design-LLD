public class PenFactory {

    private PenFactory() {
    }

    public static Pen createPen(PenType type, Colour colour, PenMode mode) {
        StartStrategy startStrategy;
        CloseStrategy closeStrategy;

        if (mode == PenMode.WITH_CAP) {
            startStrategy = new CapStartStrategy();
            closeStrategy = new CapCloseStrategy();
        } else {
            startStrategy = new ClickStartStrategy();
            closeStrategy = new ClickCloseStrategy();
        }

        switch (type) {
            case BALL:
                return new BallPen(colour, startStrategy, closeStrategy);
            case GEL:
                return new GelPen(colour, startStrategy, closeStrategy);
            case INK:
                return new InkPen(colour, startStrategy, closeStrategy);
            default:
                throw new IllegalArgumentException("Unsupported pen type: " + type);
        }
    }
}
