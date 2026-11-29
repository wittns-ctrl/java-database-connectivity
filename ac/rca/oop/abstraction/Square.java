package ac.rca.oop.abstraction;

public class Square extends Shape{
    private int side;
    public Square(){};
    public Square(int side){
        this.side = side;
    }

    @Override
    public double area() {
        return side*side;
    }

    public int getSide() {
        return side;
    }

    public void setSide(int side) {
        this.side = side;
    }
}
