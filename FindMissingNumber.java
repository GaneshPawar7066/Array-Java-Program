import java.util.Scanner;

public class FindMissingNumber {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String args[]){
        System.out.println("Enter the size of the array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter "+size+" element in the array : ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }

        int n = size+1;

        int expectedSum = n*(n+1)/2;

        int actualSum = 0;

        for(int num : arr){
            actualSum+=num;
        }

        int missingNumber = expectedSum - actualSum;

        System.out.println("Missing number in the array : "+missingNumber);
    }
}
