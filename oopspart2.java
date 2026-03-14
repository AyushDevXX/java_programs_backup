class student{
    String name = "ayush";
    int age = 20;

    public void getinfo(){
        System.out.println(this.name +"  "+this.age);
    }
}
public class oopspart2 {
    public static void main(String[] args) {
        student obj = new student();
        // obj.name = "kailash";
        // obj.age = 22;
        obj.getinfo();
    }
    
}
