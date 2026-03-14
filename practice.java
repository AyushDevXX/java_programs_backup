public class practice {
    public static void print_values(int a){
        if(a==0){
            return;
        }
        else{
            System.out.println(a);
            print_values(a-1);
        }
    }
    public static void main(String[] args) {
        int num = 10;
        print_values(num);
    }
    
}
