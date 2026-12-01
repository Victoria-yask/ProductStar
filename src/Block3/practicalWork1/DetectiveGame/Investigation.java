package Block3.practicalWork1.DetectiveGame;

import java.util.HashSet;
import java.util.Set;

public class Investigation {
    //список улик
    private Set<Evidence> evidences = new HashSet<>();
    //список улик в базе данных
    private Set<Evidence> evidencesDB = new HashSet<>();

    //Конструктор - заполняем базу данных
    public Investigation() {
        evidencesDB.add(new Evidence("Отпечаток на полу"));
        evidencesDB.add(new Evidence("Пуля"));
        evidencesDB.add(new Evidence("Волос на пиджаке"));
        evidencesDB.add(new Evidence("След обуви"));
    }

    public Set<Evidence> getEvidencesDB() {
        return evidencesDB;
    }

    public Set<Evidence> getEvidences() {
        return evidences;
    }

    //добавить улику
    public Evidence addEvidence(String name) {
        Evidence newEvidence = new Evidence(name);
        if (evidences.add(newEvidence)) {
            return newEvidence;
        } else {
            return null;
        }
    }

    //проверить наличие улики
    public boolean checkEvidence(String name) {
        return evidences.contains(new Evidence(name));
    }

    //удалить улику
    public boolean deleteEvidence(String name) {
        return evidences.remove(new Evidence(name));
    }

    //сравнение с базой данных
    public Set<String> compareWithDatabase() {

        Set<String> matchedNames = new HashSet<>();
        for (Evidence e : evidences) {
            if (evidencesDB.contains(e)) {
                matchedNames.add(e.getName());
            }
        }
        return matchedNames;
    }

    //просмотр всех найденных улик
    public Set<String> getEvidence() {
        Set<String> names = new HashSet<>();
        for (Evidence e : evidences) {
            names.add(e.getName());
        }
        return names;
    }

}



