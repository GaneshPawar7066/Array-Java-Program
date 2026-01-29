public class PrintMaxMin{
    public static void main(String args[]){
        int arr[] = {1,4,3,5,2};
        int max = arr[0];
        int min = arr[0];
        System.out.println("array elements are :");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
            if(arr[i]>max){ //1>1 1>4 3>4 5>4 2>5
                max = arr[i];//4 5 
            }
            if(arr[i]<min){
                min = arr[i];
            }
        }//end of the for loop 
        System.out.println("\nmax element in the array : "+max);
        System.out.println("min element in the array : "+min);
    }
}