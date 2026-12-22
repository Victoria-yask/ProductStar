package Block4.Lesson3.WorkShop;

public class HotelBooking {
    private String hotelName;
    private int nights;
    private boolean breakfastIncluded;

    // Приватный конструктор — объект создается только через Билдер
    private HotelBooking(final Builder builder) {
    this.hotelName = builder.hotelName;
    this.nights = builder.nights;
    this.breakfastIncluded = builder.breakfastIncluded;
    }

    @Override
    public String toString() {
    return String.format("Отель %s на %s ночей, завтрак %s", hotelName, nights, breakfastIncluded ? "включен" : "не включен");
    }

// Статический вложенный класс Билдер
static class Builder {
    private String hotelName;
    private int nights;
    private boolean breakfastIncluded;

    // Обязательный параметр передается в конструктор Билдера
    Builder(String hotelName) {
    this.hotelName = hotelName;
    }

    // Опциональные параметры настраиваются через методы-сеттеры
    Builder nights(int nights) {
    this.nights = nights;
    return this;// Возвращаем сам билдер для цепочки вызовов
    }

    Builder breakfastIncluded(boolean breakfastIncluded) {
    this.breakfastIncluded = breakfastIncluded;
    return this;
    }

    // Метод сборки финального объекта
    HotelBooking build() {
    return new HotelBooking(this);
    }
}

}
