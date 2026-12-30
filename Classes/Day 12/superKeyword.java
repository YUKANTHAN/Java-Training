<<<<<<< ours
public class Class1{
    int val = 200;
    void print(){
        System.out.println(val);
    }
}
public class Class2 extends Class1{
    int val = 100;
    void show(){
        System.out.println(super.val);
        System.out.println(val);
    }
}


public class superKeyword {
    public static void main(String[] args) {
        Class2 a = new Class2();
        a.print();
        a.show();
        // a.show();
    }
}
=======
public class Class1{
    int val = 200;
    void print(){
        System.out.println(val);
    }
}
public class Class2 extends Class1{
    int val = 100;
    void show(){
        System.out.println(super.val);
        System.out.println(val);
    }
}


public class superKeyword {
    public static void main(String[] args) {
        Class2 a = new Class2();
        a.print();
        a.show();
        // a.show();
    }
}
>>>>>>> theirs
