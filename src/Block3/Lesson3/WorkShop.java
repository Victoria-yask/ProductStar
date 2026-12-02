package Block3.Lesson3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

/*
дан массив чисел длиной n и число k
нужно вывести все подмассивы длиной k
 */
public class WorkShop {

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 3, 4, 5));
        //Arrays.asList(...) - создать список с начальными значениями
        int k = 2;

        printSubArray(arr, k);
    }

    private static void printSubArray(ArrayList<Integer> arr, int k) {
        LinkedList<Integer> subList = new LinkedList<>();
        //LinkedList — идеален, когда нужно часто добавлять в конец и удалять из начала
        //ArrayList — хорош для быстрого доступа по индексу get(i)

        for (int i = 0; i < k; i++) { //цикл до 2
            subList.add(arr.get(i)); // доб [1, 3]
        }

        System.out.println(subList); // вывод [1, 3]

        for (int i = k; i < arr.size(); i++) { //начало с i = k = 2, пока i < 4 (размер массива)
            subList.add(arr.get(i));//берем 4 и доб в конец - [1, 3, 4]
            subList.remove();//удаляем 1 - [3, 4]
            System.out.println(subList); // вывод [3, 4]

            //шаг 2
            //берем 5 и доб в конец - [3, 4, 5]
            //удаляем 3 - [4, 5]
            // вывод [4, 5]
        }
        //
    }


}
