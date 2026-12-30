import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CntCharsinFile {
    public static void main(String[] args) throws IOException{
        FileWriter fw = new FileWriter("Count.txt");
        fw.write("Hello");
        fw.close();
        FileReader fr = new FileReader("Count.txt");
        int a = 0;
        int count =0;
        while(a!=-1){
            a=fr.read();
            count++;
        }
        count--;
        System.out.println(count);
    }
}
