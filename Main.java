public class Main {
    public static void main(String[] args) {
        Pen ballCapPen = PenFactory.createPen(PenType.BALL, Colour.BLUE, PenMode.WITH_CAP);
        Pen gelClickPen = PenFactory.createPen(PenType.GEL, Colour.BLACK, PenMode.WITHOUT_CAP);
        Pen inkCapPen = PenFactory.createPen(PenType.INK, Colour.RED, PenMode.WITH_CAP);

        System.out.println("---- Ball Cap Pen ----");
        ballCapPen.start();
        ballCapPen.write();
        ballCapPen.refill(Colour.GREEN);
        ballCapPen.write();
        ballCapPen.close();

        System.out.println();

        System.out.println("---- Gel Click Pen ----");
        gelClickPen.start();
        gelClickPen.write();
        gelClickPen.refill(Colour.BLUE);
        gelClickPen.write();
        gelClickPen.close();

        System.out.println();

        System.out.println("---- Ink Cap Pen ----");
        inkCapPen.start();
        inkCapPen.write();
        inkCapPen.refill(Colour.BLACK);
        inkCapPen.write();
        inkCapPen.close();
    }
}
