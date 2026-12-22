public class Student {

    Student(){
        this(101);
        System.out.println("Statement 3");
    }
    Student(int id){
        this(101,"Yukanthan");
        System.out.println("Statement 2");
    }
    Student(int id,String Str){
        System.out.println(id+","+Str);
        System.out.println("Statement 1");
    }
}
public class ConstructorEg {
    public static void main(String[] args) {
        Student s = new Student();
    }
}
