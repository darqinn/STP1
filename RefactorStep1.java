import java.util.*;
import java.util.function.*;

public class RefactorStep1 {
    public static void main(String[] args) {
        List<String> cities = Arrays.asList("Москва", "Берлин", "Токио", "Лондон", "Вашингтон", "Париж");

        // 1. Сортировка — лямбда
        cities.sort((a, b) -> Integer.compare(a.length(), b.length()));

        // 2. Вывод — лямбда
        cities.forEach(city -> System.out.println(city));

        // 3. Преобразование в верхний регистр — лямбда
        Function<String, String> toUpper = s -> s.toUpperCase();

        // 4. Проверка длины > 5 — лямбда
        Predicate<String> isLong = s -> s.length() > 5;

        // 5. Формирование строки с ! — лямбда
        Function<String, String> exclaim = s -> s + "!";

        // 6. Создание нового списка — лямбда
        Supplier<List<String>> listFactory = () -> new ArrayList<>();

        List<String> result = listFactory.get();
        for (String city : cities) {
            if (isLong.test(city)) {
                result.add(toUpper.apply(city));
            }
        }
        System.out.println("Длинные города: " + result);
    }
}
