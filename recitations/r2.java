class Rectangle {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public double getArea() {
        return this.width * this.height;
    }
    
    @Override
    public String toString() {  
        return "Width: " + this.width + " Height: " + this.height;
    }
}

class Square extends Rectangle {
    public Square(double length) {
        super(length, length);
    }
    
    @Override
    public String toString() {
        return "Square " + super.toString(); 
        // can use super the same way this use this, but super can 
        // only be used to reference or call public fields, this is our abstraction barrier
    }
}
    
    
class TestShape {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(3, 4);
        r.getArea();
        System.out.println(r);

        Square s = new Square(5);   
        s.getArea();
        System.out.println(s);
    }
}
