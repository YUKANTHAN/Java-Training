import java.util.Scanner;

public class prefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int prefix[] = new int[n];
        prefix[0]=arr[0];

        for(int i=1;i<n;i++){
            prefix[i] = arr[i]+prefix[i-1];
        }
        for(int i=0;i<n;i++)
            System.out.print(arr[i]+" ");
        System.out.println();
        for(int i=0;i<n;i++)
            System.out.print(prefix[i]+" ");
    }
}

// int sum = 0;
//         int currInd=0;
//         for(int i=0;i<n;i++){
//             if(i==0){
//                 sum = sum+arr[i];
//             }
//             if(sum != 0){
//                 sum+=arr[i];
//             }
//             else{
//                 arr[i]=0;
//                 sum=0;
//             }
//         }