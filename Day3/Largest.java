package Day3;

import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        largest(a,b,c);
    }
    static void largest(int a,int b,int c){
        if(a>=b && a>=c){
            System.out.println("Largest number is "+a);
        }
        else if(b>=a && b>=c){
            System.out.println("Largest number is "+b);
        }
        else{
            System.out.println("Largest number is "+c);
        }
    }
}
