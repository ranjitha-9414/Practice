package Day2;

public class Reverse_Number {
    public static void main(String[] args) {
        int num = 12345,res=0;
        while (num >0) {
            int digit=num%10;
            res=res*10+digit;
            num=num/10;
        }
        System.out.println(res);
    }
}
