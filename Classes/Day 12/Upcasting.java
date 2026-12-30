<<<<<<< ours
public class Animal {
    void sound(){
        System.out.println("Animal makes sound");
    }
    
}
public class Dog extends Animal{
    void bark(){
        System.out.println("Dog Barks");
    }
}


public class Upcasting {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
        // a.bark();
    }
}
=======
public class Animal {
    void sound(){
        System.out.println("Animal makes sound");
    }
    
}
public class Dog extends Animal{
    void bark(){
        System.out.println("Dog Barks");
    }
}


public class Upcasting {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
        // a.bark();
    }
}
>>>>>>> theirs
