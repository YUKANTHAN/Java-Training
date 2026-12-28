import java.util.*;

public class ArrList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> List = new ArrayList<>();
        // List.add(10);
        int index=0;
        while(true){
            List.add(sc.nextInt());
            index++;
            if(List.get(index -1) == 0){
                break;
            }
        }
        List.add(20);
        System.out.println(List.get(0));
        List.remove(0);
        System.out.println(List.get(0));
    }
}
