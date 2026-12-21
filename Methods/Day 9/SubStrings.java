import java.util.Scanner;

public class SubStrings {
     
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for(int i=0;i<str.length()+str.length();i++){
            for(int j=i+1;j<str.length()+1;j++){
                for(int k =i;k<j;k++){
                    System.out.print(str.charAt(k));
                }
                // System.out.print(str.substring(i, j));
                System.out.println();
                
            }
            
        }
    }
}
