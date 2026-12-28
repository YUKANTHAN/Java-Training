import java.util.*;
public class RemGreaterElements{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int index= 0;
        LinkedList<Integer> List = new LinkedList<>();
        while(true){
            List.add(sc.nextInt());
            if(List.get(index++) ==0){
                List.remove(index-1);
                break;
            }
        }
        System.out.println(List);
        int n=sc.nextInt();
        for(int i=0;i<List.size(); i++){
            if( List.get(i) > n){
                List.remove(i);
                i--;
            }
        }
        System.out.println(List);
    }
}