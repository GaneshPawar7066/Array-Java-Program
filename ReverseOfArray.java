import java.util.Scanner;
public class ReverseOfArray {

   static Scanner sc = new Scanner(System.in);

   private static void reverseArray(int[] arr){
        System.out.println("Array element in reverse order : ");
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
   }

   private static void printOdd(int[] arr){

        System.out.println("\nodd element in the array : ");
        int oddCount = 0;
        for(int x : arr){
            if(x % 2 != 0){
                System.out.print(x+" ");
                oddCount++;
            }
        }
      System.out.println("\nodd number in the array : "+oddCount);

      reverseArray(arr);

   }

   private static void printEven(int[] arr){
    System.out.println("\nEven element in the array : ");
    int evenCount = 0;
       for(int x : arr){
            if(x % 2 == 0){
                System.out.print(x+" ");
                evenCount++;
            }
       }
       System.out.println("\neven number in the array : "+evenCount);
       
       printOdd(arr);

   }

   private static void printArrayElement(int[] arr){
        System.out.println("array element are : ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

        printEven(arr);

   }

    private static void accept(int[] arr){
        System.out.println("enter "+arr.length+" element in the array :");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }

        printArrayElement(arr);

    }

    public static void main(String args[]){ //entry point 
        System.out.println("how many element you want to print in array : ");
        int no = sc.nextInt();

        int[] arr = new int[no];

        accept(arr);

    }
}
