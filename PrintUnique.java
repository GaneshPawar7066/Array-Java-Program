import java.util.Scanner;
public class PrintUnique {
    static Scanner sc = new Scanner(System.in);

    private static void printUnique(int[] arr){ // 1,2,2,3,3;
        System.out.println("\nunique element in the array : ");
        for(int i=0;i<arr.length;i++){ // 2
            boolean duplicate =  false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    duplicate = true;
                    break;
                }
            }
            if(!duplicate){
                System.out.print(arr[i]+" ");
            }
        }
    }

    private static void printElement(int[] arr){
        System.out.println("array element : ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        printUnique(arr);
    }

    private static void accept(int[] arr){
        System.out.println("Enter element in the array");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        printElement(arr);
    }
    public static void main(String args[]){
        System.out.println("how many element you want to print in array : ");
        int no=sc.nextInt();
        int[] arr=new int[no];
        accept(arr);
    }
}
