import java.util.*;
public class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int a=sc.nextInt();
        System.out.println("Enter the second number:");
        int b=sc.nextInt();
        System.out.println("what operations do you want to perform");
        char ch=sc.next().charAt(0);
        int res=0;
        switch (ch) {
            case '+':
                res=a+b;
                System.out.println(res);
                break;
            case '-':
                res=a-b;
                System.out.println(res);
                break;
            case '*':
                res=a*b;
                System.out.println(res);
                break;
            case '/':
                res=a/b;
                System.out.println(res);
                break;
            case '%':
                res=a%b;
                System.out.println(res);
                break;
            default:
                System.out.println("Invalid opertion");
                break;
        }
    }
}
