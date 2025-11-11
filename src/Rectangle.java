public class Rectangle {
    int length;
    float width;


    public Rectangle(int length, float width) {
        this.length = length;
        this.width = width;
    }


    public float calculateArea() {
        return length * width;
    }


    public void display() {

        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());
    }


}
