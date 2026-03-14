class employee{
    public String name;
    public int age;

    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
}
public class oops {
    public static void main(String[] args){
        employee obj = new employee();
        obj.name = "ayush";
        obj.age = 10;
        obj.printInfo();
    }
}
