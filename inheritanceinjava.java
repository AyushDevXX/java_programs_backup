// inheritance concept in java
class shape{
  String color;

  public void info(){
  System.out.println("the colour is"+" "+this.color);
  }
}

class triangle extends shape{
  // this class will take all the properties of class shape.(this is an example of sinngle inheritance)
}


public class inheritanceinjava {
  public static void main(String[] args) {
    // System.out.println("Hello world!")
    triangle tr = new triangle();
    tr.color = "black";
    tr.info();
  }
}
