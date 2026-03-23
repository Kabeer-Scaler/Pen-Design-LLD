public abstract class Pen {
    protected Colour colour;

    private final WritingStrategy writingStrategy;
    private final RefillStrategy refillStrategy;
    private final StartStrategy startStrategy;
    private final CloseStrategy closeStrategy;

    public Pen(Colour colour,
               WritingStrategy writingStrategy,
               RefillStrategy refillStrategy,
               StartStrategy startStrategy,
               CloseStrategy closeStrategy) {
        this.colour = colour;
        this.writingStrategy = writingStrategy;
        this.refillStrategy = refillStrategy;
        this.startStrategy = startStrategy;
        this.closeStrategy = closeStrategy;
    }

    public void start() {
        startStrategy.start();
    }

    public void write() {
        writingStrategy.write(colour);
    }

    public void refill(Colour newColour) {
        refillStrategy.refill(newColour);
        this.colour = newColour;
        System.out.println("Pen colour changed to " + this.colour + ".");
    }

    public void close() {
        closeStrategy.close();
    }

    public Colour getColour() {
        return colour;
    }

    public abstract PenType getType();
}
