import java.util.*;
public class MergeTwoLists{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int index = 0;
        LinkedList<Integer> List1 = new LinkedList<>();
        LinkedList<Integer> List2 = new LinkedList<>();
        while(true){
            List1.add(sc.nextInt());
            if(List1.get(index ++) == 0 ){
                List1.remove(index-1);
                break;
            }
        }
        index =0;
        while(true){
            List2.add(sc.nextInt());
            if(List2.get(index++) == 0){
                List2.remove(index-1);
                break;
            }
        }
        int L1index = 0;
        int L2index = 0 ;
        LinkedList<Integer> List3 = new LinkedList<>();
        while(L1index < List1.size() || L2index < List2.size()){
            if(L1index <List1.size() && (L2index == List2.size() || List1.get(L1index) <= List2.get(L2index) )){
                List3.add(List1.get(L1index));
                L1index++;
            }
            else{
                List3.add(List2.get(L2index));
                L2index++;
            }
        }
        System.out.println(List1);
        System.out.println(List2);
        System.out.println(List3);
    }
}