
package semester1.practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

class StudentGradeBook {
    private String studentName;
    private HashMap<String, Integer> grades = new HashMap<>();

    public StudentGradeBook(String studentName) {
        this.studentName = studentName;
    }

    public boolean setGrade(String subject, int score) {
        if (subject == null || subject.isEmpty() || score < 0 || score > 100) {
            return false;
        }
        grades.put(subject, score);
        return true;
    }

    public int getGrade(String subject) {
        return grades.getOrDefault(subject, 0);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0;
        }

        int sum = 0;

        for (int grade : grades.values()) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    public String getBestSubject() {
        String best = "Немає";
        int max = -1;

        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                best = entry.getKey();
            }
        }

        return best;
    }

    public int removeFailingSubjects(int minPassScore) {
        int count = 0;
        Iterator<Map.Entry<String, Integer>> it = grades.entrySet().iterator();

        while (it.hasNext()) {
            if (it.next().getValue() < minPassScore) {
                it.remove();
                count++;
            }
        }

        return count;
    }

    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
}

public class Task1StudentGradeBook {
    public static void main(String[] args) {
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");

        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        System.out.println("Додавання оцінки 120: " + book.setGrade("Java", 120));
        System.out.println("Середній бал: " + book.getAverageGrade());
        System.out.println("Найкращий предмет: " + book.getBestSubject());
        System.out.println("Англійська: " + book.getGrade("Англійська"));

        System.out.println("Видалено предметів: " + book.removeFailingSubjects(60));
        System.out.println("Новий середній бал: " + book.getAverageGrade());

        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();

        System.out.println("Розмір копії: " + copy.size());
        System.out.println("Предметів у журналі: " + book.getGradesCopy().size());
    }
}
