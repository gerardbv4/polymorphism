public class Rectangle extends Shape {
    private double l1;
    private double l2;

    public Rectangle(double lado1, double lado2){
        this.l1 = lado1;
        this.l2 = lado2;
    }

    @Override
    public double area(){
        return this.l1 * this.l2;
    }

}
