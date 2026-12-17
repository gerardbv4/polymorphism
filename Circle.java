public class Circle extends Shape {
    private double r;

    public Circle(double radio){
        this.r = radio;
    }

    @Override
    public double area(){
        return Math.PI * this.r * this.r;
    }
}
