import java.util.Scanner;
public class MergeTwoArray {

    static Scanner sc = new Scanner(System.in);

    private static void printResultArray(int[] resultArr){
        System.out.println("Merge Array Element :");
        for(int i=0;i<resultArr.length;i++){
            System.out.print(resultArr[i]+" ");
        }
    }

    private static void mergeTwoArray(int[] arr, int[] arr2){
        int[] resultArr = new int[arr.length+arr2.length];
        int index=0;
        for(int x : arr) resultArr[index++] = x;
        for(int x : arr2) resultArr[index++] = x;
        
        printResultArray(resultArr);

    }

    public static void main(String args[]){
        System.out.println("how many element you want in array 1 : ");
        int n=sc.nextInt();
        
        int[] arr = new int[n];

        System.out.println("Enter the element in array 1 : ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("how many element you want in array 2 :");
        int n2=sc.nextInt();

        int[] arr2 = new int[n2];

        System.out.println("Enter the element in array 2 :");
        for(int i=0;i<arr.length;i++){
            arr2[i] = sc.nextInt();
        }

        mergeTwoArray(arr,arr2);

    }
}
