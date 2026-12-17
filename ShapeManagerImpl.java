import java.util.Arrays;

public class ShapeManagerImpl implements ShapeManager{

    @Override
    public double sum(Shape[] shapes){
        double area = 0;
        for (Shape s : shapes)
            area += s.area();

        return area;
    }

    @Override
    public void sort(Shape[] shapes) {
        Arrays.sort(shapes);
    }

    @Override
    public void print(Shape[] shapes) {
        for (Shape s : shapes)
            System.out.println(s.getClass().getSimpleName() + ": " + s.area());
    }

}
