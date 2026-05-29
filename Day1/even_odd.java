public class even_odd {
    public static void main(String[] args) {
        int[] arr={-1,1,2,3,4,5,6};
        for(int i:arr){
            if(i<1){
                System.out.println("neither a even or odd ");
            }
            else if(i%2==0){
                System.out.println("even "+ i);
            }
            else{
                System.out.println("odd "+ i);
            }
            i++;
        }
    }
}
