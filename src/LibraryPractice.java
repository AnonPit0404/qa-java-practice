import java.util.ArrayList;
import java.util.List;

public class LibraryPractice {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1=new Book("Clean Code", "Robert Martin", 464);
        Book b2 = new Book("The Pragmatic Programmer", "Robert Martin", 352);
        Book b3 = new Book("Effective Java", "Joshua Bloch", 412);
        Book b4 = new Book("Java: The Complete Reference", "Joshua Bloch", 500);

    library.addBook(b1);
    library.addBook(b2);
    library.addBook(b3);
    library.addBook(b4);

    library.printAll();

    List<Book> found=library.findByAuthor("Robert Martin");
    for(Book book:found){
        System.out.println(book.getInfo());
    }



    }
}
    interface Readable {
        String getInfo();
    }


    class Book implements Readable {
        private String title;
        private String author;
        private int pages;

        Book(String title, String author, int pages) {
            this.title = title;
            this.author = author;
            this.pages = pages;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public int getPages() {
            return pages;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public void setPages(int pages) {
            this.pages = pages;
        }

        @Override
        public String getInfo() {
            return (getTitle() + " by " + getAuthor() + ", " + getPages()+" pages");
        }
    }

    class Library {

        List<Book> books = new ArrayList<>();

        void addBook(Book book) {
            books.add(book);
        }

        public void printAll() {
            for (Book book : books) {
                System.out.println(book.getInfo());
            }
        }

        List<Book> findByAuthor(String author) {
            List<Book> books2 = new ArrayList<>();
            for (Book book : books) {
                if (author.equals(book.getAuthor())) {
                    books2.add(book);
                }
            }
            return books2;
        }
    }







