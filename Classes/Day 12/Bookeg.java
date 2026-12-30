<<<<<<< ours
public class Book{
    String title;
    String author;
    int price;
    Book(String title, String author,int price){
        this.title = title;
        this.author = author;
        this.price = price;
    }
    void DisplayBooks(){
        System.out.println("Title "+title);
        System.out.println("Author "+author);
        System.out.println("Price "+price);
    }
}
public class Bookeg {
    public static void main(String[] args) {
        Book b1 = new Book( "The Alchemist" , "Paulo Coelho",299);
        Book b2 = new Book("Wings of Fire" , "A.P.J. Abdul Kalam ",250);
        b1.DisplayBooks();
        b2.DisplayBooks();
    }
}
=======
public class Book{
    String title;
    String author;
    int price;
    Book(String title, String author,int price){
        this.title = title;
        this.author = author;
        this.price = price;
    }
    void DisplayBooks(){
        System.out.println("Title "+title);
        System.out.println("Author "+author);
        System.out.println("Price "+price);
    }
}
public class Bookeg {
    public static void main(String[] args) {
        Book b1 = new Book( "The Alchemist" , "Paulo Coelho",299);
        Book b2 = new Book("Wings of Fire" , "A.P.J. Abdul Kalam ",250);
        b1.DisplayBooks();
        b2.DisplayBooks();
    }
}
>>>>>>> theirs
