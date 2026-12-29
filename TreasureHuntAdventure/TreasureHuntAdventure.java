import java.util.*;
public class TreasureHuntAdventure{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[5][5];
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                arr[i][j] = 0;
            }
        }
        int lr =0;
        int tb = 0;
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                if( i == lr && j == tb){
                    System.out.print(1+" ");
                    arr[i][j]=1;
                }
                else
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
            }
        while(true){
            arr[tb][lr]=0;
            char ch = sc.next().charAt(0);
            switch(ch){
                case 'w':
                   tb--;
                   break;
                case 's':
                    tb++;
                    break;
                case 'a':
                    lr--;
                    break;
                case 'd':
                    lr++;
            }
            arr[tb][lr]=1;
            for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                // if( i == tb && j == lr){
                //     System.out.print(1+" ");
                // }
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }
        }
    }
}