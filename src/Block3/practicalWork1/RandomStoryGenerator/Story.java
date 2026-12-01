package Block3.practicalWork1.RandomStoryGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Story {

    //список персонажей
    private List<Person> persons = new ArrayList<>();
    //список действий
    private List<Action> actions = new ArrayList<>();
    //список мест
    private List<Place> places = new ArrayList<>();
    //список историй
    private List<String> stories = new ArrayList<>();

    //добавить персонаж
    public Person addPerson(String name){
        // проверка - на дубль
        for (Person p : persons) {
            if (p.getName().equalsIgnoreCase(name)) {
                return null;
            }
        }
        Person newPerson = new Person(name);
        persons.add(newPerson);
        return newPerson;
    }

    //добавить действие
    public Action addAction(String name){
        // проверка - на дубль
        for (Action a : actions) {
            if (a.getName().equalsIgnoreCase(name)) {
                return null;
            }
        }
        Action newAction = new Action(name);
        actions.add(newAction);
        return newAction;
    }

    //добавить место
    public Place addPlace(String name){
        // проверка - на дубль
        for (Place p : places) {
            if (p.getName().equalsIgnoreCase(name)) {
                return null;
            }
        }
                Place newPlace = new Place(name);
                places.add(newPlace);
                return newPlace;
        }

    //сгенерировать историю
    public String generateStory(){
        Random random = new Random();

        Person p = persons.get(random.nextInt(persons.size()));
        Action a = actions.get(random.nextInt(actions.size()));
        Place pl = places.get(random.nextInt(places.size()));

        String story = p.getName() + " " + a.getName() + " " + pl.getName();
        stories.add(story);
        return story;
    }

    public List<String> getStories() {
        return stories;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public List<Action> getActions() {
        return actions;
    }

    public List<Place> getPlaces() {
        return places;
    }

}
