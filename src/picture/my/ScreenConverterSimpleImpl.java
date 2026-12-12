
package picture.my;

public class ScreenConverterSimpleImpl implements ScreenConverter {

    private int xOffset;
    private int yOffset;
    private double scaleCoefficient;

    private static final double MANUAL_SCALE = 1.0;

    public ScreenConverterSimpleImpl(int screenWidth, int screenHeight,
                                     double worldWidth, double worldHeight) {

        scaleCoefficient = Math.min(
                screenWidth / worldWidth,
                screenHeight / worldHeight
        ) * MANUAL_SCALE;

        xOffset = (int) ((screenWidth - worldWidth * scaleCoefficient) / 2);
        yOffset = (int) ((screenHeight - worldHeight * scaleCoefficient) / 2);
    }

    @Override
    public int x(double v) {
        return xOffset + d(v);
    }

    @Override
    public int y(double v) {
        return yOffset + d(v);
    }

    @Override
    public int d(double v) {
        return (int) (v * scaleCoefficient);
    }
}
