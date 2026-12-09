import java.util.Scanner;

public class DataStorageConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bytes = sc.nextInt();
        double kb = (double) bytes / 1024.0;
        System.out.printf("%.2f%n", kb);
    }
}
