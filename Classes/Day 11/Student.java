// import java.nio.channels.Pipe.SourceChannel;
import java.util.*;

public class Stud{
    int rollno;
    String name;
    int marks;
    Library lb = new Library();
    void displayStudents(String area){
        
        System.out.println("Name: "+name);
        System.out.println("Roll No"+rollno);
        System.out.println("Marks: "+marks);
        System.out.println("Area: "+area);
        lb.bookNo=63;
        lb.BookName="FSA";
        lb.displayBooks();
        
    }
    void displayMarks(){
        if(marks>50)
            System.out.println("Pass");
        else
            System.out.println("Fail");
    }
}
public class Library {
    int bookNo;
    String BookName;
    void displayBooks(){
        System.out.println("Book No: "+bookNo);
        System.out.println("Book Name: "+BookName);
    }
}
public class Student{
    public static void main(String[] args) {
        Stud stu = new Stud();
        Stud stu2 = new Stud();
        Library stu1 = new Library();
        stu.rollno = 1;
        stu.name = "Yukanthan";
        stu.marks = 98;
        stu1.bookNo = 78;
        stu1.BookName = "FG";
        String place = "Tirunelveli";
        stu.displayStudents(place);
        stu2.rollno= 2;
        stu2.name= "Vignesh";
        stu2.marks = 89;
        stu2.displayStudents(place);
    }
}