package Block3.Lesson4.HomeWork;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {
    Library library = new Library();

    @BeforeEach
    void setUp() {
        library.addBook("Мастер и Маргарита", 2);
        library.addCategory("Роман");
        library.addAuthor("Булгаков М.А.");
        library.borrowBook("Мастер и Маргарита", "Марков");
    }

    @Test
    void addBook() {
    Assertions.assertEquals(2, library.getBooks().get("Мастер и Маргарита"));
    }

    @Test
    void addCategory() {
        Assertions.assertTrue(library.getCategories().contains("Роман"));
    }

    @Test
    void containsCategory() {
        Assertions.assertTrue(library.getCategories().contains("Роман"));
        Assertions.assertFalse(library.getCategories().contains("Детектив"));
    }

    @Test
    void addAuthor(){
        Assertions.assertTrue(library.getAuthors().contains("Булгаков М.А."));
    }

    @Test
    void showAuthors() {
        Assertions.assertTrue(library.getAuthors().contains("Булгаков М.А."));
        Assertions.assertFalse(library.getAuthors().contains("Дойл А.К."));
    }

    @Test
    void borrowBook() {
        Assertions.assertTrue(library.getBorrowHistory().containsKey("Мастер и Маргарита"));
        Assertions.assertEquals(1, library.getBooks().get("Мастер и Маргарита"));
    }

    @Test
    void showAvailableBooks() {
        library.showAvailableBooks();
        Assertions.assertEquals(2, library.getBooks().get("Мастер и Маргарита"));
    }


    @Test
    void showBorrowHistory() {
        Assertions.assertTrue(library.getBorrowHistory().containsKey("Мастер и Маргарита"));
        Assertions.assertTrue(library.getBorrowHistory().containsValue("Марков"));

    }
}