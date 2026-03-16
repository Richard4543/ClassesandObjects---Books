public class Book {
    String title;
    String author;
    int  pages;

    public Book(){
        this("Missing Title");
    }
    public Book(String title){
        this(title, "Missing Author");
    }

    public Book(String title, String author){
        this(title, author, 0);
    }

    public Book(String title, String author, int pages){
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public void printDetails(){
        System.out.println("Book information: " + title + "\nBy: " + author + "\nWith over " + pages + " pages");
    }
}
