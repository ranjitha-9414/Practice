package Day3;
import java.util.*;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int res=fact(n);
        if(res<0){
            System.out.println("Factorial can not be applied for negative numbers");
        }
        else{
             System.out.println("Factorial of "+ n+ " is: "+ fact(n));
        }
    }
    static int fact(int n){
        if (n<0) {
            
            return -1;
        }
        else if(n==1 || n==0){
            return 1;
        }
        else{
            return n*fact(n-1);
        }
    }
}
