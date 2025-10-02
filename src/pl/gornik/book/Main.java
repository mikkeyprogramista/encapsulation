package pl.gornik.book;

public class Main {
    public static void main(String[] args) {
        Book[] books = {
                new Book("Lalka", "Bolesław Prus", 627),
                new Book("Potop", "Henryk Sienkiewicz", 627),
                new Book("Wesele", "Wyspiański", 627),
                new Book("Lśnienie", "King", 627),
                new Book("Nad Niemnem", "Dąbrowska", 627) };

        for (Book book : books) {
            System.out.println(book);
        }

        System.out.println("------------------------------");

        books[0].borrow();
        books[3].borrow();

        for (Book book : books) {
            if (!book.isBorrowed()) {
                System.out.println(book);
            }
        }
    }
}
