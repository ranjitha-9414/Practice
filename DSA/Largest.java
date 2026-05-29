package DSA;

public class Largest {
    public static void main(String[] args) {
        int arr[]={4,7,1,9};
        int largest=arr[0];
        for(int i:arr){
            if(i>largest){
                largest=i;
            }
            i++;
        }
        System.out.println("Largest: "+largest);
    }
}
