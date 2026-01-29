import java.util.Scanner;

public class IntersectionOfTwo{
    
    static Scanner sc = new Scanner(System.in);

    private static void printIntersection(int[] arr,int[] arr2){ //accept a parameter as a arguments
        System.out.println("Intersection of both the arrays are : ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr2.length;j++){
                if(arr[i]==arr2[j]){
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }

    public static void main(String args[]){
        System.out.println("Enter first array size : ");
        int size = sc.nextInt();

        int[] arr = new int[size]; //declare first array 

        System.out.println("enter the eleent for arr1 : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("enter size for arr2 : ");
        int size2=sc.nextInt();

        int[] arr2=new int[size2]; //declare second array 

        System.out.println("enter element in array 2 : ");
        for(int i=0;i<arr.length;i++){
            arr2[i]=sc.nextInt();
        }

        printIntersection(arr,arr2); //passing a parameter
    }
}