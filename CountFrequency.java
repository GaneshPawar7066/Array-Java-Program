import java.util.Scanner;

public class CountFrequency {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int[] arr={1,2,2,3,4};

        for(int i=0;i<arr.length;i++){
            int count=1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }
            boolean visited=false;
            for(int k=0;k<i;k++){
                if(arr[i]==arr[k]){
                    visited=true;
                    break;
                }
            }
            if(!visited){
                System.out.println(arr[i]+" "+count+" times");
            }
        }
    }
}
