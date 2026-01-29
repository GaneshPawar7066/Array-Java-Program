import java.util.Scanner;
public class CopyArray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("how many element you want to print in array 1 : ");
        int no = sc.nextInt();
        int[] arr1 = new int[no]; 
        
        System.out.println("enter element in the array 1 : ");
        for(int i=0;i<arr1.length;i++){
            arr1[i]=sc.nextInt();
        }
        
        int[] arr2 = new int[arr1.length];
        for(int i=0;i<arr1.length;i++){
            arr2[i] = arr1[i];
        }

        //print array 1 
        System.out.println("\narra 1 element : ");
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }

        System.out.println("\nArray 2 element : ");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }
    }
}
