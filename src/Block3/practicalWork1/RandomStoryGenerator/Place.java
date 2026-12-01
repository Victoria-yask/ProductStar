package Block3.practicalWork1.RandomStoryGenerator;

public class Place {
    private String name;

    public Place(String name) {
        this.name = NameFormat.lowerCaseAllWord(name);
    }

    public String getName() {
        return name;
    }
}
