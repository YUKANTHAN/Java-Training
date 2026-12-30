import java.util.*;
public class TreasureHuntAdventure{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String arr[][] = new String[5][5];
        String coin = "🪙";
        String snake = "🐍";
        String trap = "🕳";
        String key = "🔑";
        String health_potion = "❤";
        String shield = "🛡";
        String clue = "📜";
        String treasure = "💎";
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                arr[i][j] = "2";
            }
        }
        Boolean Visited[][] = new Boolean[5][5];
        String ques[][] =new String[5][5];
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                ques[i][j] = "❓";
            }
        }
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                Visited[i][j] = false;
            }
        }


        arr[0][0] = "🧍";
        int lr =0;
        int tb = 0;
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                if(Visited[i][j] == true){
                    System.out.print(arr[i][j]);
                }
                else
                System.out.print(ques[i][j] +" ");
            }
            System.out.println();
            }
        while(true){
            arr[tb][lr]="🧍";
            Visited[tb][lr] = true;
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
            Visited[tb][lr] = true;
            arr[tb][lr]="🧍";
            for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                
                if(Visited[i][j] == true){
                    System.out.print(arr[i][j]+" ");
                }
                else
                System.out.print(ques[i][j] +" ");
            }
            System.out.println();
            }
            
            
        }
        // System.out.println("🪙");
        }
        
    }
