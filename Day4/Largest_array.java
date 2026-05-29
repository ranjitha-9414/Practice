package Day4;

public class Largest_array{
    public static void main(String[] args) {
        int arr[]={20,46,64,25,74,16};
        int largest=arr[0];
        for(int i:arr){
            if(i>largest){
                largest=i;
                i++;
            }
        }
        System.out.println("Largest element in the array is: " + largest);
    }
}