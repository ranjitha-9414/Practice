package Day3;
import java.util.*;


public class Largest_3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        Largest(a,b,c);
    }
    static void Largest(int a,int b,int c){
        int largest=(a>b && a>c)?a:((b>a && b>c)?b:c);
        System.out.println("Largest number is "+ largest);
    }
}
