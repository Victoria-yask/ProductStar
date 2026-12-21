package Block4.Lesson2;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.io.File;

public class CarXml{

    public static void main(String[] args) throws JAXBException {
        Engine engine = new Engine();
        engine.setHp(250);

        Car miura = new Car("Miura",
                1966, engine);

        File file = new File("file/Block4.Lesson2/car.txt");
        JAXBContext context = JAXBContext.newInstance(Car.class);
        //сериализация
        Marshaller marshaller = context.createMarshaller();
        marshaller.marshal(miura, file);

        //десериализация
        Unmarshaller unmarshaller = context.createUnmarshaller();
        Car savedMiura = (Car) unmarshaller.unmarshal(file);

        System.out.println(savedMiura.getName() + "\n" +
                savedMiura.getEngine().getHp());

    }
}
