import java.util.*;

public class TreasureHuntAdventure {
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}

class Player {
    int health = 100;
    int coins = 0;
    int keys = 0;

    Boolean shield_flag = false;
    Boolean key_flag = false;

    int lr = 0;
    int tb = 0;
}

class GameMap {
    String truearr[][] = new String[5][5];
    Boolean Visited[][] = new Boolean[5][5];
    String ques[][] = new String[5][5];

    String coin = "🪙";
    String snake = "🐍";
    String trap = "🕳";
    String key = "🔑";
    String health_potion = "❤";
    String shield = "🛡";
    String clue = "📜";
    String treasure = "💎";

    String items[] = {
        coin, snake, trap, key, health_potion, shield, clue
    };

    Random rand = new Random();

    GameMap() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                truearr[i][j] = items[rand.nextInt(items.length)];
                ques[i][j] = "❓";
                Visited[i][j] = false;
            }
        }

        truearr[4][4] = treasure;
        Visited[4][4] = true;
    }

    void showInitialMap(Player player) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (Visited[i][j] == true) {
                    System.out.print(truearr[i][j] + " ");
                } else if (i == player.tb && j == player.lr) {
                    System.out.print("🧍 ");
                } else {
                    System.out.print(ques[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    void showMap(Player player) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == player.tb && j == player.lr) {
                    System.out.print("🧍 ");
                } else if (Visited[i][j] == true) {
                    System.out.print(truearr[i][j] + " ");
                } else {
                    System.out.print(ques[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}

class Game {
    Scanner sc = new Scanner(System.in);
    Player player = new Player();
    GameMap map = new GameMap();

    void start() {
        map.showInitialMap(player);

        while (true) {
            map.Visited[player.tb][player.lr] = true;

            char ch = sc.next().charAt(0);

            switch (ch) {
                case 'w':
                    if (player.tb > 0) {
                        player.tb--;
                    } else {
                        System.out.println("Can't move up!");
                    }
                    break;

                case 's':
                    if (player.tb < 4) {
                        player.tb++;
                    } else {
                        System.out.println("Can't move down!");
                    }
                    break;

                case 'a':
                    if (player.lr > 0) {
                        player.lr--;
                    } else {
                        System.out.println("Can't move left!");
                    }
                    break;

                case 'd':
                    if (player.lr < 4) {
                        player.lr++;
                    } else {
                        System.out.println("Can't move right!");
                    }
                    break;

                default:
                    System.out.println("Invalid move! Use W, A, S, D.");
                    continue;
            }

            String currentItem = map.truearr[player.tb][player.lr];

            if (currentItem.equals(map.coin)) {
                System.out.println("🪙 Congratulations! You found a coin.");
                player.coins += 10;
                System.out.println("💰 Coins collected: " + player.coins);
                System.out.println();
                System.out.println("❤ Health: " + player.health);
            }

            if (currentItem.equals(map.snake)) {
                System.out.println(map.snake + " OH NO! A snake attacked you!");
                System.out.println(map.health_potion + " Previous Health: " + player.health);

                if (player.shield_flag == false) {
                    if (player.health == 20) {
                        System.out.println(map.snake + " You encountered a dangerous snake!");
                        System.out.println("💔 Your health has reached zero.");

                        player.health -= 20;

                        System.out.println(map.health_potion + " Health: " + player.health);
                        System.out.println("========================================");
                        System.out.println("GAME OVER");
                        System.out.println("========================================");
                        System.out.println("Better luck next time, Adventurer!");
                        break;
                    }

                    System.out.println("💔 Damage: 20");
                    player.health -= 20;
                    System.out.println(map.health_potion + " Remaining Health: " + player.health);
                } else {
                    System.out.println(map.shield + " Your shield protected you!");
                    System.out.println(map.health_potion + " Health remains: " + player.health);
                    System.out.println(map.shield + " Shield used.");
                    player.shield_flag = false;
                }
            }

            if (currentItem.equals(map.shield)) {
                player.shield_flag = true;
                System.out.println(map.shield + " Amazing! You found a shield.");
                System.out.println("Your shield can protect you from one snake attack.");
            }

            if (currentItem.equals(map.key)) {
                System.out.println(map.key + " Excellent! You found the treasure key.");
                player.keys += 1;
                player.key_flag = true;
                System.out.println("Keys collected: " + player.keys);
            }

            if (currentItem.equals(map.treasure)) {
                if (player.key_flag == false) {
                    System.out.println(map.treasure + " You found the treasure location!");
                    System.out.println("🔒 The treasure is locked.");
                    System.out.println("You need a key to unlock it.");
                    System.out.println("Keep exploring and find the key!");
                } else {
                    System.out.println("========================================");
                    System.out.println("🎉 TREASURE FOUND! 🎉");
                    System.out.println("========================================");
                    System.out.println(map.treasure + " Congratulations, Adventurer!");
                    System.out.println("You successfully unlocked the treasure!");
                    System.out.println(map.health_potion + " Remaining Health : " + player.health);
                    System.out.println(map.coin + " Total Coins " + player.coins);
                    System.out.println(map.key + " Keys Collected " + player.keys);
                    System.out.println("🏆 YOU ARE THE TREASURE HUNT CHAMPION!");
                    System.out.println("========================================");
                    break;
                }
            }

            map.Visited[player.tb][player.lr] = true;
            map.showMap(player);
        }

        sc.close();
    }
}