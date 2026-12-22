package Block4.Lesson3.WorkShop;

public class TrainStrategy implements TravelStrategy {

    @Override
    public String travelPlan(final String from, final String to) {
        return String.format("Поездом из %s в %s", from, to);
    }
}
