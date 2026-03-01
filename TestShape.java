package No2;

public class TestShape {
    public static void main(String[] args) {
        Circle c = new Circle(5.5, "blue", false);
        System.out.println(c.toString());
        System.out.println("Area: " + c.getArea());

        Rectangle r = new Rectangle(2.0, 4.0, "yellow", true);
        System.out.println(r.toString());

        Square s = new Square(5.0, "pink", true);
        System.out.println(s.toString());
        
        s.setWidth(10.0); 
        System.out.println("Setelah setWidth(10): " + s.toString());
    }
}