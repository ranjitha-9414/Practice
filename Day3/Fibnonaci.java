package Day3;
import java.util.*;;
public class Fibnonaci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        fibonacci(n);
    }
    static void fibonacci(int n){
        int a=0,b=1,c=0;
        if(n<=0){
            System.out.println("Invalid number");
        }
        else{
            System.out.print("Fibonacci numbers for "+ n +" are "+b+" ");
            for(int i=1;i<=n;i++){
                
                
                    c=a+b;
                    
                    a=b;
                    b=c;
                   System.out.print(c +" ");                     
            }
        }
    }  
}
