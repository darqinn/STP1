import java.util.*;
import java.util.function.*;

public class RefactorStep2 {
    public static void main(String[] args) {
        List<String> cities = Arrays.asList("Москва", "Берлин", "Токио", "Лондон", "Вашингтон", "Париж");

        // 1. Сортировка — нельзя заменить на ссылку на метод, т.к. Comparator.comparingInt принимает ToIntFunction
        cities.sort(Comparator.comparingInt(String::length));

        // 2. Вывод — ссылка на метод
        cities.forEach(System.out::println);

        // 3. Преобразование — ссылка на метод
        Function<String, String> toUpper = String::toUpperCase;

        // 4. Проверка длины > 5 — НЕЛЬЗЯ заменить на ссылку на метод,
        //    т.к. это не простой вызов одного метода, а выражение с > 5
        Predicate<String> isLong = s -> s.length() > 5;

        // 5. Формирование строки с ! — НЕЛЬЗЯ заменить на ссылку на метод,
        //    т.к. это конкатенация, а не вызов метода
        Function<String, String> exclaim = s -> s + "!";

        // 6. Создание списка — ссылка на конструктор
        Supplier<List<String>> listFactory = ArrayList::new;

        List<String> result = listFactory.get();
        for (String city : cities) {
            if (isLong.test(city)) {
                result.add(toUpper.apply(city));
            }
        }
        System.out.println("Длинные города: " + result);
    }

    /*
     * Этап 3: Какие лямбды нельзя заменить на ссылки на методы:
     *
     * 1. isLong = s -> s.length() > 5
     *    Причина: это составное выражение (вызов метода + сравнение), а не простой вызов одного метода.
     *
     * 2. exclaim = s -> s + "!"
     *    Причина: это конкатенация строк, а не вызов метода. Нет метода, который делает ровно это.
     */
}
