class Book {
    int bookId;
    String title;
    String author;
    boolean isAvailable;

    // Constructor
    Book(int bookId, String title, String author, boolean isAvailable) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    // Display method
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Availability: " + isAvailable); // true/false
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Programming", "James Gosling", true);
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum", false);
        Book b3 = new Book(101, "Java Programming", "James Gosling", true);
        Book b4 = new Book(102, "Python Basics", "Guido van Rossum", false);

        b1.display();
        System.out.println();
        b2.display();
    }
}