import java.util.Scanner;
public class PrintSecondMax{
    static Scanner sc = new Scanner(System.in);

    private static void printSecondMax(int[] arr){ // 10,50,20,40 
        int max = arr[0]; // 1
        int secondMax = Integer.MIN_VALUE; // 0 

        for(int i = 0;i<arr.length;i++){
            if(arr[i]>max){ // 10>10 50>10 20>50 40>50
                secondMax=max; // 10    
                max=arr[i]; //  50
            }
            else if(arr[i]>secondMax && arr[i] != max){ //10>0 && 10!=10 20>10&&20!=50 40>20&&40!=50
                secondMax=arr[i];//20 40
            }
        }
        System.out.println("Max eleent in the array : "+max);
        System.out.println("Second Max element in the array :"+secondMax);
    }

    public static void main(String args[]){
        int[] arr={10,50,20,40};

        printSecondMax(arr);
    }
}