import java.util.Scanner;

public class packagemovementMyApproach {
    public static void main(String[] args) {
        Scanner sc= new  Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int temp =0;
        for (int i = 0;i<n;i++)
            arr[i]=sc.nextInt();
        for (int i = 0 ;i<n;i++)
            System.out.print(arr[i]+" ");
        for(int i=0;i<n;i++){
            for(int j=0;j<n-1;j++){
                for(int k=0;k<n-1;k++){
                if(arr[k]==0){                 
                    
                    temp=arr[k+1];      
                    arr[k+1]=arr[k];    
                    arr[k]=temp;       
                }
                }
                

            }
        }
        System.out.println();
        for (int i = 0 ;i<n;i++)
            System.out.print(arr[i]+" ");
    }
}
