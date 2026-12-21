package Block4.Lesson2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Reader {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //создать поток байт
        FileInputStream fileInputStream = new FileInputStream(
                "file/Block4.Lesson2/car.txt"
        );
        //создать объект
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Car car = (Car) objectInputStream.readObject();
        System.out.println(car.getName() + "\n" +
                car.getYear() + "\n" +
                car.getEngine().getHp());
    }
}
