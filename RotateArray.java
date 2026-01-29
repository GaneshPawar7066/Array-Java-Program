import java.util.Scanner;
public class RotateArray {
    static Scanner sc = new Scanner(System.in); 

    private static void printArrayElement(int[] arr){
        System.out.println("Resulted rotated array : ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    private static void rotateArray(int[] arr){  //1 2 3 4 
        int first = arr[0];
        for(int i=0;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=first;

        //printing the array element 
       printArrayElement(arr);
    }
    private static void accept(int[] arr){
        System.out.println("Enter the element in the array : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        rotateArray(arr);
    }
    public static void main(String args[]){
        System.out.println("Enter the size of the array : ");
        int no = sc.nextInt();
        int[] arr = new int[no];

        accept(arr);
    }
}
