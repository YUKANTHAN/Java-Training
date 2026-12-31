import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileClass {
    public static void main(String[] args) throws IOException{
        File f = new File("Z:\\Value Added Courses\\Placement\\Java\\Collections\\Day 16\\NDjsnad.txt");
        f.createNewFile();
        System.out.println(f.canWrite());
        System.out.println(f.isFile());
        Scanner read = new Scanner(f);
        int count =0;
        while(read.hasNextLine()){
            count++;
            System.out.println(read.nextLine());
        }
        System.out.println(count);
        System.out.println(f.getAbsolutePath());
    }
}
 