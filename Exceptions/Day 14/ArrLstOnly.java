import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;
public class ArrLstOnly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> List1 = new ArrayList<>();
        LinkedList<Integer> List2 = new LinkedList<>();
        int index=0;
        while(true){
            List1.add(sc.nextInt());
            if(List1.get(index++) == 0){
                List1.remove(index-1);
                break;
            }
        }
        index = 0;
        while(true){
            List2.add(sc.nextInt());
            if(List2.get(index++) == 0){
                List2.remove(index -1);
                break;
            }
        }
        System.out.println(List1);
        System.out.println(List2);
        for(int i=0;i<List1.size();i++){
            if(List1.contains(List2.get(i))){

            }
            else
                System.out.print(List1.get(i)+" ");
        }
    }
}
