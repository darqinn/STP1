import java.util.*;
import java.util.function.Function;

public class TextPipeline {
    public static void main(String[] args) {
        // Часть A — Композиция функций
        Function<String, String> trim = String::trim;
        Function<String, String> lower = String::toLowerCase;
        Function<String, String> removeExtraSpaces = s -> s.replaceAll("\\s+", " ");
        Function<String, String> capitalize = s -> s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);

        Function<String, String> normalize = trim.andThen(lower).andThen(removeExtraSpaces).andThen(capitalize);

        String[] testStrings = {
            "   ПРИВЕТ    МИР   ",
            "  java   PROGRAMMING    is   FUN  ",
            "  HELLO     WORLD  "
        };

        System.out.println("=== Нормализация строк ===");
        for (String s : testStrings) {
            System.out.println("\"" + s + "\" -> \"" + normalize.apply(s) + "\"");
        }

        // Часть B — Локальный класс
        class WordCounter {
            private final String text;

            WordCounter(String text) {
                this.text = text;
            }

            Map<String, Integer> count() {
                Map<String, Integer> freq = new HashMap<>();
                for (String word : text.split("\\s+")) {
                    freq.merge(word, 1, Integer::sum);
                }
                return freq;
            }

            String mostFrequent() {
                Map<String, Integer> freq = count();
                return freq.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse("");
            }
        }

        System.out.println("\n=== Анализ текста ===");
        String normalized = normalize.apply("  java   programming    is   fun   and   java   is   great  ");
        System.out.println("Текст: " + normalized);
        WordCounter wc = new WordCounter(normalized);
        System.out.println("Частоты: " + wc.count());
        System.out.println("Самое частое слово: " + wc.mostFrequent());
    }
}
