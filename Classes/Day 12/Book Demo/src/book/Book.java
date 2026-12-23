package book;

public class Book {
    protected String title;
    protected String author;
    protected int price;

    public Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void DisplayBooks() {
        System.out.println("Title " + title);
        System.out.println("Author " + author);
        System.out.println("Price " + price);
    }
}
