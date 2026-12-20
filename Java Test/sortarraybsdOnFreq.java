import java.util.*;

public class sortarraybsdOnFreq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int arrdist[] = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");

        // Sorting
        Arrays.sort(arr);
        System.out.println();
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");

        // unique Element
        boolean visited[] = new boolean[n];
        int arrdist_index = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i] == true)
                continue;
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    visited[j] = true;

                }
            }
            visited[i] = true;
            arrdist[arrdist_index++] = arr[i];
        }
        System.out.println();

        for (int i = 0; i < n; i++)
            System.out.print(arrdist[i] + " ");

        // count
        int count[] = new int[arrdist_index];
        for (int i = 0; i < arrdist.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arrdist[i] == arr[j]) {
                    count[i]++;
                }
            }
        }
        System.out.println();
        for (int i = 0; i < count.length; i++)
            System.out.print(count[i] + " ");
        System.out.println();
        int max = 0;
        int max_index = 0;
        for (int j = 0; j < count.length; j++) {
            for (int i = 0; i < count.length; i++) {
                if (count[i] > max) {
                    max = count[i];
                    max_index = i;
                    count[i] = 0;

                }
            }
            for (int k = 0; k < max; k++) {
                System.out.print(arrdist[max_index] + " ");
            }
            max = 0;
            max_index = 0;
            // System.out.println(max);
            // System.out.println(max_index);
        }

        // for(int j=0;j<count.length;j++){
        // for(int i=0;i<count.length;i++){
        // if(count[i]>max)
        // max = count[i];
        // count[i]=0;
        // max_index = i;
        // System.out.println("Max: "+max);
        // System.out.println("Max Index"+max_index);
        // break;

        // }

        // for(int k=0;k<max;k++){
        // System.out.print(arrdist[max_index]+" ");
        // }

    }
}