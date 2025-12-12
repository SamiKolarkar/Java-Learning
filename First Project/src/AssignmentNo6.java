class Shape {
    public Shape() {}
    String name;
    public String getName() {
        return this.name;
    }
}

interface Area {
    public abstract double getArea();
}

interface Volume {
    public abstract double getVolume();
}

class Circle extends Shape implements Area {
    double r;
    public Circle(double r,String name) {
        this.r=r;
        this.name=name;
    }
    public double getArea() {
        return Math.PI*r*r;
    }
}

class Square extends Shape implements Area {
    double s;
    public Square(String name, double s) {
        this.name = name;
        this.s = s;
    }
    public double getArea() {
        return s*s;
    }
}

class Cylinder extends Circle implements Volume {
    double height;
    public Cylinder(double r, String name, double height) {
        super(r, name);
        this.height = height;
    }
    public double getVolume() {
        return Math.PI*r*r*height;
    }
}

class Sphere extends Circle implements Volume {
    public Sphere(double r, String name) {
        super(r, name);
    }
    public double getVolume() {
        return (double)4/3*Math.PI*r*r*r;
    }
}

class Cube extends Square implements Volume {
    public Cube(String name, double s) {
        super(name, s);
    }
    public double getVolume() {
        return s*s*s;
    }
}

class Glome extends Sphere implements Volume {
    public Glome(double r, String name) {
        super(r, name);
    }
    public double getVolume() {
        return 0.5*Math.PI*Math.PI*r*r*r*r;
    }
}

public class AssignmentNo6 {
    public static void main(String[] args) {
        Circle c1=new Circle(45,"Circle");
        System.out.println(">Area of Circle:"+c1.getArea());
        Square s1=new Square("Square",10);
        System.out.println(">Area of Square:"+s1.getArea());
        Cylinder cy1=new Cylinder(10,"Cylinder",50);
        System.out.println(">Volume of Cylinder:"+cy1.getVolume());
        Sphere sp1=new Sphere(25.5,"Sphere");
        System.out.println(">Volume of Sphere:"+sp1.getVolume());
        Cube cb1=new Cube("Cube",15);
        System.out.println(">Volume of Cube:"+cb1.getVolume());
        Glome g1=new Glome(12.6,"Glome");
        System.out.println(">Volume of Glome:"+g1.getVolume());
    }
}
