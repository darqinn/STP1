import java.util.*;
import java.util.stream.*;

enum Genre {
    FICTION("Художественная литература"),
    SCIENCE("Наука"),
    HISTORY("История"),
    PROGRAMMING("Программирование"),
    ART("Искусство");

    private final String russianName;

    Genre(String russianName) {
        this.russianName = russianName;
    }

    public String getRussianName() { return russianName; }

    public static Genre fromString(String name) {
        for (Genre g : values()) {
            if (g.russianName.equalsIgnoreCase(name)) return g;
        }
        throw new IllegalArgumentException("Неизвестный жанр: " + name);
    }
}

record Book(String title, String author, int year, Genre genre, double price) {
    Book {
        if (title == null || title.isEmpty()) throw new IllegalArgumentException("Название не может быть пустым");
        if (author == null || author.isEmpty()) throw new IllegalArgumentException("Автор не может быть пустым");
        if (year < 1450 || year > java.time.Year.now().getValue()) throw new IllegalArgumentException("Некорректный год");
        if (price < 0) throw new IllegalArgumentException("Цена не может быть отрицательной");
    }
}

sealed interface LibraryItem permits PhysicalBook, EBook {
    String getInfo();
    Book book();
}

record PhysicalBook(Book book, String shelf) implements LibraryItem {
    @Override
    public String getInfo() {
        return "[Физическая] " + book.title() + " by " + book.author() + " (" + book.year() + ") — полка " + shelf;
    }
}

record EBook(Book book, String format, double sizeMB) implements LibraryItem {
    @Override
    public String getInfo() {
        return "[Электронная] " + book.title() + " by " + book.author() + " (" + book.year() + ") — " + format + ", " + sizeMB + " MB";
    }
}

interface Searchable {
    default boolean matches(String query) {
        return getSearchableText().toLowerCase().contains(query.toLowerCase());
    }

    String getSearchableText();

    static <T extends Searchable> List<T> search(List<T> items, String query) {
        return items.stream().filter(item -> item.matches(query)).toList();
    }
}

class SearchableItem implements Searchable {
    private final LibraryItem item;

    SearchableItem(LibraryItem item) { this.item = item; }

    public LibraryItem getItem() { return item; }

    @Override
    public String getSearchableText() {
        return item.book().title() + " " + item.book().author();
    }
}

class Library {
    private final List<LibraryItem> items = new ArrayList<>();

    void add(LibraryItem item) {
        items.add(item);
    }

    void printCatalog() {
        System.out.println("=== Каталог библиотеки ===");
        for (LibraryItem item : items) {
            switch (item) {
                case PhysicalBook pb -> System.out.println("[Книга] " + pb.book().title() + " | " + pb.book().author() + " | Полка: " + pb.shelf());
                case EBook eb -> System.out.println("[E-Book] " + eb.book().title() + " | " + eb.book().author() + " | " + eb.format() + " " + eb.sizeMB() + "MB");
            }
        }
    }

    Map<Genre, List<LibraryItem>> groupByGenre() {
        EnumMap<Genre, List<LibraryItem>> map = new EnumMap<>(Genre.class);
        items.stream().collect(Collectors.groupingBy(i -> i.book().genre()))
             .forEach(map::put);
        return map;
    }

    double totalValue() {
        return items.stream()
            .map(i -> i.book().price())
            .reduce(0.0, Double::sum);
    }

    Optional<LibraryItem> mostExpensive() {
        return items.stream().max(Comparator.comparingDouble(i -> i.book().price()));
    }

    List<String> authorsByGenre(Genre genre) {
        return items.stream()
            .filter(i -> i.book().genre() == genre)
            .map(i -> i.book().author())
            .distinct()
            .sorted()
            .toList();
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library lib = new Library();

        lib.add(new PhysicalBook(new Book("Война и мир", "Толстой", 1869, Genre.FICTION, 800), "A1"));
        lib.add(new PhysicalBook(new Book("Краткая история времени", "Хокинг", 1988, Genre.SCIENCE, 650), "B2"));
        lib.add(new EBook(new Book("Java Concurrency", "Goetz", 2006, Genre.PROGRAMMING, 2500), "PDF", 15.3));
        lib.add(new EBook(new Book("Clean Code", "Martin", 2008, Genre.PROGRAMMING, 2200), "EPUB", 8.7));
        lib.add(new PhysicalBook(new Book("Мастер и Маргарита", "Булгаков", 1967, Genre.FICTION, 550), "A3"));
        lib.add(new PhysicalBook(new Book("Sapiens", "Харари", 2011, Genre.HISTORY, 900), "C1"));
        lib.add(new EBook(new Book("Effective Java", "Bloch", 2018, Genre.PROGRAMMING, 3000), "PDF", 12.1));
        lib.add(new PhysicalBook(new Book("История искусства", "Гомбрих", 1950, Genre.ART, 1200), "D1"));

        lib.printCatalog();

        System.out.println("\n=== По жанрам ===");
        lib.groupByGenre().forEach((genre, list) -> {
            System.out.println(genre.getRussianName() + " (" + list.size() + "):");
            list.forEach(i -> System.out.println("  - " + i.book().title()));
        });

        System.out.printf("\nОбщая стоимость: %.0f руб.%n", lib.totalValue());

        lib.mostExpensive().ifPresent(i ->
            System.out.println("Самая дорогая: " + i.book().title() + " (" + i.book().price() + " руб.)"));

        System.out.println("\nАвторы по программированию: " + lib.authorsByGenre(Genre.PROGRAMMING));

        // Демонстрация поиска
        System.out.println("\n=== Поиск 'Java' ===");
        List<SearchableItem> searchable = new ArrayList<>();
        // оборачиваем для поиска
        for (var item : List.of(
            new PhysicalBook(new Book("Война и мир", "Толстой", 1869, Genre.FICTION, 800), "A1"),
            new EBook(new Book("Java Concurrency", "Goetz", 2006, Genre.PROGRAMMING, 2500), "PDF", 15.3),
            new EBook(new Book("Effective Java", "Bloch", 2018, Genre.PROGRAMMING, 3000), "PDF", 12.1)
        )) {
            searchable.add(new SearchableItem(item));
        }
        Searchable.search(searchable, "Java").forEach(si -> System.out.println("  Найдено: " + si.getItem().getInfo()));
    }
}
