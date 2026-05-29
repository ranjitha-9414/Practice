package Day2;

public class Pallindrome_Number {
    public static void main(String[] args) {
        int num=12345,res=0;
        int original=num;
        while(num>0){
            int digit=num%10;
            res=res*10+digit;
            num=num/10;
        }
        System.out.println(res);
        if(original==res){
            System.out.println("Pallindrome");
        }
        else{
            System.out.println("Not Pallindrome");
        }
    }
}
