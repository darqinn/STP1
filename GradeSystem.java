import java.util.*;

enum Grade {
    A("Отлично", 4.0),
    B("Хорошо", 3.0),
    C("Удовлетворительно", 2.0),
    D("Неудовлетворительно", 1.0),
    F("Провал", 0.0);

    private final String description;
    private final double gpaValue;

    Grade(String description, double gpaValue) {
        this.description = description;
        this.gpaValue = gpaValue;
    }

    public String getDescription() { return description; }
    public double getGpaValue() { return gpaValue; }

    public boolean isPassing() {
        return this != F && this != D;
    }

    public static Grade fromScore(int score) {
        if (score >= 90) return A;
        if (score >= 80) return B;
        if (score >= 70) return C;
        if (score >= 60) return D;
        return F;
    }
}

record Student(String name, int id) {
    Student {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Имя не может быть пустым");
        if (id <= 0) throw new IllegalArgumentException("ID должен быть положительным");
    }
}

public class GradeSystem {
    public static void main(String[] args) {
        Student s1 = new Student("Алиса", 1);
        Student s2 = new Student("Борис", 2);
        Student s3 = new Student("Вера", 3);
        Student s4 = new Student("Глеб", 4);
        Student s5 = new Student("Дима", 5);
        Student s6 = new Student("Елена", 6);
        Student s7 = new Student("Жора", 7);

        int[] scores = {95, 82, 74, 61, 55, 91, 88};
        Student[] students = {s1, s2, s3, s4, s5, s6, s7};
        Grade[] grades = new Grade[students.length];

        for (int i = 0; i < students.length; i++) {
            grades[i] = Grade.fromScore(scores[i]);
        }

        // группировка через EnumMap
        EnumMap<Grade, List<Student>> map = new EnumMap<>(Grade.class);
        for (Grade g : Grade.values()) map.put(g, new ArrayList<>());

        for (int i = 0; i < students.length; i++) {
            map.get(grades[i]).add(students[i]);
        }

        // проходные оценки через EnumSet
        EnumSet<Grade> passing = EnumSet.noneOf(Grade.class);
        for (Grade g : Grade.values()) {
            if (g.isPassing()) passing.add(g);
        }
        System.out.println("Проходные оценки: " + passing);
        System.out.println();

        // сводка
        System.out.println("=== Сводка по оценкам ===");
        for (var entry : map.entrySet()) {
            Grade g = entry.getKey();
            List<Student> list = entry.getValue();
            System.out.printf("%s (%s, GPA=%.1f): %d студент(ов)%n",
                g.name(), g.getDescription(), g.getGpaValue(), list.size());
            for (Student s : list) {
                System.out.println("  - " + s.name());
            }
        }

        // средний GPA
        double totalGpa = 0;
        for (Grade g : grades) totalGpa += g.getGpaValue();
        System.out.printf("\nСредний GPA: %.2f%n", totalGpa / grades.length);
    }
}
