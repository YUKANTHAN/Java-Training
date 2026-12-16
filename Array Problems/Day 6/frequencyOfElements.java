import java.util.Scanner;

public class frequencyOfElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[] = new int[n];
        int a = 0;
        
        
        for(int i =0 ;i<n;i++){
            arr[i]= sc.nextInt();
        }
        while(a!=n){
            int count=0;
        for(int i=0;i<n;i++){
            
            if(arr[i]==0){
                 continue;
            }
            for(int j=1;j<n-1;j++){
                if(arr[i]==arr[j]){
                    arr[j]=0;
                    count++;
                }
            }
            

            

        }
        a++;
        System.out.print(count);
    }
    }
}
