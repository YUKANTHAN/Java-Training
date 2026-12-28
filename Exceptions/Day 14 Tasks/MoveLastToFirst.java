import java.util.*;
public class MoveLastToFirst{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int index = 0;
        LinkedList<Integer> List = new LinkedList<>();
        while(true){
            List.add(sc.nextInt());
            if(List.get(index++) == 0){
                List.remove(index-1);
                break;
            }
        }
        List.addFirst(List.get(List.size()-1));
        List.remove(List.size()-1);
        System.out.println(List);
    }
}