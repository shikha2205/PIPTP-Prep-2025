import java.util.*;
public class gcd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println(g(x,y));
        
    }
    public static int g(int x,int y){
        if(x==y){
            return x*y;
        }
        return g(x,(x+y)/2)+g((x+y)/2+1,y);
    }
    
}
