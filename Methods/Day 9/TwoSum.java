import java.util.Scanner;

public class TwoSum {
     static int[] twosum(int arr[],int target){
        for(int i =0;i<arr.length;i++)
            System.out.print(arr[i]+" ");
        System.out.println();
        int a[] = new int[2];
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j] == target){
                    a[0]=i;
                    a[1]=j;
            }
        }
    }
        return a;
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[] = new int[n];
        // TwoSum obj = new TwoSum();
        for(int i =0 ;i<n;i++)
            arr[i] = sc.nextInt();
        int search = sc.nextInt();
        
        int[] result=twosum(arr,search);
        System.out.println(result[0]+","+result[1]);
    }
}
