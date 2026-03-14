// single inheritance with multiple levels in java (multilevel inheritance)
class shape {
    public void area() {
        System.out.println("displays area");
    }
}

class triangle extends shape {
    int b;
    int h;

    public void area(int b, int h) {
        System.out.println("the area of the triangle is "+0.5 * b * h);
    }
}

class circle extends triangle {
    int r;
    public void area(int r) {
        System.out.println("the area of the circle is "+3.14 * r * r);
    }
}

public class multilevelinheritance {
    public static void main(String[] args) {
        circle tr = new circle();
        int b = 7;
        int h = 6;
        tr.area(b, h); // Call the area method without arguments
        int r = 2;
        tr.area(r);
    }
}

