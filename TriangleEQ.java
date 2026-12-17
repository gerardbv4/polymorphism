public class TriangleEQ extends Shape{
    private double b;
    private double h;

    public TriangleEQ(double base, double height){
        this.b = base;
        this.h = height;
    }

    @Override
    public double area(){
        return this.b * this.h * 0.5;
    }
}
