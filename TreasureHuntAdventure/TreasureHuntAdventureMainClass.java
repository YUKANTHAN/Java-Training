import java.util.*;

//[Console]::OutputEncoding = [System.Text.UTF8Encoding]::new()
public class TreasureHuntAdventure {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String truearr[][] = new String[5][5];
        String coin = "🪙";
        String snake = "🐍";
        String trap = "🕳";
        String key = "🔑";
        String health_potion = "❤";
        String shield = "🛡";
        String clue = "📜";
        String treasure = "💎";
        String items[] = {coin, snake, trap, key, health_potion, shield, clue};
        Random rand = new Random();
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                truearr[i][j] = items[rand.nextInt(items.length)];
            }
        }
        truearr[4][4] = "💎";
        //point values
        int health = 100;
        int coins = 0;
        int keys = 0;
        Boolean shield_flag = false;
        Boolean key_flag = false;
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
        Visited[4][4]= true;

        // truearr[0][0] = "🧍";
        int lr =0;
        int tb = 0;
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                if(Visited[i][j] == true){
                    System.out.print(truearr[i][j]+" ");
                }
                else if(i == tb && j==lr){
                    System.out.print("🧍"+" ");
                }
                else
                System.out.print(ques[i][j] +" ");
            }
            System.out.println();
            }
        while(true){
            // truearr[tb][lr]="🧍";
            Visited[tb][lr] = true;
            char ch = sc.next().charAt(0);
            switch(ch){
                case 'w':
                    if(tb>0){
                   tb--;
                    }
                    else{
                        System.out.println("Can't move up!");
                    }
                   break;
                case 's':
                    if(tb<4){
                    tb++;
                    }
                    else{
                        System.out.println("Can't move down!");
                    }
                    break;
                case 'a':
                    if(lr > 0){
                    lr--;
                    }
                    else{
                        System.out.println("Can't move left!");
                    }
                    break;
                case 'd':
                    if(lr<4){
                    lr++;
                    }
                    else{
                        System.out.println("Can't move right!");
                    }
                    break;
                default:
                    System.out.println("Invalid move! Use W, A, S, D.");
                    continue;
            }
            if(truearr[tb][lr] == coin){
                System.out.println("🪙 Congratulations! You found a coin.");
                coins+=10;
                System.out.println("💰 Coins collected: "+coins);
                System.out.println();
                System.out.println("❤ Health: "+health);
            }
            if(truearr[tb][lr] == snake){
                
                
                System.out.println(snake+" OH NO! A snake attacked you!");
                System.out.println(health_potion+" Previous Health: "+health);
                if(shield_flag == false){
                    if(health == 20){
                        System.out.println(snake+" You encountered a dangerous snake!");
                        System.out.println("💔 Your health has reached zero.");
                        health-=20;
                        System.out.println(health_potion+" Health: "+health);
                        System.out.println("========================================");
                        System.out.println("GAME OVER");
                        System.out.println("========================================");
                        System.out.println("Better luck next time, Adventurer!");
                        break;
                    }
                System.out.println("💔 Damage: 20");
                health-=20;
                System.out.println(health_potion+" Remaining Health: "+health);
                }
                else{
                    System.out.println(shield+" Your shield protected you!");
                    System.out.println(health_potion+" Health remains: "+health);
                    System.out.println(shield+" Shield used.");
                    shield_flag = false;
                }
                
            }
            if(truearr[tb][lr] == shield){
                shield_flag = true;
                System.out.println(shield+" Amazing! You found a shield.");
                System.out.println("Your shield can protect you from one snake attack.");
            }
            if(truearr[tb][lr] == key){
                System.out.println(key+" Excellent! You found the treasure key.");
                keys+=1;
                key_flag = true;
                System.out.println("Keys collected: "+keys);
            }
            if(truearr[tb][lr] == treasure){
                if(key_flag == false){
                    System.out.println(treasure+" You found the treasure location!");
                    System.out.println("🔒 The treasure is locked.");
                    System.out.println("You need a key to unlock it.");
                    System.out.println("Keep exploring and find the key!");
                }
                else{
                    System.out.println("========================================");
                    System.out.println("🎉 TREASURE FOUND! 🎉");
                    System.out.println("========================================");
                    System.out.println(treasure+" Congratulations, Adventurer!");
                    System.out.println("You successfully unlocked the treasure!");
                    System.out.println(health_potion+" Remaining Health : "+health);
                    System.out.println(coin+" Total Coins "+coins);
                    System.out.println(key+" Keys Collected "+keys);
                    System.out.println("🏆 YOU ARE THE TREASURE HUNT CHAMPION!");
                    System.out.println("========================================");
                    break;
                }
            }
            Visited[tb][lr] = true;
            // truearr[tb][lr]="🧍";
            for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                if(i == tb && j==lr){
                    System.out.print("🧍"+" ");
                }
                else if(Visited[i][j] == true){
                    System.out.print(truearr[i][j]+" ");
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
