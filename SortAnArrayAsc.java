import java.util.Scanner;
public class SortAnArrayAsc{
    static Scanner sc = new Scanner(System.in);

    private static void printSortedElement(int[] arr){
        System.out.println("Array Element in Sorted Order : ");
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    private static void sortByAsc(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }//end of outer loop

        printSortedElement(arr);

    }//end of sortByAsc method...

    private static void accept(int[] arr){
        System.out.println("enter "+arr.length+" element in the array");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }

        sortByAsc(arr);

    }
    public static void main(String args[]){
        System.out.println("how many element you want to print in array :");
        int n=sc.nextInt();

        int[] arr = new int[n];

        accept(arr);
    }
}