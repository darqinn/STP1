public class GradeJournal {

    static double average(int[] grades) {
        double sum = 0;
        for (int g : grades) sum += g;
        return sum / grades.length;
    }

    static int max(int[] grades) {
        int m = grades[0];
        for (int g : grades) if (g > m) m = g;
        return m;
    }

    static int min(int[] grades) {
        int m = grades[0];
        for (int g : grades) if (g < m) m = g;
        return m;
    }

    public static void main(String[] args) {
        String[] names = {"Алиса", "Борис", "Вера", "Глеб"};
        int[][] grades = {
            {5, 4, 5, 5, 3},
            {3, 3, 4},
            {5, 5, 5, 5, 5, 4},
            {4, 3, 4, 5}
        };

        System.out.println("=== Журнал оценок ===");

        double bestAvg = -1;
        String bestName = "";

        for (int i = 0; i < names.length; i++) {
            double avg = average(grades[i]);
            System.out.printf("%s | Оценок: %d | Средний: %.2f | Мин: %d | Макс: %d%n",
                names[i], grades[i].length, avg, min(grades[i]), max(grades[i]));
            if (avg > bestAvg) {
                bestAvg = avg;
                bestName = names[i];
            }
        }

        System.out.printf("\nЛучший студент: %s (средний балл: %.2f)%n", bestName, bestAvg);
    }
}
