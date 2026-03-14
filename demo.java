// import java.util.*;
public class demo {
    public static int sum(int x, int y){
        return x + y;
    }
    public static void something(int x, int y){
        System.out.println(x*y);
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 8;
        System.out.println(sum(a,b));
        something(a,b);
        for(int i = 1; i<10; i++){
            System.out.println("the value of i is "+i);
        }


        int index = 0;
        String st = "ayush";
        int len = st.length();
        for(int i = 0; i<len; i++){
            System.out.println(st.charAt(i)+index);
            index++;
        }
    }
}
