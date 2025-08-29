public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(5.9, 6);
        Rectangle rectangle2 = new Rectangle();

        rectangle2.setLenght(5);
        rectangle2.setWidth(1);

        System.out.println("Area of the rectangle " + rectangle.getArea());
        System.out.println("Area of the rectangle " + rectangle2.getArea());
    }
}
