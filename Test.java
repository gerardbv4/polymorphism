
public static void main(String[] args) {
    Shape[] v = new Shape[4];

    v[0] = new Rectangle(5, 3);
    v[1] = new Circle(5);
    v[2] = new Square(5);
    v[3] = new Circle(120);

    double res = sum(v);

    System.out.println("sum: " + res);

    print(v);

    sort(v);

    print(v);
}
/*
public class Test {

    private static final ShapeManager manager = new ShapeManagerImpl();

    public static double sum(Shape[] v) {
        return manager.sum(v);
    }

    public static void sort(Shape[] v) {
        manager.sort(v);
    }

    public static void print(Shape[] v) {
        manager.print(v);
    }

    public static void main(String[] args) {
        Shape[] v = new Shape[4];

        v[0] = new Rectangle(5, 3);
        v[1] = new Circle(5);
        v[2] = new Square(5);
        v[3] = new Circle(120);

        double res = sum(v);

        System.out.println("sum: " + res);

        print(v);

        sort(v);

        print(v);
    }
}
 */
