public class Main{
    public static void main(String[] args) {
        Book book1 = new Book("The Horror", "Phill");
        Book book2 = new Book();
        Book book3 = new Book("The inside", "Man Took", 600);

        book3.printDetails();
    }
}