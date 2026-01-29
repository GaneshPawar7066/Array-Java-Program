import java.util.Scanner;
public class PrintElement{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("How many element you wnat to print in array :");
        int no = sc.nextInt();

        int[] arr = new int[no];

        System.out.println("Enter "+no+" element in the array :");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Array element print here :" );
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}