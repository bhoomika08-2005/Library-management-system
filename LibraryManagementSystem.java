import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }
}
public class LibraryManagementSystem {
    static Book[] books = new Book[100];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books[count] = new Book(id, title, author);
        count++;

        System.out.println("Book Added Successfully");
    }

    static void displayBooks() {
        if (count == 0) {
            System.out.println("No Books Available");
            return;
        }

        for (int i = 0; i < count; i++) {
            Book b = books[i];
            System.out.println(b.id + " | " + b.title + " | " + b.author + " | " + (b.isIssued ? "Issued" : "Available"));
        }
    }

    static void issueBook() {
        System.out.print("Enter Book ID to Issue: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].id == id) {
                if (!books[i].isIssued) {
                    books[i].isIssued = true;
                    System.out.println("Book Issued Successfully");
                } else {
                    System.out.println("Book Already Issued");
                }
                return;
            }
        }
        System.out.println("Book Not Found");
    }

    static void returnBook() {
        System.out.print("Enter Book ID to Return: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].id == id) {
                if (books[i].isIssued) {
                    books[i].isIssued = false;
                    System.out.println("Book Returned Successfully");
                } else {
                    System.out.println("Book Was Not Issued");
                }
                return;
            }
        }
        System.out.println("Book Not Found");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add Book\n2.Display Books\n3.Issue Book\n4.Return Book\n5.Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> displayBooks();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid Choice");
            }
        }
    }
}

