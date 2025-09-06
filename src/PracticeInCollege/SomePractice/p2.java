package basics.java;

class Book{
    String author, title;
    int price;

    Book(){
        author = "Unknown";
        title= "Unknown";
        price = 0;
    }
    Book(String title, String author){
        this.author = author;
        this.title= title;
    }
    Book(String title, String author, int price){
        this.author = author;
        this.title= title;
        this.price = price;
    }
    void Detail(){
        System.out.println("title : "+title);
        System.out.println("author : "+author);
    }
    void details(){
        System.out.println("title : "+title);
        System.out.println("author : "+author);
        System.out.println("price : "+price);
    }
}
public class p2 {
    public static void main(String[] args) {
        Book book =  new Book();
        book.details();

    }
}
