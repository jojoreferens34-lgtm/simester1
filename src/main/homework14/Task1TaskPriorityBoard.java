
package simester1.practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

enum Priority {
    LOW, MEDIUM, HIGH, CRITICAL
}

class TaskBoard {
    private EnumMap<Priority, ArrayList<String>> board =
            new EnumMap<>(Priority.class);

    public TaskBoard() {
        for (Priority priority : Priority.values()) {
            board.put(priority, new ArrayList<>());
        }
    }

    public void addTask(Priority priority, String task) {
        board.get(priority).add(task);
    }

    public int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public void checkNull() {
        try {
            board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("EnumMap не підтримує null, бо використовує ordinal()");
        }
    }

    public static int removeCompletedTasks(
            EnumMap<Priority, ArrayList<String>> board) {

        int count = 0;

        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();

            while (it.hasNext()) {
                if (it.next().contains("[DONE]")) {
                    it.remove();
                    count++;
                }
            }
        }

        return count;
    }

    public int removeCompleted() {
        return removeCompletedTasks(board);
    }

    public void printTasks() {
        int total = 0;

        for (Priority priority : board.keySet()) {
            System.out.println(priority + ": " + board.get(priority));
            total += getTasksCount(priority);
        }

        System.out.println("Всього задач: " + total);
    }
}

public class Task1TaskPriorityBoard {
    public static void main(String[] args) {
        TaskBoard board = new TaskBoard();

        board.addTask(Priority.LOW, "Оновити README проєкту");
        board.addTask(Priority.LOW, "Очистити старі логи [DONE]");

        board.addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        board.addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");

        board.addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        board.addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");

        board.addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        board.addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("Початкові задачі:");
        board.printTasks();

        board.checkNull();

        System.out.println("Видалено задач: " + board.removeCompleted());

        System.out.println("Задачі після видалення:");
        board.printTasks();
    }
}
