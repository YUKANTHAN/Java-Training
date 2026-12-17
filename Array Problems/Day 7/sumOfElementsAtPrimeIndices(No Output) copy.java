import java.util.Scanner;

public class sumOfElementsAtPrimeIndices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int sum=0;
        int count = 0;
        for(int i = 0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=2;i<n;i++){
            boolean flag = true;
            count=0;
            for(int j=2;(j*j)-1<=i;j++){
                // if(i==2 && j==2){
                //     count++;
                //     //sum+=arr[i];
                // }
                
                // else 
                if(i%j==0){
                    flag = false;
                    break;
                }
                else
                    count++;
                    //sum+=arr[i];
            }
            if(flag=true){
                sum +=arr[i];
            }
        }
        System.out.println(sum);
    }
}
//  10  20  30  40  50  60  
//  0   1   2   3   4   5   
//ans   130