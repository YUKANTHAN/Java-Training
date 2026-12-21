import java.util.Scanner;

public class HappyNoMyApproach {
    void happy(int a){
        int og = a;
            int hap =1;
        for(int i =0;i<1000;i++){
            hap =0;
            while(og!=0){
                hap=hap+((og%10)*(og%10));
                og/=10;
            }
            System.out.println(hap);
            og = hap;
            if(hap == 1)
                break;

        }
        if(hap == 1){
            System.out.println("Happy Number");
        }
        else
            System.out.println("Not Happy Number");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        HappyNo obj = new HappyNo();
        obj.happy(n);
    }
}
