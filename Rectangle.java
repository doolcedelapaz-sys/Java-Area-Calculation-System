public class Rectangle  extends Shape {
    //1.Define private attributes
    private double width;
    private double height;

    //2. Create constructure
    public Rectangle(double width, double height){
        if (width <= 0 || height <= 0){
            throw new IllegalArgumentException(
                    "Dimensions must be positive"
            );
        }
        this.width = width;
        this.height = height;
    }

    //3. Override abstract method
    @Override
    public double calculateArea(){
        return width * height;
    }
}
