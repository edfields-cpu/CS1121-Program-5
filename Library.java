/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Vince Houthoofd
 * @email vjhoutho@mtu.edu
 * 
 * @author Elana Fields
 * @email edfields@mtu.edu
 *
 * @date 12/04/2026
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    public Library(List<Book> books) {
        if (books != null) {
            this.books = new ArrayList<>(books);
        } else {
            this.books = new ArrayList<>();
        }
    }

    public void loadBooks(String filename) {
        try {
            File file = new File(filename);
            Scanner scan = new Scanner(file);

            int numBooks = scan.nextInt();
            scan.nextLine();

            for (int i = 0; i < numBooks; i++) {
                int id = scan.nextInt();
                scan.nextLine();
                
                String title = scan.nextLine();
                String author = scan.nextLine();
                String keywordLine = scan.nextLine();

                // <-- REPLACE THE ARRAY & LOOP WITH THIS:
                List<String> keywords = new ArrayList<String>();
                Scanner lineScanner = new Scanner(keywordLine);
                lineScanner.useDelimiter(",");
                while (lineScanner.hasNext()) {
                    keywords.add(lineScanner.next().trim());
                }
                lineScanner.close();

                Book newBook = new Book(title, author, id, keywords);
                books.add(newBook);
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not find file: " + filename);
        }
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(this.books);
    }

    public void removeBook(Book book) {
        this.books.remove(book);
    }

    public Book getBookById(int id) {
        for (Book book : this.books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<String> getAllKeywords() {
        Set<String> uniqueKeywords = new HashSet<>();
        for (Book book : this.books) {
            if (book.getKeywords() != null) {
                uniqueKeywords.addAll(book.getKeywords());
            }
        }
        return List.copyOf(uniqueKeywords);
    }

    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        if (author == null) return result;

        for (Book book : this.books) {
            if (book.getAuthor() != null && book.getAuthor().equalsIgnoreCase(author.trim())) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> result = new ArrayList<>();
        if (keyword == null) return result;

        String target = keyword.trim();
        for (Book book : this.books) {
            if (book.getKeywords() != null) {
                for (String kw : book.getKeywords()) {
                    if (kw.equalsIgnoreCase(target)) {
                        result.add(book);
                        break; 
                    }
                }
            }
        }
        return result;
    }

    public List<Book> getAllBooksWithTitleLike(String titleSearch) {
        List<Book> result = new ArrayList<>();
        if (titleSearch == null) return result;

        String lowerSearch = titleSearch.toLowerCase();
        for (Book book : this.books) {
            if (book.getTitle() != null && book.getTitle().toLowerCase().contains(lowerSearch)) {
                result.add(book);
            }
        }
        return result;
    }
}