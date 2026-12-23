package bookeg;

public class Bookeg {
    public static void main(String[] args) {
        BookDetails b1 = new BookDetails("The Alchemist", "Paulo Coelho", 299);
        BookDetails b2 = new BookDetails("Wings of Fire", "A.P.J. Abdul Kalam", 250);
        b1.DisplayBooks();
        b2.DisplayBooks();
    }
}
