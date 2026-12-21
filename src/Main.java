import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);
        while (true) {
            if (console.hasNextFloat()) {
                float x = console.nextFloat();

                if (console.hasNextFloat()) {
                    float y = console.nextFloat();
                    if (Math.abs(x) > 10 || Math.abs(y) > 10) {
                        System.out.println("Дюже не те числа вы ввели. x и y должны быть больше - 10, но меньше 10");
                        continue;
                    }
                    System.out.println(getColor(x, y));
                    break;
                }
            }
            if (console.hasNext()) {
                System.out.println("Введите 2 числа");
                console.next();
            }
        }
    }
    enum SimpleColor {
        WHITE, GRAY, YELLOW, ORANGE, BLUE, GREEN
    }
    public static SimpleColor getColor(double x, double y) {
        boolean booleanRightOfParabola = isRightOfParabola(-5, 4, -0.5, x, y);
        boolean booleanInsideCircle = isInsideCircle(-1, -2, 6, x, y);
        boolean booleanInsideParabola = isAboveParabola(-1, 1, -1, x, y);
        boolean booleanAboveLine = isAboveLine(0, -1.5, 0.5, x, y);
        boolean booleanInsideRectangleUpper = isInsideRectangle(3, -2, 7, 3, x, y);
        boolean booleanInsideRectangleLower = isInsideRectangle(4, -4, 9, -1, x, y);
        if (booleanRightOfParabola) {
            return SimpleColor.GRAY;
        }
        if (booleanInsideCircle) {
            if (booleanInsideParabola) {
                if (booleanAboveLine) {
                    return SimpleColor.GREEN;
                }
                return SimpleColor.ORANGE;
            }
            if (booleanInsideRectangleUpper) {
                if (booleanAboveLine) {
                    return SimpleColor.GREEN;
                }
                return SimpleColor.YELLOW;
            }
            if (x > 0 && booleanAboveLine) {
                if (booleanInsideRectangleLower) {
                    return SimpleColor.GRAY;
                }
                return SimpleColor.WHITE;
            }
            return SimpleColor.YELLOW;
        }
        if (booleanInsideRectangleLower) {
            return SimpleColor.YELLOW;
        }
        if (booleanInsideRectangleUpper) {
            if (booleanAboveLine) {
                return SimpleColor.BLUE;
            }
            return SimpleColor.ORANGE;
        }
        if (booleanAboveLine) {
            if (x > 0 || booleanInsideParabola) {
                return SimpleColor.GRAY;
            }
            return SimpleColor.ORANGE;
        }
        return SimpleColor.GREEN;
    }
    public static boolean isRightOfParabola(double x0, double y0, double a,
                                            double x, double y) {
        return (x <= a * Math.pow(y - y0, 2) + x0);
    }
    public static boolean isAboveParabola(double x0, double y0, double a,
                                          double x, double y) {
        return (y <= a * Math.pow(x - x0, 2) +  y0);
    }
    public static boolean isInsideCircle(double x0, double y0, double r,
                                         double x, double y) {
        return Math.pow(x - x0, 2) + Math.pow(y - y0, 2) <= r * r;
    }
    public static boolean isAboveLine(double x0, double y0, double a,
                                      double x, double y) {
        return (y <= a * (x - x0) + y0);
    }
    public static boolean isInsideRectangle(double x1, double y1, double x2, double y2,
                                            double x, double y) {
        return x >= x1 && x <= x2 && y >= y1 && y <= y2;
    }
}