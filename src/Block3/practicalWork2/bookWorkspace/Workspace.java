package Block3.practicalWork2.bookWorkspace;

public class Workspace implements Comparable<Workspace> {
    private int number;
    private TypeWorkSpace typeWorkSpace;
    private boolean isAvailable = true;

    public Workspace(int number, TypeWorkSpace typeWorkSpace) {
        this.number = number;
        this.typeWorkSpace = typeWorkSpace;
    }

    public int getNumber() {
        return number;
    }

    public TypeWorkSpace getTypeWorkSpace() {
        return typeWorkSpace;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    //пометить рабочее место как занятое
    public void markAsBooked() {
        isAvailable = false;
    }

    //пометить рабочее место как доступное
    public void markAsAvailable(){
        isAvailable = true;
    }

    //сравнить рабочие места по номеру
    @Override
    public int compareTo(Workspace o) {
        return Integer.compare(this.number, o.number);
    }

    @Override
    public String toString() {
        return "№ " + number +
                ", тип: " + typeWorkSpace;
    }
}
