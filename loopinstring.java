// import java.util.*;
public class loopinstring {
    public static void main(String[] args) {
        
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter the string : ");
        // String st = sc.nextLine();
        // System.out.println("the length of the string is "+ st.length());
        
        // java program to print the index of a string.
        int index = 0;
        String st = "ayush";
        int len = st.length();
        for(int i = 0; i<len; i++){
            System.out.println(st.charAt(i)+" "+index);
            // System.out.println(" the index is "+ index);
            index++;
        }
    }
}
