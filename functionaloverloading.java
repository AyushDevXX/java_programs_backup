class student{
    String name;
    int age;

    public void getinfo(String name){
        System.out.println("the name is "+name);
    }

    public void getinfo(String name, int age){
        System.out.println("the name is "+name+" and the age is "+age);
    }

    public void getinfo(int age){
        System.out.println("the age is "+age);
    }
}
public class functionaloverloading {
    public static void main(String[] args) {
        student st = new student();
        st.name = "ayush";
        st.age = 34;
        st.getinfo(st.name , st.age);
        st.getinfo(st.name);
        st.getinfo(st.age);
    }
}
