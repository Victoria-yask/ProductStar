package Block3.practicalWork1.DetectiveGame;

import java.util.Objects;

public class Evidence {
    private String name;

    public Evidence(String name) {
        // форматирование (первая буква заглавная, остальные строчные)
        String formattedName = name;;
        this.name = Character.toUpperCase(formattedName.charAt(0))
                    + formattedName.substring(1).toLowerCase();
        }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Evidence evidence = (Evidence) o;
        return Objects.equals(name, evidence.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
