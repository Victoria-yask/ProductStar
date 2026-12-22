package Block4.Lesson3.Vehicle;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Client {

    public void initFactory() {
        // Работа с конкретными фабриками вручную
        final VehicleFactory carFactory = new CarFactory();
        final Vehicle car = carFactory.create();
        car.start();
        car.stop();

        final VehicleFactory motoFactory = new MotorcycleFactory();
        final Vehicle moto = motoFactory.create();
        moto.start();
        moto.stop();

        // Использование Stream API для массового создания объектов
        final VehicleFactory sailBoatFactory = new SailboatFactory();
        final List<VehicleFactory> factories = Arrays.asList(carFactory, motoFactory, sailBoatFactory);
        // Создаем список объектов Vehicle из списка фабрик
        List<Vehicle> vehicles = factories.stream()
                .map(VehicleFactory::create)
                .collect(Collectors.toList());

        // Запускаем все созданные транспортные средства
        vehicles.forEach(Vehicle::start);
        vehicles.forEach(Vehicle::stop);
    }
}
