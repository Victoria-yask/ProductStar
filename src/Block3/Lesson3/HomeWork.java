package Block3.Lesson3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/*
Нужно вывести среднее значение для всех подмассивов длиной k,
входящих в исходный массив.
 */
public class HomeWork {

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 5));
        int k = 2;
        System.out.println(getRollingAverage(arr, k));
    }

    public static List<Double> getRollingAverage(ArrayList<Integer> arr, int k) {
        List<Double> result = new ArrayList<>();

        // Перебираем все возможные начальные позиции подмассивов
        for (int i = 0; i <= arr.size() - k; i++) {//Условие цикла: i <= 4 - 2 - i <= 2.
            double sum = 0;

            // Считаем сумму k элементов
            for (int j = i; j < i + k; j++) {
                sum += arr.get(j); //sum = sum + arr.get(j) = 0+1
            }
            //1 - i = 0/j = 0, j < 2;
            //arr.get(0) = 1, arr.get(1) = 2.
            //2 - i = 1/j = 1, j < 2;
            //arr.get(1) = 2, arr.get(2) = 3.

            result.add(sum / k);
            //1. -3/2 = 1,5
            //2 - 5/2 = 2,5

        }

        return result;
    }

}
