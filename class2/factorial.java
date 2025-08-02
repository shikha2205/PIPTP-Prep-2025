import java.util.*;
public class factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(factorial(n));
        
    }
    public static int factorial(int n){
        if(n<=1){
            return n;
        }
        else if( n%2==0){
            return n+factorial(n/2);
        }
        return factorial((n+1)/2)+factorial((n-1)/2);
    }
    
}
