import java.util.Scanner;
import java.util.*;

public class vector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vector<Integer> List = new Vector<>();=
        int index = 0;
        int temp =0;
        while(true){
            List.add(sc.nextInt());
            if(List.get(index++) == 0){
                List.remove(index-1);
                break;
            }
        }
        System.out.println(List);
        int n= List.size()-1;
        for(int i=0;i < (n+1)/2;i++){
            temp = List.get(i);
            List.set(i , List.get(n-i))  ;
            List.set(n - i , temp) ;
        }
        System.out.println(List);
    }
}