package Day3;
import java.util.*;
public class prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        prime_Check(n);
    }
    static void prime_Check(int n){
        boolean isprime=true;
        if(n<=1){
            System.out.println("It is neither a prime nor composite.");
        }
        else{
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                    isprime=false;
                    break;
                }
                
            }
            if(isprime){
                System.out.println("It is a Prime");
            }
            else{
                System.out.println("Its not a prime");
            }
        }
        
    }
}
