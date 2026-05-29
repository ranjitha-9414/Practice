package DSA;

public class Smallest {
    public static void main(String[] args) {
        int arr[]={1,3,5,7,76,9,};
        int smallest=arr[0];
        for(int i:arr){
            if(i<smallest){
                smallest=i;
            }
        }
        System.out.println("Smallest Element in an array is: "+smallest);
    }
}
