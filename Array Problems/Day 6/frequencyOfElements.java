import java.util.Scanner;

public class frequencyOfElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[] = new int[n];
        boolean visited[] = new boolean[n];
        int count = 0;
        
        for(int i =0 ;i<n;i++){
            arr[i]= sc.nextInt();
        }
        
        for(int i  = 0 ;i<n;i++){
            count =1;
            if(visited[i]==true)
                continue;
            for(int j=i+1;j<n-1;j++){
                if(arr[i]==arr[j]){
                    count++;
                    visited[j] = true;
                }
            }
            visited[i]=true;
            System.out.print("("+arr[i]+" , "+count+")");
            System.out.println();
        }
    }
}
