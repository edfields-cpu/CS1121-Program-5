public class Librarian {
    public static void main(String[] args) {
        Library myLibrary = new Library();

        myLibrary.loadBooks("librarybooks.txt"); // Replace the .txt file with other librarybooks if you want those sorted

        for (Book b : myLibrary.getAllBooks()) {
            System.out.println(b);
        }
    }
}