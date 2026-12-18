package Block3.Lesson10;

public class Horse implements Animal {
    private final String name;

    public Horse(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name + " (Лошадь)";    }
}
