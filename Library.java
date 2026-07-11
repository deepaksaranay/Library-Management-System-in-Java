import java.util.*;

public class Library {
    private final ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
    }

    public void viewBooks(){
        if(books.isEmpty()){
            System.out.println("No books available.");
            return;
        }
        for(Book b: books){
            System.out.println(b);
        }
    }

    public void searchBook(int id){
        for(Book b: books){
            if(b.id==id){
                System.out.println(b);
                return;
            }
        }
        System.out.println("Book not found.");
    }
}
