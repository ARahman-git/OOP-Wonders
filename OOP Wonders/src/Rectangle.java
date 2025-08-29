public class Rectangle {
    private double lenght;
    private double width;

    public  Rectangle(){
        this.lenght = 0;
        this.width = 0;

    }

    public Rectangle(double lenght, double width){
        this.lenght = lenght;
        this.width = width;
    }
    public Rectangle(double side){
        this.lenght = side;
        this.width = side;
    }

    public void setLenght(double lenght){
        this.lenght = lenght;
    }
    public void setWidth(double width){
        this.width = width;

    }

    public double getLenght(){
        return lenght;
    }

    public double getWidth(){
        return width;
    }

    public double getArea(){
        return lenght*width;
    }
}
