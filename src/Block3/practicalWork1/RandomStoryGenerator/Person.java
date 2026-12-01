package Block3.practicalWork1.RandomStoryGenerator;


public class Person {
    private String name;

    public Person(String name) {
        this.name = NameFormat.upperCaseFirstLetter
                (name);
    }

    public String getName() {
        return name;
    }

}
