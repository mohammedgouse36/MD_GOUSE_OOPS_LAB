class Book {
    int id; String title; double cost;
    static int count = 0;
    Book(int id, String title, double cost) { this.id=id; this.title=title; this.cost=cost; count++; }
    static void search(Book[] books, int id) {
        for (Book b : books) if (b.id == id) { b.display(); return; }
        System.out.println("Book ID not found.");
    }
    static void search(Book[] books, String title) {
        for (Book b : books) if (b.title.equalsIgnoreCase(title)) { b.display(); return; }
        System.out.println("Book title not found.");
    }
    void display() { System.out.println("ID: " + id + ", Title: " + title + ", Cost: Rs." + cost); }
    static Book costlier(Book a, Book b) { return (a.cost >= b.cost) ? a : b; }
}
public class BookDemo {
    public static void main(String[] args) {
        Book b1=new Book(101,"Java",450.0), b2=new Book(102,"Python",550.0), b3=new Book(103,"C Programming",400.0);
        Book[] books={b1,b2,b3};
        System.out.println("Search by ID:"); Book.search(books,102);
        System.out.println("Search by Title:"); Book.search(books,"Java");
        System.out.println("Total books created: " + Book.count);
        System.out.println("Costlier book:"); Book.costlier(b1,b2).display();
    }
}
