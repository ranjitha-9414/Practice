package Day2;
import java.util.Scanner;
public class Multiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number to be multiplied:");
        int num=sc.nextInt();
        int res=0;
        for(int i=1;i<=10;i++){
            res=num*i;
            System.out.println(num + " *" + i + " = " + res);
        }
    }
}
