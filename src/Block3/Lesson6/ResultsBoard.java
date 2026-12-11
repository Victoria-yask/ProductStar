package Block3.Lesson6;

import java.util.*;

public class ResultsBoard {

    // список студентов в отсортированном виде по среднему баллу
    private TreeMap<Float, String> studentMap;

    public ResultsBoard() {
        studentMap = new TreeMap<>();
    }

    void addStudent(String name, Float score) {
        //ищет ключ
        String existingName = studentMap.get(score);
        //ключ есть
        if (existingName != null) {
            //к ключу + имя + новое имя
            studentMap.put(score, existingName + ", " + name);
        } else {//ключа нет, добавить ключ+значение
            studentMap.put(score, name);
        }
    }

    public void printBoard() {
        for (Map.Entry<Float, String> entry : studentMap.entrySet()) {
            System.out.println("Балл: " + entry.getKey() + " Студенты: " + entry.getValue());
        }
    }

    List<String> top3() {
        List<String> topStudents = new ArrayList<>();

        //проходимся по записям от большего балла
        for (Map.Entry<Float, String> entry : studentMap.descendingMap().entrySet()) {
            //если имена склеены, разбиваем
            String[] names = entry.getValue().split(", ");
            for (String name : names) {
                topStudents.add(name);
                if (topStudents.size() >= 3) {
                    return topStudents;
                }
            }
        }
        return topStudents;
    }


    public static void main(String[] args) {
        ResultsBoard resultsBoard = new ResultsBoard();
        resultsBoard.addStudent("Иван", 5.0f);
        resultsBoard.addStudent("Николай", 4.8f);
        resultsBoard.addStudent("Евгений", 4.5f);
        resultsBoard.addStudent("Марк", 4.3f);
        resultsBoard.addStudent("Анатолий", 4.8f);

        resultsBoard.printBoard();
        System.out.println(resultsBoard.top3());

    }
}

