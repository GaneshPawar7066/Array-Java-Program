import java.util.Scanner;
public class CountEvenOdd {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int evenCount = 0;
        int oddCount = 0;

        System.out.println("enter no of element in array :");
        int no = sc.nextInt();

        int[] arr = new int[no];

        System.out.println("enter "+no+" element in the array : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        for(int x : arr){
            if(x % 2 == 0){
                evenCount++;
            }else{
                oddCount++;
            }
        }

        System.out.println("total even numbers in the array : "+evenCount);
        System.out.println("total odd numbers in the array : "+oddCount);

    }
}
