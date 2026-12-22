package Block4.Lesson3.WorkShop;

public class TravelPlanner {
    private HotelBooking hotelBooking;
    private TravelStrategyFactory travelStrategyFactory;

    public TravelPlanner() {
        this.travelStrategyFactory = new TravelStrategyFactory();
    }

    public void bookHotel(final HotelBooking booking) {
        this.hotelBooking = booking; }

    public String planTrip(final String travelMethod, final String from, final String to) {
        // Получаем нужную стратегию перемещения через фабрику
        final TravelStrategy strategy = this.travelStrategyFactory.getTravelStrategy(travelMethod);
        // Выполняем планирование поездки выбранной стратегией
        final String travel = strategy.travelPlan(from, to);
        // Формируем информацию об отеле (если он забронирован)
        final String hotel = hotelBooking !=
                null ? hotelBooking.toString() : "Отель не забронирован.";
        return travel + "\n" + hotel;
    }
}
