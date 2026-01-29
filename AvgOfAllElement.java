import java.util.Scanner;
public class AvgOfAllElement {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("how many element you wnat to print in array : ");
        int no = sc.nextInt();

        int[] arr = new int[no];
        int sum = 0;
        System.out.println("enter "+no+" element in the array : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            sum+=arr[i];
        }

        System.out.println("sum of array element : "+sum);
        double avg = (double) sum / arr.length; //perform narrowing/manual/explicit typecasting
        System.out.println("average of array element : "+avg);

    }
}
