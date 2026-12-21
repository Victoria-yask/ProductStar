package Block4.Lesson2;

import java.io.*;

public class Writer {

    public static void main(String[] args) throws IOException {
        Engine engine = new Engine();
        engine.setHp(150);

        Car fordFicus = new Car("Ford Focus", 2020, engine);

        //сериализация
        //создать поток
        FileOutputStream fos = new FileOutputStream(
                new File("file/Block4.Lesson2/car.txt")
        );
        //создать объект
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        //записать объект в файл
        oos.writeObject(fordFicus);
        oos.close();



    }
}
