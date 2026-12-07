package Block3.Lesson4.HomeWork;

public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        library.addBook("Мастер и Маргарита", 2);
        library.addBook("Гарри Поттер", 4);
        library.addBook("Шерлок Холмс", 3);

        library.addCategory("Роман");
        library.addCategory("Фэнтези");
        library.addCategory("Детектив");

        library.addAuthor("Булгаков М.А.");
        library.addAuthor("Роулинг Д.К.");
        library.addAuthor("Дойл А.К.");
        System.out.println(library);

        library.showAuthors();

        System.out.println("Есть категория Фэнтези " + library.containsCategory("Фэнтези"));

        library.borrowBook("Мастер и Маргарита", "Марков");
        System.out.println("Выдана книга: " + library.getBorrowHistory());

        library.showAvailableBooks();
        library.showBorrowHistory();


    }


}
