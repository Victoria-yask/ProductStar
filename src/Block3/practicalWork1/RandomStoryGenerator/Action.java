package Block3.practicalWork1.RandomStoryGenerator;

public class Action {
    private String name;

    public Action(String name) {
        this.name = NameFormat.lowerCaseAllWord(name);
    }

    public String getName() {
        return name;
    }

}
