import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class ArrLstAndLinkedLst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> List1 = new ArrayList<>();
        LinkedList<Integer> List2 = new LinkedList<>();
        int index = 0;
        System.out.println("Enter elements for Array List");
        while(true){
            List1.add(sc.nextInt());
            if(List1.get(index++) == 0){
                List1.remove(index-1);
                break;
            }
        }
        System.out.println("Enter elements for Linked List");
        index =0;
        while (true) {
            List2.add(sc.nextInt());
            if(List2.get(index++) ==0){
                List2.remove(index-1);
                break;
            }
        }
        int n = (List1.size() >=List2.size()?List1.size() : List2.size());
        System.out.println("Common elements");
        for(int i =0 ;i<n;i++){
            
                if(List1.contains(List2.get(i))){
                    System.out.print(List1.get(i) +" ");
                }
            
        }
        System.out.println(List1.retainAll(List2));
        System.out.println(List1);
    }
}
