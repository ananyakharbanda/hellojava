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
        
    public void setHeight(double height) {
        this.height = height;
    }
    
    public void setWidth(double width) {
        // when you do this, square inherits this method too
        // height and width could become different
        // breaks design, fix by overriding
        this.width = width;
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
    
    @Override
    public void setHeight(double height) {
        // but when we declare Rectangle r = new Square(5); for example
        // it would change both height and width even though it is a rectangle
        // hence it violates Liskov substitution principle
        this.height = height;
        this.width = width;
    }
    
    @Override
    public void setWidth(double width) {
        this.width = width;
        this.height = width;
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
