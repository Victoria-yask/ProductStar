package Block4.Lesson3.WorkShop;

public class AirplaneStrategy implements TravelStrategy {

    @Override
    public String travelPlan(final String from, final String to) {
        return String.format("самолетом из %s в %s ", from, to);
    }
}