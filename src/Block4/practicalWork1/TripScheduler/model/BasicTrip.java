package Block4.practicalWork1.TripScheduler.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

//при чтении JSON объект BasicTrip нужно создавать через Builder
@JsonDeserialize(builder = BasicTrip.Builder.class)

public class BasicTrip implements Trip, Serializable {

    //для версионирования
    private static final long serialVersionUID = 1L;

    private final String destination;//место назначения
    private final int duration;//длительность
    private final String participant; // участник

    //не включать в JSON
    @JsonIgnore
    private transient String password;

    //конструктор — объект создается только через Builder
    protected BasicTrip(Builder builder) {
        this.destination = builder.destination;
        this.duration = builder.duration;
        this.participant = builder.participant;
        this.password = "secret";
    }

    public String getDestination() {
        return destination;
    }

    public int getDuration() {
        return duration;
    }

    public String getParticipant() {
        return participant;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public void planTrip() {
        System.out.println("Планирование поездки: " + this);
    }

    @Override
    public String toString() {
        return String.format("Участник: %s. Поездка в %s, на %d дней. ",participant, destination, duration);
    }

    //контроль для бинарной сериализации
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        System.out.println("writeObject: сериализация BasicTrip");
    }

    //контроль для бинарной десериализации
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.password = "secret"; // transient не сохранился — восстанавливаем
        System.out.println("readObject: десериализация BasicTrip");
    }

    //поиск методов без префикса with
    @JsonPOJOBuilder(withPrefix = "")
    //вложенный класс Builder
    public static class Builder{
        private String destination;
        private int duration;
        private String participant;

        //обязательные параметры
        public Builder participant(String participant) {
            this.participant = participant;
            return this;
        }

        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        public Builder duration(int duration) {
            this.duration = duration;
            return this;
        }

        // сборка объекта
        public BasicTrip build(){
            return new BasicTrip(this);
        }

    }


}
