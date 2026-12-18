public class StrToCharArray {
    public static void main(String[] args) {
        String str="Yukanthan";
        char a[] = str.toCharArray();
        for(int i = 0 ;i<a.length;i++)
            System.out.print(a[i]+" ");
        String s2 = new String(a);
        System.out.println(s2);
    }
}