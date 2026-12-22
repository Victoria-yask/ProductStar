package Block4.Lesson3.WorkShop;

public class TravelApp {

    public static void main(String[] args) {
    final TravelPlanner planner = new TravelPlanner();

    // Создаем бронирование отеля через паттерн Строитель (Builder)
    HotelBooking hotelBooking = new HotelBooking.Builder("Rithz")
            .nights(3)
            .breakfastIncluded(true)
            .build();

    planner.bookHotel(hotelBooking);

    String from = "Москва"; String to = "Санкт-Петербург";

    // Используем фабрику стратегий для выбора способа передвижения
    System.out.println(planner.planTrip("train", from, to));
    System.out.println(planner.planTrip("airplane", from, to));
}

}
