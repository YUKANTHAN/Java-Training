<<<<<<< ours
public class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
public class Dog extends Animal{
    void bark(){
        System.out.println("Dog barks");
    }
}

public class upAndDowncasting {
    public static void main(String[] args) {
        Animal a= new Dog();
        a.sound();
        Dog b = (Dog) a;
        b.bark();
    }
=======
public class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
public class Dog extends Animal{
    void bark(){
        System.out.println("Dog barks");
    }
}

public class upAndDowncasting {
    public static void main(String[] args) {
        Animal a= new Dog();
        a.sound();
        Dog b = (Dog) a;
        b.bark();
    }
>>>>>>> theirs
}   