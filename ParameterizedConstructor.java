// Parameterized constructor in Java
class baccha {
    String naam;
    int umar;
    // Making a constructor
    // the constructor name should be as same as the class name. 
    baccha(String naam, int umar) {
        this.naam = naam;
        this.umar = umar;
    }

    public void print_info() {
        System.out.println("the name is "+this.naam);
        System.out.println("the age is "+this.umar);
    }
}

public class ParameterizedConstructor {
    public static void main(String[] args) {
        baccha s1 = new baccha("ayush", 20);
        s1.print_info(); // Added a semicolon here
    }
}
