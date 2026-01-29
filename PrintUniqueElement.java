import java.util.Scanner;
public class PrintUniqueElement {

    static Scanner sc = new Scanner(System.in);

    public static void main(String args[]){
        System.out.println("Enter array size : ");
        int no=sc.nextInt();

        int[] arr = new int[no];
        System.out.println("Enter "+no+" element in the array : ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Unique element in the array : ");

        for(int i=0;i<arr.length;i++){
                int count = 0;
            for(int j=0;j<arr.length;j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }
            if(count == 1){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
