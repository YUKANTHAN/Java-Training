import java.util.Scanner;

public class secondmax {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];

        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int max = arr[0];
        int secondmax = arr[0];
        for( int i=0 ;i<n;i++){
            if(arr[i]>max){
                secondmax = max;
                max = arr[i];
            }
        }
        if(arr[n-1]>secondmax && arr[n-1]<max){
            secondmax = arr[n-1];
        }
        System.out.println(secondmax);
    }
}
