import java.util.*;
public class RemoveNfromEnd{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        LinkedList<Integer> List = new LinkedList<>();
        int index =0;
        while(true){
            List.add(sc.nextInt());
            if(List.get(index++) == 0 ){
                List.remove(index-1);
                break;
            }
        }
        System.out.println(List);
        System.out.println(List.size());
        int n = sc.nextInt();
        List.remove(List.size() - n );
        System.out.println(List);
    }
}