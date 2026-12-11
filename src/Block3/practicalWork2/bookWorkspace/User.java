package Block3.practicalWork2.bookWorkspace;

import java.util.TreeSet;
import java.util.UUID;

public class User implements Comparable<User>  {
    private String name;
    private String surname;
    private UUID id;
    private TreeSet<Workspace> bookedWorkSpace = new TreeSet<>();//список забронированных мест


    public User(String name, String surname) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    //сортировка фамилии по алфавиту
    @Override
    public int compareTo(User o) {
        int surnameCompare = this.surname.compareTo(o.surname);
        if (surnameCompare != 0) {
            return surnameCompare;
        }
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return
               name +  " " + surname;
    }

    //добавить рабочее место в список забронированных мест
    public void bookWorkspace(Workspace workspace) {
        bookedWorkSpace.add(workspace);
    }

    //удалить рабочее место из списка забронированных мест
    public void cancelBooking(Workspace workspace){
        bookedWorkSpace.remove(workspace);
    }
}
