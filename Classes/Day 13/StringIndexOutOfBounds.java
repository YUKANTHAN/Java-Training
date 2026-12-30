<<<<<<< ours
public class StringIndexOutOfBounds {
    public static void main(String[] args) {
        String str = "Java";
        try{
            System.out.println(str.charAt(10));
        }
        catch(StringIndexOutOfBoundsException e){
            System.out.println("String Out Of Bounds"+e.getMessage());
        }
    }
}
=======
public class StringIndexOutOfBounds {
    public static void main(String[] args) {
        String str = "Java";
        try{
            System.out.println(str.charAt(10));
        }
        catch(StringIndexOutOfBoundsException e){
            System.out.println("String Out Of Bounds"+e.getMessage());
        }
    }
}
>>>>>>> theirs
