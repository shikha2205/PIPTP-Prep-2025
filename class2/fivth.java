import java.util.*;
public class fivth {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        f(n);
    }
    public static void f(int n){
        if(n==0){
            return;
        }
        f(n-1);
        System.out.print(n+" ");
        f(n-1);
    }
    
}
