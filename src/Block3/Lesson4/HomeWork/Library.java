package Block3.Lesson4.HomeWork;

import java.util.*;

public class Library {
    // Коллекции для хранения данных
    private final Map<String, Integer> books = new HashMap<>(); // книги и количество
    private final Map<String, String> borrowHistory = new LinkedHashMap<>(); // история выдачи
    private final Set<String> categories = new HashSet<>();// категории
    private final Set<String> authors = new LinkedHashSet<>(); // авторы

    // пустой конструктор
    public Library() {}

    public Library(String title, int count) {
        this();
        addBook(title, count);
    }

    public Library(String category) {
        this();
        addCategory(category);
    }

    public Map<String, Integer> getBooks() {
        return books;
    }

    public Set<String> getCategories() {
        return categories;
    }

    public Set<String> getAuthors() {
        return authors;
    }

    public Map<String, String> getBorrowHistory() {
        return borrowHistory;
    }

    //добавить книгу или увеличить ее количество
    public void addBook(String title, int count) {
        books.put(title, books.getOrDefault(title, 0) + count);
    }

    // добавить новую категорию книг
    public void addCategory(String category){
        categories.add(category);
    }

    //проверить наличие категории
    public boolean containsCategory(String category){
        return categories.contains(category);
    }

    //добавить нового автора
    public void addAuthor(String author){
        authors.add(author);
    }

    // показать всех авторов в порядке их добавления
    public void showAuthors(){
        System.out.println("=== Авторы ===");
        for (String author : authors) {
            System.out.println(author);
        }
    }

    //выдать книгу читателю (уменьшить количество)
    public boolean borrowBook(String title, String reader){
        if (books.containsKey(title) && books.get(title) > 0 ){
            books.put(title, books.get(title) - 1);
            borrowHistory.put(title, reader);
            return true;
        }
        return false;
    }

    //показать все доступные книги и их количество
    public void showAvailableBooks() {
        System.out.println("=== Доступные книги и количество ===");
        for (Map.Entry<String, Integer> entry : books.entrySet()) {
            System.out.println(entry.getKey() + " — " + entry.getValue() + " шт.");
        }
    }

    //показать историю выдачи книг в порядке выдачи
    public void showBorrowHistory() {
        System.out.println("=== История выдачи книг в порядке выдачи ===");
        for (Map.Entry<String, String> entry : borrowHistory.entrySet()) {
            System.out.println("Книга " + entry.getKey() + " выдана " + entry.getValue());
        }
    }


    @Override
    public String toString() {
        return "Library{" +
                "\n books=" + books +
                ",\n borrowHistory=" + borrowHistory +
                ",\n categories=" + categories +
                ",\n authors=" + authors +
                '}';
    }
}
