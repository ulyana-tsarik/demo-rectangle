public class DemoRectangle {
    static void main() {
        int square = getRectangleSquare(6, 5);
        System.out.println("Площадь равна " + square);
    }

    static int getRectangleSquare(int a, int b) {
        int square = a * b;
        return square;
    }
}
