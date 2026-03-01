package No1;

public class Cylinder extends Circle { // Save as "Cylinder.java"
    private double height; // private variable

    // Constructor with default color, radius and height
    public Cylinder() {
        super(); // call superclass no-arg constructor Circle()
        this.height = 1.0;
    }

    // Constructor with default radius, color but given height
    public Cylinder(double height) {
        super(); // call superclass no-arg constructor Circle()
        this.height = height;
    }

    // Constructor with default color, but given radius, height
    public Cylinder(double radius, double height) {
        super(radius); // call superclass constructor Circle(radius)
        this.height = height;
    }

    // A public method for retrieving the height
    public double getHeight() {
        return height;
    }

    /**
     * Overriding method getArea() untuk menghitung LUAS PERMUKAAN tabung.
     * Rumus: (2 * PI * radius * height) + (2 * base area)
     */
    @Override
    public double getArea() {
        // super.getArea() memanggil luas lingkaran dari class Circle 
        return (2 * Math.PI * getRadius() * height) + (2 * super.getArea());
    }

    /**
     * Perbaikan method getVolume().
     * Menggunakan super.getArea() agar tetap menghitung (luas alas * tinggi),
     * karena getArea() di class ini sudah berubah menjadi luas permukaan.
     */
    public double getVolume() {
        return super.getArea() * height; 
    }

    /**
     * Overriding method toString() untuk menampilkan deskripsi subclass.
     */
    @Override
    public String toString() {
        return "Cylinder: subclass of " + super.toString() + " height=" + height;
    }
}