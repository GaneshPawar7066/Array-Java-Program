import java.util.Scanner;
public class LinearSearchOnArray{
    static Scanner sc = new Scanner(System.in);

    private static boolean linearSearch(int[] arr,int key){
        boolean flag = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i] == key)
                flag=true;
        }
        if(flag){
            return true;
        }else{
            return false;
        }
    }

    private static void accept(int[] arr){
        System.out.println("enter array element : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
    }

    public static void main(String args[]){
        System.out.println("How many element you want to print in array : ");
        int no = sc.nextInt();

        int[] arr = new int[no];

        accept(arr);

        System.out.println("Enter the key you want to search in the array : ");
        int key = sc.nextInt();

        if(linearSearch(arr,key) == true){ //avoid to take extra variable here...
            System.out.println("Key Found...");
        }else{
            System.out.println("Key Not Found...");
        }
    }
}
