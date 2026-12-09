public class Circle extends Shape {
    //1.Define private attribute
    private double radius;
    //2.Create constructure
    public Circle(double radius){
        if(radius <= 0){
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.radius = radius;
    }
    //3.Override abstract method
    @Override
    public double calculateArea(){
        return Math.PI * radius * radius;
    }
}
